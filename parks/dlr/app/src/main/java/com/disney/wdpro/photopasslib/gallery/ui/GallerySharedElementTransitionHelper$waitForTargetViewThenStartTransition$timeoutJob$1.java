package com.disney.wdpro.photopasslib.gallery.ui;

import android.view.ViewTreeObserver;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1", f = "GallerySharedElementTransitionHelper.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nGallerySharedElementTransitionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySharedElementTransitionHelper.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
final class GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<ViewTreeObserver.OnGlobalLayoutListener> $listenerRef;
    final /* synthetic */ RecyclerView $recyclerView;
    int label;
    final /* synthetic */ GallerySharedElementTransitionHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1(Ref.ObjectRef<ViewTreeObserver.OnGlobalLayoutListener> objectRef, GallerySharedElementTransitionHelper gallerySharedElementTransitionHelper, RecyclerView recyclerView, Continuation<? super GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1> continuation) {
        super(2, continuation);
        this.$listenerRef = objectRef;
        this.this$0 = gallerySharedElementTransitionHelper;
        this.$recyclerView = recyclerView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1(this.$listenerRef, this.this$0, this.$recyclerView, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (z0.b(800L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) this.$listenerRef.element;
        if (onGlobalLayoutListener != null) {
            this.this$0.safeRemoveListener(this.$recyclerView, onGlobalLayoutListener);
        }
        this.this$0.clearActiveListener();
        if (!this.this$0.activity.isFinishing()) {
            ActivityCompat.startPostponedEnterTransition(this.this$0.activity);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
