package com.disney.wdpro.park.morescreen;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FeatureBadgeConfig;
import com.disney.wdpro.facility.model.FeatureMenuItem;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSection;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.badging.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import oo.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;
import s40.FeatureMenuHeader;
import s40.MoreMenuHeader;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\n\b'\u0018\u0000 £\u00012\u00020\u0001:\u0001bBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00182\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J=\u0010)\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b.\u0010/J?\u00103\u001a\u00020!2\u0012\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015002\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00150\u00152\u0006\u00102\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u00104Js\u0010A\u001a\u00020\u001e2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010=\u001a\u0002052\b\b\u0002\u0010>\u001a\u00020\u00182\u0016\u0010@\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000105\u0012\u0006\u0012\u0004\u0018\u0001050?H\u0002¢\u0006\u0004\bA\u0010BJi\u0010F\u001a\u00020\u001e2\u0006\u00106\u001a\u0002052\u0006\u0010C\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\u0006\u0010;\u001a\u0002052\u0006\u0010E\u001a\u00020D2\u0006\u0010<\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010=\u001a\u0002052\u0016\u0010@\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000105\u0012\u0006\u0012\u0004\u0018\u0001050?H\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u0002052\u0006\u0010J\u001a\u0002052\u0006\u00108\u001a\u000205H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020\u00182\b\u00102\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u0002052\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u0002092\u0006\u0010J\u001a\u0002052\b\u0010S\u001a\u0004\u0018\u000105H&¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u001bH&¢\u0006\u0004\bW\u0010NJ\u0015\u0010Z\u001a\u00020!2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020!2\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\b\u0012\u0004\u0012\u00020a0`H\u0016¢\u0006\u0004\bb\u0010cJ+\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00150d2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020!H\u0094@¢\u0006\u0004\bg\u0010/JW\u0010l\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\u000e\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00152\b\u0010i\u001a\u0004\u0018\u0001052\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001d2\u000e\u0010k\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001d2\u0006\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010p\u001a\u0002052\b\u0010o\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u0002052\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bt\u0010uJ-\u0010w\u001a\u00020v2\u0006\u0010:\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u0018¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020!H\u0016¢\u0006\u0004\by\u0010zJ\u0011\u0010{\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\b{\u0010|J$\u0010\u007f\u001a\u00020\u00182\u0006\u0010}\u001a\u0002052\n\b\u0002\u0010~\u001a\u0004\u0018\u000105H\u0004¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0081\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0082\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0083\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0084\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0085\u0001R\u001d\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0086\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0087\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0090\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010.R\u0018\u0010\u0091\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010.R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0097\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010.R\u0018\u0010\u0098\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010.R9\u0010\u009b\u0001\u001a\u0012\u0012\u0004\u0012\u000205\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010¡\u0001R\u0019\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010¢\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/disney/wdpro/park/morescreen/c;", "Lr40/a;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Loo/o;", "moreFeatureMenuRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "Lim0/a;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Loo/j;", "experienceRepository", "Lkotlinx/coroutines/l0;", "asyncCoroutineDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/a;Loo/o;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/api/DasApi;Lim0/a;Loo/j;Lkotlinx/coroutines/l0;)V", "", "Lcom/disney/wdpro/facility/model/FeatureMenuSection;", "sections", "", "K", "(Ljava/util/List;)Z", "Lcom/disney/wdpro/facility/model/FeatureMenuItem;", "tileItem", "", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "items", "isRow", "", "w", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;Ljava/util/List;Z)V", "Lr40/c;", "featureTileSection", "asyncTiles", "notificationFeatureFlag", "hasNotificationCenterTile", "J", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;Lr40/c;Ljava/util/List;ZZ)V", "actionItems", "v", "(Ljava/util/List;Lcom/disney/wdpro/facility/model/FeatureMenuItem;)V", "I", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/d0;", "featuresFlow", "item", "S", "(Lpo0/d0;Ljava/util/List;Lcom/disney/wdpro/facility/model/FeatureMenuItem;)V", "", "title", "tileId", "icon", "Landroid/content/Intent;", "intent", "contentDescription", "loginCheck", "analyticsText", "withSharedElementTransition", "", "actionAnalytics", "A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Ljava/lang/String;ZLandroid/content/Context;Ljava/lang/String;ZLjava/util/Map;)Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "rowId", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "builderIntentNavigationEntry", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;ZLandroid/content/Context;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "x", "(Ljava/lang/String;)Ljava/lang/String;", "id", "E", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "L", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;)Z", "", "messageCount", "y", "(I)Ljava/lang/String;", "url", "H", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "featureMenuItem", "R", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "P", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Q", "(Lcom/disney/wdpro/support/badging/u;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "a", "()Lcom/disney/wdpro/dash/g;", "Lpo0/i;", "e", "(Ljava/util/List;)Lpo0/i;", "N", "rows", "headerTitle", "asyncRows", "allMenuItems", "F", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/FeatureMenuHeader;", "header", "b", "(Lcom/disney/wdpro/facility/model/FeatureMenuHeader;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;", "signOut", "c", "(Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "G", "(Landroid/content/Intent;Landroid/content/Context;ZZ)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "d", "()V", "C", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "minAppVersion", "maxAppVersion", "M", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/a;", "Loo/o;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "Lim0/a;", "Loo/j;", "Lkotlinx/coroutines/l0;", "Lzm/a;", "featureFlagDataHandler", "Lzm/a;", "D", "()Lzm/a;", "setFeatureFlagDataHandler", "(Lzm/a;)V", "chatWithUsMessageCount", "photoPassMessageCount", "featureMenu", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "Lcom/disney/wdpro/facility/model/FeatureBadgeConfig;", "badgeConfig", "Lcom/disney/wdpro/facility/model/FeatureBadgeConfig;", "brazeNotificationCount", "notificationCenterMessageCount", "", "", "lastEvent", "Ljava/util/Map;", "getLastEvent", "()Ljava/util/Map;", "setLastEvent", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/support/badging/u;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMoreFeatureItemsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,697:1\n1761#2,2:698\n1761#2,3:700\n1761#2,3:703\n1763#2:706\n1573#2:708\n1604#2,3:709\n1193#2,2:712\n1267#2,4:714\n1607#2:718\n1761#2,3:719\n1869#2,2:722\n774#2:724\n865#2,2:725\n1056#2:727\n1#3:707\n*S KotlinDebug\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider\n*L\n185#1:698,2\n186#1:700,3\n187#1:703,3\n185#1:706\n399#1:708\n399#1:709,3\n402#1:712,2\n402#1:714,4\n399#1:718\n431#1:719,3\n433#1:722,2\n394#1:724\n394#1:725,2\n395#1:727\n*E\n"})
public abstract class c implements r40.a {

    @NotNull
    public static final String AR_CAMERA = "ar_camera";

    @NotNull
    public static final String CHAT_WITH_US_ID = "chat_with_us";

    @NotNull
    public static final String COLLECTIBLE_UI = "collectible-ui";

    @NotNull
    public static final String FDS_ID = "disability_access_service_tile";
    public static final int HEXADECIMAL_RADIX = 16;

    @NotNull
    public static final String HKDL_BRAZE_NOTIFICATION_TILE_ID = "notification-center";

    @NotNull
    public static final String HKDL_FLUTTER_NOTIFICATION_TILE_ID = "notification_center";

    @NotNull
    public static final String LINK_TO_ACCOUNT = "link_to_account";

    @NotNull
    public static final String MAGIC_AR = "magic_ar";
    public static final int MILLISECONDS_PER_DAY = 86400000;

    @NotNull
    public static final String MOBILE_FOOD_ORDERS = "mobile_food_orders";

    @NotNull
    public static final String NOTIFICATIONS = "notifications";

    @NotNull
    public static final String PHOTOS = "photos";

    @NotNull
    public static final String PLAY_DISNEY_PARKS = "play_disney_parks";

    @NotNull
    public static final String RESORT_HOTEL = "resort_hotel";

    @NotNull
    public static final String TICKETS_AND_PASSES = "tickets_and_passes";

