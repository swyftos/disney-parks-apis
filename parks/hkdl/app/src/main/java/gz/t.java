package gz;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import au.x;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import tu.MobileOrderListSectionModel;
import tu.MobileOrderLocationCardModel;
import zu.k0;
import zu.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 B2\u00020\u0001:\u0003CDEJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0019J\u001d\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0019J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0019J\u001d\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R0\u00104\u001a\u0010\u0012\f\u0012\n 3*\u0004\u0018\u00010\u001d0\u001d028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0016\u0010=\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020)0>8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006F"}, d2 = {"Lgz/t;", "Landroidx/lifecycle/r1;", "Lhz/h0;", "cardModel", "", "position", "", "R", "(Lhz/h0;I)V", "Lav/j;", "toggle", "M", "(Lav/j;)V", "", "idFilter", "N", "(Ljava/lang/String;)V", "id", "H", "L", "Lwu/n;", "filter", "E", "(Lwu/n;)V", "O", "()V", "F", "P", "G", "", "expanded", "sectionName", "T", "(ZLjava/lang/String;)V", "S", "U", "Lzu/k0;", "model", "Q", "(Lzu/k0;I)V", "Lto/b;", "Lgz/t$b;", "homeListEventMutableLiveData", "Lto/b;", "Lkotlinx/coroutines/flow/StateFlow;", "Lgz/t$c;", "homeScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "J", "()Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "isErrorScreen", "Landroidx/lifecycle/r0;", "K", "()Landroidx/lifecycle/r0;", "setErrorScreen", "(Landroidx/lifecycle/r0;)V", "headerToggleSelected", "Z", "runMapIconFirstLaunchAnimation", "restoreMapIconVisibility", "Landroidx/lifecycle/m0;", "I", "()Landroidx/lifecycle/m0;", "homeListEvents", "Companion", "b", "c", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,464:1\n1563#2:465\n1634#2,3:466\n230#3,5:469\n230#3,5:478\n126#4:474\n153#4,3:475\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel\n*L\n75#1:465\n75#1:466,3\n126#1:469,5\n412#1:478,5\n365#1:474\n365#1:475,3\n*E\n"})
public final class t extends r1 {
    private boolean headerToggleSelected;
    private final to.b<b> homeListEventMutableLiveData;
    private final StateFlow<MobileOrderHomeState> homeScreenState;
    private r0<Boolean> isErrorScreen;
    private boolean restoreMapIconVisibility;
    private boolean runMapIconFirstLaunchAnimation;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lgz/t$b;", "", "<init>", "()V", "b", "d", "a", "e", "c", "Lgz/t$b$a;", "Lgz/t$b$b;", "Lgz/t$b$c;", "Lgz/t$b$d;", "Lgz/t$b$e;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lgz/t$b$a;", "Lgz/t$b;", "", "firstLaunch", "<init>", "(Z)V", "Z", "a", "()Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            private final boolean firstLaunch;

            public a(boolean z) {
                super(null);
                this.firstLaunch = z;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getFirstLaunch() {
                return this.firstLaunch;
            }
        }

