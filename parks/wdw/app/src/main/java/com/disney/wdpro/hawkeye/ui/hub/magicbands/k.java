package com.disney.wdpro.hawkeye.ui.hub.magicbands;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.AssignAdmissionResult;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wv.HawkeyeMagicBandPlusListAnalyticsData;
import yv.LearnMoreCtaListener;
import yv.MagicBandsStateCtaListener;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0003z{|Be\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\u001cJ\r\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b&\u0010%J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020'2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020'H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001aH\u0002¢\u0006\u0004\b<\u0010\u001cJ\u0019\u0010?\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J!\u0010C\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bE\u0010@J\u0017\u0010G\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020AH\u0002¢\u0006\u0004\bG\u0010HJ+\u0010L\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020A2\b\u0010I\u001a\u0004\u0018\u00010A2\b\u0010K\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020AH\u0002¢\u0006\u0004\bO\u0010HJ\u0017\u0010P\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020AH\u0002¢\u0006\u0004\bP\u0010HJ\u0017\u0010S\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010[R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\\R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010]R\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020-0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0a0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\"\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060a0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010`R\u0016\u0010d\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u001c\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001c\u0010n\u001a\b\u0012\u0004\u0012\u00020m0f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010iR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020-0r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u001d\u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0a0r8F¢\u0006\u0006\u001a\u0004\bv\u0010tR\u001d\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060a0r8F¢\u0006\u0006\u001a\u0004\bx\u0010t¨\u0006}"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lhr/b;", "Lvr/a;", "contentScreenRepository", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;", "hawkeyeGetProductsUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;", "getMbpPhysicalDevicesUseCase", "Lyv/a;", "uiModelFactory", "Luy/a;", "deepLinkNavigator", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "screenNavigator", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lwv/b;", "analyticsHelper", "Llr/a;", "magicbandPlusConfigurationRepository", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;Lyv/a;Luy/a;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;Lwv/b;Lhr/b;)V", "", "initialize", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/contract/AssignAdmissionResult;", "result", "V", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/contract/AssignAdmissionResult;)V", "onResume", "Y", "onBackPressed", "b0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", MMEConstants.CUSTOM_INFO_LOG, "d0", "(Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;)V", "Lyv/a$a;", "dataScreenFactoryModel", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "J", "(Lyv/a$a;)Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "Lkotlin/Function0;", "ctaRetry", "L", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "N", "()Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "O", "()Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "Lcv/a;", "M", "()Lcv/a;", "X", "Lmr/a;", "destination", "Q", "(Lmr/a;)V", "", "cta", "W", "(Lmr/a;Ljava/lang/String;)V", "S", uy.c.EXTERNAL_NUMBER, "R", "(Ljava/lang/String;)V", "currentlyAssignGuestAdmissionId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableGuests", "U", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;)V", "xbandId", "I", "T", "Lwv/b$a;", "action", "e0", "(Lwv/b$a;)V", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;", "Lyv/a;", "Luy/a;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Lwv/b;", "Landroidx/lifecycle/r0;", "_composeMagicBandsScreenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "_eventScreenState", "_screenState", "screenContent", "Lvr/a;", "", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "productList", "Ljava/util/List;", "", "isReassignAllowed", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "mbpDevices", "Lwv/a;", "analyticsData", "Lwv/a;", "Landroidx/lifecycle/m0;", "K", "()Landroidx/lifecycle/m0;", "composeMagicBandPlusListScreenState", "P", "screenEvent", "getScreenState", "screenState", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusListViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n62#2,2:382\n71#2,2:384\n1#3:386\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusListViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListViewModel\n*L\n152#1:382,2\n157#1:384,2\n*E\n"})
public final class k extends r1 implements MACoreCollectionExtensions {
    public static final int $stable = 8;

    @NotNull
    private r0<a> _composeMagicBandsScreenState;

    @NotNull
    private r0<MAConsumeOnceEvent<b>> _eventScreenState;

    @NotNull
    private r0<MAConsumeOnceEvent<c>> _screenState;
    private HawkeyeMagicBandPlusListAnalyticsData analyticsData;

    @NotNull
    private final wv.b analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final hr.b<vr.a> contentScreenRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a getMbpPhysicalDevicesUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.a hawkeyeGetProductsUseCase;

    @Nullable
    private Boolean isReassignAllowed;

    @NotNull
    private List<HawkeyeMbpBaseInfoWithPhysicalDevice> mbpDevices;

    @NotNull
    private List<HawkeyeProduct> productList;
    private vr.a screenContent;

    @NotNull
    private final HawkeyeScreenNavigator screenNavigator;

    @NotNull
    private final yv.a uiModelFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "", "<init>", "()V", "c", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\"\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b&\u0010!R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)RG\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ResortConfigurationModel.MB_DESC_KEY, "cta", "Lkotlin/Function0;", "", "ctaClickHandler", "learnMoreTitle", "", "Lqr/a$c;", "learnMoreSectionItems", "Lkotlin/Function2;", "Lmr/a;", "Lkotlin/ParameterName;", "name", "destination", "", "learnMoreListener", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "f", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MagicBandPlusListEmptyState extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility cta;

            @NotNull
            private final Function0<Unit> ctaClickHandler;

            @NotNull
            private final TextWithAccessibility description;

            @NotNull
            private final Function2<mr.a, String, Unit> learnMoreListener;

            @NotNull
            private final List<qr.a.c> learnMoreSectionItems;

            @NotNull
            private final TextWithAccessibility learnMoreTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MagicBandPlusListEmptyState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Function0<Unit> function0, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull List<qr.a.c> list, @NotNull Function2<? super mr.a, ? super String, Unit> function2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ResortConfigurationModel.MB_DESC_KEY);
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
                Intrinsics.checkNotNullParameter(function0, "ctaClickHandler");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "learnMoreTitle");
                Intrinsics.checkNotNullParameter(list, "learnMoreSectionItems");
                Intrinsics.checkNotNullParameter(function2, "learnMoreListener");
                this.description = textWithAccessibility;
                this.cta = textWithAccessibility2;
                this.ctaClickHandler = function0;
                this.learnMoreTitle = textWithAccessibility3;
                this.learnMoreSectionItems = list;
                this.learnMoreListener = function2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final Function0<Unit> b() {
                return this.ctaClickHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @NotNull
            public final Function2<mr.a, String, Unit> d() {
                return this.learnMoreListener;
            }

            @NotNull
            public final List<qr.a.c> e() {
                return this.learnMoreSectionItems;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MagicBandPlusListEmptyState)) {
                    return false;
                }
                MagicBandPlusListEmptyState magicBandPlusListEmptyState = (MagicBandPlusListEmptyState) other;
                return Intrinsics.areEqual(this.description, magicBandPlusListEmptyState.description) && Intrinsics.areEqual(this.cta, magicBandPlusListEmptyState.cta) && Intrinsics.areEqual(this.ctaClickHandler, magicBandPlusListEmptyState.ctaClickHandler) && Intrinsics.areEqual(this.learnMoreTitle, magicBandPlusListEmptyState.learnMoreTitle) && Intrinsics.areEqual(this.learnMoreSectionItems, magicBandPlusListEmptyState.learnMoreSectionItems) && Intrinsics.areEqual(this.learnMoreListener, magicBandPlusListEmptyState.learnMoreListener);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TextWithAccessibility getLearnMoreTitle() {
                return this.learnMoreTitle;
            }

            public int hashCode() {
                return (((((((((this.description.hashCode() * 31) + this.cta.hashCode()) * 31) + this.ctaClickHandler.hashCode()) * 31) + this.learnMoreTitle.hashCode()) * 31) + this.learnMoreSectionItems.hashCode()) * 31) + this.learnMoreListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "MagicBandPlusListEmptyState(description=" + this.description + ", cta=" + this.cta + ", ctaClickHandler=" + this.ctaClickHandler + ", learnMoreTitle=" + this.learnMoreTitle + ", learnMoreSectionItems=" + this.learnMoreSectionItems + ", learnMoreListener=" + this.learnMoreListener + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$a$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MagicBandPlusListError extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility description;

            @NotNull
            private final MAAssetType icon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MagicBandPlusListError(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, ResortConfigurationModel.MB_DESC_KEY);
                this.icon = mAAssetType;
                this.description = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MagicBandPlusListError)) {
                    return false;
                }
                MagicBandPlusListError magicBandPlusListError = (MagicBandPlusListError) other;
                return Intrinsics.areEqual(this.icon, magicBandPlusListError.icon) && Intrinsics.areEqual(this.description, magicBandPlusListError.description);
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + this.description.hashCode();
            }

            @NotNull
            public String toString() {
                return "MagicBandPlusListError(icon=" + this.icon + ", description=" + this.description + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010 RG\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "", "Lyv/a$b;", "hawkeyeProducts", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "learnMoreTitle", "Lqr/a$c;", "learnMoreSectionItems", "Lkotlin/Function2;", "Lmr/a;", "Lkotlin/ParameterName;", "name", "destination", "", "cta", "", "learnMoreListener", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MagicBandPlusListWithProducts extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<yv.a.HawkeyeProductUiModel> hawkeyeProducts;

            @NotNull
            private final Function2<mr.a, String, Unit> learnMoreListener;

            @NotNull
            private final List<qr.a.c> learnMoreSectionItems;

            @NotNull
            private final TextWithAccessibility learnMoreTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MagicBandPlusListWithProducts(@NotNull List<yv.a.HawkeyeProductUiModel> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<qr.a.c> list2, @NotNull Function2<? super mr.a, ? super String, Unit> function2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "hawkeyeProducts");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "learnMoreTitle");
                Intrinsics.checkNotNullParameter(list2, "learnMoreSectionItems");
                Intrinsics.checkNotNullParameter(function2, "learnMoreListener");
                this.hawkeyeProducts = list;
                this.learnMoreTitle = textWithAccessibility;
                this.learnMoreSectionItems = list2;
                this.learnMoreListener = function2;
            }

            @NotNull
            public final List<yv.a.HawkeyeProductUiModel> a() {
                return this.hawkeyeProducts;
            }

            @NotNull
            public final Function2<mr.a, String, Unit> b() {
                return this.learnMoreListener;
            }

            @NotNull
            public final List<qr.a.c> c() {
                return this.learnMoreSectionItems;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getLearnMoreTitle() {
                return this.learnMoreTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MagicBandPlusListWithProducts)) {
                    return false;
                }
                MagicBandPlusListWithProducts magicBandPlusListWithProducts = (MagicBandPlusListWithProducts) other;
                return Intrinsics.areEqual(this.hawkeyeProducts, magicBandPlusListWithProducts.hawkeyeProducts) && Intrinsics.areEqual(this.learnMoreTitle, magicBandPlusListWithProducts.learnMoreTitle) && Intrinsics.areEqual(this.learnMoreSectionItems, magicBandPlusListWithProducts.learnMoreSectionItems) && Intrinsics.areEqual(this.learnMoreListener, magicBandPlusListWithProducts.learnMoreListener);
            }

            public int hashCode() {
                return (((((this.hawkeyeProducts.hashCode() * 31) + this.learnMoreTitle.hashCode()) * 31) + this.learnMoreSectionItems.hashCode()) * 31) + this.learnMoreListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "MagicBandPlusListWithProducts(hawkeyeProducts=" + this.hawkeyeProducts + ", learnMoreTitle=" + this.learnMoreTitle + ", learnMoreSectionItems=" + this.learnMoreSectionItems + ", learnMoreListener=" + this.learnMoreListener + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "", "d", "c", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements b {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", CallDialogFragment.MESSAGE_ARGS, "Lkotlin/Function0;", "", "ctaRetry", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorEvent implements b {
            public static final int $stable = 8;

            @Nullable
            private final Function0<Unit> ctaRetry;

            @NotNull
            private final TextWithAccessibility message;

            @NotNull
            private final TextWithAccessibility title;

            public ErrorEvent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, CallDialogFragment.MESSAGE_ARGS);
                this.title = textWithAccessibility;
                this.message = textWithAccessibility2;
                this.ctaRetry = function0;
            }

            @Nullable
            public final Function0<Unit> a() {
                return this.ctaRetry;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorEvent)) {
                    return false;
                }
                ErrorEvent errorEvent = (ErrorEvent) other;
                return Intrinsics.areEqual(this.title, errorEvent.title) && Intrinsics.areEqual(this.message, errorEvent.message) && Intrinsics.areEqual(this.ctaRetry, errorEvent.ctaRetry);
            }

            public int hashCode() {
                int iHashCode = ((this.title.hashCode() * 31) + this.message.hashCode()) * 31;
                Function0<Unit> function0 = this.ctaRetry;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            @NotNull
            public String toString() {
                return "ErrorEvent(title=" + this.title + ", message=" + this.message + ", ctaRetry=" + this.ctaRetry + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadingEvent implements b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingDescription;

            public LoadingEvent(@NotNull TextWithAccessibility textWithAccessibility) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingDescription");
                this.loadingDescription = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoadingDescription() {
                return this.loadingDescription;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadingEvent) && Intrinsics.areEqual(this.loadingDescription, ((LoadingEvent) other).loadingDescription);
            }

            public int hashCode() {
                return this.loadingDescription.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoadingEvent(loadingDescription=" + this.loadingDescription + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d implements b {
            public static final int $stable = 0;

            @NotNull
            public static final d INSTANCE = new d();

            private d() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "", "b", "a", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "Lcv/a;", "headerIcon", "<init>", "(Lcv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcv/a;", "a", "()Lcv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AddHeader implements c {
            public static final int $stable = 0;

            @NotNull
            private final cv.a headerIcon;

            public AddHeader(@NotNull cv.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "headerIcon");
                this.headerIcon = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final cv.a getHeaderIcon() {
                return this.headerIcon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AddHeader) && Intrinsics.areEqual(this.headerIcon, ((AddHeader) other).headerIcon);
            }

            public int hashCode() {
                return this.headerIcon.hashCode();
            }

            @NotNull
            public String toString() {
                return "AddHeader(headerIcon=" + this.headerIcon + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$c$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcv/a;", "headerIcon", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcv/a;", "a", "()Lcv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NavBarState implements c {
            public static final int $stable = 8;

            @NotNull
            private final cv.a headerIcon;

            @NotNull
            private final TextWithAccessibility title;

            public NavBarState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull cv.a aVar) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(aVar, "headerIcon");
                this.title = textWithAccessibility;
                this.headerIcon = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final cv.a getHeaderIcon() {
                return this.headerIcon;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavBarState)) {
                    return false;
                }
                NavBarState navBarState = (NavBarState) other;
                return Intrinsics.areEqual(this.title, navBarState.title) && Intrinsics.areEqual(this.headerIcon, navBarState.headerIcon);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.headerIcon.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavBarState(title=" + this.title + ", headerIcon=" + this.headerIcon + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0034c implements c {
            public static final int $stable = 0;

            @NotNull
            public static final C0034c INSTANCE = new C0034c();

            private C0034c() {
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        d(Object obj) {
            super(0, obj, k.class, "onRightIconHeaderCtaClicked", "onRightIconHeaderCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m404invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m404invoke() {
            ((k) ((CallableReference) this).receiver).X();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel$goToMbpDetails$1", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusListViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListViewModel$goToMbpDetails$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n295#2,2:382\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusListViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListViewModel$goToMbpDetails$1\n*L\n353#1:382,2\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $xbandId;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel$goToMbpDetails$1$swid$1", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
            int label;
            final /* synthetic */ k this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = kVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.authenticationManager.isUserAuthenticated()) {
                    return this.this$0.authenticationManager.getUserSwid();
                }
                return null;
            }

            public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$xbandId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new e(this.$xbandId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                a aVar = new a(k.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.i.g(l0VarB, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str == null) {
                return Unit.INSTANCE;
            }
            List list = k.this.productList;
            String str2 = this.$xbandId;
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((HawkeyeProduct) obj3).e(), str2)) {
                    obj2 = obj3;
                    break;
                }
            }
            HawkeyeProduct hawkeyeProduct = (HawkeyeProduct) obj2;
            if (hawkeyeProduct != null) {
                k kVar = k.this;
                kVar.screenNavigator.a(new HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination(str, hawkeyeProduct.d().b(), kVar.productList));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel$initialize$1", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"screenContentResult"}, s = {"L$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Success content = k.this.contentScreenRepository.getContent();
                if (content instanceof Result.Success) {
                    k.this.screenContent = (vr.a) content.getData();
                    k.this._screenState.setValue(new MAConsumeOnceEvent(k.this.O()));
                    k kVar = k.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(content);
                    this.label = 1;
                    if (kVar.b0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    k.this.d0(b.a.INSTANCE);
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel$onAssignAdmissionResult$1", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                k kVar = k.this;
                this.label = 1;
                if (kVar.b0(this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {}, l = {222}, m = "retrieveBands", n = {}, s = {}, v = 1)
    static final class h extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.Z(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListViewModel", f = "HawkeyeMagicBandPlusListViewModel.kt", i = {1}, l = {188, 191}, m = "retrieveProducts", n = {"result"}, s = {"L$0"}, v = 1)
    static final class i extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.b0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function1<String, Unit> {
        j(Object obj) {
            super(1, obj, k.class, "goToAddTicketOrMagicKey", "goToAddTicketOrMagicKey(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((k) ((CallableReference) this).receiver).R(str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C0035k extends FunctionReferenceImpl implements Function1<String, Unit> {
        C0035k(Object obj) {
            super(1, obj, k.class, "callActivateMagicBandPlus", "callActivateMagicBandPlus(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((k) ((CallableReference) this).receiver).I(str);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class l extends FunctionReferenceImpl implements Function3<String, String, HawkeyeAssignableGuestsInfo, Unit> {
        l(Object obj) {
            super(3, obj, k.class, "goToReassignPage", "goToReassignPage(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;)V", 0);
        }

        public final void a(String str, String str2, HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((k) ((CallableReference) this).receiver).U(str, str2, hawkeyeAssignableGuestsInfo);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((String) obj, (String) obj2, (HawkeyeAssignableGuestsInfo) obj3);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class m extends FunctionReferenceImpl implements Function1<String, Unit> {
        m(Object obj) {
            super(1, obj, k.class, "goToMbpDetails", "goToMbpDetails(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((k) ((CallableReference) this).receiver).T(str);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class n extends FunctionReferenceImpl implements Function2<mr.a, String, Unit> {
        n(Object obj) {
            super(2, obj, k.class, "onLearnMoreClicked", "onLearnMoreClicked(Lcom/disney/wdpro/hawkeye/cms/deeplink/DeepLinkDestination;Ljava/lang/String;)V", 0);
        }

        public final void a(mr.a aVar, String str) {
            Intrinsics.checkNotNullParameter(str, "p1");
            ((k) ((CallableReference) this).receiver).W(aVar, str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((mr.a) obj, (String) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class o extends FunctionReferenceImpl implements Function0<Unit> {
        o(Object obj) {
            super(0, obj, k.class, "initialize", "initialize()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m405invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m405invoke() {
            ((k) ((CallableReference) this).receiver).initialize();
        }
    }

    @Inject
    public k(@NotNull hr.b<vr.a> bVar, @NotNull com.disney.wdpro.hawkeye.domain.products.usecase.a aVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, @NotNull yv.a aVar3, @NotNull uy.a aVar4, @NotNull HawkeyeScreenNavigator hawkeyeScreenNavigator, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull wv.b bVar2, @NotNull hr.b<lr.a> bVar3) {
        Intrinsics.checkNotNullParameter(bVar, "contentScreenRepository");
        Intrinsics.checkNotNullParameter(aVar, "hawkeyeGetProductsUseCase");
        Intrinsics.checkNotNullParameter(aVar2, "getMbpPhysicalDevicesUseCase");
        Intrinsics.checkNotNullParameter(aVar3, "uiModelFactory");
        Intrinsics.checkNotNullParameter(aVar4, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(hawkeyeScreenNavigator, "screenNavigator");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(bVar3, "magicbandPlusConfigurationRepository");
        this.contentScreenRepository = bVar;
        this.hawkeyeGetProductsUseCase = aVar;
        this.getMbpPhysicalDevicesUseCase = aVar2;
        this.uiModelFactory = aVar3;
        this.deepLinkNavigator = aVar4;
        this.screenNavigator = hawkeyeScreenNavigator;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
        this.analyticsHelper = bVar2;
        this._composeMagicBandsScreenState = new r0<>();
        this._eventScreenState = new r0<>();
        this._screenState = new r0<>();
        this.productList = CollectionsKt.emptyList();
        this.mbpDevices = CollectionsKt.emptyList();
        Result.Success content = bVar3.getContent();
        if (content instanceof Result.Success) {
            lr.a.b.a aVar5 = (lr.a.b) ((lr.a) content.getData()).a().get("MAGICBAND_PLUS");
            lr.a.b.a aVar6 = aVar5 instanceof lr.a.b.a ? aVar5 : null;
            if (aVar6 != null) {
                this.isReassignAllowed = Boolean.valueOf(aVar6.i());
            }
        }
        if (content instanceof Result.Failure) {
            oVar.recordHandledException(new Exception(((Result.Failure) content).getException()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(String xbandId) {
        T(xbandId);
        e0(wv.b.a.ACTIVATE_BAND);
    }

    private final a J(yv.a.InterfaceC0213a dataScreenFactoryModel) {
        yv.a aVar = this.uiModelFactory;
        vr.a aVar2 = this.screenContent;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar2 = null;
        }
        return aVar.a(aVar2, dataScreenFactoryModel);
    }

    private final b L(Function0<Unit> ctaRetry) {
        vr.a aVar = this.screenContent;
        vr.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        TextWithAccessibility textWithAccessibilityB = aVar.e().a().b().b();
        vr.a aVar3 = this.screenContent;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            aVar2 = aVar3;
        }
        return new b.ErrorEvent(textWithAccessibilityB, aVar2.e().a().b().a(), ctaRetry);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    private final cv.a M() {
        String peptasiaText;
        vr.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        String accessibilityText = aVar.i().a().getAccessibilityText();
        vr.a aVar2 = this.screenContent;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar2 = null;
        }
        MAAssetType.MAImageAsset mAImageAssetC = aVar2.i().c();
        MAAssetType.MAImageAsset mAImageAsset = mAImageAssetC instanceof MAAssetType.MAImageAsset ? mAImageAssetC : null;
        if (mAImageAsset != null) {
            MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
            MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType instanceof MAImageAssetType.MAPeptasiaIcon ? imageType : null;
            peptasiaText = mAPeptasiaIcon != null ? mAPeptasiaIcon.getPeptasiaText() : null;
            if (peptasiaText == null) {
                peptasiaText = "";
            }
        } else {
            peptasiaText = "";
        }
        return new cv.a(accessibilityText, peptasiaText, new d(this));
    }

    private final b N() {
        vr.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        return new b.LoadingEvent(aVar.h().a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c O() {
        vr.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        return new c.NavBarState(aVar.j(), M());
    }

    private final void Q(mr.a destination) {
        e0(wv.b.a.ADD_NEW_BAND);
        S(destination);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(String externalNumber) {
        HawkeyeScreenNavigator hawkeyeScreenNavigator = this.screenNavigator;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        hawkeyeScreenNavigator.a(new HawkeyeScreenNavigator.a.AssignAdmissionDestination(userSwid, null, HawkeyeAssignAdmissionActivity.b.MBP_LIST, externalNumber, null, null, 50, null));
        e0(wv.b.a.ADD_TICKET_OR_MAGIC_KEY);
    }

    private final void S(mr.a destination) {
        uy.a.b(this.deepLinkNavigator, destination, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(String xbandId) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(xbandId, null), 3, (Object) null);
        e0(wv.b.a.CUSTOMIZE_MAGIC_BAND_PLUS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(String externalNumber, String currentlyAssignGuestAdmissionId, HawkeyeAssignableGuestsInfo assignableGuests) {
        HawkeyeScreenNavigator hawkeyeScreenNavigator = this.screenNavigator;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        hawkeyeScreenNavigator.a(new HawkeyeScreenNavigator.a.AssignAdmissionDestination(userSwid, null, HawkeyeAssignAdmissionActivity.b.MBP_LIST, externalNumber, assignableGuests, currentlyAssignGuestAdmissionId, 2, null));
        e0(wv.b.a.ADD_TICKET_OR_MAGIC_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(mr.a destination, String cta) {
        wv.b bVar = this.analyticsHelper;
        String strC = uu.c.Companion.c(cta, true);
        HawkeyeMagicBandPlusListAnalyticsData hawkeyeMagicBandPlusListAnalyticsData = this.analyticsData;
        if (hawkeyeMagicBandPlusListAnalyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
            hawkeyeMagicBandPlusListAnalyticsData = null;
        }
        bVar.b(strC, hawkeyeMagicBandPlusListAnalyticsData.getIsPrimary(), this.mbpDevices);
        S(destination);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        vr.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        mr.a aVarB = aVar.i().b();
        if (aVarB != null) {
            uy.a.b(this.deepLinkNavigator, aVarB, null, 2, null);
        }
        e0(wv.b.a.ADD_NEW_BAND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(Continuation<? super Unit> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.label = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objE = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar = this.getMbpPhysicalDevicesUseCase;
            List<HawkeyeProduct> list = this.productList;
            hVar.label = 1;
            objE = aVar.e(list, hVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        Result.Success success = (Result) objE;
        this.mbpDevices = success instanceof Result.Success ? (List) success.getData() : CollectionsKt.emptyList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        i iVar;
        Result result;
        Collection collection;
        Boolean bool;
        boolean zBooleanValue;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.label = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objA = iVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            d0(N());
            com.disney.wdpro.hawkeye.domain.products.usecase.a aVar = this.hawkeyeGetProductsUseCase;
            HawkeyeHubGuest.d dVar = HawkeyeHubGuest.d.MAGIC_BAND_PLUS;
            iVar.label = 1;
            objA = aVar.a(dVar, iVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            result = (Result) iVar.L$0;
            ResultKt.throwOnFailure(objA);
        }
        r0<a> r0Var = this._composeMagicBandsScreenState;
        collection = (Collection) ((Result.Success) result).getData();
        if (collection.isEmpty()) {
            collection = null;
        }
        List list = (List) collection;
        MagicBandsStateCtaListener magicBandsStateCtaListener = new MagicBandsStateCtaListener(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.j
            public final Object invoke() {
                return k.c0(this.a);
            }
        }, new j(this), new C0035k(this), new l(this), new m(this));
        bool = this.isReassignAllowed;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        r0Var.setValue(J(new yv.a.InterfaceC0213a.ProductListModel(list, magicBandsStateCtaListener, zBooleanValue, new LearnMoreCtaListener(new n(this)))));
        d0(b.d.INSTANCE);
        this.analyticsHelper.c(true, this.mbpDevices);
        return Unit.INSTANCE;
        Result result2 = (Result) objA;
        if (result2 instanceof Result.Success) {
            this.productList = (List) ((Result.Success) result2).getData();
            iVar.L$0 = result2;
            iVar.label = 2;
            if (Z(iVar) != coroutine_suspended) {
                result = result2;
                r0<a> r0Var2 = this._composeMagicBandsScreenState;
                collection = (Collection) ((Result.Success) result).getData();
                if (collection.isEmpty()) {
                    collection = null;
                }
                List list2 = (List) collection;
                MagicBandsStateCtaListener magicBandsStateCtaListener2 = new MagicBandsStateCtaListener(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.j
                    public final Object invoke() {
                        return k.c0(this.a);
                    }
                }, new j(this), new C0035k(this), new l(this), new m(this));
                bool = this.isReassignAllowed;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                r0Var2.setValue(J(new yv.a.InterfaceC0213a.ProductListModel(list2, magicBandsStateCtaListener2, zBooleanValue, new LearnMoreCtaListener(new n(this)))));
                d0(b.d.INSTANCE);
                this.analyticsHelper.c(true, this.mbpDevices);
            }
            return coroutine_suspended;
        }
        if (!(result2 instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this._composeMagicBandsScreenState.setValue(J(yv.a.InterfaceC0213a.C0214a.INSTANCE));
        d0(L(new o(this)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(k kVar) {
        vr.a aVar = kVar.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        kVar.Q(aVar.d().b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(b event) {
        this._eventScreenState.setValue(new MAConsumeOnceEvent(event));
    }

    private final void e0(wv.b.a action) {
        wv.b bVar = this.analyticsHelper;
        HawkeyeMagicBandPlusListAnalyticsData hawkeyeMagicBandPlusListAnalyticsData = this.analyticsData;
        if (hawkeyeMagicBandPlusListAnalyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
            hawkeyeMagicBandPlusListAnalyticsData = null;
        }
        bVar.d(action, hawkeyeMagicBandPlusListAnalyticsData.getIsPrimary(), this.mbpDevices);
    }

    @NotNull
    public final m0<a> K() {
        return this._composeMagicBandsScreenState;
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<b>> P() {
        return this._eventScreenState;
    }

    public final void V(@NotNull AssignAdmissionResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AssignAdmissionResult.AssignAdmissionSuccess) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(null), 3, (Object) null);
        } else if (!(result instanceof AssignAdmissionResult.AssignAdmissionFailed)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void Y() {
        this._screenState.setValue(new MAConsumeOnceEvent(c.C0034c.INSTANCE));
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<c>> getScreenState() {
        return this._screenState;
    }

    public final void initialize() {
        this.analyticsData = new HawkeyeMagicBandPlusListAnalyticsData(true);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(null), 3, (Object) null);
    }

    public final void onBackPressed() {
        this.analyticsHelper.a();
    }

    public final void onResume() {
        if (this.screenContent != null) {
            this._screenState.setValue(new MAConsumeOnceEvent(new c.AddHeader(M())));
        }
    }
}
