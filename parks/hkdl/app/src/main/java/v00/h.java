package v00;

import android.content.Context;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class h {
    public static String a(int i) {
        yz.a aVarC = c(i);
        return String.format(Locale.getDefault(), "%1$d.%2$02d", Integer.valueOf(aVarC.getDollars()), Integer.valueOf(aVarC.getCents()));
    }

    public static String b(Context context, String str) {
        return str == null ? "" : new k70.d(context).e(str).toString();
    }

    public static yz.a c(int i) {
        return new yz.a(i / 100, i % 100);
    }

    public static String d(Context context, int i) {
        if (i == 0) {
            return null;
        }
        yz.a aVarC = c(i);
        return aVarC.f() ? context.getString(rx.j.opp_dine_common_price_format_negative, Integer.valueOf(aVarC.d()), Integer.valueOf(aVarC.b())) : context.getString(rx.j.opp_dine_common_price_format, Integer.valueOf(aVarC.getDollars()), Integer.valueOf(aVarC.getCents()));
    }

    public static boolean e(int i) {
        return i == 1 || i == 2 || i == 3;
    }
}
