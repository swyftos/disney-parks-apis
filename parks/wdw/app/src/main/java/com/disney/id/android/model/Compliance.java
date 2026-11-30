package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/Compliance;", C4Constants.LogDomain.DEFAULT, "defaultAgeBand", "Lcom/disney/id/android/model/AgeBand;", "ageBands", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/AgeBandDetail;", "<init>", "(Lcom/disney/id/android/model/AgeBand;Ljava/util/Map;)V", "getDefaultAgeBand", "()Lcom/disney/id/android/model/AgeBand;", "getAgeBands", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Compliance {
    public static final int $stable = 8;

    @SerializedName("ageBands")
    @Nullable
    private final Map<AgeBand, AgeBandDetail> ageBands;

    @SerializedName("defaultAgeBand")
    @Nullable
    private final AgeBand defaultAgeBand;

    public Compliance(@Nullable AgeBand ageBand, @Nullable Map<AgeBand, AgeBandDetail> map) {
        this.defaultAgeBand = ageBand;
        this.ageBands = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Compliance copy$default(Compliance compliance, AgeBand ageBand, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            ageBand = compliance.defaultAgeBand;
        }
        if ((i & 2) != 0) {
            map = compliance.ageBands;
        }
        return compliance.copy(ageBand, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AgeBand getDefaultAgeBand() {
        return this.defaultAgeBand;
    }

    @Nullable
    public final Map<AgeBand, AgeBandDetail> component2() {
        return this.ageBands;
    }

    @NotNull
    public final Compliance copy(@Nullable AgeBand defaultAgeBand, @Nullable Map<AgeBand, AgeBandDetail> ageBands) {
        return new Compliance(defaultAgeBand, ageBands);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Compliance)) {
            return false;
        }
        Compliance compliance = (Compliance) other;
        return this.defaultAgeBand == compliance.defaultAgeBand && Intrinsics.areEqual(this.ageBands, compliance.ageBands);
    }

    @Nullable
    public final Map<AgeBand, AgeBandDetail> getAgeBands() {
        return this.ageBands;
    }

    @Nullable
    public final AgeBand getDefaultAgeBand() {
        return this.defaultAgeBand;
    }

    public int hashCode() {
        AgeBand ageBand = this.defaultAgeBand;
        int iHashCode = (ageBand == null ? 0 : ageBand.hashCode()) * 31;
        Map<AgeBand, AgeBandDetail> map = this.ageBands;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Compliance(defaultAgeBand=" + this.defaultAgeBand + ", ageBands=" + this.ageBands + ")";
    }
}
