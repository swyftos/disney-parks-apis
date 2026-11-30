package com.baidu.mshield.x6.f;

import android.content.Context;
import android.os.Process;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class k {
    public static boolean a(Context context, String[] strArr) {
        if (strArr == null) {
            return true;
        }
        try {
            for (String str : strArr) {
                if (context.checkPermission(str, Process.myPid(), Process.myUid()) == -1) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            f.b(th2);
            return false;
        }
    }
}
