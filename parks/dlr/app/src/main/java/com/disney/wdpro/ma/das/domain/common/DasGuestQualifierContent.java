package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryUserQualifier", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "loggedInUserQualifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrimaryUserQualifier", "()Ljava/lang/String;", "getLoggedInUserQualifier", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasGuestQualifierContent {

    @NotNull
    public static final String DEFAULT_LOGGED_IN_USER_QUALIFIER = "(Me)";

    @NotNull
    private final String loggedInUserQualifier;

    @NotNull
    private final String primaryUserQualifier;

    public DasGuestQualifierContent(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "primaryUserQualifier");
        Intrinsics.checkNotNullParameter(str2, "loggedInUserQualifier");
        this.primaryUserQualifier = str;
        this.loggedInUserQualifier = str2;
    }

    public static /* synthetic */ DasGuestQualifierContent copy$default(DasGuestQualifierContent dasGuestQualifierContent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasGuestQualifierContent.primaryUserQualifier;
        }
        if ((i & 2) != 0) {
            str2 = dasGuestQualifierContent.loggedInUserQualifier;
        }
        return dasGuestQualifierContent.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryUserQualifier() {
        return this.primaryUserQualifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoggedInUserQualifier() {
        return this.loggedInUserQualifier;
    }

    @NotNull
    public final DasGuestQualifierContent copy(@NotNull String primaryUserQualifier, @NotNull String loggedInUserQualifier) {
        Intrinsics.checkNotNullParameter(primaryUserQualifier, "primaryUserQualifier");
        Intrinsics.checkNotNullParameter(loggedInUserQualifier, "loggedInUserQualifier");
        return new DasGuestQualifierContent(primaryUserQualifier, loggedInUserQualifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasGuestQualifierContent)) {
            return false;
        }
        DasGuestQualifierContent dasGuestQualifierContent = (DasGuestQualifierContent) other;
        return Intrinsics.areEqual(this.primaryUserQualifier, dasGuestQualifierContent.primaryUserQualifier) && Intrinsics.areEqual(this.loggedInUserQualifier, dasGuestQualifierContent.loggedInUserQualifier);
    }

    @NotNull
    public final String getLoggedInUserQualifier() {
        return this.loggedInUserQualifier;
    }

    @NotNull
    public final String getPrimaryUserQualifier() {
        return this.primaryUserQualifier;
    }

    public int hashCode() {
        return (this.primaryUserQualifier.hashCode() * 31) + this.loggedInUserQualifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasGuestQualifierContent(primaryUserQualifier=" + this.primaryUserQualifier + ", loggedInUserQualifier=" + this.loggedInUserQualifier + ")";
    }

    public /* synthetic */ DasGuestQualifierContent(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? DEFAULT_LOGGED_IN_USER_QUALIFIER : str2);
    }
}
