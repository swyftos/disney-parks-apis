package jp.tokyodisneyresort.portalapp.ui.fcm;

import A8.b;
import H8.p0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LoadingAnimationView;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.T3;
import p311xa.A0;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PushLoadingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001d\u0010*\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010-\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PushLoadingActivity;", "LH8/p0;", "<init>", "()V", "Lza/G;", "M4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lv8/d;", "E", "Lv8/d;", "D4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "H4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PushLoadingScreenStore;)V", "sharedStore", "Lw8/T3;", "G", "Lw8/T3;", "G4", "()Lw8/T3;", "setSharedActionCreator", "(Lw8/T3;)V", "sharedActionCreator", "", "H", "Lza/k;", "F4", "()Ljava/lang/String;", "receiptNo", "I", "E4", "hotelCodeValue", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushLoadingActivity extends p0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PushLoadingScreenStore sharedStore;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public T3 sharedActionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k receiptNo = l.a(new Ka.a() { // from class: f9.b
        @Override // Ka.a
        public final Object invoke() {
            return PushLoadingActivity.L4(this.f33390a);
        }
    });

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k hotelCodeValue = l.a(new Ka.a() { // from class: f9.c
        @Override // Ka.a
        public final Object invoke() {
            return PushLoadingActivity.I4(this.f33391a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PushLoadingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PushLoadingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "receiptNo", "hotelCodeValue", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String receiptNo, String hotelCodeValue) {
            C4448t.f(context, "context");
            C4448t.f(receiptNo, "receiptNo");
            C4448t.f(hotelCodeValue, "hotelCodeValue");
            Intent intent = new Intent(context, (Class<?>) PushLoadingActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("key_online_check_in_receipt_no", receiptNo);
            intent.putExtra("key_online_check_in_hotel_code", hotelCodeValue);
            return intent;
        }

        private Companion() {
        }
    }

    private final String E4() {
        return (String) this.hotelCodeValue.getValue();
    }

    private final String F4() {
        return (String) this.receiptNo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I4(PushLoadingActivity pushLoadingActivity) {
        return pushLoadingActivity.getIntent().getStringExtra("key_online_check_in_hotel_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(PushLoadingActivity pushLoadingActivity, SmartKeyRealmObject smartKeyRealmObject) {
        if (smartKeyRealmObject != null) {
            pushLoadingActivity.startActivityForResult(OnlineCheckInActivity.INSTANCE.a(pushLoadingActivity, smartKeyRealmObject.getId(), null), 1201);
        }
        pushLoadingActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(PushLoadingActivity pushLoadingActivity, b it) {
        C4448t.f(it, "it");
        pushLoadingActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String L4(PushLoadingActivity pushLoadingActivity) {
        return pushLoadingActivity.getIntent().getStringExtra("key_online_check_in_receipt_no");
    }

    private final void M4() {
        String strF4 = F4();
        String strE4 = E4();
        if (strF4 == null || strE4 == null) {
            finish();
            return;
        }
        d dVarD4 = D4();
        T3 t3G4 = G4();
        Context baseContext = getBaseContext();
        C4448t.e(baseContext, "getBaseContext(...)");
        d.c(dVarD4, new ActionCreate[]{t3G4.c(baseContext, strF4, strE4)}, null, null, 6, null);
    }

    public final d D4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final T3 G4() {
        T3 t10 = this.sharedActionCreator;
        if (t10 != null) {
            return t10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PushLoadingScreenStore H4() {
        PushLoadingScreenStore pushLoadingScreenStore = this.sharedStore;
        if (pushLoadingScreenStore != null) {
            return pushLoadingScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.dialog_loading_blur);
        ((LoadingAnimationView) findViewById(R$id.loading_view)).c();
        A0.B(H4().C(), this, new Ka.l() { // from class: f9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PushLoadingActivity.J4(this.f33392a, (SmartKeyRealmObject) obj);
            }
        });
        A0.z(H4().a(), this, new Ka.l() { // from class: f9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PushLoadingActivity.K4(this.f33393a, (b) obj);
            }
        });
        M4();
        W2().K0(getIntent());
    }
}
