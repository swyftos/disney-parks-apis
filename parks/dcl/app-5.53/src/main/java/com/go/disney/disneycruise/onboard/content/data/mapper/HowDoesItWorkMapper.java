package com.go.disney.disneycruise.onboard.content.data.mapper;

import android.text.TextUtils;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseCta;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseMedia;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkCtaSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkItemSection;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkTitleSectionItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class HowDoesItWorkMapper extends BaseMapper {
    public static final String SECTION_CODE_HEADER = "0000008";
    public static final String SECTION_CODE_ITEM = "0000021";
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    @Inject
    public HowDoesItWorkMapper(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        super(contentMetricsAnalyticsHelper);
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public List<FutureCruiseSection> arrayToHowDoesItWorkSectionList(JSONArray jsonArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jsonArray.length(); i++) {
            if (!jsonArray.getJSONObject(i).isNull("code")) {
                String string = jsonArray.getJSONObject(i).getString("code");
                string.getClass();
                switch (string) {
                    case "0000008":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_HEADER, buildHowDoesItWorkHeaderSection(jsonArray.getJSONObject(i))));
                        break;
                    case "0000019":
                        arrayList.add(new FutureCruiseSection(BaseMapper.SECTION_CODE_CTA, buildHowDoesItWorkCtaSection(jsonArray.getJSONObject(i))));
                        break;
                    case "0000021":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_ITEM, buildHowDoesItWorkItemSection(jsonArray.getJSONObject(i))));
                        break;
                }
            }
        }
        return arrayList;
    }

    private HowDoesItWorkTitleSectionItem buildHowDoesItWorkHeaderSection(JSONObject object) throws JSONException {
        return new HowDoesItWorkTitleSectionItem(!object.isNull("title") ? object.getString("title") : "", object.isNull("description") ? "" : object.getString("description"));
    }

    private HowDoesItWorkItemSection buildHowDoesItWorkItemSection(JSONObject object) throws JSONException {
        FutureCruiseMedia media = BaseMapper.getMedia(object, "image");
        return new HowDoesItWorkItemSection(!object.isNull("title") ? object.getString("title") : "", !object.isNull("description") ? object.getString("description") : "", media != null ? media.getMediaPath() : "", media != null ? media.getAspectRatio() : "");
    }

    private HowDoesItWorkCtaSectionItem buildHowDoesItWorkCtaSection(JSONObject object) throws JSONException {
        FutureCruiseCta cta = BaseMapper.getCta(object);
        String label = cta != null ? cta.getLabel() : "";
        boolean z = false;
        boolean z2 = !object.isNull("showDivider") && object.getBoolean("showDivider");
        if (cta != null && isPlaceholderEnabled()) {
            z = true;
        }
        return new HowDoesItWorkCtaSectionItem(label, z2, z);
    }

    private boolean isPlaceholderEnabled() {
        return !TextUtils.isEmpty(this.remoteConfig.getFutureCruisePlaceholderMinVersion()) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getFutureCruisePlaceholderMinVersion()) <= 0 && RemoteConfig.getInstance().isFutureCruisePlaceholderEnabled();
    }
}
