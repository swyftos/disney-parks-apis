package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3504i3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoPaymentConvenienceStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "Lio/realm/c0;", "", "photoConvenienceStoreEnumValue", "name", "photoConvenienceStoreCategoryEnumValue", "", "sort", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setPhotoConvenienceStoreEnumValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Fn", "setPhotoConvenienceStoreCategoryEnumValue", "d", "I", "Hn", "setSort", "(I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoPaymentConvenienceStore extends AbstractC3465c0 implements InterfaceC3504i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("code")
    private String photoConvenienceStoreEnumValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("category")
    private String photoConvenienceStoreCategoryEnumValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentConvenienceStore() {
        this(null, null, null, 0, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getPhotoConvenienceStoreCategoryEnumValue();
    }

    public String Gn() {
        return getPhotoConvenienceStoreEnumValue();
    }

    public int Hn() {
        return getSort();
    }

    public void Q9(String str) {
        this.photoConvenienceStoreCategoryEnumValue = str;
    }

    public void R1(int i10) {
        this.sort = i10;
    }

    /* JADX INFO: renamed from: a9, reason: from getter */
    public String getPhotoConvenienceStoreCategoryEnumValue() {
        return this.photoConvenienceStoreCategoryEnumValue;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public int getSort() {
        return this.sort;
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
        return C4448t.a(Gn(), photoPaymentConvenienceStore.Gn()) && C4448t.a(getName(), photoPaymentConvenienceStore.getName()) && C4448t.a(Fn(), photoPaymentConvenienceStore.Fn()) && Hn() == photoPaymentConvenienceStore.Hn();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((Gn().hashCode() * 31) + getName().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + Integer.hashCode(Hn());
    }

    /* JADX INFO: renamed from: hl, reason: from getter */
    public String getPhotoConvenienceStoreEnumValue() {
        return this.photoConvenienceStoreEnumValue;
    }

    public void tk(String str) {
        this.photoConvenienceStoreEnumValue = str;
    }

    public String toString() {
        return "PhotoPaymentConvenienceStore(photoConvenienceStoreEnumValue=" + Gn() + ", name=" + getName() + ", photoConvenienceStoreCategoryEnumValue=" + Fn() + ", sort=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoPaymentConvenienceStore(String str, String str2, String str3, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "SEVEN_ELEVEN" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? 0 : i10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentConvenienceStore(String photoConvenienceStoreEnumValue, String name, String str, int i10) {
        C4448t.f(photoConvenienceStoreEnumValue, "photoConvenienceStoreEnumValue");
        C4448t.f(name, "name");
        if (this instanceof o) {
            ((o) this).jj();
        }
        tk(photoConvenienceStoreEnumValue);
        b(name);
        Q9(str);
        R1(i10);
    }
}
