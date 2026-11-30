package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderHubFacility.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010[\u001a\u00020\\2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010^\u001a\u00020\\2\u0006\u0010_\u001a\u00020`H\u0002J\u0010\u0010a\u001a\u00020\\2\u0006\u0010b\u001a\u00020\u0003H\u0002J\b\u0010c\u001a\u00020\\H\u0002J\b\u0010d\u001a\u00020\\H\u0016J\u001c\u0010e\u001a\u00020\\2\b\u0010f\u001a\u0004\u0018\u00010g2\b\u0010h\u001a\u0004\u0018\u00010gH\u0002J&\u0010i\u001a\u00020\\2\b\u0010j\u001a\u0004\u0018\u00010\n2\b\u0010+\u001a\u0004\u0018\u00010\u00112\b\u0010k\u001a\u0004\u0018\u00010lH\u0004J$\u0010m\u001a\u00020\\2\u0006\u0010\t\u001a\u00020\n2\b\u0010n\u001a\u0004\u0018\u00010o2\b\u0010p\u001a\u0004\u0018\u00010gH\u0002J\u0010\u0010q\u001a\u00020\\2\u0006\u0010b\u001a\u00020\u0003H\u0002J\u0010\u0010r\u001a\u00020\\2\u0006\u0010b\u001a\u00020\u0003H\u0014J\u0010\u0010s\u001a\u00020\\2\u0006\u0010b\u001a\u00020\u0003H\u0002J\u0014\u0010t\u001a\u00020\\*\u00020\u00052\u0006\u0010u\u001a\u00020\u0005H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR\u001a\u0010 \u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\u001a\u0010#\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR\u001a\u0010+\u001a\u00020\u0011X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R\u001c\u00103\u001a\u0004\u0018\u00010\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0016\"\u0004\b5\u0010\u0018R\u001a\u00106\u001a\u000207X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001a\u0010B\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010%\"\u0004\bD\u0010'R\u001a\u0010E\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000eR\u001a\u0010H\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\f\"\u0004\bJ\u0010\u000eR\u0010\u0010K\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010O\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010%\"\u0004\bQ\u0010'R\u001a\u0010R\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\f\"\u0004\bT\u0010\u000eR\u001a\u0010U\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010%\"\u0004\bW\u0010'R\u001a\u0010X\u001a\u00020\nX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\f\"\u0004\bZ\u0010\u000e¨\u0006v"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "attractionStatusVw", "Landroid/widget/TextView;", "getAttractionStatusVw", "()Landroid/widget/TextView;", "setAttractionStatusVw", "(Landroid/widget/TextView;)V", "bottomImagePlaceHolderVw", "bottomImageVw", "Lcom/airbnb/lottie/LottieAnimationView;", "bottomImageWrapperVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentWrapper", "getContentWrapper", "()Landroid/view/View;", "setContentWrapper", "(Landroid/view/View;)V", "ctx", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "entityTypeIconVw", "getEntityTypeIconVw", "setEntityTypeIconVw", "entityTypeVw", "getEntityTypeVw", "setEntityTypeVw", "entityWrapper", "getEntityWrapper", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setEntityWrapper", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "imagePlaceHolderVw", "getImagePlaceHolderVw", "setImagePlaceHolderVw", "imageVw", "getImageVw", "()Lcom/airbnb/lottie/LottieAnimationView;", "setImageVw", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "imageWrapperVw", "getImageWrapperVw", "setImageWrapperVw", "lineDesignElementVw", "getLineDesignElementVw", "setLineDesignElementVw", "primaryCtaVw", "Lcom/disney/wdpro/support/views/HyperionButton;", "getPrimaryCtaVw", "()Lcom/disney/wdpro/support/views/HyperionButton;", "setPrimaryCtaVw", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "secondaryCtaIconVw", "getSecondaryCtaIconVw", "setSecondaryCtaIconVw", "secondaryCtaTextVw", "getSecondaryCtaTextVw", "setSecondaryCtaTextVw", "secondaryCtaVw", "getSecondaryCtaVw", "setSecondaryCtaVw", "subtitleVw", "getSubtitleVw", "setSubtitleVw", "titleVw", "getTitleVw", "setTitleVw", "topImagePlaceHolderVw", "topImageVw", "topImageWrapperVw", "topRightContainer", "waitTimeContainerVw", "getWaitTimeContainerVw", "setWaitTimeContainerVw", "waitTimeDescriptionVw", "getWaitTimeDescriptionVw", "setWaitTimeDescriptionVw", "waitTimeValueWrapper", "getWaitTimeValueWrapper", "setWaitTimeValueWrapper", "waitTimeVw", "getWaitTimeVw", "setWaitTimeVw", "bind", "", "cardViewItem", "configureLineDesignElement", TtmlNode.ATTR_TTS_COLOR, "", "determineVisualImageConfiguration", "cardItem", "hideDesignElements", "initViews", "setDesignElement", "designElement", "", "designElementColorHex", "setImageProperties", "placeHolderVw", "image", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setupAttractionStatus", "statusBarText", "Lcom/disney/wdpro/support/dashboard/Text;", "statusBarColorHex", "setupBasicInfo", "setupImages", "setupWaitTimes", "traversalAfter", "view", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TemplateViewHolderHubFacility extends ViewHolder<CardViewItem<HubFacilityCardItem>> {
    private final ActionHandler actionHandler;
    protected TextView attractionStatusVw;
    private TextView bottomImagePlaceHolderVw;
    private LottieAnimationView bottomImageVw;
    private ConstraintLayout bottomImageWrapperVw;
    protected View contentWrapper;
    private final Context ctx;
    protected TextView entityTypeIconVw;
    protected TextView entityTypeVw;
    protected ConstraintLayout entityWrapper;
    protected TextView imagePlaceHolderVw;
    protected LottieAnimationView imageVw;
    protected ConstraintLayout imageWrapperVw;
    private View lineDesignElementVw;
    protected HyperionButton primaryCtaVw;
    protected TextView secondaryCtaIconVw;
    protected TextView secondaryCtaTextVw;
    protected ConstraintLayout secondaryCtaVw;
    protected TextView subtitleVw;
    protected TextView titleVw;
    private TextView topImagePlaceHolderVw;
    private LottieAnimationView topImageVw;
    private ConstraintLayout topImageWrapperVw;
    private View topRightContainer;
    protected ConstraintLayout waitTimeContainerVw;
    protected TextView waitTimeDescriptionVw;
    protected ConstraintLayout waitTimeValueWrapper;
    protected TextView waitTimeVw;

    /* JADX INFO: compiled from: TemplateViewHolderHubFacility.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HubDesignElement.values().length];
            try {
                iArr[HubDesignElement.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubFacility(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        this.ctx = context;
        initViews();
        TextViewCompat.setLineHeight(getTitleVw(), view.getResources().getDimensionPixelSize(R.dimen.hub_facility_title_line_height));
        View view2 = this.topRightContainer;
        if (view2 == null) {
            return;
        }
        view2.setClipToOutline(true);
    }

    protected final Context getCtx() {
        return this.ctx;
    }

    protected final View getContentWrapper() {
        View view = this.contentWrapper;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        return null;
    }

    protected final void setContentWrapper(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.contentWrapper = view;
    }

    protected final ConstraintLayout getImageWrapperVw() {
        ConstraintLayout constraintLayout = this.imageWrapperVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageWrapperVw");
        return null;
    }

    protected final void setImageWrapperVw(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.imageWrapperVw = constraintLayout;
    }

    protected final LottieAnimationView getImageVw() {
        LottieAnimationView lottieAnimationView = this.imageVw;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageVw");
        return null;
    }

    protected final void setImageVw(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.imageVw = lottieAnimationView;
    }

    protected final TextView getImagePlaceHolderVw() {
        TextView textView = this.imagePlaceHolderVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolderVw");
        return null;
    }

    protected final void setImagePlaceHolderVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.imagePlaceHolderVw = textView;
    }

    protected final ConstraintLayout getEntityWrapper() {
        ConstraintLayout constraintLayout = this.entityWrapper;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityWrapper");
        return null;
    }

    protected final void setEntityWrapper(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.entityWrapper = constraintLayout;
    }

    protected final TextView getEntityTypeIconVw() {
        TextView textView = this.entityTypeIconVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityTypeIconVw");
        return null;
    }

    protected final void setEntityTypeIconVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.entityTypeIconVw = textView;
    }

    protected final TextView getEntityTypeVw() {
        TextView textView = this.entityTypeVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityTypeVw");
        return null;
    }

    protected final void setEntityTypeVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.entityTypeVw = textView;
    }

    protected final TextView getTitleVw() {
        TextView textView = this.titleVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleVw");
        return null;
    }

    protected final void setTitleVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titleVw = textView;
    }

    protected final TextView getSubtitleVw() {
        TextView textView = this.subtitleVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subtitleVw");
        return null;
    }

    protected final void setSubtitleVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.subtitleVw = textView;
    }

    protected final HyperionButton getPrimaryCtaVw() {
        HyperionButton hyperionButton = this.primaryCtaVw;
        if (hyperionButton != null) {
            return hyperionButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("primaryCtaVw");
        return null;
    }

    protected final void setPrimaryCtaVw(HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.primaryCtaVw = hyperionButton;
    }

    protected final ConstraintLayout getSecondaryCtaVw() {
        ConstraintLayout constraintLayout = this.secondaryCtaVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaVw");
        return null;
    }

    protected final void setSecondaryCtaVw(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.secondaryCtaVw = constraintLayout;
    }

    protected final TextView getSecondaryCtaTextVw() {
        TextView textView = this.secondaryCtaTextVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaTextVw");
        return null;
    }

    protected final void setSecondaryCtaTextVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.secondaryCtaTextVw = textView;
    }

    protected final TextView getSecondaryCtaIconVw() {
        TextView textView = this.secondaryCtaIconVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaIconVw");
        return null;
    }

    protected final void setSecondaryCtaIconVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.secondaryCtaIconVw = textView;
    }

    protected final View getLineDesignElementVw() {
        return this.lineDesignElementVw;
    }

    protected final void setLineDesignElementVw(View view) {
        this.lineDesignElementVw = view;
    }

    protected final ConstraintLayout getWaitTimeContainerVw() {
        ConstraintLayout constraintLayout = this.waitTimeContainerVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeContainerVw");
        return null;
    }

    protected final void setWaitTimeContainerVw(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.waitTimeContainerVw = constraintLayout;
    }

    protected final ConstraintLayout getWaitTimeValueWrapper() {
        ConstraintLayout constraintLayout = this.waitTimeValueWrapper;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeValueWrapper");
        return null;
    }

    protected final void setWaitTimeValueWrapper(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.waitTimeValueWrapper = constraintLayout;
    }

    protected final TextView getWaitTimeVw() {
        TextView textView = this.waitTimeVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeVw");
        return null;
    }

    protected final void setWaitTimeVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.waitTimeVw = textView;
    }

    protected final TextView getWaitTimeDescriptionVw() {
        TextView textView = this.waitTimeDescriptionVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeDescriptionVw");
        return null;
    }

    protected final void setWaitTimeDescriptionVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.waitTimeDescriptionVw = textView;
    }

    protected final TextView getAttractionStatusVw() {
        TextView textView = this.attractionStatusVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attractionStatusVw");
        return null;
    }

    protected final void setAttractionStatusVw(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.attractionStatusVw = textView;
    }

    public void initViews() {
        ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.content_wrapper");
        setContentWrapper((View) constraintLayoutFindViewById);
        this.topRightContainer = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.top_right_container);
        ConstraintLayout constraintLayout = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "itemView.image_wrapper");
        setImageWrapperVw(constraintLayout);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "itemView.image");
        setImageVw(lottieAnimationView);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.image_placeholder");
        setImagePlaceHolderVw(textView);
        this.topImageWrapperVw = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.top_image_wrapper);
        this.topImageVw = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.top_image);
        this.topImagePlaceHolderVw = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.top_image_placeholder);
        this.bottomImageWrapperVw = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.bottom_image_wrapper);
        this.bottomImageVw = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.bottom_image);
        this.bottomImagePlaceHolderVw = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.bottom_image_placeholder);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "itemView.entity_wrapper");
        setEntityWrapper(constraintLayout2);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_type_icon);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.entity_type_icon");
        setEntityTypeIconVw(textView2);
        TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_type);
        Intrinsics.checkNotNullExpressionValue(textView3, "itemView.entity_type");
        setEntityTypeVw(textView3);
        TextView textView4 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(textView4, "itemView.title");
        setTitleVw(textView4);
        TextView textView5 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(textView5, "itemView.subtitle");
        setSubtitleVw(textView5);
        HyperionButton hyperionButton = (HyperionButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.primary_cta);
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "itemView.primary_cta");
        setPrimaryCtaVw(hyperionButton);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "itemView.wait_time_container");
        setWaitTimeContainerVw(constraintLayout3);
        TextView textView6 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time);
        Intrinsics.checkNotNullExpressionValue(textView6, "itemView.wait_time");
        setWaitTimeVw(textView6);
        TextView textView7 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_description);
        Intrinsics.checkNotNullExpressionValue(textView7, "itemView.wait_time_description");
        setWaitTimeDescriptionVw(textView7);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_value_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout4, "itemView.wait_time_value_wrapper");
        setWaitTimeValueWrapper(constraintLayout4);
        TextView textView8 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.attraction_status);
        Intrinsics.checkNotNullExpressionValue(textView8, "itemView.attraction_status");
        setAttractionStatusVw(textView8);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubFacilityCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) cardViewItem.getCardItem();
        setupBasicInfo(hubFacilityCardItem);
        setDesignElement(hubFacilityCardItem.getDesignElement(), hubFacilityCardItem.getDesignElementColorHex());
        setupImages(hubFacilityCardItem);
        setupWaitTimes(hubFacilityCardItem);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.attraction_status);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.attraction_status");
        setupAttractionStatus(textView, hubFacilityCardItem.getStatusBarText(), hubFacilityCardItem.getStatusBarColorHex());
    }

    private final void setupBasicInfo(HubFacilityCardItem cardItem) {
        getContentWrapper().setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, cardItem.getBackgroundColorHex(), R.color.white));
        View entityWrapper = getEntityWrapper();
        String[] strArr = new String[1];
        Text entityType = cardItem.getEntityType();
        strArr[0] = entityType != null ? entityType.getAccessibilityText() : null;
        AccessibilityUtil.setCompositeViewContentDescription(entityWrapper, strArr);
        Text entityType2 = cardItem.getEntityType();
        String text = entityType2 != null ? entityType2.getText() : null;
        int iIntValue = 8;
        if (text == null || text.length() == 0) {
            getEntityWrapper().setVisibility(8);
        } else {
            getEntityWrapper().setVisibility(0);
            getEntityTypeIconVw().setText(cardItem.getEntityTypeIcon());
            getEntityTypeIconVw().setTextColor(ViewUtil.computeEffectiveColor(this.ctx, cardItem.getEntityTypeIconColorHex(), R.color.black));
            TextView entityTypeVw = getEntityTypeVw();
            Text entityType3 = cardItem.getEntityType();
            entityTypeVw.setText(entityType3 != null ? entityType3.getText() : null);
            TextView entityTypeVw2 = getEntityTypeVw();
            Context context = this.ctx;
            Text entityType4 = cardItem.getEntityType();
            entityTypeVw2.setTextColor(ViewUtil.computeEffectiveColor(context, entityType4 != null ? entityType4.getTextColorHex() : null, R.color.black));
        }
        TextView titleVw = getTitleVw();
        Text title = cardItem.getTitle();
        titleVw.setText(title != null ? title.getText() : null);
        TextView titleVw2 = getTitleVw();
        Context context2 = this.ctx;
        Text title2 = cardItem.getTitle();
        titleVw2.setTextColor(ViewUtil.computeEffectiveColor(context2, title2 != null ? title2.getTextColorHex() : null, R.color.black));
        TextView titleVw3 = getTitleVw();
        Text title3 = cardItem.getTitle();
        AccessibilityUtil.setTextViewContentDescription(titleVw3, title3 != null ? title3.getAccessibilityText() : null, (Boolean) true);
        TextView subtitleVw = getSubtitleVw();
        Text subtitle = cardItem.getSubtitle();
        subtitleVw.setText(subtitle != null ? subtitle.getText() : null);
        TextView subtitleVw2 = getSubtitleVw();
        Context context3 = this.ctx;
        Text subtitle2 = cardItem.getSubtitle();
        subtitleVw2.setTextColor(ViewUtil.computeEffectiveColor(context3, subtitle2 != null ? subtitle2.getTextColorHex() : null, R.color.black));
        TextView subtitleVw3 = getSubtitleVw();
        Text subtitle3 = cardItem.getSubtitle();
        AccessibilityUtil.setTextViewContentDescription(subtitleVw3, subtitle3 != null ? subtitle3.getAccessibilityText() : null);
        CTA moduleCta = cardItem.getModuleCta();
        if (moduleCta != null) {
            View view = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            setupAction(view, moduleCta, this.actionHandler);
        }
        HyperionButton primaryCtaVw = getPrimaryCtaVw();
        CTA primaryCta = cardItem.getPrimaryCta();
        if (primaryCta != null) {
            setHyperionButtonProperties(getPrimaryCtaVw(), primaryCta, this.actionHandler);
            iIntValue = ((Number) 0).intValue();
        }
        primaryCtaVw.setVisibility(iIntValue);
    }

    private final void setDesignElement(String designElement, String designElementColorHex) {
        hideDesignElements();
        if (designElement != null) {
            Enum[] enumArr = (Enum[]) HubDesignElement.class.getEnumConstants();
            Enum r1 = null;
            if (enumArr != null) {
                Intrinsics.checkNotNullExpressionValue(enumArr, "enumConstants");
                for (Enum r5 : enumArr) {
                    if (StringsKt.equals(r5.name(), designElement, true)) {
                        r1 = r5;
                        break;
                    }
                }
            }
            HubDesignElement hubDesignElement = (HubDesignElement) r1;
            if (hubDesignElement != null) {
                int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(this.ctx, designElementColorHex, R.color.black);
                if (WhenMappings.$EnumSwitchMapping$0[hubDesignElement.ordinal()] == 1) {
                    configureLineDesignElement(iComputeEffectiveColor);
                }
            }
        }
    }

    protected void setupImages(HubFacilityCardItem cardItem) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        setImageProperties(getImagePlaceHolderVw(), getImageVw(), cardItem.getFullImage());
        setImageProperties(this.topImagePlaceHolderVw, this.topImageVw, cardItem.getTopImage());
        setImageProperties(this.bottomImagePlaceHolderVw, this.bottomImageVw, cardItem.getBottomImage());
        determineVisualImageConfiguration(cardItem);
    }

    private final void setupWaitTimes(HubFacilityCardItem cardItem) {
        String waitTimeBackgroundColorHex = cardItem.getWaitTimeBackgroundColorHex();
        if (waitTimeBackgroundColorHex != null) {
            getWaitTimeContainerVw().setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, waitTimeBackgroundColorHex, R.color.white));
        }
        View waitTimeValueWrapper = getWaitTimeValueWrapper();
        String[] strArr = new String[1];
        StringBuilder sb = new StringBuilder();
        Text waitTime = cardItem.getWaitTime();
        StringBuilder sbAppend = sb.append(waitTime != null ? waitTime.getAccessibilityText() : null).append(' ');
        Text waitTimeDescription = cardItem.getWaitTimeDescription();
        strArr[0] = sbAppend.append(waitTimeDescription != null ? waitTimeDescription.getAccessibilityText() : null).toString();
        AccessibilityUtil.setCompositeViewContentDescription(waitTimeValueWrapper, strArr);
        TextView waitTimeVw = getWaitTimeVw();
        Text waitTime2 = cardItem.getWaitTime();
        waitTimeVw.setText(waitTime2 != null ? waitTime2.getText() : null);
        TextView waitTimeVw2 = getWaitTimeVw();
        Context context = this.ctx;
        Text waitTime3 = cardItem.getWaitTime();
        waitTimeVw2.setTextColor(ViewUtil.computeEffectiveColor(context, waitTime3 != null ? waitTime3.getTextColorHex() : null, R.color.white));
        TextView waitTimeDescriptionVw = getWaitTimeDescriptionVw();
        Text waitTimeDescription2 = cardItem.getWaitTimeDescription();
        waitTimeDescriptionVw.setText(waitTimeDescription2 != null ? waitTimeDescription2.getText() : null);
        TextView waitTimeDescriptionVw2 = getWaitTimeDescriptionVw();
        Context context2 = this.ctx;
        Text waitTimeDescription3 = cardItem.getWaitTimeDescription();
        waitTimeDescriptionVw2.setTextColor(ViewUtil.computeEffectiveColor(context2, waitTimeDescription3 != null ? waitTimeDescription3.getTextColorHex() : null, R.color.white));
    }

    private final void setupAttractionStatus(TextView attractionStatusVw, Text statusBarText, String statusBarColorHex) {
        String text = statusBarText != null ? statusBarText.getText() : null;
        if (text == null || StringsKt.isBlank(text)) {
            attractionStatusVw.setVisibility(8);
            return;
        }
        attractionStatusVw.setText(statusBarText != null ? statusBarText.getText() : null);
        AccessibilityUtil.setTextViewContentDescription(attractionStatusVw, statusBarText != null ? statusBarText.getAccessibilityText() : null);
        attractionStatusVw.setTextColor(ViewUtil.computeEffectiveColor(this.ctx, statusBarText != null ? statusBarText.getTextColorHex() : null, R.color.white));
        attractionStatusVw.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, statusBarColorHex, R.color.black));
        attractionStatusVw.setVisibility(0);
        traversalAfter((View) getPrimaryCtaVw(), attractionStatusVw);
    }

    private final void determineVisualImageConfiguration(HubFacilityCardItem cardItem) {
        String accessibilityText;
        if (cardItem.getFullImage() == null) {
            getImageWrapperVw().setVisibility(8);
            ConstraintLayout constraintLayout = this.topImageWrapperVw;
            if (constraintLayout != null) {
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                ConstraintLayout constraintLayout2 = this.topImageWrapperVw;
                if (constraintLayout2 != null) {
                    ImageDefinition topImage = cardItem.getTopImage();
                    constraintLayout2.setContentDescription((topImage == null || (accessibilityText = topImage.getAccessibilityText()) == null) ? null : constraintLayout.getContext().getResources().getString(R.string.accessibility_hub_image, accessibilityText));
                }
            }
            Text defaultMinWait = cardItem.getDefaultMinWait();
            String text = defaultMinWait != null ? defaultMinWait.getText() : null;
            if (text == null || StringsKt.isBlank(text)) {
                Text waitTime = cardItem.getWaitTime();
                String text2 = waitTime != null ? waitTime.getText() : null;
                if (text2 == null || StringsKt.isBlank(text2)) {
                    getWaitTimeContainerVw().setVisibility(8);
                    if (cardItem.getBottomImage() == null) {
                        ConstraintLayout constraintLayout3 = this.bottomImageWrapperVw;
                        if (constraintLayout3 == null) {
                            return;
                        }
                        constraintLayout3.setVisibility(8);
                        return;
                    }
                    ConstraintLayout constraintLayout4 = this.bottomImageWrapperVw;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setVisibility(0);
                        traversalAfter((View) getPrimaryCtaVw(), (View) constraintLayout4);
                        String accessibilityText2 = cardItem.getBottomImage().getAccessibilityText();
                        constraintLayout4.setContentDescription(accessibilityText2 != null ? constraintLayout4.getContext().getResources().getString(R.string.accessibility_hub_image, accessibilityText2) : null);
                        return;
                    }
                    return;
                }
            }
            ConstraintLayout waitTimeContainerVw = getWaitTimeContainerVw();
            waitTimeContainerVw.setVisibility(0);
            traversalAfter((View) getPrimaryCtaVw(), (View) waitTimeContainerVw);
            ConstraintLayout constraintLayout5 = this.bottomImageWrapperVw;
            if (constraintLayout5 == null) {
                return;
            }
            constraintLayout5.setVisibility(8);
            return;
        }
        ConstraintLayout constraintLayout6 = this.topImageWrapperVw;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        ConstraintLayout constraintLayout7 = this.bottomImageWrapperVw;
        if (constraintLayout7 != null) {
            constraintLayout7.setVisibility(8);
        }
        getWaitTimeContainerVw().setVisibility(8);
        ConstraintLayout imageWrapperVw = getImageWrapperVw();
        imageWrapperVw.setVisibility(0);
        traversalAfter((View) getPrimaryCtaVw(), (View) imageWrapperVw);
        imageWrapperVw.setContentDescription(imageWrapperVw.getContext().getResources().getString(R.string.accessibility_hub_image, cardItem.getFullImage().getAccessibilityText()));
    }

    private final void hideDesignElements() {
        View view = this.lineDesignElementVw;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    private final void configureLineDesignElement(int color) {
        View view = this.lineDesignElementVw;
        Drawable background = view != null ? view.getBackground() : null;
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
        View view2 = this.lineDesignElementVw;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    protected final void setImageProperties(TextView placeHolderVw, LottieAnimationView imageVw, ImageDefinition image) {
        if (placeHolderVw != null) {
            String placeHolderPeptasia = image != null ? image.getPlaceHolderPeptasia() : null;
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            placeHolderVw.setText(placeHolderPeptasia);
        }
        if (placeHolderVw != null) {
            placeHolderVw.setTextColor(ViewUtil.computeEffectiveColor(this.ctx, image != null ? image.getPlaceHolderPeptasiaColorHex() : null, R.color.default_img_placeholder_text_color));
        }
        if (placeHolderVw != null) {
            placeHolderVw.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, image != null ? image.getPlaceHolderPeptasiaBackgroundColorHex() : null, R.color.default_img_placeholder_bg_color));
        }
        String imageRef = image != null ? image.getImageRef() : null;
        if (imageRef == null || StringsKt.isBlank(imageRef) || imageVw == null) {
            return;
        }
        Context context = imageVw.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ImageUtils.loadImage$default(context, imageVw, image, (Integer) null, (Drawable) null, (ImageCallback) null, false, 120, (Object) null);
    }

    private final void traversalAfter(View view, final View view2) {
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility.traversalAfter.1
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                info.setTraversalAfter(view2);
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
    }
}
