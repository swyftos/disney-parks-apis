package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt$MediaStoryImage$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,166:1\n69#2:167\n70#3:168\n22#4:169\n*S KotlinDebug\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt$MediaStoryImage$1$1$1\n*L\n70#1:167\n70#1:168\n70#1:169\n*E\n"})
final class MediaStoryImageKt$MediaStoryImage$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ b2<Float> $offsetY;

    MediaStoryImageKt$MediaStoryImage$1$1$1(b2<Float> b2Var) {
        this.$offsetY = b2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(b2 b2Var, t2.a0 a0Var, h2.e eVar) {
        Intrinsics.checkNotNullParameter(a0Var, "change");
        a0Var.a();
        b2Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (eVar.t() & 4294967295L))));
        return Unit.INSTANCE;
    }

    public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
        final b2<Float> b2Var = this.$offsetY;
        Object objP = d0.l0.p(j0Var, (Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.x
            public final Object invoke(Object obj, Object obj2) {
                return MediaStoryImageKt$MediaStoryImage$1$1$1.invoke$lambda$0(b2Var, (t2.a0) obj, (h2.e) obj2);
            }
        }, continuation, 7, (Object) null);
        return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
    }
}
