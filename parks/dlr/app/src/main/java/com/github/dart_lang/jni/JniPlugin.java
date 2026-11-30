package com.github.dart_lang.jni;

import io.flutter.embedding.engine.plugins.FlutterPlugin;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class JniPlugin implements FlutterPlugin {
    static {
        System.loadLibrary("dartjni");
        setClassLoader(JniPlugin.class.getClassLoader());
    }

    static native void setClassLoader(ClassLoader classLoader);

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }
}
