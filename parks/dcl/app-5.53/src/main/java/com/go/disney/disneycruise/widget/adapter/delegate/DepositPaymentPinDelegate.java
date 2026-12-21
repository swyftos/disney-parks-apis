package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentPinSectionItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentPinDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentPinSectionItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$DepositPaymentPinListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$DepositPaymentPinListener;)V", "PIN_NUMBER_MAX_LENGTH", "", "getPIN_NUMBER_MAX_LENGTH", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "DepositPaymentPinListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentPinDelegate implements Delegate<ViewHolder, DepositPaymentPinSectionItem> {
    private final int PIN_NUMBER_MAX_LENGTH;
    private final DepositPaymentPinListener listener;

    /* JADX INFO: compiled from: DepositPaymentPinDelegate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$DepositPaymentPinListener;", "", "onDepositPaymentPinFieldChange", "", "pin", "", "onDepositPaymentPinLinkClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DepositPaymentPinListener {
        void onDepositPaymentPinFieldChange(String pin);

        void onDepositPaymentPinLinkClicked();
    }

    public DepositPaymentPinDelegate(DepositPaymentPinListener depositPaymentPinListener) {
        Intrinsics.checkNotNullParameter(depositPaymentPinListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = depositPaymentPinListener;
        this.PIN_NUMBER_MAX_LENGTH = 4;
    }

    public final int getPIN_NUMBER_MAX_LENGTH() {
        return this.PIN_NUMBER_MAX_LENGTH;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentPinSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentPinDelegate.kt */
    @Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0013\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate;Landroid/view/ViewGroup;)V", "title", "Landroid/widget/TextView;", "description", AnalyticsConstants.LINK, "pinField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentPinSectionItem;", "bind$dcl_commons_release", "setupPinField", "pinTextWatcher", "com/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$ViewHolder$pinTextWatcher$1", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$ViewHolder$pinTextWatcher$1;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView description;
        private final TextView link;
        private final FloatLabelTextField pinField;
        private final DepositPaymentPinDelegate$ViewHolder$pinTextWatcher$1 pinTextWatcher;
        final /* synthetic */ DepositPaymentPinDelegate this$0;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r5v14, types: [com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate$ViewHolder$pinTextWatcher$1] */
        public ViewHolder(final DepositPaymentPinDelegate depositPaymentPinDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_pin, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentPinDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_pin_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_pin_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.description = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_pin_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.link = (TextView) viewFindViewById3;
            FloatLabelTextField floatLabelTextFieldFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_pin_field);
            Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById, "findViewById(...)");
            this.pinField = floatLabelTextFieldFindViewById;
            this.pinTextWatcher = new TextWatcher() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate$ViewHolder$pinTextWatcher$1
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
                    depositPaymentPinDelegate.listener.onDepositPaymentPinFieldChange(s.toString());
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(DepositPaymentPinDelegate depositPaymentPinDelegate, View view) {
            depositPaymentPinDelegate.listener.onDepositPaymentPinLinkClicked();
        }

        public final void bind$dcl_commons_release(DepositPaymentPinSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.link;
            final DepositPaymentPinDelegate depositPaymentPinDelegate = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DepositPaymentPinDelegate.ViewHolder.bind$lambda$0(depositPaymentPinDelegate, view);
                }
            });
            this.title.setText(item.getTitle());
            this.description.setText(item.getDescription());
            this.link.setText(item.getLink());
            this.link.setContentDescription(item.getLink() + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_future_cruise_button));
            this.pinField.setLabel(item.getFieldText());
            setupPinField(item);
        }

        private final void setupPinField(DepositPaymentPinSectionItem item) {
            String str;
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(this.this$0.getPIN_NUMBER_MAX_LENGTH())};
            FloatLabelTextField floatLabelTextField = this.pinField;
            floatLabelTextField.getEditText().setFilters(inputFilterArr);
            floatLabelTextField.getEditText().setInputType(2);
            floatLabelTextField.getEditText().addTextChangedListener(this.pinTextWatcher);
            floatLabelTextField.getEditText().setImeOptions(6);
            floatLabelTextField.setEmptyAllowed(true);
            EditText editText = floatLabelTextField.getEditText();
            Editable text = floatLabelTextField.getEditText().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                str = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R$string.pin_field_type) + ", " + item.getFieldText() + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R$string.pin_field_required);
            } else {
                str = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R$string.pin_field_type) + ", " + item.getFieldText() + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R$string.pin_field_required) + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R$string.pin_provided);
            }
            editText.setContentDescription(str);
        }
    }
}
