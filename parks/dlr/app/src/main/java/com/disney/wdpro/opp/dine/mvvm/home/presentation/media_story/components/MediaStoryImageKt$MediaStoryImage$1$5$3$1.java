package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import android.view.View;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$5$3$1", f = "MediaStoryImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MediaStoryImageKt$MediaStoryImage$1$5$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentDescriptionImage;
    final /* synthetic */ b2<Boolean> $mediaStoryWasLaunched;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaStoryImageKt$MediaStoryImage$1$5$3$1(b2<Boolean> b2Var, View view, String str, Continuation<? super MediaStoryImageKt$MediaStoryImage$1$5$3$1> continuation) {
        super(2, continuation);
        this.$mediaStoryWasLaunched = b2Var;
        this.$view = view;
        this.$contentDescriptionImage = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaStoryImageKt$MediaStoryImage$1$5$3$1(this.$mediaStoryWasLaunched, this.$view, this.$contentDescriptionImage, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) this.$mediaStoryWasLaunched.getValue()).booleanValue()) {
            this.$view.announceForAccessibility(this.$contentDescriptionImage);
        }
        this.$mediaStoryWasLaunched.setValue(Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
