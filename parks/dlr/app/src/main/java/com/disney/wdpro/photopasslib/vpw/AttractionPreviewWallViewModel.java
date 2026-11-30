package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00188\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "attractionPreviewWallManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;Lkotlin/coroutines/CoroutineContext;)V", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "", "executeVPWRequest", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "vpwResponse", "processVPWResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "Lkotlinx/coroutines/f2;", "getVirtualPreviewWallItems", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/lifecycle/r0;", "attractionPreviewWallSuccessLiveData", "Landroidx/lifecycle/r0;", "getAttractionPreviewWallSuccessLiveData", "()Landroidx/lifecycle/r0;", "", "attractionPreviewWallErrorLiveData", "getAttractionPreviewWallErrorLiveData", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<String> attractionPreviewWallErrorLiveData;

    @NotNull
    private final AttractionPreviewWallManager attractionPreviewWallManager;

    @NotNull
    private final r0<List<AttractionPreviewWall>> attractionPreviewWallSuccessLiveData;

    @NotNull
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$executeVPWRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel", f = "AttractionPreviewWallViewModel.kt", i = {0, 0}, l = {43}, m = "executeVPWRequest", n = {"cacheAction", "vpwAsync"}, s = {"L$0", "L$1"}, v = 1)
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
            return AttractionPreviewWallViewModel.this.executeVPWRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$getVirtualPreviewWallItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$getVirtualPreviewWallItems$1", f = "AttractionPreviewWallViewModel.kt", i = {0}, l = {32}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00951 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$getVirtualPreviewWallItems$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel$getVirtualPreviewWallItems$1$1", f = "AttractionPreviewWallViewModel.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00341 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            int label;
            final /* synthetic */ AttractionPreviewWallViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(AttractionPreviewWallViewModel attractionPreviewWallViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.this$0 = attractionPreviewWallViewModel;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00341(this.this$0, this.$cacheAction, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AttractionPreviewWallViewModel attractionPreviewWallViewModel = this.this$0;
                    PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                    this.label = 1;
                    if (attractionPreviewWallViewModel.executeVPWRequest(photoPassCacheRequestAction, this) == coroutine_suspended) {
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
        C00951(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00951> continuation) {
            super(2, continuation);
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00951 c00951 = AttractionPreviewWallViewModel.this.new C00951(this.$cacheAction, continuation);
            c00951.L$0 = obj;
            return c00951;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00341 c00341 = new C00341(AttractionPreviewWallViewModel.this, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00341, this) == coroutine_suspended) {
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
    public AttractionPreviewWallViewModel(@NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.attractionPreviewWallManager = attractionPreviewWallManager;
        this.coroutineContext = coroutineContext;
        this.attractionPreviewWallSuccessLiveData = new r0<>();
        this.attractionPreviewWallErrorLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeVPWRequest(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, NotImplementedError {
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
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new AttractionPreviewWallViewModel$executeVPWRequest$vpwAsync$1(this, photoPassCacheRequestAction, null), 2, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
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
            this = (AttractionPreviewWallViewModel) anonymousClass1.L$2;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processVPWResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ f2 getVirtualPreviewWallItems$default(AttractionPreviewWallViewModel attractionPreviewWallViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return attractionPreviewWallViewModel.getVirtualPreviewWallItems(photoPassCacheRequestAction);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    private final void processVPWResponse(com.disney.wdpro.photopasscommons.ext.m<? extends List<AttractionPreviewWall>> vpwResponse) throws NoWhenBranchMatchedException, NotImplementedError {
        String message;
        if (vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            this.attractionPreviewWallSuccessLiveData.setValue(((com.disney.wdpro.photopasscommons.ext.m.c) vpwResponse).a());
            return;
        }
        if (!(vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) vpwResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var = this.attractionPreviewWallErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error Virtual Preview Wall Response";
        }
        r0Var.setValue(message);
    }

    @NotNull
    public final r0<String> getAttractionPreviewWallErrorLiveData() {
        return this.attractionPreviewWallErrorLiveData;
    }

    @NotNull
    public final r0<List<AttractionPreviewWall>> getAttractionPreviewWallSuccessLiveData() {
        return this.attractionPreviewWallSuccessLiveData;
    }

    @NotNull
    public final f2 getVirtualPreviewWallItems(@NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00951(cacheAction, null), 3, (Object) null);
    }
}
