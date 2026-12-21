package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.primarycard.OCICardModel;
import com.go.disney.disneycruise.athome.utils.TextUtils;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OCICardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/OCICardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/OCICardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/data/primarycard/OCICardModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", ConfigValueConstants.OCI_URL, "", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;Ljava/lang/String;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "getOciUrl", "()Ljava/lang/String;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "model", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OCICardDelegate implements Delegate<ViewHolder, OCICardModel> {
    public static final int $stable = 8;
    private final DelegateClickEventListener listener;
    private final String ociUrl;

    public OCICardDelegate(DelegateClickEventListener delegateClickEventListener, String str) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(str, ConfigValueConstants.OCI_URL);
        this.listener = delegateClickEventListener;
        this.ociUrl = str;
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    public final String getOciUrl() {
        return this.ociUrl;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.oci_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, OCICardModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        holder.bind$dcl_athome_release(model);
    }

    /* JADX INFO: compiled from: OCICardDelegate.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0002\b\u001aJ\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/OCICardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/OCICardDelegate;Landroid/view/View;)V", "ociCardRootContainer", "Landroidx/cardview/widget/CardView;", "expandedLayout", "Landroid/widget/LinearLayout;", "checkInButton", "Landroid/widget/Button;", "expandedTitle", "Landroid/widget/TextView;", "expandedDesc", "expandedDisclaimerDate", "collapsedLayout", "Landroid/widget/RelativeLayout;", "collapsedIcon", "Landroid/widget/ImageView;", "collapsedDesc", "collapsedActionText", "bind", "", "model", "Lcom/go/disney/disneycruise/athome/data/primarycard/OCICardModel;", "bind$dcl_athome_release", "buildCollapsedState", "resources", "Landroid/content/res/Resources;", "buildExpandedState", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final Button checkInButton;
        private final TextView collapsedActionText;
        private final TextView collapsedDesc;
        private final ImageView collapsedIcon;
        private final RelativeLayout collapsedLayout;
        private final TextView expandedDesc;
        private final TextView expandedDisclaimerDate;
        private final LinearLayout expandedLayout;
        private final TextView expandedTitle;
        private final CardView ociCardRootContainer;
        final /* synthetic */ OCICardDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(OCICardDelegate oCICardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = oCICardDelegate;
            CardView cardViewFindViewById = view.findViewById(R.id.oci_check_in_card);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.ociCardRootContainer = cardViewFindViewById;
            View viewFindViewById = view.findViewById(R.id.oci_expanded_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.expandedLayout = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.oci_button_check_in);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.checkInButton = (Button) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.oci_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.expandedTitle = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.oci_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.expandedDesc = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.oci_disclaimer_date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.expandedDisclaimerDate = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.oci_collapsed_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.collapsedLayout = (RelativeLayout) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.oci_acknowledged_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.collapsedIcon = (ImageView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.oci_acknowledged_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.collapsedDesc = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.oci_action_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.collapsedActionText = (TextView) viewFindViewById9;
        }

        public final void bind$dcl_athome_release(OCICardModel model) {
            if (model != null && model.isMyOnlineCheckinEmpty()) {
                this.ociCardRootContainer.setVisibility(8);
                return;
            }
            if (model != null && model.shouldBeCollapsed()) {
                Resources resources = ((RecyclerView.ViewHolder) this).itemView.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                buildCollapsedState(model, resources);
                return;
            }
            buildExpandedState(model);
        }

        private final void buildCollapsedState(OCICardModel model, Resources resources) {
            int i;
            this.collapsedLayout.setVisibility(0);
            TextView textView = this.collapsedDesc;
            Drawable drawable = null;
            textView.setText(Html.fromHtml(TextUtils.formatColonTextBold$default(TextUtils.INSTANCE, model.getDescription(), null, 2, null), 0));
            textView.setContentDescription(model.getDescriptionAccessibility());
            TextView textView2 = this.collapsedActionText;
            textView2.setText(model.getButtonText());
            if (model.getButtonText().length() == 0) {
                textView2.setVisibility(8);
            }
            if (model.isCompleted()) {
                i = R$drawable.toasticon_check_green;
            } else {
                i = R$drawable.toasticon_alert_red;
            }
            Drawable drawable2 = ContextCompat.getDrawable(((RecyclerView.ViewHolder) this).itemView.getContext(), i);
            ImageView imageView = this.collapsedIcon;
            if (drawable2 != null) {
                if (model.isCompleted()) {
                    drawable2.setTint(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.acknowledged_icon));
                } else {
                    drawable2.setTint(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.sign_out_button));
                }
                drawable = drawable2;
            }
            imageView.setImageDrawable(drawable);
        }

        private final void buildExpandedState(OCICardModel model) {
            String buttonText;
            String footer;
            this.expandedLayout.setVisibility(0);
            TextView textView = this.expandedTitle;
            textView.setText(model != null ? model.getTitle() : null);
            textView.setContentDescription(model != null ? model.getTitleAccessibility() : null);
            TextView textView2 = this.expandedDesc;
            textView2.setText(model != null ? model.getDescription() : null);
            textView2.setContentDescription(model != null ? model.getDescriptionAccessibility() : null);
            TextView textView3 = this.expandedDisclaimerDate;
            textView3.setText(model != null ? model.getFooter() : null);
            if (model != null && (footer = model.getFooter()) != null && footer.length() == 0) {
                textView3.setVisibility(8);
            }
            textView3.setContentDescription(model != null ? model.getFooterAccessibility() : null);
            Button button = this.checkInButton;
            final OCICardDelegate oCICardDelegate = this.this$0;
            button.setText(model != null ? model.getButtonText() : null);
            if (model != null && (buttonText = model.getButtonText()) != null && buttonText.length() == 0) {
                button.setVisibility(8);
            }
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.OCICardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OCICardDelegate.ViewHolder.buildExpandedState$lambda$7$lambda$6(oCICardDelegate, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void buildExpandedState$lambda$7$lambda$6(OCICardDelegate oCICardDelegate, View view) {
            oCICardDelegate.getListener().onClickEvent(1129, oCICardDelegate.getOciUrl());
        }
    }
}
