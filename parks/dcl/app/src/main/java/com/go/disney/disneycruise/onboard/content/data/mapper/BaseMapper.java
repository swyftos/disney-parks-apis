package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseBullet;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseCta;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseInput;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseMedia;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseModal;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseOrderRow;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSchedule;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSubCard;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BaseMapper {
    protected static final String ALT_TITLE = "altTitle";
    protected static final String BULLETS = "bullets";
    protected static final String CODE = "code";
    protected static final String CTAS = "ctas";
    protected static final String CTA_ACTION = "action";
    protected static final String CTA_ENABLED = "enabled";
    protected static final String CTA_LABEL = "label";
    protected static final String DESCRIPTION = "description";
    protected static final String DETAIL = "detail";
    protected static final String ICON = "icon";
    protected static final String ILLUSTRATION = "illustration";
    protected static final String IMAGE = "image";
    protected static final String INPUT = "input";
    protected static final String INPUT_ERROR = "error";
    protected static final String INPUT_MAX_LENGTH = "maxLength";
    protected static final String INPUT_PATTERN = "pattern";
    protected static final String INPUT_PLACEHOLDER = "placeholder";
    protected static final String MEDIA = "media";
    protected static final String MEDIA_ACCESSIBILITY_DESCRIPTION = "accessibilityDescription";
    protected static final String MEDIA_ASPECT_RATIO = "aspectRatio";
    protected static final String MEDIA_DURATION = "duration";
    protected static final String MEDIA_PATH = "mediaPath";
    protected static final String MEDIA_TYPE = "mediaType";
    protected static final String MODAL = "modal";
    protected static final String ORDER_ROWS = "rows";
    protected static final String ORDER_ROW_AMOUNT = "amount";
    protected static final String ORDER_ROW_CURRENCY_SYMBOL = "currencySymbol";
    protected static final String SCHEDULES = "schedules";
    protected static final String SCHEDULE_DATE = "date";
    protected static final String SCHEDULE_END_TIME = "endTime";
    protected static final String SCHEDULE_START_TIME = "startTime";
    protected static final String SECTIONS = "sections";
    public static final String SECTION_CODE_CTA = "0000019";
    protected static final String SHOW_DIVIDER = "showDivider";
    public static final String SUBCARD = "subcard";
    protected static final String SUBTITLE = "subtitle";
    protected static final String THUMBNAIL = "thumbnail";
    protected static final String TITLE = "title";
    protected static final String TOP_TEXT = "topText";
    public static DecimalFormat precision = new DecimalFormat("0.00");

    protected BaseMapper(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
    }

    protected static Boolean isValidJsonArray(JSONObject object, String key) {
        try {
            return Boolean.valueOf(!object.isNull(key) && object.getJSONArray(key).length() > 0);
        } catch (JSONException unused) {
            return Boolean.FALSE;
        }
    }

    protected static List<FutureCruiseCta> getCtaList(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (isValidJsonArray(object, CTAS).booleanValue()) {
            JSONArray jSONArray = object.getJSONArray(CTAS);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                FutureCruiseCta futureCruiseCta = new FutureCruiseCta();
                futureCruiseCta.setLabel(!jSONObject.isNull("label") ? jSONObject.getString("label") : "");
                futureCruiseCta.setAction(!jSONObject.isNull("action") ? jSONObject.getString("action") : "");
                futureCruiseCta.setCode(jSONObject.isNull("code") ? "" : jSONObject.getString("code"));
                futureCruiseCta.setEnabled(!jSONObject.isNull("enabled") && jSONObject.getBoolean("enabled"));
                arrayList.add(futureCruiseCta);
            }
        }
        return arrayList;
    }

    protected static List<FutureCruiseMedia> getMediaList(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (isValidJsonArray(object, "media").booleanValue()) {
            JSONArray jSONArray = object.getJSONArray("media");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                FutureCruiseMedia futureCruiseMedia = new FutureCruiseMedia();
                String string = "";
                futureCruiseMedia.setMediaType(!jSONObject.isNull("mediaType") ? jSONObject.getString("mediaType") : "");
                futureCruiseMedia.setMediaPath(!jSONObject.isNull("mediaPath") ? jSONObject.getString("mediaPath") : "");
                futureCruiseMedia.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
                futureCruiseMedia.setDuration(!jSONObject.isNull("duration") ? jSONObject.getInt("duration") : ActivityTrace.MAX_TRACES);
                futureCruiseMedia.setAspectRatio(!jSONObject.isNull(MEDIA_ASPECT_RATIO) ? jSONObject.getString(MEDIA_ASPECT_RATIO) : "");
                futureCruiseMedia.setAccessibilityDescription(!jSONObject.isNull(MEDIA_ACCESSIBILITY_DESCRIPTION) ? jSONObject.getString(MEDIA_ACCESSIBILITY_DESCRIPTION) : "");
                if (!jSONObject.isNull("code")) {
                    string = jSONObject.getString("code");
                }
                futureCruiseMedia.setCode(string);
                arrayList.add(futureCruiseMedia);
            }
        }
        return arrayList;
    }

    protected static List<FutureCruiseBullet> getBulletList(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (isValidJsonArray(object, BULLETS).booleanValue()) {
            JSONArray jSONArray = object.getJSONArray(BULLETS);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                FutureCruiseBullet futureCruiseBullet = new FutureCruiseBullet();
                String string = "";
                futureCruiseBullet.setIcon(!jSONObject.isNull("icon") ? jSONObject.getString("icon") : "");
                futureCruiseBullet.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
                if (!jSONObject.isNull("code")) {
                    string = jSONObject.getString("code");
                }
                futureCruiseBullet.setCode(string);
                arrayList.add(futureCruiseBullet);
            }
        }
        return arrayList;
    }

    protected static List<FutureCruiseOrderRow> getOrderRowList(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (isValidJsonArray(object, ORDER_ROWS).booleanValue()) {
            JSONArray jSONArray = object.getJSONArray(ORDER_ROWS);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                FutureCruiseOrderRow futureCruiseOrderRow = new FutureCruiseOrderRow();
                String string = "";
                futureCruiseOrderRow.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
                futureCruiseOrderRow.setSubtitle(!jSONObject.isNull(SUBTITLE) ? jSONObject.getString(SUBTITLE) : "");
                futureCruiseOrderRow.setAmount(Double.valueOf(!jSONObject.isNull(ORDER_ROW_AMOUNT) ? jSONObject.getDouble(ORDER_ROW_AMOUNT) : FolioConstants.AMOUNT_ZERO));
                futureCruiseOrderRow.setCurrencySymbol(!jSONObject.isNull(ORDER_ROW_CURRENCY_SYMBOL) ? jSONObject.getString(ORDER_ROW_CURRENCY_SYMBOL) : "");
                if (!jSONObject.isNull("code")) {
                    string = jSONObject.getString("code");
                }
                futureCruiseOrderRow.setCode(string);
                arrayList.add(futureCruiseOrderRow);
            }
        }
        return arrayList;
    }

    protected static List<FutureCruiseSchedule> getScheduleList(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (isValidJsonArray(object, SCHEDULES).booleanValue()) {
            JSONArray jSONArray = object.getJSONArray(SCHEDULES);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                FutureCruiseSchedule futureCruiseSchedule = new FutureCruiseSchedule();
                String string = "";
                futureCruiseSchedule.setDate(!jSONObject.isNull("date") ? jSONObject.getString("date") : "");
                futureCruiseSchedule.setStartTime(!jSONObject.isNull(SCHEDULE_START_TIME) ? jSONObject.getString(SCHEDULE_START_TIME) : "");
                futureCruiseSchedule.setEndTime(!jSONObject.isNull(SCHEDULE_END_TIME) ? jSONObject.getString(SCHEDULE_END_TIME) : "");
                if (!jSONObject.isNull("code")) {
                    string = jSONObject.getString("code");
                }
                futureCruiseSchedule.setCode(string);
                arrayList.add(futureCruiseSchedule);
            }
        }
        return arrayList;
    }

    protected static FutureCruiseSubCard getSubCard(JSONObject object) throws JSONException {
        if (object.isNull(SUBCARD)) {
            return null;
        }
        JSONObject jSONObject = object.getJSONObject(SUBCARD);
        FutureCruiseSubCard futureCruiseSubCard = new FutureCruiseSubCard();
        futureCruiseSubCard.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
        futureCruiseSubCard.setRows(getOrderRowList(jSONObject));
        futureCruiseSubCard.setCode(jSONObject.isNull("code") ? "" : jSONObject.getString("code"));
        return futureCruiseSubCard;
    }

    protected static FutureCruiseInput getInput(JSONObject object) throws JSONException {
        if (object.isNull(INPUT)) {
            return null;
        }
        JSONObject jSONObject = object.getJSONObject(INPUT);
        FutureCruiseInput futureCruiseInput = new FutureCruiseInput();
        futureCruiseInput.setPlaceholder(!jSONObject.isNull(INPUT_PLACEHOLDER) ? jSONObject.getString(INPUT_PLACEHOLDER) : "");
        futureCruiseInput.setError(!jSONObject.isNull("error") ? jSONObject.getString("error") : "");
        futureCruiseInput.setPattern(!jSONObject.isNull(INPUT_PATTERN) ? jSONObject.getString(INPUT_PATTERN) : "");
        futureCruiseInput.setMaxLength(!jSONObject.isNull(INPUT_MAX_LENGTH) ? jSONObject.getInt(INPUT_MAX_LENGTH) : 0);
        futureCruiseInput.setCode(jSONObject.isNull("code") ? "" : jSONObject.getString("code"));
        return futureCruiseInput;
    }

    protected static FutureCruiseModal getModal(JSONObject object) throws JSONException {
        if (object.isNull(MODAL)) {
            return null;
        }
        JSONObject jSONObject = object.getJSONObject(MODAL);
        FutureCruiseModal futureCruiseModal = new FutureCruiseModal();
        futureCruiseModal.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
        futureCruiseModal.setDescription(!jSONObject.isNull("description") ? jSONObject.getString("description") : "");
        futureCruiseModal.setCtas(getCtaList(jSONObject));
        futureCruiseModal.setCode(jSONObject.isNull("code") ? "" : jSONObject.getString("code"));
        return futureCruiseModal;
    }

    protected static FutureCruiseMedia getMedia(JSONObject object, String key) throws JSONException {
        if (object.isNull(key)) {
            return null;
        }
        JSONObject jSONObject = object.getJSONObject(key);
        FutureCruiseMedia futureCruiseMedia = new FutureCruiseMedia();
        futureCruiseMedia.setMediaType(!jSONObject.isNull("mediaType") ? jSONObject.getString("mediaType") : "");
        futureCruiseMedia.setMediaPath(!jSONObject.isNull("mediaPath") ? jSONObject.getString("mediaPath") : "");
        futureCruiseMedia.setTitle(!jSONObject.isNull("title") ? jSONObject.getString("title") : "");
        futureCruiseMedia.setDuration(!jSONObject.isNull("duration") ? jSONObject.getInt("duration") : ActivityTrace.MAX_TRACES);
        futureCruiseMedia.setAspectRatio(!jSONObject.isNull(MEDIA_ASPECT_RATIO) ? jSONObject.getString(MEDIA_ASPECT_RATIO) : "");
        futureCruiseMedia.setAccessibilityDescription(!jSONObject.isNull(MEDIA_ACCESSIBILITY_DESCRIPTION) ? jSONObject.getString(MEDIA_ACCESSIBILITY_DESCRIPTION) : "");
        futureCruiseMedia.setCode(jSONObject.isNull("code") ? "" : jSONObject.getString("code"));
        return futureCruiseMedia;
    }

    protected static FutureCruiseCta getCta(JSONObject object) throws JSONException {
        List<FutureCruiseCta> ctaList = getCtaList(object);
        if (ctaList.size() > 0) {
            return ctaList.get(0);
        }
        return null;
    }
}
