package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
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

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", "arrivalWindowsRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTime", "endTime", "invoke-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetArrivalWindowsByFacilityUseCaseImpl implements GetArrivalWindowsByFacilityUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowsRepository;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Inject
    public GetArrivalWindowsByFacilityUseCaseImpl(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowsRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.arrivalWindowsRepository = mobileOrderArrivalWindowsRepository;
        this.authenticationManager = authenticationManager;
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
