package pf0;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.microblink.blinkcard.util.b;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class a {
    private static String a;
    private static String b;

    public static void a(Resources resources) {
        Configuration configuration = resources.getConfiguration();
        String str = a;
        if (str != null && !str.equals("")) {
            String str2 = b;
            if (str2 == null || str2.equals("")) {
                b.g(a.class, "Setting language to '{}'", a);
                configuration.setLocale(new Locale(a));
            } else {
                b.g(a.class, "Setting language to '{}', country to '{}'", a, b);
                configuration.setLocale(new Locale(a, b));
            }
        }
        resources.updateConfiguration(configuration, null);
    }
}
