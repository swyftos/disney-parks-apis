package com.assaabloy.mobilekeys.api.internal.statistics;

import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.Map;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ThunderhoofStatistics {
    private final Map<String, String> performance;
    private final String rssiCompensation;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.statistics.ThunderhoofStatistics$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: ЯЯЯ042FЯЯЯ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f14042F;

        static {
            int[] iArr = new int[OpeningType.values().length];
            f14042F = iArr;
            try {
                iArr[OpeningType.PROXIMITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14042F[OpeningType.MOTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14042F[OpeningType.SEAMLESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14042F[OpeningType.APPLICATION_SPECIFIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14042F[OpeningType.PROXIMITY_ENHANCED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ThunderhoofStatistics(Map<String, String> map, String str) {
        this.performance = map;
        this.rssiCompensation = str;
    }

    public static ThunderhoofStatistics fromJson(String str) {
        Gson gson = new Gson();
        return (ThunderhoofStatistics) (!(gson instanceof Gson) ? gson.fromJson(str, ThunderhoofStatistics.class) : GsonInstrumentation.fromJson(gson, str, ThunderhoofStatistics.class));
    }

    private boolean isSupportedValue(String str) {
        return str == null || !str.equals(χχχχξχχ.ЏЏ040FЏ040F040F040F("4\u001fpSB$}hL\u001ey", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682957), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317461), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682822)));
    }

    private String openingTypeToServerType(OpeningType openingType) {
        int iOrdinal = openingType.ordinal();
        if (iOrdinal == 0) {
            return χχχχξχχ.ЏЏ040FЏ040F040F040F("`X*\u0014%\u001e\u007f", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053428), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079636)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682821));
        }
        if (iOrdinal == 1) {
            return χχχχξχχ.ЏЏ040FЏ040F040F040F("YjVgOI", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079678)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682950), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317490));
        }
        if (iOrdinal == 2) {
            return χχχχξχχ.ЏЏ040FЏ040F040F040F("irj\u0004vgbmkcpo", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317538), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682941), (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053594));
        }
        if (iOrdinal == 3) {
            return χχχχξχχ.ЏЏЏЏ040F040F040F("\u0012\u001d\u00172\u0015%&", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317595), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079835)));
        }
        if (iOrdinal == 4) {
            return χχχχξχχ.ЏЏЏЏ040F040F040F("\u0013\u001e\u00183)\u0017'7\u001e(#\u001d+!$$", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682863), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317492));
        }
        throw new IllegalArgumentException(χχχχξχχ.ЏЏ040FЏ040F040F040F("[\u0017pNf/fEBvxW\u0017\u0019\rujz\u0017%IM", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079650)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317625), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079840))) + openingType);
    }

    public RssiSensitivity rssiCompensation() {
        try {
            return RssiSensitivity.valueOf(this.rssiCompensation);
        } catch (Exception unused) {
            return RssiSensitivity.NORMAL;
        }
    }

    public boolean supportsNfc() {
        return isSupportedValue(this.performance.get(χχχχξχχ.ЏЏЏЏ040F040F040F("kbb", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682845), (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053594))));
    }

    public boolean supportsOpeningType(OpeningType openingType) {
        return isSupportedValue(this.performance.get(openingTypeToServerType(openingType)));
    }
}
