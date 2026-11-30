package com.disney.wdpro.service.business.dining;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningPaymentReference;
import com.disney.wdpro.service.model.dining.SpecialRequest;
import com.disney.wdpro.service.util.URLUtils;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.collect.u0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class UpdateDiningOrder {
    private l.d<Void> addPaymentRequest;
    private l.d<Void> specialRequest;
    private l.d<Void> updateParticipantRequest;

    private static class AddReferenceModel {
        String amount;
        String currency;
        DiningPaymentReference paymentReference;

        private AddReferenceModel() {
        }
    }

    private static class Name {
        String firstName;
        String lastName;

        private Name() {
        }
    }

    private static class Participant {
        String age;
        String emailAddress;
        Name name;
        Phone phoneNumber;
        boolean primary;

        private Participant() {
            this.name = new Name();
            this.phoneNumber = new Phone();
        }
    }

    private static class Phone {
        String number;
        String type;

        private Phone() {
        }
    }

    public UpdateDiningOrder(y yVar, DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, String str, String str2, String str3, String str4, String str5) {
        updateParticipant(yVar, diningOrder, AnalyticsConstants.CONTEXT_VALUE_ONE, str2, str3, str4, str, str5, true);
        addPayment(yVar, diningOrder, diningPaymentReference);
        SpecialRequest.SpecialRequestForm form = diningOrder.getItem().getSpecialRequestForm().getForm();
        String selectedOptions = getSelectedOptions(APIConstants.UrlParams.ALLERGIES, (form.getAllergies() == null || form.getAllergies().getOptions() == null) ? u0.h() : form.getAllergies().getOptions());
        String selectedOptions2 = getSelectedOptions(APIConstants.UrlParams.ACCESSIBILITY_REQUESTS, (form.getAccessibilityRequests() == null || form.getAccessibilityRequests().getOptions() == null) ? u0.h() : form.getAccessibilityRequests().getOptions());
        if (selectedOptions.length() > 0 || selectedOptions2.length() > 0) {
            setSpecialRequests(yVar, diningOrder, selectedOptions, selectedOptions2);
        }
    }

    private boolean getResponseResult(f0<Void> f0Var) {
        return f0Var != null && f0Var.d() >= 200 && f0Var.d() <= 299;
    }

    public void addPayment(y yVar, DiningOrder diningOrder, DiningPaymentReference diningPaymentReference) {
        AddReferenceModel addReferenceModel = new AddReferenceModel();
        addReferenceModel.paymentReference = diningPaymentReference;
        addReferenceModel.currency = diningOrder.getPricing().getCurrency();
        addReferenceModel.amount = diningOrder.getPricing().getTotal();
        this.addPaymentRequest = yVar.d(URLUtils.getUrlFromMap(diningOrder.getLinks(), "addPayment"), Void.class).b().d().m().p(addReferenceModel);
    }

    public boolean execute() throws IOException {
        l.d<Void> dVar = this.specialRequest;
        boolean responseResult = dVar != null ? getResponseResult(dVar.i()) : true;
        l.d<Void> dVar2 = this.updateParticipantRequest;
        boolean responseResult2 = dVar2 != null ? getResponseResult(dVar2.i()) : true;
        l.d<Void> dVar3 = this.addPaymentRequest;
        return responseResult && responseResult2 && (dVar3 != null ? getResponseResult(dVar3.i()) : true);
    }

    public String getSelectedOptions(String str, List<SpecialRequest.SpecialRequestOption> list) {
        StringBuilder sb = new StringBuilder();
        for (SpecialRequest.SpecialRequestOption specialRequestOption : list) {
            if (specialRequestOption.isSelected()) {
                if (sb.length() > 0) {
                    sb.append(Constants.AMPERSAND);
                }
                if (specialRequestOption.getValue() != null) {
                    sb.append(str);
                    sb.append("=");
                    sb.append(specialRequestOption.getValue());
                }
            }
        }
        return sb.toString();
    }

    public void setSpecialRequests(y yVar, DiningOrder diningOrder, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        if (sb.length() > 0) {
            sb.append(Constants.AMPERSAND);
        }
        sb.append(str2);
        this.specialRequest = yVar.d(URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), "updateSpecialRequestsForm"), Void.class).b().p(sb.toString()).n();
    }

    public void updateParticipant(y yVar, DiningOrder diningOrder, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Participant participant = new Participant();
        participant.emailAddress = str5;
        participant.age = str6;
        participant.primary = z;
        Name name = participant.name;
        name.firstName = str2;
        name.lastName = str3;
        Phone phone = participant.phoneNumber;
        phone.number = str4;
        phone.type = com.disney.wdpro.service.model.Phone.TYPE_MOBILE;
        this.updateParticipantRequest = yVar.e(URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), APIConstants.JsonKeys.LINK_SELF), Void.class).b().d().m().f(Constants.PARTICIPANTS).g(str).u(APIConstants.UrlParams.FIELDS, "name,emailAddress,phoneNumber").p(participant);
    }

    public UpdateDiningOrder(y yVar, DiningOrder diningOrder, DiningPaymentReference diningPaymentReference) {
        if (diningPaymentReference != null) {
            addPayment(yVar, diningOrder, diningPaymentReference);
        }
        SpecialRequest.SpecialRequestForm form = diningOrder.getItem().getSpecialRequestForm().getForm();
        String selectedOptions = getSelectedOptions(APIConstants.UrlParams.ALLERGIES, (form.getAllergies() == null || form.getAllergies().getOptions() == null) ? u0.h() : form.getAllergies().getOptions());
        String selectedOptions2 = getSelectedOptions(APIConstants.UrlParams.ACCESSIBILITY_REQUESTS, (form.getAccessibilityRequests() == null || form.getAccessibilityRequests().getOptions() == null) ? u0.h() : form.getAccessibilityRequests().getOptions());
        if (selectedOptions.length() > 0 || selectedOptions2.length() > 0) {
            setSpecialRequests(yVar, diningOrder, selectedOptions, selectedOptions2);
        }
    }
}
