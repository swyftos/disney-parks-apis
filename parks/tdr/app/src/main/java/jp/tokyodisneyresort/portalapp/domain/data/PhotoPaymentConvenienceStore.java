package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1505e3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoPaymentConvenienceStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "Lio/realm/c0;", "", "photoConvenienceStoreEnumValue", "name", "photoConvenienceStoreCategoryEnumValue", "", "sort", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setPhotoConvenienceStoreEnumValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Zm", "setPhotoConvenienceStoreCategoryEnumValue", "d", "I", "bn", "setSort", "(I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoPaymentConvenienceStore extends AbstractC1490c0 implements InterfaceC1505e3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("code")
    private String photoConvenienceStoreEnumValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("category")
    private String photoConvenienceStoreCategoryEnumValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentConvenienceStore() {
        this(null, null, null, 0, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Gk, reason: from getter */
    public String getPhotoConvenienceStoreEnumValue() {
        return this.photoConvenienceStoreEnumValue;
    }

    public void J9(String str) {
        this.photoConvenienceStoreCategoryEnumValue = str;
    }

    public void P1(int i) {
        this.sort = i;
    }

    public void Tj(String str) {
        this.photoConvenienceStoreEnumValue = str;
    }

    /* JADX INFO: renamed from: W8, reason: from getter */
    public String getPhotoConvenienceStoreCategoryEnumValue() {
        return this.photoConvenienceStoreCategoryEnumValue;
    }

    public String Zm() {
        return getPhotoConvenienceStoreCategoryEnumValue();
    }

    /* JADX INFO: renamed from: a2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    public String an() {
        return getPhotoConvenienceStoreEnumValue();
    }

    public void b(String str) {
        this.name = str;
    }

    public int bn() {
        return getSort();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPaymentConvenienceStore)) {
            return false;
        }
        PhotoPaymentConvenienceStore photoPaymentConvenienceStore = (PhotoPaymentConvenienceStore) other;
        return t.a(an(), photoPaymentConvenienceStore.an()) && t.a(getName(), photoPaymentConvenienceStore.getName()) && t.a(Zm(), photoPaymentConvenienceStore.Zm()) && bn() == photoPaymentConvenienceStore.bn();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((an().hashCode() * 31) + getName().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + Integer.hashCode(bn());
    }

    public String toString() {
        return "PhotoPaymentConvenienceStore(photoConvenienceStoreEnumValue=" + an() + ", name=" + getName() + ", photoConvenienceStoreCategoryEnumValue=" + Zm() + ", sort=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoPaymentConvenienceStore(String str, String str2, String str3, int i, int i2, k kVar) {
        this((i2 & 1) != 0 ? "SEVEN_ELEVEN" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 0 : i);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentConvenienceStore(String str, String str2, String str3, int i) {
        t.f(str, "photoConvenienceStoreEnumValue");
        t.f(str2, "name");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Tj(str);
        b(str2);
        J9(str3);
        P1(i);
    }
}
