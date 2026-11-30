package com.disney.wdpro.opp.dine.activity;

import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.common.d;
import com.disney.wdpro.payments.models.m;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.google.common.base.v;
import g30.a;
import java.util.List;
import java.util.Map;
import n30.c;
import oy.CardsProcessedResponse;
import p00.b;
import r30.BasicCardDetails;
import r30.DisplayCard;
import ry.h;
import t30.t;
import ux.e;
import v00.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class OppDineActivity extends d implements e, h00.e.d, b.a, PaymentFragment.b, f.b, uy.d.b, h.b {
    private static final Long INACTIVITY_TIME_IN_MILLIS = 1800000L;
    private static final Long ON_READY_TO_PROCESS_DELAY = 500L;
    private static final Long ON_READY_TO_PROCESS_INTERVAL = 100L;
    private String arrivalWindowSelected;
    private List<BasicCardDetails> cardDetails;
    private f onReadyToProcessTimer;
    private PaymentFragment paymentFragment;
    private boolean shouldReinitializePaymentSheet = false;
    private boolean nowBrickSelected = false;
    private boolean needToPullNowBrickSelectedFlag = false;
    private boolean paymentReady = false;

    private void i2() {
        PaymentFragment paymentFragment = this.paymentFragment;
        if (paymentFragment != null) {
            paymentFragment.w2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String j2() {
        if (n2()) {
            return getIntent().getExtras().getString("extraCompletionDeepLink");
        }
        return null;
    }

    private void l2() {
        if (this.onReadyToProcessTimer != null) {
            return;
        }
        this.onReadyToProcessTimer = new f(ON_READY_TO_PROCESS_DELAY.longValue(), ON_READY_TO_PROCESS_INTERVAL.longValue(), new f.b() { // from class: sx.a
            @Override // v00.f.b
            public final void s0() {
                this.a.o2();
            }
        });
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean n2() {
        Intent intent = getIntent();
        return (intent == null || intent.getExtras() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2() {
        throw null;
    }

    private void p2() {
        f fVar = this.onReadyToProcessTimer;
        if (fVar != null) {
            fVar.cancel();
            this.onReadyToProcessTimer.start();
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void B(boolean z, a aVar) {
        throw null;
    }

    @Override // p00.b.a
    public q00.b C() {
        new q00.a();
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void V1() {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void a(c cVar, Map<String, String> map) {
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void b(String str) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void c(boolean z) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void d(boolean z, m mVar, Throwable th, boolean z2) {
        CardsProcessedResponse cardsProcessedResponse = new CardsProcessedResponse(z, mVar, th, z2);
        cardsProcessedResponse.getProcessed();
        cardsProcessedResponse.getProcessedCards();
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void e(boolean z, List<BasicCardDetails> list) {
        this.paymentReady = z;
        this.cardDetails = list;
        l2();
        p2();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void f(boolean z, Throwable th) {
        if (z) {
            throw null;
        }
        if (th != null) {
            th.getMessage();
        }
        if (((th instanceof i0) && ((i0) th).c() == 403) || !(th instanceof t)) {
            throw null;
        }
        throw null;
    }

    @Override // ry.h.b
    public qy.b f0() {
        new qy.a();
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void g(boolean z) {
        throw null;
    }

    @Override // uy.d.b
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void h(DisplayCard displayCard) {
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void i(boolean z) {
    }

    @Override // t30.v
    public void j0(String str, String str2, Throwable th) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void j1(double d) {
    }

    @Override // com.disney.wdpro.opp.dine.common.d, com.disney.wdpro.opp.dine.common.b.InterfaceC0012b
    public void m() {
        this.arrivalWindowSelected = null;
    }

    @Override // h00.e.d
    public d00.b m0() {
        new d00.a();
        throw null;
    }

    @Override // h00.e.d
    public void navigateOneStepBack() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void o(c cVar) {
        throw null;
    }

    @Override // com.disney.wdpro.opp.dine.common.d
    public void onBackPressed() {
        if (!bp.c.a(this)) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.d
    protected void onCreate(Bundle bundle) {
        ((jy.b) getApplication()).a();
        throw null;
    }

    @Override // com.disney.wdpro.opp.dine.common.d
    protected void onDestroy() {
        super.onDestroy();
        i2();
        throw null;
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        throw null;
    }

    public void onPointerCaptureChanged(boolean z) {
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        throw null;
    }

    protected void onResumeFragments() {
        super/*androidx.fragment.app.r*/.onResumeFragments();
        throw null;
    }

    @Override // com.disney.wdpro.opp.dine.common.d
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        throw null;
    }

    @Override // h00.e.d
    public k00.b r0() {
        new k00.a();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.d, com.disney.wdpro.opp.dine.common.b.f
    public void s() {
        String strJ2 = j2();
        if (v.b(strJ2)) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(g0.b(getApplicationContext(), strJ2));
    }

    @Override // v00.f.b
    public void s0() {
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void v(DisplayCard displayCard) {
    }

    @Override // com.disney.wdpro.opp.dine.common.d, com.disney.wdpro.opp.dine.common.b.InterfaceC0012b
    public String w() {
        String str = this.arrivalWindowSelected;
        return str != null ? str : "";
    }

    @Override // com.disney.wdpro.opp.dine.common.d, com.disney.wdpro.opp.dine.common.b.e
    public boolean x(boolean z) {
        if (!this.needToPullNowBrickSelectedFlag) {
            return z;
        }
        this.needToPullNowBrickSelectedFlag = false;
        return this.nowBrickSelected;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentFragment.b
    public void y() {
    }
}
