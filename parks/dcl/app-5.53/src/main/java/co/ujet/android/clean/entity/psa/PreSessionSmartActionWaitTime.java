package co.ujet.android.clean.entity.psa;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/clean/entity/psa/PreSessionSmartActionWaitTime;", "Ljava/io/Serializable;", "", "enabled", "", "threshold", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Integer;", "getThreshold", "()Ljava/lang/Integer;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class PreSessionSmartActionWaitTime implements Serializable {

    @SerializedName("enabled")
    private final Boolean enabled;

    @SerializedName("threshold")
    private final Integer threshold;

    /* JADX WARN: Multi-variable type inference failed */
    @Keep
    public PreSessionSmartActionWaitTime() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreSessionSmartActionWaitTime)) {
            return false;
        }
        PreSessionSmartActionWaitTime preSessionSmartActionWaitTime = (PreSessionSmartActionWaitTime) obj;
        return Intrinsics.areEqual(this.enabled, preSessionSmartActionWaitTime.enabled) && Intrinsics.areEqual(this.threshold, preSessionSmartActionWaitTime.threshold);
    }

    public final int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.threshold;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PreSessionSmartActionWaitTime(enabled=" + this.enabled + ", threshold=" + this.threshold + ")";
    }

    @Keep
    public PreSessionSmartActionWaitTime(Boolean bool, Integer num) {
        this.enabled = bool;
        this.threshold = num;
    }

    public /* synthetic */ PreSessionSmartActionWaitTime(Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num);
    }
}
