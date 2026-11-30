package dz;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import wu.m;
import wu.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002'(J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0007J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Ldz/j;", "Landroidx/lifecycle/r1;", "Lkotlinx/coroutines/f2;", "H", "()Lkotlinx/coroutines/f2;", "", "E", "()V", "Lwu/n;", "filterToggle", "M", "(Lwu/n;)Lkotlinx/coroutines/f2;", "N", "filter", "F", "(Lwu/n;)V", "G", "O", "Lto/b;", "Ldz/j$b;", "homeFilterEventMutableLiveData", "Lto/b;", "Lkotlinx/coroutines/flow/StateFlow;", "Ldz/j$a;", "filterScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "J", "()Lkotlinx/coroutines/flow/StateFlow;", "", "applyFilterCtaText", "Ljava/lang/String;", "I", "()Ljava/lang/String;", "resetFiltersCtaText", "L", "Landroidx/lifecycle/m0;", "K", "()Landroidx/lifecycle/m0;", "homeFiltersEvents", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1563#2:183\n1634#2,3:184\n1563#2:187\n1634#2,3:188\n1563#2:191\n1634#2,3:192\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel\n*L\n85#1:183\n85#1:184,3\n92#1:187\n92#1:188,3\n99#1:191\n99#1:192,3\n*E\n"})
public final class j extends r1 {
    private final String applyFilterCtaText;
    private final StateFlow<MobileOrderFiltersState> filterScreenState;
    private final to.b<b> homeFilterEventMutableLiveData;
    private final String resetFiltersCtaText;

    /* JADX INFO: renamed from: dz.j$a, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Ldz/j$a;", "", "", "Lwu/m;", "filterGroups", "", "titleFiltersApplied", "titleFiltersAppliedContentDescription", "closeButtonContentDescription", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "d", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderFiltersState {
        private final String closeButtonContentDescription;
        private final List<m> filterGroups;
        private final String titleFiltersApplied;
        private final String titleFiltersAppliedContentDescription;

        public MobileOrderFiltersState() {
            this(null, null, null, null, 15, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCloseButtonContentDescription() {
            return this.closeButtonContentDescription;
        }

        public final List<m> b() {
            return this.filterGroups;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitleFiltersApplied() {
            return this.titleFiltersApplied;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitleFiltersAppliedContentDescription() {
            return this.titleFiltersAppliedContentDescription;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderFiltersState)) {
                return false;
            }
            MobileOrderFiltersState mobileOrderFiltersState = (MobileOrderFiltersState) other;
            return Intrinsics.areEqual(this.filterGroups, mobileOrderFiltersState.filterGroups) && Intrinsics.areEqual(this.titleFiltersApplied, mobileOrderFiltersState.titleFiltersApplied) && Intrinsics.areEqual(this.titleFiltersAppliedContentDescription, mobileOrderFiltersState.titleFiltersAppliedContentDescription) && Intrinsics.areEqual(this.closeButtonContentDescription, mobileOrderFiltersState.closeButtonContentDescription);
        }

        public int hashCode() {
            return (((((this.filterGroups.hashCode() * 31) + this.titleFiltersApplied.hashCode()) * 31) + this.titleFiltersAppliedContentDescription.hashCode()) * 31) + this.closeButtonContentDescription.hashCode();
        }

        public String toString() {
            return "MobileOrderFiltersState(filterGroups=" + this.filterGroups + ", titleFiltersApplied=" + this.titleFiltersApplied + ", titleFiltersAppliedContentDescription=" + this.titleFiltersAppliedContentDescription + ", closeButtonContentDescription=" + this.closeButtonContentDescription + ")";
        }

        public MobileOrderFiltersState(List<m> list, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(list, "filterGroups");
            Intrinsics.checkNotNullParameter(str, "titleFiltersApplied");
            Intrinsics.checkNotNullParameter(str2, "titleFiltersAppliedContentDescription");
            Intrinsics.checkNotNullParameter(str3, "closeButtonContentDescription");
            this.filterGroups = list;
            this.titleFiltersApplied = str;
            this.titleFiltersAppliedContentDescription = str2;
            this.closeButtonContentDescription = str3;
        }

        public /* synthetic */ MobileOrderFiltersState(List list, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Ldz/j$b;", "", "<init>", "()V", "a", "b", "Ldz/j$b$a;", "Ldz/j$b$b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ldz/j$b$a;", "Ldz/j$b;", "Lwu/n;", "filter", "Lwu/n;", "b", "()Lwu/n;", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "header", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            private final List<ContentModel> content;
            private final n filter;
            private final String header;

            public final List<ContentModel> a() {
                return this.content;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final n getFilter() {
                return this.filter;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getHeader() {
                return this.header;
            }
        }

        /* JADX INFO: renamed from: dz.j$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ldz/j$b$b;", "Ldz/j$b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0032b extends b {
        }

        private b() {
        }
    }

    public final void E() {
        throw null;
    }

    public final void F(n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        throw null;
    }

    public final void G() {
        throw null;
    }

    public final f2 H() {
        s1.a(this);
        throw null;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final String getApplyFilterCtaText() {
        return this.applyFilterCtaText;
    }

    public final StateFlow<MobileOrderFiltersState> J() {
        return this.filterScreenState;
    }

    public final m0<b> K() {
        return this.homeFilterEventMutableLiveData;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getResetFiltersCtaText() {
        return this.resetFiltersCtaText;
    }

    public final f2 M(n filterToggle) {
        Intrinsics.checkNotNullParameter(filterToggle, "filterToggle");
        s1.a(this);
        throw null;
    }

    public final f2 N() {
        s1.a(this);
        throw null;
    }

    public final void O() {
        s1.a(this);
        throw null;
    }
}
