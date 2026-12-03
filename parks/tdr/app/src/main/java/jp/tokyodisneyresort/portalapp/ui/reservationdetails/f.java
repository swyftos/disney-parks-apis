package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import D8.ReservationScreen;
import U7.C1911O0;
import U7.M;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.r6;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p070x8.C1867z3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: CommonReservationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010!\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b!\u0010\"J5\u0010&\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010%\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020B8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010C\u001a\u0004\bD\u0010ER(\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010P\u001a\b\u0012\u0004\u0012\u00020\n0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR\"\u0010W\u001a\u00020Q8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b&\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010_\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR.\u0010p\u001a\b\u0012\u0004\u0012\u00020i0h8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b+\u0010j\u0012\u0004\bo\u0010\f\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010w¨\u0006y"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "id", "Lta/e;", "type", "p", "(Ljava/lang/String;Lta/e;)V", "setBackButtonIcon", "(Ljava/lang/Integer;)V", "m", "LP7/e;", "reservation", "Landroid/widget/LinearLayout;", "explanationItemLayout", "e", "(LP7/e;Landroid/widget/LinearLayout;)V", "adultNum", "childNum", "", "childDetails", "g", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Landroid/widget/LinearLayout;)V", "wheelChairNum", "stretcherNum", "titleRes", "h", "(Ljava/lang/Integer;Ljava/lang/Integer;ILandroid/widget/LinearLayout;)V", "options", "f", "(Ljava/util/List;Landroid/widget/LinearLayout;)V", "k", "(LP7/e;)V", "Landroid/widget/ScrollView;", "a", "Lza/k;", "getContainer", "()Landroid/widget/ScrollView;", "container", "Landroid/widget/ImageButton;", "b", "getBackButton", "()Landroid/widget/ImageButton;", "backButton", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "c", "getFacilityDetailTopView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "facilityDetailTopView", "Landroid/widget/TextView;", "d", "getMapButton", "()Landroid/widget/TextView;", "mapButton", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "layoutInflater", "Lkotlin/Function0;", "LKa/a;", "getBackClickListener", "()LKa/a;", "setBackClickListener", "(LKa/a;)V", "backClickListener", "getOnMapButtonClickListener", "setOnMapButtonClickListener", "onMapButtonClickListener", "Lic/b;", "Lic/b;", "getCompositeSubscription", "()Lic/b;", "setCompositeSubscription", "(Lic/b;)V", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "getReservationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "setReservationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;)V", "reservationStoreWrapper", "Lx8/z3;", "j", "Lx8/z3;", "getReservationActionCreator", "()Lx8/z3;", "setReservationActionCreator", "(Lx8/z3;)V", "reservationActionCreator", "Lw8/q;", "LD8/K;", "Lw8/q;", "getReservationDispatcher", "()Lw8/q;", "setReservationDispatcher", "(Lw8/q;)V", "getReservationDispatcher$annotations", "reservationDispatcher", "Lw7/U;", "l", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class f extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k backButton;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p079za.k facilityDetailTopView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p079za.k mapButton;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.a<G> backClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.a<G> onMapButtonClickListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    protected ic.b compositeSubscription;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public ReservationStoreWrapper reservationStoreWrapper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public C1867z3 reservationActionCreator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<ReservationScreen> reservationDispatcher;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f.this.getBackClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f.this.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.backButton = C1287j.e(this, R.id.button_back);
        this.facilityDetailTopView = C1287j.e(this, R.id.view_facility_detail_top);
        this.mapButton = C1287j.e(this, R.id.button_map);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.backClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.d
            @Override // Ka.a
            public final Object invoke() {
                return f.j();
            }
        };
        this.onMapButtonClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.e
            @Override // Ka.a
            public final Object invoke() {
                return f.l();
            }
        };
        y7.a.a.a(context).d(new r6()).a(this);
        M.k(this, false, 1, null);
    }

    private final ImageButton getBackButton() {
        return (ImageButton) this.backButton.getValue();
    }

    public static /* synthetic */ void i(f fVar, Integer num, Integer num2, int i, LinearLayout linearLayout, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExplanationServiceView");
        }
        if ((i2 & 4) != 0) {
            i = R.string.label_reservation_detail_service;
        }
        fVar.h(num, num2, i, linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(f fVar, P7.e eVar) {
        C1346t.c(eVar);
        fVar.k(eVar);
        fVar.getFacilityDetailTopView().setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(C1911O0.z(eVar), C1911O0.y(eVar)));
        fVar.getFacilityDetailTopView().setThumbnail(C1911O0.N(eVar));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    protected final void e(P7.e reservation, LinearLayout explanationItemLayout) {
        C1346t.f(reservation, "reservation");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strJ = C1911O0.j(reservation, context);
        if (Ua.s.i0(strJ)) {
            strJ = null;
        }
        if (strJ != null) {
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            explanationItemLayout.addView(new ReservationExplanationItemView(context2, C1911O0.p(reservation, context3), strJ));
        }
    }

    protected final void f(List<String> options, LinearLayout explanationItemLayout) {
        C1346t.f(options, "options");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        if (options.isEmpty()) {
            options = null;
        }
        if (options != null) {
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            explanationItemLayout.addView(new ReservationExplanationItemView(context, R.string.label_reservation_detail_option, options, true));
        }
    }

    protected final void g(Integer adultNum, Integer childNum, List<String> childDetails, LinearLayout explanationItemLayout) {
        C1346t.f(childDetails, "childDetails");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        int i = R.string.label_reservation_detail_restaurant_number_people;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        explanationItemLayout.addView(new ReservationExplanationItemView(context, i, C1911O0.k(context2, adultNum, childNum, childDetails)));
    }

    public final Ka.a<G> getBackClickListener() {
        return this.backClickListener;
    }

    protected final ic.b getCompositeSubscription() {
        ic.b bVar = this.compositeSubscription;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("compositeSubscription");
        return null;
    }

    public final ScrollView getContainer() {
        return (ScrollView) this.container.getValue();
    }

    protected final FacilityDetailTopView getFacilityDetailTopView() {
        return (FacilityDetailTopView) this.facilityDetailTopView.getValue();
    }

    public final U getGaTracker() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    protected final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    protected final TextView getMapButton() {
        return (TextView) this.mapButton.getValue();
    }

    public final Ka.a<G> getOnMapButtonClickListener() {
        return this.onMapButtonClickListener;
    }

    public final C1867z3 getReservationActionCreator() {
        C1867z3 c1867z3 = this.reservationActionCreator;
        if (c1867z3 != null) {
            return c1867z3;
        }
        C1346t.w("reservationActionCreator");
        return null;
    }

    public final p066w8.q<ReservationScreen> getReservationDispatcher() {
        p066w8.q<ReservationScreen> qVar = this.reservationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("reservationDispatcher");
        return null;
    }

    public final ReservationStoreWrapper getReservationStoreWrapper() {
        ReservationStoreWrapper reservationStoreWrapper = this.reservationStoreWrapper;
        if (reservationStoreWrapper != null) {
            return reservationStoreWrapper;
        }
        C1346t.w("reservationStoreWrapper");
        return null;
    }

    protected final void h(Integer wheelChairNum, Integer stretcherNum, int titleRes, LinearLayout explanationItemLayout) {
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        explanationItemLayout.addView(new ReservationExplanationItemView(context, titleRes, C1911O0.m(context2, wheelChairNum, stretcherNum)));
    }

    public abstract void k(P7.e reservation);

    public void m() {
        ic.b compositeSubscription = getCompositeSubscription();
        Tb.c<R> cVarF = getReservationStoreWrapper().getStore().b.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.n(this.a, (P7.e) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.c
            @Override // Xb.b
            public final void a(Object obj) {
                f.o(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(compositeSubscription, hVarV);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCompositeSubscription(new ic.b());
        m();
        getBackButton().setOnClickListener(new a());
        getMapButton().setOnClickListener(new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getCompositeSubscription().d();
        super.onDetachedFromWindow();
    }

    public final void p(String id, p058ta.e type) {
        C1346t.f(id, "id");
        C1346t.f(type, "type");
        p066w8.q.g(getReservationDispatcher(), new Ka.a[]{getReservationActionCreator().h(id, type)}, null, null, 6, null);
    }

    public final void setBackButtonIcon(Integer id) {
        getBackButton().setImageResource(id != null ? id.intValue() : R.drawable.icon_close_03);
    }

    public final void setBackClickListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.backClickListener = aVar;
    }

    protected final void setCompositeSubscription(ic.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.compositeSubscription = bVar;
    }

    public final void setGaTracker(U u) {
        C1346t.f(u, "<set-?>");
        this.gaTracker = u;
    }

    public final void setOnMapButtonClickListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onMapButtonClickListener = aVar;
    }

    public final void setReservationActionCreator(C1867z3 c1867z3) {
        C1346t.f(c1867z3, "<set-?>");
        this.reservationActionCreator = c1867z3;
    }

    public final void setReservationDispatcher(p066w8.q<ReservationScreen> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.reservationDispatcher = qVar;
    }

    public final void setReservationStoreWrapper(ReservationStoreWrapper reservationStoreWrapper) {
        C1346t.f(reservationStoreWrapper, "<set-?>");
        this.reservationStoreWrapper = reservationStoreWrapper;
    }

    public static /* synthetic */ void getReservationDispatcher$annotations() {
    }
}
