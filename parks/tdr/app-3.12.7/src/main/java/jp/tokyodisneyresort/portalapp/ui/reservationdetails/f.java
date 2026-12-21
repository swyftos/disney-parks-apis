package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import C8.ReservationScreen;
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
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.di.modules.C3841t6;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;
import p243s7.U;
import p296w8.Z3;
import p311xa.N;
import p311xa.Q0;
import p337za.G;

/* JADX INFO: compiled from: CommonReservationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010!\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b!\u0010\"J5\u0010&\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010%\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u0010\u001a\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00105R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b<\u0010/\u001a\u0004\b=\u0010>R\u001b\u0010C\u001a\u00020@8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\bA\u0010BR\u001a\u0010H\u001a\u00020D8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010E\u001a\u0004\bF\u0010GR(\u0010O\u001a\b\u0012\u0004\u0012\u00020\n0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR\"\u0010Z\u001a\u00020S8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010i\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR.\u0010s\u001a\b\u0012\u0004\u0012\u00020k0j8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bl\u0010m\u0012\u0004\br\u0010\f\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006{"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "id", "Lsa/e;", "type", "p", "(Ljava/lang/String;Lsa/e;)V", "setBackButtonIcon", "(Ljava/lang/Integer;)V", "m", "LM7/e;", "reservation", "Landroid/widget/LinearLayout;", "explanationItemLayout", "e", "(LM7/e;Landroid/widget/LinearLayout;)V", "adultNum", "childNum", "", "childDetails", "g", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Landroid/widget/LinearLayout;)V", "wheelChairNum", "stretcherNum", "titleRes", "h", "(Ljava/lang/Integer;Ljava/lang/Integer;ILandroid/widget/LinearLayout;)V", "options", "f", "(Ljava/util/List;Landroid/widget/LinearLayout;)V", "k", "(LM7/e;)V", "Landroid/widget/ScrollView;", "a", "Lza/k;", "getContainer", "()Landroid/widget/ScrollView;", "container", "b", "getExplanationItemLayout", "()Landroid/widget/LinearLayout;", "Landroid/widget/ImageButton;", "c", "getBackButton", "()Landroid/widget/ImageButton;", "backButton", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "d", "getFacilityDetailTopView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "facilityDetailTopView", "Landroid/widget/TextView;", "getMapButton", "()Landroid/widget/TextView;", "mapButton", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "layoutInflater", "Lkotlin/Function0;", "LKa/a;", "getBackClickListener", "()LKa/a;", "setBackClickListener", "(LKa/a;)V", "backClickListener", "getOnMapButtonClickListener", "setOnMapButtonClickListener", "onMapButtonClickListener", "Lic/b;", "i", "Lic/b;", "getCompositeSubscription", "()Lic/b;", "setCompositeSubscription", "(Lic/b;)V", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "j", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "getReservationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "setReservationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;)V", "reservationStoreWrapper", "Lw8/Z3;", "Lw8/Z3;", "getReservationActionCreator", "()Lw8/Z3;", "setReservationActionCreator", "(Lw8/Z3;)V", "reservationActionCreator", "Lv8/r;", "LC8/L;", "l", "Lv8/r;", "getReservationDispatcher", "()Lv8/r;", "setReservationDispatcher", "(Lv8/r;)V", "getReservationDispatcher$annotations", "reservationDispatcher", "Ls7/U;", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k explanationItemLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p337za.k backButton;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityDetailTopView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p337za.k mapButton;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> backClickListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onMapButtonClickListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    protected ic.b compositeSubscription;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ReservationStoreWrapper reservationStoreWrapper;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z3 reservationActionCreator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<ReservationScreen> reservationDispatcher;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f.this.getBackClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f.this.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.container = C4382l.e(this, R$id.container);
        this.explanationItemLayout = C4382l.e(this, R$id.explanation_item);
        this.backButton = C4382l.e(this, R$id.button_back);
        this.facilityDetailTopView = C4382l.e(this, R$id.view_facility_detail_top);
        this.mapButton = C4382l.e(this, R$id.button_map);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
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
        p269u7.a.INSTANCE.a(context).d(new C3841t6()).a(this);
        N.k(this, false, 1, null);
    }

    private final ImageButton getBackButton() {
        return (ImageButton) this.backButton.getValue();
    }

    private final LinearLayout getExplanationItemLayout() {
        return (LinearLayout) this.explanationItemLayout.getValue();
    }

    public static /* synthetic */ void i(f fVar, Integer num, Integer num2, int i10, LinearLayout linearLayout, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExplanationServiceView");
        }
        if ((i11 & 4) != 0) {
            i10 = R$string.label_reservation_detail_service;
        }
        fVar.h(num, num2, i10, linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(f fVar, M7.e eVar) {
        fVar.getExplanationItemLayout().removeAllViews();
        C4448t.c(eVar);
        fVar.k(eVar);
        View view = null;
        for (View view2 : W.a(fVar.getExplanationItemLayout())) {
            if (view2.getVisibility() == 0) {
                view = view2;
            }
        }
        View view3 = view;
        if (view3 != null) {
            view3.setBackground(null);
        }
        fVar.getFacilityDetailTopView().setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(Q0.z(eVar), Q0.y(eVar)));
        fVar.getFacilityDetailTopView().setThumbnail(Q0.N(eVar));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    protected final void e(M7.e reservation, LinearLayout explanationItemLayout) {
        C4448t.f(reservation, "reservation");
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        String strJ = Q0.j(reservation, context);
        if (Ua.s.i0(strJ)) {
            strJ = null;
        }
        if (strJ != null) {
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            Context context3 = getContext();
            C4448t.e(context3, "getContext(...)");
            explanationItemLayout.addView(new ReservationExplanationItemView(context2, Q0.p(reservation, context3), strJ));
        }
    }

    protected final void f(List<String> options, LinearLayout explanationItemLayout) {
        C4448t.f(options, "options");
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        if (options.isEmpty()) {
            options = null;
        }
        if (options != null) {
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            explanationItemLayout.addView(new ReservationExplanationItemView(context, R$string.label_reservation_detail_option, options, true));
        }
    }

    protected final void g(Integer adultNum, Integer childNum, List<String> childDetails, LinearLayout explanationItemLayout) {
        C4448t.f(childDetails, "childDetails");
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        int i10 = R$string.label_reservation_detail_restaurant_number_people;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        explanationItemLayout.addView(new ReservationExplanationItemView(context, i10, Q0.k(context2, adultNum, childNum, childDetails)));
    }

    public final Ka.a<G> getBackClickListener() {
        return this.backClickListener;
    }

    protected final ic.b getCompositeSubscription() {
        ic.b bVar = this.compositeSubscription;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("compositeSubscription");
        return null;
    }

    public final ScrollView getContainer() {
        return (ScrollView) this.container.getValue();
    }

    protected final FacilityDetailTopView getFacilityDetailTopView() {
        return (FacilityDetailTopView) this.facilityDetailTopView.getValue();
    }

    public final U getGaTracker() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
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

    public final Z3 getReservationActionCreator() {
        Z3 z10 = this.reservationActionCreator;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("reservationActionCreator");
        return null;
    }

    public final p283v8.r<ReservationScreen> getReservationDispatcher() {
        p283v8.r<ReservationScreen> rVar = this.reservationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("reservationDispatcher");
        return null;
    }

    public final ReservationStoreWrapper getReservationStoreWrapper() {
        ReservationStoreWrapper reservationStoreWrapper = this.reservationStoreWrapper;
        if (reservationStoreWrapper != null) {
            return reservationStoreWrapper;
        }
        C4448t.w("reservationStoreWrapper");
        return null;
    }

    protected final void h(Integer wheelChairNum, Integer stretcherNum, int titleRes, LinearLayout explanationItemLayout) {
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        explanationItemLayout.addView(new ReservationExplanationItemView(context, titleRes, Q0.m(context2, wheelChairNum, stretcherNum)));
    }

    public abstract void k(M7.e reservation);

    public void m() {
        ic.b compositeSubscription = getCompositeSubscription();
        Tb.c<R> cVarF = getReservationStoreWrapper().getStore().f1194b.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.n(this.f46383a, (M7.e) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.c
            @Override // Xb.b
            public final void a(Object obj) {
                f.o(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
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

    public final void p(String id, p246sa.e type) {
        C4448t.f(id, "id");
        C4448t.f(type, "type");
        p283v8.r.g(getReservationDispatcher(), new Ka.a[]{getReservationActionCreator().h(id, type)}, null, null, 6, null);
    }

    public final void setBackButtonIcon(Integer id) {
        getBackButton().setImageResource(id != null ? id.intValue() : R$drawable.icon_close_03);
    }

    public final void setBackClickListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.backClickListener = aVar;
    }

    protected final void setCompositeSubscription(ic.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.compositeSubscription = bVar;
    }

    public final void setGaTracker(U u10) {
        C4448t.f(u10, "<set-?>");
        this.gaTracker = u10;
    }

    public final void setOnMapButtonClickListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onMapButtonClickListener = aVar;
    }

    public final void setReservationActionCreator(Z3 z10) {
        C4448t.f(z10, "<set-?>");
        this.reservationActionCreator = z10;
    }

    public final void setReservationDispatcher(p283v8.r<ReservationScreen> rVar) {
        C4448t.f(rVar, "<set-?>");
        this.reservationDispatcher = rVar;
    }

    public final void setReservationStoreWrapper(ReservationStoreWrapper reservationStoreWrapper) {
        C4448t.f(reservationStoreWrapper, "<set-?>");
        this.reservationStoreWrapper = reservationStoreWrapper;
    }

    public static /* synthetic */ void getReservationDispatcher$annotations() {
    }
}
