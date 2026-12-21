package jp.tokyodisneyresort.portalapp;

import H8.p0;
import W4.AbstractC2002j;
import W4.InterfaceC1999g;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.disney.id.android.NotInitialized;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.google.firebase.messaging.FirebaseMessaging;
import dagger.android.DispatchingAndroidInjector;
import io.realm.M;
import java.util.TimeZone;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.di.modules.C3701e0;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p311xa.C5733n;
import p336z9.l;
import p337za.G;

/* JADX INFO: compiled from: OlcApplication.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 42\u00020\u00012\u00020\u0002:\u0004\u0015\u001d\u000e%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00060$R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/OlcApplication;", "Landroid/app/Application;", "LZ6/b;", "<init>", "()V", "Lza/G;", "u", "j", "o", "onCreate", "Ldagger/android/DispatchingAndroidInjector;", "", "i", "()Ldagger/android/DispatchingAndroidInjector;", "a", "Ldagger/android/DispatchingAndroidInjector;", "l", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "Lu7/a;", "b", "Lu7/a;", "k", "()Lu7/a;", "r", "(Lu7/a;)V", "applicationComponent", "Lz9/l;", "c", "Lz9/l;", "m", "()Lz9/l;", "s", "(Lz9/l;)V", "noticeSnackbarManager", "Ljp/tokyodisneyresort/portalapp/OlcApplication$c;", "d", "Ljp/tokyodisneyresort/portalapp/OlcApplication$c;", "bluetoothStateReceiver", "", "e", "Z", "isLocaleChanged", "Landroid/app/Activity;", "f", "Landroid/app/Activity;", "n", "()Landroid/app/Activity;", "t", "(Landroid/app/Activity;)V", "topActivity", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class OlcApplication extends Application implements Z6.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static OlcApplication f37713h;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public p269u7.a applicationComponent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public l noticeSnackbarManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private c bluetoothStateReceiver = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isLocaleChanged;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Activity topActivity;

    /* JADX INFO: compiled from: OlcApplication.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/OlcApplication$a;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "(Ljp/tokyodisneyresort/portalapp/OlcApplication;)V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivityDestroyed", "outState", "onActivitySaveInstanceState", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            C4448t.f(activity, "activity");
            if (OlcApplication.this.isLocaleChanged) {
                OlcApplication.this.isLocaleChanged = false;
                if (activity instanceof MainActivity) {
                    return;
                }
                Intent intent = new Intent(activity, (Class<?>) MainActivity.class);
                intent.addFlags(67108864);
                activity.startActivity(intent);
                activity.finish();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            C4448t.f(activity, "activity");
            if (C4448t.a(activity, OlcApplication.this.getTopActivity())) {
                OlcApplication.this.t(null);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C4448t.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            C4448t.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            C4448t.f(activity, "activity");
            C4448t.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C4448t.f(activity, "activity");
            OlcApplication.this.t(activity);
            if (activity instanceof p0) {
                OlcApplication.this.bluetoothStateReceiver.a(((p0) activity).d3());
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C4448t.f(activity, "activity");
        }
    }

    /* JADX INFO: compiled from: OlcApplication.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/OlcApplication$b;", "Landroid/content/BroadcastReceiver;", "<init>", "(Ljp/tokyodisneyresort/portalapp/OlcApplication;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4448t.f(context, "context");
            C4448t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -19011148) {
                    if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                        OlcApplication.this.isLocaleChanged = true;
                    }
                } else if (iHashCode == 502473491 && action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                    OlcApplication.this.j();
                }
            }
        }
    }

    /* JADX INFO: compiled from: OlcApplication.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/OlcApplication$c;", "Landroid/content/BroadcastReceiver;", "<init>", "(Ljp/tokyodisneyresort/portalapp/OlcApplication;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ljp/tokyodisneyresort/portalapp/ui/a;", "a", "Ljp/tokyodisneyresort/portalapp/ui/a;", "getRadioNodeAdvertiseManager", "()Ljp/tokyodisneyresort/portalapp/ui/a;", "(Ljp/tokyodisneyresort/portalapp/ui/a;)V", "radioNodeAdvertiseManager", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private jp.tokyodisneyresort.portalapp.ui.a radioNodeAdvertiseManager;

        public c() {
        }

        public final void a(jp.tokyodisneyresort.portalapp.ui.a aVar) {
            this.radioNodeAdvertiseManager = aVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            jp.tokyodisneyresort.portalapp.ui.a aVar;
            C4448t.f(context, "context");
            C4448t.f(intent, "intent");
            if (C4448t.a(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                if (intExtra == 13) {
                    jp.tokyodisneyresort.portalapp.ui.a aVar2 = this.radioNodeAdvertiseManager;
                    if (aVar2 != null) {
                        aVar2.k();
                        return;
                    }
                    return;
                }
                if (intExtra == 12) {
                    jp.tokyodisneyresort.portalapp.ui.a.Companion companion = jp.tokyodisneyresort.portalapp.ui.a.INSTANCE;
                    if (companion.e()) {
                        if ((Build.VERSION.SDK_INT < 31 || C5733n.k(OlcApplication.this, "android.permission.BLUETOOTH_ADVERTISE")) && (aVar = this.radioNodeAdvertiseManager) != null) {
                            aVar.i(companion.c());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.OlcApplication$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OlcApplication.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/OlcApplication$d;", "", "<init>", "()V", "Landroid/content/Context;", "a", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/OlcApplication;", "instance", "Ljp/tokyodisneyresort/portalapp/OlcApplication;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Context a() {
            OlcApplication olcApplication = OlcApplication.f37713h;
            if (olcApplication == null) {
                C4448t.w("instance");
                olcApplication = null;
            }
            Context applicationContext = olcApplication.getApplicationContext();
            C4448t.e(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OlcApplication.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/OlcApplication$e", "Lcom/disney/id/android/Q;", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements Q {
        e() {
        }

        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Tokyo"));
    }

    private final void o() {
        AbstractC2002j<String> token = FirebaseMessaging.getInstance().getToken();
        final Ka.l lVar = new Ka.l() { // from class: r7.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcApplication.p((String) obj);
            }
        };
        token.g(new InterfaceC1999g() { // from class: r7.e
            @Override // W4.InterfaceC1999g
            public final void onSuccess(Object obj) {
                OlcApplication.q(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(String str) {
        g.f51057a.B0(str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void u() {
        C4372g c4372g = C4372g.f46868a;
        c4372g.g(this);
        registerActivityLifecycleCallbacks(new BrazeActivityLifecycleCallbackListener(false, false, null, null, 15, null));
        c4372g.s();
        c4372g.n();
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return l();
    }

    public final p269u7.a k() {
        p269u7.a aVar = this.applicationComponent;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("applicationComponent");
        return null;
    }

    public final DispatchingAndroidInjector<Object> l() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("dispatchingAndroidInjector");
        return null;
    }

    public final l m() {
        l lVar = this.noticeSnackbarManager;
        if (lVar != null) {
            return lVar;
        }
        C4448t.w("noticeSnackbarManager");
        return null;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Activity getTopActivity() {
        return this.topActivity;
    }

    @Override // android.app.Application
    public void onCreate() throws NotInitialized, PackageManager.NameNotFoundException {
        super.onCreate();
        f37713h = this;
        j();
        b bVar = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        G g10 = G.f62060a;
        C5733n.w(this, bVar, intentFilter);
        c cVar = this.bluetoothStateReceiver;
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        C5733n.w(this, cVar, intentFilter2);
        r(p269u7.c.a().a(new C3701e0(this)).b());
        k().k(this);
        s(new l(this));
        g.f51057a.b0(this);
        R8.e.f10734a.h(this);
        M.p1(this);
        B0.f46809a.b(this);
        com.google.firebase.e.p(this);
        u();
        o();
        registerActivityLifecycleCallbacks(new a());
        n0.f46936a.a(A9.a.f329a, new e());
    }

    public final void r(p269u7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.applicationComponent = aVar;
    }

    public final void s(l lVar) {
        C4448t.f(lVar, "<set-?>");
        this.noticeSnackbarManager = lVar;
    }

    public final void t(Activity activity) {
        this.topActivity = activity;
    }
}
