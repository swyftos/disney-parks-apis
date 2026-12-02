package jp.tokyodisneyresort.portalapp.domain.data;

import O7.q0;
import io.realm.AbstractC1490c0;
import io.realm.I3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RestaurantType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u001eR(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "Lio/realm/c0;", "", "", "id", "", "name", "restaurantTypeValueValue", "text", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zm", "setRestaurantTypeValueValue", "d", "an", "setText", "LO7/q0;", "value", "bn", "()LO7/q0;", "setValue", "(LO7/q0;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantType extends AbstractC1490c0 implements I3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("value")
    private String restaurantTypeValueValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("text")
    private String text;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantType() {
        this(0L, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Vg(String str) {
        this.restaurantTypeValueValue = str;
    }

    public String Zm() {
        return getRestaurantTypeValueValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public String an() {
        return getText();
    }

    public void b(String str) {
        this.name = str;
    }

    public q0 bn() {
        for (q0 q0Var : q0.values()) {
            if (t.a(q0Var.getValue(), Zm())) {
                return q0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j) {
        this.id = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantType)) {
            return false;
        }
        RestaurantType restaurantType = (RestaurantType) other;
        return getId() == restaurantType.getId() && t.a(getName(), restaurantType.getName()) && t.a(Zm(), restaurantType.Zm()) && t.a(an(), restaurantType.an());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((Long.hashCode(getId()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void i5(String str) {
        this.text = str;
    }

    /* JADX INFO: renamed from: ig, reason: from getter */
    public String getRestaurantTypeValueValue() {
        return this.restaurantTypeValueValue;
    }

    public String toString() {
        return "RestaurantType(id=" + getId() + ", name=" + getName() + ", restaurantTypeValueValue=" + Zm() + ", text=" + an() + ")";
    }

    /* JADX INFO: renamed from: x4, reason: from getter */
    public String getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantType(long j, String str, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantType(long j, String str, String str2, String str3) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        Vg(str2);
        i5(str3);
    }
}
