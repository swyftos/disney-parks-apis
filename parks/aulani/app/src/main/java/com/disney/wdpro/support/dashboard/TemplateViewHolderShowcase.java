package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ShowcaseCardItem;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.ColorUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 c*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003:\u0001cB\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0016\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\b\u0010E\u001a\u00020CH\u0016J\u0014\u0010F\u001a\u00020C2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J&\u0010G\u001a\u00020C2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010K\u001a\u0004\u0018\u00010IH\u0016J$\u0010L\u001a\u00020C2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010P\u001a\u00020QH\u0016J.\u0010R\u001a\u00020C2\b\u0010S\u001a\u0004\u0018\u00010T2\b\u0010U\u001a\u0004\u0018\u00010T2\b\u0010V\u001a\u0004\u0018\u00010T2\u0006\u0010W\u001a\u00020\u0006H\u0016J\"\u0010X\u001a\u00020C2\b\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0016J\u0012\u0010_\u001a\u00020C2\b\u0010`\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010a\u001a\u00020C2\b\u0010K\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010b\u001a\u00020C2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001c\u0010+\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u0013\u0010.\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0013R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001c\u00109\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0013\"\u0004\b;\u0010\u0015R\u001c\u0010<\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0013\"\u0004\b>\u0010\u0015R\u001c\u0010?\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0013\"\u0004\bA\u0010\u0015¨\u0006d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "T", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "actionsView", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "getActionsView", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "setActionsView", "(Lcom/disney/wdpro/support/dashboard/ActionsView;)V", "badgeCountVw", "Landroid/widget/TextView;", "getBadgeCountVw", "()Landroid/widget/TextView;", "setBadgeCountVw", "(Landroid/widget/TextView;)V", "badgeTitleVw", "getBadgeTitleVw", "setBadgeTitleVw", "badgeView", "Landroid/widget/LinearLayout;", "getBadgeView", "()Landroid/widget/LinearLayout;", "setBadgeView", "(Landroid/widget/LinearLayout;)V", "imgvw", "Landroid/widget/ImageView;", "getImgvw", "()Landroid/widget/ImageView;", "setImgvw", "(Landroid/widget/ImageView;)V", "imgvwLeft", "getImgvwLeft", "setImgvwLeft", "imgvwRight", "getImgvwRight", "setImgvwRight", "imgvwTop", "getImgvwTop", "setImgvwTop", "imgvwTopPlaceholder", "getImgvwTopPlaceholder", "imgvwTopWrapper", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getImgvwTopWrapper", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setImgvwTopWrapper", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "playButtonVw", "getPlayButtonVw", "setPlayButtonVw", "txvwMiniText", "getTxvwMiniText", "setTxvwMiniText", "txvwSubtitle", "getTxvwSubtitle", "setTxvwSubtitle", "txvwTitle", "getTxvwTitle", "setTxvwTitle", "bind", "", "cardViewItem", "clearLottieAnimationOnViewRecycled", "onViewAttached", "setAccessibleModuleButton", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "subtitle", "setBadgeText", "count", "", "badgeTitle", "shouldAnimateBadge", "", "setCTAs", "actionPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionSecondary", "actionModule", "view", "setImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "context", "Landroid/content/Context;", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "setMiniText", "miniText", "setSubtitle", "setTitle", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TemplateViewHolderShowcase<T extends ShowcaseCardItem> extends ViewHolder<CardViewItem<T>> {
    private static boolean shouldAnimateVPWBadgeOut = true;
    private final ActionHandler actionHandler;
    private ActionsView actionsView;
    private TextView badgeCountVw;
    private TextView badgeTitleVw;
    private LinearLayout badgeView;
    private ImageView imgvw;
    private ImageView imgvwLeft;
    private ImageView imgvwRight;
    private ImageView imgvwTop;
    private final TextView imgvwTopPlaceholder;
    private ConstraintLayout imgvwTopWrapper;
    private ImageView playButtonVw;
    private TextView txvwMiniText;
    private TextView txvwSubtitle;
    private TextView txvwTitle;

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageOrientation.values().length];
            try {
                iArr[ImageOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageOrientation.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcase(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        TextView textView = (TextView) view.findViewById(R.id.tmp_txvw_title);
        this.txvwTitle = textView == null ? null : textView;
        TextView textView2 = (TextView) view.findViewById(R.id.tmp_txvw_subtitle);
        this.txvwSubtitle = textView2 == null ? null : textView2;
        TextView textView3 = (TextView) view.findViewById(R.id.tmp_txvw_minitext);
        this.txvwMiniText = textView3 == null ? null : textView3;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.tmpshowcase_imgvw_top_wrapper);
        this.imgvwTopWrapper = constraintLayoutFindViewById == null ? null : constraintLayoutFindViewById;
        TextView textView4 = (TextView) view.findViewById(R.id.tmpshowcase_imgvw_top_placeholder);
        this.imgvwTopPlaceholder = textView4 == null ? null : textView4;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.tmpshowcase_imgvw_top);
        this.imgvwTop = lottieAnimationViewFindViewById != null ? (ImageView) lottieAnimationViewFindViewById : null;
        LottieAnimationView lottieAnimationViewFindViewById2 = view.findViewById(R.id.tmpshowcase_imgvw_right);
        this.imgvwRight = lottieAnimationViewFindViewById2 != null ? (ImageView) lottieAnimationViewFindViewById2 : null;
        LottieAnimationView lottieAnimationViewFindViewById3 = view.findViewById(R.id.tmpshowcase_imgvw_left);
        this.imgvwLeft = lottieAnimationViewFindViewById3 != null ? (ImageView) lottieAnimationViewFindViewById3 : null;
        ActionsView actionsView = (ActionsView) view.findViewById(R.id.tmpshowcase_vw_actions);
        this.actionsView = actionsView == null ? null : actionsView;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tmp_txvw_badge_view);
        this.badgeView = linearLayout == null ? null : linearLayout;
        TextView textView5 = (TextView) view.findViewById(R.id.tmp_txvw_badge_number);
        this.badgeCountVw = textView5 == null ? null : textView5;
        TextView textView6 = (TextView) view.findViewById(R.id.tmp_txvw_badge_text);
        this.badgeTitleVw = textView6 == null ? null : textView6;
        ImageView imageView = (ImageView) view.findViewById(R.id.tmpshowcase_imgvw_play_button);
        this.playButtonVw = imageView != null ? imageView : null;
    }

    public final TextView getTxvwTitle() {
        return this.txvwTitle;
    }

    public final void setTxvwTitle(TextView textView) {
        this.txvwTitle = textView;
    }

    public final TextView getTxvwSubtitle() {
        return this.txvwSubtitle;
    }

    public final void setTxvwSubtitle(TextView textView) {
        this.txvwSubtitle = textView;
    }

    public final TextView getTxvwMiniText() {
        return this.txvwMiniText;
    }

    public final void setTxvwMiniText(TextView textView) {
        this.txvwMiniText = textView;
    }

    public final ConstraintLayout getImgvwTopWrapper() {
        return this.imgvwTopWrapper;
    }

    public final void setImgvwTopWrapper(ConstraintLayout constraintLayout) {
        this.imgvwTopWrapper = constraintLayout;
    }

    public final TextView getImgvwTopPlaceholder() {
        return this.imgvwTopPlaceholder;
    }

    public final ImageView getImgvwTop() {
        return this.imgvwTop;
    }

    public final void setImgvwTop(ImageView imageView) {
        this.imgvwTop = imageView;
    }

    public final ImageView getImgvwRight() {
        return this.imgvwRight;
    }

    public final void setImgvwRight(ImageView imageView) {
        this.imgvwRight = imageView;
    }

    public final ImageView getImgvwLeft() {
        return this.imgvwLeft;
    }

    public final void setImgvwLeft(ImageView imageView) {
        this.imgvwLeft = imageView;
    }

    public final ActionsView getActionsView() {
        return this.actionsView;
    }

    public final void setActionsView(ActionsView actionsView) {
        this.actionsView = actionsView;
    }

    public final LinearLayout getBadgeView() {
        return this.badgeView;
    }

    public final void setBadgeView(LinearLayout linearLayout) {
        this.badgeView = linearLayout;
    }

    public final TextView getBadgeCountVw() {
        return this.badgeCountVw;
    }

    public final void setBadgeCountVw(TextView textView) {
        this.badgeCountVw = textView;
    }

    public final TextView getBadgeTitleVw() {
        return this.badgeTitleVw;
    }

    public final void setBadgeTitleVw(TextView textView) {
        this.badgeTitleVw = textView;
    }

    public final ImageView getPlayButtonVw() {
        return this.playButtonVw;
    }

    public final void setPlayButtonVw(ImageView imageView) {
        this.playButtonVw = imageView;
    }

    public final ImageView getImgvw() {
        return this.imgvw;
    }

    public final void setImgvw(ImageView imageView) {
        this.imgvw = imageView;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        LottieAnimationView lottieAnimationView = this.imgvw;
        playAnimation(cardViewItem, lottieAnimationView instanceof LottieAnimationView ? lottieAnimationView : null);
    }

    public void setTitle(Text title) {
        TextView textView;
        TextView textView2 = this.txvwTitle;
        if (textView2 != null) {
            textView2.setVisibility(title != null ? 0 : 8);
        }
        if (title != null) {
            TextView textView3 = this.txvwTitle;
            if (textView3 != null) {
                textView3.setText(title.getText());
            }
            TextView textView4 = this.txvwTitle;
            if (textView4 != null) {
                textView4.setContentDescription(title.getAccessibilityText());
            }
            String textColorHex = title.getTextColorHex();
            if (textColorHex == null || (textView = this.txvwTitle) == null) {
                return;
            }
            textView.setTextColor(ColorUtil.parseColor$default(ColorUtil.INSTANCE, textColorHex, 0, 2, null));
        }
    }

    public void setBadgeText(String count, String badgeTitle, boolean shouldAnimateBadge) {
        String str;
        String str2 = count;
        if (str2 == null || str2.length() == 0 || (str = badgeTitle) == null || str.length() == 0) {
            LinearLayout linearLayout = this.badgeView;
            if (linearLayout != null) {
                if (shouldAnimateVPWBadgeOut) {
                    linearLayout.startAnimation(AnimationUtils.loadAnimation(linearLayout.getContext(), R.anim.slide_up));
                    shouldAnimateVPWBadgeOut = false;
                }
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.badgeView;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
            if (shouldAnimateBadge) {
                linearLayout2.startAnimation(AnimationUtils.loadAnimation(linearLayout2.getContext(), R.anim.slide_down));
            }
        }
        LinearLayout linearLayout3 = this.badgeView;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        TextView textView = this.badgeCountVw;
        if (textView != null) {
            textView.setText(str2);
        }
        TextView textView2 = this.badgeTitleVw;
        if (textView2 != null) {
            textView2.setText(str);
        }
        LinearLayout linearLayout4 = this.badgeView;
        if (linearLayout4 == null) {
            return;
        }
        linearLayout4.setContentDescription(count + ' ' + badgeTitle);
    }

    public void setSubtitle(Text subtitle) {
        TextView textView;
        if (subtitle != null) {
            TextView textView2 = this.txvwSubtitle;
            if (textView2 != null) {
                textView2.setText(subtitle.getText());
            }
            TextView textView3 = this.txvwSubtitle;
            if (textView3 != null) {
                textView3.setContentDescription(subtitle.getAccessibilityText());
            }
            String textColorHex = subtitle.getTextColorHex();
            if (textColorHex != null && (textView = this.txvwSubtitle) != null) {
                textView.setTextColor(ColorUtil.parseColor$default(ColorUtil.INSTANCE, textColorHex, 0, 2, null));
            }
        }
        TextView textView4 = this.txvwSubtitle;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(subtitle != null ? 0 : 8);
    }

    public void setMiniText(Text miniText) {
        TextView textView = this.txvwMiniText;
        if (textView != null) {
            textView.setVisibility(miniText != null ? 0 : 8);
            if (miniText == null) {
                return;
            }
            textView.setText(miniText.getText());
            textView.setContentDescription(miniText.getAccessibilityText());
        }
    }

    public void setImage(ImageDefinition imageDefinition, Context context, ImageOrientation imageOrientation) {
        ImageView imageView;
        Context context2;
        FontDrawable fontDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        View view = this.imgvwTopWrapper;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.imgvwTopPlaceholder;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView2 = this.imgvwTop;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = this.imgvwRight;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        ImageView imageView4 = this.imgvwLeft;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[imageOrientation.ordinal()];
        if (i == 1) {
            imageView = this.imgvwLeft;
        } else if (i == 2) {
            imageView = this.imgvwRight;
        } else {
            View view2 = this.imgvwTopWrapper;
            if (view2 != null) {
                view2.setVisibility(0);
                view2.setClipToOutline(true);
            }
            imageView = this.imgvwTop;
        }
        this.imgvw = imageView;
        if (imageDefinition == null || imageView == null) {
            return;
        }
        imageView.setClipToOutline(true);
        imageView.setVisibility(0);
        imageView.setContentDescription(imageDefinition.getAccessibilityText());
        String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
        if (placeHolderPeptasia != null) {
            Integer placeHolderPeptasiaColor = imageDefinition.getPlaceHolderPeptasiaColor();
            context2 = context;
            fontDrawable = new FontDrawable(context2, 0, placeHolderPeptasia, 30.0f, Integer.valueOf(placeHolderPeptasiaColor != null ? placeHolderPeptasiaColor.intValue() : R.color.disney_blue), 2, (DefaultConstructorMarker) null);
        } else {
            context2 = context;
            fontDrawable = null;
        }
        Intrinsics.checkNotNull(imageView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ImageUtils.loadImage$default(context2, (LottieAnimationView) imageView, imageDefinition, Integer.valueOf(R.drawable.card_placeholder), (Drawable) fontDrawable, (ImageCallback) null, false, 96, (Object) null);
    }

    public void setCTAs(CTA actionPrimary, CTA actionSecondary, final CTA actionModule, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ActionsView actionsView = this.actionsView;
        if (actionsView != null) {
            actionsView.checkSetCtaColors(actionPrimary, actionSecondary);
        }
        ActionsView actionsView2 = this.actionsView;
        if (actionsView2 != null) {
            actionsView2.setActions(actionPrimary, actionSecondary, this.actionHandler, CommonExtensionsKt.isDeeplinkSame(actionPrimary, actionModule), CommonExtensionsKt.isDeeplinkSame(actionSecondary, actionModule));
        }
        view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase.setCTAs.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                CTA cta = actionModule;
                if (cta != null) {
                    ((TemplateViewHolderShowcase) this).actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
                }
            }
        });
    }

    public void setAccessibleModuleButton(Text moduleName, Text title, Text subtitle) {
        String text;
        String text2;
        String accessibilityText;
        String[] strArr = new String[3];
        String text3 = null;
        if (moduleName == null || (text = moduleName.getAccessibilityText()) == null) {
            text = moduleName != null ? moduleName.getText() : null;
        }
        strArr[0] = text;
        if (title == null || (text2 = title.getAccessibilityText()) == null) {
            text2 = title != null ? title.getText() : null;
        }
        strArr[1] = text2;
        if (subtitle != null && (accessibilityText = subtitle.getAccessibilityText()) != null) {
            text3 = accessibilityText;
        } else if (subtitle != null) {
            text3 = subtitle.getText();
        }
        strArr[2] = text3;
        List listListOfNotNull = CollectionsKt.listOfNotNull(strArr);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        view.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R.string.accessibility_dashboard_button, CollectionsKt.joinToString$default(listListOfNotNull, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<T> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        ShowcaseCardItem showcaseCardItem = (ShowcaseCardItem) cardViewItem.getCardItem();
        setTitle(showcaseCardItem.getTitle());
        setSubtitle(showcaseCardItem.getSubtitle());
        setMiniText(showcaseCardItem.getMinitext());
        ImageDefinition imageDefinition = showcaseCardItem.getImageDefinition();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        setImage(imageDefinition, context, showcaseCardItem.getImageOrientation());
        CTA primaryCta = showcaseCardItem.getPrimaryCta();
        CTA secondaryCta = showcaseCardItem.getSecondaryCta();
        CTA moduleCta = showcaseCardItem.getModuleCta();
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        setCTAs(primaryCta, secondaryCta, moduleCta, view2);
        setAccessibleModuleButton(showcaseCardItem.getModuleName(), showcaseCardItem.getTitle(), showcaseCardItem.getSubtitle());
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        LottieAnimationView lottieAnimationView = this.imgvw;
        if (lottieAnimationView == null || !(lottieAnimationView instanceof LottieAnimationView)) {
            return;
        }
        Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        clearLottieAnimationOnViewRecycled(lottieAnimationView);
    }
}
