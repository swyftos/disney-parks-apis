package n60;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.common.base.p;
import com.google.common.collect.u0;
import com.google.common.collect.v0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class f {
    private List<Object> deepLinkEntryList;
    private Class<? extends Activity> entryPointActivity;
    private Map<String, b> silentActions;

    public static class a {
        private Class<? extends Activity> entryPointActivity;
        private List<Object> deepLinkEntryList = u0.h();
        private Map<String, b> silentActionsMap = v0.n();

        static /* bridge */ /* synthetic */ q60.a b(a aVar) {
            aVar.getClass();
            return null;
        }

        static /* bridge */ /* synthetic */ c e(a aVar) {
            aVar.getClass();
            return null;
        }

        public f f() {
            return new f(this);
        }

        public a g(Class<? extends Activity> cls) {
            this.entryPointActivity = cls;
            return this;
        }
    }

    public interface b {
        void a(Context context, Bundle bundle);
    }

    public interface c {
    }

    public Class<? extends Activity> a() {
        return this.entryPointActivity;
    }

    public void b(Context context, Bundle bundle) {
        for (Map.Entry<String, b> entry : this.silentActions.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(bundle.getString("type", ""))) {
                entry.getValue().a(context, bundle);
            }
        }
    }

    private f(a aVar) {
        this.silentActions = v0.n();
        p.t(aVar.entryPointActivity, "RefUnifyMessagingConfig: You must provide an entryPointActivity");
        this.deepLinkEntryList = aVar.deepLinkEntryList;
        a.b(aVar);
        this.entryPointActivity = aVar.entryPointActivity;
        a.e(aVar);
        this.silentActions = aVar.silentActionsMap;
    }
}
