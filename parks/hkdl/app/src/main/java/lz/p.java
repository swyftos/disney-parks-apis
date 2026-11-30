package lz;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002()J#\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0011R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Llz/p;", "Landroidx/lifecycle/r1;", "", "idFilter", "Lkotlin/Function0;", "", "afterFilterApplied", "J", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "afterLoadData", "I", "(Lkotlin/jvm/functions/Function0;)V", "Lwu/n;", "filter", "E", "(Lwu/n;)V", "F", "()V", "", "expanded", "L", "(Z)V", "K", "Lto/b;", "Llz/p$a;", "homeMapEventMutableLiveData", "Lto/b;", "Lln0/d0;", "Llz/p$b;", "_mapScreenState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "mapScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "H", "()Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/m0;", "G", "()Landroidx/lifecycle/m0;", "homeMapEvents", "a", "b", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n230#2,5:214\n230#2,3:219\n233#2,2:226\n1563#3:222\n1634#3,3:223\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel\n*L\n84#1:214,5\n122#1:219,3\n122#1:226,2\n129#1:222\n129#1:223,3\n*E\n"})
public final class p extends r1 {
    private final d0<MobileOrderHomeMapState> _mapScreenState;
    private final to.b<a> homeMapEventMutableLiveData;
    private final StateFlow<MobileOrderHomeMapState> mapScreenState;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Llz/p$a;", "", "<init>", "()V", "a", "c", "b", "Llz/p$a$a;", "Llz/p$a$b;", "Llz/p$a$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: lz.p$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Llz/p$a$a;", "Llz/p$a;", "Lwu/n;", "filter", "Lwu/n;", "b", "()Lwu/n;", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "header", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0056a extends a {
            private final List<ContentModel> content;
            private final wu.n filter;
            private final String header;