        /* JADX INFO: renamed from: gz.t$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lgz/t$b$b;", "Lgz/t$b;", "Lwu/n;", "filter", "Lwu/n;", "b", "()Lwu/n;", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "header", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0044b extends b {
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

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lgz/t$b$c;", "Lgz/t$b;", "Lau/x;", "finderItem", "Lau/x;", "a", "()Lau/x;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {
            public final x a() {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lgz/t$b$d;", "Lgz/t$b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class d extends b {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lgz/t$b$e;", "Lgz/t$b;", "", "", MmdpAnalyticsConstants.KEY_AFFILIATION, "Ljava/util/List;", "a", "()Ljava/util/List;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class e extends b {
            public final List<String> a() {
                throw null;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: gz.t$c, reason: from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b+\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b,\u0010\u001aR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b-\u0010*R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b.\u0010*R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b2\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b3\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b4\u0010\u001a¨\u00065"}, d2 = {"Lgz/t$c;", "", "", "screenTitle", "screenSubtitle", "", "appBarIcon", "", "loading", "", "Lav/j;", "arrivalWindowToggles", "arrivalWindowToggleSelected", "quickFiltersText", "Lwu/n;", "quickFilterOptions", "Lhz/c0;", "sections", "Lvu/e;", "errorScreenModel", "screenTitleContentDescription", "screenSubtitleContentDescription", "appBarIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lvu/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "i", "I", "a", "Z", "f", "()Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "c", "h", "g", "m", "Lvu/e;", "e", "()Lvu/e;", "l", "j", "b", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderHomeState {
        private final int appBarIcon;
        private final String appBarIconContentDescription;
        private final int arrivalWindowToggleSelected;
        private final List<av.j> arrivalWindowToggles;
        private final vu.e errorScreenModel;
        private final boolean loading;
        private final List<wu.n> quickFilterOptions;
        private final String quickFiltersText;
        private final String screenSubtitle;
        private final String screenSubtitleContentDescription;
        private final String screenTitle;
        private final String screenTitleContentDescription;
        private final List<MobileOrderListSectionModel> sections;

        public MobileOrderHomeState() {
            this(null, null, 0, false, null, 0, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAppBarIcon() {
            return this.appBarIcon;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getArrivalWindowToggleSelected() {
            return this.arrivalWindowToggleSelected;
        }

        public final List<av.j> d() {
            return this.arrivalWindowToggles;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final vu.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderHomeState)) {
                return false;
            }
            MobileOrderHomeState mobileOrderHomeState = (MobileOrderHomeState) other;
            return Intrinsics.areEqual(this.screenTitle, mobileOrderHomeState.screenTitle) && Intrinsics.areEqual(this.screenSubtitle, mobileOrderHomeState.screenSubtitle) && this.appBarIcon == mobileOrderHomeState.appBarIcon && this.loading == mobileOrderHomeState.loading && Intrinsics.areEqual(this.arrivalWindowToggles, mobileOrderHomeState.arrivalWindowToggles) && this.arrivalWindowToggleSelected == mobileOrderHomeState.arrivalWindowToggleSelected && Intrinsics.areEqual(this.quickFiltersText, mobileOrderHomeState.quickFiltersText) && Intrinsics.areEqual(this.quickFilterOptions, mobileOrderHomeState.quickFilterOptions) && Intrinsics.areEqual(this.sections, mobileOrderHomeState.sections) && Intrinsics.areEqual(this.errorScreenModel, mobileOrderHomeState.errorScreenModel) && Intrinsics.areEqual(this.screenTitleContentDescription, mobileOrderHomeState.screenTitleContentDescription) && Intrinsics.areEqual(this.screenSubtitleContentDescription, mobileOrderHomeState.screenSubtitleContentDescription) && Intrinsics.areEqual(this.appBarIconContentDescription, mobileOrderHomeState.appBarIconContentDescription);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final List<wu.n> g() {
            return this.quickFilterOptions;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.screenTitle.hashCode() * 31) + this.screenSubtitle.hashCode()) * 31) + Integer.hashCode(this.appBarIcon)) * 31) + Boolean.hashCode(this.loading)) * 31) + this.arrivalWindowToggles.hashCode()) * 31) + Integer.hashCode(this.arrivalWindowToggleSelected)) * 31) + this.quickFiltersText.hashCode()) * 31) + this.quickFilterOptions.hashCode()) * 31) + this.sections.hashCode()) * 31;
            vu.e eVar = this.errorScreenModel;
            return ((((((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.screenTitleContentDescription.hashCode()) * 31) + this.screenSubtitleContentDescription.hashCode()) * 31) + this.appBarIconContentDescription.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getScreenSubtitle() {
            return this.screenSubtitle;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getScreenSubtitleContentDescription() {
            return this.screenSubtitleContentDescription;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        public final List<MobileOrderListSectionModel> m() {
            return this.sections;
        }

        public String toString() {
            return "MobileOrderHomeState(screenTitle=" + this.screenTitle + ", screenSubtitle=" + this.screenSubtitle + ", appBarIcon=" + this.appBarIcon + ", loading=" + this.loading + ", arrivalWindowToggles=" + this.arrivalWindowToggles + ", arrivalWindowToggleSelected=" + this.arrivalWindowToggleSelected + ", quickFiltersText=" + this.quickFiltersText + ", quickFilterOptions=" + this.quickFilterOptions + ", sections=" + this.sections + ", errorScreenModel=" + this.errorScreenModel + ", screenTitleContentDescription=" + this.screenTitleContentDescription + ", screenSubtitleContentDescription=" + this.screenSubtitleContentDescription + ", appBarIconContentDescription=" + this.appBarIconContentDescription + ")";
        }

        public MobileOrderHomeState(String str, String str2, int i, boolean z, List<av.j> list, int i2, String str3, List<wu.n> list2, List<MobileOrderListSectionModel> list3, vu.e eVar, String str4, String str5, String str6) {
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(str2, "screenSubtitle");
            Intrinsics.checkNotNullParameter(list, "arrivalWindowToggles");
            Intrinsics.checkNotNullParameter(str3, "quickFiltersText");
            Intrinsics.checkNotNullParameter(list2, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(list3, "sections");
            Intrinsics.checkNotNullParameter(str4, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(str5, "screenSubtitleContentDescription");
            Intrinsics.checkNotNullParameter(str6, "appBarIconContentDescription");
            this.screenTitle = str;
            this.screenSubtitle = str2;
            this.appBarIcon = i;
            this.loading = z;
            this.arrivalWindowToggles = list;
            this.arrivalWindowToggleSelected = i2;
            this.quickFiltersText = str3;
            this.quickFilterOptions = list2;
            this.sections = list3;
            this.errorScreenModel = eVar;
            this.screenTitleContentDescription = str4;
            this.screenSubtitleContentDescription = str5;
            this.appBarIconContentDescription = str6;
        }

        public /* synthetic */ MobileOrderHomeState(String str, String str2, int i, boolean z, List list, int i2, String str3, List list2, List list3, vu.e eVar, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 58174 : i, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? CollectionsKt.emptyList() : list, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? "" : str3, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 256) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 512) != 0 ? null : eVar, (i3 & 1024) != 0 ? "" : str4, (i3 & 2048) != 0 ? "" : str5, (i3 & 4096) != 0 ? "" : str6);
        }
    }

    private final void R(MobileOrderLocationCardModel cardModel, int position) {
        throw null;
    }

    public final void E(wu.n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        throw null;
    }

    public final void F() {
        this.homeListEventMutableLiveData.setValue(new b.a(this.runMapIconFirstLaunchAnimation));
        this.runMapIconFirstLaunchAnimation = false;
    }

    public final void G() {
        if (this.restoreMapIconVisibility) {
            this.restoreMapIconVisibility = false;
            F();
        }
    }

    public final void H(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        throw null;
    }

    public final m0<b> I() {
        return this.homeListEventMutableLiveData;
    }

    public final StateFlow<MobileOrderHomeState> J() {
        return this.homeScreenState;
    }

    public final r0<Boolean> K() {
        return this.isErrorScreen;
    }

    public final void L(MobileOrderLocationCardModel cardModel, int position) {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        z arrivalWindowsModel = cardModel.getArrivalWindowsModel();
        R(cardModel, position);
        zu.z.a(arrivalWindowsModel);
        s1.a(this);
        throw null;
    }

    public final void M(av.j toggle) {
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        this.headerToggleSelected = Intrinsics.areEqual(toggle.a(), az.a.AS_SOON_AS_POSSIBLE.getId()) || Intrinsics.areEqual(toggle.a(), az.a.SCHEDULE_FOR_LATER.getId());
        throw null;
    }

    public final void N(String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        throw null;
    }

    public final void O() {
        s1.a(this);
        throw null;
    }

    public final void P() {
        this.restoreMapIconVisibility = true;
    }

    public final void Q(k0 model, int position) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }

    public final void S() {
        throw null;
    }

    public final void T(boolean expanded, String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        throw null;
    }

    public final void U() {
        throw null;
    }
}
