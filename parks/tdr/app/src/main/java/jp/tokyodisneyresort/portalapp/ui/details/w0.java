package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.S0;
import U7.q1;
import U7.r1;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.f3;

/* JADX INFO: compiled from: ServiceDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/w0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/a;", "facilityInfo", "", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/f3;", "z", "Lx7/f3;", "binding", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "getServiceSpot", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "setServiceSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "serviceSpot", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class w0 extends AbstractC1127u {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public ServiceSpot serviceSpot;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private f3 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ w0 b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0102a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0102a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public a(View view, w0 w0Var) {
            this.a = view;
            this.b = w0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new C0102a(this.a, this)));
            this.b.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ w0 b;
        final /* synthetic */ O7.y0 c;

        public b(boolean z, w0 w0Var, O7.y0 y0Var) {
            this.a = z;
            this.b = w0Var;
            this.c = y0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.a) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1009));
                return;
            }
            w0 w0Var = this.b;
            Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
            Context context = w0Var.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(w0Var, Tvc2WebViewActivity.Companion.b(companion, context, this.c, null, this.b.getServiceSpot().bn(), 4, null), 1000);
        }
    }

    public /* synthetic */ w0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ServiceSpot getServiceSpot() {
        ServiceSpot serviceSpot = this.serviceSpot;
        if (serviceSpot != null) {
            return serviceSpot;
        }
        C1346t.w("serviceSpot");
        return null;
    }

    public final void setServiceSpot(ServiceSpot serviceSpot) {
        C1346t.f(serviceSpot, "<set-?>");
        this.serviceSpot = serviceSpot;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        ServiceSpot serviceSpot = (ServiceSpot) facilityInfo;
        setServiceSpot(serviceSpot);
        Button buttonMap = this.binding.y;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(getServiceSpot()) ? 0 : 8);
        Button buttonMap2 = this.binding.y;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new a(buttonMap2, this));
        Button buttonReservation = this.binding.z;
        C1346t.e(buttonReservation, "buttonReservation");
        buttonReservation.setVisibility(S0.a(getServiceSpot()) ? 0 : 8);
        LinearLayout menuButtonContainer = this.binding.D;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.D;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        TextView textAdvanceReservation = this.binding.G;
        C1346t.e(textAdvanceReservation, "textAdvanceReservation");
        textAdvanceReservation.setVisibility(getServiceSpot().jn() ? 0 : 8);
        O7.y0 y0VarB = S0.b(getServiceSpot());
        if (y0VarB != null) {
            Button buttonReservation2 = this.binding.z;
            C1346t.e(buttonReservation2, "buttonReservation");
            buttonReservation2.setOnClickListener(new b(isLoggedIn, this, y0VarB));
        }
        LinearLayout advanceReservationLayout = this.binding.w;
        C1346t.e(advanceReservationLayout, "advanceReservationLayout");
        LinearLayout advanceReservationLayout2 = this.binding.w;
        C1346t.e(advanceReservationLayout2, "advanceReservationLayout");
        advanceReservationLayout.setVisibility(r1.a(advanceReservationLayout2) ? 0 : 8);
        LinearLayout overviewLayout = this.binding.F;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.F;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        ServiceSpot serviceSpot2 = getServiceSpot();
        LinearLayout explanationItem = this.binding.B;
        C1346t.e(explanationItem, "explanationItem");
        r(serviceSpot2, explanationItem);
        ServiceSpot serviceSpot3 = getServiceSpot();
        TextView notesText = this.binding.E;
        C1346t.e(notesText, "notesText");
        O(serviceSpot3, notesText);
        getGaTracker().Y("Facility_Detail_GuestService_", serviceSpot.Zm());
        w7.d dVar = w7.d.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        dVar.l(context, w7.b.i0, serviceSpot.a4());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_service_detail, this, true);
    }
}
