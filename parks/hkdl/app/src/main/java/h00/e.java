package h00;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader;
import com.disney.wdpro.opp.dine.ui.widget.CurvedFacilityHeader;
import com.disney.wdpro.opp.dine.ui.widget.CurvedHeaderView;
import com.disney.wdpro.opp.dine.ui.widget.LockableNestedScrollView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCollapsibleView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailNotificationWarningView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import f00.u;
import fv.j;
import h.i;
import i00.o;
import i00.p;
import i00.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import rx.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class e extends com.disney.wdpro.opp.dine.common.a implements ux.e, OrderDetailCtaView.a, OrderDetailNotificationWarningView.a, s00.g.a, OrderDetailCollapsibleView.a, OrderDetailStatusView.a, vo.a, h00.a {
    private Guideline animGuideline;
    private String completionDeepLinkFromArgs;
    private CurvedFacilityHeader curvedFacilityHeader;
    private View disableView;
    private OppErrorView errorView;
    private u foodPodInlinePickupSection;
    private ComposeView foodPodInlineQrComposeView;
    private boolean hasToTransition;
    private int headerBlueColor;
    private int headerPurpleColor;
    private boolean isFromMyOrders;
    private d listener;
    private Loader loader;
    private LockableNestedScrollView nestedScrollView;
    private OrderDetailNotificationWarningView notificationWarningView;
    private boolean nowBrickSelected;
    private OrderDetailCollapsibleView orderDetailCollapsibleView;
    private LinearLayout orderDetailContainer;
    private OrderDetailCtaView orderDetailCtaView;
    private OrderDetailStatusView orderDetailStatusView;
    private RecyclerView orderDetailSummaryRecyclerView;
    private PtrDisneyContainer ptrContainer;
    private PtrOrderDetailsHeader ptrHeaderView;
    private CurvedHeaderView rfpAnimCurvedHeaderView;
    private View rfpAnimGradientFadeView;
    private o rfpSummaryViewAdapter;
    private ConstraintLayout root;
    private p summaryViewAdapter;
    private Vibrator vibrator;
    private q wasabiSummaryViewAdapter;
    private final g.b<Intent> foodPodGeolocationValidatorResult = registerForActivityResult(new i(), new g.a() { // from class: h00.b
        public final void a(Object obj) {
            this.a.R2((ActivityResult) obj);
        }
    });
    private boolean clearHistory = false;
    private boolean isContainerScrollYZero = true;
    private Float rfpAnimCurvedHeaderYValue = null;
    private Float rfpAnimBottomFadeYValue = null;
    private Float rfpAnimBottomFadeOriginalYValue = null;
    private boolean isReadyForPickupScrollListenerAttached = false;
    private c prepareOrderCategory = c.OPPOrderDetail;
    private boolean foodPodPurpleBackgroundActive = false;
    private NestedScrollView.d readyForPickupStateScrollListener = new a();

    class a implements NestedScrollView.d {
        a() {
        }

        public void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            e eVar = e.this;
            float f = i2 - i4;
            eVar.rfpAnimCurvedHeaderYValue = Float.valueOf(eVar.rfpAnimCurvedHeaderYValue.floatValue() - f);
            e eVar2 = e.this;
            eVar2.rfpAnimBottomFadeYValue = Float.valueOf(eVar2.rfpAnimBottomFadeYValue.floatValue() - f);
            e.this.rfpAnimCurvedHeaderView.setY(e.this.rfpAnimCurvedHeaderYValue.floatValue());
            e.this.rfpAnimGradientFadeView.setY(e.this.rfpAnimBottomFadeYValue.floatValue());
        }
    }

    class b implements a90.b {
        b() {
        }

        public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
            return e.this.isContainerScrollYZero && ((f) e.this.r2()).m();
        }

        public void onRefreshBegin(PtrBaseContainer ptrBaseContainer) {
            e.this.ptrContainer.setEnabled(false);
            ((f) e.this.r2()).u();
        }

        public void onRefreshFinish() {
            e.this.ptrContainer.setEnabled(true);
        }
    }

    private enum c {
        Dashboard,
        OPPOrderDetail,
        OPPMyOrders
    }

    public interface d {
        d00.b m0();

        void navigateOneStepBack();

        k00.b r0();
    }

    private void G2(boolean z) {
        if (z) {
            this.orderDetailCollapsibleView.e();
        } else {
            this.orderDetailCollapsibleView.g();
        }
    }

    public static FragmentNavigationEntry H2(com.disney.wdpro.opp.dine.data.services.order.model.g gVar, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(U2(gVar, str, z3, z4, z5, z6));
        if (z2) {
            bVar.withAnimations(new p70.e());
        }
        if (z5) {
            bVar.l();
        }
        if (z) {
            bVar.m();
        }
        return bVar.withLoginCheck().k();
    }

    public static FragmentNavigationEntry I2(com.disney.wdpro.opp.dine.data.services.order.model.g gVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return H2(gVar, null, z, z2, z3, z4, z5, z6);
    }

    public static FragmentNavigationEntry J2(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2) {
        FragmentNavigationEntry.b bVarM = new FragmentNavigationEntry.b(V2(str, z, z2, z4, z3, str2)).m();
        if (z3) {
            bVarM.l();
        }
        return bVarM.k();
    }

    public static FragmentNavigationEntry K2(com.disney.wdpro.opp.dine.data.services.order.model.g gVar) {
        return new FragmentNavigationEntry.b(W2(gVar)).withLoginCheck().withAnimations(new p70.e()).k();
    }

    private void N2() {
        Bundle arguments = getArguments();
        this.hasToTransition = arguments.getBoolean("arg_opp_order_transition_to_being_prepared", false);
        this.clearHistory = arguments.getBoolean("arg_opp_clear_history", false);
        this.completionDeepLinkFromArgs = arguments.getString("arg_opp_completion_deep_link", null);
        this.isFromMyOrders = arguments.getBoolean("arg_from_my_orders", false);
        boolean z = arguments.getBoolean("arg_show_progress_bar_anim", false);
        String string = arguments.getString("arg_opp_order_id", null);
        com.disney.wdpro.opp.dine.data.services.order.model.g gVar = (com.disney.wdpro.opp.dine.data.services.order.model.g) arguments.getSerializable("arg_opp_order");
        if (arguments.containsKey("now_brick_selected")) {
            this.nowBrickSelected = arguments.getBoolean("now_brick_selected", false);
            arguments.remove("now_brick_selected");
        } else {
            this.nowBrickSelected = this.activityActions.c(this.nowBrickSelected);
        }
        ((f) r2()).o(this.activityActions.w());
        ((f) r2()).s(arguments.getString("arg_opp_completion_deep_link", null));
        if (!TextUtils.isEmpty(string)) {
            ((f) r2()).q(arguments.getBoolean("arg_opp_deep_link", false), string, z, getActivity().getClass());
        } else if (gVar != null) {
            ((f) r2()).g(gVar, z, getActivity().getClass());
        }
        if (this.hasToTransition) {
            if (this.isFromMyOrders) {
                this.prepareOrderCategory = c.OPPMyOrders;
            } else {
                this.prepareOrderCategory = c.Dashboard;
            }
        }
    }

    private void O2() {
        if (this.isFromMyOrders) {
            this.listener.navigateOneStepBack();
        } else {
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(ActivityResult activityResult) {
        Double dValueOf = null;
        int i = -1;
        if (activityResult.b() != -1) {
            if (activityResult.b() == 0) {
                Intent intentA = activityResult.a();
                ((f) r2()).k(gv.b.Dismiss, intentA != null ? intentA.getIntExtra("LOCATION_VALIDATOR_REQUEST_CODE", -1) : -1, null, j.UNKNOWN);
                return;
            }
            return;
        }
        gv.b bVar = gv.b.Dismiss;
        j jVar = j.UNKNOWN;
        Intent intentA2 = activityResult.a();
        if (intentA2 != null) {
            int intExtra = intentA2.getIntExtra("LOCATION_VALIDATOR_REQUEST_CODE", -1);
            int intExtra2 = intentA2.getIntExtra("LOCATION_VALIDATION_RESULT", -1);
            if (intExtra2 != -1) {
                bVar = gv.b.values()[intExtra2];
            }
            float floatExtra = intentA2.getFloatExtra("LOCATION_VALIDATION_DISTANCE_TO_COORDINATES", -1.0f);
            dValueOf = floatExtra >= 0.0f ? Double.valueOf(floatExtra) : null;
            jVar = (j) j.getEntries().get(intentA2.getIntExtra("LOCATION_VALIDATOR_PAGE", jVar.ordinal()));
            i = intExtra;
        }
        ((f) r2()).k(bVar, i, dValueOf, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit S2() {
        O2();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2() {
        this.isContainerScrollYZero = this.nestedScrollView.getScrollY() == 0;
    }

    private static e U2(com.disney.wdpro.opp.dine.data.services.order.model.g gVar, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("arg_opp_order", gVar);
        bundle.putString("arg_opp_completion_deep_link", str);
        bundle.putBoolean("arg_show_progress_bar_anim", z);
        bundle.putBoolean("now_brick_selected", z2);
        bundle.putBoolean("arg_opp_clear_history", z3);
        bundle.putBoolean("arg_from_my_orders", z4);
        e eVar = new e();
        eVar.setArguments(bundle);
        return eVar;
    }

    private static e V2(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("arg_opp_order_id", str);
        bundle.putBoolean("arg_opp_order_transition_to_being_prepared", z);
        bundle.putBoolean("arg_show_progress_bar_anim", z2);
        bundle.putBoolean("arg_opp_deep_link", z3);
        bundle.putBoolean("arg_opp_clear_history", z4);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("arg_opp_completion_deep_link", str2);
        }
        e eVar = new e();
        eVar.setArguments(bundle);
        return eVar;
    }

    private static e W2(com.disney.wdpro.opp.dine.data.services.order.model.g gVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("arg_opp_order", gVar);
        bundle.putBoolean("arg_opp_order_transition_to_being_prepared", true);
        bundle.putBoolean("arg_from_my_orders", true);
        e eVar = new e();
        eVar.setArguments(bundle);
        return eVar;
    }

    private void X2(Bundle bundle) {
        this.rfpAnimCurvedHeaderYValue = Float.valueOf(bundle.getFloat("arg_opp_curved_header_y_value"));
        this.rfpAnimBottomFadeYValue = Float.valueOf(bundle.getFloat("arg_opp_bottom_fade_y_value"));
        this.rfpAnimBottomFadeOriginalYValue = Float.valueOf(bundle.getFloat("arg_opp_bottom_fade_original_y_value"));
    }

    private void Y2() {
        if (this.orderDetailCollapsibleView.getVisibility() != 0 || r2() == null) {
            return;
        }
        Z2(((f) r2()).c(), this.orderDetailCollapsibleView.c());
    }

    private void Z2(g gVar, boolean z) {
        if (P2()) {
            G2(z);
            return;
        }
        if (gVar != g.WASABI) {
            if (this.foodPodPurpleBackgroundActive) {
                this.orderDetailCollapsibleView.g();
                return;
            } else {
                this.orderDetailCollapsibleView.d();
                return;
            }
        }
        if (z) {
            this.orderDetailCollapsibleView.h();
        } else if (this.foodPodPurpleBackgroundActive || Q2()) {
            this.orderDetailCollapsibleView.g();
        } else {
            this.orderDetailCollapsibleView.d();
        }
    }

    @Override // h00.a
    public void J(int i) {
        if (r2() != null) {
            ((f) r2()).J(i);
        }
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView.a
    public void J1() {
        ((f) r2()).p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.a
    /* JADX INFO: renamed from: L2, reason: merged with bridge method [inline-methods] */
    public f p2() {
        Bundle arguments = getArguments();
        if (arguments == null || !(arguments.containsKey("arg_opp_order") || arguments.containsKey("arg_opp_order_id"))) {
            throw new IllegalArgumentException("Fragment created without OppOrder param.");
        }
        com.disney.wdpro.opp.dine.data.services.order.model.g gVar = (com.disney.wdpro.opp.dine.data.services.order.model.g) arguments.getSerializable("arg_opp_order");
        String string = arguments.getString("arg_opp_order_id", null);
        if (gVar == null && string == null) {
            throw new IllegalArgumentException("Fragment created without valid OppOrder param.");
        }
        this.listener.r0();
        throw null;
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView.a
    public void M0() {
        ((f) r2()).v();
    }

    public void M2() {
        r activity = getActivity();
        if (activity != null) {
            v00.d.c(activity, 200L);
        }
    }

    @Override // h00.a
    public void N0() {
        J1();
    }

    @Override // h00.a
    public void O0() {
        Y2();
    }

    public boolean P2() {
        u uVar = this.foodPodInlinePickupSection;
        return uVar != null && uVar.n();
    }

    public boolean Q2() {
        u uVar = this.foodPodInlinePickupSection;
        return uVar != null && uVar.getVisible();
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.OrderDetailNotificationWarningView.a
    public void S1() {
        ((f) r2()).b();
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView.a
    public void U0() {
        ((f) r2()).e();
    }

    @Override // s00.g.a
    public void e0(String str) {
        ((f) r2()).t(str);
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions.g();
        this.orderDetailSummaryRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.orderDetailStatusView.setListener(this);
        this.orderDetailCtaView.setListener(this);
        this.orderDetailCollapsibleView.setListener(this);
        this.notificationWarningView.setListener(this);
        this.summaryViewAdapter = new p(this);
        this.rfpSummaryViewAdapter = new o(this);
        this.wasabiSummaryViewAdapter = new q(this);
        this.activityActions.f(true);
        this.activityActions.d(new Function0() { // from class: h00.c
            public final Object invoke() {
                return this.a.S2();
            }
        });
        this.vibrator = (Vibrator) getActivity().getSystemService("vibrator");
        this.ptrHeaderView.setTime(((f) r2()).a());
        this.ptrContainer.f(this.ptrHeaderView);
        this.ptrContainer.setHeaderView(this.ptrHeaderView);
        this.ptrContainer.setEnablePtr(true);
        this.ptrContainer.setPtrHandler(new b());
        N2();
        ((f) r2()).x(this.nowBrickSelected);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.a
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof d)) {
            throw new IllegalStateException("Activity must implement OrderDetailFragment.Listener");
        }
        this.listener = (d) context;
    }

    public boolean onBackPressed() {
        if (!this.clearHistory && TextUtils.isEmpty(this.completionDeepLinkFromArgs)) {
            return false;
        }
        this.activityActions.s();
        M2();
        return true;
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.listener.m0();
        throw null;
    }

    public void onDestroyView() {
        u uVar = this.foodPodInlinePickupSection;
        if (uVar != null) {
            uVar.q();
            this.foodPodInlinePickupSection = null;
        }
        this.activityActions.a();
        super.onDestroyView();
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onPause() {
        u uVar = this.foodPodInlinePickupSection;
        if (uVar != null) {
            uVar.r();
        }
        super.onPause();
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onResume() {
        super.onResume();
        u uVar = this.foodPodInlinePickupSection;
        if (uVar != null) {
            uVar.s();
        }
        if (r2() != null) {
            String strW = this.activityActions.w();
            boolean zC = this.activityActions.c(this.nowBrickSelected);
            if (!TextUtils.isEmpty(strW)) {
                ((f) r2()).y(zC, strW);
                this.activityActions.m();
            }
            ((f) r2()).j();
            if (this.hasToTransition) {
                N2();
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.isReadyForPickupScrollListenerAttached) {
            Float f = this.rfpAnimCurvedHeaderYValue;
            if (f != null) {
                bundle.putFloat("arg_opp_curved_header_y_value", f.floatValue());
            }
            Float f2 = this.rfpAnimBottomFadeYValue;
            if (f2 != null) {
                bundle.putFloat("arg_opp_bottom_fade_y_value", f2.floatValue());
            }
            Float f3 = this.rfpAnimBottomFadeOriginalYValue;
            if (f3 != null) {
                bundle.putFloat("arg_opp_bottom_fade_original_y_value", f3.floatValue());
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public void onStop() {
        if (((f) r2()).d()) {
            ((f) r2()).n();
        }
        super.onStop();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ptrHeaderView = new PtrOrderDetailsHeader(requireActivity());
        this.orderDetailContainer = (LinearLayout) view.findViewById(rx.f.opp_dine_order_detail_container);
        this.loader = view.findViewById(rx.f.opp_dine_order_detail_loader);
        this.errorView = (OppErrorView) view.findViewById(rx.f.opp_dine_error_message_view);
        this.notificationWarningView = (OrderDetailNotificationWarningView) view.findViewById(rx.f.opp_dine_order_detail_notification_warning);
        this.curvedFacilityHeader = (CurvedFacilityHeader) view.findViewById(rx.f.opp_dine_order_detail_curved_facility_header);
        this.orderDetailStatusView = (OrderDetailStatusView) view.findViewById(rx.f.opp_dine_order_detail_status_view);
        this.orderDetailCtaView = (OrderDetailCtaView) view.findViewById(rx.f.opp_dine_order_detail_cta_view);
        this.foodPodInlineQrComposeView = view.findViewById(rx.f.wasabi_food_pod_inline_qr_compose);
        u uVar = new u(this, this.foodPodInlineQrComposeView, this.orderDetailStatusView, this.orderDetailCtaView, null, this);
        this.foodPodInlinePickupSection = uVar;
        uVar.y((f) r2());
        this.disableView = view.findViewById(rx.f.opp_dine_order_detail_disable_view);
        this.nestedScrollView = (LockableNestedScrollView) view.findViewById(rx.f.opp_dine_order_detail_lockable_nested_scroll_view);
        RecyclerView recyclerViewFindViewById = view.findViewById(rx.f.opp_dine_order_detail_summary_recycler_view);
        this.orderDetailSummaryRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.s(new j00.a(getResources()));
        this.orderDetailCollapsibleView = (OrderDetailCollapsibleView) view.findViewById(rx.f.opp_dine_order_detail_collapsible_view);
        this.root = view.findViewById(rx.f.opp_dine_order_detail_root_layout);
        this.animGuideline = view.findViewById(rx.f.opp_dine_ready_for_pickup_anim_guideline);
        this.rfpAnimCurvedHeaderView = (CurvedHeaderView) view.findViewById(rx.f.opp_dine_ready_for_pickup_header_anim_view);
        this.rfpAnimGradientFadeView = view.findViewById(rx.f.opp_dine_anim_gradient_fade);
        this.ptrContainer = view.findViewById(rx.f.pullToRefreshContainer);
        this.nestedScrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: h00.d
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.T2();
            }
        });
        Context context = getContext();
        if (context != null) {
            this.headerBlueColor = androidx.core.content.a.getColor(context, rx.b.opp_dine_order_header_blue);
            this.headerPurpleColor = androidx.core.content.a.getColor(context, rx.b.opp_dine_order_header_purple);
        }
        if (bundle != null) {
            X2(bundle);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    protected int q2() {
        return h.opp_dine_order_detail_fragment;
    }

    @Override // h00.a
    public void r() {
        if (r2() != null) {
            ((f) r2()).r();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public RecyclerView s2() {
        return this.orderDetailSummaryRecyclerView;
    }

    @Override // h00.a
    public void w(String str, String str2, boolean z) {
        if (r2() != null) {
            ((f) r2()).w(str, str2, z);
        }
    }

    @Override // h00.a
    public void z(String str) {
        if (r2() != null) {
            ((f) r2()).z(str);
        }
    }
}
