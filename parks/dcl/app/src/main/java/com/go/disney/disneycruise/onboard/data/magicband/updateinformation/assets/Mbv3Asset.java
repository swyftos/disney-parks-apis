package com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mbv3Asset.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/assets/Mbv3Asset;", "Ljava/io/Serializable;", "rawLightSequenceString", "", "<init>", "(Ljava/lang/String;)V", "getRawLightSequenceString", "()Ljava/lang/String;", "setRawLightSequenceString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Mbv3Asset implements Serializable {
    private String rawLightSequenceString;

    /* JADX WARN: Multi-variable type inference failed */
    public Mbv3Asset() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Mbv3Asset copy$default(Mbv3Asset mbv3Asset, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mbv3Asset.rawLightSequenceString;
        }
        return mbv3Asset.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawLightSequenceString() {
        return this.rawLightSequenceString;
    }

    public final Mbv3Asset copy(String rawLightSequenceString) {
        Intrinsics.checkNotNullParameter(rawLightSequenceString, "rawLightSequenceString");
        return new Mbv3Asset(rawLightSequenceString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Mbv3Asset) && Intrinsics.areEqual(this.rawLightSequenceString, ((Mbv3Asset) other).rawLightSequenceString);
    }

    public int hashCode() {
        return this.rawLightSequenceString.hashCode();
    }

    public String toString() {
        return "Mbv3Asset(rawLightSequenceString=" + this.rawLightSequenceString + ")";
    }

    public Mbv3Asset(String rawLightSequenceString) {
        Intrinsics.checkNotNullParameter(rawLightSequenceString, "rawLightSequenceString");
        this.rawLightSequenceString = rawLightSequenceString;
    }

    public /* synthetic */ Mbv3Asset(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getRawLightSequenceString() {
        return this.rawLightSequenceString;
    }

    public final void setRawLightSequenceString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rawLightSequenceString = str;
    }
}
