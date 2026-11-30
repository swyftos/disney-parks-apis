package com.disney.wdpro.hawkeye.ui.link.assignAdmission;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001lBg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010!J\u0019\u0010&\u001a\u00020\u001d2\b\b\u0002\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J5\u00100\u001a\b\u0012\u0004\u0012\u00020/0+2\u0006\u0010(\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\b\u0010.\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u0010!J\u000f\u00103\u001a\u00020\u001dH\u0002¢\u0006\u0004\b3\u0010!J\u000f\u00104\u001a\u00020\u001dH\u0002¢\u0006\u0004\b4\u0010!J\u001f\u00108\u001a\u00020\u001d2\u0006\u00105\u001a\u00020$2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001d2\u0006\u00105\u001a\u00020$H\u0002¢\u0006\u0004\b:\u0010'J\u000f\u0010;\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010!J\u000f\u0010<\u001a\u00020\u001dH\u0002¢\u0006\u0004\b<\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010@R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010AR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010BR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010CR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010DR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010ER\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010FR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010TR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Y\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010RR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010RR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020I0b8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020M0f8F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010k\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010j¨\u0006m"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "getAllAssignableAdmissions", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;", "associateProduct", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/a;", "unassociateProduct", "Lhr/b;", "Lrr/a;", "contentRepository", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "viewItemFactory", "Loy/b;", "navigationHelper", "Lfy/a;", "analyticsHelper", "Luy/a;", "deepLinkNavigator", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "hawkeyeGetDevice", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeyeHeadless", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/a;Lhr/b;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;Loy/b;Lfy/a;Luy/a;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "params", "", "Y", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)V", "onBackPressed", "()V", "j0", "d0", "", "forceRefresh", "b0", "(Z)V", "content", "U", "(Lrr/a;Z)V", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "temporalAdmissionsList", "currentlyAssignedAdmission", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "V", "(Lrr/a;Ljava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;)Ljava/util/List;", "e0", "f0", "h0", "doFinish", "Lkr/e;", "completionMessage", "T", "(ZLkr/e;)V", "i0", "g0", "k0", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/a;", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "Loy/b;", "Lfy/a;", "Luy/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "_viewContentLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "_bannerErrorsFlow", "Lpo0/c0;", "", "swid", "Ljava/lang/String;", "productId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "screenContent", "Lrr/a;", "shouldSkipToCompletionPage", "Z", "selectedAdmissionId", "admissionsList", "Ljava/util/List;", "incomingData", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "Lmr/a;", "disclaimerDeeplink", "Lmr/a;", "vid", "Landroidx/lifecycle/m0;", "X", "()Landroidx/lifecycle/m0;", "viewContentLiveData", "Lpo0/h0;", "W", "()Lpo0/h0;", "bannerErrorsFlow", "()Z", "isReassignFlow", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,452:1\n295#2,2:453\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionViewModel\n*L\n148#1:453,2\n*E\n"})
public final class e extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<MABannerConfig> _bannerErrorsFlow;

    @NotNull
    private final r0<a> _viewContentLiveData;

    @Nullable
    private List<HawkeyeAssignableGuestsInfo.Guest> admissionsList;

    @NotNull
    private final fy.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest_products.usecase.c associateProduct;

    @NotNull
    private final hr.b<rr.a> contentRepository;

    @NotNull
    private final o crashHelper;

    @Nullable
    private HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission;

    @NotNull
    private final uy.a deepLinkNavigator;

    @Nullable
    private mr.a disclaimerDeeplink;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.usecase.e getAllAssignableAdmissions;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a hawkeyeGetDevice;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c hawkeyeHeadless;
    private HawkeyeAssignAdmissionActivity.AssignAdmissionParams incomingData;

    @NotNull
    private final oy.b navigationHelper;

    @Nullable
    private String productId;
    private rr.a screenContent;

    @Nullable
    private String selectedAdmissionId;
    private boolean shouldSkipToCompletionPage;
    private String swid;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest_products.usecase.a unassociateProduct;
    private String vid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g viewItemFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "", "<init>", "()V", "d", "h", "i", "g", "c", "b", "j", "e", "f", "a", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$f;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lkr/e;", "backgroundErrorMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AdmissionFetchFailed extends a {
            public static final int $stable = 8;

            @NotNull
            private final kr.e backgroundErrorMessage;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AdmissionFetchFailed(@NotNull TextWithAccessibility textWithAccessibility, @NotNull kr.e eVar) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(eVar, "backgroundErrorMessage");
                this.screenTitle = textWithAccessibility;
                this.backgroundErrorMessage = eVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final kr.e getBackgroundErrorMessage() {
                return this.backgroundErrorMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AdmissionFetchFailed)) {
                    return false;
                }
                AdmissionFetchFailed admissionFetchFailed = (AdmissionFetchFailed) other;
                return Intrinsics.areEqual(this.screenTitle, admissionFetchFailed.screenTitle) && Intrinsics.areEqual(this.backgroundErrorMessage, admissionFetchFailed.backgroundErrorMessage);
            }

            public int hashCode() {
                return (this.screenTitle.hashCode() * 31) + this.backgroundErrorMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "AdmissionFetchFailed(screenTitle=" + this.screenTitle + ", backgroundErrorMessage=" + this.backgroundErrorMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B7\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0001\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "admissionItems", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "admissionsListTitle", "admissionsListDescription", "Lrr/a$c;", "disclaimer", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lrr/a$c;)V", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAdmissionsListTitle", "getAdmissionsListDescription", "Lrr/a$c;", "getDisclaimer", "()Lrr/a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$j;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class b extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> admissionItems;

            @NotNull
            private final TextWithAccessibility admissionsListDescription;

            @NotNull
            private final TextWithAccessibility admissionsListTitle;

            @NotNull
            private final rr.a.c disclaimer;

            @NotNull
            private final TextWithAccessibility screenTitle;

            public /* synthetic */ b(List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, rr.a.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, cVar);
            }

            @NotNull
            public List<MADiffUtilAdapterItem> a() {
                return this.admissionItems;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            private b(List<? extends MADiffUtilAdapterItem> list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, rr.a.c cVar) {
                super(null);
                this.admissionItems = list;
                this.screenTitle = textWithAccessibility;
                this.admissionsListTitle = textWithAccessibility2;
                this.admissionsListDescription = textWithAccessibility3;
                this.disclaimer = cVar;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AssigningAdmission extends h {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssigningAdmission(@NotNull TextWithAccessibility textWithAccessibility) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMessage");
                this.loadingMessage = textWithAccessibility;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.e.a.h
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getLoadingMessage() {
                return this.loadingMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AssigningAdmission) && Intrinsics.areEqual(this.loadingMessage, ((AssigningAdmission) other).loadingMessage);
            }

            public int hashCode() {
                return this.loadingMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "AssigningAdmission(loadingMessage=" + this.loadingMessage + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$d, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "Lkr/e;", "completionMessage", "<init>", "(Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AssignmentCompleteState extends a {
            public static final int $stable = 8;

            @NotNull
            private final kr.e completionMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssignmentCompleteState(@NotNull kr.e eVar) {
                super(null);
                Intrinsics.checkNotNullParameter(eVar, "completionMessage");
                this.completionMessage = eVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final kr.e getCompletionMessage() {
                return this.completionMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AssignmentCompleteState) && Intrinsics.areEqual(this.completionMessage, ((AssignmentCompleteState) other).completionMessage);
            }

            public int hashCode() {
                return this.completionMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "AssignmentCompleteState(completionMessage=" + this.completionMessage + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$e, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0080e extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0080e INSTANCE = new C0080e();

            private C0080e() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$f;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class f extends a {
            public static final int $stable = 0;

            @NotNull
            public static final f INSTANCE = new f();

            private f() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$g, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$g;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadingAdmissions extends h {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadingAdmissions(@NotNull TextWithAccessibility textWithAccessibility) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMessage");
                this.loadingMessage = textWithAccessibility;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.e.a.h
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getLoadingMessage() {
                return this.loadingMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadingAdmissions) && Intrinsics.areEqual(this.loadingMessage, ((LoadingAdmissions) other).loadingMessage);
            }

            public int hashCode() {
                return this.loadingMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoadingAdmissions(loadingMessage=" + this.loadingMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$g;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$i;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class h extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingMessage;

            public /* synthetic */ h(TextWithAccessibility textWithAccessibility, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getLoadingMessage() {
                return this.loadingMessage;
            }

            private h(TextWithAccessibility textWithAccessibility) {
                super(null);
                this.loadingMessage = textWithAccessibility;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$i, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$i;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RemovingAdmission extends h {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RemovingAdmission(@NotNull TextWithAccessibility textWithAccessibility) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMessage");
                this.loadingMessage = textWithAccessibility;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.e.a.h
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getLoadingMessage() {
                return this.loadingMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RemovingAdmission) && Intrinsics.areEqual(this.loadingMessage, ((RemovingAdmission) other).loadingMessage);
            }

            public int hashCode() {
                return this.loadingMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "RemovingAdmission(loadingMessage=" + this.loadingMessage + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$a$j, reason: from toString */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$j;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$b;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "admissionItems", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "admissionsListTitle", "admissionsListDescription", "Lrr/a$c;", "disclaimer", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lrr/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAdmissionsListTitle", "getAdmissionsListDescription", "Lrr/a$c;", "getDisclaimer", "()Lrr/a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WithAdmissions extends b {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> admissionItems;

            @NotNull
            private final TextWithAccessibility admissionsListDescription;

            @NotNull
            private final TextWithAccessibility admissionsListTitle;

            @NotNull
            private final rr.a.c disclaimer;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithAdmissions(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull rr.a.c cVar) {
                super(list, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, cVar, null);
                Intrinsics.checkNotNullParameter(list, "admissionItems");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "admissionsListTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "admissionsListDescription");
                Intrinsics.checkNotNullParameter(cVar, "disclaimer");
                this.admissionItems = list;
                this.screenTitle = textWithAccessibility;
                this.admissionsListTitle = textWithAccessibility2;
                this.admissionsListDescription = textWithAccessibility3;
                this.disclaimer = cVar;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.e.a.b
            @NotNull
            public List<MADiffUtilAdapterItem> a() {
                return this.admissionItems;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.e.a.b
            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithAdmissions)) {
                    return false;
                }
                WithAdmissions withAdmissions = (WithAdmissions) other;
                return Intrinsics.areEqual(this.admissionItems, withAdmissions.admissionItems) && Intrinsics.areEqual(this.screenTitle, withAdmissions.screenTitle) && Intrinsics.areEqual(this.admissionsListTitle, withAdmissions.admissionsListTitle) && Intrinsics.areEqual(this.admissionsListDescription, withAdmissions.admissionsListDescription) && Intrinsics.areEqual(this.disclaimer, withAdmissions.disclaimer);
            }

            public int hashCode() {
                return (((((((this.admissionItems.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.admissionsListTitle.hashCode()) * 31) + this.admissionsListDescription.hashCode()) * 31) + this.disclaimer.hashCode();
            }

            @NotNull
            public String toString() {
                return "WithAdmissions(admissionItems=" + this.admissionItems + ", screenTitle=" + this.screenTitle + ", admissionsListTitle=" + this.admissionsListTitle + ", admissionsListDescription=" + this.admissionsListDescription + ", disclaimer=" + this.disclaimer + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionViewModel$displayCompletion$1", f = "HawkeyeAssignAdmissionViewModel.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $doFinish;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$doFinish = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(this.$doFinish, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(3000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e.this.i0(this.$doFinish);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionViewModel$fetchAndPresentAdmissionData$1", f = "HawkeyeAssignAdmissionViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {182, 196}, m = "invokeSuspend", n = {"temporalAdmissionsList", "productImageSearch", "temporalAdmissionsList", "productImageSearch", "getAdmissionData", "getAdmissionError"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionViewModel$fetchAndPresentAdmissionData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,452:1\n1#2:453\n295#3,2:454\n295#3,2:456\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionViewModel$fetchAndPresentAdmissionData$1\n*L\n215#1:454,2\n218#1:456,2\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ rr.a $content;
        final /* synthetic */ boolean $forceRefresh;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, e eVar, rr.a aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$forceRefresh = z;
            this.this$0 = eVar;
            this.$content = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(e eVar, rr.a aVar, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                eVar.U(aVar, true);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$forceRefresh, this.this$0, this.$content, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:45:0x0101  */
        /* JADX WARN: Code duplicated, block: B:46:0x0106  */
        /* JADX WARN: Code duplicated, block: B:49:0x0112  */
        /* JADX WARN: Code duplicated, block: B:52:0x011c  */
        /* JADX WARN: Code duplicated, block: B:55:0x012c  */
        /* JADX WARN: Code duplicated, block: B:61:0x014b  */
        /* JADX WARN: Code duplicated, block: B:62:0x0152  */
        /* JADX WARN: Code duplicated, block: B:82:0x00ea A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x013d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:? A[LOOP:1: B:53:0x0126->B:87:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x023f, code lost:
        
            if (r5.emit(r11, r18) == r1) goto L77;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Ref.ObjectRef objectRef;
            com.disney.wdpro.hawkeye.domain.guest.usecase.e.a aVar;
            Object objA;
            Ref.ObjectRef objectRef2;
            Iterator it;
            Object next;
            HawkeyeAssignableGuestsInfo.Guest guest;
            HawkeyeAssignableGuestsInfo.Guest guest2;
            String strD;
            HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams;
            String currentlyAssignedGuestAdmissionId;
            rr.a.h hVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = null;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$2;
                    aVar = (com.disney.wdpro.hawkeye.domain.guest.usecase.e.a) this.L$1;
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef2 = objectRef3;
                    objA = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            if (!this.$forceRefresh) {
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams3 = this.this$0.incomingData;
                if (assignAdmissionParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams3 = null;
                }
                if (assignAdmissionParams3.getAssignableGuests() != null) {
                    HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams4 = this.this$0.incomingData;
                    if (assignAdmissionParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                        assignAdmissionParams4 = null;
                    }
                    HawkeyeAssignableGuestsInfo assignableGuests = assignAdmissionParams4.getAssignableGuests();
                    Intrinsics.checkNotNull(assignableGuests);
                    objectRef.element = assignableGuests.a();
                }
                this.this$0.admissionsList = (List) objectRef.element;
                e eVar = this.this$0;
                it = ((Iterable) objectRef.element).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((HawkeyeAssignableGuestsInfo.Guest) next).g());
                guest = (HawkeyeAssignableGuestsInfo.Guest) next;
                if (guest != null || (strD = guest.d()) == null) {
                    guest2 = (HawkeyeAssignableGuestsInfo.Guest) CollectionsKt.firstOrNull((List) objectRef.element);
                    if (guest2 != null) {
                        strD = guest2.d();
                    } else {
                        strD = null;
                    }
                }
                eVar.selectedAdmissionId = strD;
                assignAdmissionParams = this.this$0.incomingData;
                if (assignAdmissionParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams = null;
                }
                currentlyAssignedGuestAdmissionId = assignAdmissionParams.getCurrentlyAssignedGuestAdmissionId();
                if (currentlyAssignedGuestAdmissionId != null) {
                    e eVar2 = this.this$0;
                    for (Object obj3 : (Iterable) objectRef.element) {
                        if (Intrinsics.areEqual(((HawkeyeAssignableGuestsInfo.Guest) obj3).d(), currentlyAssignedGuestAdmissionId)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    eVar2.currentlyAssignedAdmission = (HawkeyeAssignableGuestsInfo.Guest) obj2;
                }
                if (this.this$0.Z()) {
                    hVarA = this.$content.i();
                } else {
                    hVarA = this.$content.a();
                }
                e eVar3 = this.this$0;
                this.this$0._viewContentLiveData.setValue(new a.WithAdmissions(eVar3.V(this.$content, (List) objectRef.element, eVar3.currentlyAssignedAdmission), hVarA.getScreenTitle(), hVarA.getHeaderTitle(), hVarA.a(), this.$content.c()));
                this.this$0.k0();
                return Unit.INSTANCE;
            }
            String str = this.this$0.productId;
            aVar = str != null ? new com.disney.wdpro.hawkeye.domain.guest.usecase.e.a(str, HawkeyeAssignableGuestsInfo.b.BAND_PLUS) : null;
            com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar4 = this.this$0.getAllAssignableAdmissions;
            boolean z = this.$forceRefresh;
            this.L$0 = objectRef;
            this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
            this.L$2 = objectRef;
            this.label = 1;
            objA = eVar4.a(aVar, z, this);
            if (objA != coroutine_suspended) {
                objectRef2 = objectRef;
            }
            return coroutine_suspended;
            Result.Success success = (Result) objA;
            if (success instanceof Result.Success) {
                objectRef.element = ((HawkeyeAssignableGuestsInfo) success.getData()).a();
                objectRef = objectRef2;
                this.this$0.admissionsList = (List) objectRef.element;
                e eVar5 = this.this$0;
                it = ((Iterable) objectRef.element).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((HawkeyeAssignableGuestsInfo.Guest) next).g());
                guest = (HawkeyeAssignableGuestsInfo.Guest) next;
                if (guest != null) {
                    guest2 = (HawkeyeAssignableGuestsInfo.Guest) CollectionsKt.firstOrNull((List) objectRef.element);
                    if (guest2 != null) {
                        strD = guest2.d();
                    } else {
                        strD = null;
                    }
                } else {
                    guest2 = (HawkeyeAssignableGuestsInfo.Guest) CollectionsKt.firstOrNull((List) objectRef.element);
                    if (guest2 != null) {
                        strD = guest2.d();
                    } else {
                        strD = null;
                    }
                }
                eVar5.selectedAdmissionId = strD;
                assignAdmissionParams = this.this$0.incomingData;
                if (assignAdmissionParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams = null;
                }
                currentlyAssignedGuestAdmissionId = assignAdmissionParams.getCurrentlyAssignedGuestAdmissionId();
                if (currentlyAssignedGuestAdmissionId != null) {
                    e eVar6 = this.this$0;
                    while (r4.hasNext()) {
                        if (Intrinsics.areEqual(((HawkeyeAssignableGuestsInfo.Guest) obj3).d(), currentlyAssignedGuestAdmissionId)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    eVar6.currentlyAssignedAdmission = (HawkeyeAssignableGuestsInfo.Guest) obj2;
                }
                if (this.this$0.Z()) {
                    hVarA = this.$content.i();
                } else {
                    hVarA = this.$content.a();
                }
                e eVar7 = this.this$0;
                this.this$0._viewContentLiveData.setValue(new a.WithAdmissions(eVar7.V(this.$content, (List) objectRef.element, eVar7.currentlyAssignedAdmission), hVarA.getScreenTitle(), hVarA.getHeaderTitle(), hVarA.a(), this.$content.c()));
                this.this$0.k0();
                return Unit.INSTANCE;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.crashHelper.recordHandledException(((Result.Failure) success).getException());
            kr.d dVarB = this.$content.d().b();
            r0 r0Var = this.this$0._viewContentLiveData;
            HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams5 = this.this$0.incomingData;
            if (assignAdmissionParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("incomingData");
            } else {
                assignAdmissionParams2 = assignAdmissionParams5;
            }
            r0Var.setValue(new a.AdmissionFetchFailed(assignAdmissionParams2.getCurrentlyAssignedGuestAdmissionId() != null ? this.$content.i().getScreenTitle() : this.$content.a().getScreenTitle(), dVarB.a()));
            c0 c0Var = this.this$0._bannerErrorsFlow;
            String text = dVarB.b().a().getText();
            String text2 = dVarB.b().b().getText();
            final e eVar8 = this.this$0;
            final rr.a aVar2 = this.$content;
            MABannerConfig mABannerConfig = new MABannerConfig(text, text2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.f
                public final Object invoke(Object obj4) {
                    return e.c.b(eVar8, aVar2, (MABannerAction) obj4);
                }
            }), (Throwable) null, 8, (DefaultConstructorMarker) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
            this.L$2 = SpillingKt.nullOutSpilledVariable(success);
            this.L$3 = SpillingKt.nullOutSpilledVariable(dVarB);
            this.L$4 = objectRef;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        d(Object obj) {
            super(0, obj, e.class, "onAssignAdmissionPressed", "onAssignAdmissionPressed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m442invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m442invoke() {
            ((e) ((CallableReference) this).receiver).e0();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.e$e, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C0081e extends FunctionReferenceImpl implements Function0<Unit> {
        C0081e(Object obj) {
            super(0, obj, e.class, "onSkipAssignmentPressed", "onSkipAssignmentPressed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m443invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m443invoke() {
            ((e) ((CallableReference) this).receiver).h0();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/link/assignAdmission/e$f", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "radioIconData", "", "onCheckChanged", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements MAHyperionRadioGroup.MAOnCheckedChangeListener {
        f() {
        }

        public void onCheckChanged(MAHyperionRadioIconButton.RadioIconData radioIconData) {
            if (radioIconData != null) {
                e.this.selectedAdmissionId = radioIconData.getUniqueId();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, e.class, "onLinkAnotherTicketOrPassPressed", "onLinkAnotherTicketOrPassPressed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m444invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m444invoke() {
            ((e) ((CallableReference) this).receiver).f0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, e.class, "onRemoveCurrentAdmissionPressed", "onRemoveCurrentAdmissionPressed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m445invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m445invoke() {
            ((e) ((CallableReference) this).receiver).g0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionViewModel$onAssignAdmissionPressed$1$1", f = "HawkeyeAssignAdmissionViewModel.kt", i = {1}, l = {294, 307}, m = "invokeSuspend", n = {"assignAdmissionError"}, s = {"L$0"}, v = 1)
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $selectedAdmissionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$selectedAdmissionId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(e eVar, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                eVar.e0();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new i(this.$selectedAdmissionId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f0, code lost:
        
            if (r1.emit(r5, r12) == r0) goto L46;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            kr.e eVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            rr.a aVar = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.guest_products.usecase.c cVar = e.this.associateProduct;
            String str = this.$selectedAdmissionId;
            HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = e.this.incomingData;
            if (assignAdmissionParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                assignAdmissionParams = null;
            }
            String vid = assignAdmissionParams.getVid();
            this.label = 1;
            obj = cVar.invoke(str, vid, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                e eVar = e.this;
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = eVar.incomingData;
                if (assignAdmissionParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams2 = null;
                }
                boolean z = assignAdmissionParams2.getFlowType() == HawkeyeAssignAdmissionActivity.b.MBP_LIST;
                if (e.this.Z()) {
                    rr.a aVar2 = e.this.screenContent;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        aVar = aVar2;
                    }
                    eVarA = aVar.b().b();
                } else {
                    rr.a aVar3 = e.this.screenContent;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        aVar = aVar3;
                    }
                    eVarA = aVar.b().a();
                }
                eVar.T(z, eVarA);
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                rr.a aVar4 = e.this.screenContent;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    aVar = aVar4;
                }
                kr.c cVarA = aVar.d().a();
                c0 c0Var = e.this._bannerErrorsFlow;
                String text = cVarA.a().getText();
                String text2 = cVarA.b().getText();
                final e eVar2 = e.this;
                MABannerConfig mABannerConfig = new MABannerConfig(text, text2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.g
                    public final Object invoke(Object obj2) {
                        return e.i.b(eVar2, (MABannerAction) obj2);
                    }
                }), (Throwable) null, 8, (DefaultConstructorMarker) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(cVarA);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionViewModel$onRemoveCurrentAdmissionPressed$1$1", f = "HawkeyeAssignAdmissionViewModel.kt", i = {1, 1}, l = {412, 424}, m = "invokeSuspend", n = {"result", "removalError"}, s = {"L$0", "L$1"}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeAssignableGuestsInfo.Guest $guest;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(HawkeyeAssignableGuestsInfo.Guest guest, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$guest = guest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(e eVar, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                eVar.g0();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new j(this.$guest, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00f6, code lost:
        
            if (r2.emit(r6, r13) == r0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            rr.a aVar = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.guest_products.usecase.a aVar2 = e.this.unassociateProduct;
            String strD = this.$guest.d();
            HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = e.this.incomingData;
            if (assignAdmissionParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                assignAdmissionParams = null;
            }
            String vid = assignAdmissionParams.getVid();
            this.label = 1;
            obj = aVar2.invoke(strD, vid, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Success) {
                if (e.this.admissionsList != null) {
                    e eVar = e.this;
                    HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = eVar.incomingData;
                    if (assignAdmissionParams2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                        assignAdmissionParams2 = null;
                    }
                    boolean z = assignAdmissionParams2.getFlowType() == HawkeyeAssignAdmissionActivity.b.MBP_LIST;
                    rr.a aVar3 = eVar.screenContent;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        aVar = aVar3;
                    }
                    eVar.T(z, aVar.b().c());
                }
            } else {
                if (!(failure instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                e.this.crashHelper.recordHandledException(failure.getException());
                rr.a aVar4 = e.this.screenContent;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    aVar = aVar4;
                }
                kr.c cVarC = aVar.d().c();
                c0 c0Var = e.this._bannerErrorsFlow;
                String text = cVarC.a().getText();
                String text2 = cVarC.b().getText();
                final e eVar2 = e.this;
                MABannerConfig mABannerConfig = new MABannerConfig(text, text2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.h
                    public final Object invoke(Object obj2) {
                        return e.j.b(eVar2, (MABannerAction) obj2);
                    }
                }), (Throwable) null, 8, (DefaultConstructorMarker) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
                this.L$1 = SpillingKt.nullOutSpilledVariable(cVarC);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionViewModel$trackState$1", f = "HawkeyeAssignAdmissionViewModel.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            zt.b bVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = e.this.hawkeyeHeadless;
                this.label = 1;
                obj = cVar.j(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) com.disney.wdpro.ma.support.core.result.ResultKt.getData(ct.a.a((ju.a) obj));
            String str = null;
            if (list != null) {
                e eVar = e.this;
                com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar = eVar.hawkeyeGetDevice;
                String str2 = eVar.vid;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vid");
                    str2 = null;
                }
                bVarA = aVar.a(str2, list);
            } else {
                bVarA = null;
            }
            e eVar2 = e.this;
            fy.a aVar2 = eVar2.analyticsHelper;
            boolean Z = true ^ eVar2.Z();
            String str3 = eVar2.vid;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vid");
            } else {
                str = str3;
            }
            aVar2.h(Z, str, bVarA);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public e(@NotNull com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar, @NotNull com.disney.wdpro.hawkeye.domain.guest_products.usecase.c cVar, @NotNull com.disney.wdpro.hawkeye.domain.guest_products.usecase.a aVar, @NotNull hr.b<rr.a> bVar, @NotNull com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g gVar, @NotNull oy.b bVar2, @NotNull fy.a aVar2, @NotNull uy.a aVar3, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar4, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(eVar, "getAllAssignableAdmissions");
        Intrinsics.checkNotNullParameter(cVar, "associateProduct");
        Intrinsics.checkNotNullParameter(aVar, "unassociateProduct");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(gVar, "viewItemFactory");
        Intrinsics.checkNotNullParameter(bVar2, "navigationHelper");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar3, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(aVar4, "hawkeyeGetDevice");
        Intrinsics.checkNotNullParameter(cVar2, "hawkeyeHeadless");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.getAllAssignableAdmissions = eVar;
        this.associateProduct = cVar;
        this.unassociateProduct = aVar;
        this.contentRepository = bVar;
        this.viewItemFactory = gVar;
        this.navigationHelper = bVar2;
        this.analyticsHelper = aVar2;
        this.deepLinkNavigator = aVar3;
        this.hawkeyeGetDevice = aVar4;
        this.hawkeyeHeadless = cVar2;
        this.crashHelper = oVar;
        this._viewContentLiveData = new r0<>();
        this._bannerErrorsFlow = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(boolean doFinish, kr.e completionMessage) {
        this._viewContentLiveData.setValue(new a.AssignmentCompleteState(completionMessage));
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(doFinish, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(rr.a content, boolean forceRefresh) {
        this.disclaimerDeeplink = content.c().a();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(forceRefresh, this, content, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MADiffUtilAdapterItem> V(rr.a content, List<HawkeyeAssignableGuestsInfo.Guest> temporalAdmissionsList, HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission) {
        List<MADiffUtilAdapterItem> listC = this.viewItemFactory.c(currentlyAssignedAdmission, new h(this));
        List<MADiffUtilAdapterItem> listB = this.viewItemFactory.b(temporalAdmissionsList, currentlyAssignedAdmission, new f(), new g(this));
        MADiffUtilAdapterItem mADiffUtilAdapterItemD = this.viewItemFactory.d(content);
        com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g gVar = this.viewItemFactory;
        boolean Z = Z();
        HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = this.incomingData;
        if (assignAdmissionParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("incomingData");
            assignAdmissionParams = null;
        }
        return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(listC, listB), mADiffUtilAdapterItemD), gVar.a(Z, temporalAdmissionsList, assignAdmissionParams.getFlowType(), content, new d(this), new C0081e(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Z() {
        return this.currentlyAssignedAdmission != null;
    }

    private final void b0(boolean forceRefresh) {
        r0<a> r0Var = this._viewContentLiveData;
        rr.a aVar = this.screenContent;
        rr.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        r0Var.setValue(new a.LoadingAdmissions(aVar.f()));
        rr.a aVar3 = this.screenContent;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            aVar2 = aVar3;
        }
        U(aVar2, forceRefresh);
    }

    static /* synthetic */ void c0(e eVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        eVar.b0(z);
    }

    private final void d0() {
        Result.Success content = this.contentRepository.getContent();
        if (!(content instanceof Result.Success)) {
            this._viewContentLiveData.setValue(a.C0080e.INSTANCE);
        } else {
            this.screenContent = (rr.a) content.getData();
            c0(this, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        TextWithAccessibility textWithAccessibilityB;
        this.analyticsHelper.i();
        String str = this.selectedAdmissionId;
        if (str != null) {
            if (this.currentlyAssignedAdmission != null) {
                rr.a aVar = this.screenContent;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar = null;
                }
                textWithAccessibilityB = aVar.i().c();
            } else {
                rr.a aVar2 = this.screenContent;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar2 = null;
                }
                textWithAccessibilityB = aVar2.a().b();
            }
            this._viewContentLiveData.setValue(new a.AssigningAdmission(textWithAccessibilityB));
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(str, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        this.analyticsHelper.e();
        uy.a aVar = this.deepLinkNavigator;
        rr.a aVar2 = this.screenContent;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar2 = null;
        }
        uy.a.b(aVar, aVar2.e().a(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0() {
        this.analyticsHelper.f();
        HawkeyeAssignableGuestsInfo.Guest guest = this.currentlyAssignedAdmission;
        if (guest != null) {
            r0<a> r0Var = this._viewContentLiveData;
            rr.a aVar = this.screenContent;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                aVar = null;
            }
            r0Var.setValue(new a.RemovingAdmission(aVar.j()));
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(guest, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        oy.b.a pairMbp;
        this.analyticsHelper.g();
        String str = this.productId;
        if (str != null) {
            if (!this.shouldSkipToCompletionPage) {
                this._viewContentLiveData.setValue(a.f.INSTANCE);
            }
            if (this.shouldSkipToCompletionPage) {
                String str2 = this.swid;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swid");
                    str2 = null;
                }
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = this.incomingData;
                if (assignAdmissionParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams = null;
                }
                String vid = assignAdmissionParams.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = this.incomingData;
                if (assignAdmissionParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams2 = null;
                }
                HawkeyeAssignableGuestsInfo assignableGuests = assignAdmissionParams2.getAssignableGuests();
                pairMbp = new oy.b.a.Confirmation(str2, vid, true, true, assignableGuests != null ? assignableGuests.b() : null, false, str, false, false);
            } else {
                String str3 = this.swid;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swid");
                    str3 = null;
                }
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams3 = this.incomingData;
                if (assignAdmissionParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams3 = null;
                }
                String vid2 = assignAdmissionParams3.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams4 = this.incomingData;
                if (assignAdmissionParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams4 = null;
                }
                String vid3 = assignAdmissionParams4.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams5 = this.incomingData;
                if (assignAdmissionParams5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams5 = null;
                }
                HawkeyeAssignableGuestsInfo assignableGuests2 = assignAdmissionParams5.getAssignableGuests();
                pairMbp = new oy.b.a.PairMbp(str3, str, vid2, vid3, assignableGuests2 != null ? assignableGuests2.b() : null, "MagicBandPlus", false, false, true);
            }
            this.navigationHelper.a(pairMbp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(boolean doFinish) {
        oy.b.a pairMbp;
        if (doFinish) {
            this._viewContentLiveData.setValue(a.f.INSTANCE);
            return;
        }
        String str = this.productId;
        if (str != null) {
            if (this.shouldSkipToCompletionPage) {
                String str2 = this.swid;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swid");
                    str2 = null;
                }
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = this.incomingData;
                if (assignAdmissionParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams = null;
                }
                String vid = assignAdmissionParams.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = this.incomingData;
                if (assignAdmissionParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams2 = null;
                }
                HawkeyeAssignableGuestsInfo assignableGuests = assignAdmissionParams2.getAssignableGuests();
                pairMbp = new oy.b.a.Confirmation(str2, vid, true, true, assignableGuests != null ? assignableGuests.b() : null, false, str, false, false);
            } else {
                String str3 = this.swid;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swid");
                    str3 = null;
                }
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams3 = this.incomingData;
                if (assignAdmissionParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams3 = null;
                }
                String vid2 = assignAdmissionParams3.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams4 = this.incomingData;
                if (assignAdmissionParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams4 = null;
                }
                String vid3 = assignAdmissionParams4.getVid();
                HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams5 = this.incomingData;
                if (assignAdmissionParams5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("incomingData");
                    assignAdmissionParams5 = null;
                }
                HawkeyeAssignableGuestsInfo assignableGuests2 = assignAdmissionParams5.getAssignableGuests();
                pairMbp = new oy.b.a.PairMbp(str3, str, vid2, vid3, assignableGuests2 != null ? assignableGuests2.b() : null, "MagicBandPlus", false, false, true);
            }
            this.navigationHelper.a(pairMbp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(null), 3, (Object) null);
    }

    @NotNull
    public final h0<MABannerConfig> W() {
        return this._bannerErrorsFlow;
    }

    @NotNull
    public final m0<a> X() {
        return this._viewContentLiveData;
    }

    public final void Y(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams params) {
        HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams;
        Object next;
        Intrinsics.checkNotNullParameter(params, "params");
        this.incomingData = params;
        if (params == null) {
            Intrinsics.throwUninitializedPropertyAccessException("incomingData");
            assignAdmissionParams = null;
        } else {
            assignAdmissionParams = params;
        }
        this.swid = assignAdmissionParams.getSwid();
        HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams2 = this.incomingData;
        if (assignAdmissionParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("incomingData");
            assignAdmissionParams2 = null;
        }
        this.productId = assignAdmissionParams2.getProductId();
        HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams3 = this.incomingData;
        if (assignAdmissionParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("incomingData");
            assignAdmissionParams3 = null;
        }
        HawkeyeAssignableGuestsInfo assignableGuests = assignAdmissionParams3.getAssignableGuests();
        List<HawkeyeAssignableGuestsInfo.Guest> listA = assignableGuests != null ? assignableGuests.a() : null;
        this.admissionsList = listA;
        if (listA != null) {
            Iterator<T> it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((HawkeyeAssignableGuestsInfo.Guest) next).g());
            HawkeyeAssignableGuestsInfo.Guest guest = (HawkeyeAssignableGuestsInfo.Guest) next;
            this.selectedAdmissionId = guest != null ? guest.d() : null;
        }
        this.vid = params.getVid();
        this.shouldSkipToCompletionPage = params.getShouldSkipToCompletionPage();
        d0();
    }

    public final void j0() {
        b0(true);
    }

    public final void onBackPressed() {
        this.analyticsHelper.d();
    }
}
