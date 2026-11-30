package com.assaabloy.mobilekeys.api.hce;

import android.content.Context;
import android.content.pm.PackageManager;
import android.nfc.NfcAdapter;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import java.lang.reflect.InvocationTargetException;
import νεββρλνλοϕγώγθθ.ήήήήςςή;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class NfcSupportHelper {
    private NfcSupportHelper() {
    }

    public static boolean hasNfcPermission(Context context) {
        return ήήήήςςή.Ъ042A042AЪ042AЪЪ(context, "android.permission.NFC");
    }

    public static boolean isNfcEnabled(Context context) {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        return false;
    }

    public static boolean isNfcHceEnabled(Context context) {
        return supportsNfc(context) && usesHce(context) && isNfcEnabled(context);
    }

    public static boolean supportsNfc(Context context) throws Throwable {
        try {
            return ((PackageManager) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("x\u0005y\u0007\u0003{u>\u0003\u000e\f\u0011\u0001\t\u000eFJusxhzu", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079795)), (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053595))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("_d=QA647B|Ai;} 4O", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053599), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079870)), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079840))), new Class[0]).invoke(context, new Object[0])).hasSystemFeature("android.hardware.nfc.hce");
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private static boolean usesHce(Context context) {
        return AndroidComponentUtil.isComponentEnabled(context, HceService.class);
    }
}
