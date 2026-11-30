package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.PriceView;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnBottomSheetViewBinding;
import com.disney.wdpro.dine.view.LockedBottomSheetBehavior;
import com.disney.wdpro.dinecheckin.services.checkin.model.AnimationKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ContentDescriptionBuilderExtKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CurrencyExtensionsKt;
import com.disney.wdpro.service.utils.Currency;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Í\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006*\u0001w\u0018\u0000 z2\u00020\u0001:\u0002{zB%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0015J\u001f\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\u00112\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000307¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0011¢\u0006\u0004\b;\u0010\u0015J\r\u0010<\u001a\u00020\u000b¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010FR\u0014\u0010U\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010IR\u0014\u0010V\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010IR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010Z\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010SR\u0014\u0010[\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010IR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020N0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001e\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010`R\u0016\u0010l\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010n\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010`R\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010tR\u0014\u0010v\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010tR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler;", "", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "bottomSheetAdapter", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnBottomSheetViewBinding;", "dineAddOnBottomSheet", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$Actions;", "listener", "<init>", "(Lcom/disney/wdpro/commons/adapter/e;Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnBottomSheetViewBinding;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$Actions;)V", "", "includePriceView", "Landroid/animation/AnimatorSet;", "getHeaderFadeInAnimation", "(Z)Landroid/animation/AnimatorSet;", "isExpanded", "", "setupCollapsedHeaderViewAccessibility", "(Z)V", "setupAccessibility", "()V", "onExpandedState", "onCollapsedState", "onHiddenState", "Lcom/disney/wdpro/service/utils/Currency;", "previousTotalPrice", "updatedTotalPrice", "animateChangeInTotalPrice", "(Lcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;)V", "", "newQuantity", "animateChangeInQuantity", "(I)V", "animationSetup", "resetAnimationChanges", "", "baseScalar", "speedMultiplier", "calculateAnimationScalar", "(FF)F", "percentageDescriptionRemaining", "calculateShadowAnimationScalar", "(F)F", "textSizeScalar", "scaleExpandedHeaderText", "(F)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;", "addOnInfo", "showAddOnSelection", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;", "addOnsSummary", "collapseWithOptions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;)V", "", "selectedAddOnModels", "showEditableAddOnSelection", "(Ljava/util/List;)V", "hide", "isCartOpen", "()Z", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnBottomSheetViewBinding;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$Actions;", "Landroidx/recyclerview/widget/RecyclerView;", "bottomSheetRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "expandedHeaderView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "headerTitleView", "Landroid/widget/TextView;", "headerDescriptionView", "Lcom/disney/wdpro/dine/mvvm/common/view/PriceView;", "headerPriceView", "Lcom/disney/wdpro/dine/mvvm/common/view/PriceView;", "Landroid/view/View;", "headerDivider", "Landroid/view/View;", "Landroid/widget/ImageView;", "headerShadowView", "Landroid/widget/ImageView;", "collapsedHeaderView", "numberOfAddOnsView", "numberOfAddOnsTextView", "Lcom/airbnb/lottie/LottieAnimationView;", "quantityChangeLottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "arrowView", "totalPriceView", "Lcom/disney/wdpro/dine/view/LockedBottomSheetBehavior;", "bottomSheetBehavior", "Lcom/disney/wdpro/dine/view/LockedBottomSheetBehavior;", "defaultPeekHeight", "I", "currentAddOnsSummary", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;", "Lkotlin/Function0;", "onCollapsedPostAction", "Lkotlin/jvm/functions/Function0;", "Ljava/text/DecimalFormat;", "decimalFormat", "Ljava/text/DecimalFormat;", "originalHeight", "Ljava/lang/Integer;", "currentHeight", "originalExpandedHeaderTitleTextSize", "F", "recyclerViewMarginTopOffset", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/EditableAddOnItemDecorator;", "editableAddOnItemDecorator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/EditableAddOnItemDecorator;", "Landroid/animation/ValueAnimator;", "shrinkAnimation", "Landroid/animation/ValueAnimator;", "expandAnimation", "totalPriceAnimation", "com/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$expandedHeaderAnimationScrollListener$1", "expandedHeaderAnimationScrollListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$expandedHeaderAnimationScrollListener$1;", "Companion", "Actions", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnBottomSheetHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnBottomSheetHandler.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler\n+ 2 ViewExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/view/ext/ViewExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,469:1\n176#2,11:470\n1#3:481\n*S KotlinDebug\n*F\n+ 1 AddOnBottomSheetHandler.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler\n*L\n278#1:470,11\n*E\n"})
public final class AddOnBottomSheetHandler {
    private static final float ARROW_ROTATION_COLLAPSED = -90.0f;
    private static final float ARROW_ROTATION_EXPANDED = 90.0f;
    private static final float EXPANDED_QUANTITY_SCALE = 1.25f;
    private static final float NORMAL_QUANTITY_SCALE = 1.0f;
    private static final long QUANTITY_ANIM_DELAY = 800;
    private static final long QUANTITY_EXPAND_DURATION = 300;
    private static final long QUANTITY_SHRINK_DURATION = 500;
    private static final long QUANTITY_SPLASH_ANIM_DELAY = 500;
    private static final long TOTAL_PRICE_ANIM_DURATION = 1000;

    @NotNull
    private final ImageView arrowView;

    @NotNull
    private final com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> bottomSheetAdapter;

    @NotNull
    private final LockedBottomSheetBehavior<View> bottomSheetBehavior;

    @NotNull
    private final RecyclerView bottomSheetRecyclerView;

    @NotNull
    private final ConstraintLayout collapsedHeaderView;

    @Nullable
    private AddOnBottomSheetSummary currentAddOnsSummary;
    private int currentHeight;

    @NotNull
    private final DecimalFormat decimalFormat;
    private final int defaultPeekHeight;

    @NotNull
    private final DineUiAddOnBottomSheetViewBinding dineAddOnBottomSheet;

    @NotNull
    private final EditableAddOnItemDecorator editableAddOnItemDecorator;

    @NotNull
    private final ValueAnimator expandAnimation;

    @NotNull
    private final AddOnBottomSheetHandler$expandedHeaderAnimationScrollListener$1 expandedHeaderAnimationScrollListener;

    @NotNull
    private final ConstraintLayout expandedHeaderView;

    @NotNull
    private final TextView headerDescriptionView;

    @NotNull
    private final View headerDivider;

    @NotNull
    private final PriceView headerPriceView;

    @NotNull
    private final ImageView headerShadowView;

    @NotNull
    private final TextView headerTitleView;

    @NotNull
    private final Actions listener;

    @NotNull
    private final TextView numberOfAddOnsTextView;

    @NotNull
    private final TextView numberOfAddOnsView;

    @Nullable
    private Function0<Unit> onCollapsedPostAction;
    private float originalExpandedHeaderTitleTextSize;

    @Nullable
    private Integer originalHeight;

    @NotNull
    private final LottieAnimationView quantityChangeLottieAnimationView;
    private final int recyclerViewMarginTopOffset;

    @NotNull
    private final ValueAnimator shrinkAnimation;

    @NotNull
    private final ValueAnimator totalPriceAnimation;

    @NotNull
    private final TextView totalPriceView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$Actions;", "", "onBottomSheetExpanded", "", "onBottomSheetCollapsed", "onBottomSheetHidden", "onHeaderClickedToExpand", "onHeaderClickedToCollapse", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onBottomSheetCollapsed(@NotNull Actions actions) {
                Actions.super.onBottomSheetCollapsed();
            }

            @Deprecated
            public static void onBottomSheetExpanded(@NotNull Actions actions) {
                Actions.super.onBottomSheetExpanded();
            }

            @Deprecated
            public static void onBottomSheetHidden(@NotNull Actions actions) {
                Actions.super.onBottomSheetHidden();
            }

            @Deprecated
            public static void onHeaderClickedToCollapse(@NotNull Actions actions) {
                Actions.super.onHeaderClickedToCollapse();
            }

            @Deprecated
            public static void onHeaderClickedToExpand(@NotNull Actions actions) {
                Actions.super.onHeaderClickedToExpand();
            }
        }

        default void onBottomSheetCollapsed() {
        }

        default void onBottomSheetExpanded() {
        }

        default void onBottomSheetHidden() {
        }

        default void onHeaderClickedToCollapse() {
        }

        default void onHeaderClickedToExpand() {
        }
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler$expandedHeaderAnimationScrollListener$1] */
    public AddOnBottomSheetHandler(@NotNull com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar, @NotNull DineUiAddOnBottomSheetViewBinding dineUiAddOnBottomSheetViewBinding, @NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(eVar, "bottomSheetAdapter");
        Intrinsics.checkNotNullParameter(dineUiAddOnBottomSheetViewBinding, "dineAddOnBottomSheet");
        Intrinsics.checkNotNullParameter(actions, "listener");
        this.bottomSheetAdapter = eVar;
        this.dineAddOnBottomSheet = dineUiAddOnBottomSheetViewBinding;
        this.listener = actions;
        RecyclerView recyclerView = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "addOnsBottomSheetRecyclerView");
        this.bottomSheetRecyclerView = recyclerView;
        ConstraintLayout constraintLayout = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedHeader;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "addOnsBottomSheetExpandedHeader");
        this.expandedHeaderView = constraintLayout;
        TextView textView = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedHeaderTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "addOnsBottomSheetExpandedHeaderTitle");
        this.headerTitleView = textView;
        TextView textView2 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedHeaderDescription;
        Intrinsics.checkNotNullExpressionValue(textView2, "addOnsBottomSheetExpandedHeaderDescription");
        this.headerDescriptionView = textView2;
        PriceView priceView = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedHeaderPrice;
        Intrinsics.checkNotNullExpressionValue(priceView, "addOnsBottomSheetExpandedHeaderPrice");
        this.headerPriceView = priceView;
        View view = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedLineSeparator;
        Intrinsics.checkNotNullExpressionValue(view, "addOnsBottomSheetExpandedLineSeparator");
        this.headerDivider = view;
        ImageView imageView = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetExpandedHeaderShadow;
        Intrinsics.checkNotNullExpressionValue(imageView, "addOnsBottomSheetExpandedHeaderShadow");
        this.headerShadowView = imageView;
        ConstraintLayout constraintLayout2 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedHeader;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "addOnsBottomSheetCollapsedHeader");
        this.collapsedHeaderView = constraintLayout2;
        TextView textView3 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedTotalItems;
        Intrinsics.checkNotNullExpressionValue(textView3, "addOnsBottomSheetCollapsedTotalItems");
        this.numberOfAddOnsView = textView3;
        TextView textView4 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedTotalItemsText;
        Intrinsics.checkNotNullExpressionValue(textView4, "addOnsBottomSheetCollapsedTotalItemsText");
        this.numberOfAddOnsTextView = textView4;
        LottieAnimationView lottieAnimationView = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedQuantityAnimation;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "addOnsBottomSheetCollapsedQuantityAnimation");
        this.quantityChangeLottieAnimationView = lottieAnimationView;
        ImageView imageView2 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedArrow;
        Intrinsics.checkNotNullExpressionValue(imageView2, "addOnsBottomSheetCollapsedArrow");
        this.arrowView = imageView2;
        TextView textView5 = dineUiAddOnBottomSheetViewBinding.addOnsBottomSheetCollapsedTotalPrice;
        Intrinsics.checkNotNullExpressionValue(textView5, "addOnsBottomSheetCollapsedTotalPrice");
        this.totalPriceView = textView5;
        int dimensionPixelSize = dineUiAddOnBottomSheetViewBinding.getRoot().getResources().getDimensionPixelSize(R.dimen.dine_ui_add_on_bottom_sheet_peek_height);
        this.defaultPeekHeight = dimensionPixelSize;
        this.decimalFormat = new DecimalFormat("#,###.00");
        this.recyclerViewMarginTopOffset = dineUiAddOnBottomSheetViewBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.margin_large);
        this.editableAddOnItemDecorator = new EditableAddOnItemDecorator();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new AccelerateInterpolator(3.0f));
        valueAnimator.setFloatValues(EXPANDED_QUANTITY_SCALE, NORMAL_QUANTITY_SCALE);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AddOnBottomSheetHandler.shrinkAnimation$lambda$0$0(this.a, valueAnimator2);
            }
        });
        valueAnimator.setDuration(500L);
        this.shrinkAnimation = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setInterpolator(new DecelerateInterpolator(5.0f));
        valueAnimator2.setFloatValues(NORMAL_QUANTITY_SCALE, EXPANDED_QUANTITY_SCALE);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                AddOnBottomSheetHandler.expandAnimation$lambda$0$0(this.a, valueAnimator3);
            }
        });
        valueAnimator2.setStartDelay(QUANTITY_ANIM_DELAY);
        valueAnimator2.setDuration(300L);
        this.expandAnimation = valueAnimator2;
        ValueAnimator valueAnimator3 = new ValueAnimator();
        valueAnimator3.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                AddOnBottomSheetHandler.totalPriceAnimation$lambda$0$0(this.a, valueAnimator4);
            }
        });
        valueAnimator3.setDuration(TOTAL_PRICE_ANIM_DURATION);
        this.totalPriceAnimation = valueAnimator3;
        this.expandedHeaderAnimationScrollListener = new RecyclerView.v() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler$expandedHeaderAnimationScrollListener$1
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                Integer num = this.this$0.originalHeight;
                if (num != null) {
                    AddOnBottomSheetHandler addOnBottomSheetHandler = this.this$0;
                    int iIntValue = num.intValue();
                    addOnBottomSheetHandler.currentHeight -= dy;
                    float f = addOnBottomSheetHandler.currentHeight / iIntValue;
                    addOnBottomSheetHandler.headerDescriptionView.setAlpha(addOnBottomSheetHandler.calculateAnimationScalar(f, 2.0f));
                    View view2 = addOnBottomSheetHandler.headerDivider;
                    float fCalculateAnimationScalar = addOnBottomSheetHandler.calculateAnimationScalar(f, 5.0f);
                    view2.setAlpha(fCalculateAnimationScalar);
                    if (fCalculateAnimationScalar <= 0.0f) {
                        ViewExtensionsKt.setAsGone(view2);
                    } else {
                        ViewExtensionsKt.setAsVisible(view2);
                    }
                    float fCalculateShadowAnimationScalar = addOnBottomSheetHandler.calculateShadowAnimationScalar(f);
                    addOnBottomSheetHandler.scaleExpandedHeaderText(fCalculateShadowAnimationScalar);
                    float f2 = 1 - fCalculateShadowAnimationScalar;
                    ImageView imageView3 = addOnBottomSheetHandler.headerShadowView;
                    if (f2 < 0.0f) {
                        ViewExtensionsKt.setAsGone(imageView3);
                    } else {
                        ViewExtensionsKt.setAsVisible(imageView3);
                        imageView3.setAlpha(f2);
                    }
                }
            }
        };
        LockedBottomSheetBehavior.Companion companion = LockedBottomSheetBehavior.Companion;
        ConstraintLayout root = dineUiAddOnBottomSheetViewBinding.getRoot();
        Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.View");
        LockedBottomSheetBehavior<View> lockedBottomSheetBehaviorFrom = companion.from(root);
        lockedBottomSheetBehaviorFrom.setState(5);
        lockedBottomSheetBehaviorFrom.setPeekHeight(dimensionPixelSize);
        lockedBottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.g() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler$1$1
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 3) {
                    this.this$0.onExpandedState();
                } else if (newState == 4) {
                    this.this$0.onCollapsedState();
                } else {
                    if (newState != 5) {
                        return;
                    }
                    this.this$0.onHiddenState();
                }
            }
        });
        this.bottomSheetBehavior = lockedBottomSheetBehaviorFrom;
        recyclerView.setAdapter(eVar);
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddOnBottomSheetHandler._init_$lambda$2(this.a, view2);
            }
        });
        constraintLayout.setPadding(0, constraintLayout.getResources().getDimensionPixelSize(R.dimen.dine_ui_add_on_bottom_sheet_top) + constraintLayout.getResources().getDimensionPixelSize(R.dimen.margin_normal), 0, 0);
        setupAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(AddOnBottomSheetHandler addOnBottomSheetHandler, View view) {
        LockedBottomSheetBehavior<View> lockedBottomSheetBehavior = addOnBottomSheetHandler.bottomSheetBehavior;
        int i = 3;
        if (lockedBottomSheetBehavior.getState() == 3) {
            addOnBottomSheetHandler.listener.onHeaderClickedToCollapse();
            addOnBottomSheetHandler.arrowView.animate().rotation(ARROW_ROTATION_COLLAPSED).start();
            addOnBottomSheetHandler.setupCollapsedHeaderViewAccessibility(false);
            i = 4;
        } else {
            addOnBottomSheetHandler.listener.onHeaderClickedToExpand();
            addOnBottomSheetHandler.arrowView.animate().rotation(ARROW_ROTATION_EXPANDED).start();
            addOnBottomSheetHandler.setupCollapsedHeaderViewAccessibility(true);
        }
        lockedBottomSheetBehavior.setState(i);
        ViewExtensionsKt.sendAccessibilityFocusDelayed$default(addOnBottomSheetHandler.collapsedHeaderView, 0L, 1, null);
    }

    private final void animateChangeInQuantity(int newQuantity) {
        ValueAnimator valueAnimator = this.expandAnimation;
        valueAnimator.addListener(new AddOnBottomSheetHandler$animateChangeInQuantity$1$1(this, newQuantity));
        valueAnimator.start();
    }

    private final void animateChangeInTotalPrice(Currency previousTotalPrice, Currency updatedTotalPrice) {
        ValueAnimator valueAnimator = this.totalPriceAnimation;
        valueAnimator.setFloatValues((float) previousTotalPrice.getDollarAmount(), (float) updatedTotalPrice.getDollarAmount());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animationSetup() {
        this.originalHeight = Integer.valueOf(this.headerDescriptionView.getHeight());
        this.currentHeight = this.headerDescriptionView.getHeight();
        this.originalExpandedHeaderTitleTextSize = this.headerTitleView.getTextSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float calculateAnimationScalar(float baseScalar, float speedMultiplier) {
        float f = 1;
        return f - ((f - baseScalar) * speedMultiplier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float calculateShadowAnimationScalar(float percentageDescriptionRemaining) {
        return 1 - ((percentageDescriptionRemaining - 0.5f) * (-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit collapseWithOptions$lambda$0(AddOnBottomSheetHandler addOnBottomSheetHandler, AddOnBottomSheetSummary addOnBottomSheetSummary) {
        addOnBottomSheetHandler.arrowView.setRotation(ARROW_ROTATION_COLLAPSED);
        addOnBottomSheetHandler.numberOfAddOnsTextView.setText(addOnBottomSheetHandler.collapsedHeaderView.getResources().getQuantityString(R.plurals.dine_add_on_summary_total_items, addOnBottomSheetSummary.getTotalQuantity()));
        if (Intrinsics.areEqual(addOnBottomSheetSummary.getTotalPrice(), addOnBottomSheetSummary.getPreviousPrice())) {
            TextView textView = addOnBottomSheetHandler.totalPriceView;
            textView.setText(textView.getResources().getString(R.string.dine_add_on_summary_total_price_format, CurrencyExtensionsKt.getDollarAmountString$default(addOnBottomSheetSummary.getTotalPrice(), false, 1, null)));
        } else {
            addOnBottomSheetHandler.animateChangeInTotalPrice(addOnBottomSheetSummary.getPreviousPrice(), addOnBottomSheetSummary.getTotalPrice());
        }
        if (addOnBottomSheetSummary.getTotalQuantity() != addOnBottomSheetSummary.getPreviousQuantity()) {
            addOnBottomSheetHandler.animateChangeInQuantity(addOnBottomSheetSummary.getTotalQuantity());
        } else {
            addOnBottomSheetHandler.numberOfAddOnsView.setText(String.valueOf(addOnBottomSheetSummary.getTotalQuantity()));
        }
        addOnBottomSheetHandler.setupCollapsedHeaderViewAccessibility(false);
        ViewExtensionsKt.sendAccessibilityFocusDelayed$default(addOnBottomSheetHandler.collapsedHeaderView, 0L, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void expandAnimation$lambda$0$0(AddOnBottomSheetHandler addOnBottomSheetHandler, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        TextView textView = addOnBottomSheetHandler.numberOfAddOnsView;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setScaleX(((Float) animatedValue).floatValue());
        TextView textView2 = addOnBottomSheetHandler.numberOfAddOnsView;
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimatorSet getHeaderFadeInAnimation(boolean includePriceView) {
        AnimatorSet animatorSet = new AnimatorSet();
        List listMutableListOf = CollectionsKt.mutableListOf(new ObjectAnimator[]{AnimationKt.animatorFadeIn$default(this.headerTitleView, 0L, 0.0f, 0.0f, 7, null), AnimationKt.animatorFadeIn$default(this.headerDescriptionView, 0L, 0.0f, 0.0f, 7, null)});
        if (includePriceView) {
            listMutableListOf.add(AnimationKt.animatorFadeIn$default(this.headerTitleView, 0L, 0.0f, 0.0f, 7, null));
        }
        animatorSet.playTogether(CollectionsKt.toList(listMutableListOf));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCollapsedState() {
        this.bottomSheetAdapter.clearItemsAndNotify();
        Function0<Unit> function0 = this.onCollapsedPostAction;
        if (function0 != null) {
            function0.invoke();
        }
        this.onCollapsedPostAction = null;
        this.listener.onBottomSheetCollapsed();
        ViewExtensionsKt.setImportantForAccessibilityNo(this.bottomSheetRecyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExpandedState() {
        this.listener.onBottomSheetExpanded();
        ViewExtensionsKt.setImportantForAccessibilityYes(this.bottomSheetRecyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onHiddenState() {
        this.listener.onBottomSheetHidden();
        ConstraintLayout root = this.dineAddOnBottomSheet.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.setAsInvisible(root);
    }

    private final void resetAnimationChanges() {
        TextView textView = this.headerDescriptionView;
        Integer num = this.originalHeight;
        if (num != null) {
            textView.setHeight(num.intValue());
        }
        textView.setScaleY(NORMAL_QUANTITY_SCALE);
        textView.setAlpha(NORMAL_QUANTITY_SCALE);
        ImageView imageView = this.headerShadowView;
        ViewExtensionsKt.setAsGone(imageView);
        imageView.setAlpha(0.0f);
        this.headerTitleView.setTextSize(1, 20.0f);
        this.originalHeight = null;
        RecyclerView recyclerView = this.bottomSheetRecyclerView;
        recyclerView.removeOnScrollListener(this.expandedHeaderAnimationScrollListener);
        recyclerView.scrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleExpandedHeaderText(float textSizeScalar) {
        if (0.8f <= textSizeScalar && textSizeScalar <= NORMAL_QUANTITY_SCALE) {
            this.headerTitleView.setTextSize(0, this.originalExpandedHeaderTitleTextSize * textSizeScalar);
        } else if (textSizeScalar < 0.8f) {
            this.headerTitleView.setTextSize(0, this.originalExpandedHeaderTitleTextSize * 0.8f);
        } else {
            this.headerTitleView.setTextSize(0, this.originalExpandedHeaderTitleTextSize);
        }
    }

    private final void setupAccessibility() {
        ViewExtensionsKt.setAccessibilityDelegateActions(this.headerTitleView, true, new Pair[0]);
        ViewExtensionsKt.setAccessibilityDelegateActions(this.headerDescriptionView, true, new Pair[0]);
    }

    private final void setupCollapsedHeaderViewAccessibility(boolean isExpanded) {
        AddOnBottomSheetSummary addOnBottomSheetSummary = this.currentAddOnsSummary;
        if (addOnBottomSheetSummary != null) {
            ConstraintLayout constraintLayout = this.collapsedHeaderView;
            com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(constraintLayout.getContext()).f(String.valueOf(addOnBottomSheetSummary.getTotalQuantity())).f(this.collapsedHeaderView.getResources().getQuantityString(R.plurals.dine_add_on_summary_total_items, addOnBottomSheetSummary.getTotalQuantity()));
            Intrinsics.checkNotNullExpressionValue(dVarF, "append(...)");
            Context context = this.collapsedHeaderView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            constraintLayout.setContentDescription(ContentDescriptionBuilderExtKt.appendPriceDescription(dVarF, context, addOnBottomSheetSummary.getTotalPrice(), true).a(R.string.dine_add_on_summary_total).k(isExpanded ? R.string.dine_accessibility_add_on_expanded : R.string.dine_accessibility_add_on_collapsed).k(R.string.accessibility_button_suffix).p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shrinkAnimation$lambda$0$0(AddOnBottomSheetHandler addOnBottomSheetHandler, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        TextView textView = addOnBottomSheetHandler.numberOfAddOnsView;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setScaleX(((Float) animatedValue).floatValue());
        TextView textView2 = addOnBottomSheetHandler.numberOfAddOnsView;
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void totalPriceAnimation$lambda$0$0(AddOnBottomSheetHandler addOnBottomSheetHandler, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        TextView textView = addOnBottomSheetHandler.totalPriceView;
        textView.setText(textView.getResources().getString(R.string.dine_add_on_summary_total_price_format, addOnBottomSheetHandler.decimalFormat.format(valueAnimator.getAnimatedValue()).toString()));
    }

    public final void collapseWithOptions(@NotNull final AddOnBottomSheetSummary addOnsSummary) {
        Intrinsics.checkNotNullParameter(addOnsSummary, "addOnsSummary");
        this.currentAddOnsSummary = addOnsSummary;
        this.onCollapsedPostAction = new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.e
            public final Object invoke() {
                return AddOnBottomSheetHandler.collapseWithOptions$lambda$0(this.a, addOnsSummary);
            }
        };
        AnimationKt.animatorFadeOut$default(this.expandedHeaderView, 0L, 0.0f, 0.0f, 7, null).start();
        AnimationKt.animatorFadeIn$default(this.collapsedHeaderView, 0L, 0.0f, 0.0f, 7, null).start();
        this.bottomSheetBehavior.toCollapsed();
    }

    public final void hide() {
        this.currentAddOnsSummary = null;
        this.bottomSheetBehavior.toHidden();
    }

    public final boolean isCartOpen() {
        return ViewExtensionsKt.isVisible(this.collapsedHeaderView) && this.bottomSheetBehavior.getState() == 3;
    }

    public final void showAddOnSelection(@NotNull final SelectedAddOnBottomSheetRecyclerModel addOnInfo) {
        Intrinsics.checkNotNullParameter(addOnInfo, "addOnInfo");
        this.bottomSheetRecyclerView.removeItemDecoration(this.editableAddOnItemDecorator);
        resetAnimationChanges();
        if (this.bottomSheetBehavior.getState() == 4) {
            AnimationKt.animatorFadeIn$default(this.expandedHeaderView, 0L, 0.0f, 0.0f, 7, null).start();
            AnimationKt.animatorFadeOut$default(this.collapsedHeaderView, 0L, 0.0f, 0.0f, 7, null).start();
        } else {
            ConstraintLayout constraintLayout = this.expandedHeaderView;
            constraintLayout.setAlpha(NORMAL_QUANTITY_SCALE);
            ViewExtensionsKt.setAsVisible(constraintLayout);
            ConstraintLayout constraintLayout2 = this.collapsedHeaderView;
            constraintLayout2.setAlpha(NORMAL_QUANTITY_SCALE);
            ViewExtensionsKt.setAsGone(constraintLayout2);
        }
        this.headerTitleView.setText(addOnInfo.getAddOnDetail().getName());
        Currency price = addOnInfo.getAddOnDetail().getPrice();
        TextView textView = this.headerTitleView;
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(textView.getContext()).f(addOnInfo.getAddOnDetail().getName());
        Intrinsics.checkNotNullExpressionValue(dVarF, "append(...)");
        Context context = this.headerTitleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setContentDescription(ContentDescriptionBuilderExtKt.appendPriceDescription(dVarF, context, price, true).k(R.string.dine_accessibility_heading_suffix).p());
        PriceView priceView = this.headerPriceView;
        priceView.setPriceTexts(price);
        if (addOnInfo.shouldIncludeMultiPriceView()) {
            ViewExtensionsKt.setAsVisible(priceView);
        } else {
            ViewExtensionsKt.setAsInvisible(priceView);
        }
        this.headerDescriptionView.setText(addOnInfo.getSubtitle());
        final ConstraintLayout constraintLayout3 = this.expandedHeaderView;
        constraintLayout3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler$showAddOnSelection$$inlined$afterMeasured$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (constraintLayout3.getMeasuredWidth() <= 0 || constraintLayout3.getMeasuredHeight() <= 0) {
                    if (ViewExtensionsKt.isVisible(constraintLayout3)) {
                        return;
                    }
                    constraintLayout3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    return;
                }
                constraintLayout3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                addOnInfo.getOptions().add(0, new EmptyViewBinder.Model(constraintLayout3.getMeasuredHeight() - this.recyclerViewMarginTopOffset));
                this.bottomSheetAdapter.setItemsAndNotify(addOnInfo.getOptions());
                this.getHeaderFadeInAnimation(addOnInfo.shouldIncludePriceView()).start();
                this.bottomSheetRecyclerView.scheduleLayoutAnimation();
                ConstraintLayout root = this.dineAddOnBottomSheet.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                ViewExtensionsKt.setAsVisible(root);
                this.bottomSheetBehavior.toExpanded();
                this.animationSetup();
                this.bottomSheetRecyclerView.addOnScrollListener(this.expandedHeaderAnimationScrollListener);
                ViewExtensionsKt.sendAccessibilityFocusDelayed$default(this.headerTitleView, 0L, 1, null);
            }
        });
    }

    public final void showEditableAddOnSelection(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> selectedAddOnModels) {
        Intrinsics.checkNotNullParameter(selectedAddOnModels, "selectedAddOnModels");
        resetAnimationChanges();
        List mutableList = CollectionsKt.toMutableList(selectedAddOnModels);
        mutableList.add(0, new EmptyViewBinder.Model(this.collapsedHeaderView.getHeight() - this.recyclerViewMarginTopOffset));
        this.bottomSheetAdapter.setItemsAndNotify(mutableList);
        RecyclerViewExtensionsKt.reAddItemDecoration(this.bottomSheetRecyclerView, this.editableAddOnItemDecorator);
    }
}
