package com.disney.wdpro.opp.dine.mvvm.menu.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;", "mobileOrderApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;", "orderPlatformApiClient", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "startTime", "endTime", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;", "getFacilityMenuWrapper-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilityMenuWrapper", "Ljava/util/Date;", "date", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;", "getDinePlanEligibility-gIAlu-s", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDinePlanEligibility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "getFacilityById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilityById", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMenuRepositoryImpl implements MobileOrderMenuRepository {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderApiClient mobileOrderApiClient;

    @NotNull
    private final OrderPlatformApiClient orderPlatformApiClient;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final x time;

    @Inject
    public MobileOrderMenuRepositoryImpl(@NotNull MobileOrderApiClient mobileOrderApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull ProfileManager profileManager, @NotNull x xVar, @NotNull OrderPlatformApiClient orderPlatformApiClient) {
        Intrinsics.checkNotNullParameter(mobileOrderApiClient, "mobileOrderApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orderPlatformApiClient, "orderPlatformApiClient");
        this.mobileOrderApiClient = mobileOrderApiClient;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.time = xVar;
        this.orderPlatformApiClient = orderPlatformApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository
    @Nullable
    /* JADX INFO: renamed from: getDinePlanEligibility-gIAlu-s */
    public Object mo217getDinePlanEligibilitygIAlus(@NotNull Date date, @NotNull Continuation<? super Result<? extends DinePlan>> continuation) {
        MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1 mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1;
        if (continuation instanceof MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1) {
            mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1 = (MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1) continuation;
            int i = mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.label = i - Integer.MIN_VALUE;
            } else {
                mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1 = new MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1(this, continuation);
            }
        } else {
            mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1 = new MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1(this, continuation);
        }
        Object aggregatedProfileAsync = mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(aggregatedProfileAsync);
                ProfileManager profileManager = this.profileManager;
                mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.L$0 = date;
                mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.label = 1;
                aggregatedProfileAsync = profileManager.getAggregatedProfileAsync(mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1);
                if (aggregatedProfileAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                date = (Date) mobileOrderMenuRepositoryImpl$getDinePlanEligibility$1.L$0;
                ResultKt.throwOnFailure(aggregatedProfileAsync);
            }
            return Result.constructor-impl(this.mobileOrderApiClient.getDinePlanEligibility(a.a(this.authenticationManager), ((Profile) aggregatedProfileAsync).getXid(), this.time.y().format(date)));
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository
    @Nullable
    /* JADX INFO: renamed from: getFacilityById-gIAlu-s */
    public Object mo218getFacilityByIdgIAlus(@NotNull String str, @NotNull Continuation<? super Result<Facility>> continuation) {
        try {
            p pVarFetchFacilityById = this.orderPlatformApiClient.fetchFacilityById(str);
            if (pVarFetchFacilityById.d()) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(pVarFetchFacilityById.c());
            }
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new Exception("Facility not found")));
        } catch (Exception e) {
            Result.Companion companion3 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository
    @Nullable
    /* JADX INFO: renamed from: getFacilityMenuWrapper-BWLJW6A */
    public Object mo219getFacilityMenuWrapperBWLJW6A(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super Result<FacilityWrapper>> continuation) {
        try {
            return Result.constructor-impl(this.mobileOrderApiClient.getFacilityMenu(str, a.a(this.authenticationManager), str2, str3));
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new MenuErrorException(null, e)));
        }
    }
}
