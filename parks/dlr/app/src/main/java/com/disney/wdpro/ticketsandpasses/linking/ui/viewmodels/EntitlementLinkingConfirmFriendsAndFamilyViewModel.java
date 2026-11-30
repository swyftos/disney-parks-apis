package com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import y70.e;
import y70.f;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0!8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/viewmodels/EntitlementLinkingConfirmFriendsAndFamilyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "kLinkManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;", "linkingHelper", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "linkResourceManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;", "guestData", "Lkotlinx/coroutines/f2;", "linkEntitlement", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;)Lkotlinx/coroutines/f2;", "", "onConfirmClick", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;)V", "", "totalFriends", "onFriendsLoaded", "(ILcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "successLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "getSuccessLiveData", "()Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "errorLiveData", "getErrorLiveData", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class EntitlementLinkingConfirmFriendsAndFamilyViewModel extends r1 {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final b<FailureReason> errorLiveData;

    @NotNull
    private final KLinkManager kLinkManager;

    @NotNull
    private final LinkResourceManager linkResourceManager;

    @NotNull
    private final LinkingHelper linkingHelper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final b<LinkEntitlementDataEvent> successLiveData;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel$linkEntitlement$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER})
    @DebugMetadata(c = "com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel$linkEntitlement$1", f = "EntitlementLinkingConfirmFriendsAndFamilyViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LinkingEntitlement $entitlement;
        final /* synthetic */ GuestData $guestData;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel$linkEntitlement$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER})
        @DebugMetadata(c = "com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel$linkEntitlement$1$1", f = "EntitlementLinkingConfirmFriendsAndFamilyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ LinkingEntitlement $entitlement;
            final /* synthetic */ GuestData $guestData;
            int label;
            final /* synthetic */ EntitlementLinkingConfirmFriendsAndFamilyViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00001(EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel, LinkingEntitlement linkingEntitlement, GuestData guestData, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.this$0 = entitlementLinkingConfirmFriendsAndFamilyViewModel;
                this.$entitlement = linkingEntitlement;
                this.$guestData = guestData;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00001(this.this$0, this.$entitlement, this.$guestData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                LinkEntitlementDataEvent linkEntitlementDataEventLinkEntitlement = this.this$0.kLinkManager.linkEntitlement(this.$entitlement, this.$guestData);
                if (linkEntitlementDataEventLinkEntitlement.isSuccess()) {
                    t<f> tVar = new t<f>() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel$linkEntitlement$1$1$response$1
                    };
                    tVar.setResult(new f(true, (String) null, 2, (DefaultConstructorMarker) null));
                    e reservationLinkingListener = this.this$0.linkingHelper.getReservationLinkingListener();
                    if (reservationLinkingListener != null) {
                        reservationLinkingListener.a(tVar);
                    }
                    this.this$0.getSuccessLiveData().postValue(linkEntitlementDataEventLinkEntitlement);
                } else {
                    this.this$0.getErrorLiveData().postValue(linkEntitlementDataEventLinkEntitlement.getFailureReason());
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LinkingEntitlement linkingEntitlement, GuestData guestData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entitlement = linkingEntitlement;
            this.$guestData = guestData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EntitlementLinkingConfirmFriendsAndFamilyViewModel.this.new AnonymousClass1(this.$entitlement, this.$guestData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                C00001 c00001 = new C00001(EntitlementLinkingConfirmFriendsAndFamilyViewModel.this, this.$entitlement, this.$guestData, null);
                this.label = 1;
                if (i.g(l0VarB, c00001, this) == coroutine_suspended) {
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

    @Inject
    public EntitlementLinkingConfirmFriendsAndFamilyViewModel(@NotNull KLinkManager kLinkManager, @NotNull k kVar, @NotNull LinkingHelper linkingHelper, @NotNull LinkResourceManager linkResourceManager, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(kLinkManager, "kLinkManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(linkingHelper, "linkingHelper");
        Intrinsics.checkNotNullParameter(linkResourceManager, "linkResourceManager");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.kLinkManager = kLinkManager;
        this.analyticsHelper = kVar;
        this.linkingHelper = linkingHelper;
        this.linkResourceManager = linkResourceManager;
        this.parkAppConfiguration = nVar;
        this.successLiveData = new b<>();
        this.errorLiveData = new b<>();
    }

    @NotNull
    public final b<FailureReason> getErrorLiveData() {
        return this.errorLiveData;
    }

    @NotNull
    public final b<LinkEntitlementDataEvent> getSuccessLiveData() {
        return this.successLiveData;
    }

    @NotNull
    public final f2 linkEntitlement(@NotNull LinkingEntitlement entitlement, @NotNull GuestData guestData) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(entitlement, guestData, null), 3, (Object) null);
    }

    public final void onConfirmClick(@NotNull LinkingEntitlement entitlement, @NotNull GuestData guestData) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        linkEntitlement(entitlement, guestData);
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "TktsandPass");
        this.analyticsHelper.b("Confirm", mapR);
    }

    public final void onFriendsLoaded(int totalFriends, @NotNull LinkingEntitlement entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("fnf.total", String.valueOf(totalFriends));
        mapR.put("&&products", EntitlementLinkingAnalyticsUtils.getAnalyticsProductString(entitlement, this.parkAppConfiguration));
        this.analyticsHelper.d("tools/ticketsandpasses/link/assigntkt", KEntitlementLinkingConfirmFriendsAndFamilyFragment.class.getSimpleName(), mapR);
    }
}
