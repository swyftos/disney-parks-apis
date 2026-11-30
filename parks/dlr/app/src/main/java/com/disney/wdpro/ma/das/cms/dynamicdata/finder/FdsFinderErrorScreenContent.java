package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryMessage", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "secondaryMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrimaryMessage", "()Ljava/lang/String;", "getSecondaryMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FdsFinderErrorScreenContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEFAULT_PRIMARY_ERROR_MESSAGE = "No Results Currently Available";

    @NotNull
    public static final String DEFAULT_SECONDARY_ERROR_MESSAGE = "Please try again later";

    @NotNull
    private final String primaryMessage;

    @NotNull
    private final String secondaryMessage;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "DEFAULT_PRIMARY_ERROR_MESSAGE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "DEFAULT_SECONDARY_ERROR_MESSAGE", "getDefaultErrorMessage", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FdsFinderErrorScreenContent getDefaultErrorMessage() {
            return new FdsFinderErrorScreenContent(FdsFinderErrorScreenContent.DEFAULT_PRIMARY_ERROR_MESSAGE, FdsFinderErrorScreenContent.DEFAULT_SECONDARY_ERROR_MESSAGE);
        }

        private Companion() {
        }
    }

    public FdsFinderErrorScreenContent(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "primaryMessage");
        Intrinsics.checkNotNullParameter(str2, "secondaryMessage");
        this.primaryMessage = str;
        this.secondaryMessage = str2;
    }

    public static /* synthetic */ FdsFinderErrorScreenContent copy$default(FdsFinderErrorScreenContent fdsFinderErrorScreenContent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fdsFinderErrorScreenContent.primaryMessage;
        }
        if ((i & 2) != 0) {
            str2 = fdsFinderErrorScreenContent.secondaryMessage;
        }
        return fdsFinderErrorScreenContent.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecondaryMessage() {
        return this.secondaryMessage;
    }

    @NotNull
    public final FdsFinderErrorScreenContent copy(@NotNull String primaryMessage, @NotNull String secondaryMessage) {
        Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
        Intrinsics.checkNotNullParameter(secondaryMessage, "secondaryMessage");
        return new FdsFinderErrorScreenContent(primaryMessage, secondaryMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FdsFinderErrorScreenContent)) {
            return false;
        }
        FdsFinderErrorScreenContent fdsFinderErrorScreenContent = (FdsFinderErrorScreenContent) other;
        return Intrinsics.areEqual(this.primaryMessage, fdsFinderErrorScreenContent.primaryMessage) && Intrinsics.areEqual(this.secondaryMessage, fdsFinderErrorScreenContent.secondaryMessage);
    }

    @NotNull
    public final String getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final String getSecondaryMessage() {
        return this.secondaryMessage;
    }

    public int hashCode() {
        return (this.primaryMessage.hashCode() * 31) + this.secondaryMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "FdsFinderErrorScreenContent(primaryMessage=" + this.primaryMessage + ", secondaryMessage=" + this.secondaryMessage + ")";
    }
}
