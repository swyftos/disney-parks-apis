package t4;

import android.content.ComponentName;
import android.content.Context;
import androidx.p000work.a0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class u {
    private static final String a = a0.i("PackageManagerHelper");

    private static int a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    private static boolean b(int i, boolean z) {
        if (i == 0) {
            return z;
        }
        return i == 1;
    }

    public static void c(Context context, Class<?> cls, boolean z) {
        try {
            if (z == b(a(context, cls.getName()), false)) {
                a0.e().a(a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            a0 a0VarE = a0.e();
            String str = a;
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z ? "enabled" : "disabled");
            a0VarE.a(str, sb.toString());
        } catch (Exception e) {
            a0 a0VarE2 = a0.e();
            String str2 = a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z ? "enabled" : "disabled");
            a0VarE2.b(str2, sb2.toString(), e);
        }
    }
}
