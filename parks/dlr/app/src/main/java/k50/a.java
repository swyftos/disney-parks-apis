package k50;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class a {
    private static final String DISNEYPARKS_BASE = "queue.disneyparks.disney.go.com";
    private static final String QUEUEIT_BASE = "disneyparks.queue-it.net";
    private List<String> queueItUrls;
    private final SharedPreferences sharedPreferences;

    public a(Context context, String str) {
        this(context.getSharedPreferences("QueueItCookiesPersistor", 0));
        this.queueItUrls = new ArrayList();
        String str2 = "";
        String str3 = str.contains("latest") ? "latest." : str.contains(ProfileConfiguration.DEFAULT_ENVIRONMENT) ? "stage." : "";
        this.queueItUrls.add("https://" + str3 + DISNEYPARKS_BASE);
        List<String> list = this.queueItUrls;
        StringBuilder sb = new StringBuilder();
        sb.append("https://");
        if (!str3.isEmpty()) {
            str2 = "disneyparks" + str3;
        }
        sb.append(str2);
        sb.append(QUEUEIT_BASE);
        list.add(sb.toString());
    }

    private boolean b() {
        long j = this.sharedPreferences.getLong("timestamp", 0L);
        if (j <= 0 || System.currentTimeMillis() - j <= 86400000) {
            return false;
        }
        this.sharedPreferences.edit().clear().apply();
        LogInstrumentation.d("QueueItCookiesPersistor", "Data expired. Clear all cookies");
        return true;
    }

    public void a(String str, String str2) {
        String string;
        LogInstrumentation.d("QueueItCookiesPersistor", "cleanupCookies");
        if (b() || (string = this.sharedPreferences.getString("swid", null)) == null || str == null || string.equals(str)) {
            return;
        }
        c(str2);
    }

    public void c(String str) {
        if (str == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : this.sharedPreferences.getAll().entrySet()) {
            if (entry.getKey().contains(str)) {
                this.sharedPreferences.edit().remove(entry.getKey()).apply();
                LogInstrumentation.d("QueueItCookiesPersistor", "Remove cookie " + entry.getKey());
            }
        }
    }

    public void d(String str) {
        LogInstrumentation.d("QueueItCookiesPersistor", "restoreCookies");
        if (str == null) {
            return;
        }
        Map<String, ?> all = this.sharedPreferences.getAll();
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        for (String str2 : this.queueItUrls) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (entry.getKey().contains(str2 + "_" + str) && (entry.getValue() instanceof String)) {
                    String string = entry.getValue().toString();
                    cookieManager.setCookie(str2, string);
                    LogInstrumentation.d("QueueItCookiesPersistor", "Setting cookie " + string);
                }
            }
        }
        cookieManager.flush();
    }

    public void e(String str, String str2) {
        LogInstrumentation.d("QueueItCookiesPersistor", "saveCookies");
        if (str2 == null) {
            return;
        }
        this.sharedPreferences.edit().putString("swid", str).apply();
        this.sharedPreferences.edit().putLong("timestamp", System.currentTimeMillis()).apply();
        CookieManager cookieManager = CookieManager.getInstance();
        for (String str3 : this.queueItUrls) {
            String cookie = cookieManager.getCookie(str3) != null ? cookieManager.getCookie(str3) : null;
            if (cookie != null) {
                HttpUrl httpUrl = HttpUrl.get(str3);
                for (String str4 : cookie.split(";")) {
                    Cookie cookie2 = Cookie.parse(httpUrl, str4.trim());
                    if (cookie2 != null) {
                        this.sharedPreferences.edit().putString("cookie_" + str3 + "_" + str2 + "_" + cookie2.name(), str4.trim()).apply();
                        LogInstrumentation.d("QueueItCookiesPersistor", "Storing cookie for " + str3 + ": " + str2 + ": " + cookie2.name() + "=" + cookie2.value());
                    }
                }
            }
        }
    }

    public a(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }
}
