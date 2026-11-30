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
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.DashboardSecondaryCard;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.views.LoadLottieAnimationView;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobile.MMEConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ViewAllSecondaryCardDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/secondarycard/DashboardSecondaryCard;", MMEConstants.ML_MODEL, "Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/athome/dashboard/jounrneytool/listeners/SecondaryCardListener;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;Lcom/go/disney/disneycruise/athome/dashboard/jounrneytool/listeners/SecondaryCardListener;)V", "getModel", "()Lcom/go/disney/disneycruise/athome/model/secondarycard/CustomCardData;", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "t", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewAllSecondaryCardDelegate implements Delegate<ViewHolder, DashboardSecondaryCard> {
    public static final int $stable = 8;
    private final SecondaryCardListener listener;
    private final CustomCardData model;

    public ViewAllSecondaryCardDelegate(CustomCardData model, SecondaryCardListener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.model = model;
        this.listener = listener;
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
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#J\u001c\u0010$\u001a\u00020 2\n\u0010%\u001a\u00060\u0000R\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010'\u001a\u00020 2\n\u0010%\u001a\u00060\u0000R\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010(\u001a\u00020 2\n\u0010%\u001a\u00060\u0000R\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J$\u0010)\u001a\u00020 2\n\u0010%\u001a\u00060\u0000R\u00020&2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;Landroid/view/View;)V", "dashboardCard", "Landroidx/cardview/widget/CardView;", "openCardLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "title", "Landroid/widget/TextView;", "description", "buttonLayout", "Landroid/widget/LinearLayout;", "buttonSecondary", "Landroid/widget/Button;", "buttonPrimary", "acknowledgementCard", "Landroid/widget/RelativeLayout;", "titleAcknowledgement", "subtitleAcknowledgement", "actionAcknowledgement", "descAcknowledgement", "waitlistIcon", "Landroid/widget/ImageView;", "acknowledgementIcon", "acknowledgementLottie", "Lcom/go/disney/disneycruise/athome/views/LoadLottieAnimationView;", "isLottieEnded", "", Bind.ELEMENT, "", "item", "Lcom/go/disney/disneycruise/athome/model/secondarycard/DashboardSecondaryCard;", "bind$dcl_athome_release", "setOpenAcknowledgementState", "holder", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate;", "showAcknowledgedAnimation", "setAcknowledgedCardOnAnimEnd", "negativeButtonClickListener", "actionText", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAllSecondaryCardDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAllSecondaryCardDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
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
        private final TextView subtitleAcknowledgement;
        final /* synthetic */ ViewAllSecondaryCardDelegate this$0;
        private final TextView title;
        private final TextView titleAcknowledgement;
        private final ImageView waitlistIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = viewAllSecondaryCardDelegate;
            View viewFindViewById = itemView.findViewById(R.id.card_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.dashboardCard = (CardView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.content_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.openCardLayout = (ConstraintLayout) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.title = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tv_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.description = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.button_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.buttonLayout = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.btn_secondary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.buttonSecondary = (Button) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R.id.btn_primary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.buttonPrimary = (Button) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R.id.secondary_card_acknowledged);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.acknowledgementCard = (RelativeLayout) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R.id.title_acknowledgement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.titleAcknowledgement = (TextView) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(R.id.subtitle_acknowledgement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.subtitleAcknowledgement = (TextView) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R.id.action_text_secondary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.actionAcknowledgement = (TextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(R.id.tv_ack_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.descAcknowledgement = (TextView) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(R.id.secondary_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.waitlistIcon = (ImageView) viewFindViewById13;
            View viewFindViewById14 = itemView.findViewById(R.id.acknowledged_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.acknowledgementIcon = (TextView) viewFindViewById14;
            this.isLottieEnded = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence bind$lambda$0(TextItemModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String text = it.getText();
            return text == null ? "" : text;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence bind$lambda$1(TextItemModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String text = it.getText();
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
            int iIntValue5 = 8;
            if (cardRules.isClosed()) {
                this.openCardLayout.setVisibility(8);
                this.acknowledgementCard.setVisibility(0);
                this.acknowledgementCard.setAlpha(1.0f);
                setOpenAcknowledgementState(this, item);
                return;
            }
            TextView textView = this.title;
            if (dashboardCardDetails == null || (content2 = dashboardCardDetails.getContent()) == null || (string = content2.getTitle()) == null) {
                string = this.itemView.getContext().getString(cardRules.getTitleStatus());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            TextView textView2 = this.description;
            if (dashboardCardDetails == null || (content = dashboardCardDetails.getContent()) == null || (descriptions2 = content.getDescriptions()) == null || (string2 = CollectionsKt.joinToString$default(descriptions2, "\n\n", null, null, 0, null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$0((TextItemModel) obj);
                }
            }, 30, null)) == null) {
                string2 = this.itemView.getContext().getString(cardRules.getDescription());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView2.setText(string2);
            String strJoinToString$default = null;
            this.title.setContentDescription((dashboardCardDetails == null || (contentAccessibility2 = dashboardCardDetails.getContentAccessibility()) == null) ? null : contentAccessibility2.getTitle());
            TextView textView3 = this.description;
            if (dashboardCardDetails != null && (contentAccessibility = dashboardCardDetails.getContentAccessibility()) != null && (descriptions = contentAccessibility.getDescriptions()) != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(descriptions, "\n\n", null, null, 0, null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$1((TextItemModel) obj);
                    }
                }, 30, null);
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
                            ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$11$lambda$7(viewAllSecondaryCardDelegate, item, this, view);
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
                            ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$11$lambda$9(viewAllSecondaryCardDelegate, item, this, view);
                        }
                    });
                } else {
                    this.buttonPrimary.setVisibility(8);
                }
            }
            this.buttonSecondary.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewAllSecondaryCardDelegate.ViewHolder.bind$lambda$11$lambda$10(this.f$0, cardRules, item, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$11$lambda$7(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.buttonPrimary.getText().toString(), viewHolder.title.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$11$lambda$9(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.buttonPrimary.getText().toString(), viewHolder.title.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$11$lambda$10(ViewHolder viewHolder, CardRules cardRules, DashboardSecondaryCard dashboardSecondaryCard, View view) {
            viewHolder.buttonSecondary.setEnabled(false);
            viewHolder.buttonPrimary.setEnabled(false);
            CardUtils.insertSelectedCard(viewHolder.itemView.getContext(), cardRules.getConfirmationNo(), dashboardSecondaryCard.getCardType());
            viewHolder.negativeButtonClickListener(viewHolder, dashboardSecondaryCard, viewHolder.buttonSecondary.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence setOpenAcknowledgementState$lambda$23$lambda$14(TextItemModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String text = it.getText();
            return text == null ? "" : text;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence setOpenAcknowledgementState$lambda$23$lambda$16(TextItemModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String text = it.getText();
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
                textView3.setText((descriptions2 == null || (strJoinToString$default = CollectionsKt.joinToString$default(descriptions2, "\n\n", null, null, 0, null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$23$lambda$14((TextItemModel) obj);
                    }
                }, 30, null)) == null) ? null : StringUtils.getSpannableParaSpacing(StringUtils.getSpannableTimeText(strJoinToString$default)));
                TextView textView4 = holder.descAcknowledgement;
                List<TextItemModel> descriptions3 = acknowledgedCardDetails.getContentAccessibility().getDescriptions();
                textView4.setContentDescription(descriptions3 != null ? CollectionsKt.joinToString$default(descriptions3, "\n\n", null, null, 0, null, new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$23$lambda$16((TextItemModel) obj);
                    }
                }, 30, null) : null);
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
                    } else if (!buttons.containsKey("remove") || (assemblyButtonModel = buttons.get("remove")) == null || (label = assemblyButtonModel.getLabel()) == null) {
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
                            ViewAllSecondaryCardDelegate.ViewHolder.setOpenAcknowledgementState$lambda$23$lambda$21$lambda$20(viewAllSecondaryCardDelegate, dashboardSecondaryCard, this, view);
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
        public static final void setOpenAcknowledgementState$lambda$23$lambda$21$lambda$20(ViewAllSecondaryCardDelegate viewAllSecondaryCardDelegate, DashboardSecondaryCard dashboardSecondaryCard, ViewHolder viewHolder, View view) {
            viewAllSecondaryCardDelegate.listener.onCardActionYes(dashboardSecondaryCard.getCardType(), viewHolder.actionAcknowledgement.getText().toString(), viewHolder.titleAcknowledgement.getText().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showAcknowledgedAnimation(final ViewHolder holder, DashboardSecondaryCard item) {
            holder.acknowledgementCard.setAlpha(0.5f);
            Object tag = holder.acknowledgementCard.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            ViewGroup.LayoutParams layoutParams = holder.acknowledgementCard.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(holder.dashboardCard.getHeight(), ((Integer) tag).intValue() + (((FrameLayout.LayoutParams) layoutParams).topMargin * 2));
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewAllSecondaryCardDelegate.ViewHolder.showAcknowledgedAnimation$lambda$25(this.f$0, valueAnimator);
                }
            });
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.acknowledgementCard, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat);
            animatorSet.setDuration(350L);
            animatorSet.start();
            animatorSet.addListener(new ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2(holder));
            item.setAcknowledge(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showAcknowledgedAnimation$lambda$25(ViewHolder viewHolder, ValueAnimator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ViewGroup.LayoutParams layoutParams = viewHolder.dashboardCard.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = animation.getAnimatedValue();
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
            holder.acknowledgementCard.setAlpha(item.getIsAcknowledge() ? 1.0f : 0.0f);
            holder.acknowledgementCard.setVisibility(0);
        }

        private final void negativeButtonClickListener(final ViewHolder holder, final DashboardSecondaryCard item, String actionText) {
            this.this$0.listener.onCardAcknowledged(item.getCardType(), actionText);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.openCardLayout, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(350L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$negativeButtonClickListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.this$0.acknowledgementLottie = new LoadLottieAnimationView(holder.itemView.getContext());
                    holder.dashboardCard.addView(this.this$0.acknowledgementLottie);
                    LoadLottieAnimationView loadLottieAnimationView = holder.acknowledgementLottie;
                    if (loadLottieAnimationView != null) {
                        loadLottieAnimationView.playLottie("Acknowledgement_Android.json", true);
                    }
                    LoadLottieAnimationView loadLottieAnimationView2 = holder.acknowledgementLottie;
                    if (loadLottieAnimationView2 != null) {
                        final ViewAllSecondaryCardDelegate.ViewHolder viewHolder = this.this$0;
                        final ViewAllSecondaryCardDelegate.ViewHolder viewHolder2 = holder;
                        final DashboardSecondaryCard dashboardSecondaryCard = item;
                        loadLottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$negativeButtonClickListener$1$onAnimationEnd$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                viewHolder.showAcknowledgedAnimation(viewHolder2, dashboardSecondaryCard);
                                viewHolder2.dashboardCard.clearAnimation();
                                viewHolder2.isLottieEnded = false;
                            }
                        });
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
    }
}
