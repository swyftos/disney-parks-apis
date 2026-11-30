package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreenError;
import com.disney.wdpro.eservices_ui.olci.domain.AlreadyCheckedInException;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInArguments;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainDataKt;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.domain.GeneralErrorException;
import com.disney.wdpro.eservices_ui.olci.domain.InvalidAuthTokenException;
import com.disney.wdpro.eservices_ui.olci.domain.NotNetworkConnectionException;
import com.disney.wdpro.eservices_ui.olci.domain.ProfileException;
import com.disney.wdpro.eservices_ui.olci.domain.ReservationCancelledException;
import com.disney.wdpro.eservices_ui.olci.domain.ResortItemException;
import com.disney.wdpro.eservices_ui.olci.domain.RoomCheckTravelPlanException;
import com.disney.wdpro.eservices_ui.olci.domain.StaticContentException;
import com.disney.wdpro.eservices_ui.olci.domain.WrongGuestException;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.CommitCheckInDataUseCase;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.GetOlciCopiesUseCase;
import com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfoContentType;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainErrorType;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardError;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.s0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010!\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0015¢\u0006\u0004\b&\u0010\u0019J\u0015\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u001b¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000205088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "checkInRepository", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "olciNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;", "commitCheckInDataUseCase", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;", "getOlciCopiesUseCase", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "analyticsUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "checkInArguments", "", "isLoading", "refreshData", "", "fetchCheckInDataMain", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;ZZ)V", "fetchCheckInDataOnStart", "()V", "dismissError", "", OlciNewRelicUtils.CHECK_IN_SOURCE, "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "dPayErrorState", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;", "dPayProcessBridge", "saveCheckInData", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;)V", "cardProcessSuccess", "commitOlciData", "(Ljava/lang/String;Z)V", "notifyCardProcessError", "Lcom/disney/wdpro/eservices_ui/olci/domain/StaticContentException;", "staticContentException", "trackOLCIStaticContentError", "(Lcom/disney/wdpro/eservices_ui/olci/domain/StaticContentException;)V", SelfEncodeViewModel.ERROR_CODE_KEY, "trackProfileOrResortItemError", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "Lpo0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;", "_checkInState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "checkInState", "Lkotlinx/coroutines/flow/StateFlow;", "getCheckInState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "getCheckInArguments", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "setCheckInArguments", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;)V", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "checkInfoList", "Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "lastAnalyticsData", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,373:1\n230#2,5:374\n230#2,5:379\n*S KotlinDebug\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel\n*L\n69#1:374,5\n249#1:379,5\n*E\n"})
public final class CheckInViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<CheckInMainState> _checkInState;

    @NotNull
    private final OlciAnalyticsUtils analyticsUtils;

    @Nullable
    private CheckInArguments checkInArguments;

    @NotNull
    private final CheckInRepository checkInRepository;

    @NotNull
    private final StateFlow<CheckInMainState> checkInState;

    @Nullable
    private List<? extends CheckInInfo> checkInfoList;

    @NotNull
    private final CommitCheckInDataUseCase commitCheckInDataUseCase;

    @NotNull
    private final GetOlciCopiesUseCase getOlciCopiesUseCase;

    @Nullable
    private AnalyticsData lastAnalyticsData;

    @NotNull
    private final OlciNewRelicUtils olciNewRelicUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$commitOlciData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$commitOlciData$1", f = "CheckInViewModel.kt", i = {0, 0}, l = {305}, m = "invokeSuspend", n = {"$this$launch", CallDialogFragment.MESSAGE_ARGS}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$commitOlciData$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,373:1\n230#2,5:374\n230#2,5:379\n*S KotlinDebug\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$commitOlciData$1\n*L\n315#1:374,5\n322#1:379,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $cardProcessSuccess;
        final /* synthetic */ String $checkInSource;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$checkInSource = str;
            this.$cardProcessSuccess = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CheckInViewModel.this.new AnonymousClass1(this.$checkInSource, this.$cardProcessSuccess, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object obj2;
            MainScreen checkInMainScreenCopies;
            MainScreenError error;
            Object value;
            Object value2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInMainScreenCopies checkInHomeScreenCopies = ((CheckInMainState) CheckInViewModel.this.getCheckInState().getValue()).getCheckInHomeScreenCopies();
                String troubleSavingRequestMessage = (checkInHomeScreenCopies == null || (checkInMainScreenCopies = checkInHomeScreenCopies.getCheckInMainScreenCopies()) == null || (error = checkInMainScreenCopies.getError()) == null) ? null : error.getTroubleSavingRequestMessage();
                if (troubleSavingRequestMessage == null) {
                    troubleSavingRequestMessage = "";
                }
                CommitCheckInDataUseCase commitCheckInDataUseCase = CheckInViewModel.this.commitCheckInDataUseCase;
                String str2 = this.$checkInSource;
                boolean z = this.$cardProcessSuccess;
                this.L$0 = p0Var;
                this.L$1 = troubleSavingRequestMessage;
                this.label = 1;
                Object objM141invoke0E7RQCE = commitCheckInDataUseCase.m141invoke0E7RQCE(str2, z, this);
                if (objM141invoke0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = troubleSavingRequestMessage;
                obj2 = objM141invoke0E7RQCE;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                obj2 = ((Result) obj).unbox-impl();
                str = str3;
            }
            CheckInViewModel checkInViewModel = CheckInViewModel.this;
            if (Result.isSuccess-impl(obj2)) {
                ((Boolean) obj2).getClass();
                AnalyticsData analyticsData = checkInViewModel.lastAnalyticsData;
                if (analyticsData != null) {
                    OlciAnalyticsUtils olciAnalyticsUtils = checkInViewModel.analyticsUtils;
                    String simpleName = Reflection.getOrCreateKotlinClass(p0Var.getClass()).getSimpleName();
                    olciAnalyticsUtils.trackStateOnSuccessfulCheckIn(simpleName != null ? simpleName : "", analyticsData);
                }
                d0 d0Var = checkInViewModel._checkInState;
                do {
                    value2 = d0Var.getValue();
                } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, false, null, false, true, false, null, null, null, null, null, null, null, null, 8182, null)));
            }
            CheckInViewModel checkInViewModel2 = CheckInViewModel.this;
            if (Result.exceptionOrNull-impl(obj2) != null) {
                d0 d0Var2 = checkInViewModel2._checkInState;
                do {
                    value = d0Var2.getValue();
                } while (!d0Var2.c(value, CheckInMainState.copy$default((CheckInMainState) value, false, null, false, false, false, new CheckInMainError(null, str, CheckInMainErrorType.SubmitCheckInInfoError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8158, null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$fetchCheckInDataMain$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$fetchCheckInDataMain$2", f = "CheckInViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2}, l = {80, 96, 205}, m = "invokeSuspend", n = {"$this$launch", "copiesDeferred", "$this$launch", "copiesDeferred", "copies", "$this$launch", "copiesDeferred", "copies", "exception", "$i$a$-onFailure-CheckInViewModel$fetchCheckInDataMain$2$3"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$6", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$fetchCheckInDataMain$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,373:1\n230#2,5:374\n230#2,5:379\n230#2,5:384\n230#2,5:389\n230#2,5:394\n230#2,5:399\n230#2,5:404\n230#2,5:409\n230#2,5:414\n230#2,5:419\n230#2,5:424\n230#2,5:429\n230#2,5:434\n*S KotlinDebug\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$fetchCheckInDataMain$2\n*L\n82#1:374,5\n104#1:379,5\n124#1:384,5\n132#1:389,5\n144#1:394,5\n154#1:399,5\n163#1:404,5\n172#1:409,5\n184#1:414,5\n195#1:419,5\n209#1:424,5\n216#1:429,5\n225#1:434,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInArguments $checkInArguments;
        final /* synthetic */ boolean $refreshData;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CheckInArguments checkInArguments, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$checkInArguments = checkInArguments;
            this.$refreshData = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = CheckInViewModel.this.new AnonymousClass2(this.$checkInArguments, this.$refreshData, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:132:0x0457  */
        /* JADX WARN: Code duplicated, block: B:51:0x0146  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:61:0x01be  */
        /* JADX WARN: Code duplicated, block: B:63:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:67:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:69:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:73:0x0237  */
        public final Object invokeSuspend(Object obj) {
            w0 w0VarB;
            Object objAwait;
            Object objMo71getCheckInDatahUnOzRk;
            w0 w0Var;
            Object obj2;
            Object value;
            CheckInMainState checkInMainState;
            String str;
            String title;
            CheckInAllCopies strings;
            MainScreen mainScreen;
            CheckInAllCopies strings2;
            MainScreen mainScreen2;
            CheckInViewModel checkInViewModel;
            CheckInViewModel checkInViewModel2;
            Throwable th;
            d0 d0Var;
            Object value2;
            Object value3;
            Object objMo72isValidSessionIoAF18A;
            CheckInViewModel checkInViewModel3;
            CheckInArguments checkInArguments;
            Object value4;
            Object value5;
            Object value6;
            Object value7;
            Object value8;
            d0 d0Var2;
            Object value9;
            d0 d0Var3;
            Object value10;
            CheckInMainData checkInMainData;
            d0 d0Var4;
            Object value11;
            Object value12;
            Object value13;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1(CheckInViewModel.this, null), 3, (Object) null);
                this.L$0 = p0Var;
                this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.label = 1;
                objAwait = w0VarB.await(this);
                if (objAwait != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                w0VarB = (w0) this.L$1;
                ResultKt.throwOnFailure(obj);
                objAwait = obj;
            } else {
                if (i == 2) {
                    obj2 = this.L$2;
                    w0Var = (w0) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objMo71getCheckInDatahUnOzRk = ((Result) obj).unbox-impl();
                    checkInViewModel = CheckInViewModel.this;
                    if (Result.isSuccess-impl(objMo71getCheckInDatahUnOzRk)) {
                        checkInMainData = (CheckInMainData) objMo71getCheckInDatahUnOzRk;
                        checkInViewModel.lastAnalyticsData = checkInMainData.getAnalyticsData();
                        d0Var4 = checkInViewModel._checkInState;
                        do {
                            value11 = d0Var4.getValue();
                        } while (!d0Var4.c(value11, CheckInMainState.copy$default((CheckInMainState) value11, false, CheckInMainDataKt.toCheckInInfoList(checkInMainData), false, false, false, null, checkInMainData.getCheckInMainScreenCopies(), checkInMainData.getCheckInMainScreenCardsCopies(), checkInViewModel.checkInRepository.getNotificationSelections(), null, checkInMainData.getCheckInSource(), null, null, 6684, null)));
                        checkInViewModel.checkInfoList = CheckInMainDataKt.toCheckInInfoList(checkInMainData);
                        OlciAnalyticsUtils olciAnalyticsUtils = checkInViewModel.analyticsUtils;
                        String simpleName = Reflection.getOrCreateKotlinClass(p0Var.getClass()).getSimpleName();
                        olciAnalyticsUtils.trackOlciMainPageState(simpleName != null ? simpleName : "", checkInViewModel.lastAnalyticsData);
                    }
                    checkInViewModel2 = CheckInViewModel.this;
                    CheckInArguments checkInArguments2 = this.$checkInArguments;
                    th = Result.exceptionOrNull-impl(objMo71getCheckInDatahUnOzRk);
                    if (th != null) {
                        if (th instanceof AlreadyCheckedInException) {
                            checkInViewModel2.trackProfileOrResortItemError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E3);
                            d0Var3 = checkInViewModel2._checkInState;
                            do {
                                value10 = d0Var3.getValue();
                            } while (!d0Var3.c(value10, CheckInMainState.copy$default((CheckInMainState) value10, false, null, true, false, false, null, null, null, null, null, null, null, null, 8187, null)));
                        } else if (th instanceof WrongGuestException) {
                            d0Var2 = checkInViewModel2._checkInState;
                            do {
                                value9 = d0Var2.getValue();
                            } while (!d0Var2.c(value9, CheckInMainState.copy$default((CheckInMainState) value9, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.WrongGuestError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (!(th instanceof ReservationCancelledException) || (th instanceof GeneralErrorException)) {
                            d0Var = checkInViewModel2._checkInState;
                            do {
                                value2 = d0Var.getValue();
                            } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.CheckInError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (th instanceof NotNetworkConnectionException) {
                            d0 d0Var5 = checkInViewModel2._checkInState;
                            do {
                                value8 = d0Var5.getValue();
                            } while (!d0Var5.c(value8, CheckInMainState.copy$default((CheckInMainState) value8, false, null, false, false, false, new CheckInMainError(null, null, CheckInMainErrorType.NetworkConnectionError.INSTANCE, 3, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (th instanceof RoomCheckTravelPlanException) {
                            d0 d0Var6 = checkInViewModel2._checkInState;
                            do {
                                value7 = d0Var6.getValue();
                            } while (!d0Var6.c(value7, CheckInMainState.copy$default((CheckInMainState) value7, false, null, false, false, false, new CheckInMainError(null, null, CheckInMainErrorType.RoomCheckTravelPlanError.INSTANCE, 3, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (th instanceof StaticContentException) {
                            checkInViewModel2.trackOLCIStaticContentError((StaticContentException) th);
                            d0 d0Var7 = checkInViewModel2._checkInState;
                            do {
                                value6 = d0Var7.getValue();
                            } while (!d0Var7.c(value6, CheckInMainState.copy$default((CheckInMainState) value6, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.StaticContentError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (th instanceof ResortItemException) {
                            checkInViewModel2.trackProfileOrResortItemError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E1);
                            d0 d0Var8 = checkInViewModel2._checkInState;
                            do {
                                value5 = d0Var8.getValue();
                            } while (!d0Var8.c(value5, CheckInMainState.copy$default((CheckInMainState) value5, false, null, false, false, false, new CheckInMainError(null, null, CheckInMainErrorType.CheckInError.INSTANCE, 3, null), null, null, null, null, null, null, null, 8159, null)));
                        } else if (th instanceof ProfileException) {
                            checkInViewModel2.trackProfileOrResortItemError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E2);
                            d0 d0Var9 = checkInViewModel2._checkInState;
                            do {
                                value4 = d0Var9.getValue();
                            } while (!d0Var9.c(value4, CheckInMainState.copy$default((CheckInMainState) value4, false, null, false, false, false, new CheckInMainError(null, null, CheckInMainErrorType.CheckInError.INSTANCE, 3, null), null, null, null, null, null, null, null, 8159, null)));
                        } else {
                            if (th instanceof InvalidAuthTokenException) {
                                CheckInRepository checkInRepository = checkInViewModel2.checkInRepository;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$3 = objMo71getCheckInDatahUnOzRk;
                                this.L$4 = checkInViewModel2;
                                this.L$5 = checkInArguments2;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(th);
                                this.I$0 = 0;
                                this.label = 3;
                                objMo72isValidSessionIoAF18A = checkInRepository.mo72isValidSessionIoAF18A(this);
                                if (objMo72isValidSessionIoAF18A != coroutine_suspended) {
                                    checkInViewModel3 = checkInViewModel2;
                                    checkInArguments = checkInArguments2;
                                }
                                return coroutine_suspended;
                            }
                            d0 d0Var10 = checkInViewModel2._checkInState;
                            do {
                                value3 = d0Var10.getValue();
                            } while (!d0Var10.c(value3, CheckInMainState.copy$default((CheckInMainState) value3, false, null, false, false, false, null, null, null, null, null, null, null, null, 8190, null)));
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CheckInArguments checkInArguments3 = (CheckInArguments) this.L$5;
                CheckInViewModel checkInViewModel4 = (CheckInViewModel) this.L$4;
                ResultKt.throwOnFailure(obj);
                objMo72isValidSessionIoAF18A = ((Result) obj).unbox-impl();
                checkInArguments = checkInArguments3;
                checkInViewModel3 = checkInViewModel4;
            }
            if (Result.isSuccess-impl(objMo72isValidSessionIoAF18A)) {
                if (((Boolean) objMo72isValidSessionIoAF18A).booleanValue()) {
                    CheckInViewModel.fetchCheckInDataMain$default(checkInViewModel3, checkInArguments, false, false, 6, null);
                } else {
                    d0 d0Var11 = checkInViewModel3._checkInState;
                    do {
                        value13 = d0Var11.getValue();
                    } while (!d0Var11.c(value13, CheckInMainState.copy$default((CheckInMainState) value13, false, null, false, false, true, null, null, null, null, null, null, null, null, 8175, null)));
                }
            }
            if (Result.exceptionOrNull-impl(objMo72isValidSessionIoAF18A) != null) {
                d0 d0Var12 = checkInViewModel3._checkInState;
                do {
                    value12 = d0Var12.getValue();
                } while (!d0Var12.c(value12, CheckInMainState.copy$default((CheckInMainState) value12, false, null, false, false, true, null, null, null, null, null, null, null, null, 8175, null)));
            }
            Result.box-impl(objMo72isValidSessionIoAF18A);
            return Unit.INSTANCE;
            w0 w0Var2 = w0VarB;
            Object obj3 = ((Result) objAwait).unbox-impl();
            CheckInViewModel checkInViewModel5 = CheckInViewModel.this;
            if (Result.isSuccess-impl(obj3)) {
                CheckInStaticCopies checkInStaticCopies = (CheckInStaticCopies) obj3;
                d0 d0Var13 = checkInViewModel5._checkInState;
                do {
                    value = d0Var13.getValue();
                    checkInMainState = (CheckInMainState) value;
                    String loadingText = (checkInStaticCopies == null || (strings2 = checkInStaticCopies.getStrings()) == null || (mainScreen2 = strings2.getMainScreen()) == null) ? null : mainScreen2.getLoadingText();
                    str = loadingText == null ? "" : loadingText;
                    title = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (mainScreen = strings.getMainScreen()) == null) ? null : mainScreen.getTitle();
                } while (!d0Var13.c(value, CheckInMainState.copy$default(checkInMainState, false, null, false, false, false, null, null, null, null, null, null, str, title == null ? "" : title, 2047, null)));
            }
            CheckInRepository checkInRepository2 = CheckInViewModel.this.checkInRepository;
            String reservationNumber = this.$checkInArguments.getReservationNumber();
            String sourceCheckIn = this.$checkInArguments.getSourceCheckIn();
            if (sourceCheckIn == null) {
                sourceCheckIn = "Undefined";
            }
            String localeAsString = this.$checkInArguments.getLocaleAsString();
            String pageKey = this.$checkInArguments.getPageKey();
            boolean z = this.$refreshData;
            this.L$0 = p0Var;
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
            this.label = 2;
            objMo71getCheckInDatahUnOzRk = checkInRepository2.mo71getCheckInDatahUnOzRk(reservationNumber, sourceCheckIn, localeAsString, pageKey, z, this);
            if (objMo71getCheckInDatahUnOzRk != coroutine_suspended) {
                w0Var = w0Var2;
                obj2 = obj3;
                checkInViewModel = CheckInViewModel.this;
                if (Result.isSuccess-impl(objMo71getCheckInDatahUnOzRk)) {
                    checkInMainData = (CheckInMainData) objMo71getCheckInDatahUnOzRk;
                    checkInViewModel.lastAnalyticsData = checkInMainData.getAnalyticsData();
                    d0Var4 = checkInViewModel._checkInState;
                    do {
                        value11 = d0Var4.getValue();
                    } while (!d0Var4.c(value11, CheckInMainState.copy$default((CheckInMainState) value11, false, CheckInMainDataKt.toCheckInInfoList(checkInMainData), false, false, false, null, checkInMainData.getCheckInMainScreenCopies(), checkInMainData.getCheckInMainScreenCardsCopies(), checkInViewModel.checkInRepository.getNotificationSelections(), null, checkInMainData.getCheckInSource(), null, null, 6684, null)));
                    checkInViewModel.checkInfoList = CheckInMainDataKt.toCheckInInfoList(checkInMainData);
                    OlciAnalyticsUtils olciAnalyticsUtils2 = checkInViewModel.analyticsUtils;
                    String simpleName2 = Reflection.getOrCreateKotlinClass(p0Var.getClass()).getSimpleName();
                    olciAnalyticsUtils2.trackOlciMainPageState(simpleName2 != null ? simpleName2 : "", checkInViewModel.lastAnalyticsData);
                }
                checkInViewModel2 = CheckInViewModel.this;
                CheckInArguments checkInArguments4 = this.$checkInArguments;
                th = Result.exceptionOrNull-impl(objMo71getCheckInDatahUnOzRk);
                if (th != null) {
                    if (th instanceof AlreadyCheckedInException) {
                        checkInViewModel2.trackProfileOrResortItemError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E3);
                        d0Var3 = checkInViewModel2._checkInState;
                        do {
                            value10 = d0Var3.getValue();
                        } while (!d0Var3.c(value10, CheckInMainState.copy$default((CheckInMainState) value10, false, null, true, false, false, null, null, null, null, null, null, null, null, 8187, null)));
                    } else if (th instanceof WrongGuestException) {
                        d0Var2 = checkInViewModel2._checkInState;
                        do {
                            value9 = d0Var2.getValue();
                        } while (!d0Var2.c(value9, CheckInMainState.copy$default((CheckInMainState) value9, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.WrongGuestError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                    } else if (th instanceof ReservationCancelledException) {
                        d0Var = checkInViewModel2._checkInState;
                        do {
                            value2 = d0Var.getValue();
                        } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.CheckInError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                    } else {
                        d0Var = checkInViewModel2._checkInState;
                        do {
                            value2 = d0Var.getValue();
                        } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, false, null, false, false, false, new CheckInMainError(null, th.getMessage(), CheckInMainErrorType.CheckInError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                    }
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$fetchCheckInDataOnStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$fetchCheckInDataOnStart$1", f = "CheckInViewModel.kt", i = {0, 0}, l = {239}, m = "invokeSuspend", n = {"args", "$i$a$-let-CheckInViewModel$fetchCheckInDataOnStart$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C02191 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        C02191(Continuation<? super C02191> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInViewModel.this.new C02191(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            CheckInArguments checkInArguments;
            Object obj2;
            CheckInViewModel checkInViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInArguments checkInArguments2 = CheckInViewModel.this.getCheckInArguments();
                if (checkInArguments2 != null) {
                    CheckInViewModel checkInViewModel2 = CheckInViewModel.this;
                    CheckInRepository checkInRepository = checkInViewModel2.checkInRepository;
                    this.L$0 = checkInViewModel2;
                    this.L$1 = checkInArguments2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objMo72isValidSessionIoAF18A = checkInRepository.mo72isValidSessionIoAF18A(this);
                    if (objMo72isValidSessionIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    checkInArguments = checkInArguments2;
                    obj2 = objMo72isValidSessionIoAF18A;
                    checkInViewModel = checkInViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            checkInArguments = (CheckInArguments) this.L$1;
            checkInViewModel = (CheckInViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = ((Result) obj).unbox-impl();
            if (Result.isSuccess-impl(obj2) && ((Boolean) obj2).booleanValue()) {
                checkInViewModel.fetchCheckInDataMain(checkInArguments, true, true);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$notifyCardProcessError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$notifyCardProcessError$1", f = "CheckInViewModel.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$notifyCardProcessError$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,373:1\n230#2,5:374\n*S KotlinDebug\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$notifyCardProcessError$1\n*L\n341#1:374,5\n*E\n"})
    static final class C02201 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MainScreen $mainScreenCopies;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02201(MainScreen mainScreen, Continuation<? super C02201> continuation) {
            super(2, continuation);
            this.$mainScreenCopies = mainScreen;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInViewModel.this.new C02201(this.$mainScreenCopies, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objUpdateCheckInCards;
            Object value;
            MainScreenError error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInRepository checkInRepository = CheckInViewModel.this.checkInRepository;
                this.label = 1;
                objUpdateCheckInCards = checkInRepository.updateCheckInCards(this);
                if (objUpdateCheckInCards == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objUpdateCheckInCards = obj;
            }
            CheckInMainData checkInMainData = (CheckInMainData) objUpdateCheckInCards;
            MainScreen mainScreen = this.$mainScreenCopies;
            String invalidCreditCardMessage = (mainScreen == null || (error = mainScreen.getError()) == null) ? null : error.getInvalidCreditCardMessage();
            if (invalidCreditCardMessage == null) {
                invalidCreditCardMessage = "";
            }
            String str = invalidCreditCardMessage;
            d0 d0Var = CheckInViewModel.this._checkInState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.c(value, CheckInMainState.copy$default((CheckInMainState) value, false, CheckInMainDataKt.toCheckInInfoList(checkInMainData), false, false, false, new CheckInMainError(null, str, CheckInMainErrorType.DpayError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8156, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$saveCheckInData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$saveCheckInData$1", f = "CheckInViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nCheckInViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$saveCheckInData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,373:1\n1761#2,3:374\n230#3,5:377\n230#3,5:382\n*S KotlinDebug\n*F\n+ 1 CheckInViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel$saveCheckInData$1\n*L\n264#1:374,3\n269#1:377,5\n279#1:382,5\n*E\n"})
    static final class C02211 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $checkInSource;
        final /* synthetic */ OlciAddCreditCardError $dPayErrorState;
        final /* synthetic */ DPayProcessBridge $dPayProcessBridge;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02211(OlciAddCreditCardError olciAddCreditCardError, DPayProcessBridge dPayProcessBridge, String str, Continuation<? super C02211> continuation) {
            super(2, continuation);
            this.$dPayErrorState = olciAddCreditCardError;
            this.$dPayProcessBridge = dPayProcessBridge;
            this.$checkInSource = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInViewModel.this.new C02211(this.$dPayErrorState, this.$dPayProcessBridge, this.$checkInSource, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:43:0x0101  */
        /* JADX WARN: Code duplicated, block: B:45:0x0105  */
        public final Object invokeSuspend(Object obj) {
            Object value;
            CheckInMainState checkInMainState;
            String genericErrorMessage;
            MainScreen checkInMainScreenCopies;
            MainScreenError error;
            d0 d0Var;
            Object value2;
            OlciAddCreditCardError olciAddCreditCardError;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<CheckInInfo> checkInContent = ((CheckInMainState) CheckInViewModel.this.getCheckInState().getValue()).getCheckInContent();
            if ((checkInContent instanceof Collection) && checkInContent.isEmpty()) {
                d0Var = CheckInViewModel.this._checkInState;
                do {
                    value2 = d0Var.getValue();
                } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, true, null, false, false, false, null, null, null, null, null, null, null, null, 8190, null)));
                olciAddCreditCardError = this.$dPayErrorState;
                if (olciAddCreditCardError instanceof OlciAddCreditCardError.ErrorProcessCard) {
                    CheckInViewModel.this.notifyCardProcessError();
                } else if (olciAddCreditCardError instanceof OlciAddCreditCardError.CardSaveSuccess) {
                    this.$dPayProcessBridge.processDPayCards();
                } else if (olciAddCreditCardError instanceof OlciAddCreditCardError.NoError) {
                    CheckInViewModel.commitOlciData$default(CheckInViewModel.this, this.$checkInSource, false, 2, null);
                }
            } else {
                for (CheckInInfo checkInInfo : checkInContent) {
                    if (Intrinsics.areEqual(checkInInfo.isCompleted(), Boxing.boxBoolean(false)) && checkInInfo.getContentType() != CheckInInfoContentType.Optional && (!(checkInInfo instanceof CheckInInfo.CheckInArrivalTime) || ((CheckInInfo.CheckInArrivalTime) checkInInfo).getShowArrivalTime())) {
                        d0 d0Var2 = CheckInViewModel.this._checkInState;
                        CheckInViewModel checkInViewModel = CheckInViewModel.this;
                        do {
                            value = d0Var2.getValue();
                            checkInMainState = (CheckInMainState) value;
                            CheckInMainScreenCopies checkInHomeScreenCopies = ((CheckInMainState) checkInViewModel.getCheckInState().getValue()).getCheckInHomeScreenCopies();
                            genericErrorMessage = (checkInHomeScreenCopies == null || (checkInMainScreenCopies = checkInHomeScreenCopies.getCheckInMainScreenCopies()) == null || (error = checkInMainScreenCopies.getError()) == null) ? null : error.getGenericErrorMessage();
                            if (genericErrorMessage == null) {
                                genericErrorMessage = "";
                            }
                        } while (!d0Var2.c(value, CheckInMainState.copy$default(checkInMainState, false, null, false, false, false, new CheckInMainError(null, genericErrorMessage, CheckInMainErrorType.IncompleteCheckInInfoError.INSTANCE, 1, null), null, null, null, null, null, null, null, 8159, null)));
                    }
                }
                d0Var = CheckInViewModel.this._checkInState;
                do {
                    value2 = d0Var.getValue();
                } while (!d0Var.c(value2, CheckInMainState.copy$default((CheckInMainState) value2, true, null, false, false, false, null, null, null, null, null, null, null, null, 8190, null)));
                olciAddCreditCardError = this.$dPayErrorState;
                if (olciAddCreditCardError instanceof OlciAddCreditCardError.ErrorProcessCard) {
                    CheckInViewModel.this.notifyCardProcessError();
                } else if (olciAddCreditCardError instanceof OlciAddCreditCardError.CardSaveSuccess) {
                    this.$dPayProcessBridge.processDPayCards();
                } else if (olciAddCreditCardError instanceof OlciAddCreditCardError.NoError) {
                    CheckInViewModel.commitOlciData$default(CheckInViewModel.this, this.$checkInSource, false, 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckInViewModel(@NotNull CheckInRepository checkInRepository, @NotNull OlciNewRelicUtils olciNewRelicUtils, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull CommitCheckInDataUseCase commitCheckInDataUseCase, @NotNull GetOlciCopiesUseCase getOlciCopiesUseCase, @NotNull OlciAnalyticsUtils olciAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(checkInRepository, "checkInRepository");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(commitCheckInDataUseCase, "commitCheckInDataUseCase");
        Intrinsics.checkNotNullParameter(getOlciCopiesUseCase, "getOlciCopiesUseCase");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        this.checkInRepository = checkInRepository;
        this.olciNewRelicUtils = olciNewRelicUtils;
        this.profileUserInfoManager = profileUserInfoManager;
        this.commitCheckInDataUseCase = commitCheckInDataUseCase;
        this.getOlciCopiesUseCase = getOlciCopiesUseCase;
        this.analyticsUtils = olciAnalyticsUtils;
        d0<CheckInMainState> d0VarA = s0.a(new CheckInMainState(false, null, false, false, false, null, null, null, null, null, null, null, null, 8191, null));
        this._checkInState = d0VarA;
        this.checkInState = d0VarA;
    }

    public static /* synthetic */ void commitOlciData$default(CheckInViewModel checkInViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        checkInViewModel.commitOlciData(str, z);
    }

    public static /* synthetic */ void fetchCheckInDataMain$default(CheckInViewModel checkInViewModel, CheckInArguments checkInArguments, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        checkInViewModel.fetchCheckInDataMain(checkInArguments, z, z2);
    }

    public final void commitOlciData(@NotNull String checkInSource, boolean cardProcessSuccess) {
        Intrinsics.checkNotNullParameter(checkInSource, OlciNewRelicUtils.CHECK_IN_SOURCE);
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(checkInSource, cardProcessSuccess, null), 3, (Object) null);
    }

    public final void dismissError() {
        Object value;
        CheckInMainError checkInError = ((CheckInMainState) this.checkInState.getValue()).getCheckInError();
        if ((checkInError != null ? checkInError.getType() : null) instanceof CheckInMainErrorType.SubmitCheckInInfoError) {
            d0<CheckInMainState> d0Var = this._checkInState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.c(value, CheckInMainState.copy$default((CheckInMainState) value, false, null, false, false, false, null, null, null, null, null, null, null, null, 8159, null)));
        }
    }

    public final void fetchCheckInDataMain(@NotNull CheckInArguments checkInArguments, boolean isLoading, boolean refreshData) {
        Object value;
        Intrinsics.checkNotNullParameter(checkInArguments, "checkInArguments");
        if (isLoading) {
            d0<CheckInMainState> d0Var = this._checkInState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.c(value, CheckInMainState.copy$default((CheckInMainState) value, true, null, false, false, false, null, null, null, null, null, null, null, null, 8158, null)));
        }
        this.checkInArguments = checkInArguments;
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(checkInArguments, refreshData, null), 3, (Object) null);
    }

    public final void fetchCheckInDataOnStart() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02191(null), 3, (Object) null);
    }

    @Nullable
    public final CheckInArguments getCheckInArguments() {
        return this.checkInArguments;
    }

    @NotNull
    public final StateFlow<CheckInMainState> getCheckInState() {
        return this.checkInState;
    }

    public final void notifyCardProcessError() {
        CheckInMainScreenCopies checkInHomeScreenCopies = ((CheckInMainState) this.checkInState.getValue()).getCheckInHomeScreenCopies();
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02201(checkInHomeScreenCopies != null ? checkInHomeScreenCopies.getCheckInMainScreenCopies() : null, null), 3, (Object) null);
    }

    public final void saveCheckInData(@NotNull String checkInSource, @NotNull OlciAddCreditCardError dPayErrorState, @NotNull DPayProcessBridge dPayProcessBridge) {
        Intrinsics.checkNotNullParameter(checkInSource, OlciNewRelicUtils.CHECK_IN_SOURCE);
        Intrinsics.checkNotNullParameter(dPayErrorState, "dPayErrorState");
        Intrinsics.checkNotNullParameter(dPayProcessBridge, "dPayProcessBridge");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02211(dPayErrorState, dPayProcessBridge, checkInSource, null), 3, (Object) null);
    }

    public final void setCheckInArguments(@Nullable CheckInArguments checkInArguments) {
        this.checkInArguments = checkInArguments;
    }

    public final void trackOLCIStaticContentError(@NotNull StaticContentException staticContentException) {
        Intrinsics.checkNotNullParameter(staticContentException, "staticContentException");
        OlciNewRelicUtils olciNewRelicUtils = this.olciNewRelicUtils;
        String swid = this.profileUserInfoManager.getSwid();
        CheckInArguments checkInArguments = this.checkInArguments;
        String reservationNumber = checkInArguments != null ? checkInArguments.getReservationNumber() : null;
        Integer numValueOf = Integer.valueOf(staticContentException.getStatusCode());
        ResortItem resortItem = staticContentException.getResortItem();
        olciNewRelicUtils.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E5, swid, reservationNumber, numValueOf, resortItem != null ? resortItem.getFacilityId() : null);
    }

    public final void trackProfileOrResortItemError(@NotNull String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, SelfEncodeViewModel.ERROR_CODE_KEY);
        OlciNewRelicUtils olciNewRelicUtils = this.olciNewRelicUtils;
        String swid = this.profileUserInfoManager.getSwid();
        CheckInArguments checkInArguments = this.checkInArguments;
        olciNewRelicUtils.trackOLCIError(errorCode, swid, checkInArguments != null ? checkInArguments.getReservationNumber() : null, null, null);
    }
}
