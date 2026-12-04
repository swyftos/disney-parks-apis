package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import I8.q0;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ReservationDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010#R\u001d\u0010(\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/ReservationDetailActivity;", "LI8/q0;", "<init>", "()V", "Lta/e;", "reservationType", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "G4", "(Lta/e;)Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "", "F", "Lza/k;", "H4", "()Ljava/lang/String;", "reservationId", "G", "I4", "()Lta/e;", "Lta/n;", "H", "J4", "()Lta/n;", "transitionType", "I", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "view", "J", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ReservationDetailActivity extends q0 {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final p079za.k reservationId = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.u
        @Override // Ka.a
        public final Object invoke() {
            return ReservationDetailActivity.M4(this.a);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final p079za.k reservationType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.v
        @Override // Ka.a
        public final Object invoke() {
            return ReservationDetailActivity.N4(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final p079za.k transitionType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.w
        @Override // Ka.a
        public final Object invoke() {
            return ReservationDetailActivity.O4(this.a);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private f view;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.reservationdetails.ReservationDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReservationDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/ReservationDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Lta/e;", "reservationType", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Lta/e;Lta/n;)Landroid/content/Intent;", "", "REQUEST_CODE_TVC2_RESERVATION", "I", "KEY_RESERVATION_ID", "Ljava/lang/String;", "KEY_RESERVATION_TYPE", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String id, p058ta.e reservationType, p058ta.n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(id, "id");
            C1346t.f(reservationType, "reservationType");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) ReservationDetailActivity.class);
            intent.putExtra("key_reservation_id", id);
            intent.putExtra("key_reservation_type", reservationType);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ReservationDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.e.values().length];
            try {
                iArr[p058ta.e.BBQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p058ta.e.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p058ta.e.HOTEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p058ta.e.NEHOPS_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p058ta.e.PROGRAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p058ta.e.RESTAURANT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p058ta.e.SHOW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p058ta.e.SHOW_RESTAURANT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final f G4(p058ta.e reservationType) {
        switch (b.a[reservationType.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return new C1267a(this, null, 0, 6, null);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return new h(this, null, 0, 6, null);
            case 3:
                return new m(this, null, 0, 6, null);
            case 4:
                return new r(this, null, 0, 6, null);
            case 5:
                return new s(this, null, 0, 6, null);
            case 6:
                return new z(this, null, 0, 6, null);
            case 7:
                return new A(this, null, 0, 6, null);
            case 8:
                return new B(this, null, 0, 6, null);
            default:
                return null;
        }
    }

    private final String H4() {
        return (String) this.reservationId.getValue();
    }

    private final p058ta.e I4() {
        return (p058ta.e) this.reservationType.getValue();
    }

    private final p058ta.n J4() {
        return (p058ta.n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(ReservationDetailActivity reservationDetailActivity) {
        reservationDetailActivity.getOnBackPressedDispatcher().l();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G L4(ReservationDetailActivity reservationDetailActivity, String str, p058ta.e eVar) {
        reservationDetailActivity.startActivity(DetailMapActivity.Companion.d(DetailMapActivity.INSTANCE, reservationDetailActivity, str, eVar, null, 8, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String M4(ReservationDetailActivity reservationDetailActivity) {
        return reservationDetailActivity.getIntent().getStringExtra("key_reservation_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p058ta.e N4(ReservationDetailActivity reservationDetailActivity) {
        return (p058ta.e) reservationDetailActivity.getIntent().getSerializableExtra("key_reservation_type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p058ta.n O4(ReservationDetailActivity reservationDetailActivity) {
        Object serializableExtra;
        Intent intent = reservationDetailActivity.getIntent();
        C1346t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", p058ta.n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof p058ta.n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (p058ta.n) serializableExtra2;
        }
        return (p058ta.n) serializableExtra;
    }

    @Override // I8.q0
    public View V2() {
        f fVar = this.view;
        if (fVar != null) {
            return fVar.getContainer();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        p058ta.n nVarJ4 = J4();
        if (nVarJ4 != null) {
            nVarJ4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1000) {
            if (data != null) {
                setResult(-1, data);
            }
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R.transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        final String strH4 = H4();
        final p058ta.e eVarI4 = I4();
        if (strH4 != null && eVarI4 != null) {
            f fVarG4 = G4(eVarI4);
            if (fVarG4 != null) {
                fVarG4.p(strH4, eVarI4);
                p058ta.n nVarJ4 = J4();
                fVarG4.setBackButtonIcon(nVarJ4 != null ? Integer.valueOf(nVarJ4.getNaviIconResId()) : null);
                fVarG4.setBackClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.x
                    @Override // Ka.a
                    public final Object invoke() {
                        return ReservationDetailActivity.K4(this.a);
                    }
                });
                fVarG4.setOnMapButtonClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.y
                    @Override // Ka.a
                    public final Object invoke() {
                        return ReservationDetailActivity.L4(this.a, strH4, eVarI4);
                    }
                });
            } else {
                fVarG4 = null;
            }
            this.view = fVarG4;
            if (fVarG4 != null) {
                setContentView(fVarG4);
                w7.d.a.p(this, eVarI4);
            }
        }
        p058ta.n nVarJ5 = J4();
        if (nVarJ5 != null) {
            nVarJ5.c(this);
        }
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
