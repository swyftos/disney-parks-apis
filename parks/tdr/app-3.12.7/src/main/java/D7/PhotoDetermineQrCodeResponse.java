package D7;

import L7.Z;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.t, reason: from toString */
/* JADX INFO: compiled from: PhotoDetermineQrCodeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\u0005R(\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"LD7/t;", "", "", "photoQrCodeTypeValue", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPhotoQrCodeTypeValue", "setPhotoQrCodeTypeValue", "LL7/Z;", "value", "()LL7/Z;", "setQrCodeType", "(LL7/Z;)V", "qrCodeType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoDetermineQrCodeResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("qrCodeType")
    private String photoQrCodeTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoDetermineQrCodeResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final Z a() {
        for (Z z10 : Z.values()) {
            if (C4448t.a(z10.getValue(), this.photoQrCodeTypeValue)) {
                return z10;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhotoDetermineQrCodeResponse) && C4448t.a(this.photoQrCodeTypeValue, ((PhotoDetermineQrCodeResponse) other).photoQrCodeTypeValue);
    }

    public int hashCode() {
        return this.photoQrCodeTypeValue.hashCode();
    }

    public String toString() {
        return "PhotoDetermineQrCodeResponse(photoQrCodeTypeValue=" + this.photoQrCodeTypeValue + ")";
    }

    public PhotoDetermineQrCodeResponse(String photoQrCodeTypeValue) {
        C4448t.f(photoQrCodeTypeValue, "photoQrCodeTypeValue");
        this.photoQrCodeTypeValue = photoQrCodeTypeValue;
    }

    public /* synthetic */ PhotoDetermineQrCodeResponse(String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "RIDE" : str);
    }
}
