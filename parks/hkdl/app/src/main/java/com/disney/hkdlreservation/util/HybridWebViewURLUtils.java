package com.disney.hkdlreservation.util;

import android.content.Context;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoHelper;
import com.disney.hkdlcore.couchbase.Navigation;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import com.disney.hkdlreservation.constants.HKDLConfigInfoSdkConstants;
import com.disney.hkdlreservation.helper.ReservationWebViewAPIInterface;
import dp.g;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HybridWebViewURLUtils {
    private static String TAG = "HybridWebViewURLUtils";
    public static String path = "";
    public static Map<String, String> urlMap = new HashMap();

    public static /* synthetic */ void a(String str, String str2, ReservationWebViewAPIInterface reservationWebViewAPIInterface, g gVar) {
        if (gVar.isEmpty()) {
            reservationWebViewAPIInterface.onFailure("HKDL Config invalid");
            return;
        }
        HKDLConfigInfoHelper hKDLConfigInfoHelper = new HKDLConfigInfoHelper((HKDLConfigInfo) gVar.get(0));
        String field = HKDLConfigInfoSdkConstants.Reservation.getField();
        if (str != null) {
            str2 = str2 + ".poi";
        }
        Navigation hkdlConfigNavigation = hKDLConfigInfoHelper.getHkdlConfigNavigation(field, str2, str);
        if (hkdlConfigNavigation != null) {
            reservationWebViewAPIInterface.onSuccess(hkdlConfigNavigation.getType(), hkdlConfigNavigation.getValue().replace("\"", ""));
        } else {
            reservationWebViewAPIInterface.onFailure("HKDL Config invalid");
        }
    }

    public static void getWebViewURL(HKDLCoreManager hKDLCoreManager, Context context, final String str, final String str2, final ReservationWebViewAPIInterface reservationWebViewAPIInterface) {
        hKDLCoreManager.getConfigInfoRepository().getHkdlConfig().V(new dp.a() { // from class: com.disney.hkdlreservation.util.a
            @Override // dp.a
            public final void a(Object obj) {
                HybridWebViewURLUtils.a(str2, str, reservationWebViewAPIInterface, (g) obj);
            }
        });
    }
}
