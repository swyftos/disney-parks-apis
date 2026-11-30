package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.dto.ThemeableHeaderAnalyticsDTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderCTADTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderMediaDTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderModuleDTO;
import com.disney.wdpro.facility.dto.XbsAnalyticsDataDTO;
import com.disney.wdpro.facility.dto.XbsAnalyticsLinkDTO;
import com.disney.wdpro.facility.dto.XbsAnalyticsPageDTO;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001`B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u0004\u0018\u00010#2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u0004\u0018\u00010#2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00106\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J3\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001d2\u001a\u0010;\u001a\u0016\u0012\u0004\u0012\u000209\u0018\u000108j\n\u0012\u0004\u0012\u000209\u0018\u0001`:H\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010@\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u000201H\u0016¢\u0006\u0004\bB\u00103J\u000f\u0010C\u001a\u000201H\u0016¢\u0006\u0004\bC\u00103J\u000f\u0010D\u001a\u000201H\u0016¢\u0006\u0004\bD\u00103J\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020>0\u001dH\u0016¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010JR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010PR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010RR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR$\u0010U\u001a\u0004\u0018\u00010T8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010^\u001a\b\u0012\u0004\u0012\u00020\u001a0]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010d\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010cR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR \u0010j\u001a\b\u0012\u0004\u0012\u00020i0]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010_\u001a\u0004\bk\u0010aR\u0018\u0010l\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001e\u0010o\u001a\u0004\u0018\u00010n8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR*\u0010t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010>\u0012\u0004\u0012\u0002010s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006v"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/i;", "Lcom/disney/wdpro/park/dashboard/sources/g;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authMgr", "Lcom/disney/wdpro/park/dashboard/utils/e;", "themeableHeaderRepositoryOrchestrator", "Lcom/disney/wdpro/support/util/w;", "mediaTypeUtil", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/park/dashboard/utils/c;", "themeableHeaderNewRelicHelper", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/dashboard/utils/e;Lcom/disney/wdpro/support/util/w;Lcom/disney/wdpro/park/analytics/f;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/park/dashboard/utils/c;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/park/util/o;)V", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "themeableHeaderData", "Lcom/disney/wdpro/park/dashboard/sources/u;", "q", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)Lcom/disney/wdpro/park/dashboard/sources/u;", "", "Lcom/disney/wdpro/park/dashboard/sources/i$a;", "s", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)Ljava/util/List;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderMediaDTO;", "mediaDto", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "t", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderMediaDTO;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderCTADTO;", "themeableHeaderCTA", "o", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderCTADTO;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderModuleDTO;", "themeableHeaderModule", "p", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderModuleDTO;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/CTA;", "n", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderCTADTO;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "w", "()V", "Lcom/disney/wdpro/service/model/Profile;", "profile", "x", "(Lcom/disney/wdpro/service/model/Profile;)V", "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "Lkotlin/collections/HashSet;", "compactAffiliationsSubtypes", "m", "(Ljava/util/HashSet;)Ljava/util/List;", "", "color", "r", "(Ljava/lang/String;)Ljava/lang/String;", "f", "g", "e", "d", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/dashboard/utils/e;", "Lcom/disney/wdpro/support/util/w;", "getMediaTypeUtil", "()Lcom/disney/wdpro/support/util/w;", "setMediaTypeUtil", "(Lcom/disney/wdpro/support/util/w;)V", "Lcom/disney/wdpro/park/analytics/f;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/park/dashboard/utils/c;", "Lcom/disney/wdpro/park/util/o;", "Lcom/disney/wdpro/park/dashboard/sources/b0;", "mapConfigurations", "Lcom/disney/wdpro/park/dashboard/sources/b0;", "b", "()Lcom/disney/wdpro/park/dashboard/sources/b0;", "setMapConfigurations", "(Lcom/disney/wdpro/park/dashboard/sources/b0;)V", "headerDetailsData", "Lcom/disney/wdpro/park/dashboard/sources/u;", "Landroidx/lifecycle/r0;", "headerDetailsModule", "Landroidx/lifecycle/r0;", "a", "()Landroidx/lifecycle/r0;", "themeableGreetingUser", "Ljava/lang/String;", "avatarAccessibilityText", "profileAvatarAnalyticsText", "themeableAnalyticsListValue", "badgeList", "Ljava/util/List;", "Lcom/disney/wdpro/park/dashboard/sources/n0;", "profileModule", "c", "cachedProfileData", "Lcom/disney/wdpro/service/model/Profile;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "u", "()Lkotlinx/coroutines/p0;", "Lkotlin/Function2;", "orchestratorListener", "Lkotlin/jvm/functions/Function2;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardHeaderDelegateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardHeaderDelegateImpl.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardHeaderDelegateImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,320:1\n1#2:321\n1#2:332\n1617#3,9:322\n1869#3:331\n1870#3:333\n1626#3:334\n774#3:339\n865#3:340\n1761#3,3:341\n866#3:344\n1573#3:345\n1604#3,4:346\n47#4,4:335\n*S KotlinDebug\n*F\n+ 1 DashboardHeaderDelegateImpl.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardHeaderDelegateImpl\n*L\n147#1:332\n147#1:322,9\n147#1:331\n147#1:333\n147#1:334\n298#1:339\n298#1:340\n299#1:341,3\n298#1:344\n302#1:345\n302#1:346,4\n252#1:335,4\n*E\n"})
public final class i implements g {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final AuthenticationManager authMgr;

