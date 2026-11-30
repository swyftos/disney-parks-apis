package com.assaabloy.mobilekeys.api.ble;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.ble.profile.CommunicationProfileVersion;
import com.assaabloy.mobilekeys.common.annotation.Experimental;
import com.assaabloy.mobilekeys.common.c.e.j;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Reader extends com.assaabloy.mobilekeys.api.ble.b.c.d.b {

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.Reader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType;

        static {
            int[] iArr = new int[OpeningType.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType = iArr;
            try {
                iArr[OpeningType.PROXIMITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType[OpeningType.MOTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType[OpeningType.SEAMLESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType[OpeningType.APPLICATION_SPECIFIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Reader(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar) {
        super(str, str2, eVar);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Device
    public String address() {
        return super.address();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Reader) {
            return address().equals(((Reader) obj).address());
        }
        return false;
    }

    public abstract Movement getMovement();

    @Override // com.assaabloy.mobilekeys.api.ble.Device
    public String getName() {
        return super.getName();
    }

    public byte[] getOptionalScanResponseData() {
        return getAdvertisementPackage().c.i();
    }

    public String getProductSerialNumber() {
        Object[] objArr = {getAdvertisementPackage().c};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (String) com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(objArr, 303972454, (int) Thread.currentThread().getId(), Thread.currentThread().getPriority(), -303972453, iElapsedRealtime, (int) Process.getElapsedCpuTime());
    }

    public RssiConfiguration getRssiConfiguration() {
        return getAdvertisementPackage().c.h();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b
    public int hashCode() {
        return address().hashCode();
    }

    @Experimental
    public boolean isEnhancedTapSupported() {
        return getAdvertisementPackage().c.d();
    }

    public boolean isInApplicationSpecificRange() {
        return rssi() >= getAdvertisementPackage().c.h().applicationSpecific();
    }

    public boolean isInMotionRange() {
        return rssi() >= getAdvertisementPackage().c.h().motion();
    }

    public boolean isInProximityRange() {
        return rssi() >= getAdvertisementPackage().c.h().proximity();
    }

    public boolean isInRange(OpeningType openingType) {
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ble$OpeningType[openingType.ordinal()];
        if (i == 1) {
            return isInProximityRange();
        }
        if (i == 2) {
            return isInMotionRange();
        }
        if (i == 3) {
            return isInSeamlessRange();
        }
        if (i != 4) {
            return true;
        }
        return isInApplicationSpecificRange();
    }

    public boolean isInSeamlessRange() {
        return rssi() >= getAdvertisementPackage().c.h().seamless();
    }

    @Experimental
    public boolean isNetworkSupported() {
        return networkAddress() != null;
    }

    public boolean isNfcTapPreferred() {
        Object[] objArr = {getAdvertisementPackage().c};
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return ((Boolean) com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(objArr, 2061952250, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime(), -2061952250, startElapsedRealtime, Process.myUid())).booleanValue();
    }

    public abstract long lastScanTimeStamp();

    @Experimental
    public String networkAddress() {
        return getAdvertisementPackage().c.g();
    }

    public CommunicationProfileVersion profileVersion() {
        return getAdvertisementPackage().c.c();
    }

    public abstract int rawRssi();

    public ReaderState readerState() {
        if (supportsOpeningType(OpeningType.PROXIMITY) && isInProximityRange()) {
            return ReaderState.WITHIN_PROXIMITY_RANGE;
        }
        if (supportsOpeningType(OpeningType.SEAMLESS) && isInSeamlessRange()) {
            return ReaderState.WITHIN_SEAMLESS_RANGE;
        }
        return (supportsOpeningType(OpeningType.MOTION) && isInMotionRange()) ? ReaderState.WITHIN_MOTION_RANGE : ReaderState.OUT_OF_RANGE;
    }

    public Set<OpeningType> readerSupportedOpeningTypes() {
        return new HashSet(getAdvertisementPackage().c.b());
    }

    public boolean readerSupportsOpeningType(OpeningType openingType) {
        return getAdvertisementPackage().c.d(openingType);
    }

    public abstract int rssi();

    public abstract Collection<Long> scanHistory();

    @Override // com.assaabloy.mobilekeys.api.ble.Device
    protected void setName(String str) {
        super.setName(str);
    }

    @Deprecated(since = "7.4.7")
    public Set<OpeningType> supportedOpeningTypes() {
        Set<OpeningType> set = readerSupportedOpeningTypes();
        set.add(OpeningType.APPLICATION_SPECIFIC);
        return set;
    }

    @Deprecated(since = "7.4.7")
    public boolean supportsOpeningType(OpeningType openingType) {
        return OpeningType.APPLICATION_SPECIFIC == openingType || readerSupportsOpeningType(openingType);
    }

    public String toString() {
        List listFilter = CollectionsKt.filter(Arrays.asList(OpeningType.PROXIMITY, OpeningType.MOTION, OpeningType.SEAMLESS, OpeningType.APPLICATION_SPECIFIC), new Function1() { // from class: com.assaabloy.mobilekeys.api.ble.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(this.a.isInRange((OpeningType) obj));
            }
        });
        StringBuilder sb = new StringBuilder("Reader{address='");
        sb.append(address());
        sb.append("', name='");
        sb.append(getName());
        sb.append("', rssi=");
        sb.append(rssi());
        sb.append(", rawRssi=");
        sb.append(rawRssi());
        sb.append(", optionalScanResponseData='");
        sb.append(HexUtils.toHex(getOptionalScanResponseData()));
        sb.append("', serialNumber='");
        sb.append(getProductSerialNumber());
        sb.append("', lastScanTimeStamp=");
        sb.append(lastScanTimeStamp());
        sb.append(", readerSupportedOpeningTypes=[");
        Set<OpeningType> set = readerSupportedOpeningTypes();
        Intrinsics.checkNotNullParameter(", ", ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(set, ResidentOffersDataFactory.EMPTY_STRING);
        sb.append(j.a(", ", set));
        sb.append("], supportedOpeningTypes=[");
        Set<OpeningType> setSupportedOpeningTypes = supportedOpeningTypes();
        Intrinsics.checkNotNullParameter(", ", ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(setSupportedOpeningTypes, ResidentOffersDataFactory.EMPTY_STRING);
        sb.append(j.a(", ", setSupportedOpeningTypes));
        sb.append("], openingTypesInRange=[");
        Intrinsics.checkNotNullParameter(", ", ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(listFilter, ResidentOffersDataFactory.EMPTY_STRING);
        sb.append(j.a(", ", listFilter));
        sb.append("], nfcTapPreferred=");
        sb.append(isNfcTapPreferred());
        sb.append(", networkAddress=");
        sb.append(networkAddress());
        sb.append(", profileVersion=");
        sb.append(profileVersion());
        sb.append(", rssiConfiguration=");
        sb.append(getRssiConfiguration());
        sb.append('}');
        return sb.toString();
    }

    public Reader(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar, SignalFilter signalFilter) {
        super(str, str2, eVar, signalFilter);
    }
}
