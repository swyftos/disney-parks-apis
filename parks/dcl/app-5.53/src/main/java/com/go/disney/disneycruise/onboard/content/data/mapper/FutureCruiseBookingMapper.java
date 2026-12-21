package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.model.BookingEmailScreen;
import com.go.disney.disneycruise.onboard.content.data.model.BookingRoomsSelection;
import com.go.disney.disneycruise.onboard.content.data.model.BookingTravelAgent;
import com.go.disney.disneycruise.onboard.content.data.model.DepositPayment;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseBooking;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseCta;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseInput;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseMedia;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseModal;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseOrderRow;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentAlertSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCreditCardSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCtaSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentHeaderSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentIllustrationSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentPinSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentStateroomItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentStateroomSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentTermsConditionsSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentTotalSectionItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseBookingMapper extends BaseMapper {
    protected static final String ROOM_SELECTION_DESCRIPTION_1 = "description1";
    protected static final String ROOM_SELECTION_DESCRIPTION_2 = "description2";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_ALERT = "0000009";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_CTA = "0000015";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_HEADER = "0000020";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_ILLUSTRATION = "00000040";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_METHOD = "0000010";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_PIN = "0000013";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_STATEROOMS = "0000011";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_TERMS = "0000014";
    public static final String SECTION_CODE_DEPOSIT_PAYMENT_TOTAL = "0000012";
    public static final String SECTION_CODE_EMAIL_SCREEN = "0000023";
    public static final String SECTION_CODE_ROOM_SELECTION = "0000022";
    public static final String SECTION_CODE_TRAVEL_AGENT = "0000024";

    @Inject
    public FutureCruiseBookingMapper(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        super(contentMetricsAnalyticsHelper);
    }

    public FutureCruiseBooking arrayToFutureCruiseBooking(JSONArray jsonArray) throws JSONException {
        FutureCruiseBooking futureCruiseBooking = new FutureCruiseBooking();
        futureCruiseBooking.setBookingRoomsSelection(buildRoomSelectionSectionItem(jsonArray.getJSONObject(0).getJSONArray(OnBoardMetricsAnalyticsConstants.SECTIONS).getJSONObject(0)));
        futureCruiseBooking.setBookingEmailScreen(buildEmailSectionItem(jsonArray.getJSONObject(1).getJSONArray(OnBoardMetricsAnalyticsConstants.SECTIONS).getJSONObject(0)));
        if (jsonArray.length() > 3) {
            futureCruiseBooking.setBookingTravelAgent(buildTravelAgentSectionItem(jsonArray.getJSONObject(2).getJSONArray(OnBoardMetricsAnalyticsConstants.SECTIONS).getJSONObject(0)));
            futureCruiseBooking.setBookingDepositPayment(setDepositPaymentSections(jsonArray.getJSONObject(3).getJSONArray(OnBoardMetricsAnalyticsConstants.SECTIONS)));
            return futureCruiseBooking;
        }
        if (jsonArray.length() > 2) {
            futureCruiseBooking.setBookingDepositPayment(setDepositPaymentSections(jsonArray.getJSONObject(2).getJSONArray(OnBoardMetricsAnalyticsConstants.SECTIONS)));
        }
        return futureCruiseBooking;
    }

    private DepositPayment setDepositPaymentSections(JSONArray jsonArray) throws JSONException {
        DepositPayment depositPayment = new DepositPayment(new ArrayList());
        for (int i = 0; i < jsonArray.length(); i++) {
            if (!jsonArray.getJSONObject(i).isNull("code")) {
                String string = jsonArray.getJSONObject(i).getString("code");
                string.getClass();
                switch (string) {
                    case "00000040":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_ILLUSTRATION, buildDepositPaymentIllustrationSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000009":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_ALERT, buildDepositPaymentAlertSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000010":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_METHOD, buildDepositPaymentMethodSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000011":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_STATEROOMS, buildDepositPaymentStateroomsSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000012":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_TOTAL, buildDepositPaymentTotalSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000013":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_PIN, buildDepositPaymentPinSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000014":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_TERMS, buildDepositPaymentTermsSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000015":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_CTA, buildDepositPaymentCtaSectionItem(jsonArray.getJSONObject(i))));
                        break;
                    case "0000020":
                        depositPayment.getSections().add(new FutureCruiseSection(SECTION_CODE_DEPOSIT_PAYMENT_HEADER, buildDepositPaymentHeaderSectionItem(jsonArray.getJSONObject(i))));
                        break;
                }
            }
        }
        return depositPayment;
    }

    private BookingRoomsSelection buildRoomSelectionSectionItem(JSONObject object) throws JSONException {
        FutureCruiseMedia media = BaseMapper.getMedia(object, "illustration");
        List<FutureCruiseCta> ctaList = BaseMapper.getCtaList(object);
        return new BookingRoomsSelection(object.getString("topText"), object.getString("title"), object.getString(ROOM_SELECTION_DESCRIPTION_1), media != null ? media.getMediaPath() : "", ctaList.get(0).getLabel(), object.getString(ROOM_SELECTION_DESCRIPTION_2), ctaList.get(1).getLabel(), ctaList.get(2).getLabel());
    }

    private BookingEmailScreen buildEmailSectionItem(JSONObject object) throws JSONException {
        String placeholder;
        String label;
        FutureCruiseMedia media = BaseMapper.getMedia(object, "illustration");
        FutureCruiseCta cta = BaseMapper.getCta(object);
        FutureCruiseInput input = BaseMapper.getInput(object);
        String string = object.getString("topText");
        String string2 = object.getString("title");
        String string3 = object.getString("description");
        String error = "";
        String mediaPath = media != null ? media.getMediaPath() : "";
        if (input == null) {
            placeholder = "";
        } else {
            placeholder = input.getPlaceholder();
        }
        if (cta == null) {
            label = "";
        } else {
            label = cta.getLabel();
        }
        String pattern = input != null ? input.getPattern() : null;
        if (input != null) {
            error = input.getError();
        }
        return new BookingEmailScreen(string, string2, string3, mediaPath, placeholder, label, pattern, error, "");
    }

    private BookingTravelAgent buildTravelAgentSectionItem(JSONObject object) throws JSONException {
        String label;
        String label2;
        FutureCruiseMedia media = BaseMapper.getMedia(object, "illustration");
        List<FutureCruiseCta> ctaList = BaseMapper.getCtaList(object);
        FutureCruiseModal modal = BaseMapper.getModal(object);
        List<FutureCruiseCta> ctas = modal != null ? modal.getCtas() : new ArrayList<>();
        if (ctas.size() > 1) {
            String label3 = ctas.get(0).getLabel();
            label2 = ctas.get(1).getLabel();
            label = label3;
        } else if (ctas.size() == 1) {
            label = ctas.get(0).getLabel();
            label2 = "";
        } else {
            label = "";
            label2 = label;
        }
        return new BookingTravelAgent(object.getString("topText"), object.getString("title"), object.getString("description"), media != null ? media.getMediaPath() : "", "", ctaList.get(0).getLabel(), ctaList.get(1).getLabel(), modal != null ? modal.getTitle() : "", modal != null ? modal.getDescription() : "", label, label2);
    }

    private DepositPaymentHeaderSectionItem buildDepositPaymentHeaderSectionItem(JSONObject object) throws JSONException {
        return new DepositPaymentHeaderSectionItem(object.getString("topText"), object.getString("title"));
    }

    private DepositPaymentStateroomSectionItem buildDepositPaymentStateroomsSectionItem(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (FutureCruiseOrderRow futureCruiseOrderRow : BaseMapper.getOrderRowList(object)) {
            arrayList.add(new DepositPaymentStateroomItem(futureCruiseOrderRow.getTitle(), futureCruiseOrderRow.getCurrencySymbol() + BaseMapper.precision.format(futureCruiseOrderRow.getAmount()), futureCruiseOrderRow.getAmount().doubleValue(), true));
        }
        return new DepositPaymentStateroomSectionItem(arrayList);
    }

    private DepositPaymentTotalSectionItem buildDepositPaymentTotalSectionItem(JSONObject object) throws JSONException {
        String title;
        String currencySymbol;
        String subtitle;
        String str;
        List<FutureCruiseOrderRow> orderRowList = BaseMapper.getOrderRowList(object);
        if (orderRowList != null && orderRowList.size() > 0) {
            FutureCruiseOrderRow futureCruiseOrderRow = orderRowList.get(0);
            title = futureCruiseOrderRow.getTitle();
            subtitle = futureCruiseOrderRow.getSubtitle();
            str = futureCruiseOrderRow.getCurrencySymbol() + BaseMapper.precision.format(futureCruiseOrderRow.getAmount());
            currencySymbol = futureCruiseOrderRow.getCurrencySymbol();
        } else {
            title = "";
            currencySymbol = "";
            subtitle = currencySymbol;
            str = subtitle;
        }
        return new DepositPaymentTotalSectionItem(title, str, subtitle, currencySymbol);
    }

    private DepositPaymentAlertSectionItem buildDepositPaymentAlertSectionItem(JSONObject object) throws JSONException {
        return new DepositPaymentAlertSectionItem(object.getString("icon"), object.isNull("title") ? "" : object.getString("title"), object.isNull("altTitle") ? "" : object.getString("altTitle"), true);
    }

    private DepositPaymentCreditCardSectionItem buildDepositPaymentMethodSectionItem(JSONObject object) throws JSONException {
        FutureCruiseInput input = BaseMapper.getInput(object);
        FutureCruiseCta cta = BaseMapper.getCta(object);
        FutureCruiseMedia media = BaseMapper.getMedia(object, "thumbnail");
        return new DepositPaymentCreditCardSectionItem(!object.isNull("title") ? object.getString("title") : "", media != null ? media.getMediaPath() : "", !object.isNull("description") ? object.getString("description") : "", cta != null ? cta.getLabel() : "", media != null ? media.getAccessibilityDescription() : "", input != null ? input.getPlaceholder() : "", input != null ? input.getMaxLength() : 0, "");
    }

    private DepositPaymentPinSectionItem buildDepositPaymentPinSectionItem(JSONObject object) throws JSONException {
        FutureCruiseInput input = BaseMapper.getInput(object);
        FutureCruiseCta cta = BaseMapper.getCta(object);
        return new DepositPaymentPinSectionItem(!object.isNull("title") ? object.getString("title") : "", !object.isNull("description") ? object.getString("description") : "", input != null ? input.getPlaceholder() : "", cta != null ? cta.getLabel() : "", "");
    }

    private DepositPaymentTermsConditionsSectionItem buildDepositPaymentTermsSectionItem(JSONObject object) throws JSONException {
        return new DepositPaymentTermsConditionsSectionItem(!object.isNull("description") ? object.getString("description") : "");
    }

    private DepositPaymentCtaSectionItem buildDepositPaymentCtaSectionItem(JSONObject object) throws JSONException {
        FutureCruiseCta cta = BaseMapper.getCta(object);
        return new DepositPaymentCtaSectionItem(cta != null ? cta.getLabel() : "", cta != null && cta.isEnabled());
    }

    private DepositPaymentIllustrationSectionItem buildDepositPaymentIllustrationSectionItem(JSONObject object) throws JSONException {
        FutureCruiseMedia media = BaseMapper.getMedia(object, "illustration");
        return new DepositPaymentIllustrationSectionItem(media != null ? media.getMediaPath() : "");
    }
}
