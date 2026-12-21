package com.disney.cruise.disneycruise.utils;

import android.content.Context;
import android.net.Uri;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.log.Logger;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.R;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import kotlin.UByte;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class Utils {
    public static float AVAILABLE_ALPHA_COLOR = 1.0f;
    public static String MINOR_FORBIDDEN = "30001";
    private static final String TAG = "Utils";
    public static float UNAVAILABLE_ALPHA_COLOR = 0.4f;

    public static boolean isDebuggable() {
        try {
            DclApplication dclApplication = DclApplication.getInstance();
            if (dclApplication != null) {
                int i = dclApplication.getPackageManager().getPackageInfo(dclApplication.getPackageName(), 0).applicationInfo.flags;
                return true;
            }
        } catch (Exception e) {
            DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper().recordHandledException(e);
            LogInstrumentation.e(TAG, "isDebuggable", e);
        }
        return true;
    }

    public static int getPlaceHolderImageIdByShipName() {
        String shipName = VoyageData.getInstance().getShipName();
        int i = R.drawable.image_not_available_hero;
        if (shipName.equalsIgnoreCase("fantasy")) {
            return R.drawable.fantasy_placeholder;
        }
        if (shipName.equalsIgnoreCase("wonder")) {
            return R.drawable.wonder_placeholder;
        }
        if (shipName.equalsIgnoreCase("dream")) {
            return R.drawable.dream_placeholder;
        }
        if (shipName.equalsIgnoreCase("magic")) {
            return R.drawable.magic_placeholder;
        }
        if (shipName.equalsIgnoreCase("wish")) {
            return R.drawable.wish_placeholder;
        }
        if (shipName.equalsIgnoreCase("treasure")) {
            return R.drawable.treasure_placeholder;
        }
        if (shipName.equalsIgnoreCase("adventure")) {
            return R.drawable.adventure_placeholder;
        }
        return shipName.equalsIgnoreCase("destiny") ? R.drawable.destiny_placeholder : i;
    }

    public static String hexToLong(String hexCharacter) {
        if (hexCharacter != null) {
            try {
                return String.valueOf("&#" + Long.parseLong(hexCharacter.substring(2), 16));
            } catch (Exception e) {
                DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper().recordHandledException(e);
                Logger.logException(TAG, e);
                return "";
            }
        }
        return "";
    }

    public static String getMenuTitle(Context context, String type) {
        return type.equalsIgnoreCase(Menu.MenuType.DINNER.name()) ? context.getString(R.string.wine_packages) : type;
    }

    public static String buildDeepLink(String url, HashMap<String, String> queryParams) {
        StringBuilder sb = new StringBuilder(url);
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            sb.append("&");
            sb.append(entry.toString());
        }
        return sb.toString().trim();
    }

    public static String getJsonContentFormDeepLink(String deepLink) {
        String[] strArrSplit = deepLink.split("jsonContent=");
        if (strArrSplit.length > 1) {
            return strArrSplit[strArrSplit.length - 1];
        }
        return "";
    }

    public static String getPresentationParameterFormDeepLink(Uri deepLink) {
        return deepLink.getQueryParameter("presentation");
    }

    public static String getVoyageDay(Plan plan) {
        if (plan == null || plan.getVoyageDay() == null) {
            return null;
        }
        return plan.getVoyageDay().getDay();
    }

    public static String sha256(String input) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
