package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowError;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.FreezeArrivalTimeWindowResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import hq.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nq.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0086B¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FreezeArrivalTimeWindowUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "repository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "homeScreenResourceWrapper", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;)V", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorCtaAction", "Lhq/e;", "buildDefaultErrorModel", "(Lkotlin/jvm/functions/Function0;)Lhq/e;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offerId", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isNowBrickSelected", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;", "invoke", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FreezeArrivalTimeWindowUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderHomeResourceWrapper homeScreenResourceWrapper;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final MobileOrderArrivalWindowsRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FreezeArrivalTimeWindowUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FreezeArrivalTimeWindowUseCase", f = "FreezeArrivalTimeWindowUseCase.kt", i = {0, 0, 0, 0, 0}, l = {45}, m = "invoke", n = {"offerId", "facilityId", "errorCtaAction", "isNowBrickSelected", "isMaxOrderBookingError"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FreezeArrivalTimeWindowUseCase.this.invoke(null, null, false, null, this);
        }
    }

    @Inject
    public FreezeArrivalTimeWindowUseCase(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull AuthenticationManager authenticationManager, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "repository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeResourceWrapper, "homeScreenResourceWrapper");
        this.repository = mobileOrderArrivalWindowsRepository;
        this.authenticationManager = authenticationManager;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.homeScreenResourceWrapper = mobileOrderHomeResourceWrapper;
    }

    private final e buildDefaultErrorModel(Function0<Unit> errorCtaAction) {
        String freezeAtwErrorIcon = this.mobileOrderCopyProvider.getFreezeAtwErrorIcon();
        int iN = freezeAtwErrorIcon != null ? y.n(freezeAtwErrorIcon, this.homeScreenResourceWrapper.getFreezeArrivalWindowErrorIcon()) : y.n(this.homeScreenResourceWrapper.getFreezeArrivalWindowErrorIcon(), this.homeScreenResourceWrapper.getFreezeArrivalWindowErrorIcon());
        long jO = a.o();
        long jK = i0.b.k();
        long jC = a.C();
        String freezeAtwErrorText = this.mobileOrderCopyProvider.getFreezeAtwErrorText();
        if (freezeAtwErrorText == null) {
            freezeAtwErrorText = this.homeScreenResourceWrapper.getFreezeArrivalTimeWindowErrorMessage();
        }
        String str = freezeAtwErrorText;
        String freezeAtwErrorCtaText = this.mobileOrderCopyProvider.getFreezeAtwErrorCtaText();
        if (freezeAtwErrorCtaText == null) {
            freezeAtwErrorCtaText = this.homeScreenResourceWrapper.getFreezeArrivalWindowErrorCtaText();
        }
        return new e(iN, jO, 0L, jK, (String) null, 0L, 0L, str, jC, 0L, freezeAtwErrorCtaText, false, errorCtaAction, 2676, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object invoke$default(FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, String str, String str2, boolean z, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return freezeArrivalTimeWindowUseCase.invoke(str, str2, z, function0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull String str, @NotNull String str2, boolean z, @Nullable Function0<Unit> function0, @NotNull Continuation<? super FreezeArrivalTimeWindowResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        e eVarBuildDefaultErrorModel;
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
                    MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = this.repository;
                    String strA = com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass1.L$2 = function0;
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 1;
                    objFreeze = mobileOrderArrivalWindowsRepository.freeze(str, strA, str2, anonymousClass1);
                    if (objFreeze == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = 0;
                } catch (Exception unused) {
                    i = 0;
                    eVarBuildDefaultErrorModel = buildDefaultErrorModel(function0);
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = anonymousClass1.I$0;
                z = anonymousClass1.Z$0;
                function0 = (Function0) anonymousClass1.L$2;
                try {
                    ResultKt.throwOnFailure(objFreeze);
                } catch (Exception unused2) {
                    eVarBuildDefaultErrorModel = buildDefaultErrorModel(function0);
                }
            }
            eVarBuildDefaultErrorModel = null;
            freezeArrivalWindowResponseModel = (FreezeArrivalWindowResponseModel) objFreeze;
        } catch (com.disney.wdpro.httpclient.i0 e) {
            ArrivalWindowError arrivalWindowError = (ArrivalWindowError) e.getServiceError();
            i = (arrivalWindowError == null || (error = arrivalWindowError.getError()) == null || (code = error.getCode()) == null || Integer.parseInt(code) != 10013) ? 0 : 1;
            eVarBuildDefaultErrorModel = i == 0 ? buildDefaultErrorModel(function0) : null;
        }
        return new FreezeArrivalTimeWindowResponse(freezeArrivalWindowResponseModel, eVarBuildDefaultErrorModel, z, i != 0);
    }
}
