package ip;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.friendsservices.utils.Constants;
import hp.AnalyticsImpressionModule;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lip/b;", "Ljp/a;", "Lhp/b;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lhp/b;Lcom/disney/wdpro/analytics/k;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "Lip/b$b;", "params", StringUtils.EMPTY, "f", "(Lip/b$b;)V", "Lip/b$a;", "e", "(Lip/b$a;)V", "Lhp/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final hp.b analyticsUtils;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: ip.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lip/b$a;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", "Lhp/a;", "impressionModule", StringUtils.EMPTY, "waitTime", "ctaText", "sAffiliations", "<init>", "(Ljava/lang/String;Lhp/a;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lhp/a;", "b", "()Lhp/a;", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "a", "d", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackModuleClickActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String ctaText;

        @NotNull
        private final AnalyticsImpressionModule impressionModule;

        @NotNull
        private final String oneSourceId;

        @Nullable
        private final String sAffiliations;

        @Nullable
        private final Integer waitTime;

        public TrackModuleClickActionParams(@NotNull String str, @NotNull AnalyticsImpressionModule analyticsImpressionModule, @Nullable Integer num, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(analyticsImpressionModule, "impressionModule");
            this.oneSourceId = str;
            this.impressionModule = analyticsImpressionModule;
            this.waitTime = num;
            this.ctaText = str2;
            this.sAffiliations = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AnalyticsImpressionModule getImpressionModule() {
            return this.impressionModule;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSAffiliations() {
            return this.sAffiliations;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getWaitTime() {
            return this.waitTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackModuleClickActionParams)) {
                return false;
            }
            TrackModuleClickActionParams trackModuleClickActionParams = (TrackModuleClickActionParams) other;
            return Intrinsics.areEqual(this.oneSourceId, trackModuleClickActionParams.oneSourceId) && Intrinsics.areEqual(this.impressionModule, trackModuleClickActionParams.impressionModule) && Intrinsics.areEqual(this.waitTime, trackModuleClickActionParams.waitTime) && Intrinsics.areEqual(this.ctaText, trackModuleClickActionParams.ctaText) && Intrinsics.areEqual(this.sAffiliations, trackModuleClickActionParams.sAffiliations);
        }

        public int hashCode() {
            int iHashCode = ((this.oneSourceId.hashCode() * 31) + this.impressionModule.hashCode()) * 31;
            Integer num = this.waitTime;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.ctaText;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.sAffiliations;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackModuleClickActionParams(oneSourceId=" + this.oneSourceId + ", impressionModule=" + this.impressionModule + ", waitTime=" + this.waitTime + ", ctaText=" + this.ctaText + ", sAffiliations=" + this.sAffiliations + ")";
        }
    }

    /* JADX INFO: renamed from: ip.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lip/b$b;", StringUtils.EMPTY, StringUtils.EMPTY, "Lhp/a;", "walkupListSections", StringUtils.EMPTY, "sAffiliations", "<init>", "([Lhp/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "[Lhp/a;", "b", "()[Lhp/a;", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateParams {
        public static final int $stable = 8;

        @Nullable
        private final String sAffiliations;

        @NotNull
        private final AnalyticsImpressionModule[] walkupListSections;

        public TrackStateParams(@NotNull AnalyticsImpressionModule[] analyticsImpressionModuleArr, @Nullable String str) {
            Intrinsics.checkNotNullParameter(analyticsImpressionModuleArr, "walkupListSections");
            this.walkupListSections = analyticsImpressionModuleArr;
            this.sAffiliations = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSAffiliations() {
            return this.sAffiliations;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AnalyticsImpressionModule[] getWalkupListSections() {
            return this.walkupListSections;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateParams)) {
                return false;
            }
            TrackStateParams trackStateParams = (TrackStateParams) other;
            return Intrinsics.areEqual(this.walkupListSections, trackStateParams.walkupListSections) && Intrinsics.areEqual(this.sAffiliations, trackStateParams.sAffiliations);
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.walkupListSections) * 31;
            String str = this.sAffiliations;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TrackStateParams(walkupListSections=" + Arrays.toString(this.walkupListSections) + ", sAffiliations=" + this.sAffiliations + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public b(@NotNull hp.b bVar, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsUtils = bVar;
        String simpleName = Reflection.getOrCreateKotlinClass(b.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> d() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "LOBWalkup")});
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void e(@NotNull TrackModuleClickActionParams params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        hp.b bVar = this.analyticsUtils;
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        String strB = bVar.b(jp.b.a(time));
        String strA = this.analyticsUtils.a(0, params.getImpressionModule());
        String ctaText = params.getCtaText();
        if (ctaText != null) {
            str = "PrimaryButton:" + this.analyticsUtils.f(ctaText);
        } else {
            str = "Content:";
        }
        HashMap<String, String> mapD = d();
        mapD.put("search.date", strB);
        mapD.put("search.time", "Now");
        mapD.put("onesourceid", params.getOneSourceId());
        mapD.put("store", "DineWalkUp");
        mapD.put("s.list1", strA);
        mapD.put("link.type", str);
        mapD.put("page.detailname", this.analyticsUtils.f(params.getImpressionModule().getRestaurantName()));
        mapD.put("&&products", "DineWalkUp;" + this.analyticsUtils.h(params.getOneSourceId()) + ";4;0.00");
        Integer waitTime = params.getWaitTime();
        if (waitTime != null) {
            mapD.put("search.window", String.valueOf(waitTime.intValue()));
        }
        String sAffiliations = params.getSAffiliations();
        if (sAffiliations != null) {
            mapD.put("affiliations", sAffiliations);
        }
        b("ModuleClick", this.analyticsUtils.g(mapD, SetsKt.setOf(new String[]{"link.type", "&&products", "search.date", "s.list1", "affiliations"})));
    }

    public final void f(@NotNull TrackStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = this.analyticsUtils.c(params.getWalkupListSections());
        hp.b bVar = this.analyticsUtils;
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        String strB = bVar.b(jp.b.a(time));
        HashMap map = new HashMap();
        map.put("dinenew.search", "1");
        map.put("search.date", strB);
        map.put("search.results", String.valueOf(params.getWalkupListSections().length));
        map.put("search.time", "Now");
        map.put("search.window", Constants.START_ITEM_VALUE);
        map.put("search.partysize", "4");
        map.put("&&products", "DineWalkUp;None;4;0.00");
        map.put("store", "DineWalkUp");
        map.put("s.list1", strC);
        String sAffiliations = params.getSAffiliations();
        if (sAffiliations != null) {
            map.put("affiliations", sAffiliations);
        }
        c("tools/dining/walkup/list", map);
    }
}
