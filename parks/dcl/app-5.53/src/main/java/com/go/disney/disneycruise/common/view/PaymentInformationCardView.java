package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CashState;
import com.go.disney.disneycruise.common.model.ChargingPrivilegesOffState;
import com.go.disney.disneycruise.common.model.ChargingPrivilegesOnState;
import com.go.disney.disneycruise.common.model.PayerState;
import com.go.disney.disneycruise.common.model.PaymentInformationCardViewState;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PaymentInformationCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u000204R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R(\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R(\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R(\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R(\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R(\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R(\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R(\u0010&\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/common/view/PaymentInformationCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "paymentValue", "getPaymentValue", "setPaymentValue", "paymentValueContentDescription", "getPaymentValueContentDescription", "setPaymentValueContentDescription", "expirationDate", "getExpirationDate", "setExpirationDate", "expirationDateContentDescription", "getExpirationDateContentDescription", "setExpirationDateContentDescription", "paidBy", "getPaidBy", "setPaidBy", "paidByContentDescription", "getPaidByContentDescription", "setPaidByContentDescription", "chargingPrivileges", "getChargingPrivileges", "setChargingPrivileges", "chargingPrivilegesContentDescription", "getChargingPrivilegesContentDescription", "setChargingPrivilegesContentDescription", "paid_by", "Landroid/widget/TextView;", "card_name", "card_icon", "Landroid/widget/ImageView;", "card_number", "expiration_date", "charging_privileges", "render", "", "paymentInformationCardViewState", "Lcom/go/disney/disneycruise/common/model/PaymentInformationCardViewState;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentInformationCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentInformationCardView.kt\ncom/go/disney/disneycruise/common/view/PaymentInformationCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
public final class PaymentInformationCardView extends ConstraintLayout {
    private final ImageView card_icon;
    private final TextView card_name;
    private final TextView card_number;
    private String chargingPrivileges;
    private String chargingPrivilegesContentDescription;
    private final TextView charging_privileges;
    private String expirationDate;
    private String expirationDateContentDescription;
    private final TextView expiration_date;
    private String name;
    private String paidBy;
    private String paidByContentDescription;
    private final TextView paid_by;
    private String paymentValue;
    private String paymentValueContentDescription;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInformationCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaymentInformationCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PaymentInformationCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_payment_information_card, (ViewGroup) this, true);
        this.paid_by = (TextView) findViewById(R$id.paid_by);
        this.card_name = (TextView) findViewById(R$id.card_name);
        this.card_icon = (ImageView) findViewById(R$id.card_icon);
        this.card_number = (TextView) findViewById(R$id.card_number);
        this.expiration_date = (TextView) findViewById(R$id.expiration_date);
        this.charging_privileges = (TextView) findViewById(R$id.charging_privileges);
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        int i;
        this.name = str;
        TextView textView = this.card_name;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getPaymentValue() {
        return this.paymentValue;
    }

    public final void setPaymentValue(String str) {
        int i;
        this.paymentValue = str;
        TextView textView = this.card_number;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getPaymentValueContentDescription() {
        return this.paymentValueContentDescription;
    }

    public final void setPaymentValueContentDescription(String str) {
        this.paymentValueContentDescription = str;
        if (str != null) {
            this.card_number.setContentDescription(str);
        }
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final void setExpirationDate(String str) {
        int i;
        this.expirationDate = str;
        TextView textView = this.expiration_date;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getExpirationDateContentDescription() {
        return this.expirationDateContentDescription;
    }

    public final void setExpirationDateContentDescription(String str) {
        this.expirationDateContentDescription = str;
        if (str != null) {
            this.expiration_date.setContentDescription(str);
        }
    }

    public final String getPaidBy() {
        return this.paidBy;
    }

    public final void setPaidBy(String str) {
        int i;
        this.paidBy = str;
        TextView textView = this.paid_by;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getPaidByContentDescription() {
        return this.paidByContentDescription;
    }

    public final void setPaidByContentDescription(String str) {
        this.paidByContentDescription = str;
        if (str != null) {
            this.paid_by.setContentDescription(str);
        }
    }

    public final String getChargingPrivileges() {
        return this.chargingPrivileges;
    }

    public final void setChargingPrivileges(String str) {
        int i;
        this.chargingPrivileges = str;
        TextView textView = this.charging_privileges;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getChargingPrivilegesContentDescription() {
        return this.chargingPrivilegesContentDescription;
    }

    public final void setChargingPrivilegesContentDescription(String str) {
        this.chargingPrivilegesContentDescription = str;
        if (str != null) {
            this.charging_privileges.setContentDescription(str);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(PaymentInformationCardViewState paymentInformationCardViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(paymentInformationCardViewState, "paymentInformationCardViewState");
        if (paymentInformationCardViewState instanceof ChargingPrivilegesOnState) {
            ChargingPrivilegesOnState chargingPrivilegesOnState = (ChargingPrivilegesOnState) paymentInformationCardViewState;
            Picasso.get().load(chargingPrivilegesOnState.getMediaUrl()).into(this.card_icon);
            setName(chargingPrivilegesOnState.getName());
            setPaymentValue(chargingPrivilegesOnState.getPaymentValue());
            setPaymentValueContentDescription(chargingPrivilegesOnState.getPaymentValueAccessibility());
            setExpirationDate(chargingPrivilegesOnState.getExpirationDate());
            setExpirationDateContentDescription(chargingPrivilegesOnState.getExpirationDateAccessibility());
            setPaidBy(chargingPrivilegesOnState.getPaidBy());
            setPaidByContentDescription(chargingPrivilegesOnState.getPaidByContentDescription());
            setChargingPrivileges(chargingPrivilegesOnState.getChargingPrivileges());
            setChargingPrivilegesContentDescription(chargingPrivilegesOnState.getChargingPrivilegesContentDescription());
            return;
        }
        if (paymentInformationCardViewState instanceof ChargingPrivilegesOffState) {
            ChargingPrivilegesOffState chargingPrivilegesOffState = (ChargingPrivilegesOffState) paymentInformationCardViewState;
            Picasso.get().load(chargingPrivilegesOffState.getMediaUrl()).into(this.card_icon);
            setName(chargingPrivilegesOffState.getName());
            setPaymentValue(chargingPrivilegesOffState.getPaymentValue());
            setPaymentValueContentDescription(chargingPrivilegesOffState.getPaymentValueAccessibility());
            setExpirationDate(chargingPrivilegesOffState.getExpirationDate());
            setExpirationDateContentDescription(chargingPrivilegesOffState.getExpirationDateAccessibility());
            setPaidBy(chargingPrivilegesOffState.getPaidBy());
            setPaidByContentDescription(chargingPrivilegesOffState.getPaidByContentDescription());
            return;
        }
        if (paymentInformationCardViewState instanceof PayerState) {
            PayerState payerState = (PayerState) paymentInformationCardViewState;
            Picasso.get().load(payerState.getMediaUrl()).into(this.card_icon);
            setName(payerState.getName());
            setPaymentValue(payerState.getPaymentValue());
            setPaymentValueContentDescription(payerState.getPaymentValueAccessibility());
            setExpirationDate(payerState.getExpirationDate());
            setExpirationDateContentDescription(payerState.getExpirationDateAccessibility());
            return;
        }
        if (!(paymentInformationCardViewState instanceof CashState)) {
            throw new NoWhenBranchMatchedException();
        }
        CashState cashState = (CashState) paymentInformationCardViewState;
        Picasso.get().load(cashState.getMediaUrl()).into(this.card_icon);
        setName(cashState.getName());
        setPaymentValue(cashState.getPaymentValue());
        setPaymentValueContentDescription(cashState.getPaymentValueAccessibility());
    }
}
