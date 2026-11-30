package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button;

import com.disney.wdpro.analytics.o;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamDPayPaymentBtnFragment_MembersInjector implements b<OrionPamDPayPaymentBtnFragment> {
    private final j<o> crashHelperProvider;

    private OrionPamDPayPaymentBtnFragment_MembersInjector(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static b<OrionPamDPayPaymentBtnFragment> create(j<o> jVar) {
        return new OrionPamDPayPaymentBtnFragment_MembersInjector(jVar);
    }

    public static void injectCrashHelper(OrionPamDPayPaymentBtnFragment orionPamDPayPaymentBtnFragment, o oVar) {
        orionPamDPayPaymentBtnFragment.crashHelper = oVar;
    }

    public void injectMembers(OrionPamDPayPaymentBtnFragment orionPamDPayPaymentBtnFragment) {
        injectCrashHelper(orionPamDPayPaymentBtnFragment, (o) this.crashHelperProvider.get());
    }
}
