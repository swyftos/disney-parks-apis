package com.disney.wdpro.park.finder;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.support.bottombar.q0;
import com.disney.wdpro.support.bottombar.w;
import com.disney.wdpro.support.bottombar.x;
import com.google.common.collect.v0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0003#$%B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/disney/wdpro/park/finder/a;", "Landroidx/lifecycle/r1;", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/support/bottombar/k;", "items", "Lcom/disney/wdpro/support/bottombar/i0$a;", "strategyType", "Lcom/disney/wdpro/support/bottombar/x;", "configSource", "<init>", "(Lcom/google/common/collect/v0;Lcom/disney/wdpro/support/bottombar/i0$a;Lcom/disney/wdpro/support/bottombar/x;)V", "", "position", "Lcom/disney/wdpro/park/finder/a$a;", "arguments", "", "t", "(ILcom/disney/wdpro/park/finder/a$a;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/finder/a$c;", "v", "()Landroidx/lifecycle/m0;", "Landroid/os/Bundle;", "s", "()Landroid/os/Bundle;", "inState", "r", "(Landroid/os/Bundle;)V", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/support/bottombar/i0$a;", "Lcom/disney/wdpro/support/bottombar/x;", "Landroidx/lifecycle/r0;", "tabSelected", "Landroidx/lifecycle/r0;", "Companion", "b", "c", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxTabViewModel.kt\ncom/disney/wdpro/park/finder/BaymaxTabViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class a extends r1 {

    @NotNull
    public static final String STATE_CURRENT_TAB = "current";

    @NotNull
    private final x configSource;

    @NotNull
    private final v0<com.disney.wdpro.support.bottombar.k> items;

    @NotNull
    private final i0.a strategyType;

    @NotNull
    private final r0<TabSelectionEvent> tabSelected;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/finder/a$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/disney/wdpro/park/finder/a$a$a;", "Lcom/disney/wdpro/park/finder/a$a$b;", "Lcom/disney/wdpro/park/finder/a$a$c;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0014a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.park.finder.a$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/finder/a$a$a;", "Lcom/disney/wdpro/park/finder/a$a;", "", "locationId", "", "showList", ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM, "", "filterNameList", "filterIdList", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Z", "e", "()Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FinderCategoryDeepLink extends AbstractC0014a {
            public static final int $stable = 8;

            @NotNull
            private final String category;

            @NotNull
            private final List<String> filterIdList;

            @NotNull
            private final List<String> filterNameList;

            @Nullable
            private final String locationId;
            private final boolean showList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderCategoryDeepLink(@Nullable String str, boolean z, @NotNull String str2, @NotNull List<String> list, @NotNull List<String> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM);
                Intrinsics.checkNotNullParameter(list, "filterNameList");
                Intrinsics.checkNotNullParameter(list2, "filterIdList");
                this.locationId = str;
                this.showList = z;
                this.category = str2;
                this.filterNameList = list;
                this.filterIdList = list2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCategory() {
                return this.category;
            }

            @NotNull
            public final List<String> b() {
                return this.filterIdList;
            }

            @NotNull
            public final List<String> c() {
                return this.filterNameList;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getLocationId() {
                return this.locationId;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getShowList() {
                return this.showList;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FinderCategoryDeepLink)) {
                    return false;
                }
                FinderCategoryDeepLink finderCategoryDeepLink = (FinderCategoryDeepLink) other;
                return Intrinsics.areEqual(this.locationId, finderCategoryDeepLink.locationId) && this.showList == finderCategoryDeepLink.showList && Intrinsics.areEqual(this.category, finderCategoryDeepLink.category) && Intrinsics.areEqual(this.filterNameList, finderCategoryDeepLink.filterNameList) && Intrinsics.areEqual(this.filterIdList, finderCategoryDeepLink.filterIdList);
            }

            public int hashCode() {
                String str = this.locationId;
                return ((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.showList)) * 31) + this.category.hashCode()) * 31) + this.filterNameList.hashCode()) * 31) + this.filterIdList.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinderCategoryDeepLink(locationId=" + this.locationId + ", showList=" + this.showList + ", category=" + this.category + ", filterNameList=" + this.filterNameList + ", filterIdList=" + this.filterIdList + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.finder.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/finder/a$a$b;", "Lcom/disney/wdpro/park/finder/a$a;", "", "searchTerm", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SearchDeepLink extends AbstractC0014a {
            public static final int $stable = 0;

            @Nullable
            private final String searchTerm;

            /* JADX WARN: Illegal instructions before constructor call */
            public SearchDeepLink() {
                String str = null;
                this(str, 1, str);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getSearchTerm() {
                return this.searchTerm;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SearchDeepLink) && Intrinsics.areEqual(this.searchTerm, ((SearchDeepLink) other).searchTerm);
            }

            public int hashCode() {
                String str = this.searchTerm;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "SearchDeepLink(searchTerm=" + this.searchTerm + ")";
            }

            public SearchDeepLink(@Nullable String str) {
                super(null);
                this.searchTerm = str;
            }

            public /* synthetic */ SearchDeepLink(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.finder.a$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/finder/a$a$c;", "Lcom/disney/wdpro/park/finder/a$a;", "", "uri", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TripsDeepLink extends AbstractC0014a {
            public static final int $stable = 0;

            @NotNull
            private final String uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TripsDeepLink(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "uri");
                this.uri = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TripsDeepLink) && Intrinsics.areEqual(this.uri, ((TripsDeepLink) other).uri);
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            @NotNull
            public String toString() {
                return "TripsDeepLink(uri=" + this.uri + ")";
            }
        }

        public /* synthetic */ AbstractC0014a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0014a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/finder/a$c;", "", "", "currentPosition", "newPosition", "Lcom/disney/wdpro/park/finder/a$a;", "arguments", "<init>", "(Ljava/lang/Integer;ILcom/disney/wdpro/park/finder/a$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "I", "c", "Lcom/disney/wdpro/park/finder/a$a;", "a", "()Lcom/disney/wdpro/park/finder/a$a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TabSelectionEvent {
        public static final int $stable = 0;

        @Nullable
        private final AbstractC0014a arguments;

        @Nullable
        private final Integer currentPosition;
        private final int newPosition;

        public TabSelectionEvent(@Nullable Integer num, int i, @Nullable AbstractC0014a abstractC0014a) {
            this.currentPosition = num;
            this.newPosition = i;
            this.arguments = abstractC0014a;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC0014a getArguments() {
            return this.arguments;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCurrentPosition() {
            return this.currentPosition;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNewPosition() {
            return this.newPosition;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabSelectionEvent)) {
                return false;
            }
            TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) other;
            return Intrinsics.areEqual(this.currentPosition, tabSelectionEvent.currentPosition) && this.newPosition == tabSelectionEvent.newPosition && Intrinsics.areEqual(this.arguments, tabSelectionEvent.arguments);
        }

        public int hashCode() {
            Integer num = this.currentPosition;
            int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.newPosition)) * 31;
            AbstractC0014a abstractC0014a = this.arguments;
            return iHashCode + (abstractC0014a != null ? abstractC0014a.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TabSelectionEvent(currentPosition=" + this.currentPosition + ", newPosition=" + this.newPosition + ", arguments=" + this.arguments + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i0.a.values().length];
            try {
                iArr[i0.a.TRIP_EXPLORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.a.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull v0<com.disney.wdpro.support.bottombar.k> v0Var, @NotNull i0.a aVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(v0Var, "items");
        Intrinsics.checkNotNullParameter(aVar, "strategyType");
        Intrinsics.checkNotNullParameter(xVar, "configSource");
        this.items = v0Var;
        this.strategyType = aVar;
        this.configSource = xVar;
        this.tabSelected = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void u(a aVar, int i, AbstractC0014a abstractC0014a, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            abstractC0014a = null;
        }
        aVar.t(i, abstractC0014a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r(@NotNull Bundle inState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inState, "inState");
        u(this, inState.getInt(STATE_CURRENT_TAB), null, 2, null);
    }

    @NotNull
    public final Bundle s() {
        Bundle bundle = new Bundle();
        TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) this.tabSelected.getValue();
        if (tabSelectionEvent != null) {
            bundle.putInt(STATE_CURRENT_TAB, tabSelectionEvent.getNewPosition());
        }
        return bundle;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void t(int position, @Nullable AbstractC0014a arguments) throws NoWhenBranchMatchedException {
        w wVarO;
        List listB;
        int i = d.$EnumSwitchMapping$0[this.strategyType.ordinal()];
        if (i == 1) {
            x xVar = this.configSource;
            q0 q0Var = xVar instanceof q0 ? (q0) xVar : null;
            int size = (q0Var == null || (wVarO = q0Var.o()) == null || (listB = wVarO.b()) == null) ? 0 : listB.size();
            if (position < 0 || position >= size) {
                return;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (position < 0 || position >= this.items.size() || !((com.disney.wdpro.support.bottombar.k) this.items.get(position)).j()) {
                return;
            }
        }
        r0<TabSelectionEvent> r0Var = this.tabSelected;
        TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) this.tabSelected.getValue();
        r0Var.setValue(new TabSelectionEvent(tabSelectionEvent != null ? Integer.valueOf(tabSelectionEvent.getNewPosition()) : null, position, arguments));
    }

    @NotNull
    public final m0<TabSelectionEvent> v() {
        return this.tabSelected;
    }
}
