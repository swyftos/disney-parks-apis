package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.d0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R,\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010$\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/d0;", "", "", "showProfileDetails", "", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "badgeList", "avatarImageDefinition", "", "displayedUserName", "avatarAccessibility", "<init>", "(ZLjava/util/List;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "setShowProfileDetails", "(Z)V", "Ljava/util/List;", "c", "()Ljava/util/List;", "setBadgeList", "(Ljava/util/List;)V", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "b", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setAvatarImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Ljava/lang/String;", "d", "setDisplayedUserName", "(Ljava/lang/String;)V", "a", "setAvatarAccessibility", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ThemeableHeaderProfileDetails {
    private String avatarAccessibility;
    private ImageDefinition avatarImageDefinition;
    private List<ImageDefinition> badgeList;
    private String displayedUserName;
    private boolean showProfileDetails;

    public ThemeableHeaderProfileDetails() {
        this(false, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAvatarAccessibility() {
        return this.avatarAccessibility;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ImageDefinition getAvatarImageDefinition() {
        return this.avatarImageDefinition;
    }

    public final List<ImageDefinition> c() {
        return this.badgeList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDisplayedUserName() {
        return this.displayedUserName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getShowProfileDetails() {
        return this.showProfileDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeableHeaderProfileDetails)) {
            return false;
        }
        ThemeableHeaderProfileDetails themeableHeaderProfileDetails = (ThemeableHeaderProfileDetails) other;
        return this.showProfileDetails == themeableHeaderProfileDetails.showProfileDetails && Intrinsics.areEqual(this.badgeList, themeableHeaderProfileDetails.badgeList) && Intrinsics.areEqual(this.avatarImageDefinition, themeableHeaderProfileDetails.avatarImageDefinition) && Intrinsics.areEqual(this.displayedUserName, themeableHeaderProfileDetails.displayedUserName) && Intrinsics.areEqual(this.avatarAccessibility, themeableHeaderProfileDetails.avatarAccessibility);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showProfileDetails) * 31;
        List<ImageDefinition> list = this.badgeList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ImageDefinition imageDefinition = this.avatarImageDefinition;
        int iHashCode3 = (iHashCode2 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        String str = this.displayedUserName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarAccessibility;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ThemeableHeaderProfileDetails(showProfileDetails=" + this.showProfileDetails + ", badgeList=" + this.badgeList + ", avatarImageDefinition=" + this.avatarImageDefinition + ", displayedUserName=" + this.displayedUserName + ", avatarAccessibility=" + this.avatarAccessibility + ")";
    }

    public ThemeableHeaderProfileDetails(boolean z, List<ImageDefinition> list, ImageDefinition imageDefinition, String str, String str2) {
        this.showProfileDetails = z;
        this.badgeList = list;
        this.avatarImageDefinition = imageDefinition;
        this.displayedUserName = str;
        this.avatarAccessibility = str2;
    }

    public /* synthetic */ ThemeableHeaderProfileDetails(boolean z, List list, ImageDefinition imageDefinition, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : imageDefinition, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }
}
