package com.disney.id.android.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J%\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0018\u00010\u0005HÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/Compliance;", "", "defaultAgeBand", "Lcom/disney/id/android/model/AgeBand;", "ageBands", "", "", "<init>", "(Lcom/disney/id/android/model/AgeBand;Ljava/util/Map;)V", "getDefaultAgeBand", "()Lcom/disney/id/android/model/AgeBand;", "getAgeBands", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Compliance {
    public static final int $stable = 8;
    private final Map<AgeBand, Map<String, Object>> ageBands;
    private final AgeBand defaultAgeBand;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AgeBand getDefaultAgeBand() {
        return this.defaultAgeBand;
    }

    public final Map<AgeBand, Map<String, Object>> component2() {
        return this.ageBands;
    }

    public final Compliance copy(AgeBand defaultAgeBand, Map<AgeBand, ? extends Map<String, ? extends Object>> ageBands) {
        return new Compliance(defaultAgeBand, ageBands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Compliance)) {
            return false;
        }
        Compliance compliance = (Compliance) other;
        return this.defaultAgeBand == compliance.defaultAgeBand && Intrinsics.areEqual(this.ageBands, compliance.ageBands);
    }

    public int hashCode() {
        AgeBand ageBand = this.defaultAgeBand;
        int iHashCode = (ageBand == null ? 0 : ageBand.hashCode()) * 31;
        Map<AgeBand, Map<String, Object>> map = this.ageBands;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "Compliance(defaultAgeBand=" + this.defaultAgeBand + ", ageBands=" + this.ageBands + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Compliance(AgeBand ageBand, Map<AgeBand, ? extends Map<String, ? extends Object>> map) {
        this.defaultAgeBand = ageBand;
        this.ageBands = map;
    }

    public final AgeBand getDefaultAgeBand() {
        return this.defaultAgeBand;
    }

    public final Map<AgeBand, Map<String, Object>> getAgeBands() {
        return this.ageBands;
    }
}