    @NotNull
    public static final String VIRTUAL_QUEUES = "virtual_queues";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final l0 asyncCoroutineDispatcher;

    @Nullable
    private AuthenticationManager authenticationManager;

    @Nullable
    private FeatureBadgeConfig badgeConfig;

    @Nullable
    private u badgeCounterViewModel;
    private int brazeNotificationCount;
    private int chatWithUsMessageCount;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasApi dasApi;

    @NotNull
    private final j experienceRepository;

    @Inject
    public zm.a featureFlagDataHandler;

    @Nullable
    private FeatureMenuModule featureMenu;

    @NotNull
    private final im0.a<ItineraryCacheApiClient> itineraryCacheApiClient;

    @Nullable
    private Map<String, Object> lastEvent;

    @NotNull
    private final oo.o moreFeatureMenuRepository;
    private int notificationCenterMessageCount;
    private int photoPassMessageCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/park/morescreen/c$a;", "", "<init>", "()V", "", "tileId", "", "a", "(Ljava/lang/String;)Z", "", "HEXADECIMAL_RADIX", "I", "CHAT_WITH_US_ID", "Ljava/lang/String;", "FDS_ID", "PHOTOS", "MOBILE_FOOD_ORDERS", "TICKETS_AND_PASSES", "LINK_TO_ACCOUNT", "MAGIC_AR", "PLAY_DISNEY_PARKS", "RESORT_HOTEL", "VIRTUAL_QUEUES", "AR_CAMERA", "NOTIFICATIONS", "HKDL_FLUTTER_NOTIFICATION_TILE_ID", "HKDL_BRAZE_NOTIFICATION_TILE_ID", "COLLECTIBLE_UI", "MILLISECONDS_PER_DAY", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean a(@Nullable String tileId) {
            return Intrinsics.areEqual(tileId, c.HKDL_FLUTTER_NOTIFICATION_TILE_ID) || Intrinsics.areEqual(tileId, c.HKDL_BRAZE_NOTIFICATION_TILE_ID);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lpo0/j;", "", "Lr40/c;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1", f = "GenericMoreFeatureItemsProvider.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {113, 171, 181}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "featureTileSections", "asyncTiles", "allMenuItemsOrder", "updateSections", "featuresFlow", "notificationFeatureFlag", "hasNotificationCenterTile", "$this$flow", "featureTileSections", "asyncTiles", "allMenuItemsOrder", "updateSections", "featuresFlow", "notificationFeatureFlag", "hasNotificationCenterTile"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nGenericMoreFeatureItemsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,697:1\n1869#2:698\n1869#2,2:699\n1869#2,2:702\n1870#2:704\n1#3:701\n*S KotlinDebug\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1\n*L\n128#1:698\n140#1:699,2\n162#1:702,2\n128#1:704\n*E\n"})
    static final class b extends SuspendLambda implements Function2<po0.j<? super List<? extends r40.c>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<FeatureMenuSection> $sections;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.morescreen.GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1$1", f = "GenericMoreFeatureItemsProvider.kt", i = {}, l = {114, 116, 117, 118}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x006c  */
            /* JADX WARN: Code duplicated, block: B:27:0x0080  */
            /* JADX WARN: Code duplicated, block: B:30:0x008c  */
            /* JADX WARN: Code duplicated, block: B:34:0x009c  */
            /* JADX WARN: Code duplicated, block: B:36:0x009f  */
            /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
            /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
            
                if (r10 == r0) goto L44;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
            
                if (r10 == r0) goto L44;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
            
