package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewScreenStateAnalytics;", "Ljava/io/Serializable;", "swid", "", "productType", "fileType", ARPlusLensActivity.LENS_ID, "date", "duration", "", "fileSaved", "", "fileShared", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZ)V", "getSwid", "()Ljava/lang/String;", "getProductType", "getFileType", "getLensId", "getDate", "getDuration", "()I", "getFileSaved", "()Z", "getFileShared", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ARPlusLensPreviewScreenStateAnalytics implements Serializable {
    public static final int $stable = 0;

    @SerializedName("Date")
    @NotNull
    private final String date;

    @SerializedName("Duration")
    private final int duration;

    @SerializedName("ProductSaved")
    private final boolean fileSaved;

    @SerializedName("ProductShared")
    private final boolean fileShared;

    @SerializedName("CaptureType")
    @NotNull
    private final String fileType;

    @SerializedName("Name")
    @NotNull
    private final String lensId;

    @SerializedName("ProductType")
    @NotNull
    private final String productType;

    @SerializedName("SWID")
    @NotNull
    private final String swid;

    public ARPlusLensPreviewScreenStateAnalytics(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(str2, "productType");
        Intrinsics.checkNotNullParameter(str3, "fileType");
        Intrinsics.checkNotNullParameter(str4, ARPlusLensActivity.LENS_ID);
        Intrinsics.checkNotNullParameter(str5, "date");
        this.swid = str;
        this.productType = str2;
        this.fileType = str3;
        this.lensId = str4;
        this.date = str5;
        this.duration = i;
        this.fileSaved = z;
        this.fileShared = z2;
    }

    public static /* synthetic */ ARPlusLensPreviewScreenStateAnalytics copy$default(ARPlusLensPreviewScreenStateAnalytics aRPlusLensPreviewScreenStateAnalytics, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aRPlusLensPreviewScreenStateAnalytics.swid;
        }
        if ((i2 & 2) != 0) {
            str2 = aRPlusLensPreviewScreenStateAnalytics.productType;
        }
        if ((i2 & 4) != 0) {
            str3 = aRPlusLensPreviewScreenStateAnalytics.fileType;
        }
        if ((i2 & 8) != 0) {
            str4 = aRPlusLensPreviewScreenStateAnalytics.lensId;
        }
        if ((i2 & 16) != 0) {
            str5 = aRPlusLensPreviewScreenStateAnalytics.date;
        }
        if ((i2 & 32) != 0) {
            i = aRPlusLensPreviewScreenStateAnalytics.duration;
        }
        if ((i2 & 64) != 0) {
            z = aRPlusLensPreviewScreenStateAnalytics.fileSaved;
        }
        if ((i2 & 128) != 0) {
            z2 = aRPlusLensPreviewScreenStateAnalytics.fileShared;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str6 = str5;
        int i3 = i;
        return aRPlusLensPreviewScreenStateAnalytics.copy(str, str2, str3, str4, str6, i3, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFileSaved() {
        return this.fileSaved;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFileShared() {
        return this.fileShared;
    }

    @NotNull
    public final ARPlusLensPreviewScreenStateAnalytics copy(@NotNull String swid, @NotNull String productType, @NotNull String fileType, @NotNull String lensId, @NotNull String date, int duration, boolean fileSaved, boolean fileShared) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        Intrinsics.checkNotNullParameter(date, "date");
        return new ARPlusLensPreviewScreenStateAnalytics(swid, productType, fileType, lensId, date, duration, fileSaved, fileShared);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARPlusLensPreviewScreenStateAnalytics)) {
            return false;
        }
        ARPlusLensPreviewScreenStateAnalytics aRPlusLensPreviewScreenStateAnalytics = (ARPlusLensPreviewScreenStateAnalytics) other;
        return Intrinsics.areEqual(this.swid, aRPlusLensPreviewScreenStateAnalytics.swid) && Intrinsics.areEqual(this.productType, aRPlusLensPreviewScreenStateAnalytics.productType) && Intrinsics.areEqual(this.fileType, aRPlusLensPreviewScreenStateAnalytics.fileType) && Intrinsics.areEqual(this.lensId, aRPlusLensPreviewScreenStateAnalytics.lensId) && Intrinsics.areEqual(this.date, aRPlusLensPreviewScreenStateAnalytics.date) && this.duration == aRPlusLensPreviewScreenStateAnalytics.duration && this.fileSaved == aRPlusLensPreviewScreenStateAnalytics.fileSaved && this.fileShared == aRPlusLensPreviewScreenStateAnalytics.fileShared;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getFileSaved() {
        return this.fileSaved;
    }

    public final boolean getFileShared() {
        return this.fileShared;
    }

    @NotNull
    public final String getFileType() {
        return this.fileType;
    }

    @NotNull
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    public final String getProductType() {
        return this.productType;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (((((((((((((this.swid.hashCode() * 31) + this.productType.hashCode()) * 31) + this.fileType.hashCode()) * 31) + this.lensId.hashCode()) * 31) + this.date.hashCode()) * 31) + Integer.hashCode(this.duration)) * 31) + Boolean.hashCode(this.fileSaved)) * 31) + Boolean.hashCode(this.fileShared);
    }

    @NotNull
    public String toString() {
        return "ARPlusLensPreviewScreenStateAnalytics(swid=" + this.swid + ", productType=" + this.productType + ", fileType=" + this.fileType + ", lensId=" + this.lensId + ", date=" + this.date + ", duration=" + this.duration + ", fileSaved=" + this.fileSaved + ", fileShared=" + this.fileShared + ")";
    }
}
