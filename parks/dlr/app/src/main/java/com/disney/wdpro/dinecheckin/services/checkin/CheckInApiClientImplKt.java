package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ContactInfo;
import com.disney.wdpro.dinecheckin.services.checkin.model.PartyMixSelection;
import com.disney.wdpro.dinecheckin.services.checkin.model.QuestionnaireSelections;
import com.disney.wdpro.dinecheckin.services.checkin.model.Selection;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"buildSubmitCheckInBody", "Lcom/google/gson/JsonObject;", "submitCheckInRequest", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "buildReservationNumberBody", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInApiClientImpl.kt\ncom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClientImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n1869#2:193\n1869#2,2:194\n1870#2:196\n*S KotlinDebug\n*F\n+ 1 CheckInApiClientImpl.kt\ncom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClientImplKt\n*L\n145#1:193\n150#1:194,2\n145#1:196\n*E\n"})
public final class CheckInApiClientImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject buildReservationNumberBody(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(CheckInServiceConstantsKt.BODY_RESERVATION_ID, str);
        return jsonObject;
    }

    @NotNull
    public static final JsonObject buildSubmitCheckInBody(@NotNull SubmitCheckInRequest submitCheckInRequest) {
        Intrinsics.checkNotNullParameter(submitCheckInRequest, "submitCheckInRequest");
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        PartyMixSelection partyMix = submitCheckInRequest.getPartyMix();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty(CheckInServiceConstantsKt.PROPERTY_ADULT, Integer.valueOf(partyMix.getAdult()));
        jsonObject3.addProperty(CheckInServiceConstantsKt.PROPERTY_CHILD, Integer.valueOf(partyMix.getChild()));
        jsonObject3.addProperty(CheckInServiceConstantsKt.PROPERTY_INFANT, Integer.valueOf(partyMix.getInfant()));
        jsonObject2.add("partyMix", jsonObject3);
        JsonArray jsonArray = new JsonArray();
        for (QuestionnaireSelections questionnaireSelections : submitCheckInRequest.getSelections()) {
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty(CheckInServiceConstantsKt.PROPERTY_SECTION, questionnaireSelections.getSection());
            jsonObject4.addProperty(CheckInServiceConstantsKt.PROPERTY_TITLE, questionnaireSelections.getTitle());
            JsonArray jsonArray2 = new JsonArray();
            for (Selection selection : questionnaireSelections.getSelections()) {
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty(CheckInServiceConstantsKt.PROPERTY_CODE, selection.getCode());
                Integer count = selection.getCount();
                if (count != null) {
                    jsonObject5.addProperty(CheckInServiceConstantsKt.PROPERTY_COUNT, Integer.valueOf(count.intValue()));
                }
                jsonArray2.add(jsonObject5);
            }
            Unit unit = Unit.INSTANCE;
            jsonObject4.add(CheckInServiceConstantsKt.PROPERTY_SELECTIONS, jsonArray2);
            jsonArray.add(jsonObject4);
        }
        jsonObject2.add(CheckInServiceConstantsKt.PROPERTY_QUESTIONNAIRE_SELECTIONS, jsonArray);
        ContactInfo contactInfo = submitCheckInRequest.getContactInfo();
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER, contactInfo.getPhoneNumber());
        jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER_FORMATTED, contactInfo.getFormattedPhoneNumber());
        jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_US_PHONE_NUMBER, contactInfo.getUsPhoneNumber());
        jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_SEND_TEXT_MESSAGE, contactInfo.getSendTextMessage());
        String firstName = contactInfo.getFirstName();
        if (firstName != null && firstName.length() != 0) {
            jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_FIRST_NAME, contactInfo.getFirstName());
        }
        String lastName = contactInfo.getLastName();
        if (lastName != null && lastName.length() != 0) {
            jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_LAST_NAME, contactInfo.getLastName());
        }
        jsonObject6.addProperty(CheckInServiceConstantsKt.PROPERTY_SWID, contactInfo.getSwid());
        jsonObject2.add(CheckInServiceConstantsKt.PROPERTY_CONTACT_INFO, jsonObject6);
        jsonObject.add(CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, jsonObject2);
        return jsonObject;
    }
}
