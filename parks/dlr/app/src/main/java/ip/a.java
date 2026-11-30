package ip;

import com.disney.wdpro.friendsservices.utils.Constants;
import hp.AnalyticsImpressionModule;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0016\u0014J+\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lip/a;", "Ljp/a;", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "Lip/a$b;", "params", StringUtils.EMPTY, "f", "(Lip/a$b;)V", "Lip/a$a;", "e", "(Lip/a$a;)V", "Lhp/b;", "analyticsUtils", "Lhp/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final hp.b analyticsUtils;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: ip.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lip/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", StringUtils.EMPTY, "partySize", "Lhp/a;", "impressionModule", "waitTime", "ctaText", "<init>", "(Ljava/lang/String;ILhp/a;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "I", "d", "Lhp/a;", "b", "()Lhp/a;", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackModuleClickActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String ctaText;

        @NotNull
        private final AnalyticsImpressionModule impressionModule;

        @NotNull
        private final String oneSourceId;
        private final int partySize;

        @Nullable
        private final Integer waitTime;

        public TrackModuleClickActionParams(@NotNull String str, int i, @NotNull AnalyticsImpressionModule analyticsImpressionModule, @Nullable Integer num, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(analyticsImpressionModule, "impressionModule");
            this.oneSourceId = str;
            this.partySize = i;
            this.impressionModule = analyticsImpressionModule;
            this.waitTime = num;
            this.ctaText = str2;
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

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getPartySize() {
            return this.partySize;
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
            return Intrinsics.areEqual(this.oneSourceId, trackModuleClickActionParams.oneSourceId) && this.partySize == trackModuleClickActionParams.partySize && Intrinsics.areEqual(this.impressionModule, trackModuleClickActionParams.impressionModule) && Intrinsics.areEqual(this.waitTime, trackModuleClickActionParams.waitTime) && Intrinsics.areEqual(this.ctaText, trackModuleClickActionParams.ctaText);
        }

        public int hashCode() {
            int iHashCode = ((((this.oneSourceId.hashCode() * 31) + Integer.hashCode(this.partySize)) * 31) + this.impressionModule.hashCode()) * 31;
            Integer num = this.waitTime;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.ctaText;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackModuleClickActionParams(oneSourceId=" + this.oneSourceId + ", partySize=" + this.partySize + ", impressionModule=" + this.impressionModule + ", waitTime=" + this.waitTime + ", ctaText=" + this.ctaText + ")";
        }
    }

    /* JADX INFO: renamed from: ip.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lip/a$b;", StringUtils.EMPTY, StringUtils.EMPTY, "partySize", StringUtils.EMPTY, "Lhp/a;", "walkupListSections", "<init>", "(I[Lhp/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "a", "[Lhp/a;", "b", "()[Lhp/a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateParams {
        public static final int $stable = 8;
        private final int partySize;

        @NotNull
        private final AnalyticsImpressionModule[] walkupListSections;

        public TrackStateParams(int i, @NotNull AnalyticsImpressionModule[] analyticsImpressionModuleArr) {
            Intrinsics.checkNotNullParameter(analyticsImpressionModuleArr, "walkupListSections");
            this.partySize = i;
            this.walkupListSections = analyticsImpressionModuleArr;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPartySize() {
            return this.partySize;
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
            return this.partySize == trackStateParams.partySize && Intrinsics.areEqual(this.walkupListSections, trackStateParams.walkupListSections);
        }

        public int hashCode() {
            return (Integer.hashCode(this.partySize) * 31) + Arrays.hashCode(this.walkupListSections);
        }

        @NotNull
        public String toString() {
            return "TrackStateParams(partySize=" + this.partySize + ", walkupListSections=" + Arrays.toString(this.walkupListSections) + ")";
        }
    }

    private final HashMap<String, String> d() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "DineWalkUp")});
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
        mapD.put("search.partysize", String.valueOf(params.getPartySize()));
        mapD.put("onesourceid", params.getOneSourceId());
        mapD.put("store", "DineWalkUp");
        mapD.put("s.list1", strA);
        mapD.put("link.type", str);
        Integer waitTime = params.getWaitTime();
        if (waitTime != null) {
            mapD.put("search.window", String.valueOf(waitTime.intValue()));
        }
        mapD.put("page.detailname", this.analyticsUtils.f(params.getImpressionModule().getRestaurantName()));
        mapD.put("&&products", "DineWalkUp;" + this.analyticsUtils.h(params.getOneSourceId()) + Constants.SEMICOLON_STRING + params.getPartySize() + ";0.00");
        b("ModuleClick", this.analyticsUtils.g(mapD, SetsKt.setOf(new String[]{"link.type", "&&products", "search.date", "s.list1"})));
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
        map.put("search.partysize", String.valueOf(params.getPartySize()));
        map.put("&&products", "DineWalkUp;None;" + params.getPartySize() + ";0.00");
        map.put("store", "DineWalkUp");
        map.put("s.list1", strC);
        c("tools/dining/makeareservation/walkup/list", map);
    }
}
