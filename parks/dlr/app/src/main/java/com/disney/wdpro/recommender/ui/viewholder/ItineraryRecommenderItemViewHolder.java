package com.disney.wdpro.recommender.ui.viewholder;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardBinding;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardDetailBinding;
import com.disney.wdpro.recommender.databinding.ItinerarySwapExperienceCardBinding;
import com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.views.AnimatedImageView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0003B\u001f\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&R\u001b\u0010*\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010&R\u001b\u0010/\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010.R\u001b\u00102\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010&R\u001b\u00105\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010&R\u001b\u0010:\u001a\u0002068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u001a\u001a\u0004\b8\u00109R\u001b\u0010=\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001a\u001a\u0004\b<\u0010&R\u001b\u0010@\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001a\u001a\u0004\b?\u0010.R\u001b\u0010C\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\u001a\u001a\u0004\bB\u0010.R\u001b\u0010F\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u001a\u001a\u0004\bE\u0010.R\u001b\u0010I\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\u001a\u001a\u0004\bH\u0010.R\u001b\u0010L\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u001a\u001a\u0004\bK\u0010.R\u001b\u0010O\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u001a\u001a\u0004\bN\u0010&R\u001b\u0010R\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\u001a\u001a\u0004\bQ\u0010&R\u001b\u0010U\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\u001a\u001a\u0004\bT\u0010.R\u001b\u0010X\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010\u001a\u001a\u0004\bW\u0010.R\u001b\u0010]\u001a\u00020Y8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010\u001a\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010\u001a\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\u001a\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\u001a\u001a\u0004\bj\u0010kR\u001b\u0010o\u001a\u00020h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bm\u0010\u001a\u001a\u0004\bn\u0010kR\u001b\u0010r\u001a\u00020h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010\u001a\u001a\u0004\bq\u0010kR\u001b\u0010w\u001a\u00020s8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010\u001a\u001a\u0004\bu\u0010vR$\u0010x\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010\r¨\u0006}"}, d2 = {"Lcom/disney/wdpro/recommender/ui/viewholder/ItineraryRecommenderItemViewHolder;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "T", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "swapExperienceCardBinding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;)V", "itineraryItem", "", "setItineraryItem", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "setBinding", "(Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "getSwapExperienceCardBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "setSwapExperienceCardBinding", "(Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardDetailBinding;", "currentDetailsBinding$delegate", "Lkotlin/Lazy;", "getCurrentDetailsBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardDetailBinding;", "currentDetailsBinding", "Landroid/widget/RelativeLayout;", "accessibilityMainGroup$delegate", "getAccessibilityMainGroup", "()Landroid/widget/RelativeLayout;", "accessibilityMainGroup", "Landroid/widget/TextView;", "itineraryOptionalHeaderType$delegate", "getItineraryOptionalHeaderType", "()Landroid/widget/TextView;", "itineraryOptionalHeaderType", "itineraryHeaderType$delegate", "getItineraryHeaderType", "itineraryHeaderType", "Landroid/widget/LinearLayout;", "itineraryHeaderAccessibility$delegate", "getItineraryHeaderAccessibility", "()Landroid/widget/LinearLayout;", "itineraryHeaderAccessibility", "submenuLink$delegate", "getSubmenuLink", "submenuLink", "itineraryName$delegate", "getItineraryName", "itineraryName", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "itineraryActions$delegate", "getItineraryActions", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "itineraryActions", "itineraryStatusDescription$delegate", "getItineraryStatusDescription", "itineraryStatusDescription", "itineraryStatusContainer$delegate", "getItineraryStatusContainer", "itineraryStatusContainer", "itineraryPlanDetailsAccessibility$delegate", "getItineraryPlanDetailsAccessibility", "itineraryPlanDetailsAccessibility", "itineraryLocationContainer$delegate", "getItineraryLocationContainer", "itineraryLocationContainer", "itineraryTimeContainer$delegate", "getItineraryTimeContainer", "itineraryTimeContainer", "itineraryBottomDescriptionAndIconContainer$delegate", "getItineraryBottomDescriptionAndIconContainer", "itineraryBottomDescriptionAndIconContainer", "itineraryBottomDescriptionIcon$delegate", "getItineraryBottomDescriptionIcon", "itineraryBottomDescriptionIcon", "itineraryBottomDescriptionText$delegate", "getItineraryBottomDescriptionText", "itineraryBottomDescriptionText", "itinerarySwapButtonContainer$delegate", "getItinerarySwapButtonContainer", "itinerarySwapButtonContainer", "itineraryFooterContainer$delegate", "getItineraryFooterContainer", "itineraryFooterContainer", "Landroidx/cardview/widget/CardView;", "itineraryImageViewContainer$delegate", "getItineraryImageViewContainer", "()Landroidx/cardview/widget/CardView;", "itineraryImageViewContainer", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "_animatedImageView$delegate", "get_animatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "_animatedImageView", "Landroid/widget/ImageView;", "itineraryStatusImageView$delegate", "getItineraryStatusImageView", "()Landroid/widget/ImageView;", "itineraryStatusImageView", "Landroid/view/View;", "itineraryDetailView$delegate", "getItineraryDetailView", "()Landroid/view/View;", "itineraryDetailView", "itineraryCoreContentsContainer$delegate", "getItineraryCoreContentsContainer", "itineraryCoreContentsContainer", "itineraryMainSection$delegate", "getItineraryMainSection", "itineraryMainSection", "Landroid/widget/FrameLayout;", "itineraryLoadingView$delegate", "getItineraryLoadingView", "()Landroid/widget/FrameLayout;", "itineraryLoadingView", "_itineraryItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "get_itineraryItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "set_itineraryItem", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public class ItineraryRecommenderItemViewHolder<T extends UIRecommenderItem> extends RecyclerView.g0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _animatedImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy _animatedImageView;

    @Nullable
    private T _itineraryItem;

    /* JADX INFO: renamed from: accessibilityMainGroup$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accessibilityMainGroup;

    @Nullable
    private ItineraryItemCardBinding binding;

    /* JADX INFO: renamed from: currentDetailsBinding$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy currentDetailsBinding;

    /* JADX INFO: renamed from: itineraryActions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryActions;

    /* JADX INFO: renamed from: itineraryBottomDescriptionAndIconContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryBottomDescriptionAndIconContainer;

    /* JADX INFO: renamed from: itineraryBottomDescriptionIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryBottomDescriptionIcon;

    /* JADX INFO: renamed from: itineraryBottomDescriptionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryBottomDescriptionText;

    /* JADX INFO: renamed from: itineraryCoreContentsContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryCoreContentsContainer;

    /* JADX INFO: renamed from: itineraryDetailView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryDetailView;

    /* JADX INFO: renamed from: itineraryFooterContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryFooterContainer;

    /* JADX INFO: renamed from: itineraryHeaderAccessibility$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryHeaderAccessibility;

    /* JADX INFO: renamed from: itineraryHeaderType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryHeaderType;

    /* JADX INFO: renamed from: itineraryImageViewContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryImageViewContainer;

    /* JADX INFO: renamed from: itineraryLoadingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryLoadingView;

    /* JADX INFO: renamed from: itineraryLocationContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryLocationContainer;

    /* JADX INFO: renamed from: itineraryMainSection$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryMainSection;

    /* JADX INFO: renamed from: itineraryName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryName;

    /* JADX INFO: renamed from: itineraryOptionalHeaderType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryOptionalHeaderType;

    /* JADX INFO: renamed from: itineraryPlanDetailsAccessibility$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryPlanDetailsAccessibility;

    /* JADX INFO: renamed from: itineraryStatusContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryStatusContainer;

    /* JADX INFO: renamed from: itineraryStatusDescription$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryStatusDescription;

    /* JADX INFO: renamed from: itineraryStatusImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryStatusImageView;

    /* JADX INFO: renamed from: itinerarySwapButtonContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itinerarySwapButtonContainer;

    /* JADX INFO: renamed from: itineraryTimeContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryTimeContainer;

    /* JADX INFO: renamed from: submenuLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy submenuLink;

    @Nullable
    private ItinerarySwapExperienceCardBinding swapExperienceCardBinding;

    /* JADX WARN: Illegal instructions before constructor call */
    public ItineraryRecommenderItemViewHolder() {
        ItineraryItemCardBinding itineraryItemCardBinding = null;
        this(itineraryItemCardBinding, itineraryItemCardBinding, 3, itineraryItemCardBinding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimatedImageView _animatedImageView_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        AnimatedImageView animatedImageView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().itineraryAnimatedImageView;
        Intrinsics.checkNotNullExpressionValue(animatedImageView, "itineraryAnimatedImageView");
        return animatedImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RelativeLayout accessibilityMainGroup_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        RelativeLayout relativeLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().accessibilityMainGroup;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "accessibilityMainGroup");
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryItemCardDetailBinding currentDetailsBinding_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        ItineraryItemCardDetailBinding itineraryItemCardDetailBinding;
        ItinerarySwapExperienceCardBinding swapExperienceCardBinding = itineraryRecommenderItemViewHolder.getSwapExperienceCardBinding();
        if (swapExperienceCardBinding != null && (itineraryItemCardDetailBinding = swapExperienceCardBinding.includes) != null) {
            return itineraryItemCardDetailBinding;
        }
        ItineraryItemCardBinding binding = itineraryRecommenderItemViewHolder.getBinding();
        ItineraryItemCardDetailBinding itineraryItemCardDetailBinding2 = binding != null ? binding.includes : null;
        Intrinsics.checkNotNull(itineraryItemCardDetailBinding2);
        return itineraryItemCardDetailBinding2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionsView itineraryActions_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        ActionsView actionsView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().actions;
        Intrinsics.checkNotNullExpressionValue(actionsView, "actions");
        return actionsView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryBottomDescriptionAndIconContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().bottomDescriptionIconAndTextContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bottomDescriptionIconAndTextContainer");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryBottomDescriptionIcon_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().bottomDescriptionIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "bottomDescriptionIcon");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryBottomDescriptionText_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().bottomDescriptionText;
        Intrinsics.checkNotNullExpressionValue(textView, "bottomDescriptionText");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RelativeLayout itineraryCoreContentsContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        return itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvCoreContentsContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout itineraryDetailView_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        return itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryFooterContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().itineraryFooter;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "itineraryFooter");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryHeaderAccessibility_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryActivityTypeAccessibility;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "tvItineraryActivityTypeAccessibility");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryHeaderType_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryActivityType;
        Intrinsics.checkNotNullExpressionValue(textView, "tvItineraryActivityType");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CardView itineraryImageViewContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        CardView cardView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().imageViewContainer;
        Intrinsics.checkNotNullExpressionValue(cardView, "imageViewContainer");
        return cardView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout itineraryLoadingView_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        FrameLayout frameLayout;
        ItinerarySwapExperienceCardBinding swapExperienceCardBinding = itineraryRecommenderItemViewHolder.getSwapExperienceCardBinding();
        if (swapExperienceCardBinding != null && (frameLayout = swapExperienceCardBinding.recItemLottieLoader) != null) {
            return frameLayout;
        }
        ItineraryItemCardBinding binding = itineraryRecommenderItemViewHolder.getBinding();
        FrameLayout frameLayout2 = binding != null ? binding.recItemLottieLoader : null;
        Intrinsics.checkNotNull(frameLayout2);
        return frameLayout2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryLocationContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().locationContainerItineraryCardView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "locationContainerItineraryCardView");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryMainSection_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        return itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryMainSection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryName_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryName;
        Intrinsics.checkNotNullExpressionValue(textView, "tvItineraryName");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryOptionalHeaderType_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryActivityTypeIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "tvItineraryActivityTypeIcon");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryPlanDetailsAccessibility_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvItineraryMainSection;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "tvItineraryMainSection");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryStatusContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().statusLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "statusLayout");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView itineraryStatusDescription_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().statusDescription;
        Intrinsics.checkNotNullExpressionValue(textView, "statusDescription");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView itineraryStatusImageView_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        ImageView imageView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().statusImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "statusImage");
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itinerarySwapButtonContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().itinerarySwapButtonContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "itinerarySwapButtonContainer");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout itineraryTimeContainer_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        LinearLayout linearLayout = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().timeContainerItineraryCardView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "timeContainerItineraryCardView");
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView submenuLink_delegate$lambda$0(ItineraryRecommenderItemViewHolder itineraryRecommenderItemViewHolder) {
        TextView textView = itineraryRecommenderItemViewHolder.getCurrentDetailsBinding().tvSubmenuLink;
        Intrinsics.checkNotNullExpressionValue(textView, "tvSubmenuLink");
        return textView;
    }

    @NotNull
    public final RelativeLayout getAccessibilityMainGroup() {
        return (RelativeLayout) this.accessibilityMainGroup.getValue();
    }

    @Nullable
    public ItineraryItemCardBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final ItineraryItemCardDetailBinding getCurrentDetailsBinding() {
        return (ItineraryItemCardDetailBinding) this.currentDetailsBinding.getValue();
    }

    @NotNull
    public final ActionsView getItineraryActions() {
        return (ActionsView) this.itineraryActions.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryBottomDescriptionAndIconContainer() {
        return (LinearLayout) this.itineraryBottomDescriptionAndIconContainer.getValue();
    }

    @NotNull
    public final TextView getItineraryBottomDescriptionIcon() {
        return (TextView) this.itineraryBottomDescriptionIcon.getValue();
    }

    @NotNull
    public final TextView getItineraryBottomDescriptionText() {
        return (TextView) this.itineraryBottomDescriptionText.getValue();
    }

    @NotNull
    public final View getItineraryCoreContentsContainer() {
        Object value = this.itineraryCoreContentsContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @NotNull
    public final View getItineraryDetailView() {
        Object value = this.itineraryDetailView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @NotNull
    public final LinearLayout getItineraryFooterContainer() {
        return (LinearLayout) this.itineraryFooterContainer.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryHeaderAccessibility() {
        return (LinearLayout) this.itineraryHeaderAccessibility.getValue();
    }

    @NotNull
    public final TextView getItineraryHeaderType() {
        return (TextView) this.itineraryHeaderType.getValue();
    }

    @NotNull
    public final CardView getItineraryImageViewContainer() {
        return (CardView) this.itineraryImageViewContainer.getValue();
    }

    @NotNull
    public final FrameLayout getItineraryLoadingView() {
        return (FrameLayout) this.itineraryLoadingView.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryLocationContainer() {
        return (LinearLayout) this.itineraryLocationContainer.getValue();
    }

    @NotNull
    public final View getItineraryMainSection() {
        Object value = this.itineraryMainSection.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @NotNull
    public final TextView getItineraryName() {
        return (TextView) this.itineraryName.getValue();
    }

    @NotNull
    public final TextView getItineraryOptionalHeaderType() {
        return (TextView) this.itineraryOptionalHeaderType.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryPlanDetailsAccessibility() {
        return (LinearLayout) this.itineraryPlanDetailsAccessibility.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryStatusContainer() {
        return (LinearLayout) this.itineraryStatusContainer.getValue();
    }

    @NotNull
    public final TextView getItineraryStatusDescription() {
        return (TextView) this.itineraryStatusDescription.getValue();
    }

    @NotNull
    public final ImageView getItineraryStatusImageView() {
        return (ImageView) this.itineraryStatusImageView.getValue();
    }

    @NotNull
    public final LinearLayout getItinerarySwapButtonContainer() {
        return (LinearLayout) this.itinerarySwapButtonContainer.getValue();
    }

    @NotNull
    public final LinearLayout getItineraryTimeContainer() {
        return (LinearLayout) this.itineraryTimeContainer.getValue();
    }

    @NotNull
    public final TextView getSubmenuLink() {
        return (TextView) this.submenuLink.getValue();
    }

    @Nullable
    public ItinerarySwapExperienceCardBinding getSwapExperienceCardBinding() {
        return this.swapExperienceCardBinding;
    }

    @NotNull
    public final AnimatedImageView get_animatedImageView() {
        return (AnimatedImageView) this._animatedImageView.getValue();
    }

    @Nullable
    public final T get_itineraryItem() {
        return this._itineraryItem;
    }

    public void setBinding(@Nullable ItineraryItemCardBinding itineraryItemCardBinding) {
        this.binding = itineraryItemCardBinding;
    }

    public final void setItineraryItem(T itineraryItem) {
        this._itineraryItem = itineraryItem;
    }

    public void setSwapExperienceCardBinding(@Nullable ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBinding) {
        this.swapExperienceCardBinding = itinerarySwapExperienceCardBinding;
    }

    public final void set_itineraryItem(@Nullable T t) {
        this._itineraryItem = t;
    }

    public /* synthetic */ ItineraryRecommenderItemViewHolder(ItineraryItemCardBinding itineraryItemCardBinding, ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBinding, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : itineraryItemCardBinding, (i & 2) != 0 ? null : itinerarySwapExperienceCardBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ItineraryRecommenderItemViewHolder(@Nullable ItineraryItemCardBinding itineraryItemCardBinding, @Nullable ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBinding) {
        CardView root;
        if (itinerarySwapExperienceCardBinding == null || (root = itinerarySwapExperienceCardBinding.getRoot()) == null) {
            root = itineraryItemCardBinding != null ? itineraryItemCardBinding.getRoot() : null;
            Intrinsics.checkNotNull(root);
        }
        super(root);
        this.binding = itineraryItemCardBinding;
        this.swapExperienceCardBinding = itinerarySwapExperienceCardBinding;
        this.currentDetailsBinding = LazyKt.lazy(new Function0() { // from class: x50.a
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.currentDetailsBinding_delegate$lambda$0(this.a);
            }
        });
        this.accessibilityMainGroup = LazyKt.lazy(new Function0() { // from class: x50.c
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.accessibilityMainGroup_delegate$lambda$0(this.a);
            }
        });
        this.itineraryOptionalHeaderType = LazyKt.lazy(new Function0() { // from class: x50.i
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryOptionalHeaderType_delegate$lambda$0(this.a);
            }
        });
        this.itineraryHeaderType = LazyKt.lazy(new Function0() { // from class: x50.j
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryHeaderType_delegate$lambda$0(this.a);
            }
        });
        this.itineraryHeaderAccessibility = LazyKt.lazy(new Function0() { // from class: x50.k
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryHeaderAccessibility_delegate$lambda$0(this.a);
            }
        });
        this.submenuLink = LazyKt.lazy(new Function0() { // from class: x50.m
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.submenuLink_delegate$lambda$0(this.a);
            }
        });
        this.itineraryName = LazyKt.lazy(new Function0() { // from class: x50.n
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryName_delegate$lambda$0(this.a);
            }
        });
        this.itineraryActions = LazyKt.lazy(new Function0() { // from class: x50.o
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryActions_delegate$lambda$0(this.a);
            }
        });
        this.itineraryStatusDescription = LazyKt.lazy(new Function0() { // from class: x50.p
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryStatusDescription_delegate$lambda$0(this.a);
            }
        });
        this.itineraryStatusContainer = LazyKt.lazy(new Function0() { // from class: x50.q
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryStatusContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryPlanDetailsAccessibility = LazyKt.lazy(new Function0() { // from class: x50.l
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryPlanDetailsAccessibility_delegate$lambda$0(this.a);
            }
        });
        this.itineraryLocationContainer = LazyKt.lazy(new Function0() { // from class: x50.r
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryLocationContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryTimeContainer = LazyKt.lazy(new Function0() { // from class: x50.s
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryTimeContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryBottomDescriptionAndIconContainer = LazyKt.lazy(new Function0() { // from class: x50.t
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryBottomDescriptionAndIconContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryBottomDescriptionIcon = LazyKt.lazy(new Function0() { // from class: x50.u
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryBottomDescriptionIcon_delegate$lambda$0(this.a);
            }
        });
        this.itineraryBottomDescriptionText = LazyKt.lazy(new Function0() { // from class: x50.v
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryBottomDescriptionText_delegate$lambda$0(this.a);
            }
        });
        this.itinerarySwapButtonContainer = LazyKt.lazy(new Function0() { // from class: x50.w
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itinerarySwapButtonContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryFooterContainer = LazyKt.lazy(new Function0() { // from class: x50.x
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryFooterContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryImageViewContainer = LazyKt.lazy(new Function0() { // from class: x50.y
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryImageViewContainer_delegate$lambda$0(this.a);
            }
        });
        this._animatedImageView = LazyKt.lazy(new Function0() { // from class: x50.b
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder._animatedImageView_delegate$lambda$0(this.a);
            }
        });
        this.itineraryStatusImageView = LazyKt.lazy(new Function0() { // from class: x50.d
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryStatusImageView_delegate$lambda$0(this.a);
            }
        });
        this.itineraryDetailView = LazyKt.lazy(new Function0() { // from class: x50.e
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryDetailView_delegate$lambda$0(this.a);
            }
        });
        this.itineraryCoreContentsContainer = LazyKt.lazy(new Function0() { // from class: x50.f
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryCoreContentsContainer_delegate$lambda$0(this.a);
            }
        });
        this.itineraryMainSection = LazyKt.lazy(new Function0() { // from class: x50.g
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryMainSection_delegate$lambda$0(this.a);
            }
        });
        this.itineraryLoadingView = LazyKt.lazy(new Function0() { // from class: x50.h
            public final Object invoke() {
                return ItineraryRecommenderItemViewHolder.itineraryLoadingView_delegate$lambda$0(this.a);
            }
        });
    }
}
