package vc;

import com.adobe.marketing.mobile.internal.util.g;
import ed.k0;
import ed.t;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import td.k;
import td.l;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d {
    d() {
    }

    private boolean a(String str) {
        return !m.a(str);
    }

    private File e(String str) {
        return new File(d(str).getPath() + File.separator + "rules.zip");
    }

    boolean b(String str) {
        if (!a(str)) {
            return false;
        }
        File fileD = d(str);
        if (fileD.exists() || fileD.mkdirs()) {
            return true;
        }
        t.a("MobileCore", "RulesZipProcessingHelper", "Cannot access application cache directory to create temp dir.", new Object[0]);
        return false;
    }

    void c(String str) {
        if (a(str)) {
            g.b(d(str), true);
        }
    }

    File d(String str) {
        String strA = l.a(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k0.f().e().s().getPath());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("aepsdktmp");
        sb2.append(str2);
        sb2.append(strA);
        return new File(sb2.toString());
    }

    boolean f(String str, InputStream inputStream) {
        if (!a(str)) {
            return false;
        }
        if (g.h(e(str), inputStream, false)) {
            return true;
        }
        t.a("MobileCore", "RulesZipProcessingHelper", "Cannot read response content into temp dir.", new Object[0]);
        return false;
    }

    String g(String str) {
        if (!a(str)) {
            return null;
        }
        File fileD = d(str);
        if (!g.c(e(str), fileD.getPath())) {
            t.a("MobileCore", "RulesZipProcessingHelper", "Failed to extract rules response zip into temp dir.", new Object[0]);
            return null;
        }
        File file = new File(fileD.getPath() + File.separator + "rules.json");
        if (!file.exists()) {
            t.a("MobileCore", "RulesZipProcessingHelper", "Extract rules directory does not contain a rules.json file.", new Object[0]);
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strA = k.a(fileInputStream);
                if (strA != null) {
                    fileInputStream.close();
                    return strA;
                }
                t.a("MobileCore", "RulesZipProcessingHelper", "Null content from rules.json file.", new Object[0]);
                fileInputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            t.a("MobileCore", "RulesZipProcessingHelper", "Exception while processing rules from source %s", str);
            return null;
        }
        t.a("MobileCore", "RulesZipProcessingHelper", "Exception while processing rules from source %s", str);
        return null;
    }
}
