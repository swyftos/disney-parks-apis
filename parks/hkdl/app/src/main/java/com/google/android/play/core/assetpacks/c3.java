package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class c3 {
    private static final xa0.h0 c = new xa0.h0("PackMetadataManager");
    private final n0 a;
    private final e3 b;

    c3(n0 n0Var, e3 e3Var) {
        this.a = n0Var;
        this.b = e3Var;
    }

    final String a(String str) throws IllegalAccessException, InvocationTargetException {
        if (!this.a.g(str)) {
            return "";
        }
        int iA = this.b.a();
        n0 n0Var = this.a;
        File fileY = n0Var.y(str, iA, n0Var.s(str));
        try {
            if (!fileY.exists()) {
                return String.valueOf(iA);
            }
            FileInputStream fileInputStream = new FileInputStream(fileY);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                String property = properties.getProperty("moduleVersionTag");
                return property == null ? String.valueOf(iA) : property;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            c.b("Failed to read pack version tag for pack %s", str);
            return "";
        }
    }

    final void b(String str, int i, long j, String str2) throws IllegalAccessException, IOException, InvocationTargetException {
        if (str2 == null || str2.isEmpty()) {
            str2 = String.valueOf(i);
        }
        Properties properties = new Properties();
        properties.put("moduleVersionTag", str2);
        File fileY = this.a.y(str, i, j);
        fileY.getParentFile().mkdirs();
        fileY.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileY);
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            }
            throw th;
        }
    }
}
