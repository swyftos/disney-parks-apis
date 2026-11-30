package com.disney.wdpro.apcommerce.util.string.provider;

import android.net.Uri;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class StringUtils {
    public static final String DEEP_LINK_URL = "%1$s://finder/detail?facilityId=%2$s";
    public static final String DEEP_LINK_URL_MDX = "mdx";

    private StringUtils() {
        throw new UnsupportedOperationException();
    }

    public static String addBaseUrlToLink(String str, String str2) {
        if (y.b(str) || str.startsWith("http") || com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils.isDeepLinkValid(str)) {
            return str;
        }
        return str2 + str;
    }

    public static String addBaseUrlToLinksRegex(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("href=\"(?!http|mdx|dlr)([^\"]+)\"", "href=\"" + str2 + "$1\"");
    }

    public static String getDeepLinkScheme(DisneyThemePark disneyThemePark) {
        return disneyThemePark.getDisneyStoreId().equalsIgnoreCase(DisneyThemePark.WDW.toString()) ? "mdx" : disneyThemePark.getDisneyStoreId();
    }

    public static Uri getFinderPathUri(DisneyThemePark disneyThemePark, String str) {
        String disneyStoreId = disneyThemePark.getDisneyStoreId();
        if (disneyStoreId.equalsIgnoreCase(DisneyThemePark.WDW.toString())) {
            disneyStoreId = "mdx";
        }
        return Uri.parse(String.format(DEEP_LINK_URL, disneyStoreId, str));
    }

    public static String join(CharSequence charSequence, Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            sb.append(it.next());
            while (it.hasNext()) {
                sb.append(charSequence);
                sb.append(it.next());
            }
        }
        return sb.toString();
    }

    public static String joinNonEmpty(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArr) {
            if (!y.b(str2)) {
                if (sb.length() > 0) {
                    sb.append(str);
                }
                sb.append(str2);
            }
        }
        return sb.toString();
    }
}
