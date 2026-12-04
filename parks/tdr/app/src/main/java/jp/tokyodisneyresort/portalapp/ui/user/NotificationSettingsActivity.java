package jp.tokyodisneyresort.portalapp.ui.user;

import B8.b;
import I8.q0;
import L8.Y;
import U7.C1936n;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import Y8.RadioNodeAdvertiseEvent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.S;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.W2;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.d0;

/* JADX INFO: compiled from: NotificationSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0007*\u0001R\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "", "X4", "()Z", "W4", "V4", "Y4", "Lza/G;", "j5", "l5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lx7/d0;", "F", "Lx7/d0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "G", "Ldagger/android/DispatchingAndroidInjector;", "R4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "H", "Lw8/d;", "S4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "T4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;)V", "sharedStore", "Lx8/W2;", "J", "Lx8/W2;", "Q4", "()Lx8/W2;", "setActionCreator", "(Lx8/W2;)V", "actionCreator", "Lta/n;", "V", "Lza/k;", "U4", "()Lta/n;", "transitionType", "W", "Z", "isEnableNotification", "jp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d", "X", "Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d;", "settingsReceiver", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class NotificationSettingsActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private d0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public NotificationSettingsStore sharedStore;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public W2 actionCreator;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean isEnableNotification;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: va.i
        @Override // Ka.a
        public final Object invoke() {
            return NotificationSettingsActivity.k5(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final d settingsReceiver = new d();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NotificationSettingsActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lta/n;)Landroid/content/Intent;", "", "KEY_TRANSITION_TYPE", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TOKEN", "ERROR_TAG_REQUEST_OPT_IN_REFERENCE_UPDATE", "", "LOCATION_PERMISSION_REQUEST_CODE", "I", "BLUETOOTH_ADVERTISE_PERMISSION_REQUEST_CODE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i, Object obj) {
            if ((i & 2) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) NotificationSettingsActivity.class);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NotificationSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ NotificationSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public c(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.a = view;
            this.b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            d0 d0Var = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            NotificationSettingsActivity notificationSettingsActivity = this.b;
            d0 d0Var2 = notificationSettingsActivity.binding;
            if (d0Var2 == null) {
                C1346t.w("binding");
            } else {
                d0Var = d0Var2;
            }
            notificationSettingsActivity.isEnableNotification = d0Var.G.isChecked();
            this.b.S4().b(new ActionCreate[]{this.b.Q4().c(this.b.isEnableNotification)}, u.FULL_SCREEN, "error_tag_request_opt_in_reference_update");
        }
    }

    /* JADX INFO: compiled from: NotificationSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1346t.f(context, "context");
            C1346t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        NotificationSettingsActivity.this.l5();
                    }
                } else if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    NotificationSettingsActivity.this.l5();
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ NotificationSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public e(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.a = view;
            this.b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (androidx.core.app.a.q(this.b, "android.permission.BLUETOOTH_ADVERTISE")) {
                androidx.core.app.a.o(this.b, new String[]{"android.permission.BLUETOOTH_ADVERTISE"}, 1002);
            } else {
                S.a(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ NotificationSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.a = view;
            this.b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (androidx.core.app.a.q(this.b, "android.permission.ACCESS_FINE_LOCATION")) {
                androidx.core.app.a.o(this.b, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1001);
            } else {
                S.a(this.b);
            }
        }
    }

    private final n U4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean V4() {
        return C1936n.l(this, "android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean W4() {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1936n.l(this, "android.permission.BLUETOOTH_ADVERTISE");
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean X4() {
        BluetoothAdapter adapter;
        Object systemService = getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
            return false;
        }
        return adapter.isEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean Y4() {
        Object systemService = getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Z4(final NotificationSettingsActivity notificationSettingsActivity, final B8.b it) {
        C1346t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C1346t.a(errorTag, "error_tag_request_token")) {
            Y yB = Y.INSTANCE.b(new Ka.l() { // from class: va.o
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return NotificationSettingsActivity.d5(it, notificationSettingsActivity, (Y.a) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: va.p
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.e5(this.a);
                }
            });
            yB.N(notificationSettingsActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1346t.a(errorTag, "error_tag_request_opt_in_reference_update")) {
            d0 d0Var = notificationSettingsActivity.binding;
            if (d0Var == null) {
                C1346t.w("binding");
                d0Var = null;
            }
            d0Var.G.setChecked(!notificationSettingsActivity.isEnableNotification);
            Throwable error = it.getError();
            Ka.a aVar = new Ka.a() { // from class: va.q
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.f5();
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: va.r
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.a5(this.a, it);
                }
            };
            L l = L.DIALOG;
            String string = notificationSettingsActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(notificationSettingsActivity, error, aVar, aVar2, l, string, false, 64, null);
        } else {
            Throwable error2 = it.getError();
            Ka.a aVar3 = new Ka.a() { // from class: va.s
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.b5();
                }
            };
            Ka.a aVar4 = new Ka.a() { // from class: va.j
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.c5(this.a, it);
                }
            };
            L l2 = L.DIALOG;
            String string2 = notificationSettingsActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.s(notificationSettingsActivity, error2, aVar3, aVar4, l2, string2, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(NotificationSettingsActivity notificationSettingsActivity, B8.b bVar) {
        p066w8.d dVarS4 = notificationSettingsActivity.S4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarS4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(NotificationSettingsActivity notificationSettingsActivity, B8.b bVar) {
        p066w8.d dVarS4 = notificationSettingsActivity.S4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarS4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G d5(B8.b bVar, NotificationSettingsActivity notificationSettingsActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(bVar.getError(), notificationSettingsActivity, false, null, 6, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(NotificationSettingsActivity notificationSettingsActivity) {
        notificationSettingsActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(NotificationSettingsActivity notificationSettingsActivity, RadioNodeTokenRealmObject it) {
        C1346t.f(it, "it");
        d0 d0Var = notificationSettingsActivity.binding;
        if (d0Var == null) {
            C1346t.w("binding");
            d0Var = null;
        }
        d0Var.G.setChecked(it.cn());
        if (it.cn()) {
            X8.a.a.b(new RadioNodeAdvertiseEvent(true, it.an()));
        } else {
            X8.a.a.b(new RadioNodeAdvertiseEvent(false, null, 2, null));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(NotificationSettingsActivity notificationSettingsActivity, boolean z) {
        d0 d0Var = notificationSettingsActivity.binding;
        if (d0Var == null) {
            C1346t.w("binding");
            d0Var = null;
        }
        d0Var.G.setChecked(notificationSettingsActivity.isEnableNotification);
        p066w8.d.c(notificationSettingsActivity.S4(), new ActionCreate[]{notificationSettingsActivity.Q4().e(notificationSettingsActivity.isEnableNotification), notificationSettingsActivity.Q4().b()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(NotificationSettingsActivity notificationSettingsActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            notificationSettingsActivity.x4(notificationSettingsActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            notificationSettingsActivity.o();
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j5() {
        d0 d0Var = null;
        if (Build.VERSION.SDK_INT >= 31) {
            d0 d0Var2 = this.binding;
            if (d0Var2 == null) {
                C1346t.w("binding");
                d0Var2 = null;
            }
            d0Var2.x.setText(getString(R.string.label_configuration_notification_app_bluetooth_off_message));
            d0 d0Var3 = this.binding;
            if (d0Var3 == null) {
                C1346t.w("binding");
            } else {
                d0Var = d0Var3;
            }
            TextView appPermissionSetting = d0Var.y;
            C1346t.e(appPermissionSetting, "appPermissionSetting");
            appPermissionSetting.setOnClickListener(new e(appPermissionSetting, this));
            return;
        }
        d0 d0Var4 = this.binding;
        if (d0Var4 == null) {
            C1346t.w("binding");
            d0Var4 = null;
        }
        d0Var4.x.setText(getString(R.string.label_configuration_notification_app_location_off_message));
        d0 d0Var5 = this.binding;
        if (d0Var5 == null) {
            C1346t.w("binding");
        } else {
            d0Var = d0Var5;
        }
        TextView appPermissionSetting2 = d0Var.y;
        C1346t.e(appPermissionSetting2, "appPermissionSetting");
        appPermissionSetting2.setOnClickListener(new f(appPermissionSetting2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n k5(NotificationSettingsActivity notificationSettingsActivity) {
        Serializable serializableExtra = notificationSettingsActivity.getIntent().getSerializableExtra("key_transition_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        return (n) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l5() {
        int i;
        d0 d0Var = null;
        if (Build.VERSION.SDK_INT >= 31) {
            d0 d0Var2 = this.binding;
            if (d0Var2 == null) {
                C1346t.w("binding");
                d0Var2 = null;
            }
            TextView deviceSettingOffMessage = d0Var2.D;
            C1346t.e(deviceSettingOffMessage, "deviceSettingOffMessage");
            deviceSettingOffMessage.setVisibility(!X4() ? 0 : 8);
            d0 d0Var3 = this.binding;
            if (d0Var3 == null) {
                C1346t.w("binding");
                d0Var3 = null;
            }
            d0Var3.D.setText(getString(R.string.label_configuration_notification_device_bluetooth_off_message));
            d0 d0Var4 = this.binding;
            if (d0Var4 == null) {
                C1346t.w("binding");
            } else {
                d0Var = d0Var4;
            }
            Group appPermissionGroup = d0Var.w;
            C1346t.e(appPermissionGroup, "appPermissionGroup");
            appPermissionGroup.setVisibility(W4() ? 8 : 0);
            return;
        }
        d0 d0Var5 = this.binding;
        if (d0Var5 == null) {
            C1346t.w("binding");
            d0Var5 = null;
        }
        TextView deviceSettingOffMessage2 = d0Var5.D;
        C1346t.e(deviceSettingOffMessage2, "deviceSettingOffMessage");
        deviceSettingOffMessage2.setVisibility(!X4() || !Y4() ? 0 : 8);
        d0 d0Var6 = this.binding;
        if (d0Var6 == null) {
            C1346t.w("binding");
            d0Var6 = null;
        }
        TextView textView = d0Var6.D;
        if (X4() || !Y4()) {
            i = (!X4() || Y4()) ? R.string.label_configuration_notification_device_location_and_bluetooth_off_message : R.string.label_configuration_notification_device_location_off_message;
        } else {
            i = R.string.label_configuration_notification_device_bluetooth_off_message;
        }
        textView.setText(i);
        d0 d0Var7 = this.binding;
        if (d0Var7 == null) {
            C1346t.w("binding");
        } else {
            d0Var = d0Var7;
        }
        Group appPermissionGroup2 = d0Var.w;
        C1346t.e(appPermissionGroup2, "appPermissionGroup");
        appPermissionGroup2.setVisibility(V4() ? 8 : 0);
    }

    public final W2 Q4() {
        W2 w2 = this.actionCreator;
        if (w2 != null) {
            return w2;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> R4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final p066w8.d S4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final NotificationSettingsStore T4() {
        NotificationSettingsStore notificationSettingsStore = this.sharedStore;
        if (notificationSettingsStore != null) {
            return notificationSettingsStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        d0 d0Var = this.binding;
        if (d0Var == null) {
            C1346t.w("binding");
            d0Var = null;
        }
        ConstraintLayout container = d0Var.B;
        C1346t.e(container, "container");
        return container;
    }

    public dagger.android.a<Object> f() {
        return R4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U4().a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        U4().c(this);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_notification_settings);
        j5();
        d0 d0Var = this.binding;
        d0 d0Var2 = null;
        if (d0Var == null) {
            C1346t.w("binding");
            d0Var = null;
        }
        OlcToolbar toolbar = d0Var.I;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        d0 d0Var3 = this.binding;
        if (d0Var3 == null) {
            C1346t.w("binding");
        } else {
            d0Var2 = d0Var3;
        }
        SwitchCompat notificationSwitch = d0Var2.G;
        C1346t.e(notificationSwitch, "notificationSwitch");
        notificationSwitch.setOnClickListener(new c(notificationSwitch, this));
        C1960z0.z(T4().D(), this, new Ka.l() { // from class: va.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.g5(this.a, (RadioNodeTokenRealmObject) obj);
            }
        });
        C1960z0.z(T4().E(), this, new Ka.l() { // from class: va.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.h5(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(T4().f(), this, new Ka.l() { // from class: va.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.i5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(T4().a(), this, new Ka.l() { // from class: va.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.Z4(this.a, (b) obj);
            }
        });
        S4().b(new ActionCreate[]{Q4().d()}, u.FULL_SCREEN, "error_tag_request_token");
        X2().w1("NotificationSetting");
        w7.d.a.k(this, w7.b.J0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.settingsReceiver);
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        Integer numE;
        C1346t.f(permissions2, "permissions");
        C1346t.f(grantResults, "grantResults");
        super/*androidx.fragment.app.u*/.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 1001 || requestCode == 1002) {
            if (requestCode == 1001 && (numE = C1314j.E(grantResults)) != null && numE.intValue() == 0) {
                C1277e.a.h();
            }
            d0 d0Var = this.binding;
            if (d0Var == null) {
                C1346t.w("binding");
                d0Var = null;
            }
            Group appPermissionGroup = d0Var.w;
            C1346t.e(appPermissionGroup, "appPermissionGroup");
            Integer numE2 = C1314j.E(grantResults);
            appPermissionGroup.setVisibility(numE2 == null || numE2.intValue() != 0 ? 0 : 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        l5();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        registerReceiver(this.settingsReceiver, intentFilter);
    }
}
