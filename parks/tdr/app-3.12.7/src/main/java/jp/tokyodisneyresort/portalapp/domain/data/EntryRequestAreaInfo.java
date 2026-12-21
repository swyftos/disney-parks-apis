package jp.tokyodisneyresort.portalapp.domain.data;

import L7.x0;
import io.realm.AbstractC3465c0;
import io.realm.O1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestAreaInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017R(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "Lio/realm/c0;", "", "id", "name", "shortName", "showSeatTypeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Gn", "setShortName", "d", "Hn", "setShowSeatTypeValue", "LL7/x0;", "value", "Fn", "()LL7/x0;", "setSeatType", "(LL7/x0;)V", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestAreaInfo extends AbstractC3465c0 implements O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("shortName")
    private String shortName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestAreaInfo() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public x0 Fn() {
        for (x0 x0Var : x0.values()) {
            if (C4448t.a(x0Var.getValue(), Hn())) {
                return x0Var;
            }
        }
        return null;
    }

    public void Gd(String str) {
        this.shortName = str;
    }

    public String Gn() {
        return getShortName();
    }

    public String Hn() {
        return getShowSeatTypeValue();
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void b(String str) {
        this.name = str;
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
        return C4448t.a(getId(), entryRequestAreaInfo.getId()) && C4448t.a(getName(), entryRequestAreaInfo.getName()) && C4448t.a(Gn(), entryRequestAreaInfo.Gn()) && C4448t.a(Hn(), entryRequestAreaInfo.Hn());
    }

    public String getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return ((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    public String toString() {
        return "EntryRequestAreaInfo(id=" + getId() + ", name=" + getName() + ", shortName=" + Gn() + ", showSeatTypeValue=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: ym, reason: from getter */
    public String getShortName() {
        return this.shortName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestAreaInfo(String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestAreaInfo(String str, String str2, String str3, String str4) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(str);
        b(str2);
        Gd(str3);
        K2(str4);
    }
}
