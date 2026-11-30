package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ShowcaseCardItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 d*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003:\u0001dB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010C\u001a\u00020D2\n\u0010E\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J\u0012\u0010F\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J$\u0010I\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010M\u001a\u00020NH\u0016J\u0012\u0010O\u001a\u00020D2\b\u0010P\u001a\u0004\u0018\u00010HH\u0016J\u0012\u0010Q\u001a\u00020D2\b\u0010R\u001a\u0004\u0018\u00010HH\u0016J\"\u0010S\u001a\u00020D2\b\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J.\u0010Z\u001a\u00020D2\b\u0010[\u001a\u0004\u0018\u00010\\2\b\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010^\u001a\u0004\u0018\u00010\\2\u0006\u0010_\u001a\u00020\u0006H\u0016J&\u0010`\u001a\u00020D2\b\u0010a\u001a\u0004\u0018\u00010H2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010P\u001a\u0004\u0018\u00010HH\u0016J\u0016\u0010b\u001a\u00020D2\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\b\u0010c\u001a\u00020DH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u00107\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u000e\"\u0004\b9\u0010\u0010R\u001c\u0010:\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000e\"\u0004\b<\u0010\u0010R\u001c\u0010=\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$R\u001c\u0010@\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010$¨\u0006e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "T", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "txvwTitle", "Landroid/widget/TextView;", "getTxvwTitle", "()Landroid/widget/TextView;", "setTxvwTitle", "(Landroid/widget/TextView;)V", "txvwSubtitle", "getTxvwSubtitle", "setTxvwSubtitle", "txvwMiniText", "getTxvwMiniText", "setTxvwMiniText", "imgvwTopWrapper", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getImgvwTopWrapper", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setImgvwTopWrapper", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "imgvwTopPlaceholder", "getImgvwTopPlaceholder", "imgvwTop", "Landroid/widget/ImageView;", "getImgvwTop", "()Landroid/widget/ImageView;", "setImgvwTop", "(Landroid/widget/ImageView;)V", "imgvwRight", "getImgvwRight", "setImgvwRight", "imgvwLeft", "getImgvwLeft", "setImgvwLeft", "actionsView", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "getActionsView", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "setActionsView", "(Lcom/disney/wdpro/support/dashboard/ActionsView;)V", "badgeView", "Landroid/widget/LinearLayout;", "getBadgeView", "()Landroid/widget/LinearLayout;", "setBadgeView", "(Landroid/widget/LinearLayout;)V", "badgeCountVw", "getBadgeCountVw", "setBadgeCountVw", "badgeTitleVw", "getBadgeTitleVw", "setBadgeTitleVw", "playButtonVw", "getPlayButtonVw", "setPlayButtonVw", "imgvw", "getImgvw", "setImgvw", "onViewAttached", "", "cardViewItem", "setTitle", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "setBadgeText", "count", "", "badgeTitle", "shouldAnimateBadge", "", "setSubtitle", "subtitle", "setMiniText", "miniText", "setImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "context", "Landroid/content/Context;", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "setCTAs", "actionPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionSecondary", "actionModule", "view", "setAccessibleModuleButton", "moduleName", "bind", "clearLottieAnimationOnViewRecycled", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n257#2,2:2121\n257#2,2:2124\n257#2,2:2126\n299#2,2:2128\n299#2,2:2130\n299#2,2:2132\n299#2,2:2134\n299#2,2:2136\n257#2,2:2138\n257#2,2:2140\n1#3:2123\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase\n*L\n595#1:2121,2\n636#1:2124,2\n641#1:2126,2\n651#1:2128,2\n652#1:2130,2\n653#1:2132,2\n654#1:2134,2\n655#1:2136,2\n665#1:2138,2\n675#1:2140,2\n*E\n"})
public class TemplateViewHolderShowcase<T extends ShowcaseCardItem> extends ViewHolder<CardViewItem<T>> {

