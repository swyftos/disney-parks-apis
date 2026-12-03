package S9;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: S9.S0, reason: from toString */
/* JADX INFO: compiled from: PhotoOrderPaymentInformation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b#\u0010*\"\u0004\b+\u0010,R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"LS9/S0;", "", "LO7/U;", "photoOrderCategory", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "checkoutResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "selectedPaymentMethod", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "selectedConvenienceStore", "", "LS9/M;", "selectedPhotos", "<init>", "(LO7/U;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/U;", "b", "()LO7/U;", "setPhotoOrderCategory", "(LO7/U;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "setCheckoutResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "setSelectedPaymentMethod", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "setSelectedConvenienceStore", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "e", "Ljava/util/List;", "()Ljava/util/List;", "setSelectedPhotos", "(Ljava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PhotoOrderPaymentInformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private O7.U photoOrderCategory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private PhotoOrderCheckoutResponse checkoutResponse;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private PhotoPaymentMethodEnum selectedPaymentMethod;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private PhotoPaymentConvenienceStore selectedConvenienceStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private List<PhotoItem> selectedPhotos;

    public PhotoOrderPaymentInformation(O7.U photoOrderCategory, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, PhotoPaymentMethodEnum photoPaymentMethodEnum, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, List<PhotoItem> list) {
        C1346t.f(photoOrderCategory, "photoOrderCategory");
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
    public final O7.U getPhotoOrderCategory() {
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
        return this.photoOrderCategory == photoOrderPaymentInformation.photoOrderCategory && C1346t.a(this.checkoutResponse, photoOrderPaymentInformation.checkoutResponse) && this.selectedPaymentMethod == photoOrderPaymentInformation.selectedPaymentMethod && C1346t.a(this.selectedConvenienceStore, photoOrderPaymentInformation.selectedConvenienceStore) && C1346t.a(this.selectedPhotos, photoOrderPaymentInformation.selectedPhotos);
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
