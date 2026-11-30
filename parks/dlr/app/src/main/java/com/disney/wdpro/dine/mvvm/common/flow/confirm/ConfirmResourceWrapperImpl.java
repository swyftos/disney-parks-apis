package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import android.content.Context;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.dine.mvvm.common.model.CreditCardExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.util.CreditCardUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\fJ=\u0010+\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010)\u001a\u0004\u0018\u00010\n2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\fJ\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "", "getDummyCreditCardNumber", "()Ljava/lang/String;", "cardType", "", "getCreditCardResourceIdByType", "(Ljava/lang/String;)I", "Lcom/disney/wdpro/service/model/Card;", "card", "getCreditCardResourceId", "(Lcom/disney/wdpro/service/model/Card;)I", "firstName", "lastName", "getFormattedFullName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getLoaderMargin", "()I", "facilityName", "getConflictItemMessage", "(Ljava/lang/String;)Ljava/lang/String;", "getTotalPaymentHeading", "getTotalPaymentDescription", "getTotalPaymentContentDescription", "getAdvancePaymentHeading", "getAdvancePaymentDescription", "getSubTotalLabel", "getTaxLabel", "getGratuityLabel", DineCrashHelper.DINE_RESERVATION_TYPE, "quantity", CheckoutCouchbaseConstants.ADULT_LABEL, CheckoutCouchbaseConstants.CHILD_LABEL, "infantLabel", "getPersonTypeLabel", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getWDWVisaLabel", "getDLRVisaLabel", "dayName", "getDineDayNameWithSeparator", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfirmResourceWrapperImpl implements ConfirmResourceWrapper {

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Inject
    public ConfirmResourceWrapperImpl(@NotNull Context context, @NotNull RemoteConfiguration remoteConfiguration, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.context = context;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getAdvancePaymentDescription() {
        String string = this.context.getString(R.string.dine_advance_payment_required_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getAdvancePaymentHeading() {
        String string = this.context.getString(R.string.dine_advance_payment_required_heading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getConflictItemMessage(@NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        String string = this.context.getString(R.string.dine_canceling_message, facilityName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    public int getCreditCardResourceId(@Nullable Card card) {
        if (card == null || card.getCardType() == null) {
            return 0;
        }
        CreditCardUtils.CreditCardType.Companion companion = CreditCardUtils.CreditCardType.Companion;
        CreditCardUtils.CreditCardType typeFromCard = companion.getTypeFromCard(card);
        if (typeFromCard == null && (typeFromCard = companion.getFromShortName(card.getCardType())) == null && (typeFromCard = companion.getFromName(card.getCardType())) == null) {
            String cardType = card.getCardType();
            typeFromCard = cardType != null ? CreditCardExtensionsKt.getCreditCardFromShortNameFromService(cardType) : null;
        }
        if (typeFromCard != null && typeFromCard == CreditCardUtils.CreditCardType.VISA) {
            return R.drawable.ic_visa_new;
        }
        if (typeFromCard != null) {
            CreditCardLogos.Companion companion2 = CreditCardLogos.Companion;
            if (companion2.getFromCreditCardType(typeFromCard).getIconResId() > 0) {
                return companion2.getFromCreditCardType(typeFromCard, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDisneyVisaComplianceArtUpdate"), false)).getIconResId();
            }
        }
        return 0;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    public int getCreditCardResourceIdByType(@Nullable String cardType) {
        if (cardType == null) {
            return 0;
        }
        CreditCardUtils.CreditCardType.Companion companion = CreditCardUtils.CreditCardType.Companion;
        CreditCardUtils.CreditCardType fromShortName = companion.getFromShortName(cardType);
        if (fromShortName == null && (fromShortName = companion.getFromName(cardType)) == null) {
            fromShortName = CreditCardExtensionsKt.getCreditCardFromShortNameFromService(cardType);
        }
        if (fromShortName != null && fromShortName == CreditCardUtils.CreditCardType.VISA) {
            return R.drawable.ic_visa_new;
        }
        if (fromShortName != null) {
            CreditCardLogos.Companion companion2 = CreditCardLogos.Companion;
            if (companion2.getFromCreditCardType(fromShortName).getIconResId() > 0) {
                return companion2.getFromCreditCardType(fromShortName, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDisneyVisaComplianceArtUpdate"), false)).getIconResId();
            }
        }
        return 0;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getDLRVisaLabel() {
        String string = this.context.getString(R.string.dine_dlr_visa_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getDineDayNameWithSeparator(@NotNull String dayName) {
        Intrinsics.checkNotNullParameter(dayName, "dayName");
        String string = this.context.getString(R.string.dine_day_name_with_separator, dayName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getDummyCreditCardNumber() {
        String string = this.context.getString(R.string.dine_dummy_cc_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getFormattedFullName(@Nullable String firstName, @Nullable String lastName) {
        String string = this.context.getString(R.string.dine_guest_full_name_placeholder, firstName, lastName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getGratuityLabel() {
        String string = this.context.getString(R.string.dine_gratuity);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    public int getLoaderMargin() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.dine_view_binder_loader_margin);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getPersonTypeLabel(@NotNull String type, int quantity, @Nullable String adultLabel, @Nullable String childLabel, @Nullable String infantLabel) {
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        int iHashCode = type.hashCode();
        if (iHashCode == -1184183706) {
            return (type.equals(DineConstants.KEY_TYPE_PERSON_INFANT) && infantLabel != null) ? infantLabel : "";
        }
        if (iHashCode != 92676538) {
            return (iHashCode == 94631196 && type.equals(DineConstants.KEY_TYPE_PERSON_CHILD) && childLabel != null) ? childLabel : "";
        }
        return (type.equals(DineConstants.KEY_TYPE_PERSON_ADULT) && adultLabel != null) ? adultLabel : "";
        return "";
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getSubTotalLabel() {
        String string = this.context.getString(R.string.dine_subtotal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getTaxLabel() {
        String string = this.context.getString(R.string.dine_tax);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getTotalPaymentContentDescription() {
        String string = this.context.getString(R.string.dine_prices_are_in_usd_content_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getTotalPaymentDescription() {
        String string = this.context.getString(R.string.dine_prices_are_in_usd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getTotalPaymentHeading() {
        String string = this.context.getString(R.string.dine_total_payment_due);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper
    @NotNull
    public String getWDWVisaLabel() {
        String string = this.context.getString(R.string.dine_wdw_visa_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
