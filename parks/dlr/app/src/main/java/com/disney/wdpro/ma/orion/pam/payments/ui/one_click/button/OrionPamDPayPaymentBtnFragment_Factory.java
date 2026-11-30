package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamDPayPaymentBtnFragment_Factory implements e<OrionPamDPayPaymentBtnFragment> {
    private final j<o> crashHelperProvider;
    private final j<o> crashHelperProvider2;

    private OrionPamDPayPaymentBtnFragment_Factory(j<o> jVar, j<o> jVar2) {
        this.crashHelperProvider = jVar;
        this.crashHelperProvider2 = jVar2;
    }

    public static OrionPamDPayPaymentBtnFragment_Factory create(j<o> jVar, j<o> jVar2) {
        return new OrionPamDPayPaymentBtnFragment_Factory(jVar, jVar2);
    }

    public static OrionPamDPayPaymentBtnFragment newInstance(o oVar) {
        return new OrionPamDPayPaymentBtnFragment(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamDPayPaymentBtnFragment m148get() {
        OrionPamDPayPaymentBtnFragment orionPamDPayPaymentBtnFragmentNewInstance = newInstance((o) this.crashHelperProvider.get());
        OrionPamDPayPaymentBtnFragment_MembersInjector.injectCrashHelper(orionPamDPayPaymentBtnFragmentNewInstance, (o) this.crashHelperProvider2.get());
        return orionPamDPayPaymentBtnFragmentNewInstance;
    }
}
