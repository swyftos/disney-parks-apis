package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BuildListDinePlanBalanceUseCaseImpl$invoke$2 extends FunctionReferenceImpl implements Function1<Integer, String> {
    BuildListDinePlanBalanceUseCaseImpl$invoke$2(Object obj) {
        super(1, obj, MobileOrderCopyProvider.class, "dinePlanBalanceRedeemed", "dinePlanBalanceRedeemed(I)Ljava/lang/String;", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final String invoke(int i) {
        return ((MobileOrderCopyProvider) ((CallableReference) this).receiver).dinePlanBalanceRedeemed(i);
    }
}
