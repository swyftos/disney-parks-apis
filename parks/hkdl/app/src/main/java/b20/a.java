package b20;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.common.collect.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s70.i0;
import s70.s;
import s70.w;
import s70.x;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0003#$%B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lb20/a;", "Landroidx/lifecycle/r1;", "Lcom/google/common/collect/j0;", "Ls70/k;", "items", "Ls70/i0$a;", "strategyType", "Ls70/x;", "configSource", "<init>", "(Lcom/google/common/collect/j0;Ls70/i0$a;Ls70/x;)V", "", "position", "Lb20/a$a;", "arguments", "", "G", "(ILb20/a$a;)V", "Landroidx/lifecycle/m0;", "Lb20/a$c;", "I", "()Landroidx/lifecycle/m0;", "Landroid/os/Bundle;", "F", "()Landroid/os/Bundle;", "inState", "E", "(Landroid/os/Bundle;)V", "Lcom/google/common/collect/j0;", "Ls70/i0$a;", "Ls70/x;", "Landroidx/lifecycle/r0;", "tabSelected", "Landroidx/lifecycle/r0;", "Companion", "b", "c", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxTabViewModel.kt\ncom/disney/wdpro/park/finder/BaymaxTabViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class a extends r1 {
    private final x configSource;
    private final j0<s70.k> items;
    private final i0.a strategyType;
    private final r0<TabSelectionEvent> tabSelected;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b20.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lb20/a$a;", "", "<init>", "()V", "a", "b", "c", "Lb20/a$a$a;", "Lb20/a$a$b;", "Lb20/a$a$c;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0004a {

        /* JADX INFO: renamed from: b20.a$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lb20/a$a$a;", "Lb20/a$a;", "", "locationId", "", "showList", "category", "", "filterNameList", "filterIdList", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Z", "e", "()Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FinderCategoryDeepLink extends AbstractC0004a {
            private final String category;
            private final List<String> filterIdList;
            private final List<String> filterNameList;
            private final String locationId;
            private final boolean showList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderCategoryDeepLink(String str, boolean z, String str2, List<String> list, List<String> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "category");
                Intrinsics.checkNotNullParameter(list, "filterNameList");
                Intrinsics.checkNotNullParameter(list2, "filterIdList");
                this.locationId = str;
                this.showList = z;
                this.category = str2;
                this.filterNameList = list;
                this.filterIdList = list2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCategory() {
                return this.category;
            }

            public final List<String> b() {
                return this.filterIdList;
            }

            public final List<String> c() {
                return this.filterNameList;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getLocationId() {
                return this.locationId;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getShowList() {
                return this.showList;
            }

            public boolean equals(Object other) {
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

            public String toString() {
                return "FinderCategoryDeepLink(locationId=" + this.locationId + ", showList=" + this.showList + ", category=" + this.category + ", filterNameList=" + this.filterNameList + ", filterIdList=" + this.filterIdList + ")";
            }
        }

        /* JADX INFO: renamed from: b20.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lb20/a$a$b;", "Lb20/a$a;", "", "searchTerm", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SearchDeepLink extends AbstractC0004a {
            private final String searchTerm;

            /* JADX WARN: Illegal instructions before constructor call */
            public SearchDeepLink() {
                String str = null;
                this(str, 1, str);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getSearchTerm() {
                return this.searchTerm;
            }

            public boolean equals(Object other) {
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

            public String toString() {
                return "SearchDeepLink(searchTerm=" + this.searchTerm + ")";
            }

            public SearchDeepLink(String str) {
                super(null);
                this.searchTerm = str;
            }

            public /* synthetic */ SearchDeepLink(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* JADX INFO: renamed from: b20.a$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lb20/a$a$c;", "Lb20/a$a;", "", "uri", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TripsDeepLink extends AbstractC0004a {
            private final String uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TripsDeepLink(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "uri");
                this.uri = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TripsDeepLink) && Intrinsics.areEqual(this.uri, ((TripsDeepLink) other).uri);
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            public String toString() {
                return "TripsDeepLink(uri=" + this.uri + ")";
            }
        }

        public /* synthetic */ AbstractC0004a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0004a() {
        }
    }

    /* JADX INFO: renamed from: b20.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lb20/a$c;", "", "", "currentPosition", "newPosition", "Lb20/a$a;", "arguments", "<init>", "(Ljava/lang/Integer;ILb20/a$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "I", "c", "Lb20/a$a;", "a", "()Lb20/a$a;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TabSelectionEvent {
        private final AbstractC0004a arguments;
        private final Integer currentPosition;
        private final int newPosition;

        public TabSelectionEvent(Integer num, int i, AbstractC0004a abstractC0004a) {
            this.currentPosition = num;
            this.newPosition = i;
            this.arguments = abstractC0004a;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC0004a getArguments() {
            return this.arguments;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCurrentPosition() {
            return this.currentPosition;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNewPosition() {
            return this.newPosition;
        }

        public boolean equals(Object other) {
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
            AbstractC0004a abstractC0004a = this.arguments;
            return iHashCode + (abstractC0004a != null ? abstractC0004a.hashCode() : 0);
        }

        public String toString() {
            return "TabSelectionEvent(currentPosition=" + this.currentPosition + ", newPosition=" + this.newPosition + ", arguments=" + this.arguments + ")";
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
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

    public a(j0<s70.k> j0Var, i0.a aVar, x xVar) {
        Intrinsics.checkNotNullParameter(j0Var, "items");
        Intrinsics.checkNotNullParameter(aVar, "strategyType");
        Intrinsics.checkNotNullParameter(xVar, "configSource");
        this.items = j0Var;
        this.strategyType = aVar;
        this.configSource = xVar;
        this.tabSelected = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void H(a aVar, int i, AbstractC0004a abstractC0004a, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            abstractC0004a = null;
        }
        aVar.G(i, abstractC0004a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E(Bundle inState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inState, "inState");
        H(this, inState.getInt("current"), null, 2, null);
    }

    public final Bundle F() {
        Bundle bundle = new Bundle();
        TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) this.tabSelected.getValue();
        if (tabSelectionEvent != null) {
            bundle.putInt("current", tabSelectionEvent.getNewPosition());
        }
        return bundle;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void G(int position, AbstractC0004a arguments) throws NoWhenBranchMatchedException {
        w wVarO;
        List listB;
        int i = d.$EnumSwitchMapping$0[this.strategyType.ordinal()];
        if (i == 1) {
            x xVar = this.configSource;
            s sVar = xVar instanceof s ? (s) xVar : null;
            int size = (sVar == null || (wVarO = sVar.o()) == null || (listB = wVarO.b()) == null) ? 0 : listB.size();
            if (position < 0 || position >= size) {
                return;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (position < 0 || position >= this.items.size() || !((s70.k) this.items.get(position)).v()) {
                return;
            }
        }
        r0<TabSelectionEvent> r0Var = this.tabSelected;
        TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) this.tabSelected.getValue();
        r0Var.setValue(new TabSelectionEvent(tabSelectionEvent != null ? Integer.valueOf(tabSelectionEvent.getNewPosition()) : null, position, arguments));
    }

    public final m0<TabSelectionEvent> I() {
        return this.tabSelected;
    }
}
