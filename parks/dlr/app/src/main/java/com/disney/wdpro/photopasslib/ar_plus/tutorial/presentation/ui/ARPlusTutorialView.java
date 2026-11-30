package com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.photopasscommons.ext.f;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.models.TutorialStatus;
import com.disney.wdpro.photopasslib.databinding.ArPlusTutorialBinding;
import com.disney.wdpro.photopasslib.databinding.TutorialDotsSelectedBinding;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0002FGB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\rJ\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u000bH\u0007¢\u0006\u0004\b*\u0010\rJ\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\rJ\r\u00103\u001a\u00020\u000b¢\u0006\u0004\b3\u0010\rJ\u0019\u00105\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b5\u0010\u001fR\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010+\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setCaptureBubblePosition", "()V", "setExploreBubblePosition", "setLensBubblePosition", "Landroid/view/View;", "dot", "index", "totalDots", "setupDotAccessibility", "(Landroid/view/View;II)V", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "tutorialStatus", "getDotForStatus", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;)Landroid/view/View;", "", "isTopTooltip", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;)Z", "tooltipView", "applyAccessibilityTraversalOrder", "(Landroid/view/View;)V", "startFlow", "clearViews", "enabled", "setBarContainerAccessibility", "(Z)V", "", "action", "sendTrackActionTutorial", "(Ljava/lang/String;)V", "sendTrackStateTutorial", "itemsInit", "status", "updateViewComponents", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$ARPlusTutorialListener;", "arPlusTutorialListener", "setTutorialListener", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$ARPlusTutorialListener;)V", "showTutorial", "closeTutorial", "view", "onClick", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusTutorialBinding;", "viewBinding", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusTutorialBinding;", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "tutorialListener", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$ARPlusTutorialListener;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/e0;", "getLifecycleOwner", "()Landroidx/lifecycle/e0;", "setLifecycleOwner", "(Landroidx/lifecycle/e0;)V", "Lkotlinx/coroutines/f2;", "startFlowJob", "Lkotlinx/coroutines/f2;", "Companion", "ARPlusTutorialListener", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusTutorialView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusTutorialView.kt\ncom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1878#2,3:462\n1869#2,2:465\n*S KotlinDebug\n*F\n+ 1 ARPlusTutorialView.kt\ncom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView\n*L\n131#1:462,3\n241#1:465,2\n*E\n"})
public final class ARPlusTutorialView extends ConstraintLayout implements View.OnClickListener {
    public static final float ALPHA_CAROUSEL = 0.1f;
    public static final float ALPHA_TRANSPARENT = 0.5f;
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final long ANIM_DURATION = 500;
    public static final long INITIAL_DELAY_BUBBLES = 3000;
    public static final int LARGE_SCREEN_DP = 380;
    public static final float LARGE_SCREEN_MARGIN_BUBBLE_LENS = 24.0f;
    public static final float SCREEN_COMPONENTS_ALPHA_TRANSPARENT = 0.1f;
    public static final float SMALL_SCREEN_MARGIN_BUBBLE_LENS = 8.0f;
    public static final float TUTORIAL_BUBBLE_DEFAULT_MARGIN = 0.0f;

    @Nullable
    private e0 lifecycleOwner;

    @Nullable
    private f2 startFlowJob;

    @NotNull
    private TutorialStatus status;

    @Nullable
    private ARPlusTutorialListener tutorialListener;

    @NotNull
    private ArPlusTutorialBinding viewBinding;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$ARPlusTutorialListener;", "", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "status", "", "changeStatus", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;)V", "Landroid/view/View;", "getLensesBubbleTargetView", "()Landroid/view/View;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "closingTutorial", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ARPlusTutorialListener {
        void changeStatus(@NotNull TutorialStatus status);

        void closingTutorial();

        @NotNull
        k getAnalyticsHelper();