    @NotNull
    private final ActionHandler actionHandler;

    @Nullable
    private ActionsView actionsView;

    @Nullable
    private TextView badgeCountVw;

    @Nullable
    private TextView badgeTitleVw;

    @Nullable
    private LinearLayout badgeView;

    @Nullable
    private ImageView imgvw;

    @Nullable
    private ImageView imgvwLeft;

    @Nullable
    private ImageView imgvwRight;

    @Nullable
    private ImageView imgvwTop;

    @Nullable
    private final TextView imgvwTopPlaceholder;

    @Nullable
    private ConstraintLayout imgvwTopWrapper;

    @Nullable
    private ImageView playButtonVw;

    @Nullable
    private TextView txvwMiniText;

    @Nullable
    private TextView txvwSubtitle;

    @Nullable
    private TextView txvwTitle;
    public static final int $stable = 8;
    private static boolean shouldAnimateVPWBadgeOut = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
    public TemplateViewHolderShowcase(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        TextView textView = (TextView) view.findViewById(h70.g.tmp_txvw_title);
        this.txvwTitle = textView == null ? null : textView;
        TextView textView2 = (TextView) view.findViewById(h70.g.tmp_txvw_subtitle);
        this.txvwSubtitle = textView2 == null ? null : textView2;
        TextView textView3 = (TextView) view.findViewById(h70.g.tmp_txvw_minitext);
        this.txvwMiniText = textView3 == null ? null : textView3;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.tmpshowcase_imgvw_top_wrapper);
        this.imgvwTopWrapper = constraintLayoutFindViewById == null ? null : constraintLayoutFindViewById;
        TextView textView4 = (TextView) view.findViewById(h70.g.tmpshowcase_imgvw_top_placeholder);
        this.imgvwTopPlaceholder = textView4 == null ? null : textView4;
        ImageView imageView = (ImageView) view.findViewById(h70.g.tmpshowcase_imgvw_top);
        this.imgvwTop = imageView == null ? null : imageView;
        ImageView imageView2 = (ImageView) view.findViewById(h70.g.tmpshowcase_imgvw_right);
        this.imgvwRight = imageView2 == null ? null : imageView2;
        ImageView imageView3 = (ImageView) view.findViewById(h70.g.tmpshowcase_imgvw_left);
        this.imgvwLeft = imageView3 == null ? null : imageView3;
        ActionsView actionsView = (ActionsView) view.findViewById(h70.g.tmpshowcase_vw_actions);
        this.actionsView = actionsView == null ? null : actionsView;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(h70.g.tmp_txvw_badge_view);
        this.badgeView = linearLayout == null ? null : linearLayout;
        TextView textView5 = (TextView) view.findViewById(h70.g.tmp_txvw_badge_number);
        this.badgeCountVw = textView5 == null ? null : textView5;
        TextView textView6 = (TextView) view.findViewById(h70.g.tmp_txvw_badge_text);
        this.badgeTitleVw = textView6 == null ? null : textView6;
        ImageView imageView4 = (ImageView) view.findViewById(h70.g.tmpshowcase_imgvw_play_button);
        this.playButtonVw = imageView4 != null ? imageView4 : null;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<T> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        ShowcaseCardItem showcaseCardItem = (ShowcaseCardItem) cardViewItem.getCardItem();
        setTitle(showcaseCardItem.getTitle());
        setSubtitle(showcaseCardItem.getSubtitle());
        setMiniText(showcaseCardItem.getMinitext());
        ImageDefinition imageDefinition = showcaseCardItem.getImageDefinition();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setImage(imageDefinition, context, showcaseCardItem.getImageOrientation());
        CTA primaryCta = showcaseCardItem.getPrimaryCta();
        CTA secondaryCta = showcaseCardItem.getSecondaryCta();
        CTA moduleCta = showcaseCardItem.getModuleCta();
        View view2 = ((RecyclerView.g0) this).itemView;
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

