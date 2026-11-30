package com.disney.wdpro.park.morescreen.viewmodels;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FeatureBadgeConfig;
import com.disney.wdpro.facility.model.FeatureMenuAnalytics;
import com.disney.wdpro.facility.model.FeatureMenuItem;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSection;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.util.k0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.dashboard.i;
import com.disney.wdpro.park.helpers.h;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.park.o6;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.badging.u;
import fb.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import oo.j;
import oo.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s40.MoreMenuItem;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u007f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010'\u001a\u00020&2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"H\u0002¢\u0006\u0004\b'\u0010(J/\u0010+\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"H\u0002¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020&2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020#0\u001fH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u001f04¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020/04¢\u0006\u0004\b8\u00107J\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020904¢\u0006\u0004\b:\u00107J\u0019\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;04¢\u0006\u0004\b=\u00107J\u0015\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>04¢\u0006\u0004\b?\u00107J\u0017\u0010A\u001a\u00020&2\b\u0010@\u001a\u0004\u0018\u00010<¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020&¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020&¢\u0006\u0004\bE\u0010DJ\u0013\u0010F\u001a\b\u0012\u0004\u0012\u00020#04¢\u0006\u0004\bF\u00107J\u0013\u0010G\u001a\b\u0012\u0004\u0012\u00020#04¢\u0006\u0004\bG\u00107J\u0015\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H04¢\u0006\u0004\bI\u00107J\r\u0010J\u001a\u00020&¢\u0006\u0004\bJ\u0010DJ\u0015\u0010K\u001a\u00020&2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020&¢\u0006\u0004\bM\u0010DJ\r\u0010N\u001a\u00020&¢\u0006\u0004\bN\u0010DJ\r\u0010O\u001a\u00020&¢\u0006\u0004\bO\u0010DJ\u001b\u0010Q\u001a\u00020&2\f\u0010P\u001a\b\u0012\u0004\u0012\u0002050\u001f¢\u0006\u0004\bQ\u0010RR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ZR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010]R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010^R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010_R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010_R \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u001f0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020/0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020#0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020#0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010eR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010eR\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002090j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR \u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010z¨\u0006{"}, d2 = {"Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/park/morescreen/e;", "photoPassManager", "Lcom/disney/wdpro/park/dashboard/i;", "dashboardProvider", "Lr40/a;", "moreFeatureItemsProvider", "Loo/q;", "finderConfigurationRepository", "Lcom/disney/wdpro/park/helpers/h;", "healthCheckStateHelper", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubCampaignUserPreferencesManager", "Lcom/disney/wdpro/park/o6;", "profileParksProvider", "Loo/j;", "experienceRepository", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/park/morescreen/e;Lcom/disney/wdpro/park/dashboard/i;Lr40/a;Loo/q;Lcom/disney/wdpro/park/helpers/h;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;Lcom/disney/wdpro/park/o6;Loo/j;Lcom/disney/wdpro/park/braze/c;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", "Lr40/c;", "moreSectionList", "", "", "", "itemsBadgeCount", "", "f0", "(Ljava/util/List;Ljava/util/Map;)V", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItem", "i0", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;Ljava/util/Map;)Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "k0", "(Ljava/util/Map;)V", "", "Z", "()Z", "d0", "()Ljava/util/List;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/commons/adapter/g;", "c0", "()Landroidx/lifecycle/m0;", "Q", "Ljava/lang/Void;", "P", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "V", "Lcom/disney/wdpro/facility/model/FeatureMenuAnalytics;", "T", "module", "l0", "(Lcom/disney/wdpro/facility/model/FeatureMenuModule;)V", "g0", "()V", "m0", "W", "X", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Y", "e0", "b0", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "h0", "S", "R", "sections", "j0", "(Ljava/util/List;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/support/badging/u;", "Lcom/disney/wdpro/park/morescreen/e;", "Lcom/disney/wdpro/park/dashboard/i;", "Lr40/a;", "Loo/q;", "Lcom/disney/wdpro/park/helpers/h;", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "Lcom/disney/wdpro/park/o6;", "Loo/j;", "Lcom/disney/wdpro/park/braze/c;", "Lkotlinx/coroutines/l0;", "Landroidx/lifecycle/p0;", "moreSections", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/r0;", "authenticationSectionsState", "Landroidx/lifecycle/r0;", "headerTitle", "signOutButtonTitle", "analyticsData", "userMinimumProfileModel", "Lcom/disney/wdpro/commons/livedata/b;", "animateScrollToTop", "Lcom/disney/wdpro/commons/livedata/b;", "featureMenuModuleData", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "Lcom/disney/wdpro/facility/model/FeatureBadgeConfig;", "badgeConfig", "Lcom/disney/wdpro/facility/model/FeatureBadgeConfig;", "Lzm/a;", "featureFlagDataHandler", "Lzm/a;", "U", "()Lzm/a;", "setFeatureFlagDataHandler", "(Lzm/a;)V", "", "Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreViewModel.kt\ncom/disney/wdpro/park/morescreen/viewmodels/MoreViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n1869#2:307\n1869#2,2:308\n1870#2:310\n1374#2:312\n1460#2,2:313\n1617#2,9:315\n1869#2:324\n1870#2:326\n1626#2:327\n1462#2,3:328\n774#2:331\n865#2,2:332\n808#2,11:334\n774#2:345\n865#2,2:346\n1563#2:348\n1634#2,3:349\n1#3:311\n1#3:325\n*S KotlinDebug\n*F\n+ 1 MoreViewModel.kt\ncom/disney/wdpro/park/morescreen/viewmodels/MoreViewModel\n*L\n140#1:307\n141#1:308,2\n140#1:310\n285#1:312\n285#1:313,2\n286#1:315,9\n286#1:324\n286#1:326\n286#1:327\n285#1:328,3\n287#1:331\n287#1:332,2\n294#1:334,11\n294#1:345\n294#1:346,2\n297#1:348\n297#1:349,3\n286#1:325\n*E\n"})
public final class e extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<FeatureMenuAnalytics> analyticsData;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Void> animateScrollToTop;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final r0<Boolean> authenticationSectionsState;

    @Nullable
    private FeatureBadgeConfig badgeConfig;

    @NotNull
    private final u badgeCounterViewModel;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final i dashboardProvider;

    @NotNull
    private final j experienceRepository;

    @Inject
    public zm.a featureFlagDataHandler;

    @Nullable
    private FeatureMenuModule featureMenuModuleData;

    @NotNull
    private final q finderConfigurationRepository;

    @NotNull
    private final r0<String> headerTitle;

    @NotNull
    private final h healthCheckStateHelper;

    @NotNull
    private final HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final Map<String, Integer> itemsBadgeCount;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final r40.a moreFeatureItemsProvider;

    @NotNull
    private final p0<List<com.disney.wdpro.commons.adapter.g>> moreSections;

    @NotNull
    private final com.disney.wdpro.park.morescreen.e photoPassManager;

    @NotNull
    private final o6 profileParksProvider;

    @NotNull
    private final r0<String> signOutButtonTitle;

    @NotNull
    private final r0<UserMinimumProfile> userMinimumProfileModel;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$1", f = "MoreViewModel.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreViewModel.kt\ncom/disney/wdpro/park/morescreen/viewmodels/MoreViewModel$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,306:1\n1869#2,2:307\n*S KotlinDebug\n*F\n+ 1 MoreViewModel.kt\ncom/disney/wdpro/park/morescreen/viewmodels/MoreViewModel$1\n*L\n112#1:307,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.viewmodels.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$1$1", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0026a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0026a(e eVar, Continuation<? super C0026a> continuation) {
                super(2, continuation);
                this.this$0 = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0026a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                e eVar = this.this$0;
                eVar.featureMenuModuleData = (FeatureMenuModule) CollectionsKt.firstOrNull(eVar.moreFeatureItemsProvider.a());
                e eVar2 = this.this$0;
                ExperienceInfo.Config configuration = eVar2.experienceRepository.getConfiguration();
                eVar2.badgeConfig = configuration != null ? configuration.getBadgeConfig() : null;
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$1$6", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e eVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                FinderConfigurationModel.FinderConfig config;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                r0 r0Var = this.this$0.headerTitle;
                r40.a aVar = this.this$0.moreFeatureItemsProvider;
                FeatureMenuModule featureMenuModule = this.this$0.featureMenuModuleData;
                FeatureMenuAnalytics moreScreenAnalytics = null;
                r0Var.setValue(aVar.b(featureMenuModule != null ? featureMenuModule.getHeader() : null));
                r0 r0Var2 = this.this$0.signOutButtonTitle;
                r40.a aVar2 = this.this$0.moreFeatureItemsProvider;
                FeatureMenuModule featureMenuModule2 = this.this$0.featureMenuModuleData;
                r0Var2.setValue(aVar2.c(featureMenuModule2 != null ? featureMenuModule2.getSignOut() : null));
                this.this$0.authenticationSectionsState.setValue(Boxing.boxBoolean(this.this$0.authenticationManager.isUserAuthenticated()));
                r0 r0Var3 = this.this$0.analyticsData;
                com.disney.wdpro.dash.g gVarA = this.this$0.finderConfigurationRepository.a();
                Intrinsics.checkNotNullExpressionValue(gVarA, "getFinderConfiguration(...)");
                FinderConfigurationModel finderConfigurationModel = (FinderConfigurationModel) CollectionsKt.firstOrNull(gVarA);
                if (finderConfigurationModel != null && (config = finderConfigurationModel.getConfig()) != null) {
                    moreScreenAnalytics = config.getMoreScreenAnalytics();
                }
                r0Var3.setValue(moreScreenAnalytics);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(e eVar, Boolean bool) {
            eVar.k0(eVar.itemsBadgeCount);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(e eVar, Integer num) {
            eVar.itemsBadgeCount.put(com.disney.wdpro.park.morescreen.c.CHAT_WITH_US_ID, num);
            eVar.k0(eVar.itemsBadgeCount);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(e eVar, Integer num) {
            eVar.itemsBadgeCount.put(com.disney.wdpro.park.morescreen.c.PHOTOS, num);
            eVar.k0(eVar.itemsBadgeCount);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(e eVar, Integer num) {
            Iterator it = eVar.d0().iterator();
            while (it.hasNext()) {
                eVar.itemsBadgeCount.put((String) it.next(), num);
            }
            if (!eVar.Z()) {
                eVar.itemsBadgeCount.put(com.disney.wdpro.park.morescreen.c.NOTIFICATIONS, num);
            }
            eVar.k0(eVar.itemsBadgeCount);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0Var = e.this.ioDispatcher;
                C0026a c0026a = new C0026a(e.this, null);
                this.L$0 = p0Var;
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, c0026a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p0 p0Var2 = e.this.moreSections;
            r0 r0Var = e.this.authenticationSectionsState;
            final e eVar = e.this;
            p0Var2.addSource(r0Var, new f(new Function1() { // from class: com.disney.wdpro.park.morescreen.viewmodels.a
                public final Object invoke(Object obj2) {
                    return e.a.f(eVar, (Boolean) obj2);
                }
            }));
            p0 p0Var3 = e.this.moreSections;
            m0 m0VarI = e.this.badgeCounterViewModel.I();
            final e eVar2 = e.this;
            p0Var3.addSource(m0VarI, new f(new Function1() { // from class: com.disney.wdpro.park.morescreen.viewmodels.b
                public final Object invoke(Object obj2) {
                    return e.a.k(eVar2, (Integer) obj2);
                }
            }));
            p0 p0Var4 = e.this.moreSections;
            m0 m0VarL = e.this.badgeCounterViewModel.L();
            final e eVar3 = e.this;
            p0Var4.addSource(m0VarL, new f(new Function1() { // from class: com.disney.wdpro.park.morescreen.viewmodels.c
                public final Object invoke(Object obj2) {
                    return e.a.l(eVar3, (Integer) obj2);
                }
            }));
            p0 p0Var5 = e.this.moreSections;
            m0 m0VarJ = e.this.badgeCounterViewModel.J();
            final e eVar4 = e.this;
            p0Var5.addSource(m0VarJ, new f(new Function1() { // from class: com.disney.wdpro.park.morescreen.viewmodels.d
                public final Object invoke(Object obj2) {
                    return e.a.m(eVar4, (Integer) obj2);
                }
            }));
            kotlinx.coroutines.i.d(p0Var, e.this.mainDispatcher, (kotlinx.coroutines.r0) null, new b(e.this, null), 2, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$fetchBrazeInboxBadge$1", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int contentCardUnviewedCount = e.this.brazeHelper.getContentCardUnviewedCount();
                e eVar = e.this;
                eVar.badgeCounterViewModel.T(new com.disney.wdpro.support.badging.a("BADGE_IN_ASYNC_MESSAGES", contentCardUnviewedCount, (String) null, 4, (DefaultConstructorMarker) null));
                eVar.itemsBadgeCount.put(com.disney.wdpro.park.morescreen.c.NOTIFICATIONS, Boxing.boxInt(contentCardUnviewedCount));
                eVar.k0(eVar.itemsBadgeCount);
            } catch (Exception e) {
                e.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$fetchPhotoPassBadge$1", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Object objFetchPhotoPassVPWBadge = e.this.photoPassManager.fetchPhotoPassVPWBadge();
                if (objFetchPhotoPassVPWBadge != null) {
                    e eVar = e.this;
                    if (objFetchPhotoPassVPWBadge instanceof PhotoPassVPWBadge) {
                        eVar.badgeCounterViewModel.T(new com.disney.wdpro.support.badging.a("BADGE_IN_VPW", ((PhotoPassVPWBadge) objFetchPhotoPassVPWBadge).getPhotoCount(), ((PhotoPassVPWBadge) objFetchPhotoPassVPWBadge).getMoreScreen()));
                    }
                }
            } catch (Exception e) {
                e.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$refreshSections$3", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<com.disney.wdpro.commons.adapter.g> $rows;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List<com.disney.wdpro.commons.adapter.g> list, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$rows = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.$rows, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            r0 r0Var = e.this.headerTitle;
            r40.a aVar = e.this.moreFeatureItemsProvider;
            FeatureMenuModule featureMenuModule = e.this.featureMenuModuleData;
            r0Var.setValue(aVar.b(featureMenuModule != null ? featureMenuModule.getHeader() : null));
            r0 r0Var2 = e.this.signOutButtonTitle;
            r40.a aVar2 = e.this.moreFeatureItemsProvider;
            FeatureMenuModule featureMenuModule2 = e.this.featureMenuModuleData;
            r0Var2.setValue(aVar2.c(featureMenuModule2 != null ? featureMenuModule2.getSignOut() : null));
            e.this.moreSections.setValue(this.$rows);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.viewmodels.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$retrieveProfileInfoAndUpdateUI$1", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0027e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C0027e(Continuation<? super C0027e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0027e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this.userMinimumProfileModel.postValue(e.this.profileParksProvider.getUserMinimumProfile());
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class f implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.viewmodels.MoreViewModel$updateMoreScreenItems$1", f = "MoreViewModel.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Integer> $itemsBadgeCount;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements po0.j {
            final /* synthetic */ Map<String, Integer> $itemsBadgeCount;
            final /* synthetic */ e this$0;

            a(e eVar, Map<String, Integer> map) {
                this.this$0 = eVar;
                this.$itemsBadgeCount = map;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends r40.c> list, Continuation<? super Unit> continuation) {
                this.this$0.f0(list, this.$itemsBadgeCount);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Map<String, Integer> map, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$itemsBadgeCount = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new g(this.$itemsBadgeCount, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r40.a aVar = e.this.moreFeatureItemsProvider;
                FeatureMenuModule featureMenuModule = e.this.featureMenuModuleData;
                po0.i<List<r40.c>> iVarE = aVar.e(featureMenuModule != null ? featureMenuModule.getSections() : null);
                a aVar2 = new a(e.this, this.$itemsBadgeCount);
                this.label = 1;
                if (iVarE.collect(aVar2, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public e(@NotNull AuthenticationManager authenticationManager, @NotNull k kVar, @NotNull u uVar, @NotNull com.disney.wdpro.park.morescreen.e eVar, @Named(n1.DASHBOARD_PROVIDER) @NotNull i iVar, @NotNull r40.a aVar, @NotNull q qVar, @NotNull h hVar, @NotNull HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, @NotNull o6 o6Var, @NotNull j jVar, @NotNull com.disney.wdpro.park.braze.c cVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(eVar, "photoPassManager");
        Intrinsics.checkNotNullParameter(iVar, "dashboardProvider");
        Intrinsics.checkNotNullParameter(aVar, "moreFeatureItemsProvider");
        Intrinsics.checkNotNullParameter(qVar, "finderConfigurationRepository");
        Intrinsics.checkNotNullParameter(hVar, "healthCheckStateHelper");
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubCampaignUserPreferencesManager");
        Intrinsics.checkNotNullParameter(o6Var, "profileParksProvider");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.authenticationManager = authenticationManager;
        this.analyticsHelper = kVar;
        this.badgeCounterViewModel = uVar;
        this.photoPassManager = eVar;
        this.dashboardProvider = iVar;
        this.moreFeatureItemsProvider = aVar;
        this.finderConfigurationRepository = qVar;
        this.healthCheckStateHelper = hVar;
        this.hubCampaignUserPreferencesManager = hubCampaignUserPreferencesManager;
        this.profileParksProvider = o6Var;
        this.experienceRepository = jVar;
        this.brazeHelper = cVar;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.moreSections = new p0<>();
        this.authenticationSectionsState = new r0<>();
        this.headerTitle = new r0<>();
        this.signOutButtonTitle = new r0<>();
        this.analyticsData = new r0<>();
        this.userMinimumProfileModel = new r0<>();
        this.animateScrollToTop = new com.disney.wdpro.commons.livedata.b<>();
        this.itemsBadgeCount = new LinkedHashMap();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Z() {
        return !d0().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> d0() {
        List<FeatureMenuSection> sections;
        FeatureMenuModule featureMenuModule = this.featureMenuModuleData;
        if (featureMenuModule == null || (sections = featureMenuModule.getSections()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (FeatureMenuSection featureMenuSection : sections) {
            List tiles = featureMenuSection.getTiles();
            if (tiles == null) {
                tiles = CollectionsKt.emptyList();
            }
            List list = tiles;
            List rows = featureMenuSection.getRows();
            if (rows == null) {
                rows = CollectionsKt.emptyList();
            }
            List listPlus = CollectionsKt.plus(list, rows);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listPlus.iterator();
            while (it.hasNext()) {
                String id = ((FeatureMenuItem) it.next()).getId();
                if (id != null) {
                    arrayList2.add(id);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (com.disney.wdpro.park.morescreen.c.INSTANCE.a((String) obj)) {
                arrayList3.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<? extends r40.c> moreSectionList, Map<String, Integer> itemsBadgeCount) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = moreSectionList.iterator();
        while (it.hasNext()) {
            for (com.disney.wdpro.commons.adapter.g gVar : ((r40.c) it.next()).a()) {
                if (gVar.getViewType() == 1001) {
                    Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.park.morescreen.model.FeatureMenuItem");
                    Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> pairA = ((s40.FeatureMenuItem) gVar).a();
                    arrayList.add(new s40.FeatureMenuItem(new Pair(i0((ActionItemWithStringIcon) pairA.getFirst(), itemsBadgeCount), i0((ActionItemWithStringIcon) pairA.getSecond(), itemsBadgeCount))));
                } else if (gVar.getViewType() == 1003) {
                    Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.park.morescreen.model.MoreMenuItem");
                    MoreMenuItem moreMenuItem = (MoreMenuItem) gVar;
                    ActionItemWithStringIcon actionItemWithStringIconI0 = i0(moreMenuItem.getActionItem(), itemsBadgeCount);
                    if (actionItemWithStringIconI0 != null) {
                        arrayList.add(new MoreMenuItem(actionItemWithStringIconI0, moreMenuItem.getIsLastItem()));
                    }
                } else {
                    arrayList.add(gVar);
                }
            }
        }
        arrayList.addAll(new s40.e(this.authenticationManager, null, 2, null).a());
        kotlinx.coroutines.i.d(s1.a(this), this.mainDispatcher, (kotlinx.coroutines.r0) null, new d(arrayList, null), 2, (Object) null);
    }

    private final ActionItemWithStringIcon i0(ActionItemWithStringIcon actionItem, Map<String, Integer> itemsBadgeCount) {
        String maxText;
        String str = null;
        if (actionItem == null) {
            return null;
        }
        if (actionItem.getBadgingEnabled()) {
            actionItem.setMessages(itemsBadgeCount.get(actionItem.getTileId()));
            FeatureBadgeConfig featureBadgeConfig = this.badgeConfig;
            if (featureBadgeConfig != null && (maxText = featureBadgeConfig.getMaxText()) != null) {
                Integer messages = actionItem.getMessages();
                int iIntValue = messages != null ? messages.intValue() : 0;
                Integer maxCount = featureBadgeConfig.getMaxCount();
                if (iIntValue > (maxCount != null ? maxCount.intValue() : 0)) {
                    str = maxText;
                }
            }
            if (str == null) {
                str = "";
            }
            actionItem.setMaxMessageString(str);
        }
        return actionItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(Map<String, Integer> itemsBadgeCount) {
        kotlinx.coroutines.i.d(s1.a(this), this.ioDispatcher, (kotlinx.coroutines.r0) null, new g(itemsBadgeCount, null), 2, (Object) null);
    }

    @NotNull
    public final m0<Void> P() {
        return this.animateScrollToTop;
    }

    @NotNull
    public final m0<Boolean> Q() {
        return this.authenticationSectionsState;
    }

    public final void R() {
        if (this.authenticationManager.isUserAuthenticated() && U().a(com.disney.wdpro.park.morescreen.c.NOTIFICATIONS)) {
            kotlinx.coroutines.i.d(s1.a(this), this.ioDispatcher, (kotlinx.coroutines.r0) null, new b(null), 2, (Object) null);
        }
    }

    public final void S() {
        if (this.authenticationManager.isUserAuthenticated()) {
            kotlinx.coroutines.i.d(s1.a(this), this.ioDispatcher, (kotlinx.coroutines.r0) null, new c(null), 2, (Object) null);
        }
    }

    @NotNull
    public final m0<FeatureMenuAnalytics> T() {
        return this.analyticsData;
    }

    @NotNull
    public final zm.a U() {
        zm.a aVar = this.featureFlagDataHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureFlagDataHandler");
        return null;
    }

    @NotNull
    public final m0<com.disney.wdpro.dash.g<FeatureMenuModule>> V() {
        return k0.a(this.moreFeatureItemsProvider.a());
    }

    @NotNull
    public final m0<String> W() {
        return this.headerTitle;
    }

    @NotNull
    public final m0<String> X() {
        return this.signOutButtonTitle;
    }

    @NotNull
    public final m0<UserMinimumProfile> Y() {
        return this.userMinimumProfileModel;
    }

    public final void b0(@NotNull ActionItemWithStringIcon actionItem) {
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        if (m.b(actionItem.getAnalyticsText())) {
            k kVar = this.analyticsHelper;
            String analyticsText = actionItem.getAnalyticsText();
            Map mutableMap = MapsKt.toMutableMap(actionItem.getActionAnalytics());
            mutableMap.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, "Menu");
            mutableMap.put("Booking.window", String.valueOf(actionItem.getBookingWindow()));
            mutableMap.put("**Badges", String.valueOf(actionItem.getMessages()));
            Unit unit = Unit.INSTANCE;
            kVar.b(analyticsText, mutableMap);
        }
    }

    @NotNull
    public final m0<List<com.disney.wdpro.commons.adapter.g>> c0() {
        return this.moreSections;
    }

    public final void e0() {
        m0();
        this.healthCheckStateHelper.m();
        this.dashboardProvider.a();
        this.animateScrollToTop.call();
        this.badgeCounterViewModel.Q();
        this.hubCampaignUserPreferencesManager.e();
    }

    public final void g0() {
        kotlinx.coroutines.i.d(s1.a(this), this.ioDispatcher, (kotlinx.coroutines.r0) null, new C0027e(null), 2, (Object) null);
    }

    public final void h0() {
        this.moreFeatureItemsProvider.d();
    }

    public final void j0(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sections) {
            if (obj instanceof MoreMenuItem) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            MoreMenuItem moreMenuItem = (MoreMenuItem) obj2;
            Integer messages = moreMenuItem.getActionItem().getMessages();
            boolean z = false;
            boolean z2 = (messages != null ? messages.intValue() : 0) > 0;
            if (Intrinsics.areEqual(moreMenuItem.getActionItem().getTileId(), com.disney.wdpro.park.morescreen.c.NOTIFICATIONS) && z2) {
                z = true;
            }
            if (z) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((MoreMenuItem) it.next()).getActionItem());
        }
        ActionItemWithStringIcon actionItemWithStringIcon = (ActionItemWithStringIcon) CollectionsKt.firstOrNull(arrayList3);
        if (actionItemWithStringIcon != null) {
            this.analyticsHelper.d(com.disney.wdpro.park.analytics.a.CONTENT_GLOBALNAVMENU, e.class.getSimpleName(), actionItemWithStringIcon.getActionAnalytics());
        }
    }

    public final void l0(@Nullable FeatureMenuModule module) {
        this.featureMenuModuleData = module;
        k0(this.itemsBadgeCount);
    }

    public final void m0() {
        this.authenticationSectionsState.setValue(Boolean.valueOf(this.authenticationManager.isUserAuthenticated()));
    }
}
