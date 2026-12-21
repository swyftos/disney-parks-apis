package R9;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: R9.S0, reason: from toString */
/* JADX INFO: compiled from: PhotoOrderPaymentInformation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b#\u0010*\"\u0004\b+\u0010,R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"LR9/S0;", "", "LL7/U;", "photoOrderCategory", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "checkoutResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "selectedPaymentMethod", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "selectedConvenienceStore", "", "LR9/M;", "selectedPhotos", "<init>", "(LL7/U;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/U;", "b", "()LL7/U;", "setPhotoOrderCategory", "(LL7/U;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "setCheckoutResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "setSelectedPaymentMethod", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "setSelectedConvenienceStore", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "e", "Ljava/util/List;", "()Ljava/util/List;", "setSelectedPhotos", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOrderPaymentInformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private L7.U photoOrderCategory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoOrderCheckoutResponse checkoutResponse;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoPaymentMethodEnum selectedPaymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoPaymentConvenienceStore selectedConvenienceStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private List<PhotoItem> selectedPhotos;

    public PhotoOrderPaymentInformation(L7.U photoOrderCategory, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, PhotoPaymentMethodEnum photoPaymentMethodEnum, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, List<PhotoItem> list) {
        C4448t.f(photoOrderCategory, "photoOrderCategory");
        this.photoOrderCategory = photoOrderCategory;
        this.checkoutResponse = photoOrderCheckoutResponse;
        this.selectedPaymentMethod = photoPaymentMethodEnum;
        this.selectedConvenienceStore = photoPaymentConvenienceStore;
        this.selectedPhotos = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PhotoOrderCheckoutResponse getCheckoutResponse() {
        return this.checkoutResponse;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final L7.U getPhotoOrderCategory() {
        return this.photoOrderCategory;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PhotoPaymentConvenienceStore getSelectedConvenienceStore() {
        return this.selectedConvenienceStore;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PhotoPaymentMethodEnum getSelectedPaymentMethod() {
        return this.selectedPaymentMethod;
    }

    public final List<PhotoItem> e() {
        return this.selectedPhotos;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderPaymentInformation)) {
            return false;
        }
        PhotoOrderPaymentInformation photoOrderPaymentInformation = (PhotoOrderPaymentInformation) other;
        return this.photoOrderCategory == photoOrderPaymentInformation.photoOrderCategory && C4448t.a(this.checkoutResponse, photoOrderPaymentInformation.checkoutResponse) && this.selectedPaymentMethod == photoOrderPaymentInformation.selectedPaymentMethod && C4448t.a(this.selectedConvenienceStore, photoOrderPaymentInformation.selectedConvenienceStore) && C4448t.a(this.selectedPhotos, photoOrderPaymentInformation.selectedPhotos);
    }

    public int hashCode() {
        int iHashCode = this.photoOrderCategory.hashCode() * 31;
        PhotoOrderCheckoutResponse photoOrderCheckoutResponse = this.checkoutResponse;
        int iHashCode2 = (iHashCode + (photoOrderCheckoutResponse == null ? 0 : photoOrderCheckoutResponse.hashCode())) * 31;
        PhotoPaymentMethodEnum photoPaymentMethodEnum = this.selectedPaymentMethod;
        int iHashCode3 = (iHashCode2 + (photoPaymentMethodEnum == null ? 0 : photoPaymentMethodEnum.hashCode())) * 31;
        PhotoPaymentConvenienceStore photoPaymentConvenienceStore = this.selectedConvenienceStore;
        int iHashCode4 = (iHashCode3 + (photoPaymentConvenienceStore == null ? 0 : photoPaymentConvenienceStore.hashCode())) * 31;
        List<PhotoItem> list = this.selectedPhotos;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PhotoOrderPaymentInformation(photoOrderCategory=" + this.photoOrderCategory + ", checkoutResponse=" + this.checkoutResponse + ", selectedPaymentMethod=" + this.selectedPaymentMethod + ", selectedConvenienceStore=" + this.selectedConvenienceStore + ", selectedPhotos=" + this.selectedPhotos + ")";
    }
}
