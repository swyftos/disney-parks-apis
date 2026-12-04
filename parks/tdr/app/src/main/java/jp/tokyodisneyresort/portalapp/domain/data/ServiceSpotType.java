package jp.tokyodisneyresort.portalapp.domain.data;

import O7.u0;
import io.realm.AbstractC1490c0;
import io.realm.O3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ServiceSpotType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001eR\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "Lio/realm/c0;", "", "", "id", "", "name", "serviceSpotTypeValueValue", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zm", "setServiceSpotTypeValueValue", "d", "N9", "setWeight", "LO7/u0;", "value", "an", "()LO7/u0;", "setValue", "(LO7/u0;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ServiceSpotType extends AbstractC1490c0 implements O3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("value")
    private String serviceSpotTypeValueValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpotType() {
        this(0L, null, null, 0L, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public long N9() {
        return getWeight();
    }

    public void Ua(String str) {
        this.serviceSpotTypeValueValue = str;
    }

    /* JADX INFO: renamed from: Xb, reason: from getter */
    public String getServiceSpotTypeValueValue() {
        return this.serviceSpotTypeValueValue;
    }

    public String Zm() {
        return getServiceSpotTypeValueValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public u0 an() {
        for (u0 u0Var : u0.values()) {
            if (t.a(u0Var.getValue(), Zm())) {
                return u0Var;
            }
        }
        return null;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceSpotType)) {
            return false;
        }
        ServiceSpotType serviceSpotType = (ServiceSpotType) other;
        return getId() == serviceSpotType.getId() && t.a(getName(), serviceSpotType.getName()) && t.a(Zm(), serviceSpotType.Zm()) && N9() == serviceSpotType.N9();
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((Long.hashCode(getId()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + Long.hashCode(N9());
    }

    public String toString() {
        return "ServiceSpotType(id=" + getId() + ", name=" + getName() + ", serviceSpotTypeValueValue=" + Zm() + ", weight=" + N9() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ServiceSpotType(long j, String str, String str2, long j2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? 0L : j2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpotType(long j, String str, String str2, long j2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        Ua(str2);
        h(j2);
    }
}
