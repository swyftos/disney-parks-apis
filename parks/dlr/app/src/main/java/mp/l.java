package mp;

import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lmp/l;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lmp/l$c;", "params", StringUtils.EMPTY, "f", "(Lmp/l$c;)V", "Lmp/l$b;", "e", "(Lmp/l$b;)V", "Lmp/l$a;", "d", "(Lmp/l$a;)V", StringUtils.EMPTY, "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: mp.l$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/l$a;", StringUtils.EMPTY, StringUtils.EMPTY, "linkType", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: mp.l$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lmp/l$b;", StringUtils.EMPTY, StringUtils.EMPTY, "location", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionShowListParams {
        public static final int $stable = 0;

        @NotNull
        private final String location;

        public TrackActionShowListParams(@NotNull String str) {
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
            return (other instanceof TrackActionShowListParams) && Intrinsics.areEqual(this.location, ((TrackActionShowListParams) other).location);
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionShowListParams(location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: mp.l$c, reason: from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lmp/l$c;", StringUtils.EMPTY, StringUtils.EMPTY, "expanded", StringUtils.EMPTY, "location", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "Ljava/lang/String;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionViewHideFilters {
        public static final int $stable = 0;
        private final boolean expanded;

        @NotNull
        private final String location;

        public TrackActionViewHideFilters(boolean z, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "location");
            this.expanded = z;
            this.location = str;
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

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionViewHideFilters)) {
                return false;
            }
            TrackActionViewHideFilters trackActionViewHideFilters = (TrackActionViewHideFilters) other;
            return this.expanded == trackActionViewHideFilters.expanded && Intrinsics.areEqual(this.location, trackActionViewHideFilters.location);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.expanded) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionViewHideFilters(expanded=" + this.expanded + ", location=" + this.location + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public l(@NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String simpleName = Reflection.getOrCreateKotlinClass(l.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void d(@NotNull TrackActionFilterClickParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "Finder");
        map.put("link.type", params.getLinkType());
        map.put("view.type", "Map");
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b("FilterClick", map);
    }

    public final void e(@NotNull TrackActionShowListParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", "Finder");
        map.put("link.type", "ShowList");
        map.put("view.type", "Map");
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b("ShowList", map);
    }

    public final void f(@NotNull TrackActionViewHideFilters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Pair pair = params.getExpanded() ? new Pair("ViewFilter", "View Filter") : new Pair("HideFilter", "Hide Filter");
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        HashMap map = new HashMap();
        map.put("link.category", "Finder");
        map.put("link.type", str2);
        map.put("view.type", "Map");
        map.put("location", params.getLocation());
        Unit unit = Unit.INSTANCE;
        b(str, map);
    }
}
