package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import android.annotation.SuppressLint;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001vBg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0082@¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u001b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u001b2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u001b2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\u001b2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b8\u00106J\u001d\u0010;\u001a\u00020:2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0003¢\u0006\u0004\b>\u0010?J3\u0010D\u001a\u00020\u001b2\u0006\u0010@\u001a\u0002032\u0006\u0010A\u001a\u0002032\u0006\u0010B\u001a\u0002032\f\u0010C\u001a\b\u0012\u0004\u0012\u0002030!¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u001b¢\u0006\u0004\bF\u0010\u001dJ\r\u0010G\u001a\u00020\u001b¢\u0006\u0004\bG\u0010\u001dJ\r\u0010H\u001a\u00020\u001b¢\u0006\u0004\bH\u0010\u001dJ\r\u0010I\u001a\u00020\u001b¢\u0006\u0004\bI\u0010\u001dJ\r\u0010J\u001a\u00020\u001b¢\u0006\u0004\bJ\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010PR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010QR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010SR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010TR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010UR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010@\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010^R\u0016\u0010B\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010^R\u0016\u0010A\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010^R\u0016\u0010_\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u001c\u0010C\u001a\b\u0012\u0004\u0012\u0002030!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010dR>\u0010g\u001a*\u0012\u0004\u0012\u000203\u0012\n\u0012\b\u0012\u0004\u0012\u0002030!0ej\u0014\u0012\u0004\u0012\u000203\u0012\n\u0012\b\u0012\u0004\u0012\u0002030!`f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010^R\u0016\u0010j\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010.R\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020W0n8F¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020[0r8F¢\u0006\u0006\u001a\u0004\bs\u0010t¨\u0006w"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "getAssignableGuests", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/a;", "assignProduct", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;", "getAccountUser", "Lhr/b;", "Lsr/a;", "contentRepository", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "viewItemFactory", "Loy/b;", "navigationHelper", "Liy/a;", "analyticsHelper", "Luy/a;", "deepLinkNavigator", "Lcom/disney/wdpro/hawkeye/ui/common/e;", "disclaimerClickHandler", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;Lcom/disney/wdpro/hawkeye/domain/guest/usecase/a;Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;Lhr/b;Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;Loy/b;Liy/a;Luy/a;Lcom/disney/wdpro/hawkeye/ui/common/e;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;)V", "", "V", "()V", "content", "O", "(Lsr/a;)V", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "guestList", "f0", "(Lsr/a;Ljava/util/List;)V", "R", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "radioIconData", "e0", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;)V", "Lmr/a;", "assingToGuestDeeplink", "Z", "(Lmr/a;)V", ParkReservationModuleDTO.GUESTS_KEY, "g0", "(Ljava/util/List;)V", "", "currentSelectedGuestId", "Y", "(Ljava/lang/String;)V", "X", "W", "contentResult", "", "Q", "(Ljava/util/List;)I", "", "U", "()Z", "vid", "productId", "visualVid", "xid", "T", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "c0", "onBackPressed", "d0", "N", "h0", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "Loy/b;", "Liy/a;", "Luy/a;", "Lcom/disney/wdpro/hawkeye/ui/common/e;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "_viewContentLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "_errorBannerEvents", "Lpo0/c0;", "Ljava/lang/String;", "screenContent", "Lsr/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableGuestInformation", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "guestData", "Ljava/util/HashMap;", "selectedGuestId", "shouldSkipToCompletionPage", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$i;", "withGuestsViewState", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$i;", "Landroidx/lifecycle/m0;", "S", "()Landroidx/lifecycle/m0;", "viewContentLiveData", "Lpo0/h0;", "P", "()Lpo0/h0;", "errorBannerEvents", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignGuestViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignGuestViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,394:1\n295#2,2:395\n1788#2,4:397\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignGuestViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestViewModel\n*L\n346#1:395,2\n388#1:397,4\n*E\n"})
public final class i extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<MABannerConfig> _errorBannerEvents;

    @NotNull
    private final r0<a> _viewContentLiveData;

    @NotNull
    private final iy.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.usecase.a assignProduct;
    private HawkeyeAssignableGuestsInfo assignableGuestInformation;

    @NotNull
    private final hr.b<sr.a> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.common.e disclaimerClickHandler;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.usecase.d getAccountUser;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.usecase.e getAssignableGuests;

    @NotNull
    private HashMap<String, List<String>> guestData;

    @NotNull
    private final oy.b navigationHelper;

    @NotNull
    private final n parkAppConfiguration;
    private String productId;
    private sr.a screenContent;

    @Nullable
    private String selectedGuestId;
    private boolean shouldSkipToCompletionPage;
    private String vid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a viewItemFactory;
    private String visualVid;
    private a.WithGuests withGuestsViewState;

    @NotNull
    private List<String> xid;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "", "<init>", "()V", "d", "a", "h", "i", "c", "j", "b", "f", "g", "e", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$f;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$g;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$h;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$i;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$j;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "Lkr/e;", "textWithIcon", "<init>", "(Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CompletionMessage extends a {
            public static final int $stable = 8;

            @NotNull
            private final kr.e textWithIcon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CompletionMessage(@NotNull kr.e eVar) {
                super(null);
                Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
                this.textWithIcon = eVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final kr.e getTextWithIcon() {
                return this.textWithIcon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CompletionMessage) && Intrinsics.areEqual(this.textWithIcon, ((CompletionMessage) other).textWithIcon);
            }

            public int hashCode() {
                return this.textWithIcon.hashCode();
            }

            @NotNull
            public String toString() {
                return "CompletionMessage(textWithIcon=" + this.textWithIcon + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends a {
            public static final int $stable = 0;

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                this.id = str;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GuestSelected) && Intrinsics.areEqual(this.id, ((GuestSelected) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestSelected(id=" + this.id + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$d, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMessage");
                this.loadingMessage = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoadingMessage() {
                return this.loadingMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loadingMessage, ((Loading) other).loadingMessage);
            }

            public int hashCode() {
                return this.loadingMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loadingMessage=" + this.loadingMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends a {
            public static final int $stable = 0;

            @NotNull
            public static final e INSTANCE = new e();

            private e() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$f;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class f extends a {
            public static final int $stable = 0;

            @NotNull
            public static final f INSTANCE = new f();

            private f() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$g;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class g extends a {
            public static final int $stable = 0;

            @NotNull
            public static final g INSTANCE = new g();

            private g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$h, reason: from toString */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$h;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "", "", "resortData", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResortResult extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<String> resortData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResortResult(@NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "resortData");
                this.resortData = list;
            }

            @NotNull
            public final List<String> a() {
                return this.resortData;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ResortResult) && Intrinsics.areEqual(this.resortData, ((ResortResult) other).resortData);
            }

            public int hashCode() {
                return this.resortData.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResortResult(resortData=" + this.resortData + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$i, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$i;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "screenTitle", "guestListTitle", "guestListDescription", "", "bandIdText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "magicBandPlusImage", "background", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "f", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "h", "e", "d", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "g", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WithGuests extends a {
            public static final int $stable = 8;

            @NotNull
            private final MAAssetType background;

            @NotNull
            private final String bandIdText;

            @NotNull
            private final TextWithAccessibility continueButtonText;

            @Nullable
            private final TextWithAccessibility guestListDescription;

            @NotNull
            private final TextWithAccessibility guestListTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @Nullable
            private final MAAssetType magicBandPlusImage;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithGuests(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @Nullable TextWithAccessibility textWithAccessibility4, @NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "continueButtonText");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "guestListTitle");
                Intrinsics.checkNotNullParameter(str, "bandIdText");
                Intrinsics.checkNotNullParameter(mAAssetType2, "background");
                this.items = list;
                this.continueButtonText = textWithAccessibility;
                this.screenTitle = textWithAccessibility2;
                this.guestListTitle = textWithAccessibility3;
                this.guestListDescription = textWithAccessibility4;
                this.bandIdText = str;
                this.magicBandPlusImage = mAAssetType;
                this.background = mAAssetType2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MAAssetType getBackground() {
                return this.background;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getBandIdText() {
                return this.bandIdText;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getGuestListDescription() {
                return this.guestListDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final TextWithAccessibility getGuestListTitle() {
                return this.guestListTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithGuests)) {
                    return false;
                }
                WithGuests withGuests = (WithGuests) other;
                return Intrinsics.areEqual(this.items, withGuests.items) && Intrinsics.areEqual(this.continueButtonText, withGuests.continueButtonText) && Intrinsics.areEqual(this.screenTitle, withGuests.screenTitle) && Intrinsics.areEqual(this.guestListTitle, withGuests.guestListTitle) && Intrinsics.areEqual(this.guestListDescription, withGuests.guestListDescription) && Intrinsics.areEqual(this.bandIdText, withGuests.bandIdText) && Intrinsics.areEqual(this.magicBandPlusImage, withGuests.magicBandPlusImage) && Intrinsics.areEqual(this.background, withGuests.background);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> f() {
                return this.items;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final MAAssetType getMagicBandPlusImage() {
                return this.magicBandPlusImage;
            }

            @NotNull
            /* JADX INFO: renamed from: h, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                int iHashCode = ((((((this.items.hashCode() * 31) + this.continueButtonText.hashCode()) * 31) + this.screenTitle.hashCode()) * 31) + this.guestListTitle.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.guestListDescription;
                int iHashCode2 = (((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.bandIdText.hashCode()) * 31;
                MAAssetType mAAssetType = this.magicBandPlusImage;
                return ((iHashCode2 + (mAAssetType != null ? mAAssetType.hashCode() : 0)) * 31) + this.background.hashCode();
            }

            @NotNull
            public String toString() {
                return "WithGuests(items=" + this.items + ", continueButtonText=" + this.continueButtonText + ", screenTitle=" + this.screenTitle + ", guestListTitle=" + this.guestListTitle + ", guestListDescription=" + this.guestListDescription + ", bandIdText=" + this.bandIdText + ", magicBandPlusImage=" + this.magicBandPlusImage + ", background=" + this.background + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.i$a$j, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a$j;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class getGuestsServiceError extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public getGuestsServiceError(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                this.screenTitle = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof getGuestsServiceError) && Intrinsics.areEqual(this.screenTitle, ((getGuestsServiceError) other).screenTitle);
            }

            public int hashCode() {
                return this.screenTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "getGuestsServiceError(screenTitle=" + this.screenTitle + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestViewModel$assignProductToGuest$1$1", f = "HawkeyeAssignGuestViewModel.kt", i = {0, 1, 2}, l = {297, 300, 314}, m = "invokeSuspend", n = {"previousState", "previousState", "previousState"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentSelectedGuestId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$currentSelectedGuestId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(i iVar, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                iVar.N();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new b(this.$currentSelectedGuestId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:44:0x0107  */
        /* JADX WARN: Code duplicated, block: B:46:0x010f  */
        /* JADX WARN: Code duplicated, block: B:47:0x0118  */
        /* JADX WARN: Code duplicated, block: B:48:0x0120  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c9, code lost:
        
            if (kotlinx.coroutines.z0.b(3000, r14) == r0) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0189, code lost:
        
            if (r15.emit(r7, r14) == r0) goto L58;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            List listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            sr.a aVar2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = (a) i.this._viewContentLiveData.getValue();
                if (aVar == null) {
                    return Unit.INSTANCE;
                }
                r0 r0Var = i.this._viewContentLiveData;
                sr.a aVar3 = i.this.screenContent;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar3 = null;
                }
                r0Var.setValue(new a.Loading(aVar3.k()));
                com.disney.wdpro.hawkeye.domain.guest.usecase.a aVar4 = i.this.assignProduct;
                String str = this.$currentSelectedGuestId;
                String str2 = i.this.vid;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vid");
                    str2 = null;
                }
                this.L$0 = aVar;
                this.label = 1;
                obj = aVar4.invoke(str, str2, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                aVar = (a) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                if (i.this.U()) {
                    i.this.W(this.$currentSelectedGuestId);
                } else if (!i.this.xid.isEmpty()) {
                    r0 r0Var2 = i.this._viewContentLiveData;
                    listEmptyList = (List) i.this.guestData.get(this.$currentSelectedGuestId);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    r0Var2.setValue(new a.ResortResult(listEmptyList));
                } else if (i.this.shouldSkipToCompletionPage) {
                    i.this.X(this.$currentSelectedGuestId);
                } else {
                    i.this.Y(this.$currentSelectedGuestId);
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (obj instanceof Result.Success) {
                if (i.this.xid.isEmpty()) {
                    r0 r0Var3 = i.this._viewContentLiveData;
                    sr.a aVar5 = i.this.screenContent;
                    if (aVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        aVar2 = aVar5;
                    }
                    r0Var3.setValue(new a.CompletionMessage(aVar2.e()));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.label = 2;
                }
                if (i.this.U()) {
                    i.this.W(this.$currentSelectedGuestId);
                } else if (!i.this.xid.isEmpty()) {
                    r0 r0Var4 = i.this._viewContentLiveData;
                    listEmptyList = (List) i.this.guestData.get(this.$currentSelectedGuestId);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    r0Var4.setValue(new a.ResortResult(listEmptyList));
                } else if (i.this.shouldSkipToCompletionPage) {
                    i.this.X(this.$currentSelectedGuestId);
                } else {
                    i.this.Y(this.$currentSelectedGuestId);
                }
                return Unit.INSTANCE;
            }
            i.this._viewContentLiveData.setValue(aVar);
            c0 c0Var = i.this._errorBannerEvents;
            sr.a aVar6 = i.this.screenContent;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                aVar6 = null;
            }
            String text = aVar6.b().b().getText();
            sr.a aVar7 = i.this.screenContent;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                aVar2 = aVar7;
            }
            String text2 = aVar2.b().a().getText();
            final i iVar = i.this;
            MABannerConfig mABannerConfig = new MABannerConfig(text2, text, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.j
                public final Object invoke(Object obj2) {
                    return i.b.b(iVar, (MABannerAction) obj2);
                }
            }), (Throwable) null, 8, (DefaultConstructorMarker) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            this.label = 3;
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestViewModel$fetchAndPresentGuestData$1", f = "HawkeyeAssignGuestViewModel.kt", i = {2, 2}, l = {155, 160, 167}, m = "invokeSuspend", n = {"exception", "assignError"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAssignGuestViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignGuestViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestViewModel$fetchAndPresentGuestData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,394:1\n774#2:395\n865#2,2:396\n295#2,2:398\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignGuestViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestViewModel$fetchAndPresentGuestData$1\n*L\n155#1:395\n155#1:396,2\n183#1:398,2\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ sr.a $content;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(sr.a aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$content = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(i iVar, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                iVar.V();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new c(this.$content, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:10:0x0026, B:32:0x00ab, B:13:0x002f, B:23:0x0058, B:24:0x0065, B:26:0x006b, B:28:0x009b, B:16:0x0036, B:18:0x0044, B:20:0x004c, B:29:0x009f), top: B:50:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x009b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0065 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0152, code lost:
        
            if (r3.emit(r5, r12) == r1) goto L47;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            i iVar;
            List arrayList;
            HawkeyeAssignableGuestsInfo.Guest guest;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (i.this.xid.isEmpty() || !i.this.U()) {
                        i iVar2 = i.this;
                        this.label = 2;
                        obj = iVar2.R(this);
                        if (obj == coroutine_suspended) {
                        }
                        arrayList = (List) obj;
                    } else {
                        i iVar3 = i.this;
                        this.label = 1;
                        obj = iVar3.R(this);
                        if (obj == coroutine_suspended) {
                        }
                        iVar = i.this;
                        arrayList = new ArrayList();
                        for (Object obj2 : (Iterable) obj) {
                            guest = (HawkeyeAssignableGuestsInfo.Guest) obj2;
                            iVar.guestData.put(guest.d(), CollectionsKt.listOf(new String[]{guest.b(), guest.c()}));
                            if (iVar.xid.contains(guest.d())) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    iVar = i.this;
                    arrayList = new ArrayList();
                    while (r13.hasNext()) {
                        guest = (HawkeyeAssignableGuestsInfo.Guest) obj2;
                        iVar.guestData.put(guest.d(), CollectionsKt.listOf(new String[]{guest.b(), guest.c()}));
                        if (iVar.xid.contains(guest.d())) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    arrayList = (List) obj;
                }
                i iVar4 = i.this;
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((HawkeyeAssignableGuestsInfo.Guest) next).g());
                HawkeyeAssignableGuestsInfo.Guest guest2 = (HawkeyeAssignableGuestsInfo.Guest) next;
                iVar4.selectedGuestId = guest2 != null ? guest2.d() : null;
                i.this.shouldSkipToCompletionPage = this.$content.g();
                i.this.f0(this.$content, arrayList);
                i.this.g0(arrayList);
                return Unit.INSTANCE;
            } catch (Exception e) {
                i.this.crashHelper.recordHandledException(e);
                i.this._viewContentLiveData.setValue(new a.getGuestsServiceError(this.$content.l()));
                kr.c cVarB = this.$content.b();
                c0 c0Var = i.this._errorBannerEvents;
                String text = cVarB.a().getText();
                String text2 = cVarB.b().getText();
                final i iVar5 = i.this;
                MABannerConfig mABannerConfig = new MABannerConfig(text, text2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.k
                    public final Object invoke(Object obj3) {
                        return i.c.b(iVar5, (MABannerAction) obj3);
                    }
                }), (Throwable) null, 8, (DefaultConstructorMarker) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.L$1 = SpillingKt.nullOutSpilledVariable(cVarB);
                this.label = 3;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestViewModel", f = "HawkeyeAssignGuestViewModel.kt", i = {}, l = {233, 248}, m = "getGuestList", n = {}, s = {}, v = 1)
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
            return i.this.R(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<MAHyperionRadioIconButton.RadioIconData, Unit> {
        e(Object obj) {
            super(1, obj, i.class, "onSelectionChanged", "onSelectionChanged(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;)V", 0);
        }

        public final void a(MAHyperionRadioIconButton.RadioIconData radioIconData) {
            ((i) ((CallableReference) this).receiver).e0(radioIconData);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MAHyperionRadioIconButton.RadioIconData) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<mr.a, Unit> {
        f(Object obj) {
            super(1, obj, i.class, "onAddAGuestPressed", "onAddAGuestPressed(Lcom/disney/wdpro/hawkeye/cms/deeplink/DeepLinkDestination;)V", 0);
        }

        public final void a(mr.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((i) ((CallableReference) this).receiver).Z(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mr.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Inject
    public i(@NotNull com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar, @NotNull com.disney.wdpro.hawkeye.domain.guest.usecase.a aVar, @NotNull com.disney.wdpro.hawkeye.domain.guest.usecase.d dVar, @NotNull hr.b<sr.a> bVar, @NotNull com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a aVar2, @NotNull oy.b bVar2, @NotNull iy.a aVar3, @NotNull uy.a aVar4, @NotNull com.disney.wdpro.hawkeye.ui.common.e eVar2, @NotNull n nVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(eVar, "getAssignableGuests");
        Intrinsics.checkNotNullParameter(aVar, "assignProduct");
        Intrinsics.checkNotNullParameter(dVar, "getAccountUser");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(aVar2, "viewItemFactory");
        Intrinsics.checkNotNullParameter(bVar2, "navigationHelper");
        Intrinsics.checkNotNullParameter(aVar3, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar4, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(eVar2, "disclaimerClickHandler");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.getAssignableGuests = eVar;
        this.assignProduct = aVar;
        this.getAccountUser = dVar;
        this.contentRepository = bVar;
        this.viewItemFactory = aVar2;
        this.navigationHelper = bVar2;
        this.analyticsHelper = aVar3;
        this.deepLinkNavigator = aVar4;
        this.disclaimerClickHandler = eVar2;
        this.parkAppConfiguration = nVar;
        this.crashHelper = oVar;
        this._viewContentLiveData = new r0<>();
        this._errorBannerEvents = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.xid = CollectionsKt.emptyList();
        this.guestData = new HashMap<>();
    }

    private final void O(sr.a content) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(content, null), 3, (Object) null);
    }

    private final int Q(List<HawkeyeAssignableGuestsInfo.Guest> contentResult) {
        List<HawkeyeAssignableGuestsInfo.Guest> list = contentResult;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((HawkeyeAssignableGuestsInfo.Guest) it.next()).g() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r9 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(Continuation<? super List<HawkeyeAssignableGuestsInfo.Guest>> continuation) throws Exception {
        d dVar;
        i iVar;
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
        Object objA = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = null;
        if (i2 != 0) {
            if (i2 == 1) {
                iVar = (i) dVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            Result.Success success = (Result) objA;
            if (success instanceof Result.Success) {
                return CollectionsKt.listOf(success.getData());
            }
            if (success instanceof Result.Failure) {
                throw ((Result.Failure) success).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar = this.getAssignableGuests;
        String str = this.productId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        }
        com.disney.wdpro.hawkeye.domain.guest.usecase.e.a aVar = new com.disney.wdpro.hawkeye.domain.guest.usecase.e.a(str, HawkeyeAssignableGuestsInfo.b.BAND_PLUS);
        dVar.L$0 = this;
        dVar.label = 1;
        objA = eVar.a(aVar, true, dVar);
        if (objA != coroutine_suspended) {
            iVar = this;
        }
        return coroutine_suspended;
        Result.Success success2 = (Result) objA;
        if (!(success2 instanceof Result.Success)) {
            if (success2 instanceof Result.Failure) {
                throw ((Result.Failure) success2).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        iVar.assignableGuestInformation = (HawkeyeAssignableGuestsInfo) success2.getData();
        if (U()) {
            HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo2 = this.assignableGuestInformation;
            if (hawkeyeAssignableGuestsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            } else {
                hawkeyeAssignableGuestsInfo = hawkeyeAssignableGuestsInfo2;
            }
            return hawkeyeAssignableGuestsInfo.a();
        }
        com.disney.wdpro.hawkeye.domain.guest.usecase.d dVar2 = this.getAccountUser;
        dVar.L$0 = null;
        dVar.label = 2;
        objA = dVar2.invoke(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"VisibleForTests"})
    public final boolean U() {
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), "WDW");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        r0<a> r0Var = this._viewContentLiveData;
        sr.a aVar = this.screenContent;
        sr.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        r0Var.setValue(new a.Loading(aVar.k()));
        sr.a aVar3 = this.screenContent;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            aVar2 = aVar3;
        }
        O(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(String currentSelectedGuestId) {
        String str;
        String str2;
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo;
        if (this.selectedGuestId == null) {
            this._viewContentLiveData.setValue(a.b.INSTANCE);
            return;
        }
        oy.b bVar = this.navigationHelper;
        String str3 = this.productId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str3;
        }
        String str4 = this.vid;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vid");
            str2 = null;
        } else {
            str2 = str4;
        }
        HawkeyeAssignAdmissionActivity.b bVar2 = HawkeyeAssignAdmissionActivity.b.LINKING;
        boolean z = this.shouldSkipToCompletionPage;
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo2 = this.assignableGuestInformation;
        if (hawkeyeAssignableGuestsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            hawkeyeAssignableGuestsInfo = null;
        } else {
            hawkeyeAssignableGuestsInfo = hawkeyeAssignableGuestsInfo2;
        }
        bVar.a(new oy.b.a.AssignAdmission(currentSelectedGuestId, str, str2, bVar2, hawkeyeAssignableGuestsInfo, null, z));
        this._viewContentLiveData.setValue(a.e.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(String currentSelectedGuestId) {
        String str;
        String str2;
        this._viewContentLiveData.setValue(a.g.INSTANCE);
        oy.b bVar = this.navigationHelper;
        String str3 = this.productId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str3;
        }
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = this.assignableGuestInformation;
        if (hawkeyeAssignableGuestsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            hawkeyeAssignableGuestsInfo = null;
        }
        MAAssetType mAAssetTypeB = hawkeyeAssignableGuestsInfo.b();
        String str4 = this.vid;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vid");
            str2 = null;
        } else {
            str2 = str4;
        }
        bVar.a(new oy.b.a.Confirmation(currentSelectedGuestId, str2, true, true, mAAssetTypeB, false, str, false, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(String currentSelectedGuestId) {
        String str;
        String str2;
        String str3;
        oy.b bVar = this.navigationHelper;
        String str4 = this.productId;
        Object obj = null;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str4;
        }
        String str5 = this.vid;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vid");
            str2 = null;
        } else {
            str2 = str5;
        }
        String str6 = this.visualVid;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("visualVid");
            str3 = null;
        } else {
            str3 = str6;
        }
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = this.assignableGuestInformation;
        if (hawkeyeAssignableGuestsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            hawkeyeAssignableGuestsInfo = null;
        }
        MAAssetType mAAssetTypeB = hawkeyeAssignableGuestsInfo.b();
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo2 = this.assignableGuestInformation;
        if (hawkeyeAssignableGuestsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            hawkeyeAssignableGuestsInfo2 = null;
        }
        for (Object obj2 : hawkeyeAssignableGuestsInfo2.a()) {
            if (Intrinsics.areEqual(((HawkeyeAssignableGuestsInfo.Guest) obj2).d(), this.selectedGuestId)) {
                obj = obj2;
                break;
            }
        }
        HawkeyeAssignableGuestsInfo.Guest guest = (HawkeyeAssignableGuestsInfo.Guest) obj;
        bVar.a(new oy.b.a.PairMbp(currentSelectedGuestId, str, str2, str3, mAAssetTypeB, "MAGIC_BAND_PLUS", false, guest != null ? guest.g() : false, false, 256, null));
        this._viewContentLiveData.setValue(a.f.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(mr.a assingToGuestDeeplink) {
        this.analyticsHelper.a();
        this.deepLinkNavigator.a(assingToGuestDeeplink, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.h
            public final Object invoke(Object obj) {
                return i.b0((DeepLinkNavigationEntry.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeepLinkNavigationEntry.b b0(DeepLinkNavigationEntry.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$navigateTo");
        DeepLinkNavigationEntry.b bVarL = bVar.l();
        Intrinsics.checkNotNullExpressionValue(bVarL, "launchWithImplicitIntent(...)");
        return bVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(MAHyperionRadioIconButton.RadioIconData radioIconData) {
        if (radioIconData != null) {
            this.selectedGuestId = radioIconData.getUniqueId();
            this._viewContentLiveData.setValue(new a.GuestSelected(radioIconData.getUniqueId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(sr.a content, List<HawkeyeAssignableGuestsInfo.Guest> guestList) throws NoWhenBranchMatchedException {
        Object obj;
        List listMutableListOf;
        Result.Success successA = this.viewItemFactory.a(content, guestList, new e(this), new f(this));
        r0<a> r0Var = this._viewContentLiveData;
        if (successA instanceof Result.Success) {
            if (U()) {
                Result.Success success = successA;
                listMutableListOf = CollectionsKt.mutableListOf(new MADiffUtilAdapterItem[]{CollectionsKt.getOrNull((List) success.getData(), 0), CollectionsKt.getOrNull((List) success.getData(), 1), CollectionsKt.getOrNull((List) success.getData(), 2)});
                if (!this.xid.isEmpty()) {
                    listMutableListOf.remove(1);
                }
            } else {
                listMutableListOf = (List) successA.getData();
            }
            List list = listMutableListOf;
            TextWithAccessibility textWithAccessibilityF = content.f();
            TextWithAccessibility textWithAccessibilityL = content.l();
            TextWithAccessibility textWithAccessibilityI = content.i();
            HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = null;
            TextWithAccessibility textWithAccessibilityH = U() ? content.h() : null;
            String str = this.visualVid;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("visualVid");
                str = null;
            }
            String strD = content.d(str);
            HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo2 = this.assignableGuestInformation;
            if (hawkeyeAssignableGuestsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("assignableGuestInformation");
            } else {
                hawkeyeAssignableGuestsInfo = hawkeyeAssignableGuestsInfo2;
            }
            a.WithGuests withGuests = new a.WithGuests(list, textWithAccessibilityF, textWithAccessibilityL, textWithAccessibilityI, textWithAccessibilityH, strD, hawkeyeAssignableGuestsInfo.b(), content.c());
            this.withGuestsViewState = withGuests;
            obj = withGuests;
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            obj = a.b.INSTANCE;
        }
        r0Var.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(List<HawkeyeAssignableGuestsInfo.Guest> guests) {
        int iQ = Q(guests);
        iy.a aVar = this.analyticsHelper;
        int size = guests.size();
        String str = this.productId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        }
        aVar.c(size, iQ, str);
    }

    public final void N() {
        this.analyticsHelper.d();
        String str = this.selectedGuestId;
        if (str != null) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(str, null), 3, (Object) null);
        }
    }

    @NotNull
    public final h0<MABannerConfig> P() {
        return this._errorBannerEvents;
    }

    @NotNull
    public final m0<a> S() {
        return this._viewContentLiveData;
    }

    public final void T(@NotNull String vid, @NotNull String productId, @NotNull String visualVid, @NotNull List<String> xid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(visualVid, "visualVid");
        Intrinsics.checkNotNullParameter(xid, "xid");
        this.vid = vid;
        this.productId = productId;
        this.visualVid = visualVid;
        this.xid = xid;
        Result.Success content = this.contentRepository.getContent();
        if (!(content instanceof Result.Success)) {
            this._viewContentLiveData.setValue(a.b.INSTANCE);
        } else {
            this.screenContent = (sr.a) content.getData();
            V();
        }
    }

    public final void c0() {
        com.disney.wdpro.hawkeye.ui.common.e eVar = this.disclaimerClickHandler;
        sr.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        eVar.a(aVar.j().b());
    }

    public final void d0() {
        V();
    }

    public final void h0() {
        r0<a> r0Var = this._viewContentLiveData;
        a.WithGuests withGuests = this.withGuestsViewState;
        if (withGuests == null) {
            Intrinsics.throwUninitializedPropertyAccessException("withGuestsViewState");
            withGuests = null;
        }
        r0Var.setValue(withGuests);
    }

    public final void onBackPressed() {
        this.analyticsHelper.b();
    }
}
