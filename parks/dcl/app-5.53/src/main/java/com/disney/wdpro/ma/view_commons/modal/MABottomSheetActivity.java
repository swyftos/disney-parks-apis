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
import com.disney.wdpro.ma.view_commons.R$anim;
import com.disney.wdpro.ma.view_commons.R$id;
import com.disney.wdpro.ma.view_commons.R$layout;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.databinding.MaActivityBottomSheetBinding;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.extensions.MAActivityTransitionExtensions;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MABottomSheetActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001V\b&\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\\]^_B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0014¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010&\u001a\u00020%H\u0015¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0017¢\u0006\u0004\b(\u0010\u0005R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010,\u001a\u00020%8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010'\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u001e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u001e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\"\u0010;\u001a\u00020:8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\u00020C8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010I\u001a\u00020H8\u0014X\u0094D¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020H8\u0014X\u0094D¢\u0006\f\n\u0004\bM\u0010J\u001a\u0004\bN\u0010LR\u001b\u0010R\u001a\u00020%8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010'R\u001b\u0010\n\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006`"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAActivityTransitionExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "dimensionTransformer", "Lcom/google/android/material/shape/CornerSize;", "toCornerSize", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;)Lcom/google/android/material/shape/CornerSize;", "activity", "", "initViews", "(Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;)V", "setModalCloseForAccessibility", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "getShapeAppearanceModel", "(Landroid/content/Context;)Lcom/google/android/material/shape/ShapeAppearanceModel;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "fetchModalCloseAccessibilityConfiguration", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/ViewGroup;", "getBottomSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "configureBottomSheetInitialState", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "onBottomSheetDismiss", "", "getFragmentContainerId", "()I", "onBackPressed", "Lcom/disney/wdpro/ma/view_commons/databinding/MaActivityBottomSheetBinding;", "binding", "Lcom/disney/wdpro/ma/view_commons/databinding/MaActivityBottomSheetBinding;", "layoutId", "I", "getLayoutId", "setLayoutId", "(I)V", "backgroundViewGroup", "Landroid/view/ViewGroup;", "getBackgroundViewGroup", "()Landroid/view/ViewGroup;", "setBackgroundViewGroup", "(Landroid/view/ViewGroup;)V", "sheetFragment", "getSheetFragment", "setSheetFragment", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "modalBackgroundColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getModalBackgroundColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "setModalBackgroundColor", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "modalCornerRadii", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "getModalCornerRadii", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "skipCollapsed", "getSkipCollapsed", "maxBottomSheetHeight$delegate", "Lkotlin/Lazy;", "getMaxBottomSheetHeight", "maxBottomSheetHeight", "dimensionTransformer$delegate", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "com/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$backgroundFadeOutListener$1", "backgroundFadeOutListener", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$backgroundFadeOutListener$1;", "Landroid/animation/AnimatorSet;", "fadeOutExitAnimation", "Landroid/animation/AnimatorSet;", "Companion", "MABottomSheetDismissListener", "MAModalCornerRadii", "ModalCloseAccessibilityConfiguration", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMABottomSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MABottomSheetActivity.kt\ncom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 NullabilityExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/NullabilityExtensionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n62#2,2:325\n5#3:327\n1#4:328\n288#5,2:329\n*S KotlinDebug\n*F\n+ 1 MABottomSheetActivity.kt\ncom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity\n*L\n189#1:325,2\n195#1:327\n287#1:329,2\n*E\n"})
public abstract class MABottomSheetActivity extends DaggerOptionalBaseActivity implements MAActivityTransitionExtensions, MAViewAccessibilityExtensions {
    private ViewGroup backgroundViewGroup;
    private MaActivityBottomSheetBinding binding;
    private BottomSheetBehavior<ViewGroup> bottomSheetBehavior;
    private AnimatorSet fadeOutExitAnimation;
    private final boolean hasModalDash;
    private ViewGroup sheetFragment;
    private int layoutId = R$layout.ma_activity_bottom_sheet;
    private MAColorType modalBackgroundColor = new MAColorType.MAIntColor(-1);
    private final MAModalCornerRadii modalCornerRadii = MAModalCornerRadii.INSTANCE.getTOP_ROUNDED();
    private final boolean skipCollapsed = true;

    /* JADX INFO: renamed from: maxBottomSheetHeight$delegate, reason: from kotlin metadata */
    private final Lazy maxBottomSheetHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$maxBottomSheetHeight$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) (((double) this.this$0.getResources().getDisplayMetrics().heightPixels) * 0.9285714d));
        }
    });

    /* JADX INFO: renamed from: dimensionTransformer$delegate, reason: from kotlin metadata */
    private final Lazy dimensionTransformer = LazyKt.lazy(new Function0<MADimensionToPixelTransformer>() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$dimensionTransformer$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MADimensionToPixelTransformer invoke() {
            return new MADimensionToPixelTransformer();
        }
    });
    private final MABottomSheetActivity$backgroundFadeOutListener$1 backgroundFadeOutListener = new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$backgroundFadeOutListener$1
        /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Activity, com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity] */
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
            ?? r1 = this.this$0;
            r1.finishWithoutTransitions(r1);
        }
    };

    /* JADX INFO: compiled from: MABottomSheetActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "", "onBottomSheetDismissed", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface MABottomSheetDismissListener {
        void onBottomSheetDismissed();
    }

    public void finishWithoutTransitions(Activity activity) {
        MAActivityTransitionExtensions.DefaultImpls.finishWithoutTransitions(this, activity);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public void requestFocusOnLayout(View view) {
        MAViewAccessibilityExtensions.DefaultImpls.requestFocusOnLayout(this, view);
    }

    public void setAccessibilityClassName(View view, Class<? extends View> cls) {
        MAViewAccessibilityExtensions.DefaultImpls.setAccessibilityClassName(this, view, cls);
    }

    protected ViewGroup getBackgroundViewGroup() {
        return this.backgroundViewGroup;
    }

    protected void setBackgroundViewGroup(ViewGroup viewGroup) {
        this.backgroundViewGroup = viewGroup;
    }

    protected ViewGroup getSheetFragment() {
        return this.sheetFragment;
    }

    protected void setSheetFragment(ViewGroup viewGroup) {
        this.sheetFragment = viewGroup;
    }

    protected MAColorType getModalBackgroundColor() {
        return this.modalBackgroundColor;
    }

    protected MAModalCornerRadii getModalCornerRadii() {
        return this.modalCornerRadii;
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    protected boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    protected int getMaxBottomSheetHeight() {
        return ((Number) this.maxBottomSheetHeight.getValue()).intValue();
    }

    /* JADX INFO: compiled from: MABottomSheetActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "topLeft", "topRight", "bottomLeft", "bottomRight", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getTopLeft", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getTopRight", "getBottomLeft", "getBottomRight", "Companion", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAModalCornerRadii {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final MAModalCornerRadii TOP_ROUNDED = new MAModalCornerRadii(new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), null, null, 12, null);
        private final MADimensionSpec bottomLeft;
        private final MADimensionSpec bottomRight;
        private final MADimensionSpec topLeft;
        private final MADimensionSpec topRight;

        public MAModalCornerRadii() {
            this(null, null, null, null, 15, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAModalCornerRadii)) {
                return false;
            }
            MAModalCornerRadii mAModalCornerRadii = (MAModalCornerRadii) other;
            return Intrinsics.areEqual(this.topLeft, mAModalCornerRadii.topLeft) && Intrinsics.areEqual(this.topRight, mAModalCornerRadii.topRight) && Intrinsics.areEqual(this.bottomLeft, mAModalCornerRadii.bottomLeft) && Intrinsics.areEqual(this.bottomRight, mAModalCornerRadii.bottomRight);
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

        public String toString() {
            return "MAModalCornerRadii(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ")";
        }

        public MAModalCornerRadii(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4) {
            this.topLeft = mADimensionSpec;
            this.topRight = mADimensionSpec2;
            this.bottomLeft = mADimensionSpec3;
            this.bottomRight = mADimensionSpec4;
        }

        public /* synthetic */ MAModalCornerRadii(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : mADimensionSpec, (i & 2) != 0 ? null : mADimensionSpec2, (i & 4) != 0 ? null : mADimensionSpec3, (i & 8) != 0 ? null : mADimensionSpec4);
        }

        public final MADimensionSpec getTopLeft() {
            return this.topLeft;
        }

        public final MADimensionSpec getTopRight() {
            return this.topRight;
        }

        public final MADimensionSpec getBottomLeft() {
            return this.bottomLeft;
        }

        public final MADimensionSpec getBottomRight() {
            return this.bottomRight;
        }

        /* JADX INFO: compiled from: MABottomSheetActivity.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii$Companion;", "", "()V", "TOP_ROUNDED", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "getTOP_ROUNDED", "()Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MAModalCornerRadii;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final MAModalCornerRadii getTOP_ROUNDED() {
                return MAModalCornerRadii.TOP_ROUNDED;
            }
        }
    }

    /* JADX INFO: compiled from: MABottomSheetActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$ModalCloseAccessibilityConfiguration;", "", "", "contentDescription", "Ljava/lang/Class;", "Landroid/view/View;", "accessibiltyClassName", "<init>", "(Ljava/lang/String;Ljava/lang/Class;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getContentDescription", "Ljava/lang/Class;", "getAccessibiltyClassName", "()Ljava/lang/Class;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ModalCloseAccessibilityConfiguration {
        private final Class<? extends View> accessibiltyClassName;
        private final String contentDescription;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModalCloseAccessibilityConfiguration)) {
                return false;
            }
            ModalCloseAccessibilityConfiguration modalCloseAccessibilityConfiguration = (ModalCloseAccessibilityConfiguration) other;
            return Intrinsics.areEqual(this.contentDescription, modalCloseAccessibilityConfiguration.contentDescription) && Intrinsics.areEqual(this.accessibiltyClassName, modalCloseAccessibilityConfiguration.accessibiltyClassName);
        }

        public int hashCode() {
            return (this.contentDescription.hashCode() * 31) + this.accessibiltyClassName.hashCode();
        }

        public String toString() {
            return "ModalCloseAccessibilityConfiguration(contentDescription=" + this.contentDescription + ", accessibiltyClassName=" + this.accessibiltyClassName + ")";
        }

        public ModalCloseAccessibilityConfiguration(String contentDescription, Class<? extends View> accessibiltyClassName) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(accessibiltyClassName, "accessibiltyClassName");
            this.contentDescription = contentDescription;
            this.accessibiltyClassName = accessibiltyClassName;
        }

        public final String getContentDescription() {
            return this.contentDescription;
        }

        public final Class<? extends View> getAccessibiltyClassName() {
            return this.accessibiltyClassName;
        }
    }

    private final CornerSize toCornerSize(MADimensionSpec mADimensionSpec, Context context, MADimensionToPixelTransformer mADimensionToPixelTransformer) {
        final MADimensionSpec.MADimensionInPx mADimensionInPxTransform;
        if (mADimensionSpec == null || (mADimensionInPxTransform = mADimensionToPixelTransformer.transform(context, mADimensionSpec)) == null) {
            return null;
        }
        return new CornerSize() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$$ExternalSyntheticLambda0
            public final float getCornerSize(RectF rectF) {
                return MABottomSheetActivity.toCornerSize$lambda$2$lambda$1(mADimensionInPxTransform, rectF);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toCornerSize$lambda$2$lambda$1(MADimensionSpec.MADimensionInPx dimen, RectF it) {
        Intrinsics.checkNotNullParameter(dimen, "$dimen");
        Intrinsics.checkNotNullParameter(it, "it");
        return dimen.getPx();
    }

    private final MADimensionToPixelTransformer getDimensionTransformer() {
        return (MADimensionToPixelTransformer) this.dimensionTransformer.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        overridePendingTransition(R$anim.ma_bottomsheet_fade_in, 0);
        super.onCreate(savedInstanceState);
        MaActivityBottomSheetBinding maActivityBottomSheetBindingInflate = MaActivityBottomSheetBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(maActivityBottomSheetBindingInflate, "inflate(layoutInflater)");
        this.binding = maActivityBottomSheetBindingInflate;
        if (maActivityBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBindingInflate = null;
        }
        FrameLayout root = maActivityBottomSheetBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        setContentView(root);
        initViews(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void initViews(DaggerOptionalBaseActivity activity) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        BottomSheetBehavior<ViewGroup> bottomSheetBehaviorFrom;
        setBackgroundViewGroup((ViewGroup) findViewById(R$id.backgroundContainer));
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
        setSheetFragment((ViewGroup) findViewById(R$id.fragmentContainer));
        MaActivityBottomSheetBinding maActivityBottomSheetBinding2 = this.binding;
        if (maActivityBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            maActivityBottomSheetBinding2 = null;
        }
        maActivityBottomSheetBinding2.modalDivider.setVisibility(getHasModalDash() ? 0 : 8);
        Drawable materialShapeDrawable = new MaterialShapeDrawable(getShapeAppearanceModel(activity));
        Result<Integer> colorInt = getModalBackgroundColor().toColorInt(getApplicationContext());
        if (colorInt instanceof Result.Success) {
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(((Number) ((Result.Success) colorInt).getData()).intValue()));
        }
        ViewGroup sheetFragment = getSheetFragment();
        if (sheetFragment != null) {
            sheetFragment.setBackground(materialShapeDrawable);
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
            animatorSet.setDuration(300L);
            animatorSet.addListener(this.backgroundFadeOutListener);
            this.fadeOutExitAnimation = animatorSet;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.bottomSheetView);
        ViewGroup backgroundViewGroup2 = getBackgroundViewGroup();
        if (backgroundViewGroup2 != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(backgroundViewGroup2, 0, new Function0<Unit>() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity.initViews.3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MABottomSheetActivity.this.onBackPressed();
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

    public ModalCloseAccessibilityConfiguration fetchModalCloseAccessibilityConfiguration() {
        return new ModalCloseAccessibilityConfiguration("Close", Button.class);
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

    protected final BottomSheetBehavior<ViewGroup> getBottomSheetBehavior() {
        return this.bottomSheetBehavior;
    }

    private final ShapeAppearanceModel getShapeAppearanceModel(Context context) {
        CornerSize cornerSize;
        CornerSize cornerSize2;
        CornerSize cornerSize3;
        CornerSize cornerSize4;
        ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel().toBuilder();
        MADimensionSpec topLeft = getModalCornerRadii().getTopLeft();
        if (topLeft != null && (cornerSize4 = toCornerSize(topLeft, context, getDimensionTransformer())) != null) {
            builder.setTopLeftCornerSize(cornerSize4);
        }
        MADimensionSpec topRight = getModalCornerRadii().getTopRight();
        if (topRight != null && (cornerSize3 = toCornerSize(topRight, context, getDimensionTransformer())) != null) {
            builder.setTopRightCornerSize(cornerSize3);
        }
        MADimensionSpec bottomLeft = getModalCornerRadii().getBottomLeft();
        if (bottomLeft != null && (cornerSize2 = toCornerSize(bottomLeft, context, getDimensionTransformer())) != null) {
            builder.setBottomLeftCornerSize(cornerSize2);
        }
        MADimensionSpec bottomRight = getModalCornerRadii().getBottomRight();
        if (bottomRight != null && (cornerSize = toCornerSize(bottomRight, context, getDimensionTransformer())) != null) {
            builder.setBottomRightCornerSize(cornerSize);
        }
        ShapeAppearanceModel shapeAppearanceModelBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(shapeAppearanceModelBuild, "ShapeAppearanceModel().t…)\n        }\n    }.build()");
        return shapeAppearanceModelBuild;
    }

    protected void configureBottomSheetInitialState(final BottomSheetBehavior<ViewGroup> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        behavior.setHideable(true);
        behavior.setState(5);
        behavior.setSkipCollapsed(getSkipCollapsed());
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity.configureBottomSheetInitialState.1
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
            sheetFragment.post(new Runnable() { // from class: com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MABottomSheetActivity.configureBottomSheetInitialState$lambda$19(behavior);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBottomSheetInitialState$lambda$19(BottomSheetBehavior behavior) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        behavior.setState(3);
    }

    protected void onBottomSheetDismiss() {
        Object next;
        List fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "supportFragmentManager.fragments");
        Iterator it = fragments.iterator();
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

    protected int getFragmentContainerId() {
        return R$id.fragmentContainer;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.setState(5);
    }
}