                if (r10 == r0) goto L44;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                c cVar;
                int iIntValue;
                c cVar2;
                u uVar;
                int iIntValue2;
                c cVar3;
                u uVar2;
                Integer num;
                Integer num2;
                int iIntValue3;
                c cVar4;
                u uVar3;
                Object objM;
                c cVar5;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int iIntValue4 = 0;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    cVar = this.this$0;
                    u uVar4 = cVar.badgeCounterViewModel;
                    if (uVar4 != null) {
                        this.L$0 = cVar;
                        this.label = 1;
                        obj = uVar4.M("BADGE_IN_LIVE_CHAT", this);
                    } else {
                        iIntValue = 0;
                        cVar.chatWithUsMessageCount = iIntValue;
                        cVar2 = this.this$0;
                        uVar = cVar2.badgeCounterViewModel;
                        if (uVar != null) {
                            this.L$0 = cVar2;
                            this.label = 2;
                            obj = uVar.M("BADGE_IN_VPW", this);
                        } else {
                            iIntValue2 = 0;
                            cVar2.photoPassMessageCount = iIntValue2;
                            cVar3 = this.this$0;
                            uVar2 = cVar3.badgeCounterViewModel;
                            if (uVar2 == null) {
                                num = null;
                                if (num != null) {
                                }
                                if (num2 != null) {
                                    iIntValue3 = num2.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                cVar3.brazeNotificationCount = iIntValue3;
                                cVar4 = this.this$0;
                                uVar3 = cVar4.badgeCounterViewModel;
                                if (uVar3 != null) {
                                    this.L$0 = cVar4;
                                    this.label = 4;
                                    objM = uVar3.M("BADGE_IN_NOTIFICATION_CENTER", this);
                                    if (objM != coroutine_suspended) {
                                        obj = objM;
                                        cVar5 = cVar4;
                                        iIntValue4 = ((Number) obj).intValue();
                                        cVar4 = cVar5;
                                    }
                                }
                                cVar4.notificationCenterMessageCount = iIntValue4;
                                return Unit.INSTANCE;
                            }
                            this.L$0 = cVar3;
                            this.label = 3;
                            obj = uVar2.M("BADGE_IN_ASYNC_MESSAGES", this);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    cVar = (c) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        cVar2 = (c) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        iIntValue2 = ((Number) obj).intValue();
                        cVar2.photoPassMessageCount = iIntValue2;
                        cVar3 = this.this$0;
                        uVar2 = cVar3.badgeCounterViewModel;
                        if (uVar2 == null) {
                            num = null;
                            if (num != null) {
                            }
                            if (num2 != null) {
                                iIntValue3 = num2.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            cVar3.brazeNotificationCount = iIntValue3;
                            cVar4 = this.this$0;
                            uVar3 = cVar4.badgeCounterViewModel;
                            if (uVar3 != null) {
                                this.L$0 = cVar4;
                                this.label = 4;
                                objM = uVar3.M("BADGE_IN_NOTIFICATION_CENTER", this);
                                if (objM != coroutine_suspended) {
                                    obj = objM;
                                    cVar5 = cVar4;
                                }
                            }
                            cVar4.notificationCenterMessageCount = iIntValue4;
                            return Unit.INSTANCE;
                        }
                        this.L$0 = cVar3;
                        this.label = 3;
                        obj = uVar2.M("BADGE_IN_ASYNC_MESSAGES", this);
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        cVar3 = (c) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        num = (Integer) obj;
                        num2 = num != null ? num : null;
                        if (num2 != null) {
                            iIntValue3 = num2.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        cVar3.brazeNotificationCount = iIntValue3;
                        cVar4 = this.this$0;
                        uVar3 = cVar4.badgeCounterViewModel;
                        if (uVar3 != null) {
                            this.L$0 = cVar4;
                            this.label = 4;
                            objM = uVar3.M("BADGE_IN_NOTIFICATION_CENTER", this);
                            if (objM != coroutine_suspended) {
                                obj = objM;
                                cVar5 = cVar4;
                            }
                            return coroutine_suspended;
                        }
                        cVar4.notificationCenterMessageCount = iIntValue4;
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cVar5 = (c) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                iIntValue4 = ((Number) obj).intValue();
                cVar4 = cVar5;
                cVar4.notificationCenterMessageCount = iIntValue4;
                return Unit.INSTANCE;
                iIntValue = ((Number) obj).intValue();
                cVar.chatWithUsMessageCount = iIntValue;
                cVar2 = this.this$0;
                uVar = cVar2.badgeCounterViewModel;
                if (uVar != null) {
                    this.L$0 = cVar2;
                    this.label = 2;
                    obj = uVar.M("BADGE_IN_VPW", this);
                } else {
                    iIntValue2 = 0;
                    cVar2.photoPassMessageCount = iIntValue2;
                    cVar3 = this.this$0;
                    uVar2 = cVar3.badgeCounterViewModel;
                    if (uVar2 == null) {
                        num = null;
                        if (num != null) {
                        }
                        if (num2 != null) {
                            iIntValue3 = num2.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        cVar3.brazeNotificationCount = iIntValue3;
                        cVar4 = this.this$0;
                        uVar3 = cVar4.badgeCounterViewModel;
                        if (uVar3 != null) {
                            this.L$0 = cVar4;
                            this.label = 4;
                            objM = uVar3.M("BADGE_IN_NOTIFICATION_CENTER", this);
                            if (objM != coroutine_suspended) {
                                obj = objM;
                                cVar5 = cVar4;
                                iIntValue4 = ((Number) obj).intValue();
                                cVar4 = cVar5;
                            }
                        }
                        cVar4.notificationCenterMessageCount = iIntValue4;
                        return Unit.INSTANCE;
                    }
                    this.L$0 = cVar3;
                    this.label = 3;
                    obj = uVar2.M("BADGE_IN_ASYNC_MESSAGES", this);
                }
                return coroutine_suspended;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.c$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.morescreen.GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1$4", f = "GenericMoreFeatureItemsProvider.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nGenericMoreFeatureItemsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,697:1\n1869#2,2:698\n*S KotlinDebug\n*F\n+ 1 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1$4\n*L\n173#1:698,2\n*E\n"})
        static final class C0024b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<List<FeatureMenuItem>> $allMenuItemsOrder;
            final /* synthetic */ List<FeatureMenuItem> $asyncTiles;
            final /* synthetic */ d0<List<r40.c>> $featuresFlow;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ c this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.c$b$b$a */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.morescreen.GenericMoreFeatureItemsProvider$getMoreFeatureItemsSections$1$4$1$1", f = "GenericMoreFeatureItemsProvider.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ List<List<FeatureMenuItem>> $allMenuItemsOrder;
                final /* synthetic */ d0<List<r40.c>> $featuresFlow;
                final /* synthetic */ FeatureMenuItem $tileItem;
                int label;
                final /* synthetic */ c this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(FeatureMenuItem featureMenuItem, c cVar, d0<List<r40.c>> d0Var, List<List<FeatureMenuItem>> list, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.$tileItem = featureMenuItem;
                    this.this$0 = cVar;
                    this.$featuresFlow = d0Var;
                    this.$allMenuItemsOrder = list;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.$tileItem, this.this$0, this.$featuresFlow, this.$allMenuItemsOrder, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (Intrinsics.areEqual(this.$tileItem.getId(), c.FDS_ID)) {
                            c cVar = this.this$0;
                            String minAppVersion = this.$tileItem.getMinAppVersion();
                            Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
                            if (cVar.M(minAppVersion, this.$tileItem.getMaxAppVersion())) {
                                c cVar2 = this.this$0;
                                this.label = 1;
                                obj = cVar2.I(this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.this$0.S(this.$featuresFlow, CollectionsKt.toList(this.$allMenuItemsOrder), this.$tileItem);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0024b(c cVar, List<FeatureMenuItem> list, d0<List<r40.c>> d0Var, List<List<FeatureMenuItem>> list2, Continuation<? super C0024b> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$asyncTiles = list;
                this.$featuresFlow = d0Var;
                this.$allMenuItemsOrder = list2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0024b c0024b = new C0024b(this.this$0, this.$asyncTiles, this.$featuresFlow, this.$allMenuItemsOrder, continuation);
                c0024b.L$0 = obj;
                return c0024b;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    c cVar = this.this$0;
                    this.L$0 = p0Var;
                    this.label = 1;
                    if (cVar.N(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List<FeatureMenuItem> list = this.$asyncTiles;
                c cVar2 = this.this$0;
                d0<List<r40.c>> d0Var = this.$featuresFlow;
                List<List<FeatureMenuItem>> list2 = this.$allMenuItemsOrder;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    i.d(p0Var, (CoroutineContext) null, (r0) null, new a((FeatureMenuItem) it.next(), cVar2, d0Var, list2, null), 3, (Object) null);
                    cVar2 = cVar2;
                    d0Var = d0Var;
                    list2 = list2;
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<? extends FeatureMenuSection> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$sections = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = c.this.new b(this.$sections, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:73:0x0244, code lost:
        
            if (po0.k.x(r1, r5, r19) == r2) goto L74;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            List<FeatureMenuSection> list;
            boolean z;
            boolean z2;
            List<FeatureMenuSection> list2;
            boolean z3;
            boolean z4;
            List list3;
            d0 d0Var;
            List list4;
            List<FeatureMenuSection> listFilterNotNull;
            boolean z5;
            boolean z6;
            s40.c cVar;
            ArrayList arrayList2;
            po0.j jVar = (po0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0Var = c.this.asyncCoroutineDispatcher;
                a aVar = new a(c.this, null);
                this.L$0 = jVar;
                this.label = 1;
                if (i.g(l0Var, aVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                z4 = this.Z$1;
                z3 = this.Z$0;
                d0Var = (d0) this.L$5;
                list2 = (List) this.L$4;
                list4 = (List) this.L$3;
                list3 = (List) this.L$2;
                arrayList = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = SpillingKt.nullOutSpilledVariable(list3);
                this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$5 = SpillingKt.nullOutSpilledVariable(d0Var);
                this.Z$0 = z3;
                this.Z$1 = z4;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            arrayList = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            boolean zA = c.this.D().a(c.NOTIFICATIONS);
            c cVar2 = c.this;
            com.disney.wdpro.dash.g gVarA = cVar2.moreFeatureMenuRepository.a();
            Intrinsics.checkNotNullExpressionValue(gVarA, "getFeatureMenuModule(...)");
            cVar2.featureMenu = (FeatureMenuModule) CollectionsKt.firstOrNull(gVarA);
            c cVar3 = c.this;
            ExperienceInfo.Config configuration = cVar3.experienceRepository.getConfiguration();
            cVar3.badgeConfig = configuration != null ? configuration.getBadgeConfig() : null;
            List<FeatureMenuSection> sections = this.$sections;
            if (sections == null) {
                FeatureMenuModule featureMenuModule = c.this.featureMenu;
                sections = featureMenuModule != null ? featureMenuModule.getSections() : null;
            }
            boolean zK = c.this.K(sections);
            if (sections == null || (listFilterNotNull = CollectionsKt.filterNotNull(sections)) == null) {
                list = sections;
                z = zA;
                z2 = zK;
                Boxing.boxBoolean(arrayList.add(new s40.c(null, null, 3, null)));
            } else {
                c cVar4 = c.this;
                for (FeatureMenuSection featureMenuSection : listFilterNotNull) {
                    List<FeatureMenuItem> tiles = featureMenuSection.getTiles();
                    if (tiles != null) {
                        ArrayList arrayList5 = new ArrayList();
                        String title = featureMenuSection.getTitle();
                        s40.c cVar5 = title != null ? new s40.c(null, new FeatureMenuHeader(title, title), 1, null) : new s40.c(null, null, 3, null);
                        for (FeatureMenuItem featureMenuItem : tiles) {
                            if (cVar4.L(featureMenuItem)) {
                                ArrayList arrayList6 = arrayList5;
                                cVar = cVar5;
                                arrayList2 = arrayList6;
                            } else {
                                Intrinsics.checkNotNull(featureMenuItem);
                                arrayList5.add(featureMenuItem);
                                ArrayList arrayList7 = arrayList5;
                                cVar = cVar5;
                                arrayList2 = arrayList7;
                                cVar4.J(featureMenuItem, cVar, arrayList3, zA, zK);
                            }
                            boolean z7 = zK;
                            s40.c cVar6 = cVar;
                            arrayList5 = arrayList2;
                            cVar5 = cVar6;
                            zK = z7;
                        }
                        z5 = zK;
                        arrayList4.add(arrayList5);
                        arrayList.add(cVar5);
                    } else {
                        sections = sections;
                        z5 = zK;
                    }
                    List<? extends FeatureMenuItem> rows = featureMenuSection.getRows();
                    if (rows != null) {
                        boolean z8 = zA;
                        ArrayList arrayList8 = new ArrayList();
                        String title2 = featureMenuSection.getTitle();
                        List tiles2 = featureMenuSection.getTiles();
                        String str = (tiles2 == null || tiles2.isEmpty()) ? title2 : null;
                        z6 = z8;
                        Iterator<T> it = cVar4.F(rows, str, arrayList3, arrayList8, z8).iterator();
                        while (it.hasNext()) {
                            arrayList.addAll(CollectionsKt.listOf((r40.c) it.next()));
                        }
                        arrayList4.add(arrayList8);
                    } else {
                        z6 = zA;
                    }
                    zA = z6;
                    zK = z5;
                    sections = sections;
                }
                list = sections;
                z = zA;
                z2 = zK;
            }
            d0 d0VarA = s0.a(arrayList);
            l0 l0Var2 = c.this.asyncCoroutineDispatcher;
            C0024b c0024b = new C0024b(c.this, arrayList3, d0VarA, arrayList4, null);
            this.L$0 = jVar;
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(arrayList4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(list);
            this.L$5 = d0VarA;
            this.Z$0 = z;
            this.Z$1 = z2;
            this.label = 2;
            if (i.g(l0Var2, c0024b, this) != coroutine_suspended) {
                list2 = list;
                z3 = z;
                z4 = z2;
                list3 = arrayList3;
                d0Var = d0VarA;
                list4 = arrayList4;
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = SpillingKt.nullOutSpilledVariable(list3);
                this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$5 = SpillingKt.nullOutSpilledVariable(d0Var);
                this.Z$0 = z3;
                this.Z$1 = z4;
                this.label = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(po0.j<? super List<? extends r40.c>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.GenericMoreFeatureItemsProvider", f = "GenericMoreFeatureItemsProvider.kt", i = {}, l = {360}, m = "getUserFDSEligibility", n = {}, s = {}, v = 1)
    static final class C0025c extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0025c(Continuation<? super C0025c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.I(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 GenericMoreFeatureItemsProvider.kt\ncom/disney/wdpro/park/morescreen/GenericMoreFeatureItemsProvider\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n395#2:329\n1#3:330\n*E\n"})
    public static final class d<T> implements Comparator {
        final /* synthetic */ List $items$inlined;
        final /* synthetic */ Map $withOrder$inlined;

        public d(Map map, List list) {
            this.$withOrder$inlined = map;
            this.$items$inlined = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Object objValueOf = this.$withOrder$inlined.get(((ActionItemWithStringIcon) t).getTileId());
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.$items$inlined.size());
            }
            Integer num = (Integer) objValueOf;
            Object objValueOf2 = this.$withOrder$inlined.get(((ActionItemWithStringIcon) t2).getTileId());
            if (objValueOf2 == null) {
                objValueOf2 = Integer.valueOf(this.$items$inlined.size());
            }
            return ComparisonsKt.compareValues(num, (Integer) objValueOf2);
        }
    }

    public c(@NotNull Context context, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull oo.o oVar, @NotNull o oVar2, @NotNull DasApi dasApi, @NotNull im0.a<ItineraryCacheApiClient> aVar2, @NotNull j jVar, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(oVar, "moreFeatureMenuRepository");
        Intrinsics.checkNotNullParameter(oVar2, "crashHelper");
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        Intrinsics.checkNotNullParameter(aVar2, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(l0Var, "asyncCoroutineDispatcher");
        this.context = context;
        this.appVersionUtils = aVar;
        this.moreFeatureMenuRepository = oVar;
        this.crashHelper = oVar2;
        this.dasApi = dasApi;
        this.itineraryCacheApiClient = aVar2;
        this.experienceRepository = jVar;
        this.asyncCoroutineDispatcher = l0Var;
    }

    private final ActionItemWithStringIcon A(String title, String tileId, String icon, Intent intent, String contentDescription, boolean loginCheck, Context context, String analyticsText, boolean withSharedElementTransition, Map<String, String> actionAnalytics) {
        return new ActionItemWithStringIcon(title, null, contentDescription, 0, icon, null, G(intent, context, loginCheck, withSharedElementTransition), analyticsText, tileId, 0, false, 0, actionAnalytics, null, 11818, null);
    }

    static /* synthetic */ ActionItemWithStringIcon B(c cVar, String str, String str2, String str3, Intent intent, String str4, boolean z, Context context, String str5, boolean z2, Map map, int i, Object obj) {
        if (obj == null) {
            return cVar.A(str, str2, str3, intent, str4, z, context, str5, (i & 256) != 0 ? true : z2, map);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMoreActionItemTile");
    }

    private final String E(String id, String icon) {
        if (!Intrinsics.areEqual(id, PLAY_DISNEY_PARKS)) {
            Integer intOrNull = StringsKt.toIntOrNull(icon, 16);
            return String.valueOf(intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : null);
        }
        String string = this.context.getString(z6.more_play_app_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException {
        C0025c c0025c;
        if (continuation instanceof C0025c) {
            c0025c = (C0025c) continuation;
            int i = c0025c.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0025c.label = i - Integer.MIN_VALUE;
            } else {
                c0025c = new C0025c(continuation);
            }
        } else {
            c0025c = new C0025c(continuation);
        }
        Object eligibility = c0025c.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0025c.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(eligibility);
            DasApi dasApi = this.dasApi;
            c0025c.label = 1;
            eligibility = dasApi.getEligibility(c0025c);
            if (eligibility == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(eligibility);
        }
        DasResult.Success success = (DasResult) eligibility;
        if (success instanceof DasResult.Success) {
            return Boxing.boxBoolean(((DasEligibilityResponse) success.getData()).isEligible());
        }
        if (!(success instanceof DasResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new Exception("DAS eligibility check failed: " + ((DasResult.Failure) success).getError()));
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:29:0x0108 A[PHI: r6
  0x0108: PHI (r6v19 java.lang.Integer) = (r6v13 java.lang.Integer), (r6v16 java.lang.Integer) binds: [B:28:0x0106, B:34:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a8  */
    public final void J(FeatureMenuItem tileItem, r40.c featureTileSection, List<FeatureMenuItem> asyncTiles, boolean notificationFeatureFlag, boolean hasNotificationCenterTile) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int iIntValue;
        if (Intrinsics.areEqual(tileItem.getId(), RESORT_HOTEL)) {
            String minAppVersion = tileItem.getMinAppVersion();
            Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
            if (M(minAppVersion, tileItem.getMaxAppVersion())) {
                List<ActionItemWithStringIcon> items = featureTileSection.getItems();
                String title = tileItem.getTitle();
                Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                String accessibilityTitle = tileItem.getAccessibilityTitle();
                Intrinsics.checkNotNullExpressionValue(accessibilityTitle, "getAccessibilityTitle(...)");
                String id = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String icon = tileItem.getIcon();
                Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                String strE = E(id, icon);
                String id2 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                Intent intentH = H(id2, tileItem.getDeeplink());
                boolean zIsNeedsLogin = tileItem.isNeedsLogin();
                Context context = this.context;
                String strX = x(tileItem.getAnalyticsActionName());
                String id3 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                Map analyticsActionData = tileItem.getAnalyticsActionData();
                if (analyticsActionData == null) {
                    analyticsActionData = MapsKt.emptyMap();
                }
                str = "getTitle(...)";
                str4 = "getMinAppVersion(...)";
                Map map = analyticsActionData;
                str3 = "getIcon(...)";
                str2 = "getId(...)";
                items.add(B(this, title, id3, strE, intentH, accessibilityTitle, zIsNeedsLogin, context, strX, false, map, 256, null));
            } else {
                str = "getTitle(...)";
                str2 = "getId(...)";
                str3 = "getIcon(...)";
                str4 = "getMinAppVersion(...)";
            }
        } else {
            str = "getTitle(...)";
            str2 = "getId(...)";
            str3 = "getIcon(...)";
            str4 = "getMinAppVersion(...)";
        }
        Companion companion = INSTANCE;
        boolean z = false;
        if (companion.a(tileItem.getId())) {
            String minAppVersion2 = tileItem.getMinAppVersion();
            Intrinsics.checkNotNullExpressionValue(minAppVersion2, str4);
            if (M(minAppVersion2, tileItem.getMaxAppVersion())) {
                w(tileItem, featureTileSection.getItems(), false);
            }
        }
        if (notificationFeatureFlag && Intrinsics.areEqual(tileItem.getId(), NOTIFICATIONS)) {
            String minAppVersion3 = tileItem.getMinAppVersion();
            Intrinsics.checkNotNullExpressionValue(minAppVersion3, str4);
            if (M(minAppVersion3, tileItem.getMaxAppVersion())) {
                if (hasNotificationCenterTile) {
                    iIntValue = this.brazeNotificationCount;
                } else {
                    Integer numValueOf = Integer.valueOf(this.brazeNotificationCount);
                    if (numValueOf.intValue() == 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        numValueOf = Integer.valueOf(this.notificationCenterMessageCount);
                        if (numValueOf.intValue() == 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                }
                String title2 = tileItem.getTitle();
                str6 = str;
                Intrinsics.checkNotNullExpressionValue(title2, str6);
                String accessibilityTitle2 = tileItem.getAccessibilityTitle();
                String strY = y(iIntValue);
                String icon2 = tileItem.getIcon();
                str5 = str3;
                Intrinsics.checkNotNullExpressionValue(icon2, str5);
                Integer intOrNull = StringsKt.toIntOrNull(icon2, 16);
                String strValueOf = intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : null;
                String id4 = tileItem.getId();
                str7 = str2;
                Intrinsics.checkNotNullExpressionValue(id4, str7);
                IntentNavigationEntry intentNavigationEntryG = G(H(id4, tileItem.getDeeplink()), this.context, tileItem.isNeedsLogin(), false);
                String strX2 = x(tileItem.getAnalyticsActionName());
                String id5 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id5, str7);
                Map analyticsActionData2 = tileItem.getAnalyticsActionData();
                if (analyticsActionData2 == null) {
                    analyticsActionData2 = MapsKt.emptyMap();
                }
                featureTileSection.getItems().add(new ActionItemWithStringIcon(title2, null, accessibilityTitle2, 0, strValueOf, Integer.valueOf(iIntValue), intentNavigationEntryG, strX2, id5, 0, true, 0, analyticsActionData2, strY, 2570, null));
            } else {
                str5 = str3;
                str6 = str;
                str7 = str2;
            }
        } else {
            str5 = str3;
            str6 = str;
            str7 = str2;
        }
        if (Intrinsics.areEqual(tileItem.getId(), PHOTOS)) {
            String minAppVersion4 = tileItem.getMinAppVersion();
            Intrinsics.checkNotNullExpressionValue(minAppVersion4, str4);
            if (M(minAppVersion4, tileItem.getMaxAppVersion())) {
                String title3 = tileItem.getTitle();
                Intrinsics.checkNotNullExpressionValue(title3, str6);
                String accessibilityTitle3 = tileItem.getAccessibilityTitle();
                int i = this.photoPassMessageCount;
                String strY2 = y(i);
                String icon3 = tileItem.getIcon();
                Intrinsics.checkNotNullExpressionValue(icon3, str5);
                Integer intOrNull2 = StringsKt.toIntOrNull(icon3, 16);
                String strValueOf2 = intOrNull2 != null ? String.valueOf((char) intOrNull2.intValue()) : null;
                String id6 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id6, str7);
                IntentNavigationEntry intentNavigationEntryG2 = G(H(id6, tileItem.getDeeplink()), this.context, tileItem.isNeedsLogin(), false);
                String strX3 = x(tileItem.getAnalyticsActionName());
                String id7 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id7, str7);
                Map analyticsActionData3 = tileItem.getAnalyticsActionData();
                if (analyticsActionData3 == null) {
                    analyticsActionData3 = MapsKt.emptyMap();
                }
                featureTileSection.getItems().add(new ActionItemWithStringIcon(title3, null, accessibilityTitle3, 0, strValueOf2, Integer.valueOf(i), intentNavigationEntryG2, strX3, id7, 0, true, 0, analyticsActionData3, strY2, 2570, null));
            }
        }
        if (Intrinsics.areEqual(tileItem.getId(), CHAT_WITH_US_ID)) {
            if (R(tileItem)) {
                String title4 = tileItem.getTitle();
                Intrinsics.checkNotNullExpressionValue(title4, str6);
                String accessibilityTitle4 = tileItem.getAccessibilityTitle();
                int i2 = this.chatWithUsMessageCount;
                String strY3 = y(i2);
                String icon4 = tileItem.getIcon();
                Intrinsics.checkNotNullExpressionValue(icon4, str5);
                Integer intOrNull3 = StringsKt.toIntOrNull(icon4, 16);
                String strValueOf3 = intOrNull3 != null ? String.valueOf((char) intOrNull3.intValue()) : null;
                IntentNavigationEntry intentNavigationEntryC = C();
                String strX4 = x(tileItem.getAnalyticsActionName());
                String id8 = tileItem.getId();
                Intrinsics.checkNotNullExpressionValue(id8, str7);
                Map analyticsActionData4 = tileItem.getAnalyticsActionData();
                if (analyticsActionData4 == null) {
                    analyticsActionData4 = MapsKt.emptyMap();
                }
                featureTileSection.getItems().add(new ActionItemWithStringIcon(title4, null, accessibilityTitle4, 0, strValueOf3, Integer.valueOf(i2), intentNavigationEntryC, strX4, id8, 0, true, 0, analyticsActionData4, strY3, 2570, null));
                z = true;
            }
            AuthenticationManager authenticationManager = this.authenticationManager;
            Boolean boolValueOf = authenticationManager != null ? Boolean.valueOf(authenticationManager.isUserAuthenticated()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                this.lastEvent = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("chatTileDisplayed", Boolean.valueOf(z)), TuplesKt.to("vendomatic.isMoreChatWithUsEnabled", tileItem.getMinAppVersion())});
            }
        }
        if (Intrinsics.areEqual(tileItem.getId(), FDS_ID)) {
            asyncTiles.add(tileItem);
        }
        String minAppVersion5 = tileItem.getMinAppVersion();
        Intrinsics.checkNotNullExpressionValue(minAppVersion5, str4);
        if (!M(minAppVersion5, tileItem.getMaxAppVersion()) || Intrinsics.areEqual(tileItem.getId(), RESORT_HOTEL) || Intrinsics.areEqual(tileItem.getId(), CHAT_WITH_US_ID) || Intrinsics.areEqual(tileItem.getId(), PHOTOS) || Intrinsics.areEqual(tileItem.getId(), FDS_ID) || Intrinsics.areEqual(tileItem.getId(), NOTIFICATIONS) || companion.a(tileItem.getId())) {
            return;
        }
        v(featureTileSection.getItems(), tileItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0017 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final boolean K(List<? extends FeatureMenuSection> sections) {
        List rows;
        List tiles;
        if (sections == null) {
            return false;
        }
        List<? extends FeatureMenuSection> list = sections;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (FeatureMenuSection featureMenuSection : list) {
            if (featureMenuSection != null && (tiles = featureMenuSection.getTiles()) != null) {
                List list2 = tiles;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (INSTANCE.a(((FeatureMenuItem) it.next()).getId())) {
                        }
                    }
                    if (featureMenuSection == null) {
                    }
                } else if (featureMenuSection == null) {
                }
            } else if (featureMenuSection == null && (rows = featureMenuSection.getRows()) != null) {
                List list3 = rows;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (INSTANCE.a(((FeatureMenuItem) it2.next()).getId())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L(FeatureMenuItem item) {
        String id = item != null ? item.getId() : null;
        if (id == null || StringsKt.isBlank(id)) {
            return true;
        }
        String title = item != null ? item.getTitle() : null;
        if (title == null || StringsKt.isBlank(title)) {
            return true;
        }
        String deeplink = item != null ? item.getDeeplink() : null;
        if (deeplink == null || StringsKt.isBlank(deeplink)) {
            return true;
        }
        String icon = item != null ? item.getIcon() : null;
        if (icon == null || StringsKt.isBlank(icon)) {
            return true;
        }
        String minAppVersion = item != null ? item.getMinAppVersion() : null;
        return minAppVersion == null || StringsKt.isBlank(minAppVersion);
    }

    static /* synthetic */ Object O(c cVar, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(d0<List<r40.c>> featuresFlow, List<? extends List<? extends FeatureMenuItem>> items, FeatureMenuItem item) {
        Map mapEmptyMap;
        r40.c hVar;
        Iterable<IndexedValue> iterableWithIndex;
        Iterable iterable = (Iterable) featuresFlow.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            r40.c cVar = (r40.c) obj;
            List list = (List) CollectionsKt.getOrNull(items, i);
            if (list == null || (iterableWithIndex = CollectionsKt.withIndex(list)) == null) {
                mapEmptyMap = null;
            } else {
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
                for (IndexedValue indexedValue : iterableWithIndex) {
                    Pair pair = TuplesKt.to(((FeatureMenuItem) indexedValue.component2()).getId(), Integer.valueOf(indexedValue.component1()));
                    mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                }
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if ((cVar instanceof s40.c) && mapEmptyMap.containsKey(item.getId())) {
                s40.c cVar2 = (s40.c) cVar;
                hVar = new s40.c(T(cVar2.getItems(), this, item, items, mapEmptyMap), cVar2.getHeader());
            } else {
                if ((cVar instanceof s40.h) && mapEmptyMap.containsKey(item.getId())) {
                    s40.h hVar2 = (s40.h) cVar;
                    hVar = new s40.h(T(hVar2.getItems(), this, item, items, mapEmptyMap), hVar2.getHeader());
                }
                arrayList.add(cVar);
                i = i2;
            }
            cVar = hVar;
            arrayList.add(cVar);
            i = i2;
        }
        featuresFlow.setValue(arrayList);
    }

    private static final List<ActionItemWithStringIcon> T(List<ActionItemWithStringIcon> list, c cVar, FeatureMenuItem featureMenuItem, List<? extends List<? extends FeatureMenuItem>> list2, Map<String, Integer> map) {
        cVar.v(list, featureMenuItem);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (map.get(((ActionItemWithStringIcon) obj).getTileId()) != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList(CollectionsKt.sortedWith(arrayList, new d(map, list2)));
    }

    private final void v(List<ActionItemWithStringIcon> actionItems, FeatureMenuItem tileItem) {
        String title = tileItem.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        String accessibilityTitle = tileItem.getAccessibilityTitle();
        Intrinsics.checkNotNullExpressionValue(accessibilityTitle, "getAccessibilityTitle(...)");
        String id = tileItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String icon = tileItem.getIcon();
        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
        String strE = E(id, icon);
        String id2 = tileItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Intent intentH = H(id2, tileItem.getDeeplink());
        boolean zIsNeedsLogin = tileItem.isNeedsLogin();
        Context context = this.context;
        String strX = x(tileItem.getAnalyticsActionName());
        String id3 = tileItem.getId();
        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
        Map analyticsActionData = tileItem.getAnalyticsActionData();
        if (analyticsActionData == null) {
            analyticsActionData = MapsKt.emptyMap();
        }
        actionItems.add(B(this, title, id3, strE, intentH, accessibilityTitle, zIsNeedsLogin, context, strX, false, analyticsActionData, 256, null));
    }

    private final void w(FeatureMenuItem tileItem, List<ActionItemWithStringIcon> items, boolean isRow) {
        String title = tileItem.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        String accessibilityTitle = tileItem.getAccessibilityTitle();
        int i = this.notificationCenterMessageCount;
        String strY = y(i);
        String icon = tileItem.getIcon();
        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
        Integer intOrNull = StringsKt.toIntOrNull(icon, 16);
        String strValueOf = intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : null;
        String id = tileItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        IntentNavigationEntry intentNavigationEntryG = G(H(id, tileItem.getDeeplink()), this.context, tileItem.isNeedsLogin(), isRow);
        String strX = x(tileItem.getAnalyticsActionName());
        String id2 = tileItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Map analyticsActionData = tileItem.getAnalyticsActionData();
        if (this.notificationCenterMessageCount > 0) {
            Intrinsics.checkNotNull(analyticsActionData);
            analyticsActionData.put(com.disney.wdpro.park.analytics.a.NOTIFICATION_COUNT, String.valueOf(this.notificationCenterMessageCount));
        }
        if (analyticsActionData == null) {
            analyticsActionData = MapsKt.emptyMap();
        }
        items.add(new ActionItemWithStringIcon(title, null, accessibilityTitle, 0, strValueOf, Integer.valueOf(i), intentNavigationEntryG, strX, id2, 0, true, 0, analyticsActionData, strY, 2570, null));
    }

    private final String x(String title) {
        return title == null ? "" : title;
    }

    private final String y(int messageCount) {
        String maxText;
        FeatureBadgeConfig featureBadgeConfig = this.badgeConfig;
        String str = null;
        if (featureBadgeConfig != null && (maxText = featureBadgeConfig.getMaxText()) != null) {
            Integer maxCount = featureBadgeConfig.getMaxCount();
            if (messageCount > (maxCount != null ? maxCount.intValue() : 0)) {
                str = maxText;
            }
        }
        return str == null ? "" : str;
    }

    private final ActionItemWithStringIcon z(String title, String rowId, String icon, String contentDescription, IntentNavigationEntry.b builderIntentNavigationEntry, boolean loginCheck, Context context, String analyticsText, Map<String, String> actionAnalytics) {
        builderIntentNavigationEntry.x(v6.tabContainer, context.getString(z6.foundationTransitionName));
        if (loginCheck) {
            builderIntentNavigationEntry.withLoginCheck();
        }
        return new ActionItemWithStringIcon(title, null, contentDescription, 0, icon, null, builderIntentNavigationEntry.m(), analyticsText, rowId, 0, false, 0, actionAnalytics, null, 11816, null);
    }

    @Nullable
    public IntentNavigationEntry C() {
        return null;
    }

    @NotNull
    public final zm.a D() {
        zm.a aVar = this.featureFlagDataHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureFlagDataHandler");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[EDGE_INSN: B:25:0x005d->B:26:0x005f BREAK  A[LOOP:0: B:20:0x0042->B:143:?]] */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x020c  */
    /* JADX WARN: Code duplicated, block: B:80:0x02cc  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public List<r40.c> F(@Nullable List<? extends FeatureMenuItem> rows, @Nullable String headerTitle, @Nullable List<FeatureMenuItem> asyncRows, @Nullable List<FeatureMenuItem> allMenuItems, boolean notificationFeatureFlag) {
        s40.h hVar;
        boolean z;
        Boolean bool;
        FeatureMenuItem featureMenuItem;
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        FeatureMenuItem featureMenuItem2;
        String str5;
        String str6;
        boolean z2;
        int i = 1;
        Boolean bool2 = null;
        if (headerTitle == null) {
            hVar = new s40.h(null, null, 3, null);
        } else if ((!StringsKt.isBlank(headerTitle) ? headerTitle : null) != null) {
            hVar = new s40.h(null, new MoreMenuHeader(headerTitle, headerTitle), 1, null);
        } else {
            hVar = new s40.h(null, null, 3, null);
        }
        s40.h hVar2 = hVar;
        boolean z3 = false;
        if (rows == null) {
            z = false;
            break;
        }
        List<? extends FeatureMenuItem> list = rows;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (INSTANCE.a(((FeatureMenuItem) it.next()).getId())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (rows != null) {
            for (FeatureMenuItem featureMenuItem3 : rows) {
                if (L(featureMenuItem3)) {
                    bool = bool2;
                } else {
                    if (allMenuItems != 0) {
                        allMenuItems.add(featureMenuItem3);
                    }
                    if (Intrinsics.areEqual(featureMenuItem3.getId(), RESORT_HOTEL)) {
                        String minAppVersion = featureMenuItem3.getMinAppVersion();
                        Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
                        if (M(minAppVersion, featureMenuItem3.getMaxAppVersion())) {
                            List<ActionItemWithStringIcon> items = hVar2.getItems();
                            String title = featureMenuItem3.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                            String accessibilityTitle = featureMenuItem3.getAccessibilityTitle();
                            Intrinsics.checkNotNullExpressionValue(accessibilityTitle, "getAccessibilityTitle(...)");
                            String id = featureMenuItem3.getId();
                            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                            String icon = featureMenuItem3.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                            String strE = E(id, icon);
                            String id2 = featureMenuItem3.getId();
                            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                            Intent intentH = H(id2, featureMenuItem3.getDeeplink());
                            boolean zIsNeedsLogin = featureMenuItem3.isNeedsLogin();
                            Context context = this.context;
                            String strX = x(featureMenuItem3.getAnalyticsActionName());
                            featureMenuItem = featureMenuItem3;
                            String id3 = featureMenuItem.getId();
                            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                            Map analyticsActionData = featureMenuItem.getAnalyticsActionData();
                            if (analyticsActionData == null) {
                                analyticsActionData = MapsKt.emptyMap();
                            }
                            obj = RESORT_HOTEL;
                            Map map = analyticsActionData;
                            str2 = "getMinAppVersion(...)";
                            bool = null;
                            str = "getAccessibilityTitle(...)";
                            items.add(B(this, title, id3, strE, intentH, accessibilityTitle, zIsNeedsLogin, context, strX, false, map, 256, null));
                        } else {
                            bool = bool2;
                            featureMenuItem = featureMenuItem3;
                            obj = RESORT_HOTEL;
                            str = "getAccessibilityTitle(...)";
                            str2 = "getMinAppVersion(...)";
                        }
                    } else {
                        bool = bool2;
                        featureMenuItem = featureMenuItem3;
                        obj = RESORT_HOTEL;
                        str = "getAccessibilityTitle(...)";
                        str2 = "getMinAppVersion(...)";
                    }
                    if (Intrinsics.areEqual(featureMenuItem.getId(), COLLECTIBLE_UI) && D().a(COLLECTIBLE_UI)) {
                        String minAppVersion2 = featureMenuItem.getMinAppVersion();
                        Intrinsics.checkNotNullExpressionValue(minAppVersion2, str2);
                        if (M(minAppVersion2, featureMenuItem.getMaxAppVersion())) {
                            List<ActionItemWithStringIcon> items2 = hVar2.getItems();
                            String title2 = featureMenuItem.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title2, "getTitle(...)");
                            String accessibilityTitle2 = featureMenuItem.getAccessibilityTitle();
                            Intrinsics.checkNotNullExpressionValue(accessibilityTitle2, str);
                            String id4 = featureMenuItem.getId();
                            Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                            String icon2 = featureMenuItem.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon2, "getIcon(...)");
                            String strE2 = E(id4, icon2);
                            String id5 = featureMenuItem.getId();
                            Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                            Intent intentH2 = H(id5, featureMenuItem.getDeeplink());
                            boolean zIsNeedsLogin2 = featureMenuItem.isNeedsLogin();
                            Context context2 = this.context;
                            String strX2 = x(featureMenuItem.getAnalyticsActionName());
                            String id6 = featureMenuItem.getId();
                            Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                            Map analyticsActionData2 = featureMenuItem.getAnalyticsActionData();
                            if (analyticsActionData2 == null) {
                                analyticsActionData2 = MapsKt.emptyMap();
                            }
                            str3 = "getIcon(...)";
                            str4 = "getId(...)";
                            items2.add(B(this, title2, id6, strE2, intentH2, accessibilityTitle2, zIsNeedsLogin2, context2, strX2, false, analyticsActionData2, 256, null));
                        } else {
                            str3 = r7;
                            str4 = r10;
                        }
                    } else {
                        str3 = r7;
                        str4 = r10;
                    }
                    Companion companion = INSTANCE;
                    if (companion.a(featureMenuItem.getId())) {
                        String minAppVersion3 = featureMenuItem.getMinAppVersion();
                        Intrinsics.checkNotNullExpressionValue(minAppVersion3, str2);
                        if (M(minAppVersion3, featureMenuItem.getMaxAppVersion())) {
                            featureMenuItem2 = featureMenuItem;
                            w(featureMenuItem2, hVar2.getItems(), true);
                        } else {
                            featureMenuItem2 = featureMenuItem;
                        }
                    } else {
                        featureMenuItem2 = featureMenuItem;
                    }
                    if (notificationFeatureFlag && Intrinsics.areEqual(featureMenuItem2.getId(), NOTIFICATIONS)) {
                        String minAppVersion4 = featureMenuItem2.getMinAppVersion();
                        Intrinsics.checkNotNullExpressionValue(minAppVersion4, str2);
                        if (M(minAppVersion4, featureMenuItem2.getMaxAppVersion())) {
                            int i2 = z ? this.brazeNotificationCount : this.notificationCenterMessageCount;
                            String title3 = featureMenuItem2.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title3, (String) r8);
                            String accessibilityTitle3 = featureMenuItem2.getAccessibilityTitle();
                            String strY = y(i2);
                            String icon3 = featureMenuItem2.getIcon();
                            str5 = str3;
                            Intrinsics.checkNotNullExpressionValue(icon3, str5);
                            Integer intOrNull = StringsKt.toIntOrNull(icon3, 16);
                            String strValueOf = intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : bool;
                            String id7 = featureMenuItem2.getId();
                            str6 = str4;
                            Intrinsics.checkNotNullExpressionValue(id7, str6);
                            IntentNavigationEntry intentNavigationEntryG = G(H(id7, featureMenuItem2.getDeeplink()), this.context, featureMenuItem2.isNeedsLogin(), true);
                            String strX3 = x(featureMenuItem2.getAnalyticsActionName());
                            String id8 = featureMenuItem2.getId();
                            Intrinsics.checkNotNullExpressionValue(id8, str6);
                            Map analyticsActionData3 = featureMenuItem2.getAnalyticsActionData();
                            if (i2 > 0) {
                                Intrinsics.checkNotNull(analyticsActionData3);
                                analyticsActionData3.put(com.disney.wdpro.park.analytics.a.NOTIFICATION_COUNT, String.valueOf(i2));
                            }
                            if (analyticsActionData3 == null) {
                                analyticsActionData3 = MapsKt.emptyMap();
                            }
                            hVar2.getItems().add(new ActionItemWithStringIcon(title3, null, accessibilityTitle3, 0, strValueOf, Integer.valueOf(i2), intentNavigationEntryG, strX3, id8, 0, true, 0, analyticsActionData3, strY, 2570, null));
                        } else {
                            str5 = str3;
                            str6 = str4;
                        }
                    } else {
                        str5 = str3;
                        str6 = str4;
                    }
                    if (Intrinsics.areEqual(featureMenuItem2.getId(), PHOTOS)) {
                        String minAppVersion5 = featureMenuItem2.getMinAppVersion();
                        Intrinsics.checkNotNullExpressionValue(minAppVersion5, str2);
                        if (M(minAppVersion5, featureMenuItem2.getMaxAppVersion())) {
                            String title4 = featureMenuItem2.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title4, (String) r8);
                            String accessibilityTitle4 = featureMenuItem2.getAccessibilityTitle();
                            int i3 = this.photoPassMessageCount;
                            String strY2 = y(i3);
                            String icon4 = featureMenuItem2.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon4, str5);
                            Integer intOrNull2 = StringsKt.toIntOrNull(icon4, 16);
                            String strValueOf2 = intOrNull2 != null ? String.valueOf((char) intOrNull2.intValue()) : bool;
                            String id9 = featureMenuItem2.getId();
                            Intrinsics.checkNotNullExpressionValue(id9, str6);
                            IntentNavigationEntry intentNavigationEntryG2 = G(H(id9, featureMenuItem2.getDeeplink()), this.context, featureMenuItem2.isNeedsLogin(), false);
                            String strX4 = x(featureMenuItem2.getAnalyticsActionName());
                            String id10 = featureMenuItem2.getId();
                            Intrinsics.checkNotNullExpressionValue(id10, str6);
                            Map analyticsActionData4 = featureMenuItem2.getAnalyticsActionData();
                            if (analyticsActionData4 == null) {
                                analyticsActionData4 = MapsKt.emptyMap();
                            }
                            hVar2.getItems().add(new ActionItemWithStringIcon(title4, null, accessibilityTitle4, 0, strValueOf2, Integer.valueOf(i3), intentNavigationEntryG2, strX4, id10, 0, true, 0, analyticsActionData4, strY2, 2570, null));
                        }
                    }
                    if (Intrinsics.areEqual(featureMenuItem2.getId(), CHAT_WITH_US_ID)) {
                        if (R(featureMenuItem2)) {
                            String title5 = featureMenuItem2.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title5, (String) r8);
                            String str7 = featureMenuItem2.getAccessibilityTitle() + ", " + this.chatWithUsMessageCount + " " + this.context.getResources().getQuantityString(y6.more_messages_text, this.chatWithUsMessageCount);
                            int i4 = this.chatWithUsMessageCount;
                            String strY3 = y(i4);
                            String icon5 = featureMenuItem2.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon5, str5);
                            Integer intOrNull3 = StringsKt.toIntOrNull(icon5, 16);
                            String strValueOf3 = intOrNull3 != null ? String.valueOf((char) intOrNull3.intValue()) : bool;
                            IntentNavigationEntry intentNavigationEntryC = C();
                            String strX5 = x(featureMenuItem2.getAnalyticsActionName());
                            String id11 = featureMenuItem2.getId();
                            Intrinsics.checkNotNullExpressionValue(id11, str6);
                            Map analyticsActionData5 = featureMenuItem2.getAnalyticsActionData();
                            if (analyticsActionData5 == null) {
                                analyticsActionData5 = MapsKt.emptyMap();
                            }
                            hVar2.getItems().add(new ActionItemWithStringIcon(title5, null, str7, 0, strValueOf3, Integer.valueOf(i4), intentNavigationEntryC, strX5, id11, 0, true, 0, analyticsActionData5, strY3, 2570, null));
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        AuthenticationManager authenticationManager = this.authenticationManager;
                        Boolean boolValueOf = authenticationManager != null ? Boolean.valueOf(authenticationManager.isUserAuthenticated()) : bool;
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            this.lastEvent = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("chatTileDisplayed", Boolean.valueOf(z2)), TuplesKt.to("vendomatic.isMoreChatWithUsEnabled", featureMenuItem2.getMinAppVersion())});
                        }
                    }
                    if (Intrinsics.areEqual(featureMenuItem2.getId(), FDS_ID) && asyncRows != null) {
                        asyncRows.add(featureMenuItem2);
                    }
                    String minAppVersion6 = featureMenuItem2.getMinAppVersion();
                    Intrinsics.checkNotNullExpressionValue(minAppVersion6, str2);
                    if (M(minAppVersion6, featureMenuItem2.getMaxAppVersion()) && !Intrinsics.areEqual(featureMenuItem2.getId(), obj) && !Intrinsics.areEqual(featureMenuItem2.getId(), CHAT_WITH_US_ID) && !Intrinsics.areEqual(featureMenuItem2.getId(), PHOTOS) && !Intrinsics.areEqual(featureMenuItem2.getId(), FDS_ID) && !Intrinsics.areEqual(featureMenuItem2.getId(), COLLECTIBLE_UI) && !Intrinsics.areEqual(featureMenuItem2.getId(), NOTIFICATIONS) && !companion.a(featureMenuItem2.getId())) {
                        List<ActionItemWithStringIcon> items3 = hVar2.getItems();
                        String title6 = featureMenuItem2.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title6, (String) r8);
                        String id12 = featureMenuItem2.getId();
                        Intrinsics.checkNotNullExpressionValue(id12, str6);
                        String icon6 = featureMenuItem2.getIcon();
                        Intrinsics.checkNotNullExpressionValue(icon6, str5);
                        String strE3 = E(id12, icon6);
                        String accessibilityTitle5 = featureMenuItem2.getAccessibilityTitle();
                        Intrinsics.checkNotNullExpressionValue(accessibilityTitle5, str);
                        String id13 = featureMenuItem2.getId();
                        Intrinsics.checkNotNullExpressionValue(id13, str6);
                        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(H(id13, featureMenuItem2.getDeeplink()));
                        boolean zIsNeedsLogin3 = featureMenuItem2.isNeedsLogin();
                        Context context3 = this.context;
                        String strX6 = x(featureMenuItem2.getAnalyticsActionName());
                        FeatureMenuItem featureMenuItem4 = featureMenuItem2;
                        String id14 = featureMenuItem4.getId();
                        Intrinsics.checkNotNullExpressionValue(id14, str6);
                        Map analyticsActionData6 = featureMenuItem4.getAnalyticsActionData();
                        if (analyticsActionData6 == null) {
                            analyticsActionData6 = MapsKt.emptyMap();
                        }
                        items3.add(z(title6, id14, strE3, accessibilityTitle5, bVar, zIsNeedsLogin3, context3, strX6, analyticsActionData6));
                    }
                }
                bool2 = bool;
                z3 = false;
                i = 1;
            }
        }
        r40.c[] cVarArr = new r40.c[i];
        cVarArr[0] = hVar2;
        return CollectionsKt.mutableListOf(cVarArr);
    }

    @NotNull
    public final IntentNavigationEntry G(@NotNull Intent intent, @NotNull Context context, boolean loginCheck, boolean withSharedElementTransition) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(intent);
        if (withSharedElementTransition) {
            bVar.x(v6.tabContainer, context.getString(z6.foundationTransitionName));
        }
        if (loginCheck) {
            bVar.withLoginCheck();
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public abstract Intent H(@NotNull String id, @Nullable String url);

    protected final boolean M(@NotNull String minAppVersion, @Nullable String maxAppVersion) {
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        return this.appVersionUtils.b(minAppVersion, false) && this.appVersionUtils.a(maxAppVersion, true);
    }

    @Nullable
    protected Object N(@NotNull Continuation<? super Unit> continuation) {
        return O(this, continuation);
    }

    public final void P(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    public final void Q(@NotNull u badgeCounterViewModel) {
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        this.badgeCounterViewModel = badgeCounterViewModel;
    }

    public abstract boolean R(@NotNull FeatureMenuItem featureMenuItem);

    @Override // r40.a
    @NotNull
    public com.disney.wdpro.dash.g<FeatureMenuModule> a() {
        com.disney.wdpro.dash.g<FeatureMenuModule> gVarA = this.moreFeatureMenuRepository.a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "getFeatureMenuModule(...)");
        return gVarA;
    }

    @Override // r40.a
    @NotNull
    public String b(@Nullable com.disney.wdpro.facility.model.FeatureMenuHeader header) {
        String title;
        return (header == null || (title = header.getTitle()) == null) ? TutorialActivity.PERMISSION_TYPE_WELCOME : title;
    }

    @Override // r40.a
    @NotNull
    public String c(@Nullable FeatureMenuSignOut signOut) {
        String title;
        return (signOut == null || (title = signOut.getTitle()) == null) ? "Sign Out" : title;
    }

    @Override // r40.a
    public void d() {
        Map<String, Object> map = this.lastEvent;
        if (map != null) {
            this.crashHelper.recordCustomEvent("ChatTileTracking", "EnterMoreScreen", map);
        }
        this.lastEvent = null;
    }

    @Override // r40.a
    @NotNull
    public po0.i<List<r40.c>> e(@Nullable List<? extends FeatureMenuSection> sections) {
        return k.O(k.K(new b(sections, null)), this.asyncCoroutineDispatcher);
    }
}
