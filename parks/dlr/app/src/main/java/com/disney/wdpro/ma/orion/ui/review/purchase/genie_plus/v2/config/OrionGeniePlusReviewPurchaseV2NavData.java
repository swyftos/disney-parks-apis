package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/config/OrionGeniePlusReviewPurchaseV2NavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "availDate", "Ljava/time/LocalDate;", "cameFromIntroScreen", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/time/LocalDate;Z)V", "getOrderId", "()Ljava/lang/String;", "getOnboardedIds", "()Ljava/util/Set;", "getCompletionDeepLink", "getAvailDate", "()Ljava/time/LocalDate;", "getCameFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusReviewPurchaseV2NavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusReviewPurchaseV2NavData> CREATOR = new Creator();

    @NotNull
    private final LocalDate availDate;
    private final boolean cameFromIntroScreen;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final Set<String> onboardedIds;

    @Nullable
    private final String orderId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusReviewPurchaseV2NavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusReviewPurchaseV2NavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(parcel.readString());
            }
            return new OrionGeniePlusReviewPurchaseV2NavData(string, linkedHashSet, parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusReviewPurchaseV2NavData[] newArray(int i) {
            return new OrionGeniePlusReviewPurchaseV2NavData[i];
        }
    }

    public OrionGeniePlusReviewPurchaseV2NavData(@Nullable String str, @NotNull Set<String> set, @Nullable String str2, @NotNull LocalDate localDate, boolean z) {
        Intrinsics.checkNotNullParameter(set, "onboardedIds");
        Intrinsics.checkNotNullParameter(localDate, "availDate");
        this.orderId = str;
        this.onboardedIds = set;
        this.completionDeepLink = str2;
        this.availDate = localDate;
        this.cameFromIntroScreen = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusReviewPurchaseV2NavData copy$default(OrionGeniePlusReviewPurchaseV2NavData orionGeniePlusReviewPurchaseV2NavData, String str, Set set, String str2, LocalDate localDate, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusReviewPurchaseV2NavData.orderId;
        }
        if ((i & 2) != 0) {
            set = orionGeniePlusReviewPurchaseV2NavData.onboardedIds;
        }
        if ((i & 4) != 0) {
            str2 = orionGeniePlusReviewPurchaseV2NavData.completionDeepLink;
        }
        if ((i & 8) != 0) {
            localDate = orionGeniePlusReviewPurchaseV2NavData.availDate;
        }
        if ((i & 16) != 0) {
            z = orionGeniePlusReviewPurchaseV2NavData.cameFromIntroScreen;
        }
        boolean z2 = z;
        String str3 = str2;
        return orionGeniePlusReviewPurchaseV2NavData.copy(str, set, str3, localDate, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final Set<String> component2() {
        return this.onboardedIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getAvailDate() {
        return this.availDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    @NotNull
    public final OrionGeniePlusReviewPurchaseV2NavData copy(@Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, @NotNull LocalDate availDate, boolean cameFromIntroScreen) {
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        return new OrionGeniePlusReviewPurchaseV2NavData(orderId, onboardedIds, completionDeepLink, availDate, cameFromIntroScreen);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusReviewPurchaseV2NavData)) {
            return false;
        }
        OrionGeniePlusReviewPurchaseV2NavData orionGeniePlusReviewPurchaseV2NavData = (OrionGeniePlusReviewPurchaseV2NavData) other;
        return Intrinsics.areEqual(this.orderId, orionGeniePlusReviewPurchaseV2NavData.orderId) && Intrinsics.areEqual(this.onboardedIds, orionGeniePlusReviewPurchaseV2NavData.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, orionGeniePlusReviewPurchaseV2NavData.completionDeepLink) && Intrinsics.areEqual(this.availDate, orionGeniePlusReviewPurchaseV2NavData.availDate) && this.cameFromIntroScreen == orionGeniePlusReviewPurchaseV2NavData.cameFromIntroScreen;
    }

    @NotNull
    public final LocalDate getAvailDate() {
        return this.availDate;
    }

    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final Set<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31;
        String str2 = this.completionDeepLink;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.availDate.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusReviewPurchaseV2NavData(orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", availDate=" + this.availDate + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.orderId);
        Set<String> set = this.onboardedIds;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        dest.writeString(this.completionDeepLink);
        dest.writeSerializable(this.availDate);
        dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
    }

    public /* synthetic */ OrionGeniePlusReviewPurchaseV2NavData(String str, Set set, String str2, LocalDate localDate, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, (i & 4) != 0 ? null : str2, localDate, z);
    }
}
