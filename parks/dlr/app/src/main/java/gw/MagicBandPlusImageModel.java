package gw;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gw.j, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B¶\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012u\u0010\u0011\u001aq\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0086\u0001\u0010\u0011\u001aq\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010\u0018R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b+\u0010\u0018¨\u0006,"}, d2 = {"Lgw/j;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "", "productName", "vid", "Lkotlin/Function5;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "skuName", "", "isSelected", "isActivated", "", "currentPosition", "bandCount", CBDineDetailConstants.IMAGE_ACCESSIBILITY, "isSemiTransparent", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function5;ZZII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "d", "getVid", "Lkotlin/jvm/functions/Function5;", "c", "()Lkotlin/jvm/functions/Function5;", "Z", "f", "()Z", "e", "I", "a", "getBandCount", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MagicBandPlusImageModel {
    public static final int $stable = 8;
    private final int bandCount;
    private final int currentPosition;

    @NotNull
    private final MAAssetType image;

    @NotNull
    private final Function5<String, Boolean, Boolean, Integer, Integer, String> imageAccessibility;
    private final boolean isActivated;
    private final boolean isSemiTransparent;

    @NotNull
    private final String productName;

    @NotNull
    private final String vid;

    /* JADX WARN: Multi-variable type inference failed */
    public MagicBandPlusImageModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull Function5<? super String, ? super Boolean, ? super Boolean, ? super Integer, ? super Integer, String> function5, boolean z, boolean z2, int i, int i2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "image");
        Intrinsics.checkNotNullParameter(str, "productName");
        Intrinsics.checkNotNullParameter(str2, "vid");
        Intrinsics.checkNotNullParameter(function5, CBDineDetailConstants.IMAGE_ACCESSIBILITY);
        this.image = mAAssetType;
        this.productName = str;
        this.vid = str2;
        this.imageAccessibility = function5;
        this.isSemiTransparent = z;
        this.isActivated = z2;
        this.currentPosition = i;
        this.bandCount = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MAAssetType getImage() {
        return this.image;
    }

    @NotNull
    public final Function5<String, Boolean, Boolean, Integer, Integer, String> c() {
        return this.imageAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsActivated() {
        return this.isActivated;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandPlusImageModel)) {
            return false;
        }
        MagicBandPlusImageModel magicBandPlusImageModel = (MagicBandPlusImageModel) other;
        return Intrinsics.areEqual(this.image, magicBandPlusImageModel.image) && Intrinsics.areEqual(this.productName, magicBandPlusImageModel.productName) && Intrinsics.areEqual(this.vid, magicBandPlusImageModel.vid) && Intrinsics.areEqual(this.imageAccessibility, magicBandPlusImageModel.imageAccessibility) && this.isSemiTransparent == magicBandPlusImageModel.isSemiTransparent && this.isActivated == magicBandPlusImageModel.isActivated && this.currentPosition == magicBandPlusImageModel.currentPosition && this.bandCount == magicBandPlusImageModel.bandCount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSemiTransparent() {
        return this.isSemiTransparent;
    }

    public int hashCode() {
        return (((((((((((((this.image.hashCode() * 31) + this.productName.hashCode()) * 31) + this.vid.hashCode()) * 31) + this.imageAccessibility.hashCode()) * 31) + Boolean.hashCode(this.isSemiTransparent)) * 31) + Boolean.hashCode(this.isActivated)) * 31) + Integer.hashCode(this.currentPosition)) * 31) + Integer.hashCode(this.bandCount);
    }

    @NotNull
    public String toString() {
        return "MagicBandPlusImageModel(image=" + this.image + ", productName=" + this.productName + ", vid=" + this.vid + ", imageAccessibility=" + this.imageAccessibility + ", isSemiTransparent=" + this.isSemiTransparent + ", isActivated=" + this.isActivated + ", currentPosition=" + this.currentPosition + ", bandCount=" + this.bandCount + ")";
    }
}
