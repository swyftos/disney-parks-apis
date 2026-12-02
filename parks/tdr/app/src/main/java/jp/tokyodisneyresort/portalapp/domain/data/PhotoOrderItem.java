package jp.tokyodisneyresort.portalapp.domain.data;

import O7.U;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1499d3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoOrderItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u001dR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010*\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "Lio/realm/c0;", "", "photoCategoryEnumValue", "", "quantity", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "orderPhotoIds", "<init>", "(Ljava/lang/String;ILio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setPhotoCategoryEnumValue", "(Ljava/lang/String;)V", "b", "I", "cn", "setQuantity", "(I)V", "c", "Lio/realm/W;", "an", "()Lio/realm/W;", "setOrderPhotoIds", "(Lio/realm/W;)V", "LO7/U;", "value", "Zm", "()LO7/U;", "setCategory", "(LO7/U;)V", "category", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderItem extends AbstractC1490c0 implements InterfaceC1499d3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("category")
    private String photoCategoryEnumValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("quantity")
    private int quantity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("orderPhotoIds")
    private W<RealmString> orderPhotoIds;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderItem() {
        this(null, 0, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void A5(String str) {
        this.photoCategoryEnumValue = str;
    }

    /* JADX INFO: renamed from: D5, reason: from getter */
    public String getPhotoCategoryEnumValue() {
        return this.photoCategoryEnumValue;
    }

    public void Dc(int i) {
        this.quantity = i;
    }

    /* JADX INFO: renamed from: K9, reason: from getter */
    public W getOrderPhotoIds() {
        return this.orderPhotoIds;
    }

    /* JADX INFO: renamed from: Sk, reason: from getter */
    public int getQuantity() {
        return this.quantity;
    }

    public U Zm() {
        for (U u : U.values()) {
            if (t.a(u.getValue(), bn())) {
                return u;
            }
        }
        return null;
    }

    public W<RealmString> an() {
        return getOrderPhotoIds();
    }

    public String bn() {
        return getPhotoCategoryEnumValue();
    }

    public int cn() {
        return getQuantity();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderItem)) {
            return false;
        }
        PhotoOrderItem photoOrderItem = (PhotoOrderItem) other;
        return t.a(bn(), photoOrderItem.bn()) && cn() == photoOrderItem.cn() && t.a(an(), photoOrderItem.an());
    }

    public int hashCode() {
        return (((bn().hashCode() * 31) + Integer.hashCode(cn())) * 31) + an().hashCode();
    }

    public String toString() {
        return "PhotoOrderItem(photoCategoryEnumValue=" + bn() + ", quantity=" + cn() + ", orderPhotoIds=" + an() + ")";
    }

    public void xg(W w) {
        this.orderPhotoIds = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderItem(String str, int i, W w, int i2, k kVar) {
        this((i2 & 1) != 0 ? "CD" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderItem(String str, int i, W<RealmString> w) {
        t.f(str, "photoCategoryEnumValue");
        t.f(w, "orderPhotoIds");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        A5(str);
        Dc(i);
        xg(w);
    }
}
