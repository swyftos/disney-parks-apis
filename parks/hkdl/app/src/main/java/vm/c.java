package vm;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.e0;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lvm/c;", "", "<init>", "()V", "Lwm/a;", "b", "()Lwm/a;", "Ltm/a;", "a", "()Ltm/a;", "Lxm/a;", "c", "()Lxm/a;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"vm/c$a", "Ltm/a;", "Landroidx/lifecycle/e0;", "owner", "", "onCreate", "(Landroidx/lifecycle/e0;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements tm.a {
        a() {
        }

        public void onCreate(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        public void onDestroy(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        public void onPause(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        public void onResume(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        public void onStart(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        public void onStop(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"vm/c$b", "Lwm/a;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "a", "(Landroid/content/Context;Landroid/content/Intent;Lcom/disney/wdpro/aligator/c;)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements wm.a {
        b() {
        }

        @Override // wm.a
        public void a(Context context, Intent intent, com.disney.wdpro.aligator.c navigator) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
        }
    }

    /* JADX INFO: renamed from: vm.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"vm/c$c", "Lxm/a;", "", "a", "()V", "", "from", "", "data", "", "b", "(Ljava/lang/String;Ljava/util/Map;)Z", "token", "c", "(Ljava/lang/String;)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0139c implements xm.a {
        C0139c() {
        }

        @Override // xm.a
        public void a() {
        }

        @Override // xm.a
        public boolean b(String from, Map<String, String> data) {
            return false;
        }

        @Override // xm.a
        public void c(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
        }
    }

    @Singleton
    public final tm.a a() {
        return new a();
    }

    @Singleton
    public final wm.a b() {
        return new b();
    }

    @Singleton
    public final xm.a c() {
        return new C0139c();
    }
}
