# ストップウォッチJP

ラップ記録付きのシンプルなストップウォッチです。

## 使い方

スタート／ストップ、ラップ、リセットのボタンで操作します。画面回転しても計測は続きます。

## 対応範囲

- 単一画面で完結。バックグラウンド計測には対応していません。
- Android 8.0（API 26）以上
- 日本語UI、単一Activity、権限は最小限
- パッケージ: `jp.stopwatchjp.app`
- バージョン: 0.1.0（versionCode 1）
- minSdk 26 / targetSdk 34

## ダウンロード

[Releases](https://github.com/takasikarimei/stopwatchjp/releases) からAPKをダウンロードしてインストールしてください。

## 注意

- 実機での動作は未確認です。署名・zipalignの検証は済んでいます。
- インストールは自己責任でお願いします。

## ビルド

Gradle不使用（aapt2 + javac + d8 + zipalign + apksigner）。

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_BUILD_TOOLS=/path/to/build-tools/35.0.0
export ANDROID_JAR=/path/to/android-35/android.jar
export KEYSTORE_PASS=$(cat .keystore-pass)
./build.sh
```

## ライセンス

MIT License（LICENSE参照）
