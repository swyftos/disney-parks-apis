package p000;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.NetworkTriggerHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningTrigger;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.internal.DoNotOpenNetworkAction;
import com.assaabloy.mobilekeys.api.ble.internal.DoOpenNetworkAction;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκκκϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0232 {

    /* JADX INFO: renamed from: ѹѹѹѹ0479ѹ0479, reason: contains not printable characters */
    public static final C0232 f81304790479 = new C0232();

    private C0232() {
    }

    @JvmStatic
    /* JADX INFO: renamed from: ННН041DН041D041D, reason: contains not printable characters */
    public static final boolean m1103041D041D041D(Context context, OpeningTrigger openingTrigger, OpeningType openingType, Reader reader, DoOpenNetworkAction doOpenNetworkAction, DoNotOpenNetworkAction doNotOpenNetworkAction) {
        Intrinsics.checkParameterIsNotNull(openingTrigger, C0441.m1557040F040F040F040F(")+!+'-'\u00154,+,+9", (char) (C0419.m1520046D046D046D() ^ 402053615), (char) (C0420.m1522046D046D() ^ 831683065), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1557040F040F040F040F("\u0012\u0014\n\u0014\u0010\u0016\u0010}$\u001c\u0012", (char) (C0420.m1522046D046D() ^ 831683016), (char) (C0420.m1522046D046D() ^ 831682855), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1559040F040F040F("L>=?CO", (char) (C0419.m1520046D046D046D() ^ 402053506), (char) (C0420.m1522046D046D() ^ 831682817)));
        Intrinsics.checkParameterIsNotNull(doOpenNetworkAction, C0441.m1559040F040F040F("t~\\r\u0001\u0003y{sVvjr", (char) (C0419.m1520046D046D046D() ^ 402053429), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.BLE_ONLY) {
            return true;
        }
        boolean zIsNetworkAvailable = context != null ? NetworkTriggerHelper.isNetworkAvailable(context) : true;
        if (reader.isNetworkSupported() && zIsNetworkAvailable) {
            if (openingTrigger.getNetworkCondition() == null || openingTrigger.getNetworkCondition().shoudlUseNetwork(reader)) {
                doOpenNetworkAction.run(reader, openingType, openingTrigger.failedNetworkShouldFallbackToBle() && openingTrigger.getConnectionMode() != OpeningTrigger.ConnectionMode.NETWORK_ONLY);
                return false;
            }
            if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.NETWORK_ONLY) {
                if (doNotOpenNetworkAction != null) {
                    doNotOpenNetworkAction.run();
                }
                return false;
            }
        } else if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.NETWORK_ONLY) {
            if (doNotOpenNetworkAction != null) {
                doNotOpenNetworkAction.run();
            }
            return false;
        }
        return true;
    }
}
