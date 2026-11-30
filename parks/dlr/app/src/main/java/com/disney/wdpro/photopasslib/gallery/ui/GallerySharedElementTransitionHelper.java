package com.disney.wdpro.photopasslib.gallery.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.util.universaladapter.PhotoPassAdapter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0013J\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u0013J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u0013J\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper;", "", "Landroid/app/Activity;", "activity", "Landroidx/lifecycle/x;", "lifecycleScope", "Lkotlin/Function0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerViewProvider", "", "targetMediaIdProvider", "", "scrollToPositionAction", "<init>", "(Landroid/app/Activity;Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "recyclerView", "waitForTargetViewThenStartTransition", "(Landroidx/recyclerview/widget/RecyclerView;)V", "clearActiveListener", "()V", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "listener", "safeRemoveListener", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V", "targetMediaId", "Landroid/view/View;", "forceScrollAndLayout", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)Landroid/view/View;", "tag", "", "findAdapterPositionByTag", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)I", "startTransitionWithDelay", "cleanup", "setupExitSharedElementCallback", "handleActivityReenter", "Landroid/app/Activity;", "Landroidx/lifecycle/x;", "Lkotlin/jvm/functions/Function0;", "activeListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "activeRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lkotlinx/coroutines/f2;", "activeTimeoutJob", "Lkotlinx/coroutines/f2;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGallerySharedElementTransitionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySharedElementTransitionHelper.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n360#2,7:227\n*S KotlinDebug\n*F\n+ 1 GallerySharedElementTransitionHelper.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper\n*L\n214#1:227,7\n*E\n"})
public final class GallerySharedElementTransitionHelper {
    private static final long TRANSITION_START_DELAY_MS = 200;
    private static final long TRANSITION_WAIT_TIMEOUT_MS = 800;

    @Nullable
    private ViewTreeObserver.OnGlobalLayoutListener activeListener;

    @Nullable
    private RecyclerView activeRecyclerView;

    @Nullable
    private f2 activeTimeoutJob;

    @NotNull
    private final Activity activity;

    @NotNull
    private final androidx.lifecycle.x lifecycleScope;

    @NotNull
    private final Function0<RecyclerView> recyclerViewProvider;

    @NotNull
    private final Function0<Unit> scrollToPositionAction;

