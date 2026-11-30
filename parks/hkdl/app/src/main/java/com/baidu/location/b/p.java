package com.baidu.location.b;

import android.util.Base64;
import com.baidu.location.Jni;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f11465b;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p f11466a = new p();
    }

    private p() {
        this.f11464a = false;
        this.f11465b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains("|")) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f11465b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f11464a = true;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static p a() {
        return b.f11466a;
    }

    public synchronized String b(String str) {
        if (!this.f11464a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f11465b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f11465b[0].getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public synchronized String a(String str) {
        if (this.f11464a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f11465b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f11465b[0].getBytes("UTF-8"), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e7) {
                e7.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public boolean b() {
        return this.f11464a;
    }
}
