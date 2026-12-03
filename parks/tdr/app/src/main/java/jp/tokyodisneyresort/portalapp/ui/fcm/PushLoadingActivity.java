package jp.tokyodisneyresort.portalapp.ui.fcm;

import B8.b;
import I8.q0;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LoadingAnimationView;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1837t3;
import p079za.G;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: PushLoadingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001d\u0010*\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010-\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PushLoadingActivity;", "LI8/q0;", "<init>", "()V", "Lza/G;", "O4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lw8/d;", "F", "Lw8/d;", "F4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "J4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;)V", "sharedStore", "Lx8/t3;", "H", "Lx8/t3;", "I4", "()Lx8/t3;", "setSharedActionCreator", "(Lx8/t3;)V", "sharedActionCreator", "", "I", "Lza/k;", "H4", "()Ljava/lang/String;", "receiptNo", "J", "G4", "hotelCodeValue", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PushLoadingActivity extends q0 {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public PushLoadingScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public C1837t3 sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k receiptNo = l.a(new Ka.a() { // from class: g9.b
        @Override // Ka.a
        public final Object invoke() {
            return PushLoadingActivity.N4(this.a);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k hotelCodeValue = l.a(new Ka.a() { // from class: g9.c
        @Override // Ka.a
        public final Object invoke() {
            return PushLoadingActivity.K4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PushLoadingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PushLoadingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "receiptNo", "hotelCodeValue", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String receiptNo, String hotelCodeValue) {
            C1346t.f(context, "context");
            C1346t.f(receiptNo, "receiptNo");
            C1346t.f(hotelCodeValue, "hotelCodeValue");
            Intent intent = new Intent(context, (Class<?>) PushLoadingActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("key_online_check_in_receipt_no", receiptNo);
            intent.putExtra("key_online_check_in_hotel_code", hotelCodeValue);
            return intent;
        }

        private Companion() {
        }
    }

    private final String G4() {
        return (String) this.hotelCodeValue.getValue();
    }

    private final String H4() {
        return (String) this.receiptNo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String K4(PushLoadingActivity pushLoadingActivity) {
        return pushLoadingActivity.getIntent().getStringExtra("key_online_check_in_hotel_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G L4(PushLoadingActivity pushLoadingActivity, SmartKeyRealmObject smartKeyRealmObject) {
        if (smartKeyRealmObject != null) {
            pushLoadingActivity.startActivityForResult(OnlineCheckInActivity.INSTANCE.a(pushLoadingActivity, smartKeyRealmObject.getId(), null), 1201);
        }
        pushLoadingActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G M4(PushLoadingActivity pushLoadingActivity, b it) {
        C1346t.f(it, "it");
        pushLoadingActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String N4(PushLoadingActivity pushLoadingActivity) {
        return pushLoadingActivity.getIntent().getStringExtra("key_online_check_in_receipt_no");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void O4() {
        String strH4 = H4();
        String strG4 = G4();
        if (strH4 == null || strG4 == null) {
            finish();
            return;
        }
        d dVarF4 = F4();
        C1837t3 c1837t3I4 = I4();
        Context baseContext = getBaseContext();
        C1346t.e(baseContext, "getBaseContext(...)");
        d.c(dVarF4, new ActionCreate[]{c1837t3I4.c(baseContext, strH4, strG4)}, null, null, 6, null);
    }

    public final d F4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1837t3 I4() {
        C1837t3 c1837t3 = this.sharedActionCreator;
        if (c1837t3 != null) {
            return c1837t3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PushLoadingScreenStore J4() {
        PushLoadingScreenStore pushLoadingScreenStore = this.sharedStore;
        if (pushLoadingScreenStore != null) {
            return pushLoadingScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_loading_blur);
        ((LoadingAnimationView) findViewById(R.id.loading_view)).c();
        C1960z0.B(J4().C(), this, new Ka.l() { // from class: g9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PushLoadingActivity.L4(this.a, (SmartKeyRealmObject) obj);
            }
        });
        C1960z0.z(J4().a(), this, new Ka.l() { // from class: g9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PushLoadingActivity.M4(this.a, (b) obj);
            }
        });
        O4();
        X2().K0(getIntent());
    }
}
