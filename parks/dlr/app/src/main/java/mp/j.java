package mp;

import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\b \u0012\"\u000f#\f\t\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lmp/j;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lmp/j$c;", "params", StringUtils.EMPTY, "e", "(Lmp/j$c;)V", "Lmp/j$d;", "f", "(Lmp/j$d;)V", "Lmp/j$b;", "d", "(Lmp/j$b;)V", "Lmp/j$f;", "h", "(Lmp/j$f;)V", "Lmp/j$e;", "g", "(Lmp/j$e;)V", "Lmp/j$h;", "j", "(Lmp/j$h;)V", "Lmp/j$g;", "i", "(Lmp/j$g;)V", StringUtils.EMPTY, "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final String tag;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lmp/j$a;", StringUtils.EMPTY, StringUtils.EMPTY, "state", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getState", "()Ljava/lang/String;", "ASAP", "SFL", "UNKNOWN", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        ASAP("tools/mobileorder/list/assoonaspossible"),
        SFL("tools/mobileorder/list/scheduleforlater"),
        UNKNOWN(StringUtils.EMPTY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String state;

        a(String str) {
            this.state = str;
        }

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getState() {
            return this.state;
        }
    }

    /* JADX INFO: renamed from: mp.j$b, reason: from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lmp/j$b;", StringUtils.EMPTY, StringUtils.EMPTY, "expanded", StringUtils.EMPTY, "pageDetailName", "location", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionExpandCollapseSectionParams {
        public static final int $stable = 0;
        private final boolean expanded;

        @NotNull
        private final String location;

        @NotNull
        private final String pageDetailName;

        public TrackActionExpandCollapseSectionParams(boolean z, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "location");
            this.expanded = z;
            this.pageDetailName = str;
            this.location = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getExpanded() {
            return this.expanded;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionExpandCollapseSectionParams)) {
                return false;
            }
            TrackActionExpandCollapseSectionParams trackActionExpandCollapseSectionParams = (TrackActionExpandCollapseSectionParams) other;
            return this.expanded == trackActionExpandCollapseSectionParams.expanded && Intrinsics.areEqual(this.pageDetailName, trackActionExpandCollapseSectionParams.pageDetailName) && Intrinsics.areEqual(this.location, trackActionExpandCollapseSectionParams.location);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.expanded) * 31) + this.pageDetailName.hashCode()) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionExpandCollapseSectionParams(expanded=" + this.expanded + ", pageDetailName=" + this.pageDetailName + ", location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lmp/j$c;", StringUtils.EMPTY, StringUtils.EMPTY, "location", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionExpandMapParams {
        public static final int $stable = 0;

        @NotNull
        private final String location;

        public TrackActionExpandMapParams(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "location");
            this.location = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackActionExpandMapParams) && Intrinsics.areEqual(this.location, ((TrackActionExpandMapParams) other).location);
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionExpandMapParams(location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/j$d;", StringUtils.EMPTY, StringUtils.EMPTY, "linkType", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionFilterClickParams {
        public static final int $stable = 0;

        @NotNull
        private final String linkType;

        @NotNull
        private final String location;

        public TrackActionFilterClickParams(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "linkType");
            Intrinsics.checkNotNullParameter(str2, "location");
            this.linkType = str;
            this.location = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkType() {
            return this.linkType;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionFilterClickParams)) {
                return false;
            }
            TrackActionFilterClickParams trackActionFilterClickParams = (TrackActionFilterClickParams) other;
            return Intrinsics.areEqual(this.linkType, trackActionFilterClickParams.linkType) && Intrinsics.areEqual(this.location, trackActionFilterClickParams.location);
        }

        public int hashCode() {
            return (this.linkType.hashCode() * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionFilterClickParams(linkType=" + this.linkType + ", location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lmp/j$e;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "sList1", "location", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "e", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionMediaGalleryParams {
        public static final int $stable = 0;

        @NotNull
        private final String assetId;

        @NotNull
        private final String location;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        @NotNull
        private final String sList1;

        public TrackActionMediaGalleryParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str3, "sList1");
            Intrinsics.checkNotNullParameter(str4, "location");
            Intrinsics.checkNotNullParameter(str5, "assetId");
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.sList1 = str3;
            this.location = str4;
            this.assetId = str5;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSList1() {
            return this.sList1;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionMediaGalleryParams)) {
                return false;
            }
            TrackActionMediaGalleryParams trackActionMediaGalleryParams = (TrackActionMediaGalleryParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionMediaGalleryParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionMediaGalleryParams.oneSourceId) && Intrinsics.areEqual(this.sList1, trackActionMediaGalleryParams.sList1) && Intrinsics.areEqual(this.location, trackActionMediaGalleryParams.location) && Intrinsics.areEqual(this.assetId, trackActionMediaGalleryParams.assetId);
        }

        public int hashCode() {
            return (((((((this.pageDetailName.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.sList1.hashCode()) * 31) + this.location.hashCode()) * 31) + this.assetId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionMediaGalleryParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", sList1=" + this.sList1 + ", location=" + this.location + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$f, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lmp/j$f;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "linkType", "sList1", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "a", "e", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionModuleClickParams {
        public static final int $stable = 0;

        @NotNull
        private final String linkType;

        @NotNull
        private final String location;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        @NotNull
        private final String sList1;

        public TrackActionModuleClickParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str3, "linkType");
            Intrinsics.checkNotNullParameter(str4, "sList1");
            Intrinsics.checkNotNullParameter(str5, "location");
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.linkType = str3;
            this.sList1 = str4;
            this.location = str5;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkType() {
            return this.linkType;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSList1() {
            return this.sList1;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionModuleClickParams)) {
                return false;
            }
            TrackActionModuleClickParams trackActionModuleClickParams = (TrackActionModuleClickParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionModuleClickParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionModuleClickParams.oneSourceId) && Intrinsics.areEqual(this.linkType, trackActionModuleClickParams.linkType) && Intrinsics.areEqual(this.sList1, trackActionModuleClickParams.sList1) && Intrinsics.areEqual(this.location, trackActionModuleClickParams.location);
        }

        public int hashCode() {
            return (((((((this.pageDetailName.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.linkType.hashCode()) * 31) + this.sList1.hashCode()) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionModuleClickParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", linkType=" + this.linkType + ", sList1=" + this.sList1 + ", location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$g, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lmp/j$g;", StringUtils.EMPTY, StringUtils.EMPTY, "location", "park", "pageDetailName", "oneSourceId", "alertTitle", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "f", "e", "d", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateArrivalWindowErrorParams {
        public static final int $stable = 0;

        @NotNull
        private final String alertMessage;

        @NotNull
        private final String alertTitle;

        @NotNull
        private final String location;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        @NotNull
        private final String park;

        public TrackStateArrivalWindowErrorParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
            Intrinsics.checkNotNullParameter(str, "location");
            Intrinsics.checkNotNullParameter(str2, "park");
            Intrinsics.checkNotNullParameter(str3, "pageDetailName");
            Intrinsics.checkNotNullParameter(str4, "oneSourceId");
            Intrinsics.checkNotNullParameter(str5, "alertTitle");
            Intrinsics.checkNotNullParameter(str6, "alertMessage");
            this.location = str;
            this.park = str2;
            this.pageDetailName = str3;
            this.oneSourceId = str4;
            this.alertTitle = str5;
            this.alertMessage = str6;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateArrivalWindowErrorParams)) {
                return false;
            }
            TrackStateArrivalWindowErrorParams trackStateArrivalWindowErrorParams = (TrackStateArrivalWindowErrorParams) other;
            return Intrinsics.areEqual(this.location, trackStateArrivalWindowErrorParams.location) && Intrinsics.areEqual(this.park, trackStateArrivalWindowErrorParams.park) && Intrinsics.areEqual(this.pageDetailName, trackStateArrivalWindowErrorParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackStateArrivalWindowErrorParams.oneSourceId) && Intrinsics.areEqual(this.alertTitle, trackStateArrivalWindowErrorParams.alertTitle) && Intrinsics.areEqual(this.alertMessage, trackStateArrivalWindowErrorParams.alertMessage);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        public int hashCode() {
            return (((((((((this.location.hashCode() * 31) + this.park.hashCode()) * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.alertTitle.hashCode()) * 31) + this.alertMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackStateArrivalWindowErrorParams(location=" + this.location + ", park=" + this.park + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ")";
        }
    }

    /* JADX INFO: renamed from: mp.j$h, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lmp/j$h;", StringUtils.EMPTY, "Lmp/j$a;", "state", StringUtils.EMPTY, StringUtils.EMPTY, "sList2", "affiliations", "location", "<init>", "(Lmp/j$a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lmp/j$a;", "d", "()Lmp/j$a;", "Ljava/util/List;", "c", "()Ljava/util/List;", "a", "Ljava/lang/String;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateAsapOrSflParams {
        public static final int $stable = 8;

        @NotNull
        private final List<String> affiliations;

        @NotNull
        private final String location;

        @NotNull
        private final List<String> sList2;

        @NotNull
        private final a state;

        public TrackStateAsapOrSflParams(@NotNull a aVar, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(list, "sList2");
            Intrinsics.checkNotNullParameter(list2, "affiliations");
            Intrinsics.checkNotNullParameter(str, "location");
            this.state = aVar;
            this.sList2 = list;
            this.affiliations = list2;
            this.location = str;
        }

        @NotNull
        public final List<String> a() {
            return this.affiliations;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        public final List<String> c() {
            return this.sList2;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final a getState() {
            return this.state;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateAsapOrSflParams)) {
                return false;
            }
            TrackStateAsapOrSflParams trackStateAsapOrSflParams = (TrackStateAsapOrSflParams) other;
            return this.state == trackStateAsapOrSflParams.state && Intrinsics.areEqual(this.sList2, trackStateAsapOrSflParams.sList2) && Intrinsics.areEqual(this.affiliations, trackStateAsapOrSflParams.affiliations) && Intrinsics.areEqual(this.location, trackStateAsapOrSflParams.location);
        }

        public int hashCode() {
            return (((((this.state.hashCode() * 31) + this.sList2.hashCode()) * 31) + this.affiliations.hashCode()) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackStateAsapOrSflParams(state=" + this.state + ", sList2=" + this.sList2 + ", affiliations=" + this.affiliations + ", location=" + this.location + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public j(@NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String simpleName = Reflection.getOrCreateKotlinClass(j.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void d(@NotNull TrackActionExpandCollapseSectionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Pair pair = params.getExpanded() ? new Pair("ExpandLocation", "Expand") : new Pair("CollapseLocation", "Collapse");
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("link.type", str2);
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b(str, map);
    }

    public final void e(@NotNull TrackActionExpandMapParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("link.type", "Map Click");
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b("ExpandMap", map);
    }

    public final void f(@NotNull TrackActionFilterClickParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("link.type", params.getLinkType());
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b("FilterClick", map);
    }

    public final void g(@NotNull TrackActionMediaGalleryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        map.put("link.type", "MediaGallery");
        map.put("s.list1", params.getSList1());
        map.put("location", params.getLocation());
        map.put("assetid", params.getAssetId());
        Unit unit = Unit.INSTANCE;
        b("MediaGallery", map);
    }

    public final void h(@NotNull TrackActionModuleClickParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        map.put("link.type", params.getLinkType());
        map.put("s.list1", params.getSList1());
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b("ModuleClick", map);
    }

    public final void i(@NotNull TrackStateArrivalWindowErrorParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("location", params.getLocation());
        map.put("park", params.getPark());
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        map.put("alert.title", params.getAlertTitle());
        map.put("alert.message", params.getAlertMessage());
        Unit unit = Unit.INSTANCE;
        c("tools/mobileorder/selectanarrivalwindowerror", map);
    }

    public final void j(@NotNull TrackStateAsapOrSflParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String state = params.getState().getState();
        HashMap map = new HashMap();
        map.put("search.results", String.valueOf(params.c().size()));
        map.put("s.list2", CollectionsKt.joinToString$default(params.c(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        map.put("affiliations", CollectionsKt.joinToString$default(params.a(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        c(state, map);
    }
}
