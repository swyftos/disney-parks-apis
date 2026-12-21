package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HawkeyeConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"com/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration", "", "<init>", "()V", "MagicBandPlus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeConfiguration$HawkeyeMediaTypeConfiguration {
    public /* synthetic */ HawkeyeConfiguration$HawkeyeMediaTypeConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeConfiguration$HawkeyeMediaTypeConfiguration() {
    }

    /* JADX INFO: compiled from: HawkeyeConfiguration.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;", "", "bandConnectionTimeoutInSeconds", "lowBatteryLevelThreshold", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getBandConnectionTimeoutInSeconds", "getLowBatteryLevelThreshold", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class MagicBandPlus extends HawkeyeConfiguration$HawkeyeMediaTypeConfiguration {
        private final int bandConnectionTimeoutInSeconds;
        private final int lowBatteryLevelThreshold;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlus)) {
                return false;
            }
            MagicBandPlus magicBandPlus = (MagicBandPlus) other;
            return this.bandConnectionTimeoutInSeconds == magicBandPlus.bandConnectionTimeoutInSeconds && this.lowBatteryLevelThreshold == magicBandPlus.lowBatteryLevelThreshold;
        }

        public int hashCode() {
            return (Integer.hashCode(this.bandConnectionTimeoutInSeconds) * 31) + Integer.hashCode(this.lowBatteryLevelThreshold);
        }

        public String toString() {
            return "MagicBandPlus(bandConnectionTimeoutInSeconds=" + this.bandConnectionTimeoutInSeconds + ", lowBatteryLevelThreshold=" + this.lowBatteryLevelThreshold + ")";
        }

        public final int getBandConnectionTimeoutInSeconds() {
            return this.bandConnectionTimeoutInSeconds;
        }

        public final int getLowBatteryLevelThreshold() {
            return this.lowBatteryLevelThreshold;
        }

        public MagicBandPlus(int i, int i2) {
            super(null);
            this.bandConnectionTimeoutInSeconds = i;
            this.lowBatteryLevelThreshold = i2;
        }
    }
}
