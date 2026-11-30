package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubTitleAndImageCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import h70.c;
import h70.d;
import h70.g;
import h70.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001c\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubTitleAndImage;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubTitleAndImageCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "titleVw", "Landroid/widget/TextView;", "ctaVw", "ctaWrapperVw", "Landroid/widget/FrameLayout;", "imgVw", "Lcom/airbnb/lottie/LottieAnimationView;", "imgPlaceHolder", "dripDesignElement1", "dripDesignElement2", "lineDesignElement", "bind", "", "cardViewItem", "setDesignElement", "designElement", "", "designElementColorHex", "hideDesignElements", "configureDripDesignElement", "color", "", "configureLineDesignElement", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubTitleAndImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubTitleAndImage.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubTitleAndImage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n1869#2,2:123\n4#3:125\n5#3:127\n6#3:129\n1400#4:126\n1401#4:128\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubTitleAndImage.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubTitleAndImage\n*L\n61#1:123,2\n87#1:125\n87#1:127\n87#1:129\n87#1:126\n87#1:128\n*E\n"})
public final class TemplateViewHolderHubTitleAndImage extends ViewHolder<CardViewItem<HubTitleAndImageCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private TextView ctaVw;

    @NotNull
    private FrameLayout ctaWrapperVw;

    @NotNull
    private final Context ctx;

    @NotNull
    private final View dripDesignElement1;

    @NotNull
    private final View dripDesignElement2;

    @NotNull
    private TextView imgPlaceHolder;

    @NotNull
    private LottieAnimationView imgVw;

    @NotNull
    private final View lineDesignElement;

    @NotNull
    private TextView titleVw;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HubDesignElement.values().length];
            try {
                iArr[HubDesignElement.DRIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HubDesignElement.LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubTitleAndImage(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.ctx = context;
        View viewFindViewById = view.findViewById(g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleVw = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ctaVw = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.cta_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ctaWrapperVw = (FrameLayout) viewFindViewById3;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(g.image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.imgVw = lottieAnimationViewFindViewById;
        View viewFindViewById4 = view.findViewById(g.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.imgPlaceHolder = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(g.drip_design_element_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.dripDesignElement1 = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(g.drip_design_element_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.dripDesignElement2 = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(g.line_design_element);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.lineDesignElement = viewFindViewById7;
        i.k(this.titleVw, view.getResources().getDimensionPixelSize(d.hub_title_and_image_title_line_height));
    }

    private final void configureDripDesignElement(int color) {
        Drawable background = this.dripDesignElement1.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
        Drawable background2 = this.dripDesignElement2.getBackground();
        GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setColor(color);
        }
        this.dripDesignElement1.setVisibility(0);
        this.dripDesignElement2.setVisibility(0);
    }

    private final void configureLineDesignElement(int color) {
        this.lineDesignElement.setBackgroundColor(color);
        this.lineDesignElement.setVisibility(0);
    }

    private final void hideDesignElements() {
        this.dripDesignElement1.setVisibility(8);
        this.dripDesignElement2.setVisibility(8);
        this.lineDesignElement.setVisibility(8);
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
                int i = WhenMappings.$EnumSwitchMapping$0[hubDesignElement.ordinal()];
                if (i == 1) {
                    configureDripDesignElement(iB);
                } else {
                    if (i != 2) {
                        return;
                    }
                    configureLineDesignElement(iB);
                }
            }
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubTitleAndImageCardItem> cardViewItem) {
        Text text;
        Text text2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubTitleAndImageCardItem hubTitleAndImageCardItem = (HubTitleAndImageCardItem) cardViewItem.getCardItem();
        TextView textView = this.titleVw;
        Text title = hubTitleAndImageCardItem.getTitle();
        textView.setText(title != null ? title.getText() : null);
        TextView textView2 = this.titleVw;
        Text title2 = hubTitleAndImageCardItem.getTitle();
        b.C(textView2, title2 != null ? title2.getAccessibilityText() : null);
        TextView textView3 = this.titleVw;
        Context context = this.ctx;
        Text title3 = hubTitleAndImageCardItem.getTitle();
        textView3.setTextColor(e0.b(context, title3 != null ? title3.getTextColorHex() : null, c.black));
        this.titleVw.setBackgroundColor(e0.b(this.ctx, hubTitleAndImageCardItem.getTitleBackgroundColorHex(), c.white));
        TextView textView4 = this.ctaVw;
        CTA cta = hubTitleAndImageCardItem.getCta();
        textView4.setText((cta == null || (text2 = cta.getText()) == null) ? null : text2.getText());
        String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextView textView5 = this.ctaVw;
        CTA cta2 = hubTitleAndImageCardItem.getCta();
        b.C(textView5, m.e(string, new Object[]{(cta2 == null || (text = cta2.getText()) == null) ? null : text.getAccessibilityText()}));
        Context context2 = this.ctx;
        CTA cta3 = hubTitleAndImageCardItem.getCta();
        int iB = e0.b(context2, cta3 != null ? cta3.getDefaultColorHex() : null, c.black);
        this.ctaVw.setTextColor(iB);
        Drawable[] compoundDrawablesRelative = this.ctaVw.getCompoundDrawablesRelative();
        Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
        Iterator it = ArraysKt.filterNotNull(compoundDrawablesRelative).iterator();
        while (it.hasNext()) {
            ((Drawable) it.next()).mutate().setColorFilter(new PorterDuffColorFilter(iB, PorterDuff.Mode.SRC_IN));
        }
        FrameLayout frameLayout = this.ctaWrapperVw;
        Context context3 = this.ctx;
        CTA cta4 = hubTitleAndImageCardItem.getCta();
        frameLayout.setBackgroundColor(e0.b(context3, cta4 != null ? cta4.getDefaultBackgroundColorHex() : null, c.white));
        CTA cta5 = hubTitleAndImageCardItem.getCta();
        if (cta5 != null) {
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            setupAction(view, cta5, this.actionHandler);
            TextView textView6 = this.ctaVw;
            Intrinsics.checkNotNull(textView6, "null cannot be cast to non-null type android.view.View");
            setupAction((View) textView6, cta5, this.actionHandler);
        }
        ImageDefinition image = hubTitleAndImageCardItem.getImage();
        if (image != null) {
            String placeHolderPeptasia = image.getPlaceHolderPeptasia();
            if (placeHolderPeptasia != null) {
                this.imgPlaceHolder.setVisibility(0);
                this.imgPlaceHolder.setText(placeHolderPeptasia);
                this.imgPlaceHolder.setTextColor(e0.b(this.ctx, image.getPlaceHolderPeptasiaColorHex(), c.black));
                String imageRef = image.getImageRef();
                if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                    Context context4 = ((RecyclerView.g0) this).itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    r.j(context4, this.imgVw, image, null, null, null, false, 120, null);
                }
            }
            this.imgPlaceHolder.setBackgroundColor(e0.b(this.ctx, image.getPlaceHolderPeptasiaBackgroundColorHex(), c.white));
        }
        setDesignElement(hubTitleAndImageCardItem.getDesignElement(), hubTitleAndImageCardItem.getDesignElementColorHex());
    }
}
