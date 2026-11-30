package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.CouponDetail;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceFaqRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceInfoRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceUpdatedRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.DinePlanBalanceRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies.DinePlanBalanceItemModelCopy;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies.DinePlanInfoModelCopies;
import java.util.ArrayList;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/BuildListDinePlanBalanceUseCase;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "remoteCopyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "code", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "findDrawableResByCouponDetailCode", "(Ljava/lang/String;)I", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", "invoke-d1pmJ48", "()Ljava/lang/Object;", "invoke", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildListDinePlanBalanceUseCaseImpl implements BuildListDinePlanBalanceUseCase {
    public static final int $stable = 8;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final MobileOrderCopyProvider remoteCopyProvider;

    @NotNull
    private final x time;

    @Inject
    public BuildListDinePlanBalanceUseCaseImpl(@NotNull OppSession oppSession, @NotNull x xVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "remoteCopyProvider");
        this.oppSession = oppSession;
        this.time = xVar;
        this.remoteCopyProvider = mobileOrderCopyProvider;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        if (r2.equals("QS") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006c, code lost:
    
        if (r2.equals("QA") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0073, code lost:
    
        return com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_qs_adult;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int findDrawableResByCouponDetailCode(java.lang.String r2) {
        /*
            r1 = this;
            int r1 = r2.hashCode()
            r0 = 2576(0xa10, float:3.61E-42)
            if (r1 == r0) goto L66
            r0 = 2578(0xa12, float:3.613E-42)
            if (r1 == r0) goto L5a
            r0 = 2594(0xa22, float:3.635E-42)
            if (r1 == r0) goto L51
            r0 = 2619(0xa3b, float:3.67E-42)
            if (r1 == r0) goto L45
            r0 = 2651(0xa5b, float:3.715E-42)
            if (r1 == r0) goto L39
            r0 = 2669(0xa6d, float:3.74E-42)
            if (r1 == r0) goto L2d
            r0 = 2671(0xa6f, float:3.743E-42)
            if (r1 == r0) goto L21
            goto L6e
        L21:
            java.lang.String r1 = "TC"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L2a
            goto L6e
        L2a:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_ts_child
            return r1
        L2d:
            java.lang.String r1 = "TA"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L36
            goto L6e
        L36:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_ts_adult
            return r1
        L39:
            java.lang.String r1 = "SN"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L42
            goto L6e
        L42:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_snack
            return r1
        L45:
            java.lang.String r1 = "RM"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L4e
            goto L6e
        L4e:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_mug
            return r1
        L51:
            java.lang.String r1 = "QS"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L71
            goto L6e
        L5a:
            java.lang.String r1 = "QC"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L63
            goto L6e
        L63:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_qs_child
            return r1
        L66:
            java.lang.String r1 = "QA"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L71
        L6e:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_qs_adult
            return r1
        L71:
            int r1 = com.disney.wdpro.opp.dine.R.drawable.opp_dine_plan_balance_qs_adult
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCaseImpl.findDrawableResByCouponDetailCode(java.lang.String):int");
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCase
    @NotNull
    /* JADX INFO: renamed from: invoke-d1pmJ48 */
    public Object mo28invoked1pmJ48() {
        try {
            ArrayList arrayList = new ArrayList();
            DinePlan dinePlan = this.oppSession.getDinePlanStatus().getDinePlan();
            if (dinePlan != null && dinePlan.getCouponDetails() != null) {
                for (CouponDetail couponDetail : dinePlan.getCouponDetails()) {
                    DinePlanBalanceRecyclerModel.Builder builder = new DinePlanBalanceRecyclerModel.Builder();
                    String couponCode = couponDetail.getCouponCode();
                    Intrinsics.checkNotNullExpressionValue(couponCode, "getCouponCode(...)");
                    arrayList.add(builder.iconDrawableRes(findDrawableResByCouponDetailCode(couponCode)).title(couponDetail.getCouponDescription()).balance(couponDetail.getAvailable()).issued(couponDetail.getIssued()).redeemed(couponDetail.getRedeemed()).setDinePlanBalanceItemModelCopy(new DinePlanBalanceItemModelCopy(new BuildListDinePlanBalanceUseCaseImpl$invoke$1(this.remoteCopyProvider), new BuildListDinePlanBalanceUseCaseImpl$invoke$2(this.remoteCopyProvider), this.remoteCopyProvider.getDinePlanBalanceAvailable())).build());
                }
            }
            Date date = new Date();
            String str = this.time.B().format(date);
            String str2 = this.time.l().format(date);
            MobileOrderCopyProvider mobileOrderCopyProvider = this.remoteCopyProvider;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            return Result.constructor-impl(new DinePlanBalanceRecyclerModelWrapper(arrayList, new DinePlanBalanceUpdatedRecyclerModel(str, str2, mobileOrderCopyProvider.dinePlanBalanceLastUpdated(str, str2)), new DinePlanBalanceInfoRecyclerModel(new DinePlanInfoModelCopies(this.remoteCopyProvider.getDinePlanBalanceQuickService(), this.remoteCopyProvider.getDinePlanBalanceQuickServiceText(), this.remoteCopyProvider.getDinePlanBalanceSnacks(), this.remoteCopyProvider.getDinePlanBalanceSnacksText(), this.remoteCopyProvider.getDinePlanBalanceKnowBeforeOrder(), this.remoteCopyProvider.getDinePlanBalanceKnowBeforeOrderText(), this.remoteCopyProvider.getDinePlanBalanceDinePlan(), this.remoteCopyProvider.getDinePlanBalanceDinePlanParagraph1(), this.remoteCopyProvider.getDinePlanBalanceDinePlanParagraph2(), this.remoteCopyProvider.getDinePlanBalanceDisclaimer())), new DinePlanBalanceFaqRecyclerModel(this.remoteCopyProvider.getDinePlanBalanceFaq())));
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
