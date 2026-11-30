package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a;
import androidx.core.view.r0;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import h70.c;
import h70.d;
import h70.g;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\\\u001a\u00020]H\u0016J\u0016\u0010^\u001a\u00020]2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010`\u001a\u00020]2\u0006\u0010a\u001a\u00020\u0003H\u0002J\u001c\u0010b\u001a\u00020]2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010dH\u0002J\u0010\u0010f\u001a\u00020]2\u0006\u0010a\u001a\u00020\u0003H\u0014J\u0010\u0010g\u001a\u00020]2\u0006\u0010a\u001a\u00020\u0003H\u0002J$\u0010h\u001a\u00020]2\u0006\u0010Y\u001a\u00020!2\b\u0010i\u001a\u0004\u0018\u00010j2\b\u0010k\u001a\u0004\u0018\u00010dH\u0002J\u0010\u0010l\u001a\u00020]2\u0006\u0010a\u001a\u00020\u0003H\u0002J\b\u0010m\u001a\u00020]H\u0002J\u0010\u0010n\u001a\u00020]2\u0006\u0010o\u001a\u00020pH\u0002J&\u0010q\u001a\u00020]2\b\u0010r\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010s\u001a\u0004\u0018\u00010tH\u0004J\u0014\u0010u\u001a\u00020]*\u00020\u00052\u0006\u0010v\u001a\u00020\u0005H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u0015X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R\u001a\u0010/\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R\u001a\u00102\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R\u001a\u00105\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R\u001a\u00108\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u001a\u0010;\u001a\u00020<X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020\u0015X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0017\"\u0004\bC\u0010\u0019R\u001a\u0010D\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010#\"\u0004\bF\u0010%R\u001a\u0010G\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010#\"\u0004\bI\u0010%R\u001c\u0010J\u001a\u0004\u0018\u00010\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0010\"\u0004\bL\u0010\u0012R\u001a\u0010M\u001a\u00020\u0015X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0017\"\u0004\bO\u0010\u0019R\u001a\u0010P\u001a\u00020\u0015X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0017\"\u0004\bR\u0010\u0019R\u001a\u0010S\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010#\"\u0004\bU\u0010%R\u001a\u0010V\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010#\"\u0004\bX\u0010%R\u001a\u0010Y\u001a\u00020!X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010#\"\u0004\b[\u0010%¨\u0006w"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "contentWrapper", "getContentWrapper", "()Landroid/view/View;", "setContentWrapper", "(Landroid/view/View;)V", "topRightContainer", "imageWrapperVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getImageWrapperVw", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setImageWrapperVw", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "imageVw", "Lcom/airbnb/lottie/LottieAnimationView;", "getImageVw", "()Lcom/airbnb/lottie/LottieAnimationView;", "setImageVw", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "imagePlaceHolderVw", "Landroid/widget/TextView;", "getImagePlaceHolderVw", "()Landroid/widget/TextView;", "setImagePlaceHolderVw", "(Landroid/widget/TextView;)V", "topImageWrapperVw", "topImageVw", "topImagePlaceHolderVw", "bottomImageWrapperVw", "bottomImageVw", "bottomImagePlaceHolderVw", "entityWrapper", "getEntityWrapper", "setEntityWrapper", "entityTypeIconVw", "getEntityTypeIconVw", "setEntityTypeIconVw", "entityTypeVw", "getEntityTypeVw", "setEntityTypeVw", "titleVw", "getTitleVw", "setTitleVw", "subtitleVw", "getSubtitleVw", "setSubtitleVw", "primaryCtaVw", "Lcom/disney/wdpro/support/views/HyperionButton;", "getPrimaryCtaVw", "()Lcom/disney/wdpro/support/views/HyperionButton;", "setPrimaryCtaVw", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "secondaryCtaVw", "getSecondaryCtaVw", "setSecondaryCtaVw", "secondaryCtaTextVw", "getSecondaryCtaTextVw", "setSecondaryCtaTextVw", "secondaryCtaIconVw", "getSecondaryCtaIconVw", "setSecondaryCtaIconVw", "lineDesignElementVw", "getLineDesignElementVw", "setLineDesignElementVw", "waitTimeContainerVw", "getWaitTimeContainerVw", "setWaitTimeContainerVw", "waitTimeValueWrapper", "getWaitTimeValueWrapper", "setWaitTimeValueWrapper", "waitTimeVw", "getWaitTimeVw", "setWaitTimeVw", "waitTimeDescriptionVw", "getWaitTimeDescriptionVw", "setWaitTimeDescriptionVw", "attractionStatusVw", "getAttractionStatusVw", "setAttractionStatusVw", "initViews", "", "bind", "cardViewItem", "setupBasicInfo", "cardItem", "setDesignElement", "designElement", "", "designElementColorHex", "setupImages", "setupWaitTimes", "setupAttractionStatus", "statusBarText", "Lcom/disney/wdpro/support/dashboard/Text;", "statusBarColorHex", "determineVisualImageConfiguration", "hideDesignElements", "configureLineDesignElement", "color", "", "setImageProperties", "placeHolderVw", "image", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "traversalAfter", "view", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubFacility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubFacility.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility\n+ 2 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,283:1\n4#2:284\n5#2:286\n6#2:288\n1400#3:285\n1401#3:287\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubFacility.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility\n*L\n153#1:284\n153#1:286\n153#1:288\n153#1:285\n153#1:287\n*E\n"})
public class TemplateViewHolderHubFacility extends ViewHolder<CardViewItem<HubFacilityCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;
    protected TextView attractionStatusVw;

    @Nullable
    private TextView bottomImagePlaceHolderVw;

    @Nullable
    private LottieAnimationView bottomImageVw;

    @Nullable
    private ConstraintLayout bottomImageWrapperVw;
    protected View contentWrapper;

    @NotNull
    private final Context ctx;
    protected TextView entityTypeIconVw;
    protected TextView entityTypeVw;
    protected ConstraintLayout entityWrapper;
    protected TextView imagePlaceHolderVw;
    protected LottieAnimationView imageVw;
    protected ConstraintLayout imageWrapperVw;

    @Nullable
    private View lineDesignElementVw;
    protected HyperionButton primaryCtaVw;
    protected TextView secondaryCtaIconVw;
    protected TextView secondaryCtaTextVw;
    protected ConstraintLayout secondaryCtaVw;
    protected TextView subtitleVw;
    protected TextView titleVw;

    @Nullable
    private TextView topImagePlaceHolderVw;

    @Nullable
    private LottieAnimationView topImageVw;

    @Nullable
    private ConstraintLayout topImageWrapperVw;

    @Nullable
    private View topRightContainer;
    protected ConstraintLayout waitTimeContainerVw;
    protected TextView waitTimeDescriptionVw;
    protected ConstraintLayout waitTimeValueWrapper;
    protected TextView waitTimeVw;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
    public TemplateViewHolderHubFacility(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.ctx = context;
        initViews();
        i.k(getTitleVw(), view.getResources().getDimensionPixelSize(d.hub_facility_title_line_height));
        View view2 = this.topRightContainer;
        if (view2 != null) {
            view2.setClipToOutline(true);
        }
    }

    private final void configureLineDesignElement(int color) {
        View view = this.lineDesignElementVw;
        Drawable background = view != null ? view.getBackground() : null;
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
        View view2 = this.lineDesignElementVw;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    private final void determineVisualImageConfiguration(HubFacilityCardItem cardItem) {
        String strE;
        String accessibilityText;
        if (cardItem.getFullImage() != null) {
            ConstraintLayout constraintLayout = this.topImageWrapperVw;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            ConstraintLayout constraintLayout2 = this.bottomImageWrapperVw;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            getWaitTimeContainerVw().setVisibility(8);
            ConstraintLayout imageWrapperVw = getImageWrapperVw();
            imageWrapperVw.setVisibility(0);
            traversalAfter(getPrimaryCtaVw(), imageWrapperVw);
            String string = imageWrapperVw.getContext().getResources().getString(l.accessibility_hub_image);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            imageWrapperVw.setContentDescription(m.e(string, new Object[]{imageWrapperVw}));
            return;
        }
        getImageWrapperVw().setVisibility(8);
        ConstraintLayout constraintLayout3 = this.topImageWrapperVw;
        CharSequence charSequenceE = null;
        if (constraintLayout3 != null) {
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(0);
            }
            ConstraintLayout constraintLayout4 = this.topImageWrapperVw;
            if (constraintLayout4 != null) {
                ImageDefinition topImage = cardItem.getTopImage();
                if (topImage == null || (accessibilityText = topImage.getAccessibilityText()) == null) {
                    strE = null;
                } else {
                    String string2 = constraintLayout3.getContext().getResources().getString(l.accessibility_hub_image);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    strE = m.e(string2, new Object[]{accessibilityText});
                }
                constraintLayout4.setContentDescription(strE);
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
                    ConstraintLayout constraintLayout5 = this.bottomImageWrapperVw;
                    if (constraintLayout5 != null) {
                        constraintLayout5.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view = this.bottomImageWrapperVw;
                if (view != null) {
                    view.setVisibility(0);
                    traversalAfter(getPrimaryCtaVw(), view);
                    String accessibilityText2 = cardItem.getBottomImage().getAccessibilityText();
                    if (accessibilityText2 != null) {
                        String string3 = view.getContext().getResources().getString(l.accessibility_hub_image);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        charSequenceE = m.e(string3, new Object[]{accessibilityText2});
                    }
                    view.setContentDescription(charSequenceE);
                    return;
                }
                return;
            }
        }
        ConstraintLayout waitTimeContainerVw = getWaitTimeContainerVw();
        waitTimeContainerVw.setVisibility(0);
        traversalAfter(getPrimaryCtaVw(), waitTimeContainerVw);
        ConstraintLayout constraintLayout6 = this.bottomImageWrapperVw;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
    }

    private final void hideDesignElements() {
        View view = this.lineDesignElementVw;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void setDesignElement(String designElement, String designElementColorHex) {
        hideDesignElements();
        if (designElement != null) {
            Enum[] enumArr = (Enum[]) HubDesignElement.class.getEnumConstants();
            Enum r1 = null;
            if (enumArr != null) {
                for (Enum r5 : enumArr) {
                    if (StringsKt.equals(r5.name(), designElement, true)) {
                        r1 = r5;
                        break;
                    }
                }
            }
            HubDesignElement hubDesignElement = (HubDesignElement) r1;
            if (hubDesignElement != null) {
                int iB = e0.b(this.ctx, designElementColorHex, c.black);
                if (WhenMappings.$EnumSwitchMapping$0[hubDesignElement.ordinal()] == 1) {
                    configureLineDesignElement(iB);
                }
            }
        }
    }

    private final void setupAttractionStatus(TextView attractionStatusVw, Text statusBarText, String statusBarColorHex) {
        String text = statusBarText != null ? statusBarText.getText() : null;
        if (text == null || StringsKt.isBlank(text)) {
            attractionStatusVw.setVisibility(8);
            return;
        }
        attractionStatusVw.setText(statusBarText != null ? statusBarText.getText() : null);
        b.C(attractionStatusVw, statusBarText != null ? statusBarText.getAccessibilityText() : null);
        attractionStatusVw.setTextColor(e0.b(this.ctx, statusBarText != null ? statusBarText.getTextColorHex() : null, c.white));
        attractionStatusVw.setBackgroundColor(e0.b(this.ctx, statusBarColorHex, c.black));
        attractionStatusVw.setVisibility(0);
        traversalAfter(getPrimaryCtaVw(), attractionStatusVw);
    }

    private final void setupBasicInfo(HubFacilityCardItem cardItem) {
        getContentWrapper().setBackgroundColor(e0.b(this.ctx, cardItem.getBackgroundColorHex(), c.white));
        ConstraintLayout entityWrapper = getEntityWrapper();
        Text entityType = cardItem.getEntityType();
        b.z(entityWrapper, entityType != null ? entityType.getAccessibilityText() : null);
        Text entityType2 = cardItem.getEntityType();
        String text = entityType2 != null ? entityType2.getText() : null;
        int iIntValue = 8;
        if (text == null || text.length() == 0) {
            getEntityWrapper().setVisibility(8);
        } else {
            getEntityWrapper().setVisibility(0);
            getEntityTypeIconVw().setText(cardItem.getEntityTypeIcon());
            getEntityTypeIconVw().setTextColor(e0.b(this.ctx, cardItem.getEntityTypeIconColorHex(), c.black));
            TextView entityTypeVw = getEntityTypeVw();
            Text entityType3 = cardItem.getEntityType();
            entityTypeVw.setText(entityType3 != null ? entityType3.getText() : null);
            TextView entityTypeVw2 = getEntityTypeVw();
            Context context = this.ctx;
            Text entityType4 = cardItem.getEntityType();
            entityTypeVw2.setTextColor(e0.b(context, entityType4 != null ? entityType4.getTextColorHex() : null, c.black));
        }
        TextView titleVw = getTitleVw();
        Text title = cardItem.getTitle();
        titleVw.setText(title != null ? title.getText() : null);
        TextView titleVw2 = getTitleVw();
        Context context2 = this.ctx;
        Text title2 = cardItem.getTitle();
        titleVw2.setTextColor(e0.b(context2, title2 != null ? title2.getTextColorHex() : null, c.black));
        TextView titleVw3 = getTitleVw();
        Text title3 = cardItem.getTitle();
        b.D(titleVw3, title3 != null ? title3.getAccessibilityText() : null, Boolean.TRUE);
        TextView subtitleVw = getSubtitleVw();
        Text subtitle = cardItem.getSubtitle();
        subtitleVw.setText(subtitle != null ? subtitle.getText() : null);
        TextView subtitleVw2 = getSubtitleVw();
        Context context3 = this.ctx;
        Text subtitle2 = cardItem.getSubtitle();
        subtitleVw2.setTextColor(e0.b(context3, subtitle2 != null ? subtitle2.getTextColorHex() : null, c.black));
        TextView subtitleVw3 = getSubtitleVw();
        Text subtitle3 = cardItem.getSubtitle();
        b.C(subtitleVw3, subtitle3 != null ? subtitle3.getAccessibilityText() : null);
        CTA moduleCta = cardItem.getModuleCta();
        if (moduleCta != null) {
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            setupAction(view, moduleCta, this.actionHandler);
        }
        AppCompatButton primaryCtaVw = getPrimaryCtaVw();
        CTA primaryCta = cardItem.getPrimaryCta();
        if (primaryCta != null) {
            setHyperionButtonProperties(getPrimaryCtaVw(), primaryCta, this.actionHandler);
            Integer num = 0;
            iIntValue = num.intValue();
        }
        primaryCtaVw.setVisibility(iIntValue);
    }

    private final void setupWaitTimes(HubFacilityCardItem cardItem) {
        String waitTimeBackgroundColorHex = cardItem.getWaitTimeBackgroundColorHex();
        if (waitTimeBackgroundColorHex != null) {
            getWaitTimeContainerVw().setBackgroundColor(e0.b(this.ctx, waitTimeBackgroundColorHex, c.white));
        }
        ConstraintLayout waitTimeValueWrapper = getWaitTimeValueWrapper();
        Text waitTime = cardItem.getWaitTime();
        String accessibilityText = waitTime != null ? waitTime.getAccessibilityText() : null;
        Text waitTimeDescription = cardItem.getWaitTimeDescription();
        b.z(waitTimeValueWrapper, accessibilityText + SpecialEventCommerceConstants.WHITESPACE + (waitTimeDescription != null ? waitTimeDescription.getAccessibilityText() : null));
        TextView waitTimeVw = getWaitTimeVw();
        Text waitTime2 = cardItem.getWaitTime();
        waitTimeVw.setText(waitTime2 != null ? waitTime2.getText() : null);
        TextView waitTimeVw2 = getWaitTimeVw();
        Context context = this.ctx;
        Text waitTime3 = cardItem.getWaitTime();
        waitTimeVw2.setTextColor(e0.b(context, waitTime3 != null ? waitTime3.getTextColorHex() : null, c.white));
        TextView waitTimeDescriptionVw = getWaitTimeDescriptionVw();
        Text waitTimeDescription2 = cardItem.getWaitTimeDescription();
        waitTimeDescriptionVw.setText(waitTimeDescription2 != null ? waitTimeDescription2.getText() : null);
        TextView waitTimeDescriptionVw2 = getWaitTimeDescriptionVw();
        Context context2 = this.ctx;
        Text waitTimeDescription3 = cardItem.getWaitTimeDescription();
        waitTimeDescriptionVw2.setTextColor(e0.b(context2, waitTimeDescription3 != null ? waitTimeDescription3.getTextColorHex() : null, c.white));
    }

    private final void traversalAfter(View view, final View view2) {
        r0.n0(view, new a() { // from class: com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility.traversalAfter.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                info.c1(view2);
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubFacilityCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) cardViewItem.getCardItem();
        setupBasicInfo(hubFacilityCardItem);
        setDesignElement(hubFacilityCardItem.getDesignElement(), hubFacilityCardItem.getDesignElementColorHex());
        setupImages(hubFacilityCardItem);
        setupWaitTimes(hubFacilityCardItem);
        setupAttractionStatus(getAttractionStatusVw(), hubFacilityCardItem.getStatusBarText(), hubFacilityCardItem.getStatusBarColorHex());
    }

    @NotNull
    protected final TextView getAttractionStatusVw() {
        TextView textView = this.attractionStatusVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attractionStatusVw");
        return null;
    }

    @NotNull
    protected final View getContentWrapper() {
        View view = this.contentWrapper;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        return null;
    }

    @NotNull
    protected final Context getCtx() {
        return this.ctx;
    }

    @NotNull
    protected final TextView getEntityTypeIconVw() {
        TextView textView = this.entityTypeIconVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityTypeIconVw");
        return null;
    }

    @NotNull
    protected final TextView getEntityTypeVw() {
        TextView textView = this.entityTypeVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityTypeVw");
        return null;
    }

    @NotNull
    protected final ConstraintLayout getEntityWrapper() {
        ConstraintLayout constraintLayout = this.entityWrapper;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entityWrapper");
        return null;
    }

    @NotNull
    protected final TextView getImagePlaceHolderVw() {
        TextView textView = this.imagePlaceHolderVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolderVw");
        return null;
    }

    @NotNull
    protected final LottieAnimationView getImageVw() {
        LottieAnimationView lottieAnimationView = this.imageVw;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageVw");
        return null;
    }

    @NotNull
    protected final ConstraintLayout getImageWrapperVw() {
        ConstraintLayout constraintLayout = this.imageWrapperVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageWrapperVw");
        return null;
    }

    @Nullable
    protected final View getLineDesignElementVw() {
        return this.lineDesignElementVw;
    }

    @NotNull
    protected final HyperionButton getPrimaryCtaVw() {
        HyperionButton hyperionButton = this.primaryCtaVw;
        if (hyperionButton != null) {
            return hyperionButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("primaryCtaVw");
        return null;
    }

    @NotNull
    protected final TextView getSecondaryCtaIconVw() {
        TextView textView = this.secondaryCtaIconVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaIconVw");
        return null;
    }

    @NotNull
    protected final TextView getSecondaryCtaTextVw() {
        TextView textView = this.secondaryCtaTextVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaTextVw");
        return null;
    }

    @NotNull
    protected final ConstraintLayout getSecondaryCtaVw() {
        ConstraintLayout constraintLayout = this.secondaryCtaVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondaryCtaVw");
        return null;
    }

    @NotNull
    protected final TextView getSubtitleVw() {
        TextView textView = this.subtitleVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subtitleVw");
        return null;
    }

    @NotNull
    protected final TextView getTitleVw() {
        TextView textView = this.titleVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleVw");
        return null;
    }

    @NotNull
    protected final ConstraintLayout getWaitTimeContainerVw() {
        ConstraintLayout constraintLayout = this.waitTimeContainerVw;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeContainerVw");
        return null;
    }

    @NotNull
    protected final TextView getWaitTimeDescriptionVw() {
        TextView textView = this.waitTimeDescriptionVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeDescriptionVw");
        return null;
    }

    @NotNull
    protected final ConstraintLayout getWaitTimeValueWrapper() {
        ConstraintLayout constraintLayout = this.waitTimeValueWrapper;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeValueWrapper");
        return null;
    }

    @NotNull
    protected final TextView getWaitTimeVw() {
        TextView textView = this.waitTimeVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeVw");
        return null;
    }

    public void initViews() {
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setContentWrapper(viewFindViewById);
        this.topRightContainer = ((RecyclerView.g0) this).itemView.findViewById(g.top_right_container);
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(g.image_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setImageWrapperVw((ConstraintLayout) viewFindViewById2);
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setImageVw((LottieAnimationView) viewFindViewById3);
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(g.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setImagePlaceHolderVw((TextView) viewFindViewById4);
        this.topImageWrapperVw = ((RecyclerView.g0) this).itemView.findViewById(g.top_image_wrapper);
        this.topImageVw = ((RecyclerView.g0) this).itemView.findViewById(g.top_image);
        this.topImagePlaceHolderVw = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.top_image_placeholder);
        this.bottomImageWrapperVw = ((RecyclerView.g0) this).itemView.findViewById(g.bottom_image_wrapper);
        this.bottomImageVw = ((RecyclerView.g0) this).itemView.findViewById(g.bottom_image);
        this.bottomImagePlaceHolderVw = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.bottom_image_placeholder);
        View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        setEntityWrapper((ConstraintLayout) viewFindViewById5);
        View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_type_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setEntityTypeIconVw((TextView) viewFindViewById6);
        View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_type);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setEntityTypeVw((TextView) viewFindViewById7);
        View viewFindViewById8 = ((RecyclerView.g0) this).itemView.findViewById(g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        setTitleVw((TextView) viewFindViewById8);
        View viewFindViewById9 = ((RecyclerView.g0) this).itemView.findViewById(g.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        setSubtitleVw((TextView) viewFindViewById9);
        Object objFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.primary_cta);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        setPrimaryCtaVw((HyperionButton) objFindViewById);
        View viewFindViewById10 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        setWaitTimeContainerVw((ConstraintLayout) viewFindViewById10);
        View viewFindViewById11 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        setWaitTimeVw((TextView) viewFindViewById11);
        View viewFindViewById12 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        setWaitTimeDescriptionVw((TextView) viewFindViewById12);
        View viewFindViewById13 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_value_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        setWaitTimeValueWrapper((ConstraintLayout) viewFindViewById13);
        View viewFindViewById14 = ((RecyclerView.g0) this).itemView.findViewById(g.attraction_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        setAttractionStatusVw((TextView) viewFindViewById14);
    }

    protected final void setAttractionStatusVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.attractionStatusVw = textView;
    }

    protected final void setContentWrapper(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.contentWrapper = view;
    }

    protected final void setEntityTypeIconVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.entityTypeIconVw = textView;
    }

    protected final void setEntityTypeVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.entityTypeVw = textView;
    }

    protected final void setEntityWrapper(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.entityWrapper = constraintLayout;
    }

    protected final void setImagePlaceHolderVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.imagePlaceHolderVw = textView;
    }

    protected final void setImageProperties(@Nullable TextView placeHolderVw, @Nullable LottieAnimationView imageVw, @Nullable ImageDefinition image) {
        if (placeHolderVw != null) {
            String placeHolderPeptasia = image != null ? image.getPlaceHolderPeptasia() : null;
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            placeHolderVw.setText(placeHolderPeptasia);
        }
        if (placeHolderVw != null) {
            placeHolderVw.setTextColor(e0.b(this.ctx, image != null ? image.getPlaceHolderPeptasiaColorHex() : null, c.default_img_placeholder_text_color));
        }
        if (placeHolderVw != null) {
            placeHolderVw.setBackgroundColor(e0.b(this.ctx, image != null ? image.getPlaceHolderPeptasiaBackgroundColorHex() : null, c.default_img_placeholder_bg_color));
        }
        String imageRef = image != null ? image.getImageRef() : null;
        if (imageRef == null || StringsKt.isBlank(imageRef) || imageVw == null) {
            return;
        }
        Context context = imageVw.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        r.j(context, imageVw, image, null, null, null, false, 120, null);
    }

    protected final void setImageVw(@NotNull LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.imageVw = lottieAnimationView;
    }

    protected final void setImageWrapperVw(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.imageWrapperVw = constraintLayout;
    }

    protected final void setLineDesignElementVw(@Nullable View view) {
        this.lineDesignElementVw = view;
    }

    protected final void setPrimaryCtaVw(@NotNull HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.primaryCtaVw = hyperionButton;
    }

    protected final void setSecondaryCtaIconVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.secondaryCtaIconVw = textView;
    }

    protected final void setSecondaryCtaTextVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.secondaryCtaTextVw = textView;
    }

    protected final void setSecondaryCtaVw(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.secondaryCtaVw = constraintLayout;
    }

    protected final void setSubtitleVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.subtitleVw = textView;
    }

    protected final void setTitleVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titleVw = textView;
    }

    protected final void setWaitTimeContainerVw(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.waitTimeContainerVw = constraintLayout;
    }

    protected final void setWaitTimeDescriptionVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.waitTimeDescriptionVw = textView;
    }

    protected final void setWaitTimeValueWrapper(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.waitTimeValueWrapper = constraintLayout;
    }

    protected final void setWaitTimeVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.waitTimeVw = textView;
    }

    protected void setupImages(@NotNull HubFacilityCardItem cardItem) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        setImageProperties(getImagePlaceHolderVw(), getImageVw(), cardItem.getFullImage());
        setImageProperties(this.topImagePlaceHolderVw, this.topImageVw, cardItem.getTopImage());
        setImageProperties(this.bottomImagePlaceHolderVw, this.bottomImageVw, cardItem.getBottomImage());
        determineVisualImageConfiguration(cardItem);
    }
}
