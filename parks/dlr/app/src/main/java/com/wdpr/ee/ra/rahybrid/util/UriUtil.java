package com.wdpr.ee.ra.rahybrid.util;

import android.net.Uri;
import android.text.TextUtils;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.model.EntryPointDetails;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class UriUtil {
    public static EntryPointsConfig getEntryPointConfigWithUpdatedStartURL(EntryPointDetails entryPointDetails, List<EntryPointsConfig> list) {
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        if (list != null) {
            for (EntryPointsConfig entryPointsConfig2 : list) {
                if (entryPointsConfig2.getId().equalsIgnoreCase(entryPointDetails.getEntryPointId())) {
                    entryPointsConfig = entryPointsConfig2;
                    break;
                }
            }
        }
        String startUrl = entryPointsConfig.getStartUrl();
        if (!TextUtils.isEmpty(startUrl) && entryPointDetails.getUrlTokens() != null) {
            startUrl = replaceTokensFromUrl(startUrl, entryPointDetails.getUrlTokens()).toString();
        }
        if (startUrl == null) {
            startUrl = Utils.Str.EMPTY_STRING;
        }
        entryPointsConfig.setStartUrl(startUrl);
        return entryPointsConfig;
    }

    public static Uri replaceTokensFromUrl(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return Uri.parse(str);
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str.replaceAll("\\{" + entry.getKey() + "\\}", entry.getValue());
        }
        return Uri.parse(str);
    }
}
