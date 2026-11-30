package com.disney.wdpro.ma.view_commons.modal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseActivity;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.view_commons.R;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.databinding.MaActivityBottomSheetBinding;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.extensions.MAActivityTransitionExtensions;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y90.i;
import y90.n;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001W\b&\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0004^_`]B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0014¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u000fH\u0004¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010'\u001a\u00020&H\u0015¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0017¢\u0006\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010-\u001a\u00020&8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010(\"\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010\u001e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u00108\u001a\u0004\u0018\u00010\u001e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010<\u001a\u00020;8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010E\u001a\u00020D8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010J\u001a\u00020I8\u0014X\u0094D¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020I8\u0014X\u0094D¢\u0006\f\n\u0004\bN\u0010K\u001a\u0004\bO\u0010MR\u001b\u0010S\u001a\u00020&8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010(R\u001b\u0010\n\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010Q\u001a\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAActivityTransitionExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "dimensionTransformer", "Ly90/d;", "toCornerSize", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;)Ly90/d;", "activity", "", "initViews", "(Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;)V", "setModalCloseForAccessibility", "Ly90/n;", "getShapeAppearanceModel", "(Landroid/content/Context;)Ly90/n;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "fetchModalCloseAccessibilityConfiguration", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/ViewGroup;", "getBottomSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "configureBottomSheetInitialState", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "onBottomSheetDismiss", "hideAndExpandBottomSheet", "", "getFragmentContainerId", "()I", "onBackPressed", "Lcom/disney/wdpro/ma/view_commons/databinding/MaActivityBottomSheetBinding;", "binding", "Lcom/disney/wdpro/ma/view_commons/databinding/MaActivityBottomSheetBinding;", "layoutId", "I", "getLayoutId", "setLayoutId", "(I)V", "backgroundViewGroup", "Landroid/view/ViewGroup;", "getBackgroundViewGroup", "()Landroid/view/ViewGroup;", "setBackgroundViewGroup", "(Landroid/view/ViewGroup;)V", "sheetFragment", "getSheetFragment", "setSheetFragment", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "modalBackgroundColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getModalBackgroundColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "setModalBackgroundColor", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "modalCornerRadii", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "getModalCornerRadii", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "skipCollapsed", "getSkipCollapsed", "maxBottomSheetHeight$delegate", "Lkotlin/Lazy;", "getMaxBottomSheetHeight", "maxBottomSheetHeight", "dimensionTransformer$delegate", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "com/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$backgroundFadeOutListener$1", "backgroundFadeOutListener", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$backgroundFadeOutListener$1;", "Landroid/animation/AnimatorSet;", "fadeOutExitAnimation", "Landroid/animation/AnimatorSet;", "Companion", "MABottomSheetDismissListener", "MAModalCornerRadii", "ModalCloseAccessibilityConfiguration", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMABottomSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MABottomSheetActivity.kt\ncom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 NullabilityExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/NullabilityExtensionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n62#2,2:325\n5#3:327\n1#4:328\n295#5,2:329\n*S KotlinDebug\n*F\n+ 1 MABottomSheetActivity.kt\ncom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity\n*L\n189#1:325,2\n195#1:327\n287#1:329,2\n*E\n"})
public abstract class MABottomSheetActivity extends DaggerOptionalBaseActivity implements MAActivityTransitionExtensions, MAViewAccessibilityExtensions {
    private static final long TRANSITION_DURATION = 300;

    @Nullable
    private ViewGroup backgroundViewGroup;
    private MaActivityBottomSheetBinding binding;

    @Nullable
    private BottomSheetBehavior<ViewGroup> bottomSheetBehavior;

    @Nullable
    private AnimatorSet fadeOutExitAnimation;
    private final boolean hasModalDash;

    @Nullable
    private ViewGroup sheetFragment;
    private int layoutId = R.layout.ma_activity_bottom_sheet;

    @NotNull
    private MAColorType modalBackgroundColor = new MAColorType.MAIntColor(-1);

    @NotNull
    private final MAModalCornerRadii modalCornerRadii = MAModalCornerRadii.INSTANCE.getTOP_ROUNDED();
    private final boolean skipCollapsed = true;

    /* JADX INFO: renamed from: maxBottomSheetHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy maxBottomSheetHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.view_commons.modal.e
        public final Object invoke() {
            return Integer.valueOf(MABottomSheetActivity.maxBottomSheetHeight_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: dimensionTransformer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dimensionTransformer = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.view_commons.modal.f
        public final Object invoke() {
            return MABottomSheetActivity.dimensionTransformer_delegate$lambda$0();
        }
    });

    @NotNull
    private final MABottomSheetActivity$backgroundFadeOutListener$1 backgroundFadeOutListener = new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$backgroundFadeOutListener$1
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.this$0.onBottomSheetDismiss();
            MAViewAccessibilityExtensions mAViewAccessibilityExtensions = this.this$0;
            mAViewAccessibilityExtensions.finishWithoutTransitions(mAViewAccessibilityExtensions);
        }
    };

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "", "onBottomSheetDismissed", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MABottomSheetDismissListener {
        void onBottomSheetDismissed();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "", "topLeft", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "topRight", "bottomLeft", "bottomRight", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getTopLeft", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getTopRight", "getBottomLeft", "getBottomRight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAModalCornerRadii {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final MAModalCornerRadii TOP_ROUNDED = new MAModalCornerRadii(new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), null, null, 12, null);

        @Nullable
        private final MADimensionSpec bottomLeft;

        @Nullable
        private final MADimensionSpec bottomRight;

        @Nullable
        private final MADimensionSpec topLeft;

        @Nullable
        private final MADimensionSpec topRight;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii$Companion;", "", "<init>", "()V", "TOP_ROUNDED", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "getTOP_ROUNDED", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final MAModalCornerRadii getTOP_ROUNDED() {
                return MAModalCornerRadii.TOP_ROUNDED;
            }

            private Companion() {
            }
        }

        public MAModalCornerRadii() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ MAModalCornerRadii copy$default(MAModalCornerRadii mAModalCornerRadii, MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, Object obj) {
            if ((i & 1) != 0) {
                mADimensionSpec = mAModalCornerRadii.topLeft;
            }
            if ((i & 2) != 0) {
                mADimensionSpec2 = mAModalCornerRadii.topRight;
            }
            if ((i & 4) != 0) {
                mADimensionSpec3 = mAModalCornerRadii.bottomLeft;
            }
            if ((i & 8) != 0) {
                mADimensionSpec4 = mAModalCornerRadii.bottomRight;
            }
            return mAModalCornerRadii.copy(mADimensionSpec, mADimensionSpec2, mADimensionSpec3, mADimensionSpec4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MADimensionSpec getTopLeft() {
            return this.topLeft;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MADimensionSpec getTopRight() {
            return this.topRight;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MADimensionSpec getBottomLeft() {
            return this.bottomLeft;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MADimensionSpec getBottomRight() {
            return this.bottomRight;
        }

        @NotNull
        public final MAModalCornerRadii copy(@Nullable MADimensionSpec topLeft, @Nullable MADimensionSpec topRight, @Nullable MADimensionSpec bottomLeft, @Nullable MADimensionSpec bottomRight) {
            return new MAModalCornerRadii(topLeft, topRight, bottomLeft, bottomRight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAModalCornerRadii)) {
                return false;
            }
            MAModalCornerRadii mAModalCornerRadii = (MAModalCornerRadii) other;
            return Intrinsics.areEqual(this.topLeft, mAModalCornerRadii.topLeft) && Intrinsics.areEqual(this.topRight, mAModalCornerRadii.topRight) && Intrinsics.areEqual(this.bottomLeft, mAModalCornerRadii.bottomLeft) && Intrinsics.areEqual(this.bottomRight, mAModalCornerRadii.bottomRight);
        }

        @Nullable
        public final MADimensionSpec getBottomLeft() {
            return this.bottomLeft;
        }

        @Nullable
        public final MADimensionSpec getBottomRight() {
            return this.bottomRight;
        }

        @Nullable
        public final MADimensionSpec getTopLeft() {
            return this.topLeft;
        }

        @Nullable
        public final MADimensionSpec getTopRight() {
            return this.topRight;
        }

        public int hashCode() {
            MADimensionSpec mADimensionSpec = this.topLeft;
            int iHashCode = (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode()) * 31;
            MADimensionSpec mADimensionSpec2 = this.topRight;
            int iHashCode2 = (iHashCode + (mADimensionSpec2 == null ? 0 : mADimensionSpec2.hashCode())) * 31;
            MADimensionSpec mADimensionSpec3 = this.bottomLeft;
            int iHashCode3 = (iHashCode2 + (mADimensionSpec3 == null ? 0 : mADimensionSpec3.hashCode())) * 31;
            MADimensionSpec mADimensionSpec4 = this.bottomRight;
            return iHashCode3 + (mADimensionSpec4 != null ? mADimensionSpec4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MAModalCornerRadii(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ")";
        }

        public MAModalCornerRadii(@Nullable MADimensionSpec mADimensionSpec, @Nullable MADimensionSpec mADimensionSpec2, @Nullable MADimensionSpec mADimensionSpec3, @Nullable MADimensionSpec mADimensionSpec4) {
            this.topLeft = mADimensionSpec;
            this.topRight = mADimensionSpec2;
            this.bottomLeft = mADimensionSpec3;
            this.bottomRight = mADimensionSpec4;
        }

        public /* synthetic */ MAModalCornerRadii(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : mADimensionSpec, (i & 2) != 0 ? null : mADimensionSpec2, (i & 4) != 0 ? null : mADimensionSpec3, (i & 8) != 0 ? null : mADimensionSpec4);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "", "contentDescription", "", "accessibiltyClassName", "Ljava/lang/Class;", "Landroid/view/View;", "<init>", "(Ljava/lang/String;Ljava/lang/Class;)V", "getContentDescription", "()Ljava/lang/String;", "getAccessibiltyClassName", "()Ljava/lang/Class;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModalCloseAccessibilityConfiguration {

        @NotNull
        private final Class<? extends View> accessibiltyClassName;

        @NotNull
        private final String contentDescription;

        public ModalCloseAccessibilityConfiguration(@NotNull String str, @NotNull Class<? extends View> cls) {
            Intrinsics.checkNotNullParameter(str, "contentDescription");
            Intrinsics.checkNotNullParameter(cls, "accessibiltyClassName");
            this.contentDescription = str;
            this.accessibiltyClassName = cls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModalCloseAccessibilityConfiguration copy$default(ModalCloseAccessibilityConfiguration modalCloseAccessibilityConfiguration, String str, Class cls, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modalCloseAccessibilityConfiguration.contentDescription;
            }
            if ((i & 2) != 0) {
                cls = modalCloseAccessibilityConfiguration.accessibiltyClassName;
            }
            return modalCloseAccessibilityConfiguration.copy(str, cls);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Class<? extends View> component2() {
            return this.accessibiltyClassName;
        }

        @NotNull
        public final ModalCloseAccessibilityConfiguration copy(@NotNull String contentDescription, @NotNull Class<? extends View> accessibiltyClassName) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(accessibiltyClassName, "accessibiltyClassName");
            return new ModalCloseAccessibilityConfiguration(contentDescription, accessibiltyClassName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModalCloseAccessibilityConfiguration)) {
                return false;
            }
            ModalCloseAccessibilityConfiguration modalCloseAccessibilityConfiguration = (ModalCloseAccessibilityConfiguration) other;
            return Intrinsics.areEqual(this.contentDescription, modalCloseAccessibilityConfiguration.contentDescription) && Intrinsics.areEqual(this.accessibiltyClassName, modalCloseAccessibilityConfiguration.accessibiltyClassName);
        }

        @NotNull
        public final Class<? extends View> getAccessibiltyClassName() {
            return this.accessibiltyClassName;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        public int hashCode() {
            return (this.contentDescription.hashCode() * 31) + this.accessibiltyClassName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModalCloseAccessibilityConfiguration(contentDescription=" + this.contentDescription + ", accessibiltyClassName=" + this.accessibiltyClassName + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADimensionToPixelTransformer dimensionTransformer_delegate$lambda$0() {
        return new MADimensionToPixelTransformer();
    }

    private final MADimensionToPixelTransformer getDimensionTransformer() {
        return (MADimensionToPixelTransformer) this.dimensionTransformer.getValue();
    }

    private final n getShapeAppearanceModel(Context context) {
        y90.d cornerSize;
        y90.d cornerSize2;
        y90.d cornerSize3;
        y90.d cornerSize4;
        n.b bVarW = new n().w();
        MADimensionSpec topLeft = getModalCornerRadii().getTopLeft();
        if (topLeft != null && (cornerSize4 = toCornerSize(topLeft, context, getDimensionTransformer())) != null) {
            bVarW.E(cornerSize4);
        }
        MADimensionSpec topRight = getModalCornerRadii().getTopRight();
        if (topRight != null && (cornerSize3 = toCornerSize(topRight, context, getDimensionTransformer())) != null) {
            bVarW.I(cornerSize3);
        }
        MADimensionSpec bottomLeft = getModalCornerRadii().getBottomLeft();
        if (bottomLeft != null && (cornerSize2 = toCornerSize(bottomLeft, context, getDimensionTransformer())) != null) {
            bVarW.w(cornerSize2);
        }
        MADimensionSpec bottomRight = getModalCornerRadii().getBottomRight();
        if (bottomRight != null && (cornerSize = toCornerSize(bottomRight, context, getDimensionTransformer())) != null) {
            bVarW.A(cornerSize);
        }
        n nVarM = bVarW.m();
        Intrinsics.checkNotNullExpressionValue(nVarM, "build(...)");
        return nVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideAndExpandBottomSheet$lambda$0(MABottomSheetActivity mABottomSheetActivity) {
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = mABottomSheetActivity.getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViews(DaggerOptionalBaseActivity activity) {
        BottomSheetBehavior<ViewGroup> bottomSheetBehaviorFrom;
        setBackgroundViewGroup((ViewGroup) findViewById(R.id.backgroundContainer));
        MaActivityBottomSheetBinding maActivityBottomSheetBinding = this.binding;
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = null;
        if (maActivityBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBinding = null;
        }
        CoordinatorLayout coordinatorLayout = maActivityBottomSheetBinding.coordinatorLayout;
        ViewGroup.LayoutParams layoutParams = coordinatorLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.height = getMaxBottomSheetHeight();
        }
        if (layoutParams2 != null) {
            layoutParams2.gravity = 80;
        }
        coordinatorLayout.setLayoutParams(layoutParams2);
        setSheetFragment((ViewGroup) findViewById(R.id.fragmentContainer));
        MaActivityBottomSheetBinding maActivityBottomSheetBinding2 = this.binding;
        if (maActivityBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBinding2 = null;
        }
        maActivityBottomSheetBinding2.modalDivider.setVisibility(getHasModalDash() ? 0 : 8);
        Drawable iVar = new i(getShapeAppearanceModel(activity));
        Result.Success colorInt = getModalBackgroundColor().toColorInt(getApplicationContext());
        if (colorInt instanceof Result.Success) {
            iVar.i0(ColorStateList.valueOf(((Number) colorInt.getData()).intValue()));
        }
        ViewGroup sheetFragment = getSheetFragment();
        if (sheetFragment != null) {
            sheetFragment.setBackground(iVar);
        }
        ViewGroup backgroundViewGroup = getBackgroundViewGroup();
        MaActivityBottomSheetBinding maActivityBottomSheetBinding3 = this.binding;
        if (maActivityBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBinding3 = null;
        }
        FrameLayout frameLayout = maActivityBottomSheetBinding3.fragmentContainer;
        if (backgroundViewGroup != null && frameLayout != null) {
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(backgroundViewGroup, (Property<ViewGroup, Float>) property, 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.setDuration(TRANSITION_DURATION);
            animatorSet.addListener(this.backgroundFadeOutListener);
            this.fadeOutExitAnimation = animatorSet;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.bottomSheetView);
        ViewGroup backgroundViewGroup2 = getBackgroundViewGroup();
        if (backgroundViewGroup2 != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(backgroundViewGroup2, 0, new Function0() { // from class: com.disney.wdpro.ma.view_commons.modal.a
                public final Object invoke() {
                    return MABottomSheetActivity.initViews$lambda$3(this.a);
                }
            }, 1, null);
        }
        if (viewGroup != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup)) != null) {
            configureBottomSheetInitialState(bottomSheetBehaviorFrom);
            bottomSheetBehavior = bottomSheetBehaviorFrom;
        }
        this.bottomSheetBehavior = bottomSheetBehavior;
        setModalCloseForAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$3(MABottomSheetActivity mABottomSheetActivity) {
        mABottomSheetActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxBottomSheetHeight_delegate$lambda$0(MABottomSheetActivity mABottomSheetActivity) {
        return (int) (((double) mABottomSheetActivity.getResources().getDisplayMetrics().heightPixels) * 0.9285714d);
    }

    private final void setModalCloseForAccessibility() {
        ModalCloseAccessibilityConfiguration modalCloseAccessibilityConfigurationFetchModalCloseAccessibilityConfiguration = fetchModalCloseAccessibilityConfiguration();
        if (modalCloseAccessibilityConfigurationFetchModalCloseAccessibilityConfiguration != null) {
            ViewGroup backgroundViewGroup = getBackgroundViewGroup();
            if (backgroundViewGroup != null) {
                backgroundViewGroup.setImportantForAccessibility(1);
            }
            ViewGroup backgroundViewGroup2 = getBackgroundViewGroup();
            if (backgroundViewGroup2 != null) {
                backgroundViewGroup2.setContentDescription(modalCloseAccessibilityConfigurationFetchModalCloseAccessibilityConfiguration.getContentDescription());
            }
            ViewGroup backgroundViewGroup3 = getBackgroundViewGroup();
            if (backgroundViewGroup3 != null) {
                setAccessibilityClassName(backgroundViewGroup3, modalCloseAccessibilityConfigurationFetchModalCloseAccessibilityConfiguration.getAccessibiltyClassName());
            }
        }
    }

    private final y90.d toCornerSize(MADimensionSpec mADimensionSpec, Context context, MADimensionToPixelTransformer mADimensionToPixelTransformer) {
        final MADimensionSpec.MADimensionInPx mADimensionInPxTransform;
        if (mADimensionSpec == null || (mADimensionInPxTransform = mADimensionToPixelTransformer.transform(context, mADimensionSpec)) == null) {
            return null;
        }
        return new y90.d() { // from class: com.disney.wdpro.ma.view_commons.modal.b
            public final float a(RectF rectF) {
                return MABottomSheetActivity.toCornerSize$lambda$1$0(mADimensionInPxTransform, rectF);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toCornerSize$lambda$1$0(MADimensionSpec.MADimensionInPx mADimensionInPx, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "it");
        return mADimensionInPx.getPx();
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    protected void configureBottomSheetInitialState(@NotNull final BottomSheetBehavior<ViewGroup> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        behavior.setHideable(true);
        behavior.setState(5);
        behavior.setSkipCollapsed(getSkipCollapsed());
        behavior.addBottomSheetCallback(new BottomSheetBehavior.g() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity.configureBottomSheetInitialState.1
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            public void onStateChanged(View bottomSheet, int newState) {
                AnimatorSet animatorSet;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (5 != newState || (animatorSet = MABottomSheetActivity.this.fadeOutExitAnimation) == null) {
                    return;
                }
                animatorSet.start();
            }
        });
        ViewGroup sheetFragment = getSheetFragment();
        if (sheetFragment != null) {
            sheetFragment.post(new Runnable() { // from class: com.disney.wdpro.ma.view_commons.modal.c
                @Override // java.lang.Runnable
                public final void run() {
                    behavior.setState(3);
                }
            });
        }
    }

    @Nullable
    public ModalCloseAccessibilityConfiguration fetchModalCloseAccessibilityConfiguration() {
        return new ModalCloseAccessibilityConfiguration("Close", Button.class);
    }

    @Override // com.disney.wdpro.ma.view_commons.extensions.MAActivityTransitionExtensions
    public /* bridge */ void finishWithoutTransitions(@NotNull Activity activity) {
        super.finishWithoutTransitions(activity);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @Nullable
    protected ViewGroup getBackgroundViewGroup() {
        return this.backgroundViewGroup;
    }

    @Nullable
    protected final BottomSheetBehavior<ViewGroup> getBottomSheetBehavior() {
        return this.bottomSheetBehavior;
    }

    protected int getFragmentContainerId() {
        return R.id.fragmentContainer;
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    protected int getLayoutId() {
        return this.layoutId;
    }

    protected int getMaxBottomSheetHeight() {
        return ((Number) this.maxBottomSheetHeight.getValue()).intValue();
    }

    @NotNull
    protected MAColorType getModalBackgroundColor() {
        return this.modalBackgroundColor;
    }

    @NotNull
    protected MAModalCornerRadii getModalCornerRadii() {
        return this.modalCornerRadii;
    }

    @Nullable
    protected ViewGroup getSheetFragment() {
        return this.sheetFragment;
    }

    protected boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    protected final void hideAndExpandBottomSheet() {
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
        ViewGroup sheetFragment = getSheetFragment();
        if (sheetFragment != null) {
            sheetFragment.post(new Runnable() { // from class: com.disney.wdpro.ma.view_commons.modal.d
                @Override // java.lang.Runnable
                public final void run() {
                    MABottomSheetActivity.hideAndExpandBottomSheet$lambda$0(this.a);
                }
            });
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
    }

    protected void onBottomSheetDismiss() {
        Object next;
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Fragment fragment = (Fragment) next;
            if ((fragment instanceof MABottomSheetDismissListener) && fragment.isResumed()) {
                break;
            }
        }
        MABottomSheetDismissListener mABottomSheetDismissListener = (Fragment) next;
        if (mABottomSheetDismissListener != null) {
            mABottomSheetDismissListener.onBottomSheetDismissed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R.anim.ma_bottomsheet_fade_in, 0);
        super/*com.disney.wdpro.commons.d*/.onCreate(savedInstanceState);
        MaActivityBottomSheetBinding maActivityBottomSheetBindingInflate = MaActivityBottomSheetBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(maActivityBottomSheetBindingInflate, "inflate(...)");
        this.binding = maActivityBottomSheetBindingInflate;
        if (maActivityBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBindingInflate = null;
        }
        FrameLayout root = maActivityBottomSheetBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        initViews(this);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    protected void setBackgroundViewGroup(@Nullable ViewGroup viewGroup) {
        this.backgroundViewGroup = viewGroup;
    }

    protected void setLayoutId(int i) {
        this.layoutId = i;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    protected void setModalBackgroundColor(@NotNull MAColorType mAColorType) {
        Intrinsics.checkNotNullParameter(mAColorType, "<set-?>");
        this.modalBackgroundColor = mAColorType;
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    protected void setSheetFragment(@Nullable ViewGroup viewGroup) {
        this.sheetFragment = viewGroup;
    }
}
