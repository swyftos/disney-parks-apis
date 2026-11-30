package o60;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import qm.j;
import u60.NotificationPreferenceDTO;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
public class a {
    private j analyticsHelper;
    private final Context context;
    private boolean lastStateSwidUiPreferenceEnabled;
    private Map<String, String> pushNotificationCachePreference = new LinkedHashMap();

    @Inject
    public a(Context context, j jVar) {
        this.analyticsHelper = jVar;
        this.context = context;
    }

    private void c() {
        StringBuilder sb = new StringBuilder();
        boolean zF = f();
        if (zF) {
            Iterator<String> it = this.pushNotificationCachePreference.values().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(":");
            }
        }
        this.analyticsHelper.h("toggled.on", sb.length() == 0 ? " " : sb.substring(0, sb.length() - 1));
        this.lastStateSwidUiPreferenceEnabled = zF;
    }

    public void a(String str, String str2) {
        if (str != null) {
            synchronized (this) {
                Map<String, String> map = this.pushNotificationCachePreference;
                if (str2 == null) {
                    str2 = str;
                }
                map.put(str, str2);
                c();
            }
        }
    }

    public synchronized void b(List<NotificationPreferenceDTO> list) {
        try {
            for (NotificationPreferenceDTO notificationPreferenceDTO : list) {
                this.pushNotificationCachePreference.put(notificationPreferenceDTO.getId(), notificationPreferenceDTO.getName() != null ? notificationPreferenceDTO.getName() : notificationPreferenceDTO.getId());
            }
            c();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d() {
        if (f() != this.lastStateSwidUiPreferenceEnabled) {
            synchronized (this) {
                c();
            }
        }
    }

    public synchronized void e() {
        this.pushNotificationCachePreference.clear();
        c();
    }

    public boolean f() {
        return y60.a.a(this.context);
    }

    public synchronized void g(String str) {
        this.pushNotificationCachePreference.remove(str);
        c();
    }
}
