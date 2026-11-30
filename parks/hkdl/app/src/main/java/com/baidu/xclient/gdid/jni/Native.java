package com.baidu.xclient.gdid.jni;

import com.baidu.xclient.gdid.k.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class Native {
    public static String a = "";

    static {
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th2) {
            a = f.b(th2).replaceAll("\t", ";").replaceAll("\n", ";");
            throw th2;
        }
    }

    public String a() {
        return a;
    }

    public native byte[] ac(byte[] bArr, byte[] bArr2);

    public native byte[] acn(byte[] bArr, byte[] bArr2);

    public native byte[] dc(byte[] bArr, byte[] bArr2);

    public native byte[] dcn(byte[] bArr, byte[] bArr2);

    public native Object jnictl(int i, Object obj, Object obj2, Object obj3);
}
