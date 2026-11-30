package com.baidu.xclient.gdid.k;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f {
    public static void a(Throwable th2) {
        th2.printStackTrace();
    }

    public static String b(Throwable th2) {
        try {
            StringWriter stringWriter = new StringWriter(BmLocated.HALF_TOP);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable th3) {
            a(th3);
            return "";
        }
    }
}
