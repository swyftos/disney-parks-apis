package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AppStoreReferrer {
    private static String installID_ = "bnc_no_value";

    public static void processReferrerInfo(Context context, String str, long j, long j2, String str2, Boolean bool, Long l, Long l2) {
        PrefHelper prefHelper = PrefHelper.getInstance(context);
        if (!TextUtils.isEmpty(str2)) {
            prefHelper.setAppStoreSource(str2);
            if (str2.equals(Defines.Jsonkey.Meta_Install_Referrer.getKey())) {
                prefHelper.setIsMetaClickThrough(bool.booleanValue());
            }
        }
        if (j > 0) {
            prefHelper.setLong("bnc_referrer_click_ts", j);
        }
        if (j2 > 0) {
            prefHelper.setLong("bnc_install_begin_ts", j2);
        }
        if (str != null) {
            try {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                HashMap map = new HashMap();
                String[] strArrSplit = strDecode.split("&");
                prefHelper.setAppStoreReferrer(strDecode);
                for (String str3 : strArrSplit) {
                    if (!TextUtils.isEmpty(str3)) {
                        String[] strArrSplit2 = str3.split((str3.contains("=") || !str3.contains("-")) ? "=" : "-");
                        if (strArrSplit2.length > 1) {
                            map.put(URLDecoder.decode(strArrSplit2[0], "UTF-8"), URLDecoder.decode(strArrSplit2[1], "UTF-8"));
                        }
                    }
                }
                if (map.containsKey(Defines.Jsonkey.LinkClickID.getKey())) {
                    String str4 = (String) map.get(Defines.Jsonkey.LinkClickID.getKey());
                    installID_ = str4;
                    prefHelper.setLinkClickIdentifier(str4);
                }
                if (map.containsKey(Defines.Jsonkey.IsFullAppConv.getKey()) && map.containsKey(Defines.Jsonkey.ReferringLink.getKey())) {
                    prefHelper.setIsFullAppConversion(Boolean.parseBoolean((String) map.get(Defines.Jsonkey.IsFullAppConv.getKey())));
                    prefHelper.setAppLink((String) map.get(Defines.Jsonkey.ReferringLink.getKey()));
                }
                if (map.containsKey(Defines.Jsonkey.GoogleSearchInstallReferrer.getKey())) {
                    prefHelper.setGoogleSearchInstallIdentifier((String) map.get(Defines.Jsonkey.GoogleSearchInstallReferrer.getKey()));
                }
                if (map.containsValue(Defines.Jsonkey.PlayAutoInstalls.getKey())) {
                    BranchPreinstall.setBranchPreInstallGoogleReferrer(context, map);
                }
            } catch (UnsupportedEncodingException e) {
                BranchLogger.w("Caught UnsupportedEncodingException " + e.getMessage());
            } catch (IllegalArgumentException e2) {
                BranchLogger.w("Caught IllegalArgumentException " + e2.getMessage());
            }
        }
        if (l != null && l.longValue() > 0) {
            prefHelper.setLong("bnc_install_begin_server_ts", l.longValue());
        }
        if (l2 == null || l2.longValue() <= 0) {
            return;
        }
        prefHelper.setLong("bnc_referrer_click_server_ts", l2.longValue());
    }

    public static String getInstallationID() {
        return installID_;
    }
}
