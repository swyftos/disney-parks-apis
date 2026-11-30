package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowError;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderFreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/FreezeArrivalWindowUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "arrivalWindowsRepository", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/httpclient/authentication/f;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offerId", "facilityId", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderFreezeArrivalWindowResponseModel;", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Lcom/disney/wdpro/httpclient/authentication/f;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FreezeArrivalWindowUseCaseImpl implements FreezeArrivalWindowUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowsRepository;

    @NotNull
    private final f authenticationManager;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCaseImpl$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCaseImpl", f = "FreezeArrivalWindowUseCaseImpl.kt", i = {0, 0, 0}, l = {26}, m = "invoke", n = {"offerId", "facilityId", "isMaxOrderBookingError"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FreezeArrivalWindowUseCaseImpl.this.invoke(null, null, this);
        }
    }

    @Inject
    public FreezeArrivalWindowUseCaseImpl(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowsRepository");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.arrivalWindowsRepository = mobileOrderArrivalWindowsRepository;
        this.authenticationManager = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super MobileOrderFreezeArrivalWindowResponseModel> continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        Throwable th;
        ArrivalWindowError.Error error;
        String code;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFreeze = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = null;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objFreeze);
                try {
                    MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = this.arrivalWindowsRepository;
                    String strA = a.a(this.authenticationManager);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 1;
                    objFreeze = mobileOrderArrivalWindowsRepository.freeze(str, strA, str2, anonymousClass1);
                    if (objFreeze == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = 0;
                } catch (Throwable th2) {
                    th = th2;
                    i = 0;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = anonymousClass1.I$0;
                try {
                    ResultKt.throwOnFailure(objFreeze);
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            th = null;
            freezeArrivalWindowResponseModel = (FreezeArrivalWindowResponseModel) objFreeze;
        } catch (j0 e) {
            ArrivalWindowError arrivalWindowError = (ArrivalWindowError) e.getServiceError();
            i = (arrivalWindowError == null || (error = arrivalWindowError.getError()) == null || (code = error.getCode()) == null || Integer.parseInt(code) != 10013) ? 0 : 1;
            th = null;
        }
        return new MobileOrderFreezeArrivalWindowResponseModel(freezeArrivalWindowResponseModel, i != 0, th);
    }
}
