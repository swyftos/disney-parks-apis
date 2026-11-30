package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.R;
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
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.ArrayList;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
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
    */
    private final int findDrawableResByCouponDetailCode(String code) {
        int iHashCode = code.hashCode();
        if (iHashCode != 2576) {
            if (iHashCode != 2578) {
                if (iHashCode != 2594) {
                    if (iHashCode != 2619) {
                        if (iHashCode != 2651) {
                            if (iHashCode != 2669) {
                                if (iHashCode == 2671 && code.equals("TC")) {
                                    return R.drawable.opp_dine_plan_balance_ts_child;
                                }
                            } else if (code.equals("TA")) {
                                return R.drawable.opp_dine_plan_balance_ts_adult;
                            }
                        } else if (code.equals("SN")) {
                            return R.drawable.opp_dine_plan_balance_snack;
                        }
                    } else if (code.equals("RM")) {
                        return R.drawable.opp_dine_plan_balance_mug;
                    }
                }
            } else if (code.equals("QC")) {
                return R.drawable.opp_dine_plan_balance_qs_child;
            }
            return R.drawable.opp_dine_plan_balance_qs_adult;
        }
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
