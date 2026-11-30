package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR)\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u001f0\u00178\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001bR:\u0010%\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020$0#0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "attractionPreviewWallManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;Lkotlin/coroutines/CoroutineContext;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWall", "", "executeSubmitRequest", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "photoSelectionsResponse", "processSubmitResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "Lkotlinx/coroutines/f2;", "submitGuestPhotoSelections", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/lifecycle/r0;", "submitSelectionsSuccessLiveData", "Landroidx/lifecycle/r0;", "getSubmitSelectionsSuccessLiveData", "()Landroidx/lifecycle/r0;", "", "submitSelectionsErrorLiveData", "getSubmitSelectionsErrorLiveData", "Lkotlin/Pair;", "", "resultPhotoSelectorConfirmationActivityLiveData", "getResultPhotoSelectorConfirmationActivityLiveData", "Lkotlin/Triple;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "guestPhotoSelectionsLiveData", "getGuestPhotoSelectionsLiveData", "setGuestPhotoSelectionsLiveData", "(Landroidx/lifecycle/r0;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallPhotoSelectorViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final AttractionPreviewWallManager attractionPreviewWallManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private r0<Triple<Integer, Integer, AttractionPreviewWallMedia>> guestPhotoSelectionsLiveData;

    @NotNull
    private final r0<Pair<Integer, AttractionPreviewWall>> resultPhotoSelectorConfirmationActivityLiveData;

    @NotNull
    private final r0<String> submitSelectionsErrorLiveData;

    @NotNull
    private final r0<Boolean> submitSelectionsSuccessLiveData;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel", f = "AttractionPreviewWallPhotoSelectorViewModel.kt", i = {0, 0}, l = {49}, m = "executeSubmitRequest", n = {"attractionPreviewWall", "submitPhotoSelections"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttractionPreviewWallPhotoSelectorViewModel.this.executeSubmitRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$submitGuestPhotoSelections$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$submitGuestPhotoSelections$1", f = "AttractionPreviewWallPhotoSelectorViewModel.kt", i = {0}, l = {38}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00941 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AttractionPreviewWall $attractionPreviewWall;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$submitGuestPhotoSelections$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel$submitGuestPhotoSelections$1$1", f = "AttractionPreviewWallPhotoSelectorViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00331 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ AttractionPreviewWall $attractionPreviewWall;
            int label;
            final /* synthetic */ AttractionPreviewWallPhotoSelectorViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00331(AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel, AttractionPreviewWall attractionPreviewWall, Continuation<? super C00331> continuation) {
                super(2, continuation);
                this.this$0 = attractionPreviewWallPhotoSelectorViewModel;
                this.$attractionPreviewWall = attractionPreviewWall;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00331(this.this$0, this.$attractionPreviewWall, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.this$0;
                    AttractionPreviewWall attractionPreviewWall = this.$attractionPreviewWall;
                    this.label = 1;
                    if (attractionPreviewWallPhotoSelectorViewModel.executeSubmitRequest(attractionPreviewWall, this) == coroutine_suspended) {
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
        C00941(AttractionPreviewWall attractionPreviewWall, Continuation<? super C00941> continuation) {
            super(2, continuation);
            this.$attractionPreviewWall = attractionPreviewWall;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00941 c00941 = AttractionPreviewWallPhotoSelectorViewModel.this.new C00941(this.$attractionPreviewWall, continuation);
            c00941.L$0 = obj;
            return c00941;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00331 c00331 = new C00331(AttractionPreviewWallPhotoSelectorViewModel.this, this.$attractionPreviewWall, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00331, this) == coroutine_suspended) {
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

    @Inject
    public AttractionPreviewWallPhotoSelectorViewModel(@NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.attractionPreviewWallManager = attractionPreviewWallManager;
        this.coroutineContext = coroutineContext;
        this.submitSelectionsSuccessLiveData = new r0<>();
        this.submitSelectionsErrorLiveData = new r0<>();
        this.resultPhotoSelectorConfirmationActivityLiveData = new r0<>();
        this.guestPhotoSelectionsLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeSubmitRequest(AttractionPreviewWall attractionPreviewWall, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, NotImplementedError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new AttractionPreviewWallPhotoSelectorViewModel$executeSubmitRequest$submitPhotoSelections$1(this, attractionPreviewWall, null), 2, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(attractionPreviewWall);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
            anonymousClass1.L$2 = this;
            anonymousClass1.label = 1;
            objAwait = w0VarB.await(anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AttractionPreviewWallPhotoSelectorViewModel) anonymousClass1.L$2;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processSubmitResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    private final void processSubmitResponse(com.disney.wdpro.photopasscommons.ext.m<Boolean> photoSelectionsResponse) throws NoWhenBranchMatchedException, NotImplementedError {
        String message;
        if (photoSelectionsResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            this.submitSelectionsSuccessLiveData.setValue(((com.disney.wdpro.photopasscommons.ext.m.c) photoSelectionsResponse).a());
            return;
        }
        if (!(photoSelectionsResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(photoSelectionsResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) photoSelectionsResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var = this.submitSelectionsErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error Virtual Preview Wall Response";
        }
        r0Var.setValue(message);
    }

    @NotNull
    public final r0<Triple<Integer, Integer, AttractionPreviewWallMedia>> getGuestPhotoSelectionsLiveData() {
        return this.guestPhotoSelectionsLiveData;
    }

    @NotNull
    public final r0<Pair<Integer, AttractionPreviewWall>> getResultPhotoSelectorConfirmationActivityLiveData() {
        return this.resultPhotoSelectorConfirmationActivityLiveData;
    }

    @NotNull
    public final r0<String> getSubmitSelectionsErrorLiveData() {
        return this.submitSelectionsErrorLiveData;
    }

    @NotNull
    public final r0<Boolean> getSubmitSelectionsSuccessLiveData() {
        return this.submitSelectionsSuccessLiveData;
    }

    public final void setGuestPhotoSelectionsLiveData(@NotNull r0<Triple<Integer, Integer, AttractionPreviewWallMedia>> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.guestPhotoSelectionsLiveData = r0Var;
    }

    @NotNull
    public final f2 submitGuestPhotoSelections(@NotNull AttractionPreviewWall attractionPreviewWall) {
        Intrinsics.checkNotNullParameter(attractionPreviewWall, "attractionPreviewWall");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00941(attractionPreviewWall, null), 3, (Object) null);
    }
}
