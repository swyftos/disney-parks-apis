package jp.tokyodisneyresort.portalapp.domain.data;

import L7.U;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3498h3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u001dR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010*\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "Lio/realm/c0;", "", "photoCategoryEnumValue", "", "quantity", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "orderPhotoIds", "<init>", "(Ljava/lang/String;ILio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setPhotoCategoryEnumValue", "(Ljava/lang/String;)V", "b", "I", "In", "setQuantity", "(I)V", "c", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setOrderPhotoIds", "(Lio/realm/W;)V", "LL7/U;", "value", "Fn", "()LL7/U;", "setCategory", "(LL7/U;)V", "category", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderItem extends AbstractC3465c0 implements InterfaceC3498h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("category")
    private String photoCategoryEnumValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("quantity")
    private int quantity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("orderPhotoIds")
    private W<RealmString> orderPhotoIds;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderItem() {
        this(null, 0, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void A5(String str) {
        this.photoCategoryEnumValue = str;
    }

    /* JADX INFO: renamed from: D5, reason: from getter */
    public String getPhotoCategoryEnumValue() {
        return this.photoCategoryEnumValue;
    }

    public U Fn() {
        for (U u10 : U.values()) {
            if (C4448t.a(u10.getValue(), Hn())) {
                return u10;
            }
        }
        return null;
    }

    public W<RealmString> Gn() {
        return getOrderPhotoIds();
    }

    public String Hn() {
        return getPhotoCategoryEnumValue();
    }

    public int In() {
        return getQuantity();
    }

    public void Qc(int i10) {
        this.quantity = i10;
    }

    public void Qg(W w10) {
        this.orderPhotoIds = w10;
    }

    /* JADX INFO: renamed from: R9, reason: from getter */
    public W getOrderPhotoIds() {
        return this.orderPhotoIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderItem)) {
            return false;
        }
        PhotoOrderItem photoOrderItem = (PhotoOrderItem) other;
        return C4448t.a(Hn(), photoOrderItem.Hn()) && In() == photoOrderItem.In() && C4448t.a(Gn(), photoOrderItem.Gn());
    }

    public int hashCode() {
        return (((Hn().hashCode() * 31) + Integer.hashCode(In())) * 31) + Gn().hashCode();
    }

    public String toString() {
        return "PhotoOrderItem(photoCategoryEnumValue=" + Hn() + ", quantity=" + In() + ", orderPhotoIds=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: ul, reason: from getter */
    public int getQuantity() {
        return this.quantity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderItem(String str, int i10, W w10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "CD" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderItem(String photoCategoryEnumValue, int i10, W<RealmString> orderPhotoIds) {
        C4448t.f(photoCategoryEnumValue, "photoCategoryEnumValue");
        C4448t.f(orderPhotoIds, "orderPhotoIds");
        if (this instanceof o) {
            ((o) this).jj();
        }
        A5(photoCategoryEnumValue);
        Qc(i10);
        Qg(orderPhotoIds);
    }
}
