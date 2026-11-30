package com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "Landroid/os/Parcelable;", "", "numberOfUsers", "positionOfUser", "", "productsString", "<init>", "(IILjava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "a", "b", "Ljava/lang/String;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeSettingsModalAnalyticsData implements Parcelable {
    private final int numberOfUsers;
    private final int positionOfUser;

    @NotNull
    private final String productsString;

    @NotNull
    public static final Parcelable.Creator<HawkeyeSettingsModalAnalyticsData> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeSettingsModalAnalyticsData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeSettingsModalAnalyticsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeSettingsModalAnalyticsData(parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeSettingsModalAnalyticsData[] newArray(int i) {
            return new HawkeyeSettingsModalAnalyticsData[i];
        }
    }

    public HawkeyeSettingsModalAnalyticsData(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "productsString");
        this.numberOfUsers = i;
        this.positionOfUser = i2;
        this.productsString = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getNumberOfUsers() {
        return this.numberOfUsers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPositionOfUser() {
        return this.positionOfUser;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductsString() {
        return this.productsString;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeSettingsModalAnalyticsData)) {
            return false;
        }
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = (HawkeyeSettingsModalAnalyticsData) other;
        return this.numberOfUsers == hawkeyeSettingsModalAnalyticsData.numberOfUsers && this.positionOfUser == hawkeyeSettingsModalAnalyticsData.positionOfUser && Intrinsics.areEqual(this.productsString, hawkeyeSettingsModalAnalyticsData.productsString);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.numberOfUsers) * 31) + Integer.hashCode(this.positionOfUser)) * 31) + this.productsString.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeSettingsModalAnalyticsData(numberOfUsers=" + this.numberOfUsers + ", positionOfUser=" + this.positionOfUser + ", productsString=" + this.productsString + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.numberOfUsers);
        dest.writeInt(this.positionOfUser);
        dest.writeString(this.productsString);
    }

    public /* synthetic */ HawkeyeSettingsModalAnalyticsData(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? "" : str);
    }
}
