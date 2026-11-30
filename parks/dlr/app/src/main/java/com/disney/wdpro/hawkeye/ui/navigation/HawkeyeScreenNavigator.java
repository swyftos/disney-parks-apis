package com.disney.wdpro.hawkeye.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics.HawkeyeMediaTypeMenuAnalyticsData;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pu.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0005\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;)V", "NavigationModifier", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HawkeyeScreenNavigator {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "", "<init>", "()V", "b", "d", "e", "f", "a", "c", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$a;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$b;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$c;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$d;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$e;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator$a$b, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$b;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "", "swid", "selectedMbpVid", "", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mbpList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DLRMbpDetailsScreenDestination extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<HawkeyeProduct> mbpList;

            @NotNull
            private final String selectedMbpVid;

            @NotNull
            private final String swid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DLRMbpDetailsScreenDestination(@NotNull String str, @NotNull String str2, @NotNull List<HawkeyeProduct> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "swid");
                Intrinsics.checkNotNullParameter(str2, "selectedMbpVid");
                Intrinsics.checkNotNullParameter(list, "mbpList");
                this.swid = str;
                this.selectedMbpVid = str2;
                this.mbpList = list;
            }

            @NotNull
            public final List<HawkeyeProduct> a() {
                return this.mbpList;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getSelectedMbpVid() {
                return this.selectedMbpVid;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getSwid() {
                return this.swid;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DLRMbpDetailsScreenDestination)) {
                    return false;
                }
                DLRMbpDetailsScreenDestination dLRMbpDetailsScreenDestination = (DLRMbpDetailsScreenDestination) other;
                return Intrinsics.areEqual(this.swid, dLRMbpDetailsScreenDestination.swid) && Intrinsics.areEqual(this.selectedMbpVid, dLRMbpDetailsScreenDestination.selectedMbpVid) && Intrinsics.areEqual(this.mbpList, dLRMbpDetailsScreenDestination.mbpList);
            }

            public int hashCode() {
                return (((this.swid.hashCode() * 31) + this.selectedMbpVid.hashCode()) * 31) + this.mbpList.hashCode();
            }

            @NotNull
            public String toString() {
                return "DLRMbpDetailsScreenDestination(swid=" + this.swid + ", selectedMbpVid=" + this.selectedMbpVid + ", mbpList=" + this.mbpList + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$c;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator$a$e, reason: from toString */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$e;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "selectedGuest", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "analyticsData", "Lkotlin/Function1;", "Lpu/b;", "", "onMediaTypeSelectedAction", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "Lkotlin/jvm/functions/Function1;", "getOnMediaTypeSelectedAction", "()Lkotlin/jvm/functions/Function1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MediaTypeMenuDestination extends a {
            public static final int $stable = 8;

            @NotNull
            private final HawkeyeMediaTypeMenuAnalyticsData analyticsData;

            @NotNull
            private final Function1<b, Unit> onMediaTypeSelectedAction;

            @NotNull
            private final HawkeyeHubGuest selectedGuest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MediaTypeMenuDestination(@NotNull HawkeyeHubGuest hawkeyeHubGuest, @NotNull HawkeyeMediaTypeMenuAnalyticsData hawkeyeMediaTypeMenuAnalyticsData, @NotNull Function1<? super b, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(hawkeyeHubGuest, "selectedGuest");
                Intrinsics.checkNotNullParameter(hawkeyeMediaTypeMenuAnalyticsData, "analyticsData");
                Intrinsics.checkNotNullParameter(function1, "onMediaTypeSelectedAction");
                this.selectedGuest = hawkeyeHubGuest;
                this.analyticsData = hawkeyeMediaTypeMenuAnalyticsData;
                this.onMediaTypeSelectedAction = function1;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeMediaTypeMenuAnalyticsData getAnalyticsData() {
                return this.analyticsData;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final HawkeyeHubGuest getSelectedGuest() {
                return this.selectedGuest;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MediaTypeMenuDestination)) {
                    return false;
                }
                MediaTypeMenuDestination mediaTypeMenuDestination = (MediaTypeMenuDestination) other;
                return Intrinsics.areEqual(this.selectedGuest, mediaTypeMenuDestination.selectedGuest) && Intrinsics.areEqual(this.analyticsData, mediaTypeMenuDestination.analyticsData) && Intrinsics.areEqual(this.onMediaTypeSelectedAction, mediaTypeMenuDestination.onMediaTypeSelectedAction);
            }

            public int hashCode() {
                return (((this.selectedGuest.hashCode() * 31) + this.analyticsData.hashCode()) * 31) + this.onMediaTypeSelectedAction.hashCode();
            }

            @NotNull
            public String toString() {
                return "MediaTypeMenuDestination(selectedGuest=" + this.selectedGuest + ", analyticsData=" + this.analyticsData + ", onMediaTypeSelectedAction=" + this.onMediaTypeSelectedAction + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator$a$f, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$f;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyScreenDestination extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<HawkeyeHubGuest> guestList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PartyScreenDestination(@NotNull List<HawkeyeHubGuest> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "guestList");
                this.guestList = list;
            }

            @NotNull
            public final List<HawkeyeHubGuest> a() {
                return this.guestList;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PartyScreenDestination) && Intrinsics.areEqual(this.guestList, ((PartyScreenDestination) other).guestList);
            }

            public int hashCode() {
                return this.guestList.hashCode();
            }

            @NotNull
            public String toString() {
                return "PartyScreenDestination(guestList=" + this.guestList + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator$a$d, reason: from toString */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$d;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "", "selectedGuestId", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Lpu/b;", "selectedProduct", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier;", "modifier", hy.c.PUBLIC_ID, "<init>", "(Ljava/lang/String;Ljava/util/List;Lpu/b;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lpu/b;", "e", "()Lpu/b;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier;", "b", "()Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ManageScreenDestination extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<HawkeyeHubGuest> guestList;

            @Nullable
            private final NavigationModifier modifier;

            @Nullable
            private final String publicId;

            @NotNull
            private final String selectedGuestId;

            @NotNull
            private final b selectedProduct;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ManageScreenDestination(@NotNull String str, @NotNull List<HawkeyeHubGuest> list, @NotNull b bVar, @Nullable NavigationModifier navigationModifier, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "selectedGuestId");
                Intrinsics.checkNotNullParameter(list, "guestList");
                Intrinsics.checkNotNullParameter(bVar, "selectedProduct");
                this.selectedGuestId = str;
                this.guestList = list;
                this.selectedProduct = bVar;
                this.modifier = navigationModifier;
                this.publicId = str2;
            }

            @NotNull
            public final List<HawkeyeHubGuest> a() {
                return this.guestList;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final NavigationModifier getModifier() {
                return this.modifier;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getPublicId() {
                return this.publicId;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getSelectedGuestId() {
                return this.selectedGuestId;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final b getSelectedProduct() {
                return this.selectedProduct;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ManageScreenDestination)) {
                    return false;
                }
                ManageScreenDestination manageScreenDestination = (ManageScreenDestination) other;
                return Intrinsics.areEqual(this.selectedGuestId, manageScreenDestination.selectedGuestId) && Intrinsics.areEqual(this.guestList, manageScreenDestination.guestList) && this.selectedProduct == manageScreenDestination.selectedProduct && Intrinsics.areEqual(this.modifier, manageScreenDestination.modifier) && Intrinsics.areEqual(this.publicId, manageScreenDestination.publicId);
            }

            public int hashCode() {
                int iHashCode = ((((this.selectedGuestId.hashCode() * 31) + this.guestList.hashCode()) * 31) + this.selectedProduct.hashCode()) * 31;
                NavigationModifier navigationModifier = this.modifier;
                int iHashCode2 = (iHashCode + (navigationModifier == null ? 0 : navigationModifier.hashCode())) * 31;
                String str = this.publicId;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ManageScreenDestination(selectedGuestId=" + this.selectedGuestId + ", guestList=" + this.guestList + ", selectedProduct=" + this.selectedProduct + ", modifier=" + this.modifier + ", publicId=" + this.publicId + ")";
            }

            public /* synthetic */ ManageScreenDestination(String str, List list, b bVar, NavigationModifier navigationModifier, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, (i & 4) != 0 ? b.MAGIC_BAND_PLUS : bVar, (i & 8) != 0 ? null : navigationModifier, (i & 16) != 0 ? null : str2);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a$a;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "", "swid", hy.c.PRODUCT_ID, "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", hy.c.EXTERNAL_NUMBER, "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableGuests", "currentlyAssignedGuestAdmissionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "e", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "d", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "c", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AssignAdmissionDestination extends a {
            public static final int $stable = 8;

            @Nullable
            private final HawkeyeAssignableGuestsInfo assignableGuests;

            @Nullable
            private final String currentlyAssignedGuestAdmissionId;

            @NotNull
            private final String externalNumber;

            @NotNull
            private final HawkeyeAssignAdmissionActivity.b flowType;

            @Nullable
            private final String productId;

            @NotNull
            private final String swid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssignAdmissionDestination(@NotNull String str, @Nullable String str2, @NotNull HawkeyeAssignAdmissionActivity.b bVar, @NotNull String str3, @Nullable HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo, @Nullable String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "swid");
                Intrinsics.checkNotNullParameter(bVar, "flowType");
                Intrinsics.checkNotNullParameter(str3, hy.c.EXTERNAL_NUMBER);
                this.swid = str;
                this.productId = str2;
                this.flowType = bVar;
                this.externalNumber = str3;
                this.assignableGuests = hawkeyeAssignableGuestsInfo;
                this.currentlyAssignedGuestAdmissionId = str4;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeAssignableGuestsInfo getAssignableGuests() {
                return this.assignableGuests;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getCurrentlyAssignedGuestAdmissionId() {
                return this.currentlyAssignedGuestAdmissionId;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getExternalNumber() {
                return this.externalNumber;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final HawkeyeAssignAdmissionActivity.b getFlowType() {
                return this.flowType;
            }

            @Nullable
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AssignAdmissionDestination)) {
                    return false;
                }
                AssignAdmissionDestination assignAdmissionDestination = (AssignAdmissionDestination) other;
                return Intrinsics.areEqual(this.swid, assignAdmissionDestination.swid) && Intrinsics.areEqual(this.productId, assignAdmissionDestination.productId) && this.flowType == assignAdmissionDestination.flowType && Intrinsics.areEqual(this.externalNumber, assignAdmissionDestination.externalNumber) && Intrinsics.areEqual(this.assignableGuests, assignAdmissionDestination.assignableGuests) && Intrinsics.areEqual(this.currentlyAssignedGuestAdmissionId, assignAdmissionDestination.currentlyAssignedGuestAdmissionId);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getSwid() {
                return this.swid;
            }

            public int hashCode() {
                int iHashCode = this.swid.hashCode() * 31;
                String str = this.productId;
                int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.flowType.hashCode()) * 31) + this.externalNumber.hashCode()) * 31;
                HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = this.assignableGuests;
                int iHashCode3 = (iHashCode2 + (hawkeyeAssignableGuestsInfo == null ? 0 : hawkeyeAssignableGuestsInfo.hashCode())) * 31;
                String str2 = this.currentlyAssignedGuestAdmissionId;
                return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "AssignAdmissionDestination(swid=" + this.swid + ", productId=" + this.productId + ", flowType=" + this.flowType + ", externalNumber=" + this.externalNumber + ", assignableGuests=" + this.assignableGuests + ", currentlyAssignedGuestAdmissionId=" + this.currentlyAssignedGuestAdmissionId + ")";
            }

            public /* synthetic */ AssignAdmissionDestination(String str, String str2, HawkeyeAssignAdmissionActivity.b bVar, String str3, HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, bVar, str3, (i & 16) != 0 ? null : hawkeyeAssignableGuestsInfo, (i & 32) != 0 ? null : str4);
            }
        }
    }

    void a(@NotNull a destination);

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002$%B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$b;", "navigationIconType", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$NavigationForResult;", "requestResult", "", "navigationNoPush", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$b;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$NavigationForResult;Z)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$b;", "getNavigationIconType", "()Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$b;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$NavigationForResult;", "getRequestResult", "()Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$NavigationForResult;", "Z", "a", "()Z", "b", "NavigationForResult", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigationModifier implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<NavigationModifier> CREATOR = new a();

        @NotNull
        private final b navigationIconType;
        private final boolean navigationNoPush;

        @Nullable
        private final NavigationForResult requestResult;

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$NavigationForResult;", "Landroid/os/Parcelable;", "", "requestId", "<init>", "(I)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getRequestId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NavigationForResult implements Parcelable {
            private final int requestId;

            @NotNull
            public static final Parcelable.Creator<NavigationForResult> CREATOR = new a();
            public static final int $stable = 8;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<NavigationForResult> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final NavigationForResult createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NavigationForResult(parcel.readInt());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NavigationForResult[] newArray(int i) {
                    return new NavigationForResult[i];
                }
            }

            public NavigationForResult(int i) {
                this.requestId = i;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigationForResult) && this.requestId == ((NavigationForResult) other).requestId;
            }

            public int hashCode() {
                return Integer.hashCode(this.requestId);
            }

            @NotNull
            public String toString() {
                return "NavigationForResult(requestId=" + this.requestId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.requestId);
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<NavigationModifier> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NavigationModifier createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new NavigationModifier(b.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : NavigationForResult.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NavigationModifier[] newArray(int i) {
                return new NavigationModifier[i];
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$NavigationModifier$b;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSE", "BACK", "DELEGATE_TO_DESTINATION", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum b {
            CLOSE,
            BACK,
            DELEGATE_TO_DESTINATION;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<b> getEntries() {
                return $ENTRIES;
            }
        }

        public NavigationModifier(@NotNull b bVar, @Nullable NavigationForResult navigationForResult, boolean z) {
            Intrinsics.checkNotNullParameter(bVar, "navigationIconType");
            this.navigationIconType = bVar;
            this.requestResult = navigationForResult;
            this.navigationNoPush = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getNavigationNoPush() {
            return this.navigationNoPush;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationModifier)) {
                return false;
            }
            NavigationModifier navigationModifier = (NavigationModifier) other;
            return this.navigationIconType == navigationModifier.navigationIconType && Intrinsics.areEqual(this.requestResult, navigationModifier.requestResult) && this.navigationNoPush == navigationModifier.navigationNoPush;
        }

        public int hashCode() {
            int iHashCode = this.navigationIconType.hashCode() * 31;
            NavigationForResult navigationForResult = this.requestResult;
            return ((iHashCode + (navigationForResult == null ? 0 : navigationForResult.hashCode())) * 31) + Boolean.hashCode(this.navigationNoPush);
        }

        @NotNull
        public String toString() {
            return "NavigationModifier(navigationIconType=" + this.navigationIconType + ", requestResult=" + this.requestResult + ", navigationNoPush=" + this.navigationNoPush + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.navigationIconType.name());
            NavigationForResult navigationForResult = this.requestResult;
            if (navigationForResult == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                navigationForResult.writeToParcel(dest, flags);
            }
            dest.writeInt(this.navigationNoPush ? 1 : 0);
        }

        public /* synthetic */ NavigationModifier(b bVar, NavigationForResult navigationForResult, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.DELEGATE_TO_DESTINATION : bVar, (i & 2) != 0 ? null : navigationForResult, (i & 4) != 0 ? false : z);
        }
    }
}
