package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeThemeView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import dw.HawkeyeUiThemeCategory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001{Bk\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J\u0018\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b+\u0010\"J\u001d\u0010.\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0005H\u0002¢\u0006\u0004\b.\u0010/J#\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u0005H\u0002¢\u0006\u0004\b2\u00103J1\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0005H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020;H\u0002¢\u0006\u0004\b@\u0010=J\u001b\u0010D\u001a\u00020;2\n\u0010C\u001a\u00060Aj\u0002`BH\u0002¢\u0006\u0004\bD\u0010EJ%\u0010J\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ5\u0010O\u001a\u00020;2\u0006\u0010M\u001a\u00020L2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020;¢\u0006\u0004\bQ\u0010=J\r\u0010R\u001a\u00020;¢\u0006\u0004\bR\u0010=J\u0015\u0010U\u001a\u00020;2\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010WR \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010YR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010ZR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010[R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\\R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010]R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010^R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010_R\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020*0`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010)\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010fR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010fR\u0016\u0010N\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010fR\u0016\u0010g\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010eR\u001c\u0010k\u001a\b\u0012\u0004\u0012\u00020,0\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010eR\u0016\u0010l\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010tR\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010uR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010vR\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020*0w8F¢\u0006\u0006\u001a\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Las/b;", "screenContentRepository", "", "Lbs/b;", "themeCategoriesContentRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k;", "viewTypeFactory", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", "saveThemeUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "getMbpPhysicalDeviceUseCase", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "getMagicBandPlusHubWithVid", "Lgt/a;", "getMbpAssets", "<init>", "(Lhr/b;Lhr/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lgt/a;)V", "V", "()Las/b;", "W", "()Ljava/util/List;", "", "vid", "Lyt/a;", "P", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/b;", "device", "Q", "(Lzt/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", uy.c.PUBLIC_ID, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "R", "Lft/a;", "allowedThemes", "S", "(Ljava/util/List;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "guestThemeCategories", "Ldw/a;", "Z", "(Ljava/util/List;)Ljava/util/List;", "Lft/a$a;", "guestThemes", "Lbs/a;", "contentThemes", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "T", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "g0", "()V", "e0", "d0", "h0", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "f0", "(Ljava/lang/Exception;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "mbpDetails", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "analyticsData", "Y", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "selectedThemeId", "X", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "b0", "r", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "newData", "c0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;)V", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lgt/a;", "Landroidx/lifecycle/r0;", "_screenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "Ljava/util/List;", "Ljava/lang/String;", "defaultThemeId", "screenContent", "Las/b;", "categoriesAndThemesContent", "guestAllowedThemeCategories", "magicBandPlusHub", "Lyt/a;", "Lkotlinx/coroutines/f2;", "updateThemeJob", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "newAssetData", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeChangeThemeModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n295#2,2:445\n295#2,2:448\n1056#2:450\n295#2,2:451\n1056#2:453\n1878#2,3:454\n1#3:447\n*S KotlinDebug\n*F\n+ 1 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n*L\n220#1:445,2\n273#1:448,2\n288#1:450\n299#1:451,2\n312#1:453\n315#1:454,3\n*E\n"})
public final class i extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<a> _screenState;
    private HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData;

    @NotNull
    private final HawkeyeChangeThemeAnalyticsHelper analyticsHelper;
    private List<bs.b> categoriesAndThemesContent;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;
    private String defaultThemeId;

    @NotNull
    private List<? extends MADiffUtilAdapterItem> existingViewTypes;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a getMagicBandPlusHubWithVid;

    @NotNull
    private final gt.a getMbpAssets;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f getMbpPhysicalDeviceUseCase;

    @Nullable
    private HawkeyeHubGuest guest;
    private List<ft.a> guestAllowedThemeCategories;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;
    private yt.a magicBandPlusHub;
    private HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo mbpDetails;

    @Nullable
    private HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData newAssetData;
    private String publicId;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h saveThemeUseCase;
    private as.b screenContent;

    @NotNull
    private final hr.b<as.b> screenContentRepository;
    private String selectedThemeId;

    @NotNull
    private final hr.b<List<bs.b>> themeCategoriesContentRepository;

    @Nullable
    private f2 updateThemeJob;
    private String vid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k viewTypeFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "", "<init>", "()V", "c", "f", "b", "d", "e", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0039a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0039a INSTANCE = new C0039a();

            private C0039a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$b, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "", "accessibilityAnnouncement", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BandUpdated extends a {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityAnnouncement;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BandUpdated(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(str, "accessibilityAnnouncement");
                this.items = list;
                this.accessibilityAnnouncement = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAccessibilityAnnouncement() {
                return this.accessibilityAnnouncement;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> b() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BandUpdated)) {
                    return false;
                }
                BandUpdated bandUpdated = (BandUpdated) other;
                return Intrinsics.areEqual(this.items, bandUpdated.items) && Intrinsics.areEqual(this.accessibilityAnnouncement, bandUpdated.accessibilityAnnouncement);
            }

            public int hashCode() {
                return (this.items.hashCode() * 31) + this.accessibilityAnnouncement.hashCode();
            }

            @NotNull
            public String toString() {
                return "BandUpdated(items=" + this.items + ", accessibilityAnnouncement=" + this.accessibilityAnnouncement + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$c, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayThemesForSelection extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayThemesForSelection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(list, "items");
                this.title = textWithAccessibility;
                this.items = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplayThemesForSelection)) {
                    return false;
                }
                DisplayThemesForSelection displayThemesForSelection = (DisplayThemesForSelection) other;
                return Intrinsics.areEqual(this.title, displayThemesForSelection.title) && Intrinsics.areEqual(this.items, displayThemesForSelection.items);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayThemesForSelection(title=" + this.title + ", items=" + this.items + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$d, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NewThemeSelected extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NewThemeSelected(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.items = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NewThemeSelected) && Intrinsics.areEqual(this.items, ((NewThemeSelected) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "NewThemeSelected(items=" + this.items + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$e, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "updateAssetData", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ThemeChangedSuccessfully extends a {
            public static final int $stable = 8;

            @NotNull
            private final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData updateAssetData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ThemeChangedSuccessfully(@NotNull HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData) {
                super(null);
                Intrinsics.checkNotNullParameter(hawkeyeMbpAssetsData, "updateAssetData");
                this.updateAssetData = hawkeyeMbpAssetsData;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData getUpdateAssetData() {
                return this.updateAssetData;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ThemeChangedSuccessfully) && Intrinsics.areEqual(this.updateAssetData, ((ThemeChangedSuccessfully) other).updateAssetData);
            }

            public int hashCode() {
                return this.updateAssetData.hashCode();
            }

            @NotNull
            public String toString() {
                return "ThemeChangedSuccessfully(updateAssetData=" + this.updateAssetData + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$a$f, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a$f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "", "accessibilityAnnouncement", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdatingBand extends a {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityAnnouncement;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdatingBand(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(str, "accessibilityAnnouncement");
                this.items = list;
                this.accessibilityAnnouncement = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAccessibilityAnnouncement() {
                return this.accessibilityAnnouncement;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> b() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdatingBand)) {
                    return false;
                }
                UpdatingBand updatingBand = (UpdatingBand) other;
                return Intrinsics.areEqual(this.items, updatingBand.items) && Intrinsics.areEqual(this.accessibilityAnnouncement, updatingBand.accessibilityAnnouncement);
            }

            public int hashCode() {
                return (this.items.hashCode() * 31) + this.accessibilityAnnouncement.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdatingBand(items=" + this.items + ", accessibilityAnnouncement=" + this.accessibilityAnnouncement + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0, 1, 1, 1, 1}, l = {CheckInRepositoryImpl.CODE_UNCLAIMED_GUESTS, 206}, m = "connectToDevice", n = {"vid", "vid", "bondedDevicesResult", "it", "$i$a$-let-HawkeyeChangeThemeModalViewModel$connectToDevice$2"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.P(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0}, l = {233}, m = "connectToMpb", n = {"device"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.Q(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0}, l = {243}, m = "fetchThemesAndGetInitialUiState", n = {uy.c.PUBLIC_ID}, s = {"L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.R(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        e(Object obj) {
            super(0, obj, i.class, "saveSelectedTheme", "saveSelectedTheme()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m410invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m410invoke() throws NoWhenBranchMatchedException {
            ((i) ((CallableReference) this).receiver).g0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,328:1\n313#2:329\n360#3,7:330\n*S KotlinDebug\n*F\n+ 1 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n*L\n313#1:330,7\n*E\n"})
    public static final class f<T> implements Comparator {
        final /* synthetic */ List $contentThemes$inlined;

        public f(List list) {
            this.$contentThemes$inlined = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int i;
            HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel = (HawkeyeThemeView.HawkeyeThemeUiModel) t;
            Iterator it = this.$contentThemes$inlined.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (Intrinsics.areEqual(((bs.a) it.next()).b(), hawkeyeThemeUiModel.getId())) {
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i3);
            HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel2 = (HawkeyeThemeView.HawkeyeThemeUiModel) t2;
            Iterator it2 = this.$contentThemes$inlined.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((bs.a) it2.next()).b(), hawkeyeThemeUiModel2.getId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {218, 221}, m = "getPhysicalDeviceForBandAndConnect", n = {"it", "$i$a$-let-HawkeyeChangeThemeModalViewModel$getPhysicalDeviceForBandAndConnect$2", "it", "physicalDeviceResult", "it", "it", "$i$a$-let-HawkeyeChangeThemeModalViewModel$getPhysicalDeviceForBandAndConnect$2", "$i$a$-let-HawkeyeChangeThemeModalViewModel$getPhysicalDeviceForBandAndConnect$2$2", "$i$a$-let-HawkeyeChangeThemeModalViewModel$getPhysicalDeviceForBandAndConnect$2$2$1"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 1)
    static final class g extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.U(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {126, 127}, m = "invokeSuspend", n = {"$this$launch", "screenStateDeferred", "connectionDeferred", "$this$launch", "screenStateDeferred", "connectionDeferred", "mbpHub"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $vid;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyt/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyt/a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$1$connectionDeferred$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super yt.a>, Object> {
            final /* synthetic */ String $vid;
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = iVar;
                this.$vid = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$vid, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                i iVar = this.this$0;
                String str = this.$vid;
                this.label = 1;
                Object objP = iVar.P(str, this);
                return objP == coroutine_suspended ? coroutine_suspended : objP;
            }

            public final Object invoke(p0 p0Var, Continuation<? super yt.a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$1$screenStateDeferred$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super a>, Object> {
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(i iVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                i iVar = this.this$0;
                String str = iVar.publicId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(uy.c.PUBLIC_ID);
                    str = null;
                }
                this.label = 1;
                Object objR = iVar.R(str, this);
                return objR == coroutine_suspended ? coroutine_suspended : objR;
            }

            public final Object invoke(p0 p0Var, Continuation<? super a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$vid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = i.this.new h(this.$vid, continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0099  */
        /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
        public final Object invokeSuspend(Object obj) {
            w0 w0VarB;
            w0 w0Var;
            yt.a aVar;
            a aVar2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w0 w0VarB2 = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(i.this, null), 3, (Object) null);
                w0VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(i.this, this.$vid, null), 3, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = w0VarB2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.label = 1;
                Object objAwait = w0VarB.await(this);
                if (objAwait != coroutine_suspended) {
                    w0Var = w0VarB2;
                    obj = objAwait;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                w0VarB = (w0) this.L$2;
                w0Var = (w0) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (yt.a) this.L$3;
                ResultKt.throwOnFailure(obj);
            }
            aVar2 = (a) obj;
            if (aVar == null) {
                i.this._screenState.setValue(a.C0039a.INSTANCE);
                return Unit.INSTANCE;
            }
            i.this._screenState.setValue(aVar2);
            i.this.magicBandPlusHub = aVar;
            return Unit.INSTANCE;
            yt.a aVar3 = (yt.a) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$3 = aVar3;
            this.label = 2;
            Object objAwait2 = w0Var.await(this);
            if (objAwait2 != coroutine_suspended) {
                aVar = aVar3;
                obj = objAwait2;
                aVar2 = (a) obj;
                if (aVar == null) {
                    i.this._screenState.setValue(a.C0039a.INSTANCE);
                    return Unit.INSTANCE;
                }
                i.this._screenState.setValue(aVar2);
                i.this.magicBandPlusHub = aVar;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$i, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$2", f = "HawkeyeChangeThemeModalViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {165, 166}, m = "invokeSuspend", n = {"$this$launch", "connectToMbpDeferred", "screenStateDeferred", "$this$launch", "connectToMbpDeferred", "screenStateDeferred", "mbpHub"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0040i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $publicId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$i$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyt/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyt/a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$2$connectToMbpDeferred$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super yt.a>, Object> {
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                i iVar = this.this$0;
                this.label = 1;
                Object objU = iVar.U(this);
                return objU == coroutine_suspended ? coroutine_suspended : objU;
            }

            public final Object invoke(p0 p0Var, Continuation<? super yt.a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.i$i$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$init$2$screenStateDeferred$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super a>, Object> {
            final /* synthetic */ String $publicId;
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(i iVar, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = iVar;
                this.$publicId = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$publicId, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                i iVar = this.this$0;
                String str = this.$publicId;
                this.label = 1;
                Object objR = iVar.R(str, this);
                return objR == coroutine_suspended ? coroutine_suspended : objR;
            }

            public final Object invoke(p0 p0Var, Continuation<? super a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0040i(String str, Continuation<? super C0040i> continuation) {
            super(2, continuation);
            this.$publicId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0040i c0040i = i.this.new C0040i(this.$publicId, continuation);
            c0040i.L$0 = obj;
            return c0040i;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            w0 w0VarB;
            w0 w0Var;
            yt.a aVar;
            a aVar2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    w0VarB = (w0) this.L$2;
                    w0Var = (w0) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (yt.a) this.L$3;
                    ResultKt.throwOnFailure(obj);
                }
                aVar2 = (a) obj;
                if (aVar == null) {
                    i.this._screenState.setValue(a.C0039a.INSTANCE);
                    return Unit.INSTANCE;
                }
                i.this.magicBandPlusHub = aVar;
                i.this._screenState.setValue(aVar2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            i iVar = i.this;
            as.b bVarV = iVar.V();
            if (bVarV == null) {
                return Unit.INSTANCE;
            }
            iVar.screenContent = bVarV;
            i iVar2 = i.this;
            List listW = iVar2.W();
            if (listW == null) {
                return Unit.INSTANCE;
            }
            iVar2.categoriesAndThemesContent = listW;
            w0 w0VarB2 = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(i.this, null), 3, (Object) null);
            w0VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(i.this, this.$publicId, null), 3, (Object) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            this.L$2 = w0VarB;
            this.label = 1;
            Object objAwait = w0VarB2.await(this);
            if (objAwait != coroutine_suspended) {
                w0Var = w0VarB2;
                obj = objAwait;
            }
            return coroutine_suspended;
            yt.a aVar3 = (yt.a) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$3 = aVar3;
            this.label = 2;
            Object objAwait2 = w0VarB.await(this);
            if (objAwait2 != coroutine_suspended) {
                aVar = aVar3;
                obj = objAwait2;
                aVar2 = (a) obj;
                if (aVar == null) {
                    i.this._screenState.setValue(a.C0039a.INSTANCE);
                    return Unit.INSTANCE;
                }
                i.this.magicBandPlusHub = aVar;
                i.this._screenState.setValue(aVar2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,328:1\n289#2:329\n360#3,7:330\n*S KotlinDebug\n*F\n+ 1 HawkeyeChangeThemeModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalViewModel\n*L\n289#1:330,7\n*E\n"})
    public static final class j<T> implements Comparator {
        public j() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int i;
            HawkeyeUiThemeCategory hawkeyeUiThemeCategory = (HawkeyeUiThemeCategory) t;
            List list = i.this.categoriesAndThemesContent;
            List list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesAndThemesContent");
                list = null;
            }
            Iterator it = list.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (Intrinsics.areEqual(((bs.b) it.next()).a(), hawkeyeUiThemeCategory.getId())) {
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i3);
            HawkeyeUiThemeCategory hawkeyeUiThemeCategory2 = (HawkeyeUiThemeCategory) t2;
            List list3 = i.this.categoriesAndThemesContent;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesAndThemesContent");
            } else {
                list2 = list3;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((bs.b) it2.next()).a(), hawkeyeUiThemeCategory2.getId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$onBandUpdateDisplayed$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData = i.this.newAssetData;
            if (hawkeyeMbpAssetsData != null) {
                i.this._screenState.setValue(new a.ThemeChangedSuccessfully(hawkeyeMbpAssetsData));
            } else {
                i.this._screenState.setValue(a.C0039a.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$onNewThemeSelected$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeColorThemesListView.HawkeyeThemeSelectedData $newData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(HawkeyeColorThemesListView.HawkeyeThemeSelectedData hawkeyeThemeSelectedData, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$newData = hawkeyeThemeSelectedData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new l(this.$newData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = i.this.headlessApi;
                yt.a aVar = i.this.magicBandPlusHub;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("magicBandPlusHub");
                    aVar = null;
                }
                qt.d.a aVar2 = new qt.d.a(this.$newData.getSelectedTheme().getAnimationByteArray());
                this.label = 1;
                if (cVar.d(aVar, aVar2, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class m extends FunctionReferenceImpl implements Function0<Unit> {
        m(Object obj) {
            super(0, obj, i.class, "saveSelectedTheme", "saveSelectedTheme()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m411invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m411invoke() throws NoWhenBranchMatchedException {
            ((i) ((CallableReference) this).receiver).g0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class n extends FunctionReferenceImpl implements Function0<Unit> {
        n(Object obj) {
            super(0, obj, i.class, "saveSelectedTheme", "saveSelectedTheme()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m412invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m412invoke() throws NoWhenBranchMatchedException {
            ((i) ((CallableReference) this).receiver).g0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalViewModel$updateBandWithSelectedTheme$1", f = "HawkeyeChangeThemeModalViewModel.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var = i.this._screenState;
                List list = i.this.existingViewTypes;
                as.b bVar = i.this.screenContent;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    bVar = null;
                }
                r0Var.setValue(new a.UpdatingBand(list, bVar.e().getAccessibilityText()));
                com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h hVar = i.this.saveThemeUseCase;
                String str2 = i.this.publicId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(uy.c.PUBLIC_ID);
                    str2 = null;
                }
                String str3 = i.this.selectedThemeId;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedThemeId");
                    str3 = null;
                }
                yt.a aVar = i.this.magicBandPlusHub;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("magicBandPlusHub");
                    aVar = null;
                }
                this.label = 1;
                obj = hVar.a(str2, str3, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                i iVar = i.this;
                HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) success.getData();
                String str4 = i.this.selectedThemeId;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedThemeId");
                    str = null;
                } else {
                    str = str4;
                }
                iVar.newAssetData = HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.b(hawkeyeMbpAssetsData, str, (String) null, (Map) null, (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor) null, 14, (Object) null);
                i.this.e0();
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                i.this.d0();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public i(@NotNull hr.b<as.b> bVar, @NotNull hr.b<List<bs.b>> bVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h hVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull HawkeyeChangeThemeAnalyticsHelper hawkeyeChangeThemeAnalyticsHelper, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, @NotNull gt.a aVar2) {
        Intrinsics.checkNotNullParameter(bVar, "screenContentRepository");
        Intrinsics.checkNotNullParameter(bVar2, "themeCategoriesContentRepository");
        Intrinsics.checkNotNullParameter(kVar, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(hVar, "saveThemeUseCase");
        Intrinsics.checkNotNullParameter(fVar, "getMbpPhysicalDeviceUseCase");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(hawkeyeChangeThemeAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar, "getMagicBandPlusHubWithVid");
        Intrinsics.checkNotNullParameter(aVar2, "getMbpAssets");
        this.screenContentRepository = bVar;
        this.themeCategoriesContentRepository = bVar2;
        this.viewTypeFactory = kVar;
        this.saveThemeUseCase = hVar;
        this.getMbpPhysicalDeviceUseCase = fVar;
        this.headlessApi = cVar;
        this.crashHelper = oVar;
        this.analyticsHelper = hawkeyeChangeThemeAnalyticsHelper;
        this.getMagicBandPlusHubWithVid = aVar;
        this.getMbpAssets = aVar2;
        this._screenState = new r0<>();
        this.existingViewTypes = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(String str, Continuation<? super yt.a> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objJ = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            bVar.L$0 = str;
            bVar.label = 1;
            objJ = cVar.j(bVar);
            if (objJ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) bVar.L$0;
            ResultKt.throwOnFailure(objJ);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        return (yt.a) objJ;
        Result.Success successA = ct.a.a((ju.a) objJ);
        if (!(successA instanceof Result.Success)) {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            return null;
        }
        zt.b bVarA = this.getMagicBandPlusHubWithVid.a(str, (List) successA.getData());
        if (bVarA == null) {
            return null;
        }
        bVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
        bVar.L$1 = SpillingKt.nullOutSpilledVariable(successA);
        bVar.L$2 = SpillingKt.nullOutSpilledVariable(bVarA);
        bVar.I$0 = 0;
        bVar.label = 2;
        objJ = Q(bVarA, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object Q(zt.b bVar, Continuation<? super yt.a> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objI = cVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            com.disney.wdpro.hawkeye.headless.api.c cVar3 = this.headlessApi;
            p0 p0VarA = s1.a(this);
            cVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
            cVar2.label = 1;
            objI = com.disney.wdpro.hawkeye.headless.api.c.i(cVar3, p0VarA, bVar, 0L, (zt.a) null, cVar2, 12, (Object) null);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        Result.Success successA = ct.a.a((ju.a) objI);
        if (successA instanceof Result.Success) {
            return (yt.a) successA.getData();
        }
        if (!(successA instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(String str, Continuation<? super a> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objInvoke = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            gt.a aVar = this.getMbpAssets;
            dVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
            dVar.label = 1;
            objInvoke = aVar.invoke(str, dVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            return S((List) success.getData());
        }
        if (success instanceof Result.Failure) {
            return a.C0039a.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final a S(List<ft.a> allowedThemes) throws NoWhenBranchMatchedException {
        this.guestAllowedThemeCategories = allowedThemes;
        List<HawkeyeUiThemeCategory> listZ = Z(allowedThemes);
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar = this.viewTypeFactory;
        as.b bVar = this.screenContent;
        as.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar = null;
        }
        Result.Success successA = kVar.a(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k.a.ThemesRetrieved(bVar, listZ, new e(this)));
        if (!(successA instanceof Result.Success)) {
            if (successA instanceof Result.Failure) {
                return a.C0039a.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        HawkeyeChangeThemeAnalyticsHelper hawkeyeChangeThemeAnalyticsHelper = this.analyticsHelper;
        HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData = this.analyticsData;
        if (analyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
            analyticsData = null;
        }
        hawkeyeChangeThemeAnalyticsHelper.c(analyticsData);
        this.existingViewTypes = (List) successA.getData();
        as.b bVar3 = this.screenContent;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            bVar2 = bVar3;
        }
        return new a.DisplayThemesForSelection(bVar2.d(), this.existingViewTypes);
    }

    private final List<HawkeyeThemeView.HawkeyeThemeUiModel> T(List<ft.a.a> guestThemes, List<bs.a> contentThemes) {
        String str;
        Object next;
        ArrayList arrayList = new ArrayList();
        for (ft.a.a aVar : guestThemes) {
            Iterator<T> it = contentThemes.iterator();
            do {
                str = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((bs.a) next).b(), aVar.a()));
            bs.a aVar2 = (bs.a) next;
            if (aVar2 != null && !aVar2.a().isEmpty()) {
                String strA = aVar.a();
                TextWithAccessibility textWithAccessibilityC = aVar2.c();
                List listA = aVar2.a();
                byte[] bArrB = aVar.b();
                String str2 = this.selectedThemeId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedThemeId");
                } else {
                    str = str2;
                }
                arrayList.add(new HawkeyeThemeView.HawkeyeThemeUiModel(strA, textWithAccessibilityC, listA, bArrB, Intrinsics.areEqual(str, aVar.a()), 0, 0, 96, null));
            }
        }
        List<HawkeyeThemeView.HawkeyeThemeUiModel> list = CollectionsKt.toList(CollectionsKt.sortedWith(arrayList, new f(contentThemes)));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel = (HawkeyeThemeView.HawkeyeThemeUiModel) obj;
            hawkeyeThemeUiModel.j(list.size());
            hawkeyeThemeUiModel.h(i2);
            i = i2;
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e0, code lost:
    
        if (r12 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(Continuation<? super yt.a> continuation) throws NoWhenBranchMatchedException {
        g gVar;
        HawkeyeHubGuest hawkeyeHubGuest;
        int i;
        Object next;
        zt.b bVarD;
        String strG;
        String str;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.label = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objQ = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = gVar.I$0;
                hawkeyeHubGuest = (HawkeyeHubGuest) gVar.L$0;
                ResultKt.throwOnFailure(objQ);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objQ);
            }
            return (yt.a) objQ;
        }
        ResultKt.throwOnFailure(objQ);
        HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
        if (hawkeyeHubGuest2 == null) {
            return null;
        }
        com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar = this.getMbpPhysicalDeviceUseCase;
        String strB = hawkeyeHubGuest2.d().b();
        gVar.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeHubGuest2);
        gVar.I$0 = 0;
        gVar.label = 1;
        Object objInvoke = fVar.invoke(strB, gVar);
        if (objInvoke != coroutine_suspended) {
            hawkeyeHubGuest = hawkeyeHubGuest2;
            objQ = objInvoke;
            i = 0;
        }
        return coroutine_suspended;
        Result.Success success = (Result) objQ;
        if (!(success instanceof Result.Success)) {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            return null;
        }
        Iterator it = ((Iterable) success.getData()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            strG = ((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g();
            str = this.vid;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vid");
                str = null;
            }
        } while (!Intrinsics.areEqual(strG, str));
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
        if (hawkeyeMbpBaseInfoWithPhysicalDevice == null || (bVarD = hawkeyeMbpBaseInfoWithPhysicalDevice.d()) == null) {
            return null;
        }
        gVar.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeHubGuest);
        gVar.L$1 = SpillingKt.nullOutSpilledVariable(success);
        gVar.L$2 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpBaseInfoWithPhysicalDevice);
        gVar.L$3 = SpillingKt.nullOutSpilledVariable(bVarD);
        gVar.I$0 = i;
        gVar.I$1 = 0;
        gVar.I$2 = 0;
        gVar.label = 2;
        objQ = Q(bVarD, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final as.b V() throws NoWhenBranchMatchedException {
        Result.Success content = this.screenContentRepository.getContent();
        if (content instanceof Result.Success) {
            return (as.b) content.getData();
        }
        if (!(content instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        f0(((Result.Failure) content).getException());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<bs.b> W() throws NoWhenBranchMatchedException {
        Result.Success content = this.themeCategoriesContentRepository.getContent();
        if (content instanceof Result.Success) {
            return (List) content.getData();
        }
        if (!(content instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        f0(((Result.Failure) content).getException());
        return null;
    }

    private final List<HawkeyeUiThemeCategory> Z(List<ft.a> guestThemeCategories) {
        ArrayList arrayList = new ArrayList();
        for (ft.a aVar : guestThemeCategories) {
            List<bs.b> list = this.categoriesAndThemesContent;
            Object obj = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesAndThemesContent");
                list = null;
            }
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((bs.b) obj2).a(), aVar.a())) {
                    obj = obj2;
                    break;
                }
            }
            bs.b bVar = (bs.b) obj;
            if (bVar != null) {
                List<HawkeyeThemeView.HawkeyeThemeUiModel> listT = T(aVar.b(), bVar.c());
                List<HawkeyeThemeView.HawkeyeThemeUiModel> list2 = listT;
                if (list2 != null && !list2.isEmpty()) {
                    arrayList.add(new HawkeyeUiThemeCategory(aVar.a(), bVar.b(), listT));
                }
            }
        }
        return CollectionsKt.toList(CollectionsKt.sortedWith(arrayList, new j()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d0() throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar = this.viewTypeFactory;
        as.b bVar = this.screenContent;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar = null;
        }
        Result.Success successA = kVar.a(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k.a.DisplaySaveCta(bVar, this.existingViewTypes, new n(this)));
        if (successA instanceof Result.Success) {
            this.existingViewTypes = (List) successA.getData();
            this._screenState.setValue(a.C0039a.INSTANCE);
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this._screenState.setValue(a.C0039a.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e0() throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar = this.viewTypeFactory;
        as.b bVar = this.screenContent;
        HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar = null;
        }
        Result.Success successA = kVar.a(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k.a.BandUpdated(bVar, this.existingViewTypes));
        if (!(successA instanceof Result.Success)) {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this._screenState.setValue(a.C0039a.INSTANCE);
            return;
        }
        this.existingViewTypes = (List) successA.getData();
        r0<a> r0Var = this._screenState;
        List<? extends MADiffUtilAdapterItem> list = this.existingViewTypes;
        as.b bVar2 = this.screenContent;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar2 = null;
        }
        r0Var.setValue(new a.BandUpdated(list, bVar2.a().d().getAccessibilityText()));
        HawkeyeChangeThemeAnalyticsHelper hawkeyeChangeThemeAnalyticsHelper = this.analyticsHelper;
        String str = this.defaultThemeId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultThemeId");
            str = null;
        }
        String str2 = this.selectedThemeId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedThemeId");
            str2 = null;
        }
        HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData2 = this.analyticsData;
        if (analyticsData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
        } else {
            analyticsData = analyticsData2;
        }
        hawkeyeChangeThemeAnalyticsHelper.b(str, str2, analyticsData);
    }

    private final void f0(Exception exception) {
        this.crashHelper.recordHandledException(exception);
        this._screenState.setValue(a.C0039a.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g0() throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar = this.viewTypeFactory;
        as.b bVar = this.screenContent;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar = null;
        }
        Result.Success successA = kVar.a(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k.a.UpdatingBand(bVar, this.existingViewTypes));
        if (successA instanceof Result.Success) {
            this.existingViewTypes = (List) successA.getData();
            h0();
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this._screenState.setValue(a.C0039a.INSTANCE);
        }
    }

    private final void h0() {
        this.updateThemeJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new o(null), 3, (Object) null);
    }

    public final void X(@NotNull HawkeyeHubGuest guest, @NotNull String publicId, @NotNull String vid, @NotNull String selectedThemeId, @NotNull HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(publicId, uy.c.PUBLIC_ID);
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(selectedThemeId, "selectedThemeId");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        if (this.magicBandPlusHub != null) {
            return;
        }
        this.guest = guest;
        this.publicId = publicId;
        this.vid = vid;
        this.selectedThemeId = selectedThemeId;
        this.defaultThemeId = selectedThemeId;
        this.analyticsData = analyticsData;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0040i(publicId, null), 3, (Object) null);
    }

    public final void Y(@NotNull String vid, @NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo mbpDetails, @NotNull HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(mbpDetails, "mbpDetails");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.vid = vid;
        this.publicId = mbpDetails.c();
        this.mbpDetails = mbpDetails;
        this.analyticsData = analyticsData;
        this.selectedThemeId = mbpDetails.e().a().a().c();
        this.defaultThemeId = mbpDetails.e().a().a().c();
        as.b bVarV = V();
        if (bVarV == null) {
            return;
        }
        this.screenContent = bVarV;
        List<bs.b> listW = W();
        if (listW == null) {
            return;
        }
        this.categoriesAndThemesContent = listW;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(vid, null), 3, (Object) null);
    }

    public final void b0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(null), 3, (Object) null);
    }

    public final void c0(@NotNull HawkeyeColorThemesListView.HawkeyeThemeSelectedData newData) {
        Object newThemeSelected;
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.selectedThemeId = newData.getSelectedTheme().getId();
        r0<a> r0Var = this._screenState;
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k kVar = this.viewTypeFactory;
        as.b bVar = this.screenContent;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            bVar = null;
        }
        Result.Success successA = kVar.a(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k.a.DisplaySaveCta(bVar, this.existingViewTypes, new m(this)));
        if (successA instanceof Result.Success) {
            this.existingViewTypes = (List) successA.getData();
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(newData, null), 3, (Object) null);
            newThemeSelected = new a.NewThemeSelected(this.existingViewTypes);
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            newThemeSelected = a.C0039a.INSTANCE;
        }
        r0Var.setValue(newThemeSelected);
    }

    @NotNull
    public final m0<a> getScreenState() {
        return this._screenState;
    }

    public final void r() {
        f2 f2Var = this.updateThemeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
