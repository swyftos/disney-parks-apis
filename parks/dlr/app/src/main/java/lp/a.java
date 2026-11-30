package lp;

import com.disney.wdpro.analytics.k;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Llp/a;", "Ljp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Lcom/disney/wdpro/analytics/k;)V", "Llp/a$b;", "params", StringUtils.EMPTY, "e", "(Llp/a$b;)V", "Llp/a$a;", "d", "(Llp/a$a;)V", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", StringUtils.EMPTY, "a", "()Ljava/lang/String;", "tag", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b analyticsUtils;

    /* JADX INFO: renamed from: lp.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Llp/a$a;", StringUtils.EMPTY, "Llp/c;", "screenTriggered", StringUtils.EMPTY, "isSwipeAction", "allItemAreUnavailable", StringUtils.EMPTY, "restaurant", "oneSourceId", StringUtils.EMPTY, "numberOfUnavailableItems", "<init>", "(Llp/c;ZZLjava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Llp/c;", "e", "()Llp/c;", "Z", "f", "()Z", "a", "Ljava/lang/String;", "d", "c", "I", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackUnavailableItemsAction {
        public static final int $stable = 0;
        private final boolean allItemAreUnavailable;
        private final boolean isSwipeAction;
        private final int numberOfUnavailableItems;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String restaurant;

        @NotNull
        private final lp.c screenTriggered;

        public TrackUnavailableItemsAction(@NotNull lp.c cVar, boolean z, boolean z2, @NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(cVar, "screenTriggered");
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            this.screenTriggered = cVar;
            this.isSwipeAction = z;
            this.allItemAreUnavailable = z2;
            this.restaurant = str;
            this.oneSourceId = str2;
            this.numberOfUnavailableItems = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAllItemAreUnavailable() {
            return this.allItemAreUnavailable;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNumberOfUnavailableItems() {
            return this.numberOfUnavailableItems;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final lp.c getScreenTriggered() {
            return this.screenTriggered;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackUnavailableItemsAction)) {
                return false;
            }
            TrackUnavailableItemsAction trackUnavailableItemsAction = (TrackUnavailableItemsAction) other;
            return this.screenTriggered == trackUnavailableItemsAction.screenTriggered && this.isSwipeAction == trackUnavailableItemsAction.isSwipeAction && this.allItemAreUnavailable == trackUnavailableItemsAction.allItemAreUnavailable && Intrinsics.areEqual(this.restaurant, trackUnavailableItemsAction.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackUnavailableItemsAction.oneSourceId) && this.numberOfUnavailableItems == trackUnavailableItemsAction.numberOfUnavailableItems;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSwipeAction() {
            return this.isSwipeAction;
        }

        public int hashCode() {
            return (((((((((this.screenTriggered.hashCode() * 31) + Boolean.hashCode(this.isSwipeAction)) * 31) + Boolean.hashCode(this.allItemAreUnavailable)) * 31) + this.restaurant.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + Integer.hashCode(this.numberOfUnavailableItems);
        }

        @NotNull
        public String toString() {
            return "TrackUnavailableItemsAction(screenTriggered=" + this.screenTriggered + ", isSwipeAction=" + this.isSwipeAction + ", allItemAreUnavailable=" + this.allItemAreUnavailable + ", restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", numberOfUnavailableItems=" + this.numberOfUnavailableItems + ")";
        }
    }

    /* JADX INFO: renamed from: lp.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b!\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\"\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b#\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Llp/a$b;", StringUtils.EMPTY, "Llp/c;", "screenTriggered", StringUtils.EMPTY, "allItemAreUnavailable", StringUtils.EMPTY, "location", "park", "pageDetailName", "oneSourceId", "alertTitle", "alertMessage", StringUtils.EMPTY, "numberOfUnavailableItems", "<init>", "(Llp/c;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Llp/c;", "i", "()Llp/c;", "Z", "c", "()Z", "Ljava/lang/String;", "d", "h", "g", "f", "b", "a", "I", "e", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackUnavailableItemsStateParams {
        public static final int $stable = 0;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertTitle;
        private final boolean allItemAreUnavailable;

        @Nullable
        private final String location;
        private final int numberOfUnavailableItems;

        @Nullable
        private final String oneSourceId;

        @Nullable
        private final String pageDetailName;

        @Nullable
        private final String park;

        @NotNull
        private final lp.c screenTriggered;

        public TrackUnavailableItemsStateParams(@NotNull lp.c cVar, boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i) {
            Intrinsics.checkNotNullParameter(cVar, "screenTriggered");
            this.screenTriggered = cVar;
            this.allItemAreUnavailable = z;
            this.location = str;
            this.park = str2;
            this.pageDetailName = str3;
            this.oneSourceId = str4;
            this.alertTitle = str5;
            this.alertMessage = str6;
            this.numberOfUnavailableItems = i;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getAllItemAreUnavailable() {
            return this.allItemAreUnavailable;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getNumberOfUnavailableItems() {
            return this.numberOfUnavailableItems;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackUnavailableItemsStateParams)) {
                return false;
            }
            TrackUnavailableItemsStateParams trackUnavailableItemsStateParams = (TrackUnavailableItemsStateParams) other;
            return this.screenTriggered == trackUnavailableItemsStateParams.screenTriggered && this.allItemAreUnavailable == trackUnavailableItemsStateParams.allItemAreUnavailable && Intrinsics.areEqual(this.location, trackUnavailableItemsStateParams.location) && Intrinsics.areEqual(this.park, trackUnavailableItemsStateParams.park) && Intrinsics.areEqual(this.pageDetailName, trackUnavailableItemsStateParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackUnavailableItemsStateParams.oneSourceId) && Intrinsics.areEqual(this.alertTitle, trackUnavailableItemsStateParams.alertTitle) && Intrinsics.areEqual(this.alertMessage, trackUnavailableItemsStateParams.alertMessage) && this.numberOfUnavailableItems == trackUnavailableItemsStateParams.numberOfUnavailableItems;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        public int hashCode() {
            int iHashCode = ((this.screenTriggered.hashCode() * 31) + Boolean.hashCode(this.allItemAreUnavailable)) * 31;
            String str = this.location;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.park;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.pageDetailName;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.oneSourceId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.alertTitle;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.alertMessage;
            return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.numberOfUnavailableItems);
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final lp.c getScreenTriggered() {
            return this.screenTriggered;
        }

        @NotNull
        public String toString() {
            return "TrackUnavailableItemsStateParams(screenTriggered=" + this.screenTriggered + ", allItemAreUnavailable=" + this.allItemAreUnavailable + ", location=" + this.location + ", park=" + this.park + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ", numberOfUnavailableItems=" + this.numberOfUnavailableItems + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[lp.c.values().length];
            try {
                iArr[lp.c.CART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lp.c.CONFIRMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsUtils = bVar;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public String getTag() {
        String simpleName = Reflection.getOrCreateKotlinClass(a.class).getSimpleName();
        return simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    public final void d(@NotNull TrackUnavailableItemsAction params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = params.getIsSwipeAction() ? "Swipe" : "Confirm";
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", jp.b.b(params.getScreenTriggered())), TuplesKt.to("page.detailname", params.getRestaurant()), TuplesKt.to("onesourceid", params.getOneSourceId()), TuplesKt.to("search.availability", String.valueOf(params.getNumberOfUnavailableItems()))});
        if (params.getAllItemAreUnavailable()) {
            str = "AllItemsUnavailable" + str2;
        } else {
            str = "UnavailableItems" + str2;
        }
        b(str, com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.u(this.analyticsUtils, mapHashMapOf, null, 2, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e(@NotNull TrackUnavailableItemsStateParams params) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("entity.type", "Dining");
        String location = params.getLocation();
        String str2 = StringUtils.EMPTY;
        if (location == null) {
            location = StringUtils.EMPTY;
        }
        map.put("location", location);
        String park = params.getPark();
        if (park == null) {
            park = StringUtils.EMPTY;
        }
        map.put("park", park);
        String pageDetailName = params.getPageDetailName();
        if (pageDetailName == null) {
            pageDetailName = StringUtils.EMPTY;
        }
        map.put("page.detailname", pageDetailName);
        String oneSourceId = params.getOneSourceId();
        if (oneSourceId == null) {
            oneSourceId = StringUtils.EMPTY;
        }
        map.put("onesourceid", oneSourceId);
        String alertTitle = params.getAlertTitle();
        if (alertTitle == null) {
            alertTitle = StringUtils.EMPTY;
        }
        map.put("alert.title", alertTitle);
        String alertMessage = params.getAlertMessage();
        if (alertMessage != null) {
            str2 = alertMessage;
        }
        map.put("alert.message", str2);
        map.put("search.availability", String.valueOf(params.getNumberOfUnavailableItems()));
        int i = c.$EnumSwitchMapping$0[params.getScreenTriggered().ordinal()];
        if (i == 1) {
            str = params.getAllItemAreUnavailable() ? "tools/mobileorder/cart/allitemsunavailableerror" : "tools/mobileorder/cart/unavailableitemserror";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = params.getAllItemAreUnavailable() ? "tools/mobileorder/reviewandpurchase/allitemsunavailableerror" : "tools/mobileorder/reviewandpurchase/unavailableitemserror";
        }
        c(str, map);
    }
}
