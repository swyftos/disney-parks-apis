package cl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: cl.b, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcl/b;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "pinId", C4Constants.LogDomain.DEFAULT, "latitude", "longitude", "name", "<init>", "(Ljava/lang/String;DDLjava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "D", "()D", "c", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NativeMapPin {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String pinId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final double latitude;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final double longitude;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String name;

    public NativeMapPin(@NotNull String str, double d, double d2, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "pinId");
        this.pinId = str;
        this.latitude = d;
        this.longitude = d2;
        this.name = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPinId() {
        return this.pinId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeMapPin)) {
            return false;
        }
        NativeMapPin nativeMapPin = (NativeMapPin) other;
        return Intrinsics.areEqual(this.pinId, nativeMapPin.pinId) && Double.compare(this.latitude, nativeMapPin.latitude) == 0 && Double.compare(this.longitude, nativeMapPin.longitude) == 0 && Intrinsics.areEqual(this.name, nativeMapPin.name);
    }

    public int hashCode() {
        int iHashCode = ((((this.pinId.hashCode() * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31;
        String str = this.name;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "NativeMapPin(pinId=" + this.pinId + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", name=" + this.name + ")";
    }
}