    @NotNull
    private final Function0<String> targetMediaIdProvider;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GallerySharedElementTransitionHelper$startTransitionWithDelay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GallerySharedElementTransitionHelper$startTransitionWithDelay$1", f = "GallerySharedElementTransitionHelper.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00791 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C00791(Continuation<? super C00791> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GallerySharedElementTransitionHelper.this.new C00791(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(GallerySharedElementTransitionHelper.TRANSITION_START_DELAY_MS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!GallerySharedElementTransitionHelper.this.activity.isFinishing()) {
                ActivityCompat.startPostponedEnterTransition(GallerySharedElementTransitionHelper.this.activity);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GallerySharedElementTransitionHelper(@NotNull Activity activity, @NotNull androidx.lifecycle.x xVar, @NotNull Function0<? extends RecyclerView> function0, @NotNull Function0<String> function1, @NotNull Function0<Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(xVar, "lifecycleScope");
        Intrinsics.checkNotNullParameter(function0, "recyclerViewProvider");
        Intrinsics.checkNotNullParameter(function1, "targetMediaIdProvider");
        Intrinsics.checkNotNullParameter(function2, "scrollToPositionAction");
        this.activity = activity;
        this.lifecycleScope = xVar;
        this.recyclerViewProvider = function0;
        this.targetMediaIdProvider = function1;
        this.scrollToPositionAction = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearActiveListener() {
        this.activeListener = null;
        this.activeRecyclerView = null;
        this.activeTimeoutJob = null;
    }

    private final int findAdapterPositionByTag(RecyclerView recyclerView, String tag) {
        PhotoPassAdapter adapter = recyclerView.getAdapter();
        PhotoPassAdapter photoPassAdapter = adapter instanceof PhotoPassAdapter ? adapter : null;
        if (photoPassAdapter == null) {
            return -1;
        }
        List<com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j> currentList = photoPassAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j jVar : currentList) {
            if ((jVar instanceof MediaItemUI) && Intrinsics.areEqual(((MediaItemUI) jVar).getGuestMediaId(), tag)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View forceScrollAndLayout(RecyclerView recyclerView, String targetMediaId) {
        int iFindAdapterPositionByTag;
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager == null || recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0 || (iFindAdapterPositionByTag = findAdapterPositionByTag(recyclerView, targetMediaId)) < 0) {
            return null;
        }
        staggeredGridLayoutManager.scrollToPositionWithOffset(iFindAdapterPositionByTag, 0);
        recyclerView.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        recyclerView.layout(recyclerView.getLeft(), recyclerView.getTop(), recyclerView.getRight(), recyclerView.getBottom());
        return recyclerView.findViewWithTag(targetMediaId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeRemoveListener(RecyclerView recyclerView, ViewTreeObserver.OnGlobalLayoutListener listener) {
        if (recyclerView.getViewTreeObserver().isAlive()) {
            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startTransitionWithDelay() {
        kotlinx.coroutines.i.d(this.lifecycleScope, g1.c(), (r0) null, new C00791(null), 2, (Object) null);
    }

    private final void waitForTargetViewThenStartTransition(final RecyclerView recyclerView) {
        final String str = (String) this.targetMediaIdProvider.invoke();
        if (str == null) {
            startTransitionWithDelay();
            return;
        }
        if (recyclerView.findViewWithTag(str) != null && !recyclerView.isLayoutRequested()) {
            startTransitionWithDelay();
            return;
        }
        cleanup();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final f2 f2VarD = kotlinx.coroutines.i.d(this.lifecycleScope, g1.c(), (r0) null, new GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$timeoutJob$1(objectRef, this, recyclerView, null), 2, (Object) null);
        this.activeTimeoutJob = f2VarD;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.GallerySharedElementTransitionHelper$waitForTargetViewThenStartTransition$listener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (recyclerView.findViewWithTag(str) != null) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!booleanRef2.element) {
                        booleanRef2.element = true;
                        recyclerView.requestLayout();
                    } else {
                        this.safeRemoveListener(recyclerView, this);
                        this.clearActiveListener();
                        f2.a.b(f2VarD, (CancellationException) null, 1, (Object) null);
                        this.startTransitionWithDelay();
                    }
                }
            }
        };
        objectRef.element = onGlobalLayoutListener;
        this.activeListener = onGlobalLayoutListener;
        this.activeRecyclerView = recyclerView;
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public final void cleanup() {
        RecyclerView recyclerView;
        f2 f2Var = this.activeTimeoutJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.activeTimeoutJob = null;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.activeListener;
        if (onGlobalLayoutListener == null || (recyclerView = this.activeRecyclerView) == null) {
            return;
        }
        safeRemoveListener(recyclerView, onGlobalLayoutListener);
        clearActiveListener();
    }

    public final void handleActivityReenter() {
        ActivityCompat.postponeEnterTransition(this.activity);
        this.scrollToPositionAction.invoke();
        RecyclerView recyclerView = (RecyclerView) this.recyclerViewProvider.invoke();
        if (recyclerView == null) {
            ActivityCompat.startPostponedEnterTransition(this.activity);
        } else {
            waitForTargetViewThenStartTransition(recyclerView);
        }
    }

    public final void setupExitSharedElementCallback() {
        ActivityCompat.setExitSharedElementCallback(this.activity, new SharedElementCallback() { // from class: com.disney.wdpro.photopasslib.gallery.ui.GallerySharedElementTransitionHelper.setupExitSharedElementCallback.1
            public void onMapSharedElements(List<String> names, Map<String, View> sharedElements) {
                String str;
                RecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(names, "names");
                Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
                if (names.isEmpty() || (str = (String) GallerySharedElementTransitionHelper.this.targetMediaIdProvider.invoke()) == null || (recyclerView = (RecyclerView) GallerySharedElementTransitionHelper.this.recyclerViewProvider.invoke()) == null) {
                    return;
                }
                View viewFindViewWithTag = recyclerView.findViewWithTag(str);
                if (viewFindViewWithTag == null) {
                    viewFindViewWithTag = GallerySharedElementTransitionHelper.this.forceScrollAndLayout(recyclerView, str);
                }
                if (viewFindViewWithTag != null) {
                    sharedElements.put(names.get(0), viewFindViewWithTag);
                }
            }
        });
    }
}
