package com.disney.wdpro.base_sales_ui_lib.checkout.errors;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.parsers.TargetCheckBoxResponse;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.google.common.base.s;
import com.google.common.collect.h1;
import com.google.common.collect.t1;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public final class ValidationErrorHolder {
    private final boolean abTestWithTicketSales;
    private final TargetCheckBoxResponse acceptTermsAndConditionsCheckboxABResponse;
    private final Map<Set<TicketOrderForm.ValidationReasons>, ValidationError> validationReasonsToInfoMap;

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.checkout.errors.ValidationErrorHolder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$checkout$TicketOrderForm$ValidationReasons;

        static {
            int[] iArr = new int[TicketOrderForm.ValidationReasons.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$checkout$TicketOrderForm$ValidationReasons = iArr;
            try {
                iArr[TicketOrderForm.ValidationReasons.TICKETS_NOT_ASSIGNED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$checkout$TicketOrderForm$ValidationReasons[TicketOrderForm.ValidationReasons.INVALID_SECURITY_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$checkout$TicketOrderForm$ValidationReasons[TicketOrderForm.ValidationReasons.CREDIT_CARD_MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ValidationErrorHolder(Context context, boolean z, TargetCheckBoxResponse targetCheckBoxResponse) {
        this.acceptTermsAndConditionsCheckboxABResponse = targetCheckBoxResponse;
        this.abTestWithTicketSales = z;
        this.validationReasonsToInfoMap = createValidationReasonsInfoMap(context);
    }

    private Map<Set<TicketOrderForm.ValidationReasons>, ValidationError> createValidationReasonsInfoMap(Context context) {
        HashMap mapT = t1.t();
        Resources resources = context.getResources();
        ValidationError validationError = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_error_tickets_not_assigned_validation_message));
        ValidationError validationError2 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_error_gov_id_not_assigned_validation_message));
        ValidationError validationError3 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_insufficient_demographic_data_validation_message));
        ValidationError validationError4 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_electronic_consent_validation_message));
        ValidationError validationError5 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_monthly_agreement_validation_message));
        ValidationError validationError6 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_error_t_and_c_not_accepted_validation_message));
        ValidationError validationError7 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_payment_validation_message));
        ValidationError validationError8 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_cvv_validation_message));
        ValidationError validationError9 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_error_credit_card_t_and_c_not_accepted_validation_message));
        ValidationError validationError10 = new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), resources.getString(R.string.ticket_sales_cvv_t_and_c_not_accepted_validation_message));
        TicketOrderForm.ValidationReasons validationReasons = TicketOrderForm.ValidationReasons.TICKETS_NOT_ASSIGNED;
        mapT.put(EnumSet.of(validationReasons), getErrorMessage(resources, validationReasons, validationError));
        TicketOrderForm.ValidationReasons validationReasons2 = TicketOrderForm.ValidationReasons.GOV_ID_NOT_ASSIGNED;
        mapT.put(EnumSet.of(validationReasons2), getErrorMessage(resources, validationReasons2, validationError2));
        TicketOrderForm.ValidationReasons validationReasons3 = TicketOrderForm.ValidationReasons.TERMS_AND_CONDITIONS_NOT_CONFIRMED;
        mapT.put(EnumSet.of(validationReasons3), getErrorMessage(resources, validationReasons3, validationError6));
        TicketOrderForm.ValidationReasons validationReasons4 = TicketOrderForm.ValidationReasons.CREDIT_CARD_MISSING;
        mapT.put(EnumSet.of(validationReasons4), getErrorMessage(resources, validationReasons4, validationError7));
        TicketOrderForm.ValidationReasons validationReasons5 = TicketOrderForm.ValidationReasons.INVALID_SECURITY_CODE;
        mapT.put(EnumSet.of(validationReasons5), getErrorMessage(resources, validationReasons5, validationError8));
        TicketOrderForm.ValidationReasons validationReasons6 = TicketOrderForm.ValidationReasons.DEMOGRAPHIC_DATA_NOT_AVAILABLE_FOR_ALL_GUESTS;
        mapT.put(EnumSet.of(validationReasons6), getErrorMessage(resources, validationReasons6, validationError3));
        TicketOrderForm.ValidationReasons validationReasons7 = TicketOrderForm.ValidationReasons.ELECTRONIC_CONSENT_NOT_ACCEPTED;
        mapT.put(EnumSet.of(validationReasons7), getErrorMessage(resources, validationReasons7, validationError4));
        TicketOrderForm.ValidationReasons validationReasons8 = TicketOrderForm.ValidationReasons.MONTHLY_CONTRACT_NOT_SIGNED;
        mapT.put(EnumSet.of(validationReasons8), getErrorMessage(resources, validationReasons8, validationError5));
        mapT.put(EnumSet.of(validationReasons4, validationReasons3), validationError9);
        mapT.put(EnumSet.of(validationReasons4, validationReasons5), validationError7);
        mapT.put(EnumSet.of(validationReasons5, validationReasons3), validationError10);
        mapT.put(EnumSet.of(validationReasons4, validationReasons3, validationReasons5), validationError9);
        return mapT;
    }

    private Set<TicketOrderForm.ValidationReasons> filterValidationsBasedOnPriority(Set<TicketOrderForm.ValidationReasons> set) {
        TicketOrderForm.ValidationReasons validationReasons = TicketOrderForm.ValidationReasons.TICKETS_NOT_ASSIGNED;
        if (set.contains(validationReasons)) {
            return h1.z(validationReasons);
        }
        TicketOrderForm.ValidationReasons validationReasons2 = TicketOrderForm.ValidationReasons.GOV_ID_NOT_ASSIGNED;
        if (set.contains(validationReasons2)) {
            return h1.z(validationReasons2);
        }
        TicketOrderForm.ValidationReasons validationReasons3 = TicketOrderForm.ValidationReasons.DEMOGRAPHIC_DATA_NOT_AVAILABLE_FOR_ALL_GUESTS;
        if (set.contains(validationReasons3)) {
            return h1.z(validationReasons3);
        }
        TicketOrderForm.ValidationReasons validationReasons4 = TicketOrderForm.ValidationReasons.ELECTRONIC_CONSENT_NOT_ACCEPTED;
        if (set.contains(validationReasons4)) {
            return h1.z(validationReasons4);
        }
        TicketOrderForm.ValidationReasons validationReasons5 = TicketOrderForm.ValidationReasons.MONTHLY_CONTRACT_NOT_SIGNED;
        return set.contains(validationReasons5) ? h1.z(validationReasons5) : set;
    }

    private ValidationError getErrorMessage(Resources resources, TicketOrderForm.ValidationReasons validationReasons, ValidationError validationError) {
        ValidationError validationErrorReplace;
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$checkout$TicketOrderForm$ValidationReasons[validationReasons.ordinal()];
        if ((i != 1 && i != 2 && i != 3) || !this.abTestWithTicketSales || !this.acceptTermsAndConditionsCheckboxABResponse.getErrorText().d()) {
            return validationError;
        }
        StringBuilder sb = new StringBuilder();
        if (validationError.getMessageString().contains(".")) {
            validationErrorReplace = validationError;
            validationErrorReplace = validationError.getMessageString().replace(".", TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        }
        validationErrorReplace = validationError;
        sb.append(validationErrorReplace);
        sb.append(this.acceptTermsAndConditionsCheckboxABResponse.getErrorText().c());
        return new ValidationError(resources.getString(R.string.ticket_sales_almost_there_title), sb.toString());
    }

    public ValidationError getValidationError(Set<TicketOrderForm.ValidationReasons> set) {
        s.t(set, "invalidReasons == null");
        return this.validationReasonsToInfoMap.get(filterValidationsBasedOnPriority(set));
    }
}
