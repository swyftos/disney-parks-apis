package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.domain.EntitlementType;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u0005018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u0019018F¢\u0006\u0006\u001a\u0004\b5\u00103¨\u00067"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "entitlementManager", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "activationDocument", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lkotlin/coroutines/CoroutineContext;)V", "", "id", "Ljava/util/Date;", "date", "", "executeActivationRequest", "(Ljava/lang/String;Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/Activation;", "activationResponse", "processActivationResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "fetchActivationScreenInfo", "()V", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "destination", "navigateTo", "(Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;)V", "Lcom/disney/wdpro/photopasslib/domain/EntitlementType;", "entitlementType", "", "getDlrActivationFailedMessageRes", "(Lcom/disney/wdpro/photopasslib/domain/EntitlementType;)I", "Lkotlinx/coroutines/f2;", "activateEntitlement", "(Ljava/lang/String;Ljava/util/Date;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/lifecycle/r0;", "activationSuccessLiveData", "Landroidx/lifecycle/r0;", "getActivationSuccessLiveData", "()Landroidx/lifecycle/r0;", "activationErrorLiveData", "getActivationErrorLiveData", "_activationScreenInfo", "_navigation", "Landroidx/lifecycle/m0;", "getActivationScreenInfo", "()Landroidx/lifecycle/m0;", "activationScreenInfo", "getNavigation", "navigation", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActivationViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<CBActivationDocument> _activationScreenInfo;

    @NotNull
    private final r0<EntitlementActivationNavigation> _navigation;

    @NotNull
    private CBPhotoPassDocumentRepository<CBActivationDocument> activationDocument;

    @NotNull
    private final r0<String> activationErrorLiveData;

    @NotNull
    private final r0<Activation> activationSuccessLiveData;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final EntitlementManager entitlementManager;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$activateEntitlement$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$activateEntitlement$1", f = "ActivationViewModel.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Date $date;
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$activateEntitlement$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$activateEntitlement$1$1", f = "ActivationViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Date $date;
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ ActivationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00011(ActivationViewModel activationViewModel, String str, Date date, Continuation<? super C00011> continuation) {
                super(2, continuation);
                this.this$0 = activationViewModel;
                this.$id = str;
                this.$date = date;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00011(this.this$0, this.$id, this.$date, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ActivationViewModel activationViewModel = this.this$0;
                    String str = this.$id;
                    Date date = this.$date;
                    this.label = 1;
                    if (activationViewModel.executeActivationRequest(str, date, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Date date, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$date = date;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ActivationViewModel.this.new AnonymousClass1(this.$id, this.$date, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00011 c00011 = new C00011(ActivationViewModel.this, this.$id, this.$date, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00011, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$executeActivationRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel", f = "ActivationViewModel.kt", i = {0, 0, 0}, l = {74}, m = "executeActivationRequest", n = {"id", "date", "activationAsync"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C00431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00431(Continuation<? super C00431> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActivationViewModel.this.executeActivationRequest(null, null, this);
        }
    }

    @Inject
    public ActivationViewModel(@NotNull EntitlementManager entitlementManager, @NotNull CBPhotoPassDocumentRepository<CBActivationDocument> cBPhotoPassDocumentRepository, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "activationDocument");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.entitlementManager = entitlementManager;
        this.activationDocument = cBPhotoPassDocumentRepository;
        this.coroutineContext = coroutineContext;
        this.activationSuccessLiveData = new r0<>();
        this.activationErrorLiveData = new r0<>();
        this._activationScreenInfo = new r0<>();
        this._navigation = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeActivationRequest(String str, Date date, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00431 c00431;
        if (continuation instanceof C00431) {
            c00431 = (C00431) continuation;
            int i = c00431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00431.label = i - Integer.MIN_VALUE;
            } else {
                c00431 = new C00431(continuation);
            }
        } else {
            c00431 = new C00431(continuation);
        }
        Object objAwait = c00431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new ActivationViewModel$executeActivationRequest$activationAsync$1(this, str, date, null), 2, (Object) null);
            c00431.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00431.L$1 = SpillingKt.nullOutSpilledVariable(date);
            c00431.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            c00431.L$3 = this;
            c00431.label = 1;
            objAwait = w0VarB.await(c00431);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ActivationViewModel) c00431.L$3;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processActivationResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processActivationResponse(com.disney.wdpro.photopasscommons.ext.m<Activation> activationResponse) throws NoWhenBranchMatchedException {
        String message;
        if (activationResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            this.activationSuccessLiveData.setValue(((com.disney.wdpro.photopasscommons.ext.m.c) activationResponse).a());
            return;
        }
        if (!(activationResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(activationResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) activationResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var = this.activationErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error Activation Response";
        }
        r0Var.setValue(message);
    }

    @NotNull
    public final f2 activateEntitlement(@NotNull String id, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(id, "id");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(id, date, null), 3, (Object) null);
    }

    public final void fetchActivationScreenInfo() {
        CBActivationDocument document = this.activationDocument.getDocument();
        if (document != null) {
            this._activationScreenInfo.setValue(document);
        }
    }

    @NotNull
    public final r0<String> getActivationErrorLiveData() {
        return this.activationErrorLiveData;
    }

    @NotNull
    public final m0<CBActivationDocument> getActivationScreenInfo() {
        return this._activationScreenInfo;
    }

    @NotNull
    public final r0<Activation> getActivationSuccessLiveData() {
        return this.activationSuccessLiveData;
    }

    public final int getDlrActivationFailedMessageRes(@Nullable EntitlementType entitlementType) {
        if (entitlementType == null || !entitlementType.isOneWeekDLRMemoryMaker()) {
            return (entitlementType == null || !entitlementType.isOneDayDLRMemoryMaker()) ? R.string.dlr_photopass_plus_activation_failed_message : R.string.dlr_one_day_activation_failed_message;
        }
        return R.string.dlr_one_week_activation_failed_message;
    }

    @NotNull
    public final m0<EntitlementActivationNavigation> getNavigation() {
        return this._navigation;
    }

    public final void navigateTo(@NotNull EntitlementActivationNavigation destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this._navigation.setValue(destination);
    }
}
