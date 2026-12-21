package jp.tokyodisneyresort.portalapp.ui.user;

import A8.b;
import H8.p0;
import K8.Z;
import X8.RadioNodeAdvertiseEvent;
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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.U;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p246sa.n;
import p256t7.AbstractC4923d0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.C5612w3;
import p311xa.A0;
import p311xa.C5733n;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: NotificationSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0007*\u0001R\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "", "V4", "()Z", "U4", "T4", "W4", "Lza/G;", "h5", "j5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lt7/d0;", "E", "Lt7/d0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "P4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "G", "Lv8/d;", "Q4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "R4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NotificationSettingsStore;)V", "sharedStore", "Lw8/w3;", "I", "Lw8/w3;", "O4", "()Lw8/w3;", "setActionCreator", "(Lw8/w3;)V", "actionCreator", "Lsa/n;", "J", "Lza/k;", "S4", "()Lsa/n;", "transitionType", "V", "Z", "isEnableNotification", "jp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d", "W", "Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d;", "settingsReceiver", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationSettingsActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4923d0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public NotificationSettingsStore sharedStore;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public C5612w3 actionCreator;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private boolean isEnableNotification;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: ua.i
        @Override // Ka.a
        public final Object invoke() {
            return NotificationSettingsActivity.i5(this.f56753a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final d settingsReceiver = new d();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NotificationSettingsActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lsa/n;)Landroid/content/Intent;", "", "KEY_TRANSITION_TYPE", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TOKEN", "ERROR_TAG_REQUEST_OPT_IN_REFERENCE_UPDATE", "", "LOCATION_PERMISSION_REQUEST_CODE", "I", "BLUETOOTH_ADVERTISE_PERMISSION_REQUEST_CODE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) NotificationSettingsActivity.class);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NotificationSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotificationSettingsActivity f46564b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46565a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46566b;

            public a(View view, c cVar) {
                this.f46565a = view;
                this.f46566b = cVar;
            }

            public final void a(Long l10) {
                this.f46565a.setOnClickListener(this.f46566b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.f46563a = view;
            this.f46564b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            AbstractC4923d0 abstractC4923d0 = null;
            this.f46563a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46563a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46563a, this)));
            NotificationSettingsActivity notificationSettingsActivity = this.f46564b;
            AbstractC4923d0 abstractC4923d1 = notificationSettingsActivity.binding;
            if (abstractC4923d1 == null) {
                C4448t.w("binding");
            } else {
                abstractC4923d0 = abstractC4923d1;
            }
            notificationSettingsActivity.isEnableNotification = abstractC4923d0.f53250G.isChecked();
            this.f46564b.Q4().b(new ActionCreate[]{this.f46564b.O4().c(this.f46564b.isEnableNotification)}, v.FULL_SCREEN, "error_tag_request_opt_in_reference_update");
        }
    }

    /* JADX INFO: compiled from: NotificationSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/user/NotificationSettingsActivity$d", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4448t.f(context, "context");
            C4448t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        NotificationSettingsActivity.this.j5();
                    }
                } else if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    NotificationSettingsActivity.this.j5();
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotificationSettingsActivity f46569b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f46571b;

            public a(View view, e eVar) {
                this.f46570a = view;
                this.f46571b = eVar;
            }

            public final void a(Long l10) {
                this.f46570a.setOnClickListener(this.f46571b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public e(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.f46568a = view;
            this.f46569b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46568a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46568a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46568a, this)));
            if (androidx.core.app.a.q(this.f46569b, "android.permission.BLUETOOTH_ADVERTISE")) {
                androidx.core.app.a.o(this.f46569b, new String[]{"android.permission.BLUETOOTH_ADVERTISE"}, 1002);
            } else {
                U.a(this.f46569b);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotificationSettingsActivity f46573b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f46575b;

            public a(View view, f fVar) {
                this.f46574a = view;
                this.f46575b = fVar;
            }

            public final void a(Long l10) {
                this.f46574a.setOnClickListener(this.f46575b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, NotificationSettingsActivity notificationSettingsActivity) {
            this.f46572a = view;
            this.f46573b = notificationSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46572a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46572a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46572a, this)));
            if (androidx.core.app.a.q(this.f46573b, "android.permission.ACCESS_FINE_LOCATION")) {
                androidx.core.app.a.o(this.f46573b, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1001);
            } else {
                U.a(this.f46573b);
            }
        }
    }

    private final n S4() {
        return (n) this.transitionType.getValue();
    }

    private final boolean T4() {
        return C5733n.k(this, "android.permission.ACCESS_FINE_LOCATION");
    }

    private final boolean U4() {
        if (Build.VERSION.SDK_INT >= 31) {
            return C5733n.k(this, "android.permission.BLUETOOTH_ADVERTISE");
        }
        return true;
    }

    private final boolean V4() {
        BluetoothAdapter adapter;
        Object systemService = getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
            return false;
        }
        return adapter.isEnabled();
    }

    private final boolean W4() {
        Object systemService = getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(final NotificationSettingsActivity notificationSettingsActivity, final A8.b it) {
        C4448t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C4448t.a(errorTag, "error_tag_request_token")) {
            Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ua.o
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return NotificationSettingsActivity.b5(it, notificationSettingsActivity, (Z.a) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: ua.p
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.c5(this.f56762a);
                }
            });
            zB.L(notificationSettingsActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C4448t.a(errorTag, "error_tag_request_opt_in_reference_update")) {
            AbstractC4923d0 abstractC4923d0 = notificationSettingsActivity.binding;
            if (abstractC4923d0 == null) {
                C4448t.w("binding");
                abstractC4923d0 = null;
            }
            abstractC4923d0.f53250G.setChecked(!notificationSettingsActivity.isEnableNotification);
            Throwable error = it.getError();
            Ka.a aVar = new Ka.a() { // from class: ua.q
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.d5();
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: ua.r
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.Y4(this.f56763a, it);
                }
            };
            N n10 = N.DIALOG;
            String string = notificationSettingsActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(notificationSettingsActivity, error, aVar, aVar2, n10, string, false, 64, null);
        } else {
            Throwable error2 = it.getError();
            Ka.a aVar3 = new Ka.a() { // from class: ua.s
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.Z4();
                }
            };
            Ka.a aVar4 = new Ka.a() { // from class: ua.j
                @Override // Ka.a
                public final Object invoke() {
                    return NotificationSettingsActivity.a5(this.f56754a, it);
                }
            };
            N n11 = N.DIALOG;
            String string2 = notificationSettingsActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.s(notificationSettingsActivity, error2, aVar3, aVar4, n11, string2, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(NotificationSettingsActivity notificationSettingsActivity, A8.b bVar) {
        p283v8.d dVarQ4 = notificationSettingsActivity.Q4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarQ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(NotificationSettingsActivity notificationSettingsActivity, A8.b bVar) {
        p283v8.d dVarQ4 = notificationSettingsActivity.Q4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarQ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(A8.b bVar, NotificationSettingsActivity notificationSettingsActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(bVar.getError(), notificationSettingsActivity, false, null, 6, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(NotificationSettingsActivity notificationSettingsActivity) {
        notificationSettingsActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(NotificationSettingsActivity notificationSettingsActivity, RadioNodeTokenRealmObject it) {
        C4448t.f(it, "it");
        AbstractC4923d0 abstractC4923d0 = notificationSettingsActivity.binding;
        if (abstractC4923d0 == null) {
            C4448t.w("binding");
            abstractC4923d0 = null;
        }
        abstractC4923d0.f53250G.setChecked(it.In());
        if (it.In()) {
            W8.a.f12775a.b(new RadioNodeAdvertiseEvent(true, it.Gn()));
        } else {
            W8.a.f12775a.b(new RadioNodeAdvertiseEvent(false, null, 2, null));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(NotificationSettingsActivity notificationSettingsActivity, boolean z10) {
        AbstractC4923d0 abstractC4923d0 = notificationSettingsActivity.binding;
        if (abstractC4923d0 == null) {
            C4448t.w("binding");
            abstractC4923d0 = null;
        }
        abstractC4923d0.f53250G.setChecked(notificationSettingsActivity.isEnableNotification);
        p283v8.d.c(notificationSettingsActivity.Q4(), new ActionCreate[]{notificationSettingsActivity.O4().e(notificationSettingsActivity.isEnableNotification), notificationSettingsActivity.O4().b()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(NotificationSettingsActivity notificationSettingsActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            notificationSettingsActivity.v4(notificationSettingsActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            notificationSettingsActivity.q();
        }
        return G.f62060a;
    }

    private final void h5() {
        AbstractC4923d0 abstractC4923d0 = null;
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC4923d0 abstractC4923d1 = this.binding;
            if (abstractC4923d1 == null) {
                C4448t.w("binding");
                abstractC4923d1 = null;
            }
            abstractC4923d1.f53255x.setText(getString(R$string.label_configuration_notification_app_bluetooth_off_message));
            AbstractC4923d0 abstractC4923d2 = this.binding;
            if (abstractC4923d2 == null) {
                C4448t.w("binding");
            } else {
                abstractC4923d0 = abstractC4923d2;
            }
            TextView appPermissionSetting = abstractC4923d0.f53256y;
            C4448t.e(appPermissionSetting, "appPermissionSetting");
            appPermissionSetting.setOnClickListener(new e(appPermissionSetting, this));
            return;
        }
        AbstractC4923d0 abstractC4923d3 = this.binding;
        if (abstractC4923d3 == null) {
            C4448t.w("binding");
            abstractC4923d3 = null;
        }
        abstractC4923d3.f53255x.setText(getString(R$string.label_configuration_notification_app_location_off_message));
        AbstractC4923d0 abstractC4923d4 = this.binding;
        if (abstractC4923d4 == null) {
            C4448t.w("binding");
        } else {
            abstractC4923d0 = abstractC4923d4;
        }
        TextView appPermissionSetting2 = abstractC4923d0.f53256y;
        C4448t.e(appPermissionSetting2, "appPermissionSetting");
        appPermissionSetting2.setOnClickListener(new f(appPermissionSetting2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n i5(NotificationSettingsActivity notificationSettingsActivity) {
        Serializable serializableExtra = notificationSettingsActivity.getIntent().getSerializableExtra("key_transition_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        return (n) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j5() {
        int i10;
        AbstractC4923d0 abstractC4923d0 = null;
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC4923d0 abstractC4923d1 = this.binding;
            if (abstractC4923d1 == null) {
                C4448t.w("binding");
                abstractC4923d1 = null;
            }
            TextView deviceSettingOffMessage = abstractC4923d1.f53247D;
            C4448t.e(deviceSettingOffMessage, "deviceSettingOffMessage");
            deviceSettingOffMessage.setVisibility(!V4() ? 0 : 8);
            AbstractC4923d0 abstractC4923d2 = this.binding;
            if (abstractC4923d2 == null) {
                C4448t.w("binding");
                abstractC4923d2 = null;
            }
            abstractC4923d2.f53247D.setText(getString(R$string.label_configuration_notification_device_bluetooth_off_message));
            AbstractC4923d0 abstractC4923d3 = this.binding;
            if (abstractC4923d3 == null) {
                C4448t.w("binding");
            } else {
                abstractC4923d0 = abstractC4923d3;
            }
            Group appPermissionGroup = abstractC4923d0.f53254w;
            C4448t.e(appPermissionGroup, "appPermissionGroup");
            appPermissionGroup.setVisibility(U4() ? 8 : 0);
            return;
        }
        AbstractC4923d0 abstractC4923d4 = this.binding;
        if (abstractC4923d4 == null) {
            C4448t.w("binding");
            abstractC4923d4 = null;
        }
        TextView deviceSettingOffMessage2 = abstractC4923d4.f53247D;
        C4448t.e(deviceSettingOffMessage2, "deviceSettingOffMessage");
        deviceSettingOffMessage2.setVisibility(!V4() || !W4() ? 0 : 8);
        AbstractC4923d0 abstractC4923d5 = this.binding;
        if (abstractC4923d5 == null) {
            C4448t.w("binding");
            abstractC4923d5 = null;
        }
        TextView textView = abstractC4923d5.f53247D;
        if (V4() || !W4()) {
            i10 = (!V4() || W4()) ? R$string.label_configuration_notification_device_location_and_bluetooth_off_message : R$string.label_configuration_notification_device_location_off_message;
        } else {
            i10 = R$string.label_configuration_notification_device_bluetooth_off_message;
        }
        textView.setText(i10);
        AbstractC4923d0 abstractC4923d6 = this.binding;
        if (abstractC4923d6 == null) {
            C4448t.w("binding");
        } else {
            abstractC4923d0 = abstractC4923d6;
        }
        Group appPermissionGroup2 = abstractC4923d0.f53254w;
        C4448t.e(appPermissionGroup2, "appPermissionGroup");
        appPermissionGroup2.setVisibility(T4() ? 8 : 0);
    }

    public final C5612w3 O4() {
        C5612w3 c5612w3 = this.actionCreator;
        if (c5612w3 != null) {
            return c5612w3;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> P4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d Q4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final NotificationSettingsStore R4() {
        NotificationSettingsStore notificationSettingsStore = this.sharedStore;
        if (notificationSettingsStore != null) {
            return notificationSettingsStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4923d0 abstractC4923d0 = this.binding;
        if (abstractC4923d0 == null) {
            C4448t.w("binding");
            abstractC4923d0 = null;
        }
        ConstraintLayout container = abstractC4923d0.f53245B;
        C4448t.e(container, "container");
        return container;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return P4();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        S4().a(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        S4().c(this);
        this.binding = (AbstractC4923d0) androidx.databinding.f.g(this, R$layout.activity_notification_settings);
        h5();
        AbstractC4923d0 abstractC4923d0 = this.binding;
        if (abstractC4923d0 == null) {
            C4448t.w("binding");
            abstractC4923d0 = null;
        }
        OlcToolbar toolbar = abstractC4923d0.f53252I;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC4923d0 abstractC4923d1 = this.binding;
        if (abstractC4923d1 == null) {
            C4448t.w("binding");
            abstractC4923d1 = null;
        }
        SwitchCompat notificationSwitch = abstractC4923d1.f53250G;
        C4448t.e(notificationSwitch, "notificationSwitch");
        notificationSwitch.setOnClickListener(new c(notificationSwitch, this));
        A0.z(R4().D(), this, new Ka.l() { // from class: ua.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.e5(this.f56756a, (RadioNodeTokenRealmObject) obj);
            }
        });
        A0.z(R4().E(), this, new Ka.l() { // from class: ua.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.f5(this.f56757a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(R4().f(), this, new Ka.l() { // from class: ua.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.g5(this.f56758a, (RequestStatus) obj);
            }
        });
        A0.z(R4().a(), this, new Ka.l() { // from class: ua.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NotificationSettingsActivity.X4(this.f56759a, (b) obj);
            }
        });
        Q4().b(new ActionCreate[]{O4().d()}, v.FULL_SCREEN, "error_tag_request_token");
        p243s7.U.x1(W2(), "NotificationSetting", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.NOTIFICATIONS_SETTING);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.settingsReceiver);
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        Integer numE;
        C4448t.f(permissions2, "permissions");
        C4448t.f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 1001 || requestCode == 1002) {
            if (requestCode == 1001 && (numE = C4416j.E(grantResults)) != null && numE.intValue() == 0) {
                C4372g.f46868a.h();
            }
            AbstractC4923d0 abstractC4923d0 = this.binding;
            if (abstractC4923d0 == null) {
                C4448t.w("binding");
                abstractC4923d0 = null;
            }
            Group appPermissionGroup = abstractC4923d0.f53254w;
            C4448t.e(appPermissionGroup, "appPermissionGroup");
            Integer numE2 = C4416j.E(grantResults);
            appPermissionGroup.setVisibility(numE2 == null || numE2.intValue() != 0 ? 0 : 8);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        j5();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        registerReceiver(this.settingsReceiver, intentFilter);
    }
}
