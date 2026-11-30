package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import a0.v2;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "it", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$3$1", f = "MediaStoryImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MediaStoryImageKt$MediaStoryImage$1$3$1 extends SuspendLambda implements Function3<kotlinx.coroutines.p0, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.p0 $coroutineScope;
    final /* synthetic */ a0.b<Float, a0.o> $offsetX;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$3$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$3$1$1", f = "MediaStoryImage.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a0.b<Float, a0.o> $offsetX;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(a0.b<Float, a0.o> bVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$offsetX = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$offsetX, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, a0.o> bVar = this.$offsetX;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                v2 v2VarL = a0.l.l(200, 0, (a0.e0) null, 4, (Object) null);
                this.label = 1;
                if (a0.b.g(bVar, fBoxFloat, v2VarL, (Object) null, (Function1) null, this, 12, (Object) null) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaStoryImageKt$MediaStoryImage$1$3$1(kotlinx.coroutines.p0 p0Var, a0.b<Float, a0.o> bVar, Continuation<? super MediaStoryImageKt$MediaStoryImage$1$3$1> continuation) {
        super(3, continuation);
        this.$coroutineScope = p0Var;
        this.$offsetX = bVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((kotlinx.coroutines.p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.d(this.$coroutineScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.$offsetX, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, float f, Continuation<? super Unit> continuation) {
        return new MediaStoryImageKt$MediaStoryImage$1$3$1(this.$coroutineScope, this.$offsetX, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