            public final List<ContentModel> a() {
                return this.content;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final wu.n getFilter() {
                return this.filter;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Llz/p$a$b;", "Llz/p$a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Llz/p$a$c;", "Llz/p$a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: lz.p$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b#\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b$\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b%\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b&\u0010\u0016R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b-\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b.\u0010\u0016¨\u0006/"}, d2 = {"Llz/p$b;", "", "", "screenTitle", "", "appBarNavigationIcon", "", "loading", "viewFiltersText", "hideFiltersText", "showListText", "quickFiltersText", "", "Lwu/n;", "quickFilterOptions", "Lvu/e;", "errorScreenModel", "screenTitleContentDescription", "appBarIconContentDescription", "<init>", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lvu/e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "I", "b", "Z", "e", "()Z", "k", "d", "j", "g", "Ljava/util/List;", "f", "()Ljava/util/List;", "Lvu/e;", "c", "()Lvu/e;", "i", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderHomeMapState {
        private final String appBarIconContentDescription;
        private final int appBarNavigationIcon;
        private final vu.e errorScreenModel;
        private final String hideFiltersText;
        private final boolean loading;
        private final List<wu.n> quickFilterOptions;
        private final String quickFiltersText;
        private final String screenTitle;
        private final String screenTitleContentDescription;
        private final String showListText;
        private final String viewFiltersText;

        public MobileOrderHomeMapState() {
            this(null, 0, false, null, null, null, null, null, null, null, null, 2047, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getAppBarNavigationIcon() {
            return this.appBarNavigationIcon;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final vu.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getHideFiltersText() {
            return this.hideFiltersText;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderHomeMapState)) {
                return false;
            }
            MobileOrderHomeMapState mobileOrderHomeMapState = (MobileOrderHomeMapState) other;
            return Intrinsics.areEqual(this.screenTitle, mobileOrderHomeMapState.screenTitle) && this.appBarNavigationIcon == mobileOrderHomeMapState.appBarNavigationIcon && this.loading == mobileOrderHomeMapState.loading && Intrinsics.areEqual(this.viewFiltersText, mobileOrderHomeMapState.viewFiltersText) && Intrinsics.areEqual(this.hideFiltersText, mobileOrderHomeMapState.hideFiltersText) && Intrinsics.areEqual(this.showListText, mobileOrderHomeMapState.showListText) && Intrinsics.areEqual(this.quickFiltersText, mobileOrderHomeMapState.quickFiltersText) && Intrinsics.areEqual(this.quickFilterOptions, mobileOrderHomeMapState.quickFilterOptions) && Intrinsics.areEqual(this.errorScreenModel, mobileOrderHomeMapState.errorScreenModel) && Intrinsics.areEqual(this.screenTitleContentDescription, mobileOrderHomeMapState.screenTitleContentDescription) && Intrinsics.areEqual(this.appBarIconContentDescription, mobileOrderHomeMapState.appBarIconContentDescription);
        }

        public final List<wu.n> f() {
            return this.quickFilterOptions;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.screenTitle.hashCode() * 31) + Integer.hashCode(this.appBarNavigationIcon)) * 31) + Boolean.hashCode(this.loading)) * 31) + this.viewFiltersText.hashCode()) * 31) + this.hideFiltersText.hashCode()) * 31) + this.showListText.hashCode()) * 31) + this.quickFiltersText.hashCode()) * 31) + this.quickFilterOptions.hashCode()) * 31;
            vu.e eVar = this.errorScreenModel;
            return ((((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.screenTitleContentDescription.hashCode()) * 31) + this.appBarIconContentDescription.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getShowListText() {
            return this.showListText;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getViewFiltersText() {
            return this.viewFiltersText;
        }

        public String toString() {
            return "MobileOrderHomeMapState(screenTitle=" + this.screenTitle + ", appBarNavigationIcon=" + this.appBarNavigationIcon + ", loading=" + this.loading + ", viewFiltersText=" + this.viewFiltersText + ", hideFiltersText=" + this.hideFiltersText + ", showListText=" + this.showListText + ", quickFiltersText=" + this.quickFiltersText + ", quickFilterOptions=" + this.quickFilterOptions + ", errorScreenModel=" + this.errorScreenModel + ", screenTitleContentDescription=" + this.screenTitleContentDescription + ", appBarIconContentDescription=" + this.appBarIconContentDescription + ")";
        }

        public MobileOrderHomeMapState(String str, int i, boolean z, String str2, String str3, String str4, String str5, List<wu.n> list, vu.e eVar, String str6, String str7) {
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(str2, "viewFiltersText");
            Intrinsics.checkNotNullParameter(str3, "hideFiltersText");
            Intrinsics.checkNotNullParameter(str4, "showListText");
            Intrinsics.checkNotNullParameter(str5, "quickFiltersText");
            Intrinsics.checkNotNullParameter(list, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(str6, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(str7, "appBarIconContentDescription");
            this.screenTitle = str;
            this.appBarNavigationIcon = i;
            this.loading = z;
            this.viewFiltersText = str2;
            this.hideFiltersText = str3;
            this.showListText = str4;
            this.quickFiltersText = str5;
            this.quickFilterOptions = list;
            this.errorScreenModel = eVar;
            this.screenTitleContentDescription = str6;
            this.appBarIconContentDescription = str7;
        }

        public /* synthetic */ MobileOrderHomeMapState(String str, int i, boolean z, String str2, String str3, String str4, String str5, List list, vu.e eVar, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 58125 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, (i2 & 256) != 0 ? null : eVar, (i2 & 512) != 0 ? "" : str6, (i2 & 1024) != 0 ? "" : str7);
        }
    }

    public final void E(wu.n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        throw null;
    }

    public final void F() {
        if (!((MobileOrderHomeMapState) this._mapScreenState.getValue()).getLoading()) {
            throw null;
        }
    }

    public final m0<a> G() {
        return this.homeMapEventMutableLiveData;
    }

    public final StateFlow<MobileOrderHomeMapState> H() {
        return this.mapScreenState;
    }

    public final void I(Function0<Unit> afterLoadData) {
        Intrinsics.checkNotNullParameter(afterLoadData, "afterLoadData");
        s1.a(this);
        throw null;
    }

    public final void J(String idFilter, Function0<Unit> afterFilterApplied) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        Intrinsics.checkNotNullParameter(afterFilterApplied, "afterFilterApplied");
        s1.a(this);
        throw null;
    }

    public final void K() {
        throw null;
    }

    public final void L(boolean expanded) {
        throw null;
    }
}
