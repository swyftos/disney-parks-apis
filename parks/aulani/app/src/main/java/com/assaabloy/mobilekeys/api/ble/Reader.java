package com.assaabloy.mobilekeys.api.ble;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.ble.profile.CommunicationProfileVersion;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import νεββρλνλοϕγώγθθ.ήςςήςής;
import νεββρλνλοϕγώγθθ.αΰαααΰα;
import νεββρλνλοϕγώγθθ.κκϐκϐϐϐ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public abstract class Reader extends κκϐκϐϐϐ {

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

    protected Reader(String str, String str2, αΰαααΰα r3) {
        super(str, str2, r3);
    }

    protected Reader(String str, String str2, αΰαααΰα r3, SignalFilter signalFilter) {
        super(str, str2, r3, signalFilter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String address() {
        return super/*com.assaabloy.mobilekeys.api.ble.Device*/.address();
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    public String getName() {
        return super/*com.assaabloy.mobilekeys.api.ble.Device*/.getName();
    }

    public byte[] getOptionalScanResponseData() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.ККК041A041A041AК();
    }

    public RssiConfiguration getRssiConfiguration() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.КК041A041A041A041AК();
    }

    public int hashCode() {
        return address().hashCode();
    }

    public boolean isEnhancedTapSupported() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().Й04190419Й0419ЙЙ();
    }

    public boolean isInApplicationSpecificRange() {
        return rssi() >= ((κκϐκϐϐϐ) this).шш04480448шшш.КК041A041A041A041AК().applicationSpecific();
    }

    public boolean isInMotionRange() {
        return rssi() >= ((κκϐκϐϐϐ) this).шш04480448шшш.КК041A041A041A041AК().motion();
    }

    public boolean isInProximityRange() {
        return rssi() >= ((κκϐκϐϐϐ) this).шш04480448шшш.КК041A041A041A041AК().proximity();
    }

    public boolean isInRange(OpeningType openingType) {
        int iOrdinal = openingType.ordinal();
        if (iOrdinal == 0) {
            return isInProximityRange();
        }
        if (iOrdinal == 1) {
            return isInMotionRange();
        }
        if (iOrdinal == 2) {
            return isInSeamlessRange();
        }
        if (iOrdinal != 3) {
            return true;
        }
        return isInApplicationSpecificRange();
    }

    public boolean isInSeamlessRange() {
        return rssi() >= ((κκϐκϐϐϐ) this).шш04480448шшш.КК041A041A041A041AК().seamless();
    }

    public boolean isNetworkSupported() {
        return networkAddress() != null;
    }

    public boolean isNfcTapPreferred() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().Й0419Й04190419ЙЙ();
    }

    public abstract long lastScanTimeStamp();

    public String networkAddress() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().ЙЙЙЙЙ0419Й();
    }

    public CommunicationProfileVersion profileVersion() {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().ЙЙЙЙ04190419Й();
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
        return new HashSet(((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().Й041904190419Й0419Й());
    }

    public boolean readerSupportsOpeningType(OpeningType openingType) {
        return ((κκϐκϐϐϐ) this).шш04480448шшш.К041AКККК041A().ЙЙ041904190419ЙЙ(openingType);
    }

    public abstract int rssi();

    public abstract Collection<Long> scanHistory();

    /* JADX WARN: Multi-variable type inference failed */
    protected void setName(String str) {
        super/*com.assaabloy.mobilekeys.api.ble.Device*/.setName(str);
    }

    @Deprecated
    public Set<OpeningType> supportedOpeningTypes() {
        Set<OpeningType> set = readerSupportedOpeningTypes();
        set.add(OpeningType.APPLICATION_SPECIFIC);
        return set;
    }

    @Deprecated
    public boolean supportsOpeningType(OpeningType openingType) {
        return OpeningType.APPLICATION_SPECIFIC == openingType || readerSupportsOpeningType(openingType);
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Reader{address='").append(address()).append("', name='").append(getName()).append("', rssi=").append(rssi()).append(", rawRssi=").append(rawRssi()).append(", optionalScanResponseData='").append(HexUtils.toHex(getOptionalScanResponseData())).append("', lastScanTimeStamp=").append(lastScanTimeStamp()).append(", readerSupportedOpeningTypes=[").append(ήςςήςής.Ѽ047CѼѼѼѼѼ(", ", readerSupportedOpeningTypes())).append("], supportedOpeningTypes=[").append(ήςςήςής.Ѽ047CѼѼѼѼѼ(", ", supportedOpeningTypes())).append("], openingTypesInRange=[").append(ήςςήςής.Ѽ047CѼѼѼѼѼ(", ", CollectionsKt.filter(Arrays.asList(OpeningType.PROXIMITY, OpeningType.MOTION, OpeningType.SEAMLESS, OpeningType.APPLICATION_SPECIFIC), new Function1() { // from class: com.assaabloy.mobilekeys.api.ble.Reader$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(this.f$0.isInRange((OpeningType) obj));
            }
        }))).append("], nfcTapPreferred=").append(isNfcTapPreferred()).append(", networkAddress=").append(networkAddress()).append(", profileVersion=").append(profileVersion()).append(", rssiConfiguration=").append(getRssiConfiguration()).append('}').toString();
    }
}
