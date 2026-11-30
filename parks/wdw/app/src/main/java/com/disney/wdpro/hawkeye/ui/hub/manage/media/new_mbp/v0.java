package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bx.HawkeyeMbpSelectionDetailsData;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.HawkeyeMbpImageModelFactoryData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Iterator;
import java.util.List;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yw.HawkeyeGuestAnalyticsData;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 u2\u00020\u00012\u00020\u0002:\u0001vBW\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010'\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020\u00182\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b,\u0010-J1\u00103\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u00102\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u001b2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0018¢\u0006\u0004\b:\u0010\u001aJ\u0017\u0010<\u001a\u00020\u00182\b\u0010;\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0018¢\u0006\u0004\b>\u0010\u001aJ\r\u0010?\u001a\u00020\u0018¢\u0006\u0004\b?\u0010\u001aJ\u0015\u0010B\u001a\u00020\u00182\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ%\u0010G\u001a\u00020\u00182\u0016\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u00180Dj\b\u0012\u0004\u0012\u00020\u0018`E¢\u0006\u0004\bG\u0010HJ\u0015\u0010K\u001a\u00020\u00182\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010MR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010NR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010OR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010PR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010QR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010RR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010SR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010_R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010GR\u001e\u0010c\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010:R\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010\\R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020V0k8F¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020Z0o8F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0019\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0o8F¢\u0006\u0006\u001a\u0004\bs\u0010q¨\u0006w"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/v0;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "singleJobManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "getMbpPhysicalDevicesUseCase", "Lfv/c;", "newRelicReporter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/j;", "mbpImageModelFactory", "Luy/a;", "deepLinkNavigator", "Law/f;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lhr/b;", "Lzr/b;", "viewContentRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;Lfv/c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/j;Luy/a;Law/f;Lcom/disney/wdpro/hawkeye/headless/api/c;Lhr/b;)V", "", "J", "()V", "", "defaultMbpVid", "Lcv/b;", uy.c.CATEGORY, "T", "(Ljava/lang/String;Lcv/b;)V", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "data", "content", "Lkotlinx/coroutines/p0;", "coroutineScope", "d0", "(Ljava/lang/String;Ljava/util/List;Lzr/b;Lkotlinx/coroutines/p0;)V", "b0", "(Lzr/b;)V", "alertMessage", "f0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lyw/a;", "guestAnalyticsData", "defaultCategory", "Q", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lyw/a;Ljava/lang/String;Lcv/b;)V", "vid", "Lzt/b;", "physicalDevice", "V", "(Ljava/lang/String;Lzt/b;)V", "I", "selectedMedia", "K", "(Lcv/b;)V", "R", "onBackPressed", "", "position", "Y", "(I)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "permissionResult", "Z", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "Ldx/d;", "rowEvent", "N", "(Ldx/d;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "Lfv/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/j;", "Luy/a;", "Law/f;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "_viewState", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lww/b;", "_mbpScreenEventsFlow", "Lpo0/c0;", "viewContent", "Lzr/b;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lyw/a;", "", "isViewShowed", "mbpDevices", "Ljava/util/List;", "selectedPosition", "Lww/a;", "permissionRequestState", "Lww/a;", "Lbx/f;", "_bandSelectionFlow", "Landroidx/lifecycle/m0;", "getViewState", "()Landroidx/lifecycle/m0;", "viewState", "Lpo0/h0;", "M", "()Lpo0/h0;", "mbpScreenEventsFlow", "L", "bandSelectionFlow", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n295#2,2:334\n360#2,7:336\n295#2,2:344\n1#3:343\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusViewModel\n*L\n136#1:334,2\n187#1:336,7\n317#1:344,2\n*E\n"})
public final class v0 extends r1 implements MACoreCollectionExtensions {

    @NotNull
    private static final String INITIALIZATION_JOB_TAG = "magicbandplus_tag";

    @NotNull
    private final po0.c0<HawkeyeMbpSelectionDetailsData> _bandSelectionFlow;

    @NotNull
    private final po0.c0<ww.b> _mbpScreenEventsFlow;

    @NotNull
    private final androidx.lifecycle.r0<x0> _viewState;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f getMbpPhysicalDevicesUseCase;
    private HawkeyeHubGuest guest;
    private HawkeyeGuestAnalyticsData guestAnalyticsData;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;
    private boolean isViewShowed;

