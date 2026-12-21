package com.go.disney.disneycruise.athome.adapter.delegate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.DashboardSecondaryCard;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.views.LoadLottieAnimationView;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewAllSecondaryCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/secondarycard/DashboardSecondaryCard;", "model", "Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/athome/dashboard/jounrneytool/listeners/SecondaryCardListener;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;Lcom/go/disney/disneycruise/athome/dashboard/jounrneytool/listeners/SecondaryCardListener;)V", "getModel", "()Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "t", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ViewAllSecondaryCardDelegate implements Delegate<ViewHolder, DashboardSecondaryCard> {
    public static final int $stable = 8;
    private final SecondaryCardListener listener;
    private final CustomCardData model;

    public ViewAllSecondaryCardDelegate(CustomCardData customCardData, SecondaryCardListener secondaryCardListener) {
        Intrinsics.checkNotNullParameter(customCardData, "model");
        Intrinsics.checkNotNullParameter(secondaryCardListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.model = customCardData;
        this.listener = secondaryCardListener;
    }

    public final CustomCardData getModel() {
        return this.model;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.reusable_content_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DashboardSecondaryCard t) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(t, "t");
        holder.bind$dcl_athome_release(t);
    }

    /* JADX INFO: compiled from: ViewAllSecondaryCardDelegate.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b%J\u001c\u0010&\u001a\u00020\"2\n\u0010'\u001a\u00060\u0000R\u00020(2\u0006\u0010#\u001a\u00020$H\u0002J\u001c\u0010)\u001a\u00020\"2\n\u0010'\u001a\u00060\u0000R\u00020(2\u0006\u0010#\u001a\u00020$H\u0002J\u001c\u0010*\u001a\u00020\"2\n\u0010'\u001a\u00060\u0000R\u00020(2\u0006\u0010#\u001a\u00020$H\u0002J$\u0010+\u001a\u00020\"2\n\u0010'\u001a\u00060\u0000R\u00020(2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020-H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;Landroid/view/View;)V", "dashboardCard", "Landroidx/cardview/widget/CardView;", "openCardLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "title", "Landroid/widget/TextView;", "description", "buttonLayout", "Landroid/widget/LinearLayout;", "buttonSecondary", "Landroid/widget/Button;", "buttonPrimary", "acknowledgementCard", "Landroid/widget/RelativeLayout;", "titleAcknowledgement", "subtitleAcknowledgement", "actionAcknowledgement", "descAcknowledgement", "waitlistIcon", "Landroid/widget/ImageView;", "acknowledgementIcon", "acknowledgementLottie", "Lcom/go/disney/disneycruise/athome/views/LoadLottieAnimationView;", "isLottieEnded", "", "runningAnimator", "Landroid/animation/Animator;", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/secondarycard/DashboardSecondaryCard;", "bind$dcl_athome_release", "setOpenAcknowledgementState", "holder", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;", "showAcknowledgedAnimation", "setAcknowledgedCardOnAnimEnd", "negativeButtonClickListener", "actionText", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nViewAllSecondaryCardDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAllSecondaryCardDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final RelativeLayout acknowledgementCard;
        private final TextView acknowledgementIcon;
        private LoadLottieAnimationView acknowledgementLottie;
        private final TextView actionAcknowledgement;
        private final LinearLayout buttonLayout;
        private final Button buttonPrimary;
        private final Button buttonSecondary;
        private final CardView dashboardCard;
        private final TextView descAcknowledgement;
        private final TextView description;
        private boolean isLottieEnded;
        private final ConstraintLayout openCardLayout;
        private Animator runningAnimator;
        private final TextView subtitleAcknowledgement;
        final /* synthetic */ ViewAllSecondaryCardDelegate this$0;
        private final TextView title;
        private final TextView titleAcknowledgement;
        private final ImageView waitlistIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = viewAllSecondaryCardDelegate;
            CardView cardViewFindViewById = view.findViewById(R.id.card_view);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.dashboardCard = cardViewFindViewById;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.content_view);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.openCardLayout = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.description = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.button_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.buttonLayout = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.btn_secondary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.buttonSecondary = (Button) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.btn_primary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.buttonPrimary = (Button) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.secondary_card_acknowledged);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.acknowledgementCard = (RelativeLayout) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.title_acknowledgement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.titleAcknowledgement = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.subtitle_acknowledgement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.subtitleAcknowledgement = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.action_text_secondary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.actionAcknowledgement = (TextView) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R.id.tv_ack_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.descAcknowledgement = (TextView) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R.id.secondary_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.waitlistIcon = (ImageView) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R.id.acknowledged_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.acknowledgementIcon = (TextView) viewFindViewById12;
            this.isLottieEnded = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence bind$lambda$1(TextItemModel textItemModel) {
            Intrinsics.checkNotNullParameter(textItemModel, "it");
            String text = textItemModel.getText();
            return text == null ? "" : text;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence bind$lambda$2(TextItemModel textItemModel) {
            Intrinsics.checkNotNullParameter(textItemModel, "it");
            String text = textItemModel.getText();
            return text == null ? "" : text;
        }

        public final void bind$dcl_athome_release(final DashboardSecondaryCard item) {
            String string;
            String string2;
            Map<String, AssemblyButtonModel> buttons;
            int iIntValue;
            String label;
            int iIntValue2;
            String label2;
            String label3;
            String label4;
            int iIntValue3;
            String label5;
            int iIntValue4;
            String label6;
            ContentModel contentAccessibility;
            List<TextItemModel> descriptions;
            ContentModel contentAccessibility2;
            ContentModel content;
            List<TextItemModel> descriptions2;
            ContentModel content2;
            Integer num = 0;
            Intrinsics.checkNotNullParameter(item, "item");
            final CardRules cardRules = item.getCardRules();
            ContentCardDetail dashboardCardDetails = cardRules.getDashboardCardDetails();
            Animator animator = this.runningAnimator;
            String strJoinToString$default = null;
            this.runningAnimator = null;
            if (animator != null) {
                animator.cancel();
            }
            LottieAnimationView lottieAnimationView = this.acknowledgementLottie;
            this.acknowledgementLottie = null;
            if (lottieAnimationView != null) {
                this.dashboardCard.removeView(lottieAnimationView);
            }
            this.isLottieEnded = true;
            this.buttonSecondary.setEnabled(true);
            this.buttonPrimary.setEnabled(true);
            int iIntValue5 = 8;
            this.acknowledgementCard.setVisibility(8);
            this.acknowledgementCard.setAlpha(0.0f);
            this.openCardLayout.setVisibility(0);
            this.openCardLayout.setAlpha(1.0f);
            ViewGroup.LayoutParams layoutParams = this.dashboardCard.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
                this.dashboardCard.setLayoutParams(layoutParams);
            }
            if (!cardRules.isClosed() && item.getAcknowledgementInProgress()) {
                this.openCardLayout.setVisibility(8);
                this.acknowledgementCard.setVisibility(0);
                this.acknowledgementCard.setAlpha(1.0f);
                setOpenAcknowledgementState(this, item);
                return;
            }
            if (cardRules.isClosed()) {
                this.openCardLayout.setVisibility(8);
                this.acknowledgementCard.setVisibility(0);
                this.acknowledgementCard.setAlpha(1.0f);
                setOpenAcknowledgementState(this, item);
                return;
            }
            TextView textView = this.title;
            if (dashboardCardDetails == null || (content2 = dashboardCardDetails.getContent()) == null || (string = content2.getTitle()) == null) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(cardRules.getTitleStatus());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            TextView textView2 = this.description;
            if (dashboardCardDetails == null || (content = dashboardCardDetails.getContent()) == null || (descriptions2 = content.getDescriptions()) == null || (string2 = CollectionsKt.joinToString$default(descriptions2, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$1((TextItemModel) obj);
                }
            }, 30, (Object) null)) == null) {
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(cardRules.getDescription());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView2.setText(string2);
            this.title.setContentDescription((dashboardCardDetails == null || (contentAccessibility2 = dashboardCardDetails.getContentAccessibility()) == null) ? null : contentAccessibility2.getTitle());
            TextView textView3 = this.description;
            if (dashboardCardDetails != null && (contentAccessibility = dashboardCardDetails.getContentAccessibility()) != null && (descriptions = contentAccessibility.getDescriptions()) != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(descriptions, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$2((TextItemModel) obj);
                    }
                }, 30, (Object) null);
            }
            textView3.setContentDescription(strJoinToString$default);
            setAcknowledgedCardOnAnimEnd(this, item);
            if (dashboardCardDetails == null || (buttons = dashboardCardDetails.getButtons()) == null) {
                this.buttonLayout.setVisibility(8);
                return;
            }
            final ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate = this.this$0;
            if (item.getCardRules().showOneAction()) {
                if (buttons.containsKey("next")) {
                    Button button = this.buttonSecondary;
                    AssemblyButtonModel assemblyButtonModel = buttons.get("next");
                    if (assemblyButtonModel == null || (label6 = assemblyButtonModel.getLabel()) == null) {
                        iIntValue4 = 8;
                    } else {
                        this.buttonSecondary.setText(label6);
                        iIntValue4 = num.intValue();
                    }
                    button.setVisibility(iIntValue4);
                } else {
                    this.buttonSecondary.setVisibility(8);
                }
                this.buttonPrimary.setVisibility(8);
            } else {
                if (buttons.containsKey("keep")) {
                    Button button2 = this.buttonSecondary;
                    AssemblyButtonModel assemblyButtonModel2 = buttons.get("keep");
                    if (assemblyButtonModel2 == null || (label5 = assemblyButtonModel2.getLabel()) == null) {
                        iIntValue3 = 8;
                    } else {
                        this.buttonSecondary.setText(label5);
                        iIntValue3 = num.intValue();
                    }
                    button2.setVisibility(iIntValue3);
                } else if (buttons.containsKey("next")) {
                    Button button3 = this.buttonSecondary;
                    AssemblyButtonModel assemblyButtonModel3 = buttons.get("next");
                    if (assemblyButtonModel3 == null || (label2 = assemblyButtonModel3.getLabel()) == null) {
                        iIntValue2 = 8;
                    } else {
                        this.buttonSecondary.setText(label2);
                        iIntValue2 = num.intValue();
                    }
                    button3.setVisibility(iIntValue2);
                } else if (buttons.containsKey("notNow")) {
                    Button button4 = this.buttonSecondary;
                    AssemblyButtonModel assemblyButtonModel4 = buttons.get("notNow");
                    if (assemblyButtonModel4 == null || (label = assemblyButtonModel4.getLabel()) == null) {
                        iIntValue = 8;
                    } else {
                        this.buttonSecondary.setText(label);
                        iIntValue = num.intValue();
                    }
                    button4.setVisibility(iIntValue);
                }
                if (buttons.containsKey("change") && cardRules.isDineModifiable()) {
                    Button button5 = this.buttonPrimary;
                    AssemblyButtonModel assemblyButtonModel5 = buttons.get("change");
                    if (assemblyButtonModel5 != null && (label4 = assemblyButtonModel5.getLabel()) != null) {
                        this.buttonPrimary.setText(label4);
                        iIntValue5 = num.intValue();
                    }
                    button5.setVisibility(iIntValue5);
                    this.buttonPrimary.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$12$lambda$8(viewAllSecondaryCardDelegate, item, this, view);
                        }
                    });
                } else if (buttons.containsKey(ProductAction.ACTION_ADD)) {
                    Button button6 = this.buttonPrimary;
                    AssemblyButtonModel assemblyButtonModel6 = buttons.get(ProductAction.ACTION_ADD);
                    if (assemblyButtonModel6 != null && (label3 = assemblyButtonModel6.getLabel()) != null) {
                        this.buttonPrimary.setText(label3);
                        iIntValue5 = num.intValue();
                    }
                    button6.setVisibility(iIntValue5);
                    this.buttonPrimary.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$12$lambda$10(viewAllSecondaryCardDelegate, item, this, view);
                        }
                    });
                } else {
                    this.buttonPrimary.setVisibility(8);
                }
            }
            this.buttonSecondary.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$12$lambda$11(this.f$0, cardRules, item, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$12$lambda$8(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.buttonPrimary.getText().toString(), viewHolder.title.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$12$lambda$10(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.buttonPrimary.getText().toString(), viewHolder.title.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$12$lambda$11(ViewHolder viewHolder, CardRules cardRules, DashboardSecondaryCard dashboardSecondaryCard, View view) {
            viewHolder.buttonSecondary.setEnabled(false);
            viewHolder.buttonPrimary.setEnabled(false);
            CardUtils.insertSelectedCard(((RecyclerView.ViewHolder) viewHolder).itemView.getContext(), cardRules.getConfirmationNo(), dashboardSecondaryCard.getCardType());
            viewHolder.negativeButtonClickListener(viewHolder, dashboardSecondaryCard, viewHolder.buttonSecondary.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence setOpenAcknowledgementState$lambda$24$lambda$15(TextItemModel textItemModel) {
            Intrinsics.checkNotNullParameter(textItemModel, "it");
            String text = textItemModel.getText();
            return text == null ? "" : text;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence setOpenAcknowledgementState$lambda$24$lambda$17(TextItemModel textItemModel) {
            Intrinsics.checkNotNullParameter(textItemModel, "it");
            String text = textItemModel.getText();
            return text == null ? "" : text;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x010b  */
        private final void setOpenAcknowledgementState(ViewHolder holder, DashboardSecondaryCard item) {
            final DashboardSecondaryCard dashboardSecondaryCard;
            AssemblyButtonModel assemblyButtonModel;
            String label;
            int iIntValue;
            String label2;
            String label3;
            String strJoinToString$default;
            Integer num = 0;
            ContentCardDetail acknowledgedCardDetails = item.getCardRules().getAcknowledgedCardDetails();
            if (acknowledgedCardDetails != null) {
                final ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate = this.this$0;
                TextView textView = holder.descAcknowledgement;
                List<TextItemModel> descriptions = acknowledgedCardDetails.getContent().getDescriptions();
                textView.setVisibility((descriptions == null || descriptions.isEmpty()) ? 8 : 0);
                TextView textView2 = holder.titleAcknowledgement;
                String title = acknowledgedCardDetails.getContent().getTitle();
                textView2.setText(title != null ? StringUtils.getSpannableTimeText(title) : null);
                String subtitle = acknowledgedCardDetails.getContent().getSubtitle();
                if (subtitle == null || subtitle.length() == 0) {
                    holder.subtitleAcknowledgement.setVisibility(8);
                } else {
                    holder.subtitleAcknowledgement.setText(subtitle);
                    holder.subtitleAcknowledgement.setVisibility(0);
                    holder.subtitleAcknowledgement.setContentDescription(KotlinExtensionsKt.valueOrDefaultString(acknowledgedCardDetails.getContentAccessibility().getSubtitle(), subtitle));
                }
                holder.titleAcknowledgement.setContentDescription(acknowledgedCardDetails.getContentAccessibility().getTitle());
                TextView textView3 = holder.descAcknowledgement;
                List<TextItemModel> descriptions2 = acknowledgedCardDetails.getContent().getDescriptions();
                textView3.setText((descriptions2 == null || (strJoinToString$default = CollectionsKt.joinToString$default(descriptions2, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$24$lambda$15((TextItemModel) obj);
                    }
                }, 30, (Object) null)) == null) ? null : StringUtils.getSpannableParaSpacing(StringUtils.getSpannableTimeText(strJoinToString$default)));
                TextView textView4 = holder.descAcknowledgement;
                List<TextItemModel> descriptions3 = acknowledgedCardDetails.getContentAccessibility().getDescriptions();
                textView4.setContentDescription(descriptions3 != null ? CollectionsKt.joinToString$default(descriptions3, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$24$lambda$17((TextItemModel) obj);
                    }
                }, 30, (Object) null) : null);
                Map<String, AssemblyButtonModel> buttons = acknowledgedCardDetails.getButtons();
                if (buttons != null && !buttons.isEmpty()) {
                    TextView textView5 = this.actionAcknowledgement;
                    if (buttons.containsKey("edit")) {
                        AssemblyButtonModel assemblyButtonModel2 = buttons.get("edit");
                        if (assemblyButtonModel2 == null || (label3 = assemblyButtonModel2.getLabel()) == null) {
                            iIntValue = 8;
                        } else {
                            this.actionAcknowledgement.setText(label3);
                            iIntValue = num.intValue();
                        }
                    } else if (buttons.containsKey(ProductAction.ACTION_ADD)) {
                        AssemblyButtonModel assemblyButtonModel3 = buttons.get(ProductAction.ACTION_ADD);
                        if (assemblyButtonModel3 == null || (label2 = assemblyButtonModel3.getLabel()) == null) {
                            iIntValue = 8;
                        } else {
                            this.actionAcknowledgement.setText(label2);
                            iIntValue = num.intValue();
                        }
                    } else if (!buttons.containsKey(ProductAction.ACTION_REMOVE) || (assemblyButtonModel = buttons.get(ProductAction.ACTION_REMOVE)) == null || (label = assemblyButtonModel.getLabel()) == null) {
                        iIntValue = 8;
                    } else {
                        this.actionAcknowledgement.setText(label);
                        iIntValue = num.intValue();
                    }
                    textView5.setVisibility(iIntValue);
                    dashboardSecondaryCard = item;
                    this.actionAcknowledgement.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$24$lambda$22$lambda$21(viewAllSecondaryCardDelegate, dashboardSecondaryCard, this, view);
                        }
                    });
                } else {
                    dashboardSecondaryCard = item;
                    this.actionAcknowledgement.setVisibility(8);
                }
            } else {
                dashboardSecondaryCard = item;
                holder.descAcknowledgement.setVisibility(8);
            }
            if (!dashboardSecondaryCard.getCardRules().isDineModifiable() || dashboardSecondaryCard.getCardRules().showOneAction()) {
                this.actionAcknowledgement.setVisibility(8);
            }
            if (dashboardSecondaryCard.getCardRules().isDiningWaitlist() && !dashboardSecondaryCard.getCardRules().showOneAction()) {
                this.waitlistIcon.setVisibility(0);
            } else {
                this.waitlistIcon.setVisibility(8);
            }
            if (dashboardSecondaryCard.getCardRules().isPrepaidGratuityCard()) {
                this.waitlistIcon.setVisibility(8);
                this.acknowledgementIcon.setVisibility(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setOpenAcknowledgementState$lambda$24$lambda$22$lambda$21(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.actionAcknowledgement.getText().toString(), viewHolder.titleAcknowledgement.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showAcknowledgedAnimation(final ViewHolder holder, DashboardSecondaryCard item) {
            holder.acknowledgementCard.setVisibility(0);
            holder.acknowledgementCard.setAlpha(0.5f);
            Object tag = holder.acknowledgementCard.getTag();
            Integer numValueOf = tag instanceof Integer ? (Integer) tag : null;
            if (numValueOf == null || numValueOf.intValue() == 0) {
                numValueOf = Integer.valueOf(Constants.DEFAULT_CARD_HEIGHT);
            }
            ViewGroup.LayoutParams layoutParams = holder.acknowledgementCard.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(holder.dashboardCard.getHeight(), numValueOf.intValue() + (((FrameLayout.LayoutParams) layoutParams).topMargin * 2));
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewAllSecondaryCardDelegate.ViewHolder.showAcknowledgedAnimation$lambda$26(this.f$0, valueAnimator);
                }
            });
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.acknowledgementCard, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat);
            animatorSet.setDuration(350L);
            this.runningAnimator = animatorSet;
            animatorSet.start();
            animatorSet.addListener(new ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2(holder));
            item.setAcknowledge(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showAcknowledgedAnimation$lambda$26(ViewHolder viewHolder, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "animation");
            ViewGroup.LayoutParams layoutParams = viewHolder.dashboardCard.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
            }
            viewHolder.dashboardCard.requestLayout();
        }

        private final void setAcknowledgedCardOnAnimEnd(final ViewHolder holder, DashboardSecondaryCard item) {
            ViewTreeObserver viewTreeObserver = holder.acknowledgementCard.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$setAcknowledgedCardOnAnimEnd$1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        this.$holder.acknowledgementCard.setTag(Integer.valueOf(this.$holder.acknowledgementCard.getHeight()));
                        ViewTreeObserver viewTreeObserver2 = this.$holder.acknowledgementCard.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            viewTreeObserver2.removeOnGlobalLayoutListener(this);
                        }
                    }
                });
            }
            setOpenAcknowledgementState(holder, item);
            if (item.getIsAcknowledge()) {
                holder.openCardLayout.setVisibility(8);
                holder.acknowledgementCard.setAlpha(1.0f);
                holder.acknowledgementCard.setVisibility(0);
            } else {
                holder.acknowledgementCard.setAlpha(0.0f);
                holder.acknowledgementCard.setVisibility(4);
            }
        }

        private final void negativeButtonClickListener(final ViewHolder holder, final DashboardSecondaryCard item, String actionText) {
            this.this$0.listener.onCardAcknowledged(item.getCardType(), actionText);
            item.setAcknowledgementInProgress(true);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.openCardLayout, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(350L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$negativeButtonClickListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.$holder.runningAnimator == null) {
                        return;
                    }
                    this.acknowledgementLottie = new LoadLottieAnimationView(((RecyclerView.ViewHolder) this.$holder).itemView.getContext());
                    this.$holder.dashboardCard.addView(this.acknowledgementLottie);
                    LoadLottieAnimationView loadLottieAnimationView = this.$holder.acknowledgementLottie;
                    if (loadLottieAnimationView != null) {
                        loadLottieAnimationView.playLottie("Acknowledgement_Android.json", true);
                    }
                    LoadLottieAnimationView loadLottieAnimationView2 = this.$holder.acknowledgementLottie;
                    if (loadLottieAnimationView2 != null) {
                        final ViewAllSecondaryCardDelegate.ViewHolder viewHolder = this.$holder;
                        final ViewAllSecondaryCardDelegate.ViewHolder viewHolder2 = this;
                        final DashboardSecondaryCard dashboardSecondaryCard = item;
                        loadLottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$negativeButtonClickListener$1$onAnimationEnd$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                if (viewHolder.acknowledgementLottie == null) {
                                    return;
                                }
                                viewHolder2.showAcknowledgedAnimation(viewHolder, dashboardSecondaryCard);
                                viewHolder.dashboardCard.clearAnimation();
                                viewHolder.isLottieEnded = false;
                                viewHolder.openCardLayout.setVisibility(8);
                                LottieAnimationView lottieAnimationView = viewHolder.acknowledgementLottie;
                                if (lottieAnimationView != null) {
                                    viewHolder.dashboardCard.removeView(lottieAnimationView);
                                }
                                viewHolder.acknowledgementLottie = null;
                            }
                        });
                    }
                }
            });
            this.runningAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
        }
    }
}
