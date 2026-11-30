package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0096B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "arrivalWindowsRepository", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/httpclient/authentication/f;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "startTime", "endTime", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "invoke-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Lcom/disney/wdpro/httpclient/authentication/f;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetArrivalWindowsByFacilityUseCaseImpl implements GetArrivalWindowsByFacilityUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowsRepository;

    @NotNull
    private final f authenticationManager;

    @Inject
    public GetArrivalWindowsByFacilityUseCaseImpl(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowsRepository");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.arrivalWindowsRepository = mobileOrderArrivalWindowsRepository;
        this.authenticationManager = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-BWLJW6A */
    public Object mo80invokeBWLJW6A(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<ArrivalWindowResponseModel>> continuation) {
        GetArrivalWindowsByFacilityUseCaseImpl$invoke$1 getArrivalWindowsByFacilityUseCaseImpl$invoke$1;
        if (continuation instanceof GetArrivalWindowsByFacilityUseCaseImpl$invoke$1) {
            getArrivalWindowsByFacilityUseCaseImpl$invoke$1 = (GetArrivalWindowsByFacilityUseCaseImpl$invoke$1) continuation;
            int i = getArrivalWindowsByFacilityUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                getArrivalWindowsByFacilityUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                getArrivalWindowsByFacilityUseCaseImpl$invoke$1 = new GetArrivalWindowsByFacilityUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            getArrivalWindowsByFacilityUseCaseImpl$invoke$1 = new GetArrivalWindowsByFacilityUseCaseImpl$invoke$1(this, continuation);
        }
        GetArrivalWindowsByFacilityUseCaseImpl$invoke$1 getArrivalWindowsByFacilityUseCaseImpl$invoke$2 = getArrivalWindowsByFacilityUseCaseImpl$invoke$1;
        Object arrivalWindowsByFacility = getArrivalWindowsByFacilityUseCaseImpl$invoke$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = getArrivalWindowsByFacilityUseCaseImpl$invoke$2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(arrivalWindowsByFacility);
                MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = this.arrivalWindowsRepository;
                String strA = a.a(this.authenticationManager);
                getArrivalWindowsByFacilityUseCaseImpl$invoke$2.L$0 = SpillingKt.nullOutSpilledVariable(str);
                getArrivalWindowsByFacilityUseCaseImpl$invoke$2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                getArrivalWindowsByFacilityUseCaseImpl$invoke$2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                getArrivalWindowsByFacilityUseCaseImpl$invoke$2.label = 1;
                arrivalWindowsByFacility = mobileOrderArrivalWindowsRepository.getArrivalWindowsByFacility(str, strA, str2, str3, getArrivalWindowsByFacilityUseCaseImpl$invoke$2);
                if (arrivalWindowsByFacility == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(arrivalWindowsByFacility);
            }
            return Result.constructor-impl((ArrivalWindowResponseModel) arrivalWindowsByFacility);
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
