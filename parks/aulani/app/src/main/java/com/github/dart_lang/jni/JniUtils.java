package com.github.dart_lang.jni;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class JniUtils {
    public static native Object fromReferenceAddress(long j);

    static {
        System.loadLibrary("dartjni");
    }
}
