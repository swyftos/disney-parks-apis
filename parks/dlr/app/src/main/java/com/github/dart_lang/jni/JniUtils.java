package com.github.dart_lang.jni;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class JniUtils {
    static {
        System.loadLibrary("dartjni");
    }

    public static native Object fromReferenceAddress(long j);
}
