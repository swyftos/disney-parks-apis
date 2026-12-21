package A7;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.A, reason: from toString */
/* JADX INFO: compiled from: PhotoOrderRegistForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LA7/A;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "item", "", "photoPaymentMethodEnumValue", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "getItem", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "setItem", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;)V", "b", "Ljava/lang/String;", "getPhotoPaymentMethodEnumValue", "setPhotoPaymentMethodEnumValue", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOrderRegistForm {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("item")
    private PhotoOrderItem item;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("paymentMethod")
    private String photoPaymentMethodEnumValue;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderRegistForm() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderRegistForm)) {
            return false;
        }
        PhotoOrderRegistForm photoOrderRegistForm = (PhotoOrderRegistForm) other;
        return C4448t.a(this.item, photoOrderRegistForm.item) && C4448t.a(this.photoPaymentMethodEnumValue, photoOrderRegistForm.photoPaymentMethodEnumValue);
    }

    public int hashCode() {
        PhotoOrderItem photoOrderItem = this.item;
        return ((photoOrderItem == null ? 0 : photoOrderItem.hashCode()) * 31) + this.photoPaymentMethodEnumValue.hashCode();
    }

    public String toString() {
        return "PhotoOrderRegistForm(item=" + this.item + ", photoPaymentMethodEnumValue=" + this.photoPaymentMethodEnumValue + ")";
    }

    public PhotoOrderRegistForm(PhotoOrderItem photoOrderItem, String photoPaymentMethodEnumValue) {
        C4448t.f(photoPaymentMethodEnumValue, "photoPaymentMethodEnumValue");
        this.item = photoOrderItem;
        this.photoPaymentMethodEnumValue = photoPaymentMethodEnumValue;
    }

    public /* synthetic */ PhotoOrderRegistForm(PhotoOrderItem photoOrderItem, String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : photoOrderItem, (i10 & 2) != 0 ? "APPLE_IN_APP" : str);
    }
}