    @Nullable
    public final ActionsView getActionsView() {
        return this.actionsView;
    }

    @Nullable
    public final TextView getBadgeCountVw() {
        return this.badgeCountVw;
    }

    @Nullable
    public final TextView getBadgeTitleVw() {
        return this.badgeTitleVw;
    }

    @Nullable
    public final LinearLayout getBadgeView() {
        return this.badgeView;
    }

    @Nullable
    public final ImageView getImgvw() {
        return this.imgvw;
    }

    @Nullable
    public final ImageView getImgvwLeft() {
        return this.imgvwLeft;
    }

    @Nullable
    public final ImageView getImgvwRight() {
        return this.imgvwRight;
    }

    @Nullable
    public final ImageView getImgvwTop() {
        return this.imgvwTop;
    }

    @Nullable
    public final TextView getImgvwTopPlaceholder() {
        return this.imgvwTopPlaceholder;
    }

    @Nullable
    public final ConstraintLayout getImgvwTopWrapper() {
        return this.imgvwTopWrapper;
    }

    @Nullable
    public final ImageView getPlayButtonVw() {
        return this.playButtonVw;
    }

    @Nullable
    public final TextView getTxvwMiniText() {
        return this.txvwMiniText;
    }

    @Nullable
    public final TextView getTxvwSubtitle() {
        return this.txvwSubtitle;
    }

