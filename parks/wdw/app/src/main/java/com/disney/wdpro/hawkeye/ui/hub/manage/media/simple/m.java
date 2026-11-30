package com.disney.wdpro.hawkeye.ui.hub.manage.media.simple;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0002yzBe\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010$J9\u0010,\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0'0)j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0'`+2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020 0'H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\"2\u0006\u00104\u001a\u0002032\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u00020\"2\n\b\u0002\u00107\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u00020\"2\n\b\u0002\u0010:\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bA\u0010\u001eJ\r\u0010B\u001a\u00020\"¢\u0006\u0004\bB\u0010CJ7\u0010J\u001a\u00020\"2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u0002032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u000203¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\"2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\u00020\"2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\"¢\u0006\u0004\bT\u0010CJ\r\u0010U\u001a\u00020\"¢\u0006\u0004\bU\u0010CR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010VR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010WR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010XR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010YR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010ZR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010]R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020>0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020*0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010aR\u0016\u0010b\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020*0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010`R\u0016\u0010f\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010I\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010hR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010iR\u0016\u0010j\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010cR\"\u0010o\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020n\u0018\u00010m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020 0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010aR\u0018\u0010:\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010hR\u0016\u0010q\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010hR\u0016\u0010F\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010hR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010rR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020>0s8F¢\u0006\u0006\u001a\u0004\bc\u0010tR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020*0s8F¢\u0006\u0006\u001a\u0004\bv\u0010t¨\u0006{"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "singleJobManager", "Lhx/d;", "viewItemsMapper", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "updateProductStateUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "getProducts", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaCategory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lhr/b;", "Lks/b;", "contentRepository", "Llr/a;", "simpleMediaConfigurationRepository", "Luy/a;", "deepLinkNavigator", "Law/j;", "simpleMediaAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;Lhx/d;Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;Lcom/disney/wdpro/hawkeye/domain/media/a;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Lcom/disney/wdpro/analytics/o;Lhr/b;Lhr/b;Luy/a;Law/j;)V", "Lix/b;", uy.c.MEDIA_TYPE, "", "d0", "(Lix/b;)Z", "c0", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "media", "", "l0", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;)V", "n0", "i0", "", "products", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lix/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "h0", "(Ljava/util/List;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lvs/a;", "action", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "X", "(Lvs/a;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "xbandId", "V", "(Ljava/lang/String;Lvs/a;)V", "loadingMessage", "T", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "alertMessage", "p0", "(Ljava/lang/String;)V", "content", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "k0", "(Lks/b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "e0", "o0", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "mediaNameAccessibility", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", uy.c.PUBLIC_ID, "b0", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Ljava/lang/String;Lix/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;Ljava/lang/String;)V", "Lcv/b;", "selectedMedia", "W", "(Lcv/b;)V", "", "position", "j0", "(I)V", "f0", "m0", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "Lhx/d;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "Lcom/disney/wdpro/analytics/o;", "Luy/a;", "Law/j;", "Landroidx/lifecycle/r0;", "_viewStateLiveData", "Landroidx/lifecycle/r0;", "Ljava/util/List;", "isMediaLinkable", "Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "_selectedMediaLiveData", "selectedMediaPosition", "I", "Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "viewContent", "Lks/b;", "isViewShowed", "", "Llr/a$b;", "mediaTypeConfiguration", "Ljava/util/Map;", uy.c.GUEST_ID, "Lix/b;", "Landroidx/lifecycle/m0;", "()Landroidx/lifecycle/m0;", "viewStateLiveData", "Y", "selectedMediaLiveData", "Companion", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageSimpleMediaViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageSimpleMediaViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,438:1\n1617#2,9:439\n1869#2:448\n1870#2:450\n1626#2:451\n1#3:449\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageSimpleMediaViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaViewModel\n*L\n302#1:439,9\n302#1:448\n302#1:450\n302#1:451\n302#1:449\n*E\n"})
public final class m extends r1 implements MACoreCollectionExtensions {

    @NotNull
    private static final String INITIALIZATION_JOB_TAG = "simple_media_initialization_tag";

    @NotNull
    private final r0<ix.a> _selectedMediaLiveData;

    @NotNull
    private final r0<b> _viewStateLiveData;

    @Nullable
    private String alertMessage;
    private HawkeyeSettingsModalAnalyticsData analyticsData;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.a getProducts;
    private HawkeyeHubGuest guest;
    private String guestId;
    private boolean isMediaLinkable;
    private boolean isViewShowed;

    @NotNull
    private List<? extends ix.a> media;

    @NotNull
    private final HawkeyeGuestProduct.b mediaCategory;
    private String mediaNameAccessibility;

    @Nullable
    private ix.b mediaType;

    @Nullable
    private final Map<String, lr.a.b> mediaTypeConfiguration;

    @NotNull
    private List<HawkeyeGuestProduct> products;

    @NotNull
    private String publicId;
    private int selectedMediaPosition;

    @NotNull
    private final aw.j simpleMediaAnalyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.b singleJobManager;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.d updateProductStateUseCase;

    @Nullable
    private final ks.b viewContent;

    @NotNull
    private final hx.d viewItemsMapper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "", "<init>", "()V", "d", "e", "h", "b", "f", "i", "a", "c", "g", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$g;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$i;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "", "showBanner", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeneralError extends b {
            public static final int $stable = 0;
            private final boolean showBanner;

            public GeneralError(boolean z) {
                super(null);
                this.showBanner = z;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getShowBanner() {
                return this.showBanner;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GeneralError) && this.showBanner == ((GeneralError) other).showBanner;
            }

            public int hashCode() {
                return Boolean.hashCode(this.showBanner);
            }

            @NotNull
            public String toString() {
                return "GeneralError(showBanner=" + this.showBanner + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "", "Lix/a;", "media", "", "positionToSelect", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b$a;", "linkMore", "<init>", "(Ljava/util/List;ILcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HasMedia extends b {
            public static final int $stable = 8;

            @Nullable
            private final LinkMore linkMore;

            @NotNull
            private final List<ix.a> media;
            private final int positionToSelect;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$b$a, reason: from toString */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$b$a;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class LinkMore {
                public static final int $stable = 8;

                @NotNull
                private final MAAssetType icon;

                @NotNull
                private final TextWithAccessibility text;

                public LinkMore(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
                    Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                    this.icon = mAAssetType;
                    this.text = textWithAccessibility;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final MAAssetType getIcon() {
                    return this.icon;
                }

                @NotNull
                /* JADX INFO: renamed from: b, reason: from getter */
                public final TextWithAccessibility getText() {
                    return this.text;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LinkMore)) {
                        return false;
                    }
                    LinkMore linkMore = (LinkMore) other;
                    return Intrinsics.areEqual(this.icon, linkMore.icon) && Intrinsics.areEqual(this.text, linkMore.text);
                }

                public int hashCode() {
                    return (this.icon.hashCode() * 31) + this.text.hashCode();
                }

                @NotNull
                public String toString() {
                    return "LinkMore(icon=" + this.icon + ", text=" + this.text + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public HasMedia(@NotNull List<? extends ix.a> list, int i, @Nullable LinkMore linkMore) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "media");
                this.media = list;
                this.positionToSelect = i;
                this.linkMore = linkMore;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final LinkMore getLinkMore() {
                return this.linkMore;
            }

            @NotNull
            public final List<ix.a> b() {
                return this.media;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getPositionToSelect() {
                return this.positionToSelect;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HasMedia)) {
                    return false;
                }
                HasMedia hasMedia = (HasMedia) other;
                return Intrinsics.areEqual(this.media, hasMedia.media) && this.positionToSelect == hasMedia.positionToSelect && Intrinsics.areEqual(this.linkMore, hasMedia.linkMore);
            }

            public int hashCode() {
                int iHashCode = ((this.media.hashCode() * 31) + Integer.hashCode(this.positionToSelect)) * 31;
                LinkMore linkMore = this.linkMore;
                return iHashCode + (linkMore == null ? 0 : linkMore.hashCode());
            }

            @NotNull
            public String toString() {
                return "HasMedia(media=" + this.media + ", positionToSelect=" + this.positionToSelect + ", linkMore=" + this.linkMore + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "", "hide", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HideView extends b {
            public static final int $stable = 0;
            private final boolean hide;

            public HideView(boolean z) {
                super(null);
                this.hide = z;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getHide() {
                return this.hide;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HideView) && this.hide == ((HideView) other).hide;
            }

            public int hashCode() {
                return Boolean.hashCode(this.hide);
            }

            @NotNull
            public String toString() {
                return "HideView(hide=" + this.hide + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$d, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loaderText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
                this.loaderText = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderText, ((Loading) other).loaderText);
            }

            public int hashCode() {
                return this.loaderText.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderText=" + this.loaderText + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$e, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "", "isMediaLinkable", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Z", "b", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadingDetails extends b {
            public static final int $stable = 8;
            private final boolean isMediaLinkable;

            @NotNull
            private final TextWithAccessibility loaderText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadingDetails(@NotNull TextWithAccessibility textWithAccessibility, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
                this.loaderText = textWithAccessibility;
                this.isMediaLinkable = z;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getIsMediaLinkable() {
                return this.isMediaLinkable;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadingDetails)) {
                    return false;
                }
                LoadingDetails loadingDetails = (LoadingDetails) other;
                return Intrinsics.areEqual(this.loaderText, loadingDetails.loaderText) && this.isMediaLinkable == loadingDetails.isMediaLinkable;
            }

            public int hashCode() {
                return (this.loaderText.hashCode() * 31) + Boolean.hashCode(this.isMediaLinkable);
            }

            @NotNull
            public String toString() {
                return "LoadingDetails(loaderText=" + this.loaderText + ", isMediaLinkable=" + this.isMediaLinkable + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$f, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "linkMoreIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "linkMoreText", "", "noMediaAssetAccessibility", "linkMediaMessage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/lang/String;", "d", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NoMedia extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility linkMediaMessage;

            @NotNull
            private final MAAssetType linkMoreIcon;

            @NotNull
            private final TextWithAccessibility linkMoreText;

            @NotNull
            private final String noMediaAssetAccessibility;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoMedia(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(mAAssetType, "linkMoreIcon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "linkMoreText");
                Intrinsics.checkNotNullParameter(str, "noMediaAssetAccessibility");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "linkMediaMessage");
                this.linkMoreIcon = mAAssetType;
                this.linkMoreText = textWithAccessibility;
                this.noMediaAssetAccessibility = str;
                this.linkMediaMessage = textWithAccessibility2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLinkMediaMessage() {
                return this.linkMediaMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getLinkMoreIcon() {
                return this.linkMoreIcon;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getLinkMoreText() {
                return this.linkMoreText;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getNoMediaAssetAccessibility() {
                return this.noMediaAssetAccessibility;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoMedia)) {
                    return false;
                }
                NoMedia noMedia = (NoMedia) other;
                return Intrinsics.areEqual(this.linkMoreIcon, noMedia.linkMoreIcon) && Intrinsics.areEqual(this.linkMoreText, noMedia.linkMoreText) && Intrinsics.areEqual(this.noMediaAssetAccessibility, noMedia.noMediaAssetAccessibility) && Intrinsics.areEqual(this.linkMediaMessage, noMedia.linkMediaMessage);
            }

            public int hashCode() {
                return (((((this.linkMoreIcon.hashCode() * 31) + this.linkMoreText.hashCode()) * 31) + this.noMediaAssetAccessibility.hashCode()) * 31) + this.linkMediaMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "NoMedia(linkMoreIcon=" + this.linkMoreIcon + ", linkMoreText=" + this.linkMoreText + ", noMediaAssetAccessibility=" + this.noMediaAssetAccessibility + ", linkMediaMessage=" + this.linkMediaMessage + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$g, reason: from toString */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\u000eR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$g;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "Lkr/e;", "emptyScreenError", "", CallDialogFragment.MESSAGE_ARGS, "title", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "", "action", "<init>", "(Lkr/e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "b", "()Lkr/e;", "Ljava/lang/String;", "c", "d", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProductFetchError extends b {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> action;

            @NotNull
            private final kr.e emptyScreenError;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProductFetchError(@NotNull kr.e eVar, @NotNull String str, @NotNull String str2, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(eVar, "emptyScreenError");
                Intrinsics.checkNotNullParameter(str, CallDialogFragment.MESSAGE_ARGS);
                Intrinsics.checkNotNullParameter(str2, "title");
                this.emptyScreenError = eVar;
                this.message = str;
                this.title = str2;
                this.action = function1;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> a() {
                return this.action;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final kr.e getEmptyScreenError() {
                return this.emptyScreenError;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductFetchError)) {
                    return false;
                }
                ProductFetchError productFetchError = (ProductFetchError) other;
                return Intrinsics.areEqual(this.emptyScreenError, productFetchError.emptyScreenError) && Intrinsics.areEqual(this.message, productFetchError.message) && Intrinsics.areEqual(this.title, productFetchError.title) && Intrinsics.areEqual(this.action, productFetchError.action);
            }

            public int hashCode() {
                int iHashCode = ((((this.emptyScreenError.hashCode() * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31;
                Function1<MABannerAction, Unit> function1 = this.action;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "ProductFetchError(emptyScreenError=" + this.emptyScreenError + ", message=" + this.message + ", title=" + this.title + ", action=" + this.action + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.m$b$h, reason: from toString */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "", "Lix/a;", "media", "", "position", "Lvs/a;", "updatedaction", "<init>", "(Ljava/util/List;ILvs/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "I", "b", "Lvs/a;", "c", "()Lvs/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateMedia extends b {
            public static final int $stable = 8;

            @NotNull
            private final List<ix.a> media;
            private final int position;

            @NotNull
            private final vs.a updatedaction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public UpdateMedia(@NotNull List<? extends ix.a> list, int i, @NotNull vs.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "media");
                Intrinsics.checkNotNullParameter(aVar, "updatedaction");
                this.media = list;
                this.position = i;
                this.updatedaction = aVar;
            }

            @NotNull
            public final List<ix.a> a() {
                return this.media;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getPosition() {
                return this.position;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final vs.a getUpdatedaction() {
                return this.updatedaction;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateMedia)) {
                    return false;
                }
                UpdateMedia updateMedia = (UpdateMedia) other;
                return Intrinsics.areEqual(this.media, updateMedia.media) && this.position == updateMedia.position && this.updatedaction == updateMedia.updatedaction;
            }

            public int hashCode() {
                return (((this.media.hashCode() * 31) + Integer.hashCode(this.position)) * 31) + this.updatedaction.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateMedia(media=" + this.media + ", position=" + this.position + ", updatedaction=" + this.updatedaction + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b$i;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class i extends b {
            public static final int $stable = 0;

            @NotNull
            public static final i INSTANCE = new i();

            private i() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ix.b.values().length];
            try {
                iArr[ix.b.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ix.b.ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ix.b.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HawkeyeHubGuest.c.values().length];
            try {
                iArr2[HawkeyeHubGuest.c.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[HawkeyeHubGuest.c.ADMISSION_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HawkeyeHubGuest.c.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.HawkeyeManageSimpleMediaViewModel$callGetProductsService$1", f = "HawkeyeManageSimpleMediaViewModel.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeManageSimpleMediaViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageSimpleMediaViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaViewModel$callGetProductsService$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,438:1\n1878#2,3:439\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageSimpleMediaViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaViewModel$callGetProductsService$1\n*L\n331#1:439,3\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(m mVar, MABannerAction mABannerAction) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            HawkeyeHubGuest hawkeyeHubGuest;
            String str;
            HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData;
            if (mABannerAction instanceof MABannerAction.Retry) {
                HawkeyeHubGuest hawkeyeHubGuest2 = mVar.guest;
                if (hawkeyeHubGuest2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    hawkeyeHubGuest = null;
                } else {
                    hawkeyeHubGuest = hawkeyeHubGuest2;
                }
                String str2 = mVar.mediaNameAccessibility;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaNameAccessibility");
                    str = null;
                } else {
                    str = str2;
                }
                ix.b bVar = mVar.mediaType;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = mVar.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                } else {
                    hawkeyeSettingsModalAnalyticsData = hawkeyeSettingsModalAnalyticsData2;
                }
                mVar.b0(hawkeyeHubGuest, str, bVar, hawkeyeSettingsModalAnalyticsData, mVar.publicId);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new d(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object productFetchError;
            ks.b.c cVarV;
            kr.e eVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = m.this._viewStateLiveData;
                com.disney.wdpro.hawkeye.domain.media.a aVar = m.this.getProducts;
                String str = m.this.guestId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                    str = null;
                }
                HawkeyeGuestProduct.b bVar = m.this.mediaCategory;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objA = aVar.a(str, bVar, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = objA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                Result.Success successH0 = m.this.h0((List) success2.getData());
                if (successH0 instanceof Result.Success) {
                    Result.Success success3 = successH0;
                    if (((Collection) success3.getData()).isEmpty()) {
                        m mVar = m.this;
                        productFetchError = mVar.k0(mVar.viewContent);
                    } else {
                        m.this.products = (List) success2.getData();
                        m.this.media = (List) success3.getData();
                        ks.b.e eVar = m.this.viewContent;
                        ks.b.e eVar2 = eVar instanceof ks.b.e ? eVar : null;
                        b.HasMedia.LinkMore linkMore = (eVar2 == null || (cVarV = eVar2.v()) == null || (eVarA = cVarV.a()) == null) ? null : new b.HasMedia.LinkMore(eVarA.c(), eVarA.d());
                        int i2 = 0;
                        m.this.isMediaLinkable = linkMore != null;
                        m.q0(m.this, null, 1, null);
                        Iterable iterable = (Iterable) success2.getData();
                        m mVar2 = m.this;
                        for (Object obj2 : iterable) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((HawkeyeGuestProduct) obj2).b(), mVar2.publicId)) {
                                mVar2.selectedMediaPosition = i2;
                                mVar2.publicId = "";
                            }
                            i2 = i3;
                        }
                        productFetchError = new b.HasMedia(m.this.media, m.this.selectedMediaPosition, linkMore);
                    }
                } else {
                    if (!(successH0 instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m.this.crashHelper.recordHandledException(((Result.Failure) successH0).getException());
                    productFetchError = b.i.INSTANCE;
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                kr.e eVarA2 = m.this.viewContent.q().a();
                String text = m.this.viewContent.q().b().a().getText();
                String text2 = m.this.viewContent.q().b().b().getText();
                final m mVar3 = m.this;
                productFetchError = new b.ProductFetchError(eVarA2, text, text2, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.n
                    public final Object invoke(Object obj3) {
                        return m.d.b(mVar3, (MABannerAction) obj3);
                    }
                });
            }
            r0Var.setValue(productFetchError);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.HawkeyeManageSimpleMediaViewModel$callUpdateProductState$1", f = "HawkeyeManageSimpleMediaViewModel.kt", i = {0}, l = {238}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vs.a $action;
        final /* synthetic */ String $xbandId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(vs.a aVar, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$action = aVar;
            this.$xbandId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(ix.a aVar, ix.a aVar2) {
            return Intrinsics.areEqual(aVar2.getId().getText(), aVar.getId().getText());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ix.a e(ix.a aVar, ix.a aVar2) {
            return aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = m.this.new e(this.$action, this.$xbandId, continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m.this._viewStateLiveData.setValue(new b.LoadingDetails(m.this.X(this.$action), m.this.isMediaLinkable));
                com.disney.wdpro.hawkeye.domain.products.usecase.d dVar = m.this.updateProductStateUseCase;
                String str = m.this.guestId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                    str = null;
                }
                com.disney.wdpro.hawkeye.domain.products.usecase.c cVar = new com.disney.wdpro.hawkeye.domain.products.usecase.c(str, this.$xbandId, (String) null, this.$action, 4, (DefaultConstructorMarker) null);
                this.L$0 = p0Var;
                this.label = 1;
                obj = dVar.a(cVar, this);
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
                Result.Success successH0 = m.this.h0(CollectionsKt.listOf(((HawkeyeProduct) success.getData()).f()));
                if (successH0 instanceof Result.Success) {
                    final ix.a aVar = (ix.a) CollectionsKt.firstOrNull((List) successH0.getData());
                    if (aVar != null) {
                        m mVar = m.this;
                        vs.a aVar2 = this.$action;
                        mVar.media = mVar.update(mVar.media, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.o
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(m.e.d(aVar, (ix.a) obj2));
                            }
                        }, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.p
                            public final Object invoke(Object obj2) {
                                return m.e.e(aVar, (ix.a) obj2);
                            }
                        });
                        mVar._viewStateLiveData.setValue(new b.UpdateMedia(mVar.media, mVar.selectedMediaPosition, aVar2));
                    } else {
                        m mVar2 = m.this;
                        mVar2._viewStateLiveData.setValue(new b.GeneralError(mVar2.isViewShowed));
                    }
                } else {
                    m.this._viewStateLiveData.setValue(new b.GeneralError(m.this.isViewShowed));
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                m.this._viewStateLiveData.setValue(b.i.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<HawkeyeGuestProduct, Unit> {
        f(Object obj) {
            super(1, obj, m.class, "reActivateMedia", "reActivateMedia(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;)V", 0);
        }

        public final void a(HawkeyeGuestProduct hawkeyeGuestProduct) {
            Intrinsics.checkNotNullParameter(hawkeyeGuestProduct, "p0");
            ((m) ((CallableReference) this).receiver).l0(hawkeyeGuestProduct);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((HawkeyeGuestProduct) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<HawkeyeGuestProduct, Unit> {
        g(Object obj) {
            super(1, obj, m.class, "reportAsLost", "reportAsLost(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;)V", 0);
        }

        public final void a(HawkeyeGuestProduct hawkeyeGuestProduct) {
            Intrinsics.checkNotNullParameter(hawkeyeGuestProduct, "p0");
            ((m) ((CallableReference) this).receiver).n0(hawkeyeGuestProduct);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((HawkeyeGuestProduct) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function1<HawkeyeGuestProduct, Unit> {
        h(Object obj) {
            super(1, obj, m.class, "mediaFound", "mediaFound(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;)V", 0);
        }

        public final void a(HawkeyeGuestProduct hawkeyeGuestProduct) {
            Intrinsics.checkNotNullParameter(hawkeyeGuestProduct, "p0");
            ((m) ((CallableReference) this).receiver).i0(hawkeyeGuestProduct);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((HawkeyeGuestProduct) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public m(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, @NotNull hx.d dVar, @NotNull com.disney.wdpro.hawkeye.domain.products.usecase.d dVar2, @NotNull com.disney.wdpro.hawkeye.domain.media.a aVar, @NotNull HawkeyeGuestProduct.b bVar2, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull hr.b<ks.b> bVar3, @NotNull hr.b<lr.a> bVar4, @NotNull uy.a aVar2, @NotNull aw.j jVar) throws NoWhenBranchMatchedException {
        ks.b bVar5;
        Intrinsics.checkNotNullParameter(bVar, "singleJobManager");
        Intrinsics.checkNotNullParameter(dVar, "viewItemsMapper");
        Intrinsics.checkNotNullParameter(dVar2, "updateProductStateUseCase");
        Intrinsics.checkNotNullParameter(aVar, "getProducts");
        Intrinsics.checkNotNullParameter(bVar2, "mediaCategory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar3, "contentRepository");
        Intrinsics.checkNotNullParameter(bVar4, "simpleMediaConfigurationRepository");
        Intrinsics.checkNotNullParameter(aVar2, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(jVar, "simpleMediaAnalyticsHelper");
        this.singleJobManager = bVar;
        this.viewItemsMapper = dVar;
        this.updateProductStateUseCase = dVar2;
        this.getProducts = aVar;
        this.mediaCategory = bVar2;
        this.crashHelper = oVar;
        this.deepLinkNavigator = aVar2;
        this.simpleMediaAnalyticsHelper = jVar;
        this._viewStateLiveData = new r0<>();
        this.media = CollectionsKt.emptyList();
        this._selectedMediaLiveData = new r0<>();
        this.publicId = "";
        this.products = CollectionsKt.emptyList();
        Map<String, lr.a.b> mapA = null;
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.d(bVar, s1.a(this), null, 2, null);
        Result.Success content = bVar3.getContent();
        if (content instanceof Result.Success) {
            bVar5 = (ks.b) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(((Result.Failure) content).getException());
            bVar5 = null;
        }
        this.viewContent = bVar5;
        Result.Success content2 = bVar4.getContent();
        if (content2 instanceof Result.Success) {
            mapA = ((lr.a) content2.getData()).a();
        } else {
            if (!(content2 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(((Result.Failure) content2).getException());
        }
        this.mediaTypeConfiguration = mapA;
    }

    private final void T(TextWithAccessibility loadingMessage) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        ix.b bVar;
        if (this.viewContent == null) {
            this._viewStateLiveData.setValue(b.i.INSTANCE);
            return;
        }
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        List listA = hawkeyeHubGuest.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            int i = c.$EnumSwitchMapping$1[((HawkeyeHubGuest.c) it.next()).ordinal()];
            if (i == 1) {
                bVar = ix.b.MAGIC_BAND;
            } else if (i != 2) {
                bVar = i != 3 ? null : ix.b.MAIN_ENTRANCE_PASS;
            } else {
                bVar = ix.b.ADMISSION;
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        if (!CollectionsKt.contains(arrayList, this.mediaType)) {
            this._viewStateLiveData.setValue(new b.HideView(true));
            return;
        }
        this._viewStateLiveData.setValue(new b.HideView(false));
        r0<b> r0Var = this._viewStateLiveData;
        if (loadingMessage == null) {
            loadingMessage = this.viewContent.h();
        }
        r0Var.setValue(new b.Loading(loadingMessage));
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.b(this.singleJobManager, INITIALIZATION_JOB_TAG, null, new d(null), 2, null);
    }

    static /* synthetic */ void U(m mVar, TextWithAccessibility textWithAccessibility, int i, Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if ((i & 1) != 0) {
            textWithAccessibility = null;
        }
        mVar.T(textWithAccessibility);
    }

    private final void V(String xbandId, vs.a action) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(action, xbandId, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextWithAccessibility X(vs.a action) {
        Map mapG;
        TextWithAccessibility textWithAccessibility;
        ks.b bVar = this.viewContent;
        return (bVar == null || (mapG = bVar.g()) == null || (textWithAccessibility = (TextWithAccessibility) mapG.get(action)) == null) ? TextWithAccessibility.Companion.toAccessibilityText(action.name(), action.name()) : textWithAccessibility;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean c0(ix.b mediaType) throws NoWhenBranchMatchedException {
        String str;
        lr.a.b bVar;
        if (mediaType == null) {
            return false;
        }
        int i = c.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            str = "MAGICBAND";
        } else if (i == 2) {
            str = "ADMISSION_CARD";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "MAIN_ENTRANCE_PASS";
        }
        Map<String, lr.a.b> map = this.mediaTypeConfiguration;
        if (map == null || (bVar = map.get(str)) == null) {
            return false;
        }
        return bVar.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean d0(ix.b mediaType) throws NoWhenBranchMatchedException {
        String str;
        lr.a.b bVar;
        if (mediaType == null) {
            return false;
        }
        int i = c.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            str = "MAGICBAND";
        } else if (i == 2) {
            str = "ADMISSION_CARD";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "MAIN_ENTRANCE_PASS";
        }
        Map<String, lr.a.b> map = this.mediaTypeConfiguration;
        if (map == null || (bVar = map.get(str)) == null) {
            return false;
        }
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeepLinkNavigationEntry.b g0(DeepLinkNavigationEntry.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$navigateTo");
        DeepLinkNavigationEntry.b bVarWithAnimations = bVar.withAnimations(new com.disney.wdpro.support.anim.f());
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<List<ix.a>> h0(List<HawkeyeGuestProduct> products) {
        ks.b bVar = this.viewContent;
        if (bVar == null) {
            return new Result.Failure(new Exception("Invalid Ui Model Parsing"));
        }
        hx.d dVar = this.viewItemsMapper;
        String str = this.mediaNameAccessibility;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaNameAccessibility");
            str = null;
        }
        return dVar.e(products, bVar, str, new f(this), new g(this), new h(this), e0(this.mediaType), d0(this.mediaType), c0(this.mediaType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(HawkeyeGuestProduct media) {
        V(media.h(), vs.a.RECOVERED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final b k0(ks.b content) throws NoWhenBranchMatchedException {
        if (this.mediaCategory == HawkeyeGuestProduct.b.MAIN_ENTRANCE_PASS) {
            return new b.GeneralError(this.isViewShowed);
        }
        ks.b.e eVar = content instanceof ks.b.e ? (ks.b.e) content : null;
        if (eVar == null) {
            return b.i.INSTANCE;
        }
        String text = eVar.w().getText();
        this.alertMessage = text;
        p0(text);
        return new b.NoMedia(eVar.v().a().c(), eVar.v().a().d(), eVar.x(), eVar.w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(HawkeyeGuestProduct media) {
        aw.j jVar = this.simpleMediaAnalyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        jVar.e(hawkeyeHubGuest.e(), this.products, this.mediaCategory);
        V(media.h(), vs.a.ACTIVATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(HawkeyeGuestProduct media) {
        aw.j jVar = this.simpleMediaAnalyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        jVar.f(hawkeyeHubGuest.e(), this.products, this.mediaCategory);
        V(media.h(), vs.a.LOST);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void p0(String alertMessage) throws NoWhenBranchMatchedException {
        if (this.isViewShowed) {
            ix.b bVar = this.mediaType;
            int i = bVar == null ? -1 : c.$EnumSwitchMapping$0[bVar.ordinal()];
            if (i != -1) {
                HawkeyeHubGuest hawkeyeHubGuest = null;
                if (i == 1) {
                    aw.j jVar = this.simpleMediaAnalyticsHelper;
                    HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = this.analyticsData;
                    if (hawkeyeSettingsModalAnalyticsData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                        hawkeyeSettingsModalAnalyticsData = null;
                    }
                    HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
                    if (hawkeyeHubGuest2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    } else {
                        hawkeyeHubGuest = hawkeyeHubGuest2;
                    }
                    jVar.k(hawkeyeSettingsModalAnalyticsData, hawkeyeHubGuest.e(), this.products, alertMessage);
                    return;
                }
                if (i == 2) {
                    aw.j jVar2 = this.simpleMediaAnalyticsHelper;
                    HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = this.analyticsData;
                    if (hawkeyeSettingsModalAnalyticsData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                        hawkeyeSettingsModalAnalyticsData2 = null;
                    }
                    HawkeyeHubGuest hawkeyeHubGuest3 = this.guest;
                    if (hawkeyeHubGuest3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    } else {
                        hawkeyeHubGuest = hawkeyeHubGuest3;
                    }
                    jVar2.g(hawkeyeSettingsModalAnalyticsData2, hawkeyeHubGuest.e(), this.products, alertMessage);
                    return;
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                aw.j jVar3 = this.simpleMediaAnalyticsHelper;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = this.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData3 = null;
                }
                HawkeyeHubGuest hawkeyeHubGuest4 = this.guest;
                if (hawkeyeHubGuest4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                } else {
                    hawkeyeHubGuest = hawkeyeHubGuest4;
                }
                jVar3.i(hawkeyeSettingsModalAnalyticsData3, hawkeyeHubGuest.e(), this.products, alertMessage);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void q0(m mVar, String str, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            str = null;
        }
        mVar.p0(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void W(@Nullable cv.b selectedMedia) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
        HawkeyeHubGuest hawkeyeHubGuest;
        String str;
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData;
        boolean z = com.disney.wdpro.hawkeye.ui.hub.manage.media.f.a(selectedMedia) == this.mediaType;
        this.isViewShowed = z;
        if (z) {
            if (!(this._viewStateLiveData.getValue() instanceof b.ProductFetchError)) {
                p0(this.alertMessage);
                return;
            }
            HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
            if (hawkeyeHubGuest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                hawkeyeHubGuest = null;
            } else {
                hawkeyeHubGuest = hawkeyeHubGuest2;
            }
            String str2 = this.mediaNameAccessibility;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaNameAccessibility");
                str = null;
            } else {
                str = str2;
            }
            ix.b bVar = this.mediaType;
            HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = this.analyticsData;
            if (hawkeyeSettingsModalAnalyticsData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                hawkeyeSettingsModalAnalyticsData = null;
            } else {
                hawkeyeSettingsModalAnalyticsData = hawkeyeSettingsModalAnalyticsData2;
            }
            b0(hawkeyeHubGuest, str, bVar, hawkeyeSettingsModalAnalyticsData, this.publicId);
        }
    }

    @NotNull
    public final m0<ix.a> Y() {
        return this._selectedMediaLiveData;
    }

    @NotNull
    public final m0<b> Z() {
        return this._viewStateLiveData;
    }

    public final void b0(@NotNull HawkeyeHubGuest guest, @NotNull String mediaNameAccessibility, @Nullable ix.b mediaType, @NotNull HawkeyeSettingsModalAnalyticsData analyticsData, @NotNull String publicId) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(mediaNameAccessibility, "mediaNameAccessibility");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(publicId, uy.c.PUBLIC_ID);
        this.guestId = guest.d().b();
        this.mediaNameAccessibility = mediaNameAccessibility;
        this.mediaType = mediaType;
        this.analyticsData = analyticsData;
        this.guest = guest;
        this.publicId = publicId;
        o0();
        U(this, null, 1, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean e0(@Nullable ix.b mediaType) throws NoWhenBranchMatchedException {
        String str;
        lr.a.b bVar;
        if (mediaType == null) {
            return false;
        }
        int i = c.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            str = "MAGICBAND";
        } else if (i == 2) {
            str = "ADMISSION_CARD";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "MAIN_ENTRANCE_PASS";
        }
        Map<String, lr.a.b> map = this.mediaTypeConfiguration;
        if (map == null || (bVar = map.get(str)) == null) {
            return false;
        }
        return bVar.c();
    }

    public final void f0() {
        ks.b.c cVarV;
        aw.j jVar = this.simpleMediaAnalyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        mr.a aVarB = null;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        jVar.d(hawkeyeHubGuest.e(), this.products, this.mediaCategory);
        uy.a aVar = this.deepLinkNavigator;
        ks.b.e eVar = this.viewContent;
        ks.b.e eVar2 = eVar instanceof ks.b.e ? eVar : null;
        if (eVar2 != null && (cVarV = eVar2.v()) != null) {
            aVarB = cVarV.b();
        }
        aVar.a(aVarB, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.l
            public final Object invoke(Object obj) {
                return m.g0((DeepLinkNavigationEntry.b) obj);
            }
        });
    }

    public final void j0(int position) {
        if (this.selectedMediaPosition == position) {
            return;
        }
        this.selectedMediaPosition = position;
        this._selectedMediaLiveData.setValue(this.media.get(position));
    }

    public final void m0() throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        U(this, null, 1, null);
    }

    public final void o0() {
        this.selectedMediaPosition = 0;
    }
}
