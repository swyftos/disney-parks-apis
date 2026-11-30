package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUnlockedLens;", "", "startDate", "", "endDate", ARPlusLensActivity.LENS_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getLensId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ARPlusUnlockedLens {
    public static final int $stable = 0;

    @NotNull
    private final String endDate;

    @NotNull
    private final String lensId;

    @NotNull
    private final String startDate;

    public ARPlusUnlockedLens(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "startDate");
        Intrinsics.checkNotNullParameter(str2, "endDate");
        Intrinsics.checkNotNullParameter(str3, ARPlusLensActivity.LENS_ID);
        this.startDate = str;
        this.endDate = str2;
        this.lensId = str3;
    }

    public static /* synthetic */ ARPlusUnlockedLens copy$default(ARPlusUnlockedLens aRPlusUnlockedLens, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aRPlusUnlockedLens.startDate;
        }
        if ((i & 2) != 0) {
            str2 = aRPlusUnlockedLens.endDate;
        }
        if ((i & 4) != 0) {
            str3 = aRPlusUnlockedLens.lensId;
        }
        return aRPlusUnlockedLens.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    public final ARPlusUnlockedLens copy(@NotNull String startDate, @NotNull String endDate, @NotNull String lensId) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        return new ARPlusUnlockedLens(startDate, endDate, lensId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARPlusUnlockedLens)) {
            return false;
        }
        ARPlusUnlockedLens aRPlusUnlockedLens = (ARPlusUnlockedLens) other;
        return Intrinsics.areEqual(this.startDate, aRPlusUnlockedLens.startDate) && Intrinsics.areEqual(this.endDate, aRPlusUnlockedLens.endDate) && Intrinsics.areEqual(this.lensId, aRPlusUnlockedLens.lensId);
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.lensId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ARPlusUnlockedLens(startDate=" + this.startDate + ", endDate=" + this.endDate + ", lensId=" + this.lensId + ")";
    }
}
