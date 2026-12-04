package jp.tokyodisneyresort.portalapp.domain.data;

import O7.x0;
import io.realm.AbstractC1490c0;
import io.realm.N1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestAreaInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017R(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "Lio/realm/c0;", "", "id", "name", "shortName", "showSeatTypeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "an", "setShortName", "d", "bn", "setShowSeatTypeValue", "LO7/x0;", "value", "Zm", "()LO7/x0;", "setSeatType", "(LO7/x0;)V", "seatType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestAreaInfo extends AbstractC1490c0 implements N1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("shortName")
    private String shortName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestAreaInfo() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: Vl, reason: from getter */
    public String getShortName() {
        return this.shortName;
    }

    public x0 Zm() {
        for (x0 x0Var : x0.values()) {
            if (t.a(x0Var.getValue(), bn())) {
                return x0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public String an() {
        return getShortName();
    }

    public void b(String str) {
        this.name = str;
    }

    public String bn() {
        return getShowSeatTypeValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestAreaInfo)) {
            return false;
        }
        EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) other;
        return t.a(getId(), entryRequestAreaInfo.getId()) && t.a(getName(), entryRequestAreaInfo.getName()) && t.a(an(), entryRequestAreaInfo.an()) && t.a(bn(), entryRequestAreaInfo.bn());
    }

    public String getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return ((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public void sd(String str) {
        this.shortName = str;
    }

    public String toString() {
        return "EntryRequestAreaInfo(id=" + getId() + ", name=" + getName() + ", shortName=" + an() + ", showSeatTypeValue=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestAreaInfo(String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestAreaInfo(String str, String str2, String str3, String str4) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        b(str2);
        sd(str3);
        K2(str4);
    }
}