    @Nullable
    private List<HawkeyeMbpBaseInfoWithPhysicalDevice> mbpDevices;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j mbpImageModelFactory;

    @NotNull
    private final fv.c newRelicReporter;

    @NotNull
    private ww.a permissionRequestState;
    private int selectedPosition;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.b singleJobManager;

    @Nullable
    private final zr.b viewContent;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusViewModel$checkForPermissions$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = v0.this._mbpScreenEventsFlow;
                ww.b.a aVar = ww.b.a.INSTANCE;
                this.label = 1;
                if (c0Var.emit(aVar, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function5<String, Boolean, Boolean, Integer, Integer, String> {
        c(Object obj) {
            super(5, obj, zr.b.class, "getMediaAccessibility", "getMediaAccessibility(Ljava/lang/String;ZZII)Ljava/lang/String;", 0);
        }

        public final String a(String str, boolean z, boolean z2, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return ((zr.b) ((CallableReference) this).receiver).p(str, z, z2, i, i2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return a((String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusViewModel$loadDataForMbp$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {0}, l = {120}, m = "invokeSuspend", n = {"$this$launchWithId"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $validatedDefaultVid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$validatedDefaultVid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = v0.this.new d(this.$validatedDefaultVid, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar = v0.this.getMbpPhysicalDevicesUseCase;
                HawkeyeHubGuest hawkeyeHubGuest = v0.this.guest;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    hawkeyeHubGuest = null;
                }
                String strB = hawkeyeHubGuest.d().b();
                this.L$0 = p0Var;
                this.label = 1;
                obj = fVar.invoke(strB, this);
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
                if (kotlinx.coroutines.q0.i(p0Var)) {
                    v0.this.d0(this.$validatedDefaultVid, (List) success.getData(), v0.this.viewContent, p0Var);
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                v0.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                v0 v0Var = v0.this;
                v0Var.b0(v0Var.viewContent);
                v0.g0(v0.this, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusViewModel$onNewMagicBandSelected$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {0}, l = {286}, m = "invokeSuspend", n = {"localDevices"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusViewModel$onNewMagicBandSelected$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$position = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new e(this.$position, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List list = v0.this.mbpDevices;
                if (list != null) {
                    HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = null;
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list != null) {
                        po0.c0 c0Var = v0.this._bandSelectionFlow;
                        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) list.get(this.$position);
                        HawkeyeHubGuest hawkeyeHubGuest = v0.this.guest;
                        if (hawkeyeHubGuest == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                            hawkeyeHubGuest = null;
                        }
                        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData2 = v0.this.guestAnalyticsData;
                        if (hawkeyeGuestAnalyticsData2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
                        } else {
                            hawkeyeGuestAnalyticsData = hawkeyeGuestAnalyticsData2;
                        }
                        HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData = new HawkeyeMbpSelectionDetailsData(hawkeyeMbpBaseInfoWithPhysicalDevice, hawkeyeHubGuest, new HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough(list, hawkeyeGuestAnalyticsData.getNumberOfGuests(), this.$position + 1));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                        this.label = 1;
                        if (c0Var.emit(hawkeyeMbpSelectionDetailsData, this) == coroutine_suspended) {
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
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusViewModel$processDeviceList$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = v0.this._bandSelectionFlow;
                this.label = 1;
                if (c0Var.emit((Object) null, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusViewModel$processDeviceList$3$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {0}, l = {204}, m = "invokeSuspend", n = {"localDevices"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $defaultMediaPosition;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$defaultMediaPosition = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new g(this.$defaultMediaPosition, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List list = v0.this.mbpDevices;
                if (list == null) {
                    return Unit.INSTANCE;
                }
                po0.c0 c0Var = v0.this._bandSelectionFlow;
                HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) list.get(this.$defaultMediaPosition);
                HawkeyeHubGuest hawkeyeHubGuest = v0.this.guest;
                HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = null;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    hawkeyeHubGuest = null;
                }
                HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData2 = v0.this.guestAnalyticsData;
                if (hawkeyeGuestAnalyticsData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
                } else {
                    hawkeyeGuestAnalyticsData = hawkeyeGuestAnalyticsData2;
                }
                HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData = new HawkeyeMbpSelectionDetailsData(hawkeyeMbpBaseInfoWithPhysicalDevice, hawkeyeHubGuest, new HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough(list, hawkeyeGuestAnalyticsData.getNumberOfGuests(), this.$defaultMediaPosition + 1));
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.label = 1;
                if (c0Var.emit(hawkeyeMbpSelectionDetailsData, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function5<String, Boolean, Boolean, Integer, Integer, String> {
        h(Object obj) {
            super(5, obj, zr.b.class, "getMediaAccessibility", "getMediaAccessibility(Ljava/lang/String;ZZII)Ljava/lang/String;", 0);
        }

        public final String a(String str, boolean z, boolean z2, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return ((zr.b) ((CallableReference) this).receiver).p(str, z, z2, i, i2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return a((String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
        }
    }

    @Inject
    public v0(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, @NotNull fv.c cVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j jVar, @NotNull uy.a aVar, @NotNull aw.f fVar2, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar2, @NotNull hr.b<zr.b> bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "singleJobManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(fVar, "getMbpPhysicalDevicesUseCase");
        Intrinsics.checkNotNullParameter(cVar, "newRelicReporter");
        Intrinsics.checkNotNullParameter(jVar, "mbpImageModelFactory");
        Intrinsics.checkNotNullParameter(aVar, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(fVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(cVar2, "headlessApi");
        Intrinsics.checkNotNullParameter(bVar2, "viewContentRepository");
        this.singleJobManager = bVar;
        this.crashHelper = oVar;
        this.getMbpPhysicalDevicesUseCase = fVar;
        this.newRelicReporter = cVar;
        this.mbpImageModelFactory = jVar;
        this.deepLinkNavigator = aVar;
        this.analyticsHelper = fVar2;
        this.headlessApi = cVar2;
        this._viewState = new androidx.lifecycle.r0<>();
        this._mbpScreenEventsFlow = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.viewContent = (zr.b) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar2.getContent(), oVar);
        this.permissionRequestState = ww.a.NOT_CHECKED;
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.d(bVar, s1.a(this), null, 2, null);
        this._bandSelectionFlow = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final void J() {
        this.mbpDevices = CollectionsKt.emptyList();
        this.selectedPosition = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(dx.d dVar, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice, "old");
        return Intrinsics.areEqual(((dx.d.StatusChanged) dVar).getVid(), hawkeyeMbpBaseInfoWithPhysicalDevice.c().g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMbpBaseInfoWithPhysicalDevice P(HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice2, "it");
        return hawkeyeMbpBaseInfoWithPhysicalDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeepLinkNavigationEntry.b S(DeepLinkNavigationEntry.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$navigateTo");
        DeepLinkNavigationEntry.b bVarWithAnimations = bVar.withAnimations(new com.disney.wdpro.support.anim.f());
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }

    private final void T(String defaultMbpVid, cv.b category) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if (category != cv.b.MAGIC_BAND_PLUS) {
            defaultMbpVid = null;
        }
        if (this.viewContent == null) {
            this._viewState.setValue(x0.b.INSTANCE);
        } else {
            this._viewState.setValue(new x0.Loading(this.viewContent.n()));
            com.disney.wdpro.hawkeye.ui.hub.manage.media.b.b(this.singleJobManager, INITIALIZATION_JOB_TAG, null, new d(defaultMbpVid, null), 2, null);
        }
    }

    static /* synthetic */ void U(v0 v0Var, String str, cv.b bVar, int i, Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bVar = null;
        }
        v0Var.T(str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(String str, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice, "old");
        return Intrinsics.areEqual(str, hawkeyeMbpBaseInfoWithPhysicalDevice.c().g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMbpBaseInfoWithPhysicalDevice X(HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice2, "it");
        return hawkeyeMbpBaseInfoWithPhysicalDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(zr.b content) {
        this._viewState.setValue(new x0.ProductFetchError(content.t().a(), this.isViewShowed ? new MABannerConfig(content.t().b().a().getText(), content.t().b().b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.o0
            public final Object invoke(Object obj) {
                return v0.c0(this.a, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(v0 v0Var, MABannerAction mABannerAction) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            U(v0Var, null, null, 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(String defaultMbpVid, List<HawkeyeMbpBaseInfoWithPhysicalDevice> data, final zr.b content, kotlinx.coroutines.p0 coroutineScope) {
        Object emptyState;
        fv.c cVar = this.newRelicReporter;
        int size = data.size();
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        cVar.a(size, hawkeyeHubGuest.d().b());
        if (kotlinx.coroutines.q0.i(coroutineScope)) {
            androidx.lifecycle.r0<x0> r0Var = this._viewState;
            if (data.isEmpty()) {
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(null), 3, (Object) null);
                f0(content.s().getText());
                emptyState = new x0.EmptyState(content.j().a().c(), content.j().a().d(), content.q(), content.r(), content.s());
            } else {
                this.mbpDevices = data;
                final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> listA = this.mbpImageModelFactory.a(new HawkeyeMbpImageModelFactoryData(data, new h(content)));
                int iIntValue = 0;
                if (defaultMbpVid != null) {
                    Iterator<HawkeyeMbpBaseInfoWithPhysicalDevice> it = data.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (Intrinsics.areEqual(it.next().c().g(), defaultMbpVid)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                int i2 = iIntValue;
                this.selectedPosition = i2;
                g0(this, null, 1, null);
                x0.MagicBandsLoaded magicBandsLoaded = new x0.MagicBandsLoaded(i2, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.p0
                    public final Object invoke(Object obj) {
                        return v0.e0(content, listA, ((Integer) obj).intValue());
                    }
                }, content.j().a().d(), content.j().a().c(), listA);
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(i2, null), 3, (Object) null);
                emptyState = magicBandsLoaded;
            }
            r0Var.setValue(emptyState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextWithAccessibility e0(zr.b bVar, List list, int i) {
        return bVar.f(i, list.size());
    }

    private final void f0(String alertMessage) {
        aw.f fVar = this.analyticsHelper;
        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = this.guestAnalyticsData;
        if (hawkeyeGuestAnalyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
            hawkeyeGuestAnalyticsData = null;
        }
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listEmptyList = this.mbpDevices;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        fVar.j(hawkeyeGuestAnalyticsData, listEmptyList, alertMessage);
    }

    static /* synthetic */ void g0(v0 v0Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        v0Var.f0(str);
    }

    public final void I() {
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            return;
        }
        com.disney.wdpro.hawkeye.headless.api.e.c cVarE = this.headlessApi.e();
        if (Intrinsics.areEqual(cVarE, com.disney.wdpro.hawkeye.headless.api.e.b.INSTANCE)) {
            return;
        }
        if (cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.a) {
            if (this.permissionRequestState != ww.a.DENIED) {
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
            }
        } else {
            if (!(cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(cVarE.a());
            b0(bVar);
        }
    }

    public final void K(@Nullable cv.b selectedMedia) {
        boolean z = selectedMedia == cv.b.MAGIC_BAND_PLUS;
        this.isViewShowed = z;
        if (z && (this._viewState.getValue() instanceof x0.ProductFetchError)) {
            U(this, null, null, 3, null);
        }
    }

    @NotNull
    public final po0.h0<HawkeyeMbpSelectionDetailsData> L() {
        return this._bandSelectionFlow;
    }

    @NotNull
    public final po0.h0<ww.b> M() {
        return this._mbpScreenEventsFlow;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    public final synchronized void N(@NotNull final dx.d rowEvent) {
        final HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDeviceB;
        Object next;
        try {
            Intrinsics.checkNotNullParameter(rowEvent, "rowEvent");
            if (rowEvent instanceof dx.d.StatusChanged) {
                List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), ((dx.d.StatusChanged) rowEvent).getVid()));
                    HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
                    if (hawkeyeMbpBaseInfoWithPhysicalDevice != null) {
                        hawkeyeMbpBaseInfoWithPhysicalDeviceB = HawkeyeMbpBaseInfoWithPhysicalDevice.b(hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo.b(hawkeyeMbpBaseInfoWithPhysicalDevice.c(), (String) null, (String) null, (MAAssetType) null, (String) null, ((dx.d.StatusChanged) rowEvent).getNewStatus(), 15, (Object) null), (zt.b) null, 2, (Object) null);
                    } else {
                        hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
                    }
                } else {
                    hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
                }
                if (hawkeyeMbpBaseInfoWithPhysicalDeviceB != null && this.viewContent != null) {
                    List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = this.mbpDevices;
                    List<HawkeyeMbpBaseInfoWithPhysicalDevice> listUpdate = list2 != null ? update(list2, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.t0
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(v0.O(rowEvent, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj));
                        }
                    }, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.u0
                        public final Object invoke(Object obj) {
                            return v0.P(hawkeyeMbpBaseInfoWithPhysicalDeviceB, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj);
                        }
                    }) : null;
                    this.mbpDevices = listUpdate;
                    if (listUpdate == null) {
                    } else {
                        this._viewState.setValue(new x0.MBPStatusUpdated(this.mbpImageModelFactory.a(new HawkeyeMbpImageModelFactoryData(listUpdate, new c(this.viewContent)))));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void Q(@NotNull HawkeyeHubGuest guest, @NotNull HawkeyeGuestAnalyticsData guestAnalyticsData, @Nullable String defaultMbpVid, @Nullable cv.b defaultCategory) {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(guestAnalyticsData, "guestAnalyticsData");
        J();
        if (this.viewContent == null) {
            this._viewState.setValue(x0.b.INSTANCE);
            return;
        }
        this.guest = guest;
        this.guestAnalyticsData = guestAnalyticsData;
        T(defaultMbpVid, defaultCategory);
    }

    public final void R() {
        ks.b.c cVarJ;
        aw.f fVar = this.analyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        mr.a aVarB = null;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        boolean zE = hawkeyeHubGuest.e();
        aw.c cVar = aw.c.MAGIC_BAND_PLUS;
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listEmptyList = this.mbpDevices;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        fVar.b(cVar, zE, listEmptyList);
        uy.a aVar = this.deepLinkNavigator;
        zr.b bVar = this.viewContent;
        if (bVar != null && (cVarJ = bVar.j()) != null) {
            aVarB = cVarJ.b();
        }
        aVar.a(aVarB, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.q0
            public final Object invoke(Object obj) {
                return v0.S((DeepLinkNavigationEntry.b) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    public final void V(@NotNull final String vid, @NotNull zt.b physicalDevice) {
        final HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDeviceB;
        Object next;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(physicalDevice, "physicalDevice");
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), vid));
            HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
            if (hawkeyeMbpBaseInfoWithPhysicalDevice != null) {
                hawkeyeMbpBaseInfoWithPhysicalDeviceB = HawkeyeMbpBaseInfoWithPhysicalDevice.b(hawkeyeMbpBaseInfoWithPhysicalDevice, (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo) null, physicalDevice, 1, (Object) null);
            } else {
                hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
            }
        } else {
            hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
        }
        if (hawkeyeMbpBaseInfoWithPhysicalDeviceB != null) {
            List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = this.mbpDevices;
            this.mbpDevices = list2 != null ? update(list2, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.r0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(v0.W(vid, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj));
                }
            }, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.s0
                public final Object invoke(Object obj) {
                    return v0.X(hawkeyeMbpBaseInfoWithPhysicalDeviceB, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj);
                }
            }) : null;
        }
    }

    public final void Y(int position) {
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null || this.selectedPosition == position || position >= list.size()) {
                return;
            }
            this.selectedPosition = position;
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(position, null), 3, (Object) null);
        }
    }

    public final void Z(@NotNull Result<Unit> permissionResult) {
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list;
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfoC;
        String strG;
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        ww.a aVar = permissionResult instanceof Result.Success ? ww.a.GRANTED : ww.a.DENIED;
        this.permissionRequestState = aVar;
        if (aVar != ww.a.GRANTED || (list = this.mbpDevices) == null || (hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) CollectionsKt.getOrNull(list, this.selectedPosition)) == null || (hawkeyeMagicBandPlusBaseInfoC = hawkeyeMbpBaseInfoWithPhysicalDevice.c()) == null || (strG = hawkeyeMagicBandPlusBaseInfoC.g()) == null) {
            return;
        }
        T(strG, cv.b.MAGIC_BAND_PLUS);
    }

    @NotNull
    public final androidx.lifecycle.m0<x0> getViewState() {
        return this._viewState;
    }

    public final void onBackPressed() {
        if (this.isViewShowed) {
            this.analyticsHelper.a();
        }
    }
}
