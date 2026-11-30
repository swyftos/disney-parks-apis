package mp;

import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0004%&\u000b#B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lmp/t;", "Ljp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Lcom/disney/wdpro/analytics/k;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "Lmp/t$a;", "action", StringUtils.EMPTY, "e", "(Lmp/t$a;)V", "Lmp/t$b;", "params", "f", "(Lmp/t$b;)V", "Lmp/t$c;", "g", "(Lmp/t$c;)V", "h", "()V", "Lmp/t$d;", "i", "(Lmp/t$d;)V", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "getAnalyticsUtils", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b analyticsUtils;

    @NotNull
    private final String tag;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lmp/t$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "EnableNotifications", "HowDoIPickUpMyOrder", "PrepareMyOrder", "ChangeArrivalWindow", "MobileOrder_PullDownRefresh", "CancelOrder", "PrepareOrder", "ExpandOrderSummary", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum a {
        EnableNotifications,
        HowDoIPickUpMyOrder,
        PrepareMyOrder,
        ChangeArrivalWindow,
        MobileOrder_PullDownRefresh,
        CancelOrder,
        PrepareOrder,
        ExpandOrderSummary;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: mp.t$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/t$b;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", "pageDetailName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackEnableNotificationsActionParams {
        public static final int $stable = 0;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        public TrackEnableNotificationsActionParams(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(str2, "pageDetailName");
            this.oneSourceId = str;
            this.pageDetailName = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackEnableNotificationsActionParams)) {
                return false;
            }
            TrackEnableNotificationsActionParams trackEnableNotificationsActionParams = (TrackEnableNotificationsActionParams) other;
            return Intrinsics.areEqual(this.oneSourceId, trackEnableNotificationsActionParams.oneSourceId) && Intrinsics.areEqual(this.pageDetailName, trackEnableNotificationsActionParams.pageDetailName);
        }

        public int hashCode() {
            return (this.oneSourceId.hashCode() * 31) + this.pageDetailName.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackEnableNotificationsActionParams(oneSourceId=" + this.oneSourceId + ", pageDetailName=" + this.pageDetailName + ")";
        }
    }

    /* JADX INFO: renamed from: mp.t$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lmp/t$c;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackPrepareMyOrderActionParams {
        public static final int $stable = 0;

        @Nullable
        private final String pageDetailName;

        public TrackPrepareMyOrderActionParams(@Nullable String str) {
            this.pageDetailName = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackPrepareMyOrderActionParams) && Intrinsics.areEqual(this.pageDetailName, ((TrackPrepareMyOrderActionParams) other).pageDetailName);
        }

        public int hashCode() {
            String str = this.pageDetailName;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackPrepareMyOrderActionParams(pageDetailName=" + this.pageDetailName + ")";
        }
    }

    /* JADX INFO: renamed from: mp.t$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lmp/t$d;", StringUtils.EMPTY, StringUtils.EMPTY, "promoCode", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackViewOfferDetailsActionParams {
        public static final int $stable = 0;

        @NotNull
        private final String promoCode;

        public TrackViewOfferDetailsActionParams(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "promoCode");
            this.promoCode = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPromoCode() {
            return this.promoCode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackViewOfferDetailsActionParams) && Intrinsics.areEqual(this.promoCode, ((TrackViewOfferDetailsActionParams) other).promoCode);
        }

        public int hashCode() {
            return this.promoCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackViewOfferDetailsActionParams(promoCode=" + this.promoCode + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public t(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsUtils = bVar;
        String simpleName = Reflection.getOrCreateKotlinClass(t.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> d() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPOrderDetail")});
    }

    private final void e(a action) {
        b(action.name(), d());
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void f(@NotNull TrackEnableNotificationsActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapD = d();
        mapD.put("onesourceid", params.getOneSourceId());
        mapD.put("page.detailname", params.getPageDetailName());
        b("EnableNotifications", this.analyticsUtils.t(mapD, SetsKt.setOf(new String[]{"onesourceid", "page.detailname"})));
    }

    public final void g(@NotNull TrackPrepareMyOrderActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapD = d();
        String pageDetailName = params.getPageDetailName();
        if (pageDetailName != null) {
            mapD.put("page.detailname", pageDetailName);
        }
        b("PrepareMyOrder", mapD);
    }

    public final void h() {
        e(a.MobileOrder_PullDownRefresh);
    }

    public final void i(@NotNull TrackViewOfferDetailsActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapD = d();
        mapD.put("discount.code", params.getPromoCode());
        b("ViewOfferDetails", this.analyticsUtils.t(mapD, SetsKt.setOf("discount.code")));
    }
}
