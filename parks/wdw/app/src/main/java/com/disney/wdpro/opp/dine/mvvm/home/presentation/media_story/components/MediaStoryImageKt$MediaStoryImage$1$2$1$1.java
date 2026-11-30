package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import n1.b2;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$2$1$1", f = "MediaStoryImage.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MediaStoryImageKt$MediaStoryImage$1$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $delta;
    final /* synthetic */ long $dragTapTime;
    final /* synthetic */ a0.b<Float, a0.o> $offsetX;
    final /* synthetic */ b2<Float> $offsetY;
    final /* synthetic */ Function0<Unit> $onNextArrow;
    final /* synthetic */ Function0<Unit> $onPreviousArrow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaStoryImageKt$MediaStoryImage$1$2$1$1(a0.b<Float, a0.o> bVar, float f, b2<Float> b2Var, long j, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super MediaStoryImageKt$MediaStoryImage$1$2$1$1> continuation) {
        super(2, continuation);
        this.$offsetX = bVar;
        this.$delta = f;
        this.$offsetY = b2Var;
        this.$dragTapTime = j;
        this.$onPreviousArrow = function0;
        this.$onNextArrow = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaStoryImageKt$MediaStoryImage$1$2$1$1(this.$offsetX, this.$delta, this.$offsetY, this.$dragTapTime, this.$onPreviousArrow, this.$onNextArrow, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a0.b<Float, a0.o> bVar = this.$offsetX;
            Float fBoxFloat = Boxing.boxFloat(((Number) bVar.n()).floatValue() + this.$delta);
            this.label = 1;
            if (bVar.u(fBoxFloat, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Number) this.$offsetY.getValue()).floatValue() < 0.0f && this.$dragTapTime <= 130) {
            if (((Number) this.$offsetX.n()).floatValue() + this.$delta > 0.0f) {
                this.$onPreviousArrow.invoke();
            } else {
                this.$onNextArrow.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
