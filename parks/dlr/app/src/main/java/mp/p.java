package mp;

import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\f\u0017\u0019\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lmp/p;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lmp/p$d;", "params", StringUtils.EMPTY, "g", "(Lmp/p$d;)V", "Lmp/p$a;", "d", "(Lmp/p$a;)V", "Lmp/p$b;", "e", "(Lmp/p$b;)V", "Lmp/p$c;", "f", "(Lmp/p$c;)V", StringUtils.EMPTY, "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: mp.p$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lmp/p$a;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "assetId", StringUtils.EMPTY, "currentChapter", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "I", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionBackToListPageParams {
        public static final int $stable = 0;

        @NotNull
        private final String assetId;
        private final int currentChapter;

        @NotNull
        private final String pageDetailName;

        public TrackActionBackToListPageParams(@NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "assetId");
            this.pageDetailName = str;
            this.assetId = str2;
            this.currentChapter = i;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCurrentChapter() {
            return this.currentChapter;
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
            if (!(other instanceof TrackActionBackToListPageParams)) {
                return false;
            }
            TrackActionBackToListPageParams trackActionBackToListPageParams = (TrackActionBackToListPageParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionBackToListPageParams.pageDetailName) && Intrinsics.areEqual(this.assetId, trackActionBackToListPageParams.assetId) && this.currentChapter == trackActionBackToListPageParams.currentChapter;
        }

        public int hashCode() {
            return (((this.pageDetailName.hashCode() * 31) + this.assetId.hashCode()) * 31) + Integer.hashCode(this.currentChapter);
        }

        @NotNull
        public String toString() {
            return "TrackActionBackToListPageParams(pageDetailName=" + this.pageDetailName + ", assetId=" + this.assetId + ", currentChapter=" + this.currentChapter + ")";
        }
    }

    /* JADX INFO: renamed from: mp.p$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lmp/p$b;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "assetId", StringUtils.EMPTY, "currentChapter", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "I", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionNextStoryParams {
        public static final int $stable = 0;

        @NotNull
        private final String assetId;
        private final int currentChapter;

        @NotNull
        private final String pageDetailName;

        public TrackActionNextStoryParams(@NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "assetId");
            this.pageDetailName = str;
            this.assetId = str2;
            this.currentChapter = i;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCurrentChapter() {
            return this.currentChapter;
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
            if (!(other instanceof TrackActionNextStoryParams)) {
                return false;
            }
            TrackActionNextStoryParams trackActionNextStoryParams = (TrackActionNextStoryParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionNextStoryParams.pageDetailName) && Intrinsics.areEqual(this.assetId, trackActionNextStoryParams.assetId) && this.currentChapter == trackActionNextStoryParams.currentChapter;
        }

        public int hashCode() {
            return (((this.pageDetailName.hashCode() * 31) + this.assetId.hashCode()) * 31) + Integer.hashCode(this.currentChapter);
        }

        @NotNull
        public String toString() {
            return "TrackActionNextStoryParams(pageDetailName=" + this.pageDetailName + ", assetId=" + this.assetId + ", currentChapter=" + this.currentChapter + ")";
        }
    }

    /* JADX INFO: renamed from: mp.p$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lmp/p$c;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "assetId", StringUtils.EMPTY, "currentChapter", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "I", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionPreviousStoryParams {
        public static final int $stable = 0;

        @NotNull
        private final String assetId;
        private final int currentChapter;

        @NotNull
        private final String pageDetailName;

        public TrackActionPreviousStoryParams(@NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "assetId");
            this.pageDetailName = str;
            this.assetId = str2;
            this.currentChapter = i;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCurrentChapter() {
            return this.currentChapter;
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
            if (!(other instanceof TrackActionPreviousStoryParams)) {
                return false;
            }
            TrackActionPreviousStoryParams trackActionPreviousStoryParams = (TrackActionPreviousStoryParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionPreviousStoryParams.pageDetailName) && Intrinsics.areEqual(this.assetId, trackActionPreviousStoryParams.assetId) && this.currentChapter == trackActionPreviousStoryParams.currentChapter;
        }

        public int hashCode() {
            return (((this.pageDetailName.hashCode() * 31) + this.assetId.hashCode()) * 31) + Integer.hashCode(this.currentChapter);
        }

        @NotNull
        public String toString() {
            return "TrackActionPreviousStoryParams(pageDetailName=" + this.pageDetailName + ", assetId=" + this.assetId + ", currentChapter=" + this.currentChapter + ")";
        }
    }

    /* JADX INFO: renamed from: mp.p$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lmp/p$d;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "location", "park", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "d", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateMediaStoryParams {
        public static final int $stable = 0;

        @NotNull
        private final String location;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        @NotNull
        private final String park;

        public TrackStateMediaStoryParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "location");
            Intrinsics.checkNotNullParameter(str3, "park");
            Intrinsics.checkNotNullParameter(str4, "oneSourceId");
            this.pageDetailName = str;
            this.location = str2;
            this.park = str3;
            this.oneSourceId = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateMediaStoryParams)) {
                return false;
            }
            TrackStateMediaStoryParams trackStateMediaStoryParams = (TrackStateMediaStoryParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackStateMediaStoryParams.pageDetailName) && Intrinsics.areEqual(this.location, trackStateMediaStoryParams.location) && Intrinsics.areEqual(this.park, trackStateMediaStoryParams.park) && Intrinsics.areEqual(this.oneSourceId, trackStateMediaStoryParams.oneSourceId);
        }

        public int hashCode() {
            return (((((this.pageDetailName.hashCode() * 31) + this.location.hashCode()) * 31) + this.park.hashCode()) * 31) + this.oneSourceId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackStateMediaStoryParams(pageDetailName=" + this.pageDetailName + ", location=" + this.location + ", park=" + this.park + ", oneSourceId=" + this.oneSourceId + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public p(@NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String simpleName = Reflection.getOrCreateKotlinClass(p.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void d(@NotNull TrackActionBackToListPageParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("assetid", params.getAssetId());
        map.put("CurrentChapter", String.valueOf(params.getCurrentChapter()));
        Unit unit = Unit.INSTANCE;
        b("BackToListPage", map);
    }

    public final void e(@NotNull TrackActionNextStoryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("assetid", params.getAssetId());
        map.put("CurrentChapter", String.valueOf(params.getCurrentChapter()));
        Unit unit = Unit.INSTANCE;
        b("NextStory", map);
    }

    public final void f(@NotNull TrackActionPreviousStoryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "MobileOrder");
        map.put("page.detailname", params.getPageDetailName());
        map.put("assetid", params.getAssetId());
        map.put("CurrentChapter", String.valueOf(params.getCurrentChapter()));
        Unit unit = Unit.INSTANCE;
        b("PreviousStory", map);
    }

    public final void g(@NotNull TrackStateMediaStoryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("page.detailname", params.getPageDetailName());
        map.put("location", params.getLocation());
        map.put("park", params.getPark());
        map.put("onesourceid", params.getOneSourceId());
        Unit unit = Unit.INSTANCE;
        c("tools/mobileorder/mediagallery", map);
    }
}
