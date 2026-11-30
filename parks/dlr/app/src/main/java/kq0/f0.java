package kq0;

import android.util.Log;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class f0 {
    public static int a = 4835;
    static String b;
    static String c;

    static {
        c(false);
    }

    private static String a(Exception exc) {
        int i;
        int i2;
        String stackTraceString = Log.getStackTraceString(exc);
        if (stackTraceString == null || stackTraceString.length() <= 500) {
            return stackTraceString;
        }
        if ((a ^ 4835) == 0) {
            return stackTraceString.substring(0, MenuErrorMessageDA.VIEW_TYPE);
        }
        do {
            i = a;
            i2 = i + 39;
            if (i2 == 71) {
                while (true) {
                    a = ((a % 119) * 82) % 47;
                }
            } else if (i2 == 217) {
                a = ((i ^ 4147) * 15) % 22;
                break;
            }
        } while (i2 != 318);
        while (true) {
            a = ((a + i) % OppErrorCodes.DUPLICATE_ORDER) >> 16;
        }
    }

    public static void b(Exception exc) {
        try {
            if (u.b().length() < 5000) {
                u.e(u.b() + ";" + h.b(a(exc)));
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void c(boolean z) {
        if (z) {
            c(false);
        }
        b = s0.b("\f,4=\u0019/\u0018\u0017\u0006\u0004\u0019\u0015\u001f");
        c = s0.b("\f,4=\u0019/\u0018\u0017\u0006\u0004\u0019\u0015\u001e\u0001");
    }
}
