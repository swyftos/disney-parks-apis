package com.baidu.mshield.core;

import java.util.Random;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public static String a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static byte[] a() {
        try {
            char[] charArray = a.toCharArray();
            char[] cArr = new char[16];
            for (int i = 0; i < 16; i++) {
                cArr[i] = charArray[new Random().nextInt(62)];
            }
            return new String(cArr).getBytes();
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return new byte[0];
        }
    }
}
