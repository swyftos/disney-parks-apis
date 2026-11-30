package com.disney.wdpro.ma.das.ui.booking.jam.config;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "Landroid/os/Parcelable;", "nextScreenBundle", "Landroid/os/Bundle;", "primaryGuestConflicted", _UrlKt.FRAGMENT_ENCODE_SET, "initData", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamViewModelInitData;", "completionDeeplink", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Landroid/os/Bundle;ZLcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamViewModelInitData;Ljava/lang/String;)V", "getNextScreenBundle", "()Landroid/os/Bundle;", "getPrimaryGuestConflicted", "()Z", "getInitData", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamViewModelInitData;", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamNavData implements Parcelable {

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final DasJamViewModelInitData initData;

    @NotNull
    private final Bundle nextScreenBundle;
    private final boolean primaryGuestConflicted;

    @NotNull
    public static final Parcelable.Creator<DasJamNavData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasJamNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DasJamNavData(parcel.readBundle(DasJamNavData.class.getClassLoader()), parcel.readInt() != 0, DasJamViewModelInitData.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamNavData[] newArray(int i) {
            return new DasJamNavData[i];
        }
    }

    public DasJamNavData(@NotNull Bundle bundle, boolean z, @NotNull DasJamViewModelInitData dasJamViewModelInitData, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bundle, "nextScreenBundle");
        Intrinsics.checkNotNullParameter(dasJamViewModelInitData, "initData");
        this.nextScreenBundle = bundle;
        this.primaryGuestConflicted = z;
        this.initData = dasJamViewModelInitData;
        this.completionDeeplink = str;
    }

    public static /* synthetic */ DasJamNavData copy$default(DasJamNavData dasJamNavData, Bundle bundle, boolean z, DasJamViewModelInitData dasJamViewModelInitData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = dasJamNavData.nextScreenBundle;
        }
        if ((i & 2) != 0) {
            z = dasJamNavData.primaryGuestConflicted;
        }
        if ((i & 4) != 0) {
            dasJamViewModelInitData = dasJamNavData.initData;
        }
        if ((i & 8) != 0) {
            str = dasJamNavData.completionDeeplink;
        }
        return dasJamNavData.copy(bundle, z, dasJamViewModelInitData, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bundle getNextScreenBundle() {
        return this.nextScreenBundle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPrimaryGuestConflicted() {
        return this.primaryGuestConflicted;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DasJamViewModelInitData getInitData() {
        return this.initData;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final DasJamNavData copy(@NotNull Bundle nextScreenBundle, boolean primaryGuestConflicted, @NotNull DasJamViewModelInitData initData, @Nullable String completionDeeplink) {
        Intrinsics.checkNotNullParameter(nextScreenBundle, "nextScreenBundle");
        Intrinsics.checkNotNullParameter(initData, "initData");
        return new DasJamNavData(nextScreenBundle, primaryGuestConflicted, initData, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamNavData)) {
            return false;
        }
        DasJamNavData dasJamNavData = (DasJamNavData) other;
        return Intrinsics.areEqual(this.nextScreenBundle, dasJamNavData.nextScreenBundle) && this.primaryGuestConflicted == dasJamNavData.primaryGuestConflicted && Intrinsics.areEqual(this.initData, dasJamNavData.initData) && Intrinsics.areEqual(this.completionDeeplink, dasJamNavData.completionDeeplink);
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final DasJamViewModelInitData getInitData() {
        return this.initData;
    }

    @NotNull
    public final Bundle getNextScreenBundle() {
        return this.nextScreenBundle;
    }

    public final boolean getPrimaryGuestConflicted() {
        return this.primaryGuestConflicted;
    }

    public int hashCode() {
        int iHashCode = ((((this.nextScreenBundle.hashCode() * 31) + Boolean.hashCode(this.primaryGuestConflicted)) * 31) + this.initData.hashCode()) * 31;
        String str = this.completionDeeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DasJamNavData(nextScreenBundle=" + this.nextScreenBundle + ", primaryGuestConflicted=" + this.primaryGuestConflicted + ", initData=" + this.initData + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeBundle(this.nextScreenBundle);
        dest.writeInt(this.primaryGuestConflicted ? 1 : 0);
        this.initData.writeToParcel(dest, flags);
        dest.writeString(this.completionDeeplink);
    }
}
