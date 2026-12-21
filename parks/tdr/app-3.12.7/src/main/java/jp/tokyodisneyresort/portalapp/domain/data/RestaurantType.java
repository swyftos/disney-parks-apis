package jp.tokyodisneyresort.portalapp.domain.data;

import L7.q0;
import io.realm.AbstractC3465c0;
import io.realm.M3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RestaurantType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u001eR(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "Lio/realm/c0;", "", "", "id", "", "name", "restaurantTypeValueValue", "text", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Fn", "setRestaurantTypeValueValue", "d", "Gn", "setText", "LL7/q0;", "value", "Hn", "()LL7/q0;", "setValue", "(LL7/q0;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantType extends AbstractC3465c0 implements M3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("value")
    private String restaurantTypeValueValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("text")
    private String text;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantType() {
        this(0L, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Ag, reason: from getter */
    public String getRestaurantTypeValueValue() {
        return this.restaurantTypeValueValue;
    }

    public String Fn() {
        return getRestaurantTypeValueValue();
    }

    public String Gn() {
        return getText();
    }

    public q0 Hn() {
        for (q0 q0Var : q0.values()) {
            if (C4448t.a(q0Var.getValue(), Fn())) {
                return q0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantType)) {
            return false;
        }
        RestaurantType restaurantType = (RestaurantType) other;
        return getId() == restaurantType.getId() && C4448t.a(getName(), restaurantType.getName()) && C4448t.a(Fn(), restaurantType.Fn()) && C4448t.a(Gn(), restaurantType.Gn());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((Long.hashCode(getId()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    public void i5(String str) {
        this.text = str;
    }

    public void oh(String str) {
        this.restaurantTypeValueValue = str;
    }

    public String toString() {
        return "RestaurantType(id=" + getId() + ", name=" + getName() + ", restaurantTypeValueValue=" + Fn() + ", text=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: x4, reason: from getter */
    public String getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantType(long j10, String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantType(long j10, String str, String str2, String str3) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        b(str);
        oh(str2);
        i5(str3);
    }
}
