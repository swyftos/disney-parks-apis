package com.github.dart_lang.jni;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class JniUtils {
    static {
        System.loadLibrary("dartjni");
    }

    public static native Object fromReferenceAddress(long j);
}
