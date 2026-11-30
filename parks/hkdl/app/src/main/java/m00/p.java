package m00;

import android.os.Bundle;
import android.os.Handler;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.UserPromoSelection;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.base.v;
import com.squareup.otto.Subscribe;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import t00.r;
import t00.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class p extends wx.a<q> implements ux.c {
    int alcoholCheckState;
    private final AuthenticationManager authenticationManager;
    protected b currentReadyToProcessDataWrapper;
    private boolean disneyVisaDiscountReminderOnDisplay;
    protected boolean guestInteractsWithPaymentSheet;
    private final Handler handler;
    boolean hasVisaRemovalBeenShownOnce;
    boolean isPaymentReady;
    boolean isVisaRemovalBannerVisible;
    private boolean needsToRejectOrder;
    private String newPromoCode;
    OrderTotalRequestWrapper orderTotalRequestWrapper;
    protected boolean paymentSheetSessionLoaded;
    private boolean processingCards;
    private py.d reloadOrderTotalReason;
    w reviewAndPurchaseViewModel;
    OppSession session;
    private final x time;

    private enum a {
        PRE_SUBMIT,
        POST_SUBMIT_RECOVERY
    }

    private void D(OrderTotalRequestWrapper orderTotalRequestWrapper) {
        this.orderTotalRequestWrapper = orderTotalRequestWrapper;
        throw null;
    }

    private void E(String str) {
        ey.c cVarF = v00.m.d(this.session).d(str).g(true, str).f();
        N(this.reloadOrderTotalReason);
        D(v00.m.k(this.session, cVarF, this.time, this.authenticationManager, null, null, this.isPaymentReady));
    }

    private void F() {
        this.session.h().getAppClientId();
        mv.b.a(this.authenticationManager);
        this.session.i();
        this.session.a();
        throw null;
    }

    private void H() {
        String strC = this.session.l().c();
        if (v.b(strC)) {
            return;
        }
        ((q) this.view).s1(K(strC));
        C(strC, py.d.SelectedPromotion);
    }

    private String I() {
        if (!this.session.h().getIsDisneyVisaEligible() || !this.session.h().getIsDisneyVisaCardAffiliation() || this.session.h().getIsDisneyVisaCardDiscountApplied()) {
            return null;
        }
        this.session.d();
        throw null;
    }

    private r K(String str) {
        r rVarA = this.reviewAndPurchaseViewModel.b().a();
        rVarA.d(str);
        rVarA.c();
        return rVarA;
    }

    private UserPromoSelection L(String str) {
        Map<String, UserPromoSelection> mapA = this.session.l().a();
        if (bp.d.b(mapA)) {
            return null;
        }
        for (UserPromoSelection userPromoSelection : mapA.values()) {
            ey.b bVarA = userPromoSelection.a();
            if (bVarA != null && str.equals(bVarA.a())) {
                return userPromoSelection;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        if (this.session.h() != null) {
            if (A()) {
                ((q) this.view).c0();
                ((q) this.view).d1();
            }
            O(this.session.h());
        }
    }

    private void N(py.d dVar) {
        this.reloadOrderTotalReason = dVar;
        new py.c.a(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()), this.reloadOrderTotalReason);
        throw null;
    }

    private void P() {
        a aVar = a.PRE_SUBMIT;
    }

    private void Q() {
        ((q) this.view).A0();
        ((q) this.view).K1(false);
        this.handler.postDelayed(new Runnable() { // from class: m00.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M();
            }
        }, 1500L);
    }

    private void R(String str) {
        throw null;
    }

    public void C(String str, py.d dVar) {
        this.reloadOrderTotalReason = dVar;
        if (v.b(str)) {
            return;
        }
        this.newPromoCode = str;
        UserPromoSelection userPromoSelectionL = L(str);
        if (userPromoSelectionL != null && userPromoSelectionL.b()) {
            Q();
            return;
        }
        this.session.l().d(str);
        ((q) this.view).A0();
        ((q) this.view).K1(false);
        E(str);
    }

    void G() {
        if (this.needsToRejectOrder) {
            F();
        }
    }

    protected void O(dy.b bVar) {
        if (A()) {
            ((q) this.view).hideLoader();
            ((q) this.view).g0();
            if (bVar == null) {
                new py.c.b(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()), this.reloadOrderTotalReason, -1, "Order total null");
                throw null;
            }
            new py.c.C0065c(this.session.c().getId(), bVar.getAppSessionId(), Boolean.valueOf(this.session.n()), this.reloadOrderTotalReason);
            throw null;
        }
    }

    @Override // ux.d, ux.c
    public void i(Bundle bundle) {
        super.i(bundle);
        this.newPromoCode = bundle.getString("NEW_PROMO_CODE_KEY");
        this.alcoholCheckState = bundle.getInt("ALCOHOL_CHECKED_KEY");
    }

    @Subscribe
    public void onAppliedAmountChange(c cVar) {
        this.reviewAndPurchaseViewModel.a().a();
        this.currentReadyToProcessDataWrapper.a();
        throw null;
    }

    @Subscribe
    public void onAuthTokenEvent(o00.b bVar) {
        throw null;
    }

    @Subscribe
    public void onBackPressedEvent(sx.b bVar) {
        G();
    }

    @Subscribe
    public void onCanUseNavLink(d dVar) {
        throw null;
    }

    @Override // ux.d, ux.c
    public void onDestroy() {
        super.onDestroy();
        throw null;
    }

    @Subscribe
    public void onDinePlanApplicabilityResult(wy.a aVar) {
        throw null;
    }

    @Subscribe
    public void onDisplayLoader(e eVar) {
        if (A()) {
            ((q) this.view).k1();
        }
    }

    @Subscribe
    public void onFailedCardProcessing(f fVar) {
        if (A()) {
            this.processingCards = false;
            throw null;
        }
    }

    @Subscribe
    public void onInactivityTimerEvent(sx.c cVar) {
        G();
    }

    @Subscribe
    public void onInventoryCheck(qz.a aVar) {
        throw null;
    }

    @Subscribe
    public void onLockTotalPrice(g gVar) {
        if (A()) {
            throw null;
        }
    }

    @Subscribe
    public void onLogPaymentAuthEvent(h hVar) {
        throw null;
    }

    @Subscribe
    public void onLoginResult(ProfileManager.LoginDataEvent loginDataEvent) {
        if (A()) {
            if (loginDataEvent.isSuccess()) {
                new py.a.b(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()));
                throw null;
            }
            new py.a.C0063a(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()), loginDataEvent.getThrowable());
            throw null;
        }
    }

    @Subscribe
    public void onOrderPlaced(o00.d dVar) {
        A();
        throw null;
    }

    @Subscribe
    public void onOrderTotal(o00.c cVar) {
        if (A()) {
            throw null;
        }
    }

    @Subscribe
    public void onPaymentAnalyticsEventReceived(m00.a aVar) {
        Map<String, String> mapA = aVar.a();
        if (mapA == null) {
            this.guestInteractsWithPaymentSheet = true;
        }
        if (this.isVisaRemovalBannerVisible) {
            ((q) this.view).W0();
            this.isVisaRemovalBannerVisible = false;
        }
        this.hasVisaRemovalBeenShownOnce = false;
        List list = Collections.EMPTY_LIST;
        aVar.getPaymentsEvent();
        if (mapA == null) {
            Map map = Collections.EMPTY_MAP;
        }
        throw null;
    }

    @Subscribe
    public void onPaymentSheetFailedInitialization(i iVar) {
        iv.a aVar = iv.a.Begin;
        iv.b bVar = iv.b.INFO;
        this.session.c().getId();
        this.session.a();
        this.session.n();
        throw null;
    }

    @Subscribe
    public void onPaymentSheetInitializationRetry(k kVar) {
        if (A()) {
            ((q) this.view).k1();
            throw null;
        }
    }

    @Subscribe
    public void onPaymentSheetInitializing(j jVar) {
        new py.b.a(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()));
        throw null;
    }

    @Subscribe
    public void onPaymentSheetSuccessfulInitialization(l lVar) {
        this.paymentSheetSessionLoaded = true;
        if (this.session.h().getIsDisneyVisaEligible() && this.session.h().getIsDisneyVisaCardAffiliation() && !this.session.h().getIsDisneyVisaCardDiscountApplied()) {
            this.disneyVisaDiscountReminderOnDisplay = true;
            ((q) this.view).n1();
        }
        new py.b.c(this.session.c().getId(), this.session.a(), Boolean.valueOf(this.session.n()), this.session.h().getIsDisneyVisaCardDiscountApplied());
        throw null;
    }

    @Subscribe
    public void onReadyToProcessEvent(m mVar) {
        if (A()) {
            throw null;
        }
    }

    @Override // wx.a, ux.d, ux.c
    public void onResume() {
        super.onResume();
        P();
        if (this.session != null) {
            R(I());
        }
    }

    @Override // ux.d, ux.c
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("NEW_PROMO_CODE_KEY", this.newPromoCode);
        bundle.putInt("ALCOHOL_CHECKED_KEY", this.alcoholCheckState);
    }

    @Subscribe
    public void onSuccessfulCardProcessing(n nVar) {
        throw null;
    }
}
