package com.disney.wdpro.sag.tutorial.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;", "Landroid/os/Parcelable;", "step", "", "linkType", "pageDetailName", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStep", "()Ljava/lang/String;", "getLinkType", "getPageDetailName", "getAssetId", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TutorialAnalytics implements Parcelable {

    @NotNull
    private final String assetId;

    @NotNull
    private final String linkType;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String step;

    @NotNull
    public static final Parcelable.Creator<TutorialAnalytics> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TutorialAnalytics> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialAnalytics createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TutorialAnalytics(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialAnalytics[] newArray(int i) {
            return new TutorialAnalytics[i];
        }
    }

    public TutorialAnalytics(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "step");
        Intrinsics.checkNotNullParameter(str2, "linkType");
        Intrinsics.checkNotNullParameter(str3, "pageDetailName");
        Intrinsics.checkNotNullParameter(str4, "assetId");
        this.step = str;
        this.linkType = str2;
        this.pageDetailName = str3;
        this.assetId = str4;
    }

    public static /* synthetic */ TutorialAnalytics copy$default(TutorialAnalytics tutorialAnalytics, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tutorialAnalytics.step;
        }
        if ((i & 2) != 0) {
            str2 = tutorialAnalytics.linkType;
        }
        if ((i & 4) != 0) {
            str3 = tutorialAnalytics.pageDetailName;
        }
        if ((i & 8) != 0) {
            str4 = tutorialAnalytics.assetId;
        }
        return tutorialAnalytics.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStep() {
        return this.step;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkType() {
        return this.linkType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    public final TutorialAnalytics copy(@NotNull String step, @NotNull String linkType, @NotNull String pageDetailName, @NotNull String assetId) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        return new TutorialAnalytics(step, linkType, pageDetailName, assetId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TutorialAnalytics)) {
            return false;
        }
        TutorialAnalytics tutorialAnalytics = (TutorialAnalytics) other;
        return Intrinsics.areEqual(this.step, tutorialAnalytics.step) && Intrinsics.areEqual(this.linkType, tutorialAnalytics.linkType) && Intrinsics.areEqual(this.pageDetailName, tutorialAnalytics.pageDetailName) && Intrinsics.areEqual(this.assetId, tutorialAnalytics.assetId);
    }

    @NotNull
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    public final String getLinkType() {
        return this.linkType;
    }

    @NotNull
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    public final String getStep() {
        return this.step;
    }

    public int hashCode() {
        return (((((this.step.hashCode() * 31) + this.linkType.hashCode()) * 31) + this.pageDetailName.hashCode()) * 31) + this.assetId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TutorialAnalytics(step=" + this.step + ", linkType=" + this.linkType + ", pageDetailName=" + this.pageDetailName + ", assetId=" + this.assetId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.step);
        dest.writeString(this.linkType);
        dest.writeString(this.pageDetailName);
        dest.writeString(this.assetId);
    }
}
