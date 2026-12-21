package co.ujet.android.commons.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Deflection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lco/ujet/android/commons/domain/Deflection;", "", "type", "", "waitEstimation", "", "options", "Lco/ujet/android/commons/domain/DeflectionOptions;", "(Ljava/lang/String;Ljava/lang/Integer;Lco/ujet/android/commons/domain/DeflectionOptions;)V", "getOptions", "()Lco/ujet/android/commons/domain/DeflectionOptions;", "getType", "()Ljava/lang/String;", "getWaitEstimation", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lco/ujet/android/commons/domain/DeflectionOptions;)Lco/ujet/android/commons/domain/Deflection;", "equals", "", "other", "hashCode", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Deflection {

    @SerializedName("options")
    private final DeflectionOptions options;

    @SerializedName("type")
    private final String type;

    @SerializedName("wait_estimation")
    private final Integer waitEstimation;

    public Deflection() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Deflection copy$default(Deflection deflection, String str, Integer num, DeflectionOptions deflectionOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deflection.type;
        }
        if ((i & 2) != 0) {
            num = deflection.waitEstimation;
        }
        if ((i & 4) != 0) {
            deflectionOptions = deflection.options;
        }
        return deflection.copy(str, num, deflectionOptions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWaitEstimation() {
        return this.waitEstimation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeflectionOptions getOptions() {
        return this.options;
    }

    public final Deflection copy(String type, Integer waitEstimation, DeflectionOptions options) {
        return new Deflection(type, waitEstimation, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deflection)) {
            return false;
        }
        Deflection deflection = (Deflection) other;
        return Intrinsics.areEqual(this.type, deflection.type) && Intrinsics.areEqual(this.waitEstimation, deflection.waitEstimation) && Intrinsics.areEqual(this.options, deflection.options);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.waitEstimation;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        DeflectionOptions deflectionOptions = this.options;
        return iHashCode2 + (deflectionOptions != null ? deflectionOptions.hashCode() : 0);
    }

    public String toString() {
        return "Deflection(type=" + this.type + ", waitEstimation=" + this.waitEstimation + ", options=" + this.options + ")";
    }

    public Deflection(String str, Integer num, DeflectionOptions deflectionOptions) {
        this.type = str;
        this.waitEstimation = num;
        this.options = deflectionOptions;
    }

    public /* synthetic */ Deflection(String str, Integer num, DeflectionOptions deflectionOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : deflectionOptions);
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getWaitEstimation() {
        return this.waitEstimation;
    }

    public final DeflectionOptions getOptions() {
        return this.options;
    }
}
