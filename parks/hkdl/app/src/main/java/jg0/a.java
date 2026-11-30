package jg0;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.coroutines.MMEConstants;
import java.util.Locale;
import zg0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a {
    private static String a;
    private static String b;

    public static void a(Resources resources) {
        Configuration configuration = resources.getConfiguration();
        String str = a;
        if (str != null && !str.equals(MMEConstants.EMPTY)) {
            String str2 = b;
            if (str2 == null || str2.equals(MMEConstants.EMPTY)) {
                e.g(a.class, "Setting language to '{}'", a);
                configuration.setLocale(new Locale(a));
            } else {
                e.g(a.class, "Setting language to '{}', country to '{}'", a, b);
                configuration.setLocale(new Locale(a, b));
            }
        }
        resources.updateConfiguration(configuration, null);
    }
}
