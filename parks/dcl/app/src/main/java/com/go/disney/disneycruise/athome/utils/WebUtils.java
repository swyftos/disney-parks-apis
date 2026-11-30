package com.go.disney.disneycruise.athome.utils;

import com.wdpr.ee.ra.rahybrid.model.EntryPointDetails;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class WebUtils {
    private WebUtils() {
    }

    public static String getStartUrlFromEntryConfig(EntryPointDetails entryPointDetails, List<EntryPointsConfig> entryPoints) {
        String startUrl = "";
        if (entryPoints != null) {
            for (EntryPointsConfig entryPointsConfig : entryPoints) {
                if (entryPointsConfig.getId().equalsIgnoreCase(entryPointDetails.getEntryPointId())) {
                    startUrl = entryPointsConfig.getStartUrl();
                }
            }
        }
        return (android.text.TextUtils.isEmpty(startUrl) || entryPointDetails.getUrlTokens() == null) ? startUrl : replaceTokensFromUrl(entryPointDetails.getUrlTokens(), startUrl);
    }

    public static String replaceTokensFromUrl(Map<String, String> urlTokens, String startUrl) {
        for (Map.Entry<String, String> entry : urlTokens.entrySet()) {
            startUrl = startUrl.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return startUrl;
    }
}