        @Nullable
        View getLensesBubbleTargetView();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TutorialStatus.values().length];
            try {
                iArr[TutorialStatus.TOGGLE_FLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TutorialStatus.HELP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TutorialStatus.CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TutorialStatus.LENSES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TutorialStatus.EXPLORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView$startFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView$startFlow$1", f = "ARPlusTutorialView.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nARPlusTutorialView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusTutorialView.kt\ncom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$startFlow$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,461:1\n255#2:462\n*S KotlinDebug\n*F\n+ 1 ARPlusTutorialView.kt\ncom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$startFlow$1\n*L\n349#1:462\n*E\n"})
    static final class C00611 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00611(Continuation<? super C00611> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(View view) {
            view.setEnabled(true);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ARPlusTutorialView.this.new C00611(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ARPlusTutorialView.this.itemsInit();
                this.label = 1;
                if (z0.b(ARPlusTutorialView.INITIAL_DELAY_BUBBLES, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (ARPlusTutorialView.this.getVisibility() == 0) {
                ARPlusTutorialView.this.updateViewComponents(TutorialStatus.TOGGLE_FLASH);
                LinearLayout linearLayout = ARPlusTutorialView.this.viewBinding.dotsContainer.layoutDotsContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutDotsContainer");
                r.b(linearLayout, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.d
                    public final Object invoke(Object obj2) {
                        return ARPlusTutorialView.C00611.invokeSuspend$lambda$0((View) obj2);
                    }
                });
                ARPlusTutorialView.this.setEnabled(true);
                AppCompatButton appCompatButton = ARPlusTutorialView.this.viewBinding.btnCloseTour;
                appCompatButton.setEnabled(true);
                appCompatButton.setAlpha(1.0f);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusTutorialView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyAccessibilityTraversalOrder(final View tooltipView) {
        ArPlusTutorialBinding arPlusTutorialBinding = this.viewBinding;
        for (ConstraintLayout constraintLayout : CollectionsKt.listOf(new ConstraintLayout[]{arPlusTutorialBinding.dialogBar.clBubbleBarContainer, arPlusTutorialBinding.arBubbleHelp, arPlusTutorialBinding.arBubbleCamera, arPlusTutorialBinding.arBubbleLenses, arPlusTutorialBinding.arBubbleExplore})) {
            constraintLayout.setAccessibilityTraversalBefore(-1);
            constraintLayout.setAccessibilityTraversalAfter(-1);
        }
        arPlusTutorialBinding.btnCloseTour.setAccessibilityTraversalBefore(-1);
        TutorialDotsSelectedBinding tutorialDotsSelectedBinding = arPlusTutorialBinding.dotsContainer;
        tutorialDotsSelectedBinding.ivTutorialDots1.setAccessibilityTraversalBefore(tutorialDotsSelectedBinding.ivTutorialDots2.getId());
        TutorialDotsSelectedBinding tutorialDotsSelectedBinding2 = arPlusTutorialBinding.dotsContainer;
        tutorialDotsSelectedBinding2.ivTutorialDots2.setAccessibilityTraversalBefore(tutorialDotsSelectedBinding2.ivTutorialDots3.getId());
        TutorialDotsSelectedBinding tutorialDotsSelectedBinding3 = arPlusTutorialBinding.dotsContainer;
        tutorialDotsSelectedBinding3.ivTutorialDots3.setAccessibilityTraversalBefore(tutorialDotsSelectedBinding3.ivTutorialDots4.getId());
        TutorialDotsSelectedBinding tutorialDotsSelectedBinding4 = arPlusTutorialBinding.dotsContainer;
        tutorialDotsSelectedBinding4.ivTutorialDots4.setAccessibilityTraversalBefore(tutorialDotsSelectedBinding4.ivTutorialDots5.getId());
        arPlusTutorialBinding.dotsContainer.ivTutorialDots5.setAccessibilityTraversalBefore(arPlusTutorialBinding.btnCloseTour.getId());
        if (tooltipView != null && isTopTooltip(this.status)) {
            tooltipView.setAccessibilityTraversalBefore(arPlusTutorialBinding.arPlusImage.getId());
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalAfter(tooltipView.getId());
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalBefore(arPlusTutorialBinding.tvArBody.getId());
            arPlusTutorialBinding.tvArBody.setAccessibilityTraversalBefore(arPlusTutorialBinding.dotsContainer.ivTutorialDots1.getId());
        } else if (tooltipView != null) {
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalBefore(arPlusTutorialBinding.tvArBody.getId());
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalAfter(-1);
            arPlusTutorialBinding.tvArBody.setAccessibilityTraversalBefore(arPlusTutorialBinding.dotsContainer.ivTutorialDots1.getId());
            arPlusTutorialBinding.btnCloseTour.setAccessibilityTraversalBefore(tooltipView.getId());
            tooltipView.setAccessibilityTraversalAfter(arPlusTutorialBinding.btnCloseTour.getId());
        } else {
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalBefore(arPlusTutorialBinding.tvArBody.getId());
            arPlusTutorialBinding.arPlusImage.setAccessibilityTraversalAfter(-1);
            arPlusTutorialBinding.tvArBody.setAccessibilityTraversalBefore(arPlusTutorialBinding.dotsContainer.ivTutorialDots1.getId());
        }
        if (tooltipView != null) {
            tooltipView.setImportantForAccessibility(1);
            tooltipView.postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.b
                @Override // java.lang.Runnable
                public final void run() {
                    ARPlusTutorialView.applyAccessibilityTraversalOrder$lambda$1(tooltipView);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyAccessibilityTraversalOrder$lambda$1(View view) {
        view.sendAccessibilityEvent(8);
        view.requestFocus();
    }

    private final void clearViews() {
        ConstraintLayout constraintLayout = this.viewBinding.dialogBar.clBubbleMainContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clBubbleMainContainer");
        r.c(constraintLayout, true, 500L);
        ConstraintLayout constraintLayout2 = this.viewBinding.arBubbleHelp;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "arBubbleHelp");
        r.c(constraintLayout2, true, 500L);
        ConstraintLayout constraintLayout3 = this.viewBinding.arBubbleCamera;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "arBubbleCamera");
        r.c(constraintLayout3, true, 500L);
        ConstraintLayout constraintLayout4 = this.viewBinding.arBubbleLenses;
        Intrinsics.checkNotNullExpressionValue(constraintLayout4, "arBubbleLenses");
        r.c(constraintLayout4, true, 500L);
        ConstraintLayout constraintLayout5 = this.viewBinding.arBubbleExplore;
        Intrinsics.checkNotNullExpressionValue(constraintLayout5, "arBubbleExplore");
        r.c(constraintLayout5, true, 500L);
        LinearLayout linearLayout = this.viewBinding.dotsContainer.layoutDotsContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutDotsContainer");
        r.b(linearLayout, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.c
            public final Object invoke(Object obj) {
                return ARPlusTutorialView.clearViews$lambda$0((View) obj);
            }
        });
        setBarContainerAccessibility(false);
        applyAccessibilityTraversalOrder(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearViews$lambda$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        view.setBackgroundResource(R.drawable.ar_tutorial_bullet_unselected);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final View getDotForStatus(TutorialStatus tutorialStatus) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[tutorialStatus.ordinal()];
        if (i == 1) {
            ImageView imageView = this.viewBinding.dotsContainer.ivTutorialDots1;
            Intrinsics.checkNotNullExpressionValue(imageView, "ivTutorialDots1");
            return imageView;
        }
        if (i == 2) {
            ImageView imageView2 = this.viewBinding.dotsContainer.ivTutorialDots2;
            Intrinsics.checkNotNullExpressionValue(imageView2, "ivTutorialDots2");
            return imageView2;
        }
        if (i == 3) {
            ImageView imageView3 = this.viewBinding.dotsContainer.ivTutorialDots3;
            Intrinsics.checkNotNullExpressionValue(imageView3, "ivTutorialDots3");
            return imageView3;
        }
        if (i == 4) {
            ImageView imageView4 = this.viewBinding.dotsContainer.ivTutorialDots4;
            Intrinsics.checkNotNullExpressionValue(imageView4, "ivTutorialDots4");
            return imageView4;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageView5 = this.viewBinding.dotsContainer.ivTutorialDots5;
        Intrinsics.checkNotNullExpressionValue(imageView5, "ivTutorialDots5");
        return imageView5;
    }

    private final boolean isTopTooltip(TutorialStatus tutorialStatus) {
        return tutorialStatus == TutorialStatus.TOGGLE_FLASH || tutorialStatus == TutorialStatus.HELP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void itemsInit$lambda$1(ARPlusTutorialView aRPlusTutorialView, View view) {
        aRPlusTutorialView.setEnabled(false);
        aRPlusTutorialView.status = TutorialStatus.TOGGLE_FLASH;
        ARPlusTutorialListener aRPlusTutorialListener = aRPlusTutorialView.tutorialListener;
        if (aRPlusTutorialListener != null) {
            aRPlusTutorialListener.closingTutorial();
        }
        r.c(aRPlusTutorialView, true, 500L);
    }

    private final void sendTrackActionTutorial(String action) {
        k analyticsHelper;
        ARPlusTutorialListener aRPlusTutorialListener = this.tutorialListener;
        if (aRPlusTutorialListener == null || (analyticsHelper = aRPlusTutorialListener.getAnalyticsHelper()) == null) {
            return;
        }
        analyticsHelper.l(new m.a(action).c("link.category", "PhotoPassARplusCamera").d());
    }

    private final void sendTrackStateTutorial() {
        k analyticsHelper;
        ARPlusTutorialListener aRPlusTutorialListener = this.tutorialListener;
        if (aRPlusTutorialListener == null || (analyticsHelper = aRPlusTutorialListener.getAnalyticsHelper()) == null) {
            return;
        }
        analyticsHelper.d(AnalyticsTrackActions.TRACK_STATE_TUTORIAL, ARPlusTutorialView.class.getSimpleName(), new m.a(AnalyticsTrackActions.TRACK_STATE_TUTORIAL).c("link.category", "PhotoPassARplusCamera").d().b());
    }

    private final void setBarContainerAccessibility(boolean enabled) {
        this.viewBinding.dialogBar.clBubbleBarContainer.setImportantForAccessibility(enabled ? 1 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCaptureBubblePosition() {
        int iA = (int) f.a(getResources().getDimension(R.dimen.lenses_carousel_disney_margin));
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.viewBinding.getRoot());
        cVar.s(this.viewBinding.arBubbleCamera.getId(), 6, this.viewBinding.getRoot().getId(), 6);
        cVar.s(this.viewBinding.arBubbleCamera.getId(), 7, this.viewBinding.getRoot().getId(), 7);
        cVar.t(this.viewBinding.arBubbleCamera.getId(), 4, this.viewBinding.getRoot().getId(), 4, iA);
        cVar.i(this.viewBinding.getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setExploreBubblePosition() {
        int iA = (int) f.a(getResources().getDimension(R.dimen.lenses_explore_disney_margin));
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.viewBinding.getRoot());
        cVar.s(this.viewBinding.arBubbleExplore.getId(), 6, this.viewBinding.getRoot().getId(), 6);
        cVar.s(this.viewBinding.arBubbleExplore.getId(), 7, this.viewBinding.getRoot().getId(), 7);
        cVar.t(this.viewBinding.arBubbleExplore.getId(), 4, this.viewBinding.getRoot().getId(), 4, iA);
        cVar.i(this.viewBinding.getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLensBubblePosition() {
        float f;
        float left;
        float fA;
        float right;
        float fA2;
        int iA = (int) f.a(getResources().getDimension(R.dimen.lenses_carousel_disney_margin));
        ARPlusTutorialListener aRPlusTutorialListener = this.tutorialListener;
        View lensesBubbleTargetView = aRPlusTutorialListener != null ? aRPlusTutorialListener.getLensesBubbleTargetView() : null;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.viewBinding.getRoot());
        float f2 = 0.0f;
        if (lensesBubbleTargetView == null) {
            f = 0.0f;
        } else if ((lensesBubbleTargetView.getLeft() + lensesBubbleTargetView.getRight()) / 2 < PhotoPassExtensionsUtils.getScreenMetrics(this).widthPixels / 2) {
            if (getResources().getConfiguration().screenWidthDp >= 380) {
                right = lensesBubbleTargetView.getRight();
                fA2 = f.a(24.0f);
            } else {
                right = lensesBubbleTargetView.getRight();
                fA2 = f.a(8.0f);
            }
            f = right - fA2;
        } else {
            if (getResources().getConfiguration().screenWidthDp >= 380) {
                left = PhotoPassExtensionsUtils.getScreenMetrics(this).widthPixels - lensesBubbleTargetView.getLeft();
                fA = f.a(24.0f);
            } else {
                left = PhotoPassExtensionsUtils.getScreenMetrics(this).widthPixels - lensesBubbleTargetView.getLeft();
                fA = f.a(8.0f);
            }
            f2 = left - fA;
            f = 0.0f;
        }
        cVar.t(this.viewBinding.arBubbleLenses.getId(), 6, this.viewBinding.getRoot().getId(), 6, (int) f2);
        cVar.t(this.viewBinding.arBubbleLenses.getId(), 7, this.viewBinding.getRoot().getId(), 7, (int) f);
        cVar.t(this.viewBinding.arBubbleLenses.getId(), 4, this.viewBinding.getRoot().getId(), 4, iA);
        cVar.i(this.viewBinding.getRoot());
    }

    private final void setupDotAccessibility(final View dot, final int index, int totalDots) {
        r0.n0(dot, new androidx.core.view.a() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.setupDotAccessibility.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.S0(ARPlusTutorialView.this.getContext().getString(R.string.ar_onboarding_tab_role_description));
                ARPlusTutorialView aRPlusTutorialView = ARPlusTutorialView.this;
                info.V0(Intrinsics.areEqual(aRPlusTutorialView.getDotForStatus(aRPlusTutorialView.status), dot));
                int i = index;
                ARPlusTutorialView aRPlusTutorialView2 = ARPlusTutorialView.this;
                info.t0(j.h.a(0, 1, i, 1, false, Intrinsics.areEqual(aRPlusTutorialView2.getDotForStatus(aRPlusTutorialView2.status), dot)));
            }
        });
    }

    private final void startFlow() {
        x xVarA;
        e0 e0Var = this.lifecycleOwner;
        f2 f2VarD = null;
        if (e0Var != null && (xVarA = f0.a(e0Var)) != null) {
            f2VarD = i.d(xVarA, g1.c(), (kotlinx.coroutines.r0) null, new C00611(null), 2, (Object) null);
        }
        this.startFlowJob = f2VarD;
        if (f2VarD != null) {
            f2VarD.start();
        }
    }

    public final void closeTutorial() {
        this.viewBinding.btnCloseTour.callOnClick();
        f2 f2Var = this.startFlowJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
    }

    @Nullable
    public final e0 getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void itemsInit() {
        ArPlusTutorialBinding arPlusTutorialBinding = this.viewBinding;
        TutorialDotsSelectedBinding tutorialDotsSelectedBinding = arPlusTutorialBinding.dotsContainer;
        List listListOf = CollectionsKt.listOf(new ImageView[]{tutorialDotsSelectedBinding.ivTutorialDots1, tutorialDotsSelectedBinding.ivTutorialDots2, tutorialDotsSelectedBinding.ivTutorialDots3, tutorialDotsSelectedBinding.ivTutorialDots4, tutorialDotsSelectedBinding.ivTutorialDots5});
        int i = 0;
        for (Object obj : listListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            imageView.setOnClickListener(this);
            imageView.setBackgroundResource(R.drawable.ar_tutorial_bullet_unselected);
            imageView.setEnabled(false);
            Intrinsics.checkNotNull(imageView);
            setupDotAccessibility(imageView, i, listListOf.size());
            i = i2;
        }
        arPlusTutorialBinding.arBubbleHelp.getContainer().setOnClickListener(this);
        arPlusTutorialBinding.arBubbleCamera.getContainer().setOnClickListener(this);
        arPlusTutorialBinding.arBubbleLenses.getContainer().setOnClickListener(this);
        arPlusTutorialBinding.arBubbleExplore.getContainer().setOnClickListener(this);
        arPlusTutorialBinding.dialogBar.clBubbleBarContainer.setOnClickListener(this);
        ConstraintLayout constraintLayout = arPlusTutorialBinding.dialogBar.clBubbleMainContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clBubbleMainContainer");
        r.d(constraintLayout, false, 0L, 3, (Object) null);
        ConstraintLayout constraintLayout2 = arPlusTutorialBinding.arBubbleHelp;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "arBubbleHelp");
        r.d(constraintLayout2, false, 0L, 3, (Object) null);
        ConstraintLayout constraintLayout3 = arPlusTutorialBinding.arBubbleCamera;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "arBubbleCamera");
        r.d(constraintLayout3, false, 0L, 3, (Object) null);
        ConstraintLayout constraintLayout4 = arPlusTutorialBinding.arBubbleLenses;
        Intrinsics.checkNotNullExpressionValue(constraintLayout4, "arBubbleLenses");
        r.d(constraintLayout4, false, 0L, 3, (Object) null);
        ConstraintLayout constraintLayout5 = arPlusTutorialBinding.arBubbleExplore;
        Intrinsics.checkNotNullExpressionValue(constraintLayout5, "arBubbleExplore");
        r.d(constraintLayout5, false, 0L, 3, (Object) null);
        arPlusTutorialBinding.btnCloseTour.setEnabled(false);
        arPlusTutorialBinding.btnCloseTour.setAlpha(0.5f);
        arPlusTutorialBinding.btnCloseTour.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.ar_onboarding_btn_closetour)));
        setEnabled(false);
        this.viewBinding.btnCloseTour.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusTutorialView.itemsInit$lambda$1(this.a, view);
            }
        });
        setOnTouchListener(new OnSwipeTouchListener(getContext()) { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.itemsInit.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNull(context);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.OnSwipeTouchListener
            public void onSwipeLeft() throws NoWhenBranchMatchedException {
                ARPlusTutorialView aRPlusTutorialView = ARPlusTutorialView.this;
                aRPlusTutorialView.status = TutorialStatus.INSTANCE.next(aRPlusTutorialView.status);
                ARPlusTutorialView aRPlusTutorialView2 = ARPlusTutorialView.this;
                aRPlusTutorialView2.updateViewComponents(aRPlusTutorialView2.status);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.OnSwipeTouchListener
            public void onSwipeRight() throws NoWhenBranchMatchedException {
                ARPlusTutorialView aRPlusTutorialView = ARPlusTutorialView.this;
                aRPlusTutorialView.status = TutorialStatus.INSTANCE.preview(aRPlusTutorialView.status);
                ARPlusTutorialView aRPlusTutorialView2 = ARPlusTutorialView.this;
                aRPlusTutorialView2.updateViewComponents(aRPlusTutorialView2.status);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) throws NoWhenBranchMatchedException {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.iv_tutorial_dots1;
        if (numValueOf != null && numValueOf.intValue() == i) {
            this.status = TutorialStatus.TOGGLE_FLASH;
        } else {
            int i2 = R.id.iv_tutorial_dots2;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                this.status = TutorialStatus.HELP;
            } else {
                int i3 = R.id.iv_tutorial_dots3;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    this.status = TutorialStatus.CAMERA;
                } else {
                    int i4 = R.id.iv_tutorial_dots4;
                    if (numValueOf != null && numValueOf.intValue() == i4) {
                        this.status = TutorialStatus.LENSES;
                    } else {
                        int i5 = R.id.iv_tutorial_dots5;
                        if (numValueOf != null && numValueOf.intValue() == i5) {
                            this.status = TutorialStatus.EXPLORE;
                        } else {
                            this.status = TutorialStatus.INSTANCE.next(this.status);
                        }
                    }
                }
            }
        }
        updateViewComponents(this.status);
    }

    public final void setLifecycleOwner(@Nullable e0 e0Var) {
        this.lifecycleOwner = e0Var;
    }

    public final void setTutorialListener(@NotNull ARPlusTutorialListener arPlusTutorialListener) {
        Intrinsics.checkNotNullParameter(arPlusTutorialListener, "arPlusTutorialListener");
        this.tutorialListener = arPlusTutorialListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showTutorial() {
        setAlpha(0.0f);
        setVisibility(0);
        r.f(this, true, 500L);
        startFlow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateViewComponents(@NotNull TutorialStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        clearViews();
        ARPlusTutorialListener aRPlusTutorialListener = this.tutorialListener;
        if (aRPlusTutorialListener != null) {
            aRPlusTutorialListener.changeStatus(status);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            ConstraintLayout constraintLayout = this.viewBinding.dialogBar.clBubbleMainContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "clBubbleMainContainer");
            r.f(constraintLayout, true, 500L);
            this.viewBinding.dotsContainer.ivTutorialDots1.setBackgroundResource(R.drawable.ar_tutorial_bullet_selected);
            sendTrackActionTutorial(AnalyticsTrackActions.TRACK_TUTORIAL_CAMERA_TOGGLE);
            setBarContainerAccessibility(true);
            applyAccessibilityTraversalOrder(this.viewBinding.dialogBar.clBubbleBarContainer);
            return;
        }
        if (i == 2) {
            ConstraintLayout constraintLayout2 = this.viewBinding.arBubbleHelp;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "arBubbleHelp");
            r.f(constraintLayout2, true, 500L);
            this.viewBinding.dotsContainer.ivTutorialDots2.setBackgroundResource(R.drawable.ar_tutorial_bullet_selected);
            sendTrackActionTutorial(AnalyticsTrackActions.TRACK_TUTORIAL_MORE_INFO);
            applyAccessibilityTraversalOrder(this.viewBinding.arBubbleHelp);
            return;
        }
        if (i == 3) {
            setCaptureBubblePosition();
            ConstraintLayout constraintLayout3 = this.viewBinding.arBubbleCamera;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "arBubbleCamera");
            r.f(constraintLayout3, true, 500L);
            this.viewBinding.dotsContainer.ivTutorialDots3.setBackgroundResource(R.drawable.ar_tutorial_bullet_selected);
            sendTrackActionTutorial(AnalyticsTrackActions.TRACK_TUTORIAL_SHUTTER);
            applyAccessibilityTraversalOrder(this.viewBinding.arBubbleCamera);
            return;
        }
        if (i == 4) {
            setLensBubblePosition();
            ConstraintLayout constraintLayout4 = this.viewBinding.arBubbleLenses;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "arBubbleLenses");
            r.f(constraintLayout4, true, 500L);
            this.viewBinding.dotsContainer.ivTutorialDots4.setBackgroundResource(R.drawable.ar_tutorial_bullet_selected);
            sendTrackActionTutorial(AnalyticsTrackActions.TRACK_TUTORIAL_LOAD_CAROUSEL);
            applyAccessibilityTraversalOrder(this.viewBinding.arBubbleLenses);
            return;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        setExploreBubblePosition();
        ConstraintLayout constraintLayout5 = this.viewBinding.arBubbleExplore;
        Intrinsics.checkNotNullExpressionValue(constraintLayout5, "arBubbleExplore");
        r.f(constraintLayout5, true, 500L);
        this.viewBinding.dotsContainer.ivTutorialDots5.setBackgroundResource(R.drawable.ar_tutorial_bullet_selected);
        applyAccessibilityTraversalOrder(this.viewBinding.arBubbleExplore);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusTutorialView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ARPlusTutorialView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.status = TutorialStatus.TOGGLE_FLASH;
        ArPlusTutorialBinding arPlusTutorialBindingInflate = ArPlusTutorialBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(arPlusTutorialBindingInflate, "inflate(...)");
        this.viewBinding = arPlusTutorialBindingInflate;
        sendTrackStateTutorial();
        itemsInit();
    }

    public /* synthetic */ ARPlusTutorialView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
