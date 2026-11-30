package com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "Landroid/os/Parcelable;", "", "totalSize", "", "isPrimary", "<init>", "(IZ)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "a", "Z", "b", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaTypeMenuAnalyticsData implements Parcelable {
    private final boolean isPrimary;
    private final int totalSize;

    @NotNull
    public static final Parcelable.Creator<HawkeyeMediaTypeMenuAnalyticsData> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeMediaTypeMenuAnalyticsData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMediaTypeMenuAnalyticsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeMediaTypeMenuAnalyticsData(parcel.readInt(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMediaTypeMenuAnalyticsData[] newArray(int i) {
            return new HawkeyeMediaTypeMenuAnalyticsData[i];
        }
    }

    public HawkeyeMediaTypeMenuAnalyticsData(int i, boolean z) {
        this.totalSize = i;
        this.isPrimary = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getTotalSize() {
        return this.totalSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaTypeMenuAnalyticsData)) {
            return false;
        }
        HawkeyeMediaTypeMenuAnalyticsData hawkeyeMediaTypeMenuAnalyticsData = (HawkeyeMediaTypeMenuAnalyticsData) other;
        return this.totalSize == hawkeyeMediaTypeMenuAnalyticsData.totalSize && this.isPrimary == hawkeyeMediaTypeMenuAnalyticsData.isPrimary;
    }

    public int hashCode() {
        return (Integer.hashCode(this.totalSize) * 31) + Boolean.hashCode(this.isPrimary);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaTypeMenuAnalyticsData(totalSize=" + this.totalSize + ", isPrimary=" + this.isPrimary + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.totalSize);
        dest.writeInt(this.isPrimary ? 1 : 0);
    }
}
