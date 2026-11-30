package hq0;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class k0 {
    private static final String a = "k0";

    public static void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(s0.b("Bru!Ti@NK@\u0006EAYAJm\u001e^zeVWA_W[RM"), 0);
        if (sharedPreferences.contains(str)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    public static String b() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String c(Application application) {
        String strB = s0.b("\f,");
        try {
            Context baseContext = application.getBaseContext();
            if (baseContext == null) {
                a.a.h(a, s0.b("hsk{TnMB^@GI\u000eYEFfCZim@"), new Throwable[0]);
                return "";
            }
            SharedPreferences sharedPreferences = baseContext.getSharedPreferences(s0.b("Bru!Ti@NK@\u0006EAYAJm\u001e^zeVWA_W[RM"), 0);
            if (sharedPreferences.getString(s0.b("Hsk{TnMB^@GIqyEFfozamUAG[TH"), "").isEmpty()) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(s0.b("Hsk{TnMB^@GIqyEFfozamUAG[TH"), za.b.b(b()));
                editorEdit.commit();
            }
            String strA = za.b.a(sharedPreferences.getString(s0.b("Hsk{TnMB^@GIqyEFfozamUAG[TH"), s0.b("\f,")));
            a(application, s0.b("Hsk{TnMB^@GIqyEFfCZim@"));
            return strA;
        } catch (Exception e) {
            a.a.h(a, e.getMessage(), new Throwable[0]);
            return strB;
        }
    }
}
