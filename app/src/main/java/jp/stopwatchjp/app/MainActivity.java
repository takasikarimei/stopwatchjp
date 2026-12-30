package jp.stopwatchjp.app;
import android.app.Activity; import android.os.Bundle; import android.view.View;
import android.widget.*; import android.graphics.Color;
import android.os.Handler; import android.os.Looper; import android.os.SystemClock;
public class MainActivity extends Activity {
  long start=0,acc=0; boolean running=false; int lapN=0;
  Handler h; Runnable tick; TextView t,laps; Button b;
  protected void onCreate(Bundle saved){ super.onCreate(saved);
    LinearLayout l=root(); l.addView(tv("ストップウォッチJP",28));
    t=tv("00:00.00",44); l.addView(t);
    b=btn("スタート"); Button lap=btn("ラップ"); Button rs=btn("リセット");
    l.addView(b); l.addView(lap); l.addView(rs);
    laps=tv("",18); ScrollView sv=new ScrollView(this); sv.addView(laps);
    l.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
    setContentView(l);
    h=new Handler(Looper.getMainLooper());
    tick=()->{ t.setText(fmt(elapsed())); h.postDelayed(tick,30); };
    if(saved!=null){ acc=saved.getLong("elapsed",0); running=saved.getBoolean("running",false);
      lapN=saved.getInt("lapN",0); laps.setText(saved.getString("laps",""));
      t.setText(fmt(acc)); if(running){ start=SystemClock.elapsedRealtime(); h.post(tick); b.setText("ストップ"); } }
    b.setOnClickListener(v->{ if(!running){ running=true; start=SystemClock.elapsedRealtime();
        h.post(tick); b.setText("ストップ"); }
      else{ running=false; acc=elapsed(); h.removeCallbacks(tick); b.setText("スタート"); t.setText(fmt(acc)); } });
    lap.setOnClickListener(v->{ lapN++; laps.setText("ラップ"+lapN+": "+t.getText()+"\n"+laps.getText()); });
    rs.setOnClickListener(v->{ running=false; acc=0; lapN=0; h.removeCallbacks(tick);
      t.setText("00:00.00"); laps.setText(""); b.setText("スタート"); });
  }
  long elapsed(){ return running?SystemClock.elapsedRealtime()-start+acc:acc; }
  String fmt(long e){ return String.format("%02d:%02d.%02d",e/60000,(e/1000)%60,(e/10)%100); }
  protected void onSaveInstanceState(Bundle out){ super.onSaveInstanceState(out);
    out.putLong("elapsed",elapsed()); out.putBoolean("running",running); out.putInt("lapN",lapN);
    if(laps!=null) out.putString("laps",laps.getText().toString()); }
  protected void onDestroy(){ if(h!=null&&tick!=null) h.removeCallbacks(tick); super.onDestroy(); }

    LinearLayout root(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL);
      l.setPadding(48,64,48,48); l.setBackgroundColor(0xFF121212); return l; }
    TextView tv(String s,float sz){ TextView t=new TextView(this); t.setText(s); t.setTextSize(sz);
      t.setTextColor(0xFFFFFFFF); t.setPadding(0,16,0,16); return t; }
    EditText et(String hint){ EditText e=new EditText(this); e.setHint(hint);
      e.setHintTextColor(0xFF888888); e.setTextColor(0xFFFFFFFF); e.setTextSize(20); return e; }
    Button btn(String s){ Button b=new Button(this); b.setText(s); b.setTextSize(18); return b; }
    double num(EditText e){ try{ return Double.parseDouble(e.getText().toString().trim()); }catch(Exception ex){ return Double.NaN; } }

}
