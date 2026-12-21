package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.go.disney.disneycruise.R$attr;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCreditCardSectionItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentCreditCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCreditCardSectionItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$DepositPaymentMethodListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$DepositPaymentMethodListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "DepositPaymentMethodListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentCreditCardDelegate implements Delegate<ViewHolder, DepositPaymentCreditCardSectionItem> {
    private final DepositPaymentMethodListener listener;

    /* JADX INFO: compiled from: DepositPaymentCreditCardDelegate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$DepositPaymentMethodListener;", "", "onDepositPaymentMethodLinkClicked", "", "onDepositPaymentZipChanged", "value", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DepositPaymentMethodListener {
        void onDepositPaymentMethodLinkClicked();

        void onDepositPaymentZipChanged(String value);
    }

    public DepositPaymentCreditCardDelegate(DepositPaymentMethodListener depositPaymentMethodListener) {
        Intrinsics.checkNotNullParameter(depositPaymentMethodListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = depositPaymentMethodListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentCreditCardSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentCreditCardDelegate.kt */
    @Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0018\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate;Landroid/view/ViewGroup;)V", "title", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", AnalyticsConstants.LINK, "cardInfo", "zipField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCreditCardSectionItem;", "bind$dcl_commons_release", "setIcon", "imageUrl", "", "setupZipField", "zipTextWatcher", "com/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$ViewHolder$zipTextWatcher$1", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$ViewHolder$zipTextWatcher$1;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView cardInfo;
        private final ImageView icon;
        private final TextView link;
        final /* synthetic */ DepositPaymentCreditCardDelegate this$0;
        private final TextView title;
        private final FloatLabelTextField zipField;
        private final DepositPaymentCreditCardDelegate$ViewHolder$zipTextWatcher$1 zipTextWatcher;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r5v17, types: [com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate$ViewHolder$zipTextWatcher$1] */
        public ViewHolder(final DepositPaymentCreditCardDelegate depositPaymentCreditCardDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_method, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentCreditCardDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_method_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.card_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.icon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_method_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.link = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.card_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.cardInfo = (TextView) viewFindViewById4;
            FloatLabelTextField floatLabelTextFieldFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_zip_field);
            Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById, "findViewById(...)");
            this.zipField = floatLabelTextFieldFindViewById;
            this.zipTextWatcher = new TextWatcher() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate$ViewHolder$zipTextWatcher$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    depositPaymentCreditCardDelegate.listener.onDepositPaymentZipChanged(s.toString());
                }
            };
        }

        public final void bind$dcl_commons_release(DepositPaymentCreditCardSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getTitle());
            this.link.setText(item.getLink());
            this.cardInfo.setText(item.getDescription());
            setIcon(item.getImageUrl());
            if (item.getZipPlaceholder().length() == 0 && item.getZipMaxLength() == 0) {
                this.zipField.setVisibility(8);
            } else {
                setupZipField(item);
            }
            this.cardInfo.setContentDescription(item.getCardType() + ", " + item.getDescription());
            TextView textView = this.link;
            final DepositPaymentCreditCardDelegate depositPaymentCreditCardDelegate = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DepositPaymentCreditCardDelegate.ViewHolder.bind$lambda$0(depositPaymentCreditCardDelegate, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(DepositPaymentCreditCardDelegate depositPaymentCreditCardDelegate, View view) {
            depositPaymentCreditCardDelegate.listener.onDepositPaymentMethodLinkClicked();
        }

        private final void setIcon(String imageUrl) {
            RequestOptions requestOptionsCenterCrop = new RequestOptions().placeholder(ResourceUtils.getColorFromThemeAttribute(((RecyclerView.ViewHolder) this).itemView.getContext(), R$attr.imagesPlaceholderColor)).centerCrop();
            Intrinsics.checkNotNullExpressionValue(requestOptionsCenterCrop, "centerCrop(...)");
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).setDefaultRequestOptions(requestOptionsCenterCrop).load(imageUrl).into(this.icon);
        }

        private final void setupZipField(DepositPaymentCreditCardSectionItem item) {
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(item.getZipMaxLength() > 0 ? item.getZipMaxLength() : 12)};
            FloatLabelTextField floatLabelTextField = this.zipField;
            floatLabelTextField.getEditText().setFilters(inputFilterArr);
            floatLabelTextField.getEditText().addTextChangedListener(this.zipTextWatcher);
            floatLabelTextField.getEditText().setImeOptions(6);
            floatLabelTextField.setLabel(item.getZipPlaceholder());
            floatLabelTextField.setEmptyAllowed(true);
            floatLabelTextField.setVisibility(0);
        }
    }
}