    @Nullable
    public final TextView getTxvwTitle() {
        return this.txvwTitle;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(@NotNull CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        LottieAnimationView lottieAnimationView = this.imgvw;
        playAnimation(cardViewItem, lottieAnimationView instanceof LottieAnimationView ? lottieAnimationView : null);
    }

    public void setAccessibleModuleButton(@Nullable Text moduleName, @Nullable Text title, @Nullable Text subtitle) {
        String text;
        String text2;
        String accessibilityText;
        String text3 = null;
        if (moduleName == null || (text = moduleName.getAccessibilityText()) == null) {
            text = moduleName != null ? moduleName.getText() : null;
        }
        if (title == null || (text2 = title.getAccessibilityText()) == null) {
            text2 = title != null ? title.getText() : null;
        }
        if (subtitle != null && (accessibilityText = subtitle.getAccessibilityText()) != null) {
            text3 = accessibilityText;
        } else if (subtitle != null) {
            text3 = subtitle.getText();
        }
        List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{text, text2, text3});
        View view = ((RecyclerView.g0) this).itemView;
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        String string = view.getContext().getString(h70.l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        view.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{CollectionsKt.joinToString$default(listListOfNotNull, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)}));
    }

    public final void setActionsView(@Nullable ActionsView actionsView) {
        this.actionsView = actionsView;
    }

    public final void setBadgeCountVw(@Nullable TextView textView) {
        this.badgeCountVw = textView;
    }

    public void setBadgeText(@Nullable String count, @Nullable String badgeTitle, boolean shouldAnimateBadge) {
        if (count == null || count.length() == 0 || badgeTitle == null || badgeTitle.length() == 0) {
            LinearLayout linearLayout = this.badgeView;
            if (linearLayout != null) {
                if (shouldAnimateVPWBadgeOut) {
                    linearLayout.startAnimation(AnimationUtils.loadAnimation(linearLayout.getContext(), h70.a.slide_up));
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
                linearLayout2.startAnimation(AnimationUtils.loadAnimation(linearLayout2.getContext(), h70.a.slide_down));
            }
        }
        LinearLayout linearLayout3 = this.badgeView;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        TextView textView = this.badgeCountVw;
        if (textView != null) {
            textView.setText(count);
        }
        TextView textView2 = this.badgeTitleVw;
        if (textView2 != null) {
            textView2.setText(badgeTitle);
        }
        LinearLayout linearLayout4 = this.badgeView;
        if (linearLayout4 != null) {
            linearLayout4.setContentDescription(count + SpecialEventCommerceConstants.WHITESPACE + badgeTitle);
        }
    }

    public final void setBadgeTitleVw(@Nullable TextView textView) {
        this.badgeTitleVw = textView;
    }

    public final void setBadgeView(@Nullable LinearLayout linearLayout) {
        this.badgeView = linearLayout;
    }

    public void setCTAs(@Nullable CTA actionPrimary, @Nullable CTA actionSecondary, @Nullable final CTA actionModule, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ActionsView actionsView = this.actionsView;
        if (actionsView != null) {
            actionsView.checkSetCtaColors(actionPrimary, actionSecondary);
        }
        ActionsView actionsView2 = this.actionsView;
        if (actionsView2 != null) {
            ActionsView.setActions$default(actionsView2, actionPrimary, actionSecondary, this.actionHandler, false, false, 24, null);
        }
        view.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase.setCTAs.1
            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View v) {
                CTA cta = actionModule;
                if (cta != null) {
                    ((TemplateViewHolderShowcase) this).actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
                }
            }
        });
    }

    public void setImage(@Nullable ImageDefinition imageDefinition, @NotNull Context context, @NotNull ImageOrientation imageOrientation) {
        ImageView imageView;
        Context context2;
        r70.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        ConstraintLayout constraintLayout = this.imgvwTopWrapper;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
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
        } else if (i != 2) {
            ConstraintLayout constraintLayout2 = this.imgvwTopWrapper;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
                constraintLayout2.setClipToOutline(true);
            }
            imageView = this.imgvwTop;
        } else {
            imageView = this.imgvwRight;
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
            aVar = new r70.a(context2, 0, placeHolderPeptasia, 30.0f, Integer.valueOf(placeHolderPeptasiaColor != null ? placeHolderPeptasiaColor.intValue() : h70.c.disney_blue), 2, (DefaultConstructorMarker) null);
        } else {
            context2 = context;
            aVar = null;
        }
        r70.a aVar2 = aVar;
        Intrinsics.checkNotNull(imageView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        r.j(context2, (LottieAnimationView) imageView, imageDefinition, Integer.valueOf(h70.e.card_placeholder), aVar2, null, false, 96, null);
    }

    public final void setImgvw(@Nullable ImageView imageView) {
        this.imgvw = imageView;
    }

    public final void setImgvwLeft(@Nullable ImageView imageView) {
        this.imgvwLeft = imageView;
    }

    public final void setImgvwRight(@Nullable ImageView imageView) {
        this.imgvwRight = imageView;
    }

    public final void setImgvwTop(@Nullable ImageView imageView) {
        this.imgvwTop = imageView;
    }

    public final void setImgvwTopWrapper(@Nullable ConstraintLayout constraintLayout) {
        this.imgvwTopWrapper = constraintLayout;
    }

    public void setMiniText(@Nullable Text miniText) {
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

    public final void setPlayButtonVw(@Nullable ImageView imageView) {
        this.playButtonVw = imageView;
    }

    public void setSubtitle(@Nullable Text subtitle) {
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
                textView.setTextColor(com.disney.wdpro.facility.flex.h.d(com.disney.wdpro.facility.flex.h.INSTANCE, textColorHex, 0, null, 6, null));
            }
        }
        TextView textView4 = this.txvwSubtitle;
        if (textView4 != null) {
            textView4.setVisibility(subtitle != null ? 0 : 8);
        }
    }

    public void setTitle(@Nullable Text title) {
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
            textView.setTextColor(com.disney.wdpro.facility.flex.h.d(com.disney.wdpro.facility.flex.h.INSTANCE, textColorHex, 0, null, 6, null));
        }
    }

    public final void setTxvwMiniText(@Nullable TextView textView) {
        this.txvwMiniText = textView;
    }

    public final void setTxvwSubtitle(@Nullable TextView textView) {
        this.txvwSubtitle = textView;
    }

    public final void setTxvwTitle(@Nullable TextView textView) {
        this.txvwTitle = textView;
    }
}
