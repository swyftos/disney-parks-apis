package com.go.disney.disneycruise.athome.adapter.delegate;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.ProhibitedItemsCardModel;
import com.go.disney.disneycruise.athome.model.reservation.Content;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.utils.TextUtils;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProhibitedItemsCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ProhibitedItemsCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ProhibitedItemsCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/ProhibitedItemsCardModel;", "prohibitedItemsContent", "Lcom/go/disney/disneycruise/athome/model/reservation/Content;", "shipName", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/Content;Ljava/lang/String;Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "getProhibitedItemsContent", "()Lcom/go/disney/disneycruise/athome/model/reservation/Content;", "getShipName", "()Ljava/lang/String;", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "prohibitedItemsCardModel", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ProhibitedItemsCardDelegate implements Delegate<ViewHolder, ProhibitedItemsCardModel> {
    public static final int $stable = 8;
    private final DelegateClickEventListener listener;
    private final Content prohibitedItemsContent;
    private final String shipName;

    public ProhibitedItemsCardDelegate(Content content, String str, DelegateClickEventListener delegateClickEventListener) {
        Intrinsics.checkNotNullParameter(str, "shipName");
        Intrinsics.checkNotNullParameter(delegateClickEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.prohibitedItemsContent = content;
        this.shipName = str;
        this.listener = delegateClickEventListener;
    }

    public final Content getProhibitedItemsContent() {
        return this.prohibitedItemsContent;
    }

    public final String getShipName() {
        return this.shipName;
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.primary_prohibited_items_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ProhibitedItemsCardModel prohibitedItemsCardModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(prohibitedItemsCardModel);
    }

    /* JADX INFO: compiled from: ProhibitedItemsCardDelegate.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\u000e\u001a\n \b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0018\u0010\u0011\u001a\n \b*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0018\u0010\u0014\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\u0015\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\u0016\u001a\n \b*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ProhibitedItemsCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/ProhibitedItemsCardDelegate;Landroid/view/View;)V", "acknowledgedParentView", "Landroid/widget/RelativeLayout;", "kotlin.jvm.PlatformType", "Landroid/widget/RelativeLayout;", "acknowledgedTitleTextView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "acknowledgedActionTextView", "unacknowledgedParentView", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "imageView", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "titleTextView", "descriptionTextView", "acknowledgeButton", "Landroid/widget/Button;", "Landroid/widget/Button;", "bind", "", "prohibitedItemsCardModel", "Lcom/go/disney/disneycruise/athome/model/ProhibitedItemsCardModel;", "buildAcknowledgedContent", "buildUnacknowledgedContent", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final Button acknowledgeButton;
        private final TextView acknowledgedActionTextView;
        private final RelativeLayout acknowledgedParentView;
        private final TextView acknowledgedTitleTextView;
        private final TextView descriptionTextView;
        private final ImageView imageView;
        final /* synthetic */ ProhibitedItemsCardDelegate this$0;
        private final TextView titleTextView;
        private final LinearLayout unacknowledgedParentView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ProhibitedItemsCardDelegate prohibitedItemsCardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = prohibitedItemsCardDelegate;
            this.acknowledgedParentView = (RelativeLayout) view.findViewById(R.id.secondary_card_acknowledged);
            this.acknowledgedTitleTextView = (TextView) view.findViewById(R.id.title_acknowledgement);
            this.acknowledgedActionTextView = (TextView) view.findViewById(R.id.action_text_secondary);
            this.unacknowledgedParentView = (LinearLayout) view.findViewById(R.id.parent_unacknowledged_content);
            this.imageView = (ImageView) view.findViewById(R.id.image_acknowledge_prohibited_items);
            this.titleTextView = (TextView) view.findViewById(R.id.title_acknowledge_prohibited_items);
            this.descriptionTextView = (TextView) view.findViewById(R.id.description_acknowledge_prohibited_items);
            this.acknowledgeButton = (Button) view.findViewById(R.id.button_acknowledge_prohibited_items);
        }

        public final void bind(ProhibitedItemsCardModel prohibitedItemsCardModel) {
            if (prohibitedItemsCardModel != null && prohibitedItemsCardModel.isProhibitedItemsAcknowledged()) {
                buildAcknowledgedContent();
            } else {
                buildUnacknowledgedContent(prohibitedItemsCardModel);
            }
        }

        private final void buildAcknowledgedContent() {
            String title;
            ContentCardDetail acknowledgedCard;
            Map<String, AssemblyButtonModel> buttons;
            ContentCardDetail acknowledgedCard2;
            ContentModel content;
            this.unacknowledgedParentView.setVisibility(8);
            this.acknowledgedParentView.setVisibility(0);
            this.acknowledgedParentView.setAlpha(1.0f);
            TextView textView = this.acknowledgedTitleTextView;
            TextUtils textUtils = TextUtils.INSTANCE;
            Content prohibitedItemsContent = this.this$0.getProhibitedItemsContent();
            if (prohibitedItemsContent == null || (acknowledgedCard2 = prohibitedItemsContent.getAcknowledgedCard()) == null || (content = acknowledgedCard2.getContent()) == null || (title = content.getTitle()) == null) {
                title = "";
            }
            textView.setText(Html.fromHtml(TextUtils.formatColonTextBold$default(textUtils, title, null, 2, null), 0));
            TextView textView2 = this.acknowledgedActionTextView;
            final ProhibitedItemsCardDelegate prohibitedItemsCardDelegate = this.this$0;
            Content prohibitedItemsContent2 = prohibitedItemsCardDelegate.getProhibitedItemsContent();
            AssemblyButtonModel assemblyButtonModel = (prohibitedItemsContent2 == null || (acknowledgedCard = prohibitedItemsContent2.getAcknowledgedCard()) == null || (buttons = acknowledgedCard.getButtons()) == null) ? null : buttons.get("view");
            textView2.setText(assemblyButtonModel != null ? assemblyButtonModel.getLabel() : null);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ProhibitedItemsCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProhibitedItemsCardDelegate.ViewHolder.buildAcknowledgedContent$lambda$1$lambda$0(prohibitedItemsCardDelegate, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void buildAcknowledgedContent$lambda$1$lambda$0(ProhibitedItemsCardDelegate prohibitedItemsCardDelegate, View view) {
            ContentCardDetail acknowledgedCard;
            Map<String, AssemblyButtonModel> buttons;
            AssemblyButtonModel assemblyButtonModel;
            Content prohibitedItemsContent = prohibitedItemsCardDelegate.getProhibitedItemsContent();
            prohibitedItemsCardDelegate.getListener().onClickEvent(1128, (prohibitedItemsContent == null || (acknowledgedCard = prohibitedItemsContent.getAcknowledgedCard()) == null || (buttons = acknowledgedCard.getButtons()) == null || (assemblyButtonModel = buttons.get("view")) == null) ? null : assemblyButtonModel.getAction());
        }

        private final void buildUnacknowledgedContent(ProhibitedItemsCardModel prohibitedItemsCardModel) {
            String text;
            ContentCardDetail dashboardCard;
            Map<String, AssemblyButtonModel> buttons;
            AssemblyButtonModel assemblyButtonModel;
            ContentCardDetail dashboardCard2;
            Map<String, AssemblyButtonModel> buttons2;
            AssemblyButtonModel assemblyButtonModel2;
            ContentCardDetail dashboardCard3;
            ContentModel contentAccessibility;
            List<TextItemModel> descriptions;
            TextItemModel textItemModel;
            ContentCardDetail dashboardCard4;
            ContentModel contentAccessibility2;
            ContentCardDetail dashboardCard5;
            ContentModel content;
            List<TextItemModel> descriptions2;
            TextItemModel textItemModel2;
            ContentCardDetail dashboardCard6;
            ContentModel content2;
            ContentCardDetail dashboardCard7;
            ContentModel contentAccessibility3;
            ContentCardDetail dashboardCard8;
            ContentModel content3;
            ContentCardDetail dashboardCard9;
            MediaModel image;
            ContentCardDetail dashboardCard10;
            MediaModel image2;
            this.unacknowledgedParentView.setVisibility(0);
            this.acknowledgedParentView.setVisibility(8);
            String alt = null;
            if (prohibitedItemsCardModel != null && !prohibitedItemsCardModel.isNextStepsScreen()) {
                ImageView imageView = this.imageView;
                ProhibitedItemsCardDelegate prohibitedItemsCardDelegate = this.this$0;
                Picasso picasso = Picasso.get();
                Content prohibitedItemsContent = prohibitedItemsCardDelegate.getProhibitedItemsContent();
                RequestCreator requestCreatorLoad = picasso.load((prohibitedItemsContent == null || (dashboardCard10 = prohibitedItemsContent.getDashboardCard()) == null || (image2 = dashboardCard10.getImage()) == null) ? null : image2.getUrl());
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(prohibitedItemsCardDelegate.getShipName(), " ", (String) null, 2, (Object) null);
                Locale locale = Locale.ROOT;
                String lowerCase = strSubstringAfterLast$default.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                RequestCreator requestCreatorPlaceholder = requestCreatorLoad.placeholder(ShipImageUtils.resolveShipPlaceholderImage(lowerCase));
                String lowerCase2 = StringsKt.substringAfterLast$default(prohibitedItemsCardDelegate.getShipName(), " ", (String) null, 2, (Object) null).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                requestCreatorPlaceholder.error(ShipImageUtils.resolveShipPlaceholderImage(lowerCase2)).into(this.imageView);
                Content prohibitedItemsContent2 = prohibitedItemsCardDelegate.getProhibitedItemsContent();
                imageView.setContentDescription((prohibitedItemsContent2 == null || (dashboardCard9 = prohibitedItemsContent2.getDashboardCard()) == null || (image = dashboardCard9.getImage()) == null) ? null : image.getAlt());
            } else {
                this.imageView.setVisibility(8);
            }
            TextView textView = this.titleTextView;
            ProhibitedItemsCardDelegate prohibitedItemsCardDelegate2 = this.this$0;
            Content prohibitedItemsContent3 = prohibitedItemsCardDelegate2.getProhibitedItemsContent();
            textView.setText((prohibitedItemsContent3 == null || (dashboardCard8 = prohibitedItemsContent3.getDashboardCard()) == null || (content3 = dashboardCard8.getContent()) == null) ? null : content3.getTitle());
            Content prohibitedItemsContent4 = prohibitedItemsCardDelegate2.getProhibitedItemsContent();
            textView.setContentDescription((prohibitedItemsContent4 == null || (dashboardCard7 = prohibitedItemsContent4.getDashboardCard()) == null || (contentAccessibility3 = dashboardCard7.getContentAccessibility()) == null) ? null : contentAccessibility3.getTitle());
            if (prohibitedItemsCardModel != null && prohibitedItemsCardModel.isNextStepsScreen()) {
                textView.setGravity(8388611);
            }
            TextView textView2 = this.descriptionTextView;
            ProhibitedItemsCardDelegate prohibitedItemsCardDelegate3 = this.this$0;
            Content prohibitedItemsContent5 = prohibitedItemsCardDelegate3.getProhibitedItemsContent();
            List<TextItemModel> descriptions3 = (prohibitedItemsContent5 == null || (dashboardCard6 = prohibitedItemsContent5.getDashboardCard()) == null || (content2 = dashboardCard6.getContent()) == null) ? null : content2.getDescriptions();
            String text2 = "";
            if (descriptions3 == null || descriptions3.isEmpty()) {
                text = "";
            } else {
                Content prohibitedItemsContent6 = prohibitedItemsCardDelegate3.getProhibitedItemsContent();
                text = (prohibitedItemsContent6 == null || (dashboardCard5 = prohibitedItemsContent6.getDashboardCard()) == null || (content = dashboardCard5.getContent()) == null || (descriptions2 = content.getDescriptions()) == null || (textItemModel2 = descriptions2.get(0)) == null) ? null : textItemModel2.getText();
            }
            textView2.setText(text);
            Content prohibitedItemsContent7 = prohibitedItemsCardDelegate3.getProhibitedItemsContent();
            List<TextItemModel> descriptions4 = (prohibitedItemsContent7 == null || (dashboardCard4 = prohibitedItemsContent7.getDashboardCard()) == null || (contentAccessibility2 = dashboardCard4.getContentAccessibility()) == null) ? null : contentAccessibility2.getDescriptions();
            if (descriptions4 != null && !descriptions4.isEmpty()) {
                Content prohibitedItemsContent8 = prohibitedItemsCardDelegate3.getProhibitedItemsContent();
                text2 = (prohibitedItemsContent8 == null || (dashboardCard3 = prohibitedItemsContent8.getDashboardCard()) == null || (contentAccessibility = dashboardCard3.getContentAccessibility()) == null || (descriptions = contentAccessibility.getDescriptions()) == null || (textItemModel = descriptions.get(0)) == null) ? null : textItemModel.getText();
            }
            textView2.setContentDescription(text2);
            if (prohibitedItemsCardModel != null && prohibitedItemsCardModel.isNextStepsScreen()) {
                textView2.setGravity(8388611);
            }
            Button button = this.acknowledgeButton;
            final ProhibitedItemsCardDelegate prohibitedItemsCardDelegate4 = this.this$0;
            Content prohibitedItemsContent9 = prohibitedItemsCardDelegate4.getProhibitedItemsContent();
            button.setText((prohibitedItemsContent9 == null || (dashboardCard2 = prohibitedItemsContent9.getDashboardCard()) == null || (buttons2 = dashboardCard2.getButtons()) == null || (assemblyButtonModel2 = buttons2.get("ackButton")) == null) ? null : assemblyButtonModel2.getLabel());
            Content prohibitedItemsContent10 = prohibitedItemsCardDelegate4.getProhibitedItemsContent();
            if (prohibitedItemsContent10 != null && (dashboardCard = prohibitedItemsContent10.getDashboardCard()) != null && (buttons = dashboardCard.getButtons()) != null && (assemblyButtonModel = buttons.get("ackButton")) != null) {
                alt = assemblyButtonModel.getAlt();
            }
            button.setContentDescription(alt);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ProhibitedItemsCardDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProhibitedItemsCardDelegate.ViewHolder.buildUnacknowledgedContent$lambda$7$lambda$6(prohibitedItemsCardDelegate4, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void buildUnacknowledgedContent$lambda$7$lambda$6(ProhibitedItemsCardDelegate prohibitedItemsCardDelegate, View view) {
            ContentCardDetail dashboardCard;
            Map<String, AssemblyButtonModel> buttons;
            AssemblyButtonModel assemblyButtonModel;
            Content prohibitedItemsContent = prohibitedItemsCardDelegate.getProhibitedItemsContent();
            prohibitedItemsCardDelegate.getListener().onClickEvent(1127, (prohibitedItemsContent == null || (dashboardCard = prohibitedItemsContent.getDashboardCard()) == null || (buttons = dashboardCard.getButtons()) == null || (assemblyButtonModel = buttons.get("ackButton")) == null) ? null : assemblyButtonModel.getAction());
        }
    }
}
