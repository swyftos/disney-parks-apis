package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreenError;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainState;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel;
import i1.cf;
import i1.ke;
import i1.te;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInScreen$8$1$4$1$1", f = "CheckInScreen.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInScreenKt$CheckInScreen$8$1$4$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ n1.v4<CheckInMainState> $checkInState$delegate;
    final /* synthetic */ CheckInViewModel $checkInViewModel;
    final /* synthetic */ CheckInMainError $it;
    final /* synthetic */ te $snackbarHostState;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[cf.values().length];
            try {
                iArr[cf.Dismissed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInScreenKt$CheckInScreen$8$1$4$1$1(CheckInMainError checkInMainError, te teVar, CheckInViewModel checkInViewModel, n1.v4<CheckInMainState> v4Var, Continuation<? super CheckInScreenKt$CheckInScreen$8$1$4$1$1> continuation) {
        super(2, continuation);
        this.$it = checkInMainError;
        this.$snackbarHostState = teVar;
        this.$checkInViewModel = checkInViewModel;
        this.$checkInState$delegate = v4Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInScreenKt$CheckInScreen$8$1$4$1$1(this.$it, this.$snackbarHostState, this.$checkInViewModel, this.$checkInState$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        CheckInScreenKt$CheckInScreen$8$1$4$1$1 checkInScreenKt$CheckInScreen$8$1$4$1$1;
        MainScreen checkInMainScreenCopies;
        MainScreenError error;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CheckInMainScreenCopies checkInHomeScreenCopies = CheckInScreenKt.CheckInScreen$lambda$1(this.$checkInState$delegate).getCheckInHomeScreenCopies();
            String troubleSavingRequestTitle = (checkInHomeScreenCopies == null || (checkInMainScreenCopies = checkInHomeScreenCopies.getCheckInMainScreenCopies()) == null || (error = checkInMainScreenCopies.getError()) == null) ? null : error.getTroubleSavingRequestTitle();
            String message = this.$it.getMessage();
            if (message == null) {
                message = "";
            }
            ke keVar = ke.Indefinite;
            te teVar = this.$snackbarHostState;
            this.label = 1;
            checkInScreenKt$CheckInScreen$8$1$4$1$1 = this;
            obj = te.f(teVar, message, troubleSavingRequestTitle, false, keVar, checkInScreenKt$CheckInScreen$8$1$4$1$1, 4, (Object) null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            checkInScreenKt$CheckInScreen$8$1$4$1$1 = this;
        }
        if (WhenMappings.$EnumSwitchMapping$0[((cf) obj).ordinal()] == 1) {
            checkInScreenKt$CheckInScreen$8$1$4$1$1.$checkInViewModel.dismissError();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