    @Nullable
    private String avatarAccessibilityText;

    @NotNull
    private List<Badge> badgeList;

    @Nullable
    private Profile cachedProfileData;

    @NotNull
    private final Context context;

    @NotNull
    private final kotlinx.coroutines.l0 coroutineDispatcher;

    @Nullable
    private u headerDetailsData;

    @NotNull
    private final androidx.lifecycle.r0<u> headerDetailsModule;

    @Nullable
    private b0 mapConfigurations;

    @NotNull
    private com.disney.wdpro.support.util.w mediaTypeUtil;

    @NotNull
    private final Function2<ThemeableHeaderDataDTO, String, Unit> orchestratorListener;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Nullable
    private String profileAvatarAnalyticsText;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final androidx.lifecycle.r0<ThemeableHeaderProfileDetails> profileModule;

    @Nullable
    private kotlinx.coroutines.p0 scope;

    @Nullable
    private String themeableAnalyticsListValue;

    @Nullable
    private String themeableGreetingUser;

    @NotNull
    private final com.disney.wdpro.park.dashboard.utils.c themeableHeaderNewRelicHelper;

    @NotNull
    private final com.disney.wdpro.park.dashboard.utils.e themeableHeaderRepositoryOrchestrator;

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.i$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/i$a;", "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", com.disney.wdpro.park.analytics.a.AFFILIATION, "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "shortBadge", "tallBadge", "<init>", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "a", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "b", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "c", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Badge {

        @NotNull
        private final Affiliations.Affiliation.AffiliationType affiliation;

        @Nullable
        private final ImageDefinition shortBadge;

        @Nullable
        private final ImageDefinition tallBadge;

        public Badge(@NotNull Affiliations.Affiliation.AffiliationType affiliationType, @Nullable ImageDefinition imageDefinition, @Nullable ImageDefinition imageDefinition2) {
            Intrinsics.checkNotNullParameter(affiliationType, com.disney.wdpro.park.analytics.a.AFFILIATION);
            this.affiliation = affiliationType;
            this.shortBadge = imageDefinition;
            this.tallBadge = imageDefinition2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Affiliations.Affiliation.AffiliationType getAffiliation() {
            return this.affiliation;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ImageDefinition getShortBadge() {
            return this.shortBadge;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageDefinition getTallBadge() {
            return this.tallBadge;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return this.affiliation == badge.affiliation && Intrinsics.areEqual(this.shortBadge, badge.shortBadge) && Intrinsics.areEqual(this.tallBadge, badge.tallBadge);
        }

        public int hashCode() {
            int iHashCode = this.affiliation.hashCode() * 31;
            ImageDefinition imageDefinition = this.shortBadge;
            int iHashCode2 = (iHashCode + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
            ImageDefinition imageDefinition2 = this.tallBadge;
            return iHashCode2 + (imageDefinition2 != null ? imageDefinition2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge(affiliation=" + this.affiliation + ", shortBadge=" + this.shortBadge + ", tallBadge=" + this.tallBadge + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.sources.DashboardHeaderDelegateImpl$onInit$1", f = "DashboardHeaderDelegateImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(ThemeableHeaderDataDTO themeableHeaderDataDTO) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(i iVar) {
            iVar.f();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.park.dashboard.utils.e eVar = i.this.themeableHeaderRepositoryOrchestrator;
            Function2 function2 = i.this.orchestratorListener;
            Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.sources.j
                public final Object invoke(Object obj2) {
                    return i.b.d((ThemeableHeaderDataDTO) obj2);
                }
            };
            final i iVar = i.this;
            eVar.onInit(function2, function1, new Function0() { // from class: com.disney.wdpro.park.dashboard.sources.k
                public final Object invoke() {
                    return i.b.e(iVar);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/dashboard/sources/i$c", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 DashboardHeaderDelegateImpl.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardHeaderDelegateImpl\n*L\n1#1,49:1\n253#2,2:50\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements kotlinx.coroutines.m0 {
        public c(kotlinx.coroutines.m0.b bVar) {
            super(bVar);
        }

        public void handleException(CoroutineContext context, Throwable exception) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.sources.DashboardHeaderDelegateImpl$retrieveProfileInfoAndSendUpdate$2", f = "DashboardHeaderDelegateImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                i.this.x(i.this.profileManager.getAggregatedProfile());
            } catch (Exception unused) {
                i.y(i.this, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public i(@NotNull Context context, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.park.dashboard.utils.e eVar, @NotNull com.disney.wdpro.support.util.w wVar, @NotNull com.disney.wdpro.park.analytics.f fVar, @Named("ioDispatcher") @NotNull kotlinx.coroutines.l0 l0Var, @NotNull com.disney.wdpro.park.dashboard.utils.c cVar, @NotNull final LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.dash.couchbase.o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authMgr");
        Intrinsics.checkNotNullParameter(eVar, "themeableHeaderRepositoryOrchestrator");
        Intrinsics.checkNotNullParameter(wVar, "mediaTypeUtil");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(cVar, "themeableHeaderNewRelicHelper");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        this.context = context;
        this.profileManager = profileManager;
        this.authMgr = authenticationManager;
        this.themeableHeaderRepositoryOrchestrator = eVar;
        this.mediaTypeUtil = wVar;
        this.analyticsUtil = fVar;
        this.coroutineDispatcher = l0Var;
        this.themeableHeaderNewRelicHelper = cVar;
        this.parkLibLocalizationUtils = oVar;
        this.headerDetailsModule = new androidx.lifecycle.r0<>();
        this.badgeList = CollectionsKt.emptyList();
        this.profileModule = new androidx.lifecycle.r0<>();
        this.orchestratorListener = new Function2() { // from class: com.disney.wdpro.park.dashboard.sources.h
            public final Object invoke(Object obj, Object obj2) {
                return i.v(this.a, liveConfigurations, (ThemeableHeaderDataDTO) obj, (String) obj2);
            }
        };
    }

    private final List<ImageDefinition> m(HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes) {
        ImageDefinition imageDefinition;
        List<Badge> list = this.badgeList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Badge badge = (Badge) obj;
            if (compactAffiliationsSubtypes != null && !compactAffiliationsSubtypes.isEmpty()) {
                Iterator<T> it = compactAffiliationsSubtypes.iterator();
                while (it.hasNext()) {
                    if (badge.getAffiliation() == ((Affiliations.Affiliation.AffiliationWithSubtypes) it.next()).getType()) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        List listTake = CollectionsKt.take(arrayList, 2);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        int i = 0;
        for (Object obj2 : listTake) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Badge badge2 = (Badge) obj2;
            if (i == 0) {
                ImageDefinition shortBadge = badge2.getShortBadge();
                imageDefinition = new ImageDefinition(shortBadge != null ? shortBadge.getImageRef() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
            } else {
                ImageDefinition tallBadge = badge2.getTallBadge();
                imageDefinition = new ImageDefinition(tallBadge != null ? tallBadge.getImageRef() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
            }
            arrayList2.add(imageDefinition);
            i = i2;
        }
        return CollectionsKt.asReversed(arrayList2);
    }

    private final CTA n(ThemeableHeaderCTADTO themeableHeaderCTA) {
        String type;
        ThemeableHeaderAnalyticsDTO analytics;
        XbsAnalyticsDataDTO data;
        XbsAnalyticsLinkDTO link;
        ThemeableHeaderAnalyticsDTO analytics2;
        XbsAnalyticsDataDTO data2;
        XbsAnalyticsPageDTO page;
        ThemeableHeaderAnalyticsDTO analytics3;
        XbsAnalyticsDataDTO data3;
        XbsAnalyticsLinkDTO link2;
        ThemeableHeaderAnalyticsDTO analytics4;
        XbsAnalyticsDataDTO data4;
        XbsAnalyticsDataDTO data5;
        XbsAnalyticsLinkDTO link3;
        if (themeableHeaderCTA != null) {
            ThemeableHeaderCTADTO avatar = themeableHeaderCTA.getAvatar();
            String deepLink = avatar != null ? avatar.getDeepLink() : null;
            if (deepLink != null && !StringsKt.isBlank(deepLink)) {
                com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
                ThemeableHeaderAnalyticsDTO analytics5 = themeableHeaderCTA.getAnalytics();
                String type2 = (analytics5 == null || (data5 = analytics5.getData()) == null || (link3 = data5.getLink()) == null) ? null : link3.getType();
                String str = this.themeableAnalyticsListValue;
                String str2 = this.profileAvatarAnalyticsText;
                ThemeableHeaderCTADTO avatar2 = themeableHeaderCTA.getAvatar();
                String contentId = (avatar2 == null || (analytics4 = avatar2.getAnalytics()) == null || (data4 = analytics4.getData()) == null) ? null : data4.getContentId();
                ThemeableHeaderCTADTO avatar3 = themeableHeaderCTA.getAvatar();
                String type3 = (avatar3 == null || (analytics3 = avatar3.getAnalytics()) == null || (data3 = analytics3.getData()) == null || (link2 = data3.getLink()) == null) ? null : link2.getType();
                ThemeableHeaderCTADTO avatar4 = themeableHeaderCTA.getAvatar();
                Map mapJ = com.disney.wdpro.park.analytics.f.j(fVar, type2, str, str2, contentId, type3, null, (avatar4 == null || (analytics2 = avatar4.getAnalytics()) == null || (data2 = analytics2.getData()) == null || (page = data2.getPage()) == null) ? null : page.getDetailName(), null, 160, null);
                ThemeableHeaderCTADTO avatar5 = themeableHeaderCTA.getAvatar();
                if (avatar5 == null || (analytics = avatar5.getAnalytics()) == null || (data = analytics.getData()) == null || (link = data.getLink()) == null || (type = link.getType()) == null) {
                    type = "";
                }
                mapJ.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, type);
                String text = themeableHeaderCTA.getText();
                Text text2 = new Text(text == null ? "" : text, themeableHeaderCTA.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                ThemeableHeaderCTADTO avatar6 = themeableHeaderCTA.getAvatar();
                return new CTA(text2, new Action.DeepLink(String.valueOf(avatar6 != null ? avatar6.getDeepLink() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }

    private final ImageDefinition o(ThemeableHeaderCTADTO themeableHeaderCTA) {
        String src;
        if (themeableHeaderCTA == null || (src = themeableHeaderCTA.getSrc()) == null) {
            return null;
        }
        return new ImageDefinition(src, this.mediaTypeUtil.b(themeableHeaderCTA.getType()), (String) null, (Integer) null, (String) null, (String) null, (Integer) null, themeableHeaderCTA.getAccessibility(), (String) null, 0, (Bitmap) null, (String) null, 3964, (DefaultConstructorMarker) null);
    }

    private final ImageDefinition p(ThemeableHeaderModuleDTO themeableHeaderModule) {
        String src;
        if (themeableHeaderModule == null || (src = themeableHeaderModule.getSrc()) == null) {
            return null;
        }
        return new ImageDefinition(src, this.mediaTypeUtil.b(themeableHeaderModule.getType()), (String) null, (Integer) null, (String) null, (String) null, (Integer) null, themeableHeaderModule.getAccessibility(), (String) null, 0, (Bitmap) null, (String) null, 3964, (DefaultConstructorMarker) null);
    }

    private final u q(ThemeableHeaderDataDTO themeableHeaderData) {
        String strValueOf;
        String strReplace$default;
        ThemeableHeaderCTADTO cta;
        ThemeableHeaderCTADTO avatar;
        ThemeableHeaderAnalyticsDTO analytics;
        XbsAnalyticsDataDTO data;
        ThemeableHeaderCTADTO colors;
        ThemeableHeaderCTADTO colors2;
        ThemeableHeaderCTADTO colors3;
        String gradientColors;
        String strReplace$default2;
        ThemeableHeaderCTADTO colors4;
        ThemeableHeaderCTADTO colors5;
        ThemeableHeaderCTADTO colors6;
        ThemeableHeaderAnalyticsDTO analyticsListValue = themeableHeaderData.getAnalyticsListValue();
        String contentId = null;
        this.themeableAnalyticsListValue = analyticsListValue != null ? analyticsListValue.getLoggedIn() : null;
        this.badgeList = s(themeableHeaderData);
        ImageDefinition imageDefinitionP = p(themeableHeaderData.getLogoHeaderModule());
        ThemeableHeaderModuleDTO themeHeaderModule = themeableHeaderData.getThemeHeaderModule();
        ImageDefinition imageDefinitionO = o(themeHeaderModule != null ? themeHeaderModule.getCentralImage() : null);
        ThemeableHeaderModuleDTO profileHeaderModule = themeableHeaderData.getProfileHeaderModule();
        CTA ctaN = n(profileHeaderModule != null ? profileHeaderModule.getCta() : null);
        ThemeableHeaderModuleDTO themeHeaderModule2 = themeableHeaderData.getThemeHeaderModule();
        String strR = r((themeHeaderModule2 == null || (colors6 = themeHeaderModule2.getColors()) == null) ? null : colors6.getGradientColorStart());
        ThemeableHeaderModuleDTO themeHeaderModule3 = themeableHeaderData.getThemeHeaderModule();
        String strR2 = r((themeHeaderModule3 == null || (colors5 = themeHeaderModule3.getColors()) == null) ? null : colors5.getGradientColorEnd());
        ThemeableHeaderModuleDTO themeHeaderModule4 = themeableHeaderData.getThemeHeaderModule();
        String contextMessage = themeHeaderModule4 != null ? themeHeaderModule4.getContextMessage() : null;
        ThemeableHeaderModuleDTO profileHeaderModule2 = themeableHeaderData.getProfileHeaderModule();
        String greetingText = profileHeaderModule2 != null ? profileHeaderModule2.getGreetingText() : null;
        ThemeableHeaderModuleDTO profileHeaderModule3 = themeableHeaderData.getProfileHeaderModule();
        String greetingUser = profileHeaderModule3 != null ? profileHeaderModule3.getGreetingUser() : null;
        ThemeableHeaderModuleDTO themeHeaderModule5 = themeableHeaderData.getThemeHeaderModule();
        String strR3 = r((themeHeaderModule5 == null || (colors4 = themeHeaderModule5.getColors()) == null) ? null : colors4.getProfileBackgroundColor());
        if (this.authMgr.isUserAuthenticated()) {
            ThemeableHeaderAnalyticsDTO analyticsListValue2 = themeableHeaderData.getAnalyticsListValue();
            strValueOf = String.valueOf(analyticsListValue2 != null ? analyticsListValue2.getLoggedIn() : null);
        } else {
            ThemeableHeaderAnalyticsDTO analyticsListValue3 = themeableHeaderData.getAnalyticsListValue();
            strValueOf = String.valueOf(analyticsListValue3 != null ? analyticsListValue3.getLoggedOut() : null);
        }
        List listListOf = CollectionsKt.listOf(strValueOf);
        ThemeableHeaderModuleDTO themeHeaderModule6 = themeableHeaderData.getThemeHeaderModule();
        if (themeHeaderModule6 == null || (colors3 = themeHeaderModule6.getColors()) == null || (gradientColors = colors3.getGradientColors()) == null || (strReplace$default2 = StringsKt.replace$default(gradientColors, "#", "", false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) {
            strReplace$default = null;
        }
        ColorUI colorUIJ = com.disney.wdpro.support.util.l.j(strReplace$default);
        ThemeableHeaderModuleDTO themeHeaderModule7 = themeableHeaderData.getThemeHeaderModule();
        String gradientDirection = (themeHeaderModule7 == null || (colors2 = themeHeaderModule7.getColors()) == null) ? null : colors2.getGradientDirection();
        ThemeableHeaderModuleDTO themeHeaderModule8 = themeableHeaderData.getThemeHeaderModule();
        String contextMessageTextColor = (themeHeaderModule8 == null || (colors = themeHeaderModule8.getColors()) == null) ? null : colors.getContextMessageTextColor();
        String minAppVersion = themeableHeaderData.getMinAppVersion();
        String maxAppVersion = themeableHeaderData.getMaxAppVersion();
        ThemeableHeaderModuleDTO profileHeaderModule4 = themeableHeaderData.getProfileHeaderModule();
        if (profileHeaderModule4 != null && (cta = profileHeaderModule4.getCta()) != null && (avatar = cta.getAvatar()) != null && (analytics = avatar.getAnalytics()) != null && (data = analytics.getData()) != null) {
            contentId = data.getContentId();
        }
        return new u.ThemeableHeader(new ThemeableHeaderDetails(imageDefinitionP, imageDefinitionO, ctaN, strR, strR2, contextMessage, greetingText, greetingUser, null, strR3, listListOf, colorUIJ, gradientDirection, contextMessageTextColor, minAppVersion, maxAppVersion, null, contentId, 65792, null));
    }

    private final String r(String color) {
        if (color == null || color.length() == 0) {
            return null;
        }
        return color;
    }

    private final List<Badge> s(ThemeableHeaderDataDTO themeableHeaderData) {
        List<String> allowedBadges;
        ThemeableHeaderMediaDTO badge;
        ThemeableHeaderCTADTO badgeMediaTall;
        ThemeableHeaderCTADTO badgeMedia;
        ThemeableHeaderCTADTO badgeMediaTall2;
        ThemeableHeaderCTADTO badgeMedia2;
        ThemeableHeaderCTADTO badgeMediaTall3;
        ThemeableHeaderCTADTO badgeMedia3;
        ThemeableHeaderModuleDTO profileHeaderModule = themeableHeaderData.getProfileHeaderModule();
        if (profileHeaderModule == null || (allowedBadges = profileHeaderModule.getAllowedBadges()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : allowedBadges) {
            ThemeableHeaderMediaDTO badgeDPlus = null;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -896878494) {
                    if (iHashCode != 2113030997) {
                        if (iHashCode == 2146372171 && str.equals("badge_AP")) {
                            Affiliations.Affiliation.AffiliationType affiliationType = Affiliations.Affiliation.AffiliationType.PASSHOLDER;
                            ThemeableHeaderModuleDTO profileHeaderModule2 = themeableHeaderData.getProfileHeaderModule();
                            ImageDefinition imageDefinitionT = t((profileHeaderModule2 == null || (badgeMedia3 = profileHeaderModule2.getBadgeMedia()) == null) ? null : badgeMedia3.getBadgeAp());
                            ThemeableHeaderModuleDTO profileHeaderModule3 = themeableHeaderData.getProfileHeaderModule();
                            if (profileHeaderModule3 != null && (badgeMediaTall3 = profileHeaderModule3.getBadgeMediaTall()) != null) {
                                badgeDPlus = badgeMediaTall3.getBadgeAp();
                            }
                            badge = new Badge(affiliationType, imageDefinitionT, t(badgeDPlus));
                            badgeDPlus = badge;
                        }
                    } else if (str.equals("badge_DVC")) {
                        Affiliations.Affiliation.AffiliationType affiliationType2 = Affiliations.Affiliation.AffiliationType.DVC;
                        ThemeableHeaderModuleDTO profileHeaderModule4 = themeableHeaderData.getProfileHeaderModule();
                        ImageDefinition imageDefinitionT2 = t((profileHeaderModule4 == null || (badgeMedia2 = profileHeaderModule4.getBadgeMedia()) == null) ? null : badgeMedia2.getBadgeDvc());
                        ThemeableHeaderModuleDTO profileHeaderModule5 = themeableHeaderData.getProfileHeaderModule();
                        if (profileHeaderModule5 != null && (badgeMediaTall2 = profileHeaderModule5.getBadgeMediaTall()) != null) {
                            badgeDPlus = badgeMediaTall2.getBadgeDvc();
                        }
                        badge = new Badge(affiliationType2, imageDefinitionT2, t(badgeDPlus));
                        badgeDPlus = badge;
                    }
                } else if (str.equals("badge_DPlus")) {
                    Affiliations.Affiliation.AffiliationType affiliationType3 = Affiliations.Affiliation.AffiliationType.DISNEY_STREAMING;
                    ThemeableHeaderModuleDTO profileHeaderModule6 = themeableHeaderData.getProfileHeaderModule();
                    ImageDefinition imageDefinitionT3 = t((profileHeaderModule6 == null || (badgeMedia = profileHeaderModule6.getBadgeMedia()) == null) ? null : badgeMedia.getBadgeDPlus());
                    ThemeableHeaderModuleDTO profileHeaderModule7 = themeableHeaderData.getProfileHeaderModule();
                    if (profileHeaderModule7 != null && (badgeMediaTall = profileHeaderModule7.getBadgeMediaTall()) != null) {
                        badgeDPlus = badgeMediaTall.getBadgeDPlus();
                    }
                    badge = new Badge(affiliationType3, imageDefinitionT3, t(badgeDPlus));
                    badgeDPlus = badge;
                }
            }
            if (badgeDPlus != null) {
                arrayList.add(badgeDPlus);
            }
        }
        return arrayList;
    }

    private final ImageDefinition t(ThemeableHeaderMediaDTO mediaDto) {
        String src;
        if (mediaDto == null || (src = mediaDto.getSrc()) == null) {
            return null;
        }
        return new ImageDefinition(src, this.mediaTypeUtil.b(mediaDto.getType()), (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
    }

    private final kotlinx.coroutines.p0 u() {
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (p0Var != null) {
            return p0Var;
        }
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(this.coroutineDispatcher);
        this.scope = p0VarA;
        return p0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(i iVar, LiveConfigurations liveConfigurations, ThemeableHeaderDataDTO themeableHeaderDataDTO, String str) {
        String strA;
        String strA2;
        Profile profile;
        ThemeableHeaderCTADTO avatar;
        if (themeableHeaderDataDTO == null) {
            iVar.headerDetailsData = null;
            iVar.a().postValue(new u.LegacyHeader(liveConfigurations.shouldShowMap()));
            return Unit.INSTANCE;
        }
        ThemeableHeaderModuleDTO profileHeaderModule = themeableHeaderDataDTO.getProfileHeaderModule();
        if (profileHeaderModule == null || (avatar = profileHeaderModule.getAvatar()) == null || (strA = avatar.getAccessibility()) == null) {
            strA = iVar.parkLibLocalizationUtils.a(z6.cb_dashboardConfig_themeableHeaderDefaultAvatarAccessibility);
        }
        iVar.avatarAccessibilityText = strA;
        ThemeableHeaderModuleDTO profileHeaderModule2 = themeableHeaderDataDTO.getProfileHeaderModule();
        if (profileHeaderModule2 == null || (strA2 = profileHeaderModule2.getGreetingUser()) == null) {
            strA2 = iVar.parkLibLocalizationUtils.a(z6.cb_dashboardConfig_headerProfileSalutationDefault);
        }
        iVar.themeableGreetingUser = strA2;
        iVar.headerDetailsData = iVar.q(themeableHeaderDataDTO);
        if (iVar.authMgr.isUserAuthenticated() && (profile = iVar.cachedProfileData) != null) {
            Intrinsics.checkNotNull(profile);
            iVar.x(profile);
        }
        androidx.lifecycle.r0<u> r0VarA = iVar.a();
        Object obj = iVar.headerDetailsData;
        if (obj == null) {
            obj = u.a.INSTANCE;
        }
        r0VarA.postValue(obj);
        return Unit.INSTANCE;
    }

    private final void w() {
        kotlinx.coroutines.p0 p0VarU = u();
        if (p0VarU != null) {
            kotlinx.coroutines.i.d(p0VarU, new c(kotlinx.coroutines.m0.e0), (kotlinx.coroutines.r0) null, new d(null), 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(Profile profile) {
        String strB;
        String strA;
        Avatar avatar;
        Avatar avatar2;
        Avatar avatar3;
        Avatar avatar4;
        PersonName name;
        com.google.common.base.p firstName;
        com.google.common.base.p firstName2;
        String name2 = null;
        if (profile == null || (name = profile.getName()) == null || (firstName = name.getFirstName()) == null || !firstName.d()) {
            strB = this.themeableGreetingUser;
        } else {
            com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
            int i = z6.cb_dashboardConfig_themeableHeaderSalutationPersonalized;
            PersonName name3 = profile.getName();
            strB = oVar.b(i, (name3 == null || (firstName2 = name3.getFirstName()) == null) ? null : (String) firstName2.c());
        }
        String str = strB;
        String imageAvatarPopCircle = (profile == null || (avatar4 = profile.getAvatar()) == null) ? null : avatar4.getImageAvatarPopCircle();
        if (imageAvatarPopCircle == null) {
            imageAvatarPopCircle = "";
        }
        this.profileAvatarAnalyticsText = imageAvatarPopCircle;
        if (profile == null || (avatar3 = profile.getAvatar()) == null || (strA = avatar3.getName()) == null) {
            strA = this.parkLibLocalizationUtils.a(z6.cb_dashboardConfig_themeableHeaderDefaultAvatarAccessibility);
        }
        this.avatarAccessibilityText = strA;
        ThemeableHeaderProfileDetails themeableHeaderProfileDetails = new ThemeableHeaderProfileDetails(true, m(profile != null ? profile.getCompactAffiliationsSubtypes() : null), new ImageDefinition((profile == null || (avatar2 = profile.getAvatar()) == null) ? null : avatar2.getImageAvatarPopCircle(), ImageType.STATIC, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null), str, this.avatarAccessibilityText);
        com.disney.wdpro.park.dashboard.utils.c cVar = this.themeableHeaderNewRelicHelper;
        if (profile != null && (avatar = profile.getAvatar()) != null) {
            name2 = avatar.getName();
        }
        cVar.p(name2 != null ? name2 : "");
        c().postValue(themeableHeaderProfileDetails);
    }

    static /* synthetic */ void y(i iVar, Profile profile, int i, Object obj) {
        if ((i & 1) != 0) {
            profile = null;
        }
        iVar.x(profile);
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    @NotNull
    public androidx.lifecycle.r0<u> a() {
        return this.headerDetailsModule;
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    @Nullable
    public b0 b() {
        return null;
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    @NotNull
    public androidx.lifecycle.r0<ThemeableHeaderProfileDetails> c() {
        return this.profileModule;
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    @NotNull
    public List<String> d() {
        ThemeableHeaderDetails detailsData;
        u uVar = this.headerDetailsData;
        List<String> listA = (uVar == null || (detailsData = uVar.getDetailsData()) == null) ? null : detailsData.a();
        return listA == null ? CollectionsKt.emptyList() : listA;
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    public void e() {
        kotlinx.coroutines.p0 p0VarU = u();
        if (p0VarU != null) {
            kotlinx.coroutines.q0.f(p0VarU, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
        this.themeableHeaderRepositoryOrchestrator.clearListeners();
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    public void f() {
        if (this.themeableHeaderRepositoryOrchestrator.getEnabled()) {
            if (this.authMgr.isUserAuthenticated()) {
                w();
            } else {
                this.themeableHeaderNewRelicHelper.p("");
                c().postValue(new ThemeableHeaderProfileDetails(false, null, null, null, null, 30, null));
            }
        }
    }

    @Override // com.disney.wdpro.park.dashboard.sources.g
    public void g() {
        kotlinx.coroutines.p0 p0VarU = u();
        if (p0VarU != null) {
            kotlinx.coroutines.i.d(p0VarU, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
        }
    }
}
