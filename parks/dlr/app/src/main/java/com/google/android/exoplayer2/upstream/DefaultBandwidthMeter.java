package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.v0;
import com.google.common.collect.x0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    private static final int COUNTRY_GROUP_INDEX_2G = 1;
    private static final int COUNTRY_GROUP_INDEX_3G = 2;
    private static final int COUNTRY_GROUP_INDEX_4G = 3;
    private static final int COUNTRY_GROUP_INDEX_5G_NSA = 4;
    private static final int COUNTRY_GROUP_INDEX_5G_SA = 5;
    private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static DefaultBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final Clock clock;
    private final BandwidthMeter.EventListener.EventDispatcher eventDispatcher;
    private final x0<Integer, Long> initialBitrateEstimates;
    private long lastReportedBitrateEstimate;
    private int networkType;
    private int networkTypeOverride;
    private boolean networkTypeOverrideSet;
    private final boolean resetOnNetworkTypeChange;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = v0.C(5400000L, 3300000L, 2000000L, 1300000L, 760000L);
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = v0.C(1700000L, 820000L, 450000L, 180000L, 130000L);
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = v0.C(2300000L, 1300000L, 1000000L, 820000L, 570000L);
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = v0.C(3400000L, 2000000L, 1400000L, 1000000L, 620000L);
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA = v0.C(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);
    public static final v0<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA = v0.C(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] getInitialBitrateCountryGroupAssignment(String str) {
        str.getClass();
        switch (str) {
            case "AD":
            case "BM":
            case "GL":
            case "LC":
                return new int[]{1, 2, 0, 0, 2, 2};
            case "AE":
                return new int[]{1, 4, 4, 4, 3, 2};
            case "AF":
            case "HT":
            case "NE":
            case "SD":
            case "SN":
            case "TD":
            case "VE":
            case "YE":
                return new int[]{4, 4, 4, 4, 2, 2};
            case "AG":
                return new int[]{2, 3, 1, 2, 2, 2};
            case "AI":
            case "BL":
            case "CX":
            case "DM":
            case "GD":
            case "MS":
            case "VC":
                return new int[]{1, 2, 2, 2, 2, 2};
            case "AL":
            case "BA":
            case "KY":
                return new int[]{1, 2, 0, 1, 2, 2};
            case "AM":
                return new int[]{2, 3, 2, 4, 2, 2};
            case "AO":
            case "CM":
                return new int[]{3, 4, 3, 2, 2, 2};
            case "AQ":
            case "ER":
            case "IO":
            case "NU":
            case "SH":
            case "SS":
            case "TV":
                return new int[]{4, 2, 2, 2, 2, 2};
            case "AR":
                return new int[]{2, 4, 1, 1, 2, 2};
            case "AS":
                return new int[]{2, 2, 2, 3, 2, 2};
            case "AT":
            case "CH":
            case "IS":
            case "SE":
            case "SK":
                return new int[]{0, 0, 0, 0, 0, 2};
            case "AU":
                return new int[]{0, 1, 0, 1, 2, 2};
            case "AW":
            case "GU":
                return new int[]{1, 2, 4, 4, 2, 2};
            case "AX":
            case "GI":
            case "LI":
            case "MP":
            case "PM":
            case "SJ":
            case "SM":
                return new int[]{0, 2, 2, 2, 2, 2};
            case "AZ":
            case "NC":
                return new int[]{3, 2, 4, 4, 2, 2};
            case "BB":
            case "FO":
            case "GG":
                return new int[]{0, 2, 0, 0, 2, 2};
            case "BD":
            case "MY":
                return new int[]{2, 1, 3, 3, 2, 2};
            case "BE":
                return new int[]{0, 0, 3, 3, 2, 2};
            case "BF":
                return new int[]{4, 3, 4, 3, 2, 2};
            case "BG":
            case "CZ":
            case "SI":
                return new int[]{0, 0, 0, 0, 1, 2};
            case "BH":
                return new int[]{1, 2, 2, 4, 4, 2};
            case "BI":
            case "DZ":
            case "SY":
            case "TL":
                return new int[]{4, 3, 4, 4, 2, 2};
            case "BJ":
                return new int[]{4, 4, 3, 4, 2, 2};
            case "BN":
                return new int[]{3, 2, 1, 1, 2, 2};
            case "BO":
                return new int[]{1, 3, 3, 2, 2, 2};
            case "BQ":
                return new int[]{1, 2, 2, 0, 2, 2};
            case "BR":
            case "SR":
                return new int[]{2, 3, 2, 2, 2, 2};
            case "BS":
                return new int[]{4, 2, 2, 3, 2, 2};
            case "BT":
                return new int[]{3, 1, 3, 2, 2, 2};
            case "BW":
            case "GY":
                return new int[]{3, 4, 1, 0, 2, 2};
            case "BY":
                return new int[]{0, 1, 1, 3, 2, 2};
            case "BZ":
                return new int[]{2, 4, 2, 2, 2, 2};
            case "CA":
                return new int[]{0, 2, 1, 2, 4, 1};
            case "CD":
                return new int[]{4, 2, 3, 1, 2, 2};
            case "CF":
                return new int[]{4, 2, 3, 2, 2, 2};
            case "CG":
            case "MX":
                return new int[]{2, 4, 3, 4, 2, 2};
            case "CI":
                return new int[]{3, 3, 3, 4, 2, 2};
            case "CK":
                return new int[]{2, 2, 2, 1, 2, 2};
            case "CL":
            case "PL":
            case "US":
                return new int[]{1, 1, 2, 2, 3, 2};
            case "CN":
                return new int[]{2, 0, 2, 2, 3, 1};
            case "CO":
                return new int[]{2, 2, 4, 2, 2, 2};
            case "CR":
                return new int[]{2, 2, 4, 4, 2, 2};
            case "CU":
            case "PG":
                return new int[]{4, 4, 3, 2, 2, 2};
            case "CV":
                return new int[]{2, 3, 1, 0, 2, 2};
            case "CW":
                return new int[]{2, 2, 0, 0, 2, 2};
            case "CY":
                return new int[]{1, 0, 0, 0, 1, 2};
            case "DE":
                return new int[]{0, 0, 2, 2, 1, 2};
            case "DJ":
                return new int[]{4, 1, 4, 4, 2, 2};
            case "DK":
                return new int[]{0, 0, 1, 0, 0, 2};
            case "DO":
            case "JM":
                return new int[]{3, 4, 4, 4, 2, 2};
            case "EC":
                return new int[]{2, 4, 2, 1, 2, 2};
            case "EE":
            case "LT":
            case "LV":
            case "MT":
                return new int[]{0, 0, 0, 0, 2, 2};
            case "EG":
                return new int[]{3, 4, 2, 3, 2, 2};
            case "ES":
            case "IE":
                return new int[]{0, 1, 1, 1, 2, 2};
            case "ET":
                return new int[]{4, 4, 3, 1, 2, 2};
            case "FI":
                return new int[]{0, 0, 0, 1, 0, 2};
            case "FJ":
                return new int[]{3, 1, 3, 3, 2, 2};
            case "FK":
            case "KP":
            case "MA":
            case "MZ":
            case "ST":
                return new int[]{3, 2, 2, 2, 2, 2};
            case "FM":
                return new int[]{3, 2, 4, 2, 2, 2};
            case "FR":
                return new int[]{1, 1, 2, 1, 1, 1};
            case "GA":
                return new int[]{2, 3, 1, 1, 2, 2};
            case "GB":
                return new int[]{0, 0, 1, 1, 2, 3};
            case "GE":
                return new int[]{1, 1, 1, 3, 2, 2};
            case "GF":
            case "GP":
            case "MQ":
                return new int[]{2, 1, 2, 3, 2, 2};
            case "GH":
                return new int[]{3, 2, 3, 2, 2, 2};
            case "GM":
            case "WF":
                return new int[]{4, 2, 2, 4, 2, 2};
            case "GN":
                return new int[]{4, 3, 4, 2, 2, 2};
            case "GQ":
                return new int[]{4, 2, 3, 4, 2, 2};
            case "GR":
            case "HR":
            case "MD":
            case "MK":
            case "RS":
                return new int[]{1, 0, 0, 0, 2, 2};
            case "GT":
                return new int[]{2, 3, 2, 1, 2, 2};
            case "GW":
            case "TZ":
                return new int[]{3, 4, 3, 3, 2, 2};
            case "HK":
                return new int[]{0, 1, 2, 3, 2, 0};
            case "HN":
            case "PK":
            case "SO":
                return new int[]{3, 2, 3, 3, 2, 2};
            case "HU":
                return new int[]{0, 0, 0, 1, 3, 2};
            case "ID":
                return new int[]{3, 2, 3, 3, 3, 2};
            case "IL":
                return new int[]{1, 1, 2, 3, 4, 2};
            case "IM":
                return new int[]{0, 2, 0, 1, 2, 2};
            case "IN":
                return new int[]{1, 1, 3, 2, 4, 3};
            case "IQ":
            case "UG":
                return new int[]{3, 3, 3, 3, 2, 2};
            case "IR":
                return new int[]{3, 0, 1, 1, 3, 0};
            case "IT":
                return new int[]{0, 1, 0, 1, 1, 2};
            case "JE":
                return new int[]{3, 2, 1, 2, 2, 2};
            case "JO":
            case "ME":
                return new int[]{1, 0, 0, 1, 2, 2};
            case "JP":
                return new int[]{0, 1, 0, 1, 1, 1};
            case "KE":
                return new int[]{3, 3, 2, 2, 2, 2};
            case "KG":
                return new int[]{2, 1, 1, 1, 2, 2};
            case "KH":
                return new int[]{1, 1, 4, 2, 2, 2};
            case "KI":
            case "KM":
            case "LY":
            case "SB":
                return new int[]{4, 2, 4, 3, 2, 2};
            case "KR":
                return new int[]{0, 0, 1, 3, 4, 4};
            case "KW":
                return new int[]{1, 1, 0, 0, 0, 2};
            case "KZ":
                return new int[]{1, 1, 2, 2, 2, 2};
            case "LA":
            case "UY":
                return new int[]{2, 2, 1, 2, 2, 2};
            case "LB":
                return new int[]{3, 2, 1, 4, 2, 2};
            case "LK":
                return new int[]{3, 1, 3, 4, 4, 2};
            case "LR":
                return new int[]{3, 4, 4, 3, 2, 2};
            case "LS":
                return new int[]{3, 3, 4, 3, 2, 2};
            case "LU":
                return new int[]{1, 0, 2, 2, 2, 2};
            case "MC":
                return new int[]{0, 2, 2, 0, 2, 2};
            case "MF":
                return new int[]{1, 2, 1, 0, 2, 2};
            case "MG":
                return new int[]{3, 4, 2, 2, 2, 2};
            case "MH":
                return new int[]{3, 2, 2, 4, 2, 2};
            case "ML":
                return new int[]{4, 3, 3, 1, 2, 2};
            case "MM":
                return new int[]{2, 4, 3, 3, 2, 2};
            case "MN":
                return new int[]{2, 0, 1, 2, 2, 2};
            case "MO":
                return new int[]{0, 2, 4, 4, 2, 2};
            case "MR":
                return new int[]{4, 1, 3, 4, 2, 2};
            case "MU":
                return new int[]{3, 1, 1, 2, 2, 2};
            case "MV":
                return new int[]{3, 4, 1, 4, 2, 2};
            case "MW":
                return new int[]{4, 2, 1, 0, 2, 2};
            case "NA":
                return new int[]{4, 3, 2, 2, 2, 2};
            case "NG":
                return new int[]{3, 4, 1, 1, 2, 2};
            case "NI":
                return new int[]{2, 3, 4, 3, 2, 2};
            case "NL":
                return new int[]{0, 0, 3, 2, 0, 4};
            case "NO":
                return new int[]{0, 0, 2, 0, 0, 2};
            case "NP":
                return new int[]{2, 1, 4, 3, 2, 2};
            case "NR":
                return new int[]{3, 2, 2, 0, 2, 2};
            case "NZ":
                return new int[]{1, 0, 1, 2, 4, 2};
            case "OM":
                return new int[]{2, 3, 1, 3, 4, 2};
            case "PA":
                return new int[]{1, 3, 3, 3, 2, 2};
            case "PE":
                return new int[]{2, 3, 4, 4, 4, 2};
            case "PF":
                return new int[]{2, 3, 3, 1, 2, 2};
            case "PH":
                return new int[]{2, 2, 3, 3, 3, 2};
            case "PR":
                return new int[]{2, 3, 2, 2, 3, 3};
            case "PS":
                return new int[]{3, 4, 1, 2, 2, 2};
            case "PT":
                return new int[]{0, 1, 0, 0, 2, 2};
            case "PW":
                return new int[]{2, 2, 4, 1, 2, 2};
            case "PY":
                return new int[]{2, 2, 3, 2, 2, 2};
            case "QA":
                return new int[]{2, 4, 2, 4, 4, 2};
            case "RE":
                return new int[]{1, 1, 1, 2, 2, 2};
            case "RO":
                return new int[]{0, 0, 1, 1, 1, 2};
            case "RU":
                return new int[]{0, 0, 0, 1, 2, 2};
            case "RW":
                return new int[]{3, 4, 3, 0, 2, 2};
            case "SA":
            case "TN":
            case "VG":
                return new int[]{2, 2, 1, 1, 2, 2};
            case "SC":
                return new int[]{4, 3, 0, 2, 2, 2};
            case "SG":
                return new int[]{1, 1, 2, 3, 1, 4};
            case "SL":
                return new int[]{4, 3, 4, 1, 2, 2};
            case "SV":
                return new int[]{2, 2, 3, 3, 2, 2};
            case "SX":
            case "TC":
                return new int[]{2, 2, 1, 0, 2, 2};
            case "SZ":
                return new int[]{4, 3, 2, 4, 2, 2};
            case "TG":
                return new int[]{3, 3, 2, 0, 2, 2};
            case "TH":
                return new int[]{0, 3, 2, 3, 3, 0};
            case "TJ":
                return new int[]{4, 2, 4, 4, 2, 2};
            case "TM":
                return new int[]{4, 2, 4, 2, 2, 2};
            case "TO":
                return new int[]{4, 2, 3, 3, 2, 2};
            case "TR":
                return new int[]{1, 1, 0, 1, 2, 2};
            case "TT":
                return new int[]{1, 4, 1, 1, 2, 2};
            case "TW":
                return new int[]{0, 0, 0, 0, 0, 0};
            case "UA":
                return new int[]{0, 3, 1, 1, 2, 2};
            case "UZ":
                return new int[]{2, 2, 3, 4, 2, 2};
            case "VI":
                return new int[]{1, 2, 1, 3, 2, 2};
            case "VN":
                return new int[]{0, 3, 3, 4, 2, 2};
            case "VU":
                return new int[]{4, 2, 2, 1, 2, 2};
            case "WS":
                return new int[]{3, 1, 2, 1, 2, 2};
            case "XK":
                return new int[]{1, 1, 1, 1, 2, 2};
            case "YT":
                return new int[]{4, 1, 1, 1, 2, 2};
            case "ZA":
                return new int[]{3, 3, 1, 1, 1, 2};
            case "ZM":
                return new int[]{3, 3, 4, 2, 2, 2};
            case "ZW":
                return new int[]{3, 2, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    private long getInitialBitrateEstimateForNetworkType(int i) {
        Long l = (Long) this.initialBitrateEstimates.get(Integer.valueOf(i));
        if (l == null) {
            l = (Long) this.initialBitrateEstimates.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public static synchronized DefaultBandwidthMeter getSingletonInstance(Context context) {
        try {
            if (singletonInstance == null) {
                singletonInstance = new Builder(context).build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return singletonInstance;
    }

    private static boolean isTransferAtFullNetworkSpeed(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.isFlagSet(8);
    }

    private void maybeNotifyBandwidthSample(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = j2;
        this.eventDispatcher.bandwidthSample(i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onNetworkTypeChanged(int i) throws Throwable {
        Throwable th;
        try {
            try {
                int i2 = this.networkType;
                if (i2 != 0) {
                    try {
                        if (!this.resetOnNetworkTypeChange) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (this.networkTypeOverrideSet) {
                    i = this.networkTypeOverride;
                }
                if (i2 == i) {
                    return;
                }
                this.networkType = i;
                if (i == 1 || i == 0 || i == 8) {
                    return;
                }
                this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(i);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                maybeNotifyBandwidthSample(this.streamCount > 0 ? (int) (jElapsedRealtime - this.sampleStartTimeMs) : 0, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
                this.totalBytesTransferred = 0L;
                this.totalElapsedTimeMs = 0L;
                this.slidingPercentile.reset();
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(eventListener);
        this.eventDispatcher.addListener(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.bitrateEstimate;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
            this.sampleBytesTransferred += (long) i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z) throws Throwable {
        Throwable th;
        DefaultBandwidthMeter defaultBandwidthMeter;
        try {
            try {
                if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
                    Assertions.checkState(this.streamCount > 0);
                    long jElapsedRealtime = this.clock.elapsedRealtime();
                    int i = (int) (jElapsedRealtime - this.sampleStartTimeMs);
                    this.totalElapsedTimeMs += (long) i;
                    long j = this.totalBytesTransferred;
                    long j2 = this.sampleBytesTransferred;
                    this.totalBytesTransferred = j + j2;
                    if (i > 0) {
                        this.slidingPercentile.addSample((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                        if (this.totalElapsedTimeMs < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                            try {
                                if (this.totalBytesTransferred >= 524288) {
                                    this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                        }
                        defaultBandwidthMeter = this;
                        defaultBandwidthMeter.maybeNotifyBandwidthSample(i, this.sampleBytesTransferred, this.bitrateEstimate);
                        defaultBandwidthMeter.sampleStartTimeMs = jElapsedRealtime;
                        defaultBandwidthMeter.sampleBytesTransferred = 0L;
                    } else {
                        defaultBandwidthMeter = this;
                    }
                    defaultBandwidthMeter.streamCount--;
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z) {
        try {
            if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
                if (this.streamCount == 0) {
                    this.sampleStartTimeMs = this.clock.elapsedRealtime();
                }
                this.streamCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    public synchronized void setNetworkTypeOverride(int i) {
        this.networkTypeOverride = i;
        this.networkTypeOverrideSet = true;
        onNetworkTypeChanged(i);
    }

    public static final class Builder {
        private Clock clock;
        private final Context context;
        private Map<Integer, Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        public Builder(Context context) {
            this.context = context == null ? null : context.getApplicationContext();
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(context));
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        private static Map<Integer, Long> getInitialBitrateEstimatesForCountry(String str) {
            int[] initialBitrateCountryGroupAssignment = DefaultBandwidthMeter.getInitialBitrateCountryGroupAssignment(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            v0<Long> v0Var = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
            map.put(2, (Long) v0Var.get(initialBitrateCountryGroupAssignment[0]));
            map.put(3, (Long) DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G.get(initialBitrateCountryGroupAssignment[1]));
            map.put(4, (Long) DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G.get(initialBitrateCountryGroupAssignment[2]));
            map.put(5, (Long) DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G.get(initialBitrateCountryGroupAssignment[3]));
            map.put(10, (Long) DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA.get(initialBitrateCountryGroupAssignment[4]));
            map.put(9, (Long) DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA.get(initialBitrateCountryGroupAssignment[5]));
            map.put(7, (Long) v0Var.get(initialBitrateCountryGroupAssignment[0]));
            return map;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
        }

        public Builder setClock(Clock clock) {
            this.clock = clock;
            return this;
        }

        public Builder setInitialBitrateEstimate(long j) {
            Iterator<Integer> it = this.initialBitrateEstimates.keySet().iterator();
            while (it.hasNext()) {
                setInitialBitrateEstimate(it.next().intValue(), j);
            }
            return this;
        }

        public Builder setResetOnNetworkTypeChange(boolean z) {
            this.resetOnNetworkTypeChange = z;
            return this;
        }

        public Builder setSlidingWindowMaxWeight(int i) {
            this.slidingWindowMaxWeight = i;
            return this;
        }

        public Builder setInitialBitrateEstimate(int i, long j) {
            this.initialBitrateEstimates.put(Integer.valueOf(i), Long.valueOf(j));
            return this;
        }

        public Builder setInitialBitrateEstimate(String str) {
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(com.google.common.base.c.h(str));
            return this;
        }
    }

    @Deprecated
    public DefaultBandwidthMeter() {
        this(null, x0.p(), 2000, Clock.DEFAULT, false);
    }

    private DefaultBandwidthMeter(Context context, Map<Integer, Long> map, int i, Clock clock, boolean z) {
        this.initialBitrateEstimates = x0.e(map);
        this.eventDispatcher = new BandwidthMeter.EventListener.EventDispatcher();
        this.slidingPercentile = new SlidingPercentile(i);
        this.clock = clock;
        this.resetOnNetworkTypeChange = z;
        if (context != null) {
            NetworkTypeObserver networkTypeObserver = NetworkTypeObserver.getInstance(context);
            int networkType = networkTypeObserver.getNetworkType();
            this.networkType = networkType;
            this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
            networkTypeObserver.register(new NetworkTypeObserver.Listener() { // from class: com.google.android.exoplayer2.upstream.c
                @Override // com.google.android.exoplayer2.util.NetworkTypeObserver.Listener
                public final void onNetworkTypeChanged(int i2) throws Throwable {
                    this.a.onNetworkTypeChanged(i2);
                }
            });
            return;
        }
        this.networkType = 0;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(0);
    }
}
