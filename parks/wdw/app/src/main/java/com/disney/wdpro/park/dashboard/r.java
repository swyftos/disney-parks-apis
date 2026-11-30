package com.disney.wdpro.park.dashboard;

import android.net.Uri;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.braze.models.cards.Card;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderDetails;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderProfileDetails;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CardAnalyticsProvider;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImpressionTrackCardViewItem;
import com.disney.wdpro.support.dashboard.Inline2ButtonCardItem;
import com.disney.wdpro.support.dashboard.OnboardingCardViewItem;
import com.disney.wdpro.support.dashboard.OrderingItem;
import com.disney.wdpro.support.dashboard.PhotoPassCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseSmallCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TitleAndIconCardItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0085\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u007f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B\u007f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010(\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J#\u0010-\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\"2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\"2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J1\u0010?\u001a\u00020\"2\u0010\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0<2\u0006\u00103\u001a\u00020%2\u0006\u0010>\u001a\u000207H\u0002¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020\"0AH\u0016¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020/0AH\u0016¢\u0006\u0004\bD\u0010CJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020E0AH\u0016¢\u0006\u0004\bF\u0010CJ\u001f\u0010G\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0<0AH\u0016¢\u0006\u0004\bG\u0010CJ%\u0010H\u001a\u00020\"2\u0014\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0'0<H\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\"2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016¢\u0006\u0004\bJ\u0010;J\u001f\u0010K\u001a\u00020\"2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016¢\u0006\u0004\bK\u0010;J\u0015\u0010M\u001a\b\u0012\u0004\u0012\u00020L0AH\u0016¢\u0006\u0004\bM\u0010CJ;\u0010U\u001a\u00020\"2\u0006\u0010O\u001a\u00020N2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020Q\u0018\u00010P2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020Q0SH\u0016¢\u0006\u0004\bU\u0010VJ\u0015\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0WH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\"H\u0016¢\u0006\u0004\b[\u0010$J\u000f\u0010\\\u001a\u00020\"H\u0016¢\u0006\u0004\b\\\u0010$J\u000f\u0010]\u001a\u00020\"H\u0016¢\u0006\u0004\b]\u0010$J!\u0010^\u001a\u00020\"2\u0010\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0<H\u0016¢\u0006\u0004\b^\u0010IJ\u000f\u0010_\u001a\u000204H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\"H\u0014¢\u0006\u0004\ba\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010gR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010hR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010iR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010jR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010kR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010lR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010mR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010nR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR4\u0010r\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0'0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010t\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010v\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0<0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010:R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\"0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010~R\u0017\u0010\u0080\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/wdpro/park/dashboard/r;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/park/dashboard/l;", "Lcom/disney/wdpro/park/dashboard/i;", "cardsProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authMgr", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/tutorial/p;", "tutorialUtils", "Lcom/disney/wdpro/park/util/d;", "appLifecycleState", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/dashboard/sources/g;", "dashboardHeaderDelegate", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/dash/userEvent/h;", "userEventManager", "Lcom/disney/wdpro/support/video/a0;", "videoPlayerDelegate", "Lcom/disney/wdpro/park/dashboard/k;", "dashboardSources", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "<init>", "(Lcom/disney/wdpro/park/dashboard/i;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/util/t;Lcom/disney/wdpro/park/tutorial/p;Lcom/disney/wdpro/park/util/d;Lcom/disney/wdpro/park/braze/c;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/park/dashboard/sources/g;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/dash/userEvent/h;Lcom/disney/wdpro/support/video/a0;Lcom/disney/wdpro/park/dashboard/k;Ljava/util/Optional;)V", "", "c0", "()V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "item", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "U", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lkotlin/Pair;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "S", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lkotlin/Pair;", "Lcom/disney/wdpro/park/dashboard/sources/u;", "headerDetails", "R", "(Lcom/disney/wdpro/park/dashboard/sources/u;)V", "card", "", "X", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Z", "", "firstVisiblePosition", "lastVisiblePosition", "Z", "(II)V", "", "cardViewItems", "position", "l0", "(Ljava/util/List;Lcom/disney/wdpro/support/dashboard/CardItem;I)V", "Landroidx/lifecycle/m0;", "h0", "()Landroidx/lifecycle/m0;", "V", "Lcom/disney/wdpro/park/dashboard/sources/n0;", "i0", "T", "k0", "(Ljava/util/List;)V", "j0", "m0", "Lcom/disney/wdpro/park/dashboard/p0;", "Y", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "", "forceAnalyticsKeys", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/util/Set;)V", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/park/dashboard/r$b;", "b0", "()Lcom/disney/wdpro/commons/livedata/b;", "refresh", "pause", "f0", "g0", "isOnProperty", "()Z", "onCleared", "Lcom/disney/wdpro/park/dashboard/i;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/util/t;", "Lcom/disney/wdpro/park/tutorial/p;", "Lcom/disney/wdpro/park/util/d;", "Lcom/disney/wdpro/park/braze/c;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/park/dashboard/sources/g;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/dash/userEvent/h;", "Lcom/disney/wdpro/park/dashboard/k;", "Ljava/util/Optional;", "navigateWithDeepLink", "Lcom/disney/wdpro/commons/livedata/b;", "", "cache", "Ljava/util/Map;", "analyticsCardsOrderString", "Ljava/lang/String;", "trackCardsImpressionOrder", "Ljava/util/concurrent/atomic/AtomicReference;", "dashboardCardsSnapshotForImpressions", "Ljava/util/concurrent/atomic/AtomicReference;", "isResortTrackActionSent", "Landroidx/lifecycle/r0;", "_privateDBChange", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/dashboard/sources/u;", "com/disney/wdpro/park/dashboard/r$d", "dashSecureListener", "Lcom/disney/wdpro/park/dashboard/r$d;", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,506:1\n1#2:507\n1878#3,3:508\n1869#3,2:532\n295#3,2:534\n561#4:511\n546#4,6:512\n561#4:518\n546#4,6:519\n561#4:525\n546#4,6:526\n*S KotlinDebug\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl\n*L\n384#1:508,3\n471#1:532,2\n481#1:534,2\n398#1:511\n398#1:512,6\n401#1:518\n401#1:519,6\n409#1:525\n409#1:526,6\n*E\n"})
public final class r extends r1 implements l {
    public static final int $stable = 8;

    @NotNull
    private final androidx.lifecycle.r0<Unit> _privateDBChange;

    @Nullable
    private String analyticsCardsOrderString;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.d appLifecycleState;

    @NotNull
    private final AuthenticationManager authMgr;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final Map<Pair<CardItem.Module, CardItem.Template>, CardViewItem<? extends CardItem>> cache;

    @NotNull
    private final com.disney.wdpro.park.dashboard.i cardsProvider;

    @NotNull
    private final kotlinx.coroutines.l0 coroutineDispatcher;

    @NotNull
    private final d dashSecureListener;

    @NotNull
    private final Optional<com.disney.wdpro.dash.dash_secure.k> dashSecureManager;

    @NotNull
    private final AtomicReference<List<CardItem>> dashboardCardsSnapshotForImpressions;

    @Nullable
    private final com.disney.wdpro.park.dashboard.sources.g dashboardHeaderDelegate;

    @NotNull
    private final k dashboardSources;

    @NotNull
    private com.disney.wdpro.park.dashboard.sources.u headerDetails;
    private boolean isResortTrackActionSent;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<NavigateDeepLinkData> navigateWithDeepLink;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;

    @Nullable
    private String trackCardsImpressionOrder;

    @NotNull
    private final com.disney.wdpro.park.tutorial.p tutorialUtils;

    @NotNull
    private final com.disney.wdpro.dash.userEvent.h userEventManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(r rVar, com.disney.wdpro.dash.dash_secure.k kVar) {
            kVar.a(rVar.dashSecureListener);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Optional optional = r.this.dashSecureManager;
            final r rVar = r.this;
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.p
                public final Object invoke(Object obj2) {
                    return r.a.d(rVar, (com.disney.wdpro.dash.dash_secure.k) obj2);
                }
            };
            optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.dashboard.q
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    r.a.e(function1, obj2);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.r$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/dashboard/r$b;", "", "", "url", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "param", "b", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateDeepLinkData {
        public static final int $stable = 0;

        @Nullable
        private final String content;

        @NotNull
        private final String url;

        public NavigateDeepLinkData(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.content = str2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final String b(@NotNull String param) {
            Intrinsics.checkNotNullParameter(param, "param");
            return Uri.parse(this.url).getQueryParameter(param);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateDeepLinkData)) {
                return false;
            }
            NavigateDeepLinkData navigateDeepLinkData = (NavigateDeepLinkData) other;
            return Intrinsics.areEqual(this.url, navigateDeepLinkData.url) && Intrinsics.areEqual(this.content, navigateDeepLinkData.content);
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.content;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavigateDeepLinkData(url=" + this.url + ", content=" + this.content + ")";
        }

        public /* synthetic */ NavigateDeepLinkData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$cardViewItemsLiveData$1", f = "DashboardViewModel.kt", i = {0}, l = {218}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDashboardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl$cardViewItemsLiveData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,506:1\n3301#2,10:507\n1193#2,2:518\n1267#2,4:520\n774#2:524\n865#2,2:525\n774#2:527\n865#2,2:528\n1563#2:530\n1634#2,3:531\n1#3:517\n*S KotlinDebug\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl$cardViewItemsLiveData$1\n*L\n219#1:507,10\n221#1:518,2\n221#1:520,4\n222#1:524\n222#1:525,2\n228#1:527\n228#1:528,2\n254#1:530\n254#1:531,3\n*E\n"})
    static final class c extends SuspendLambda implements Function2<androidx.lifecycle.n0<List<? extends CardViewItem<?>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(r rVar, List list) {
            final List listEmptyList;
            boolean z;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((CardItem) obj).getTemplateType() == CardItem.Template.ORDERING) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list2 = (List) pair.component1();
            List list3 = (List) pair.component2();
            OrderingItem orderingItem = (CardItem) CollectionsKt.firstOrNull(list2);
            if (orderingItem == null || (listEmptyList = orderingItem.getOrder()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(listEmptyList);
            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
            for (IndexedValue indexedValue : iterableWithIndex) {
                Pair pair2 = TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex()));
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                if (linkedHashMap.containsKey(((CardItem) obj2).getDynamicModuleId())) {
                    arrayList3.add(obj2);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList3, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.park.dashboard.t
                public final Object invoke(Object obj3) {
                    return r.c.k(linkedHashMap, listEmptyList, (CardItem) obj3);
                }
            }, new Function1() { // from class: com.disney.wdpro.park.dashboard.u
                public final Object invoke(Object obj3) {
                    return r.c.l((CardItem) obj3);
                }
            }}));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listSortedWith) {
                ShowcaseCardItem showcaseCardItem = (CardItem) obj3;
                boolean z2 = (showcaseCardItem.getModuleId() == CardItem.Module.DISNEY_HEADER || showcaseCardItem.getModuleId() == CardItem.Module.MAP) ? false : true;
                if (showcaseCardItem instanceof ShowcaseCardItem) {
                    ShowcaseCardItem showcaseCardItem2 = showcaseCardItem;
                    Text title = showcaseCardItem2.getTitle();
                    String text = title != null ? title.getText() : null;
                    boolean z3 = text == null || StringsKt.isBlank(text);
                    Text subtitle = showcaseCardItem2.getSubtitle();
                    String text2 = subtitle != null ? subtitle.getText() : null;
                    boolean z4 = text2 == null || StringsKt.isBlank(text2);
                    ImageDefinition imageDefinition = showcaseCardItem2.getImageDefinition();
                    String imageRef = imageDefinition != null ? imageDefinition.getImageRef() : null;
                    z = (z3 && (imageRef == null || StringsKt.isBlank(imageRef)) && z4) ? false : true;
                    if (!z) {
                        CardItem.Module moduleId = showcaseCardItem2.getModuleId();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Filtering out empty card: ");
                        sb.append(moduleId);
                        sb.append(" at Index: 9");
                    }
                } else {
                    z = true;
                }
                if (z2 && z) {
                    arrayList4.add(obj3);
                }
            }
            rVar.dashboardCardsSnapshotForImpressions.set(arrayList4);
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList5.add(rVar.U((CardItem) it.next()));
            }
            rVar.analyticsUtil.A(arrayList5);
            rVar.R(rVar.headerDetails);
            return arrayList5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable k(Map map, List list, CardItem cardItem) {
            Object objValueOf = map.get(cardItem.getDynamicModuleId());
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(list.size());
            }
            return (Comparable) objValueOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable l(CardItem cardItem) {
            return cardItem.getDynamicModuleId();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = r.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.lifecycle.n0<List<CardViewItem<?>>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            androidx.lifecycle.n0 n0Var = (androidx.lifecycle.n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.m0<List<CardItem>> all = r.this.dashboardSources.getAll();
                final r rVar = r.this;
                androidx.lifecycle.m0 m0VarG = q1.g(all, new Function1() { // from class: com.disney.wdpro.park.dashboard.s
                    public final Object invoke(Object obj2) {
                        return r.c.f(rVar, (List) obj2);
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.a(m0VarG, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/dashboard/r$d", "Lcom/disney/wdpro/dash/dash_secure/j;", "", "onDatabaseAvailable", "()V", "onFailedDatabaseInitialization", "onDatabaseRemoved", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.dash.dash_secure.j {
        d() {
        }

        public void onDatabaseAvailable() {
            r.this.c0();
            r.this.userEventManager.a();
        }

        public void onDatabaseRemoved() {
            r.this.c0();
        }

        public void onFailedDatabaseInitialization() {
            r.this.c0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$handleAction$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $analytics;
        final /* synthetic */ Set<String> $forceAnalyticsKeys;
        int label;
        final /* synthetic */ r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Map<String, String> map, r rVar, Set<String> set, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$analytics = map;
            this.this$0 = rVar;
            this.$forceAnalyticsKeys = set;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$analytics, this.this$0, this.$forceAnalyticsKeys, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Card cardDeserializeContentCard;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, String> map = this.$analytics;
            if (map != null) {
                r rVar = this.this$0;
                Set<String> set = this.$forceAnalyticsKeys;
                String str2 = map.get("action");
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    rVar.analyticsHelper.b(map.get("action"), rVar.analyticsUtil.h(map, set));
                }
            }
            Map<String, String> map2 = this.$analytics;
            if (map2 != null && (str = map2.get(com.disney.wdpro.park.analytics.a.BRAZE_CONTENT_CARD)) != null && (cardDeserializeContentCard = this.this$0.brazeHelper.deserializeContentCard(str)) != null) {
                Boxing.boxBoolean(cardDeserializeContentCard.logClick());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$header$1$1$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.park.dashboard.sources.u $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.disney.wdpro.park.dashboard.sources.u uVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$it = uVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new f(this.$it, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            r rVar = r.this;
            com.disney.wdpro.park.dashboard.sources.u uVar = this.$it;
            Intrinsics.checkNotNull(uVar);
            rVar.R(uVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$notifyPrivateDBChange$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.lifecycle.r0 r0Var = r.this._privateDBChange;
            Unit unit = Unit.INSTANCE;
            r0Var.setValue(unit);
            return unit;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$trackCardsImpression$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $firstVisiblePosition;
        final /* synthetic */ int $lastVisiblePosition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i, int i2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$firstVisiblePosition = i;
            this.$lastVisiblePosition = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new h(this.$firstVisiblePosition, this.$lastVisiblePosition, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            r.this.Z(this.$firstVisiblePosition, this.$lastVisiblePosition);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$trackDashboardState$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDashboardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl$trackDashboardState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,506:1\n1#2:507\n1#2:518\n1617#3,9:508\n1869#3:517\n1870#3:519\n1626#3:520\n1869#3,2:521\n774#3:523\n865#3,2:524\n1563#3:526\n1634#3,3:527\n*S KotlinDebug\n*F\n+ 1 DashboardViewModel.kt\ncom/disney/wdpro/park/dashboard/DashboardViewModelImpl$trackDashboardState$1\n*L\n291#1:518\n291#1:508,9\n291#1:517\n291#1:519\n291#1:520\n293#1:521,2\n306#1:523\n306#1:524,2\n306#1:526\n306#1:527,3\n*E\n"})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CardViewItem<? extends CardItem>> $cardViewItems;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(List<? extends CardViewItem<? extends CardItem>> list, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$cardViewItems = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Map map, Map.Entry entry) {
            map.put(entry.getKey(), entry.getValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = r.this.new i(this.$cardViewItems, continuation);
            iVar.L$0 = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            Iterator it;
            List<String> listD;
            String str;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strS = r.this.analyticsUtil.s();
            com.disney.wdpro.park.dashboard.sources.g gVar = r.this.dashboardHeaderDelegate;
            if (gVar != null && (listD = gVar.d()) != null && (str = (String) CollectionsKt.firstOrNull(listD)) != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    StringBuilder sb = new StringBuilder();
                    StringsKt.append(sb, new Object[]{"0:", str, Boxing.boxChar(','), strS});
                    String string = sb.toString();
                    if (string != null) {
                        strS = string;
                    }
                }
            }
            if ((r.this.analyticsCardsOrderString != null && Intrinsics.areEqual(r.this.analyticsCardsOrderString, strS)) || StringsKt.trim(strS).toString().length() == 0) {
                return Unit.INSTANCE;
            }
            r.this.analyticsCardsOrderString = strS;
            final Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("s.list1", strS), TuplesKt.to(com.disney.wdpro.park.analytics.a.LOGGED_IN_STATUS, r.this.authMgr.isUserAuthenticated() ? "1" : "0"), TuplesKt.to(com.disney.wdpro.park.analytics.a.GUEST_LOCATION, r.this.cardsProvider.isOnProperty() ? com.disney.wdpro.park.analytics.a.IN_PARK : com.disney.wdpro.park.analytics.a.OFF_PARK)});
            List<CardViewItem<? extends CardItem>> list = this.$cardViewItems;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                CardAnalyticsProvider cardItem = ((CardViewItem) it2.next()).getCardItem();
                CardAnalyticsProvider cardAnalyticsProvider = cardItem instanceof CardAnalyticsProvider ? cardItem : null;
                if (cardAnalyticsProvider != null) {
                    arrayList.add(cardAnalyticsProvider);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Map analyticsData = ((CardAnalyticsProvider) it3.next()).getAnalyticsData();
                if (analyticsData != null && (it = analyticsData.entrySet().iterator()) != null) {
                    final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.v
                        public final Object invoke(Object obj2) {
                            return r.i.d(mapMutableMapOf, (Map.Entry) obj2);
                        }
                    };
                    it.forEachRemaining(new Consumer() { // from class: com.disney.wdpro.park.dashboard.w
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            r.i.e(function1, obj2);
                        }
                    });
                }
            }
            r.this.analyticsHelper.d(com.disney.wdpro.park.analytics.a.CONTENT_DASHBOARD, p0Var.getClass().getSimpleName(), mapMutableMapOf);
            List<CardViewItem<? extends CardItem>> list2 = this.$cardViewItems;
            r rVar = r.this;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (rVar.X(((CardViewItem) obj2).getCardItem())) {
                    arrayList2.add(obj2);
                }
            }
            r rVar2 = r.this;
            List<CardViewItem<? extends CardItem>> list3 = this.$cardViewItems;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                rVar2.l0(list3, ((CardViewItem) it4.next()).getCardItem(), 0);
                arrayList3.add(Unit.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.DashboardViewModelImpl$trackModuleImpression$1", f = "DashboardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $firstVisiblePosition;
        final /* synthetic */ int $lastVisiblePosition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i, int i2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$firstVisiblePosition = i;
            this.$lastVisiblePosition = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new j(this.$firstVisiblePosition, this.$lastVisiblePosition, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            r.this.Z(this.$firstVisiblePosition, this.$lastVisiblePosition);
            String str = r.this.trackCardsImpressionOrder;
            if (str != null) {
                r rVar = r.this;
                rVar.analyticsHelper.b(com.disney.wdpro.park.analytics.a.ACTION_MODULE_IMPRESSION, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Dashboard"), TuplesKt.to("s.list1", str)}));
                rVar.trackCardsImpressionOrder = null;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public r(@NotNull com.disney.wdpro.park.dashboard.i iVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.dash.couchbase.t tVar, @NotNull com.disney.wdpro.park.tutorial.p pVar, @NotNull com.disney.wdpro.dash.couchbase.d dVar, @NotNull com.disney.wdpro.park.braze.c cVar, @NotNull com.disney.wdpro.park.analytics.f fVar, @Nullable com.disney.wdpro.park.dashboard.sources.g gVar, @NotNull kotlinx.coroutines.l0 l0Var, @NotNull com.disney.wdpro.dash.userEvent.h hVar, @NotNull com.disney.wdpro.support.video.a0 a0Var, @NotNull k kVar2, @NotNull Optional<com.disney.wdpro.dash.dash_secure.k> optional) {
        Intrinsics.checkNotNullParameter(iVar, "cardsProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authMgr");
        Intrinsics.checkNotNullParameter(tVar, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(pVar, "tutorialUtils");
        Intrinsics.checkNotNullParameter(dVar, "appLifecycleState");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(hVar, "userEventManager");
        Intrinsics.checkNotNullParameter(a0Var, "videoPlayerDelegate");
        Intrinsics.checkNotNullParameter(kVar2, "dashboardSources");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        this.cardsProvider = iVar;
        this.analyticsHelper = kVar;
        this.authMgr = authenticationManager;
        this.performanceTrackingUtil = tVar;
        this.tutorialUtils = pVar;
        this.appLifecycleState = dVar;
        this.brazeHelper = cVar;
        this.analyticsUtil = fVar;
        this.dashboardHeaderDelegate = gVar;
        this.coroutineDispatcher = l0Var;
        this.userEventManager = hVar;
        this.dashboardSources = kVar2;
        this.dashSecureManager = optional;
        this.navigateWithDeepLink = new com.disney.wdpro.commons.livedata.b<>();
        this.cache = new LinkedHashMap();
        this.dashboardCardsSnapshotForImpressions = new AtomicReference<>(CollectionsKt.emptyList());
        this._privateDBChange = new androidx.lifecycle.r0<>();
        if (gVar != null) {
            gVar.b();
        }
        this.headerDetails = new com.disney.wdpro.park.dashboard.sources.u.LegacyHeader(false);
        this.dashSecureListener = new d();
        if (gVar != null) {
            gVar.g();
        }
        a0Var.a(true);
        kotlinx.coroutines.i.d(s1.a(this), l0Var, (kotlinx.coroutines.r0) null, new a(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(com.disney.wdpro.park.dashboard.sources.u headerDetails) {
        String contentId;
        List<String> listA;
        ThemeableHeaderDetails detailsData = headerDetails.getDetailsData();
        if (detailsData != null && (contentId = detailsData.getContentId()) != null && (!StringsKt.isBlank(contentId)) && (listA = detailsData.a()) != null && (!listA.isEmpty())) {
            com.disney.wdpro.park.analytics.f.e(this.analyticsUtil, 0, detailsData.getContentId(), detailsData.a(), 1, null);
        }
        if (Intrinsics.areEqual(headerDetails, this.headerDetails)) {
            return;
        }
        this.headerDetails = headerDetails;
    }

    private final Pair<CardItem.Module, CardItem.Template> S(CardItem item) {
        return new Pair<>(item.getModuleId(), item.getTemplateType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardViewItem<?> U(CardItem item) {
        Pair<CardItem.Module, CardItem.Template> pairS = S(item);
        CardViewItem<? extends CardItem> cardViewItem = this.cache.get(pairS);
        boolean zIsAnimationPlayed = cardViewItem != null ? cardViewItem.isAnimationPlayed() : false;
        CardViewItem<? extends CardItem> cardViewItemNewInstance = cardViewItem == null ? CardViewItem.Companion.newInstance(item) : CardViewItem.Companion.copyInstance(item, cardViewItem);
        cardViewItemNewInstance.setAnimationPlayed(zIsAnimationPlayed);
        this.cache.put(pairS, cardViewItemNewInstance);
        return cardViewItemNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.park.dashboard.sources.u W(r rVar, com.disney.wdpro.park.dashboard.sources.u uVar) {
        kotlinx.coroutines.i.d(s1.a(rVar), rVar.coroutineDispatcher, (kotlinx.coroutines.r0) null, rVar.new f(uVar, null), 2, (Object) null);
        Intrinsics.checkNotNullExpressionValue(uVar, "also(...)");
        return uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean X(CardItem card) {
        Map impressionTrackingAnalytics;
        ShowcaseSmallCardItem showcaseSmallCardItem = card instanceof ShowcaseSmallCardItem ? (ShowcaseSmallCardItem) card : null;
        return (showcaseSmallCardItem == null || (impressionTrackingAnalytics = showcaseSmallCardItem.getImpressionTrackingAnalytics()) == null || !impressionTrackingAnalytics.containsKey(com.disney.wdpro.park.analytics.a.TRACK_DASHBOARD)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    public final void Z(int firstVisiblePosition, int lastVisiblePosition) {
        List<String> listD;
        String str;
        String str2;
        if (firstVisiblePosition == -1 || lastVisiblePosition == -1 || firstVisiblePosition > lastVisiblePosition) {
            return;
        }
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        if (gVar != null && (listD = gVar.d()) != null && (str = (String) CollectionsKt.firstOrNull(listD)) != null) {
            if (StringsKt.isBlank(str) || (str2 = this.trackCardsImpressionOrder) == null || StringsKt.contains$default(str2, str, false, 2, (Object) null)) {
                str = null;
            }
            if (str != null) {
                StringBuilder sb = new StringBuilder();
                StringsKt.append(sb, new Object[]{"0:", str, ',', this.trackCardsImpressionOrder});
                this.trackCardsImpressionOrder = sb.toString();
            }
        }
        List<CardItem> list = this.dashboardCardsSnapshotForImpressions.get();
        if (list.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNull(list);
        int iMin = Math.min(lastVisiblePosition, CollectionsKt.getLastIndex(list));
        if (firstVisiblePosition > iMin || firstVisiblePosition > iMin) {
            return;
        }
        while (true) {
            for (String str3 : this.analyticsUtil.r(list.get(firstVisiblePosition).getDynamicModuleId())) {
                String string = this.trackCardsImpressionOrder;
                if (string == null) {
                    StringBuilder sb2 = new StringBuilder();
                    StringsKt.append(sb2, new Object[]{Integer.valueOf(firstVisiblePosition + 1), ':', str3});
                    string = sb2.toString();
                } else {
                    if (!StringsKt.contains$default(string, str3, false, 2, (Object) null)) {
                        StringBuilder sb3 = new StringBuilder();
                        StringsKt.append(sb3, new Object[]{string, ',', Integer.valueOf(firstVisiblePosition + 1), ':', str3});
                        string = sb3.toString();
                    }
                    if (string == null) {
                        StringBuilder sb4 = new StringBuilder();
                        StringsKt.append(sb4, new Object[]{Integer.valueOf(firstVisiblePosition + 1), ':', str3});
                        string = sb4.toString();
                    }
                }
                this.trackCardsImpressionOrder = string;
            }
            if (firstVisiblePosition == iMin) {
                return;
            } else {
                firstVisiblePosition++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(r rVar, com.disney.wdpro.dash.dash_secure.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        kVar.c(rVar.dashSecureListener);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public final void l0(List<? extends CardViewItem<?>> cardViewItems, CardItem card, int position) {
        String imageRef;
        Map impressionTrackingAnalytics;
        LinkedHashMap linkedHashMap;
        if (card instanceof PhotoPassCardItem) {
            imageRef = "Personal Photo";
        } else if (card instanceof ImageCardItem) {
            ImageDefinition imageDefinition = ((ImageCardItem) card).getImageDefinition();
            if (imageDefinition != null) {
                imageRef = imageDefinition.getImageRef();
            } else {
                imageRef = null;
            }
        } else if (card instanceof Inline2ButtonCardItem) {
            ImageDefinition imageDefinition2 = ((Inline2ButtonCardItem) card).getImageDefinition();
            if (imageDefinition2 != null) {
                imageRef = imageDefinition2.getImageRef();
            } else {
                imageRef = null;
            }
        } else if (card instanceof ShowcaseBaseCardItem) {
            ImageDefinition imageDefinition3 = ((ShowcaseBaseCardItem) card).getImageDefinition();
            if (imageDefinition3 != null) {
                imageRef = imageDefinition3.getImageRef();
            } else {
                imageRef = null;
            }
        } else if (card instanceof TitleAndIconCardItem) {
            imageRef = ((TitleAndIconCardItem) card).getImageDefinition().getImageRef();
        } else {
            imageRef = null;
        }
        String lastPathSegment = imageRef != null ? Uri.parse(imageRef).getLastPathSegment() : null;
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "Dashboard"), TuplesKt.to("assetid", lastPathSegment), TuplesKt.to(com.disney.wdpro.park.analytics.a.TILES, (position + 1) + ":" + card.getModuleId().getAnalyticsName())});
        if (card instanceof ShowcaseBaseCardItem) {
            impressionTrackingAnalytics = ((ShowcaseBaseCardItem) card).getImpressionTrackingAnalytics();
        } else if (card instanceof ShowcaseSmallCardItem) {
            impressionTrackingAnalytics = ((ShowcaseSmallCardItem) card).getImpressionTrackingAnalytics();
        } else {
            impressionTrackingAnalytics = card instanceof TitleAndIconCardItem ? ((TitleAndIconCardItem) card).getImpressionTrackingAnalytics() : MapsKt.emptyMap();
        }
        int i2 = 0;
        for (Object obj : cardViewItems) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CardItem.Module module = CardItem.Module.RESORT_RESERVATION;
            if (Intrinsics.areEqual(module.getId(), ((CardViewItem) obj).getCardItem().getModuleId().getId())) {
                mapMutableMapOf.put("s.list1", i3 + ":" + this.analyticsUtil.r(module.getId()));
            }
            i2 = i3;
        }
        if (!Intrinsics.areEqual(CardItem.Module.RESORT_RESERVATION.getId(), card.getModuleId().getId())) {
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            String str = com.disney.wdpro.park.analytics.a.ACTION_TILE_VIEW + card.getModuleId().getAnalyticsName();
            if (impressionTrackingAnalytics != null) {
                Map mapPlus = MapsKt.plus(mapMutableMapOf, impressionTrackingAnalytics);
                mapMutableMapOf = new LinkedHashMap();
                for (Map.Entry entry : mapPlus.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), com.disney.wdpro.park.analytics.a.BRAZE_CONTENT_CARD)) {
                        mapMutableMapOf.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            kVar.b(str, mapMutableMapOf);
            return;
        }
        if (this.isResortTrackActionSent) {
            return;
        }
        this.isResortTrackActionSent = true;
        com.disney.wdpro.analytics.k kVar2 = this.analyticsHelper;
        String analyticsName = card.getModuleId().getAnalyticsName();
        if (impressionTrackingAnalytics != null) {
            Map mapPlus2 = MapsKt.plus(mapMutableMapOf, impressionTrackingAnalytics);
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : mapPlus2.entrySet()) {
                if (!Intrinsics.areEqual(entry2.getKey(), com.disney.wdpro.park.analytics.a.BRAZE_CONTENT_CARD) && !Intrinsics.areEqual(entry2.getKey(), com.disney.wdpro.park.analytics.a.TRACK_DASHBOARD) && !Intrinsics.areEqual(entry2.getKey(), com.disney.wdpro.park.analytics.a.TILES)) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
        } else {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry3 : mapMutableMapOf.entrySet()) {
                if (!Intrinsics.areEqual(entry3.getKey(), com.disney.wdpro.park.analytics.a.TRACK_DASHBOARD) && !Intrinsics.areEqual(entry3.getKey(), com.disney.wdpro.park.analytics.a.TILES)) {
                    linkedHashMap.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        kVar2.b(analyticsName, linkedHashMap);
    }

    @NotNull
    public androidx.lifecycle.m0<List<CardViewItem<?>>> T() {
        return androidx.lifecycle.i.c(this.coroutineDispatcher, 0L, new c(null), 2, (Object) null);
    }

    @NotNull
    public androidx.lifecycle.m0<com.disney.wdpro.park.dashboard.sources.u> V() {
        androidx.lifecycle.r0<com.disney.wdpro.park.dashboard.sources.u> r0VarA;
        androidx.lifecycle.m0<com.disney.wdpro.park.dashboard.sources.u> m0VarG;
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        return (gVar == null || (r0VarA = gVar.a()) == null || (m0VarG = q1.g(r0VarA, new Function1() { // from class: com.disney.wdpro.park.dashboard.o
            public final Object invoke(Object obj) {
                return r.W(this.a, (com.disney.wdpro.park.dashboard.sources.u) obj);
            }
        })) == null) ? new androidx.lifecycle.r0() : m0VarG;
    }

    @NotNull
    public androidx.lifecycle.m0<p0> Y() {
        return this.cardsProvider.d();
    }

    @NotNull
    public com.disney.wdpro.commons.livedata.b<NavigateDeepLinkData> b0() {
        return this.navigateWithDeepLink;
    }

    public void f0() {
        this.isResortTrackActionSent = false;
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        if (gVar != null) {
            gVar.f();
        }
    }

    public void g0(@NotNull List<? extends CardViewItem<?>> cardViewItems) {
        Object next;
        Intrinsics.checkNotNullParameter(cardViewItems, "cardViewItems");
        Iterator<T> it = cardViewItems.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CardViewItem) next).getCardItem().getModuleId() != CardItem.Module.ONBOARDING);
        OnboardingCardViewItem onboardingCardViewItem = (CardViewItem) next;
        if (onboardingCardViewItem != null) {
            onboardingCardViewItem.setActionDone(true);
        }
    }

    @NotNull
    public androidx.lifecycle.m0<Unit> h0() {
        return this._privateDBChange;
    }

    @Override // com.disney.wdpro.park.dashboard.l
    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics, @NotNull Set<String> forceAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        if (action instanceof Action.DeepLink) {
            Action.DeepLink deepLink = (Action.DeepLink) action;
            this.navigateWithDeepLink.setValue(new NavigateDeepLinkData(deepLink.getUrl(), deepLink.getContent()));
        }
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new e(analytics, this, forceAnalyticsKeys, null), 2, (Object) null);
    }

    @NotNull
    public androidx.lifecycle.m0<ThemeableHeaderProfileDetails> i0() {
        androidx.lifecycle.r0<ThemeableHeaderProfileDetails> r0VarC;
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        return (gVar == null || (r0VarC = gVar.c()) == null) ? new androidx.lifecycle.r0() : r0VarC;
    }

    @Override // com.disney.wdpro.park.dashboard.l
    public boolean isOnProperty() {
        return this.cardsProvider.isOnProperty();
    }

    public void j0(int firstVisiblePosition, int lastVisiblePosition) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new h(firstVisiblePosition, lastVisiblePosition, null), 2, (Object) null);
    }

    public void k0(@NotNull List<? extends CardViewItem<? extends CardItem>> cardViewItems) {
        Intrinsics.checkNotNullParameter(cardViewItems, "cardViewItems");
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new i(cardViewItems, null), 2, (Object) null);
    }

    public void m0(int firstVisiblePosition, int lastVisiblePosition) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new j(firstVisiblePosition, lastVisiblePosition, null), 2, (Object) null);
    }

    protected void onCleared() {
        super.onCleared();
        this.dashboardCardsSnapshotForImpressions.set(CollectionsKt.emptyList());
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        if (gVar != null) {
            gVar.e();
        }
        Optional<com.disney.wdpro.dash.dash_secure.k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.m
            public final Object invoke(Object obj) {
                return r.d0(this.a, (com.disney.wdpro.dash.dash_secure.k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.dashboard.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                r.e0(function1, obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void pause() throws NoWhenBranchMatchedException {
        this.cardsProvider.c();
        this.performanceTrackingUtil.c();
        Iterator<T> it = this.cache.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                this.analyticsCardsOrderString = null;
                return;
            }
            CardViewItem cardViewItem = (CardViewItem) it.next();
            ImpressionTrackCardViewItem impressionTrackCardViewItem = cardViewItem instanceof ImpressionTrackCardViewItem ? (ImpressionTrackCardViewItem) cardViewItem : null;
            if (impressionTrackCardViewItem != null) {
                impressionTrackCardViewItem.setViewed(false);
            }
        }
    }

    public void refresh() {
        this.performanceTrackingUtil.t();
        this.cardsProvider.b(this.appLifecycleState.getFromBackground() || this.tutorialUtils.b());
        com.disney.wdpro.park.dashboard.sources.g gVar = this.dashboardHeaderDelegate;
        if (gVar != null) {
            gVar.f();
        }
    }
}
