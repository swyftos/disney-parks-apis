package z50;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.common.base.s;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public class i {
    public static final String EXTRA_TYPE = "type";
    private List<Object> deepLinkEntryList;
    private c60.a deepLinkIntentProvider;
    private Class<? extends Activity> entryPointActivity;
    private Map<String, b> silentActions;
    private c swidProvider;

    public static class a {
        private c60.a deepLinkIntentProvider;
        private Class<? extends Activity> entryPointActivity;
        private c swidProvider;
        private List<Object> deepLinkEntryList = n1.i();
        private Map<String, b> silentActionsMap = q1.t();

        static /* bridge */ /* synthetic */ c60.a b(a aVar) {
            aVar.getClass();
            return null;
        }

        static /* bridge */ /* synthetic */ c e(a aVar) {
            aVar.getClass();
            return null;
        }

        public a f(String str, b bVar) {
            this.silentActionsMap.put(str, bVar);
            return this;
        }

        public i g() {
            return new i(this);
        }

        public a h(Class<? extends Activity> cls) {
            this.entryPointActivity = cls;
            return this;
        }
    }

    public interface b {
        void respondToSilentNotification(Context context, Bundle bundle);
    }

    public interface c {
    }

    public Class<? extends Activity> a() {
        return this.entryPointActivity;
    }

    public void b(Context context, Bundle bundle) {
        for (Map.Entry<String, b> entry : this.silentActions.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(bundle.getString("type", ""))) {
                entry.getValue().respondToSilentNotification(context, bundle);
            }
        }
    }

    private i(a aVar) {
        this.silentActions = q1.t();
        s.t(aVar.entryPointActivity, "RefUnifyMessagingConfig: You must provide an entryPointActivity");
        this.deepLinkEntryList = aVar.deepLinkEntryList;
        a.b(aVar);
        this.entryPointActivity = aVar.entryPointActivity;
        a.e(aVar);
        this.silentActions = aVar.silentActionsMap;
    }
}
