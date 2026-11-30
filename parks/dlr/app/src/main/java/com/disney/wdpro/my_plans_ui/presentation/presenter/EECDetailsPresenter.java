package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansNewRelicManager;
import com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView;
import com.disney.wdpro.my_plans_ui.util.UIItineraryItemUtils;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B]\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\u001bJ\u0015\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0019¢\u0006\u0004\b)\u0010\u001bJ\r\u0010*\u001a\u00020\u0019¢\u0006\u0004\b*\u0010\u001bJ\u0017\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00192\u0006\u0010,\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u0010,\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010FR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010FR\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010(R\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter;", "Lcom/disney/wdpro/my_plans_ui/presentation/view/EECDetailsView;", "V", "Lcom/disney/wdpro/profile_ui/mvp/BasePresenter;", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "newRelicManager", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "Lcom/squareup/otto/Bus;", "bus", "<init>", "(Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansAnalyticsManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;Lcom/squareup/otto/Bus;)V", "", "addGuestAvatarUrlsToItem", "()V", "", "", "fetchGuestAvatarUrls", "()Ljava/util/Map;", "unregister", "register", EADetailsManagerImpl.PLAN_ID, "getEECPlanFromCacheAndCheckInfoToDisplayDetail", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "uiEECItem", "checkInfoToDisplayDetail", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;)V", "trackAnalyticsCTAClick", "cancelReservation", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$PlanFromCacheEvent;", "event", "onGetEECPlanFromCache", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$PlanFromCacheEvent;)V", "Lcom/disney/wdpro/facilityui/manager/n$e;", "onGetFacilityById", "(Lcom/disney/wdpro/facilityui/manager/n$e;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$EnchantingExtrasEvent;", "onCancelReservation", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$EnchantingExtrasEvent;)V", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "getMyPlansConfiguration", "()Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "getMyPlansManager", "()Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "Lcom/disney/wdpro/facilityui/manager/n;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansAnalyticsManager;", "getAnalyticsManager", "()Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansAnalyticsManager;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "getUiEECItem", "()Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "setUiEECItem", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEECDetailsPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EECDetailsPresenter.kt\ncom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1193#2,2:158\n1267#2,4:160\n*S KotlinDebug\n*F\n+ 1 EECDetailsPresenter.kt\ncom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter\n*L\n99#1:158,2\n99#1:160,4\n*E\n"})
public final class EECDetailsPresenter<V extends EECDetailsView> extends BasePresenter<V> {

    @NotNull
    private final MyPlansAnalyticsManager analyticsManager;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final n facilityUIManager;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final MyPlansConfiguration myPlansConfiguration;

    @NotNull
    private final MyPlansManager myPlansManager;

    @NotNull
    private final MyPlansNewRelicManager newRelicManager;

    @NotNull
    private p0 scope;

    @NotNull
    private final x time;
    public UIEECItem uiEECItem;

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter$onGetFacilityById$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter$onGetFacilityById$1", f = "EECDetailsPresenter.kt", i = {0, 0, 0, 0, 0}, l = {137}, m = "invokeSuspend", n = {NewRelicUtils.AttributeName.ATTRIBUTE_PHONE_NUMBER_TYPE, "phoneNumber", "facility", "visibilityCTA", "visibilityPhoneNumber"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ n.e $event;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ EECDetailsPresenter<V> this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter$onGetFacilityById$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter$onGetFacilityById$1$1", f = "EECDetailsPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $phoneNumber;
            final /* synthetic */ int $visibilityCTA;
            final /* synthetic */ int $visibilityPhoneNumber;
            int label;
            final /* synthetic */ EECDetailsPresenter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00181(EECDetailsPresenter<V> eECDetailsPresenter, int i, int i2, String str, Continuation<? super C00181> continuation) {
                super(2, continuation);
                this.this$0 = eECDetailsPresenter;
                this.$visibilityCTA = i;
                this.$visibilityPhoneNumber = i2;
                this.$phoneNumber = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00181(this.this$0, this.$visibilityCTA, this.$visibilityPhoneNumber, this.$phoneNumber, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                EECDetailsView eECDetailsView = (EECDetailsView) ((BasePresenter) this.this$0).view;
                if (eECDetailsView != null) {
                    eECDetailsView.populateView(this.this$0.getUiEECItem());
                }
                EECDetailsView eECDetailsView2 = (EECDetailsView) ((BasePresenter) this.this$0).view;
                if (eECDetailsView2 != null) {
                    eECDetailsView2.displayCancelReservationView(this.$visibilityCTA);
                }
                EECDetailsView eECDetailsView3 = (EECDetailsView) ((BasePresenter) this.this$0).view;
                if (eECDetailsView3 != null) {
                    eECDetailsView3.displayPhoneNumber(this.$visibilityPhoneNumber, this.$phoneNumber);
                }
                EECDetailsView eECDetailsView4 = (EECDetailsView) ((BasePresenter) this.this$0).view;
                if (eECDetailsView4 != null) {
                    eECDetailsView4.displayCreditCardGuaranteed(this.this$0.getUiEECItem().isCreditCardGuaranteed());
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EECDetailsPresenter<V> eECDetailsPresenter, n.e eVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = eECDetailsPresenter;
            this.$event = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$event, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String cancelActivityReservationPhone;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.this$0.getUiEECItem().isReservationCancelable(this.this$0.getTime()) ? 0 : 8;
                int i3 = this.this$0.getUiEECItem().isReservationCancelable(this.this$0.getTime()) ? 8 : 0;
                Facility facility = (Facility) this.$event.getPayload();
                if (!this.$event.isSuccess() || facility == null || facility.getPhone() == null) {
                    cancelActivityReservationPhone = this.this$0.getMyPlansConfiguration().getCancelActivityReservationPhone();
                    Intrinsics.checkNotNullExpressionValue(cancelActivityReservationPhone, "getCancelActivityReservationPhone(...)");
                    str = NewRelicUtils.AttributeValue.PHONE_TYPE_LOCAL;
                } else {
                    cancelActivityReservationPhone = facility.getPhone();
                    Intrinsics.checkNotNullExpressionValue(cancelActivityReservationPhone, "getPhone(...)");
                    str = NewRelicUtils.AttributeValue.PHONE_TYPE_FACILITY;
                }
                String str2 = cancelActivityReservationPhone;
                String str3 = str;
                if (i2 == 8) {
                    ((EECDetailsPresenter) this.this$0).newRelicManager.recordReservationCancelPhoneNumberType(this.this$0.getUiEECItem(), str3);
                }
                this.this$0.addGuestAvatarUrlsToItem();
                l0 l0Var = ((EECDetailsPresenter) this.this$0).mainDispatcher;
                C00181 c00181 = new C00181(this.this$0, i2, i3, str2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(facility);
                this.I$0 = i2;
                this.I$1 = i3;
                this.label = 1;
                if (i.g(l0Var, c00181, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EECDetailsPresenter(@NotNull MyPlansConfiguration myPlansConfiguration, @NotNull MyPlansManager myPlansManager, @NotNull n nVar, @NotNull MyPlansAnalyticsManager myPlansAnalyticsManager, @NotNull x xVar, @NotNull MyPlansNewRelicManager myPlansNewRelicManager, @NotNull AvatarApiClient avatarApiClient, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2, @NotNull Bus bus) {
        super(bus);
        Intrinsics.checkNotNullParameter(myPlansConfiguration, "myPlansConfiguration");
        Intrinsics.checkNotNullParameter(myPlansManager, "myPlansManager");
        Intrinsics.checkNotNullParameter(nVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(myPlansAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansNewRelicManager, "newRelicManager");
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.myPlansConfiguration = myPlansConfiguration;
        this.myPlansManager = myPlansManager;
        this.facilityUIManager = nVar;
        this.analyticsManager = myPlansAnalyticsManager;
        this.time = xVar;
        this.newRelicManager = myPlansNewRelicManager;
        this.avatarApiClient = avatarApiClient;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.scope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addGuestAvatarUrlsToItem() {
        getUiEECItem().setGuestAvatarURLsById(fetchGuestAvatarUrls());
        if (getUiEECItem().getGuestAvatarURLsById().containsValue(null)) {
            this.avatarApiClient.loadAvatars();
            getUiEECItem().setGuestAvatarURLsById(fetchGuestAvatarUrls());
        }
    }

    private final Map<String, String> fetchGuestAvatarUrls() {
        List<Guest> guestList = getUiEECItem().getGuestList();
        Intrinsics.checkNotNullExpressionValue(guestList, "getGuestList(...)");
        List<Guest> list = guestList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Guest guest : list) {
            String avatarId = guest.getAvatarId();
            AvatarApiClient avatarApiClient = this.avatarApiClient;
            String avatarId2 = guest.getAvatarId();
            Intrinsics.checkNotNullExpressionValue(avatarId2, "getAvatarId(...)");
            Avatar avatarRetrieveAvatarByIdSync = avatarApiClient.retrieveAvatarByIdSync(avatarId2);
            Pair pair = TuplesKt.to(avatarId, avatarRetrieveAvatarByIdSync != null ? avatarRetrieveAvatarByIdSync.getImageAvatar() : null);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final void cancelReservation() {
        EECDetailsView eECDetailsView = (EECDetailsView) ((BasePresenter) this).view;
        if (eECDetailsView != null) {
            eECDetailsView.toggleCTAReservationCancel(true);
        }
        this.myPlansManager.cancelReservation(getUiEECItem().getConfirmationNumber());
        this.analyticsManager.trackActionConfirmButton(getUiEECItem());
    }

    public final void checkInfoToDisplayDetail(@NotNull UIEECItem uiEECItem) {
        Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
        setUiEECItem(uiEECItem);
        if (UIItineraryItemUtils.INSTANCE.isDetailScreenDisplayable(uiEECItem)) {
            this.facilityUIManager.j(uiEECItem.getFacilityId());
        } else {
            EECDetailsView eECDetailsView = (EECDetailsView) ((BasePresenter) this).view;
            if (eECDetailsView != null) {
                eECDetailsView.displayMissingInfoForDetailBanner();
            }
            this.newRelicManager.recordEECDetailScreenErrorDisplay(uiEECItem);
        }
        this.analyticsManager.trackStateEECReservation(uiEECItem);
    }

    @NotNull
    public final MyPlansAnalyticsManager getAnalyticsManager() {
        return this.analyticsManager;
    }

    public final void getEECPlanFromCacheAndCheckInfoToDisplayDetail(@NotNull String planId) {
        Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
        this.myPlansManager.getEECPlanFromCache(planId);
    }

    @NotNull
    public final n getFacilityUIManager() {
        return this.facilityUIManager;
    }

    @NotNull
    public final MyPlansConfiguration getMyPlansConfiguration() {
        return this.myPlansConfiguration;
    }

    @NotNull
    public final MyPlansManager getMyPlansManager() {
        return this.myPlansManager;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @NotNull
    public final UIEECItem getUiEECItem() {
        UIEECItem uIEECItem = this.uiEECItem;
        if (uIEECItem != null) {
            return uIEECItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiEECItem");
        return null;
    }

    @Subscribe
    public final void onCancelReservation(@NotNull MyPlansManager.EnchantingExtrasEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EECDetailsView eECDetailsView = (EECDetailsView) ((BasePresenter) this).view;
        if (eECDetailsView != null) {
            eECDetailsView.toggleCTAReservationCancel(false);
        }
        if (event.isSuccess()) {
            EECDetailsView eECDetailsView2 = (EECDetailsView) ((BasePresenter) this).view;
            if (eECDetailsView2 != null) {
                eECDetailsView2.finishActivity();
                return;
            }
            return;
        }
        EECDetailsView eECDetailsView3 = (EECDetailsView) ((BasePresenter) this).view;
        if (eECDetailsView3 != null) {
            eECDetailsView3.displayCancelReservationBanner();
        }
    }

    @Subscribe
    public final void onGetEECPlanFromCache(@NotNull MyPlansManager.PlanFromCacheEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess() && event.getPayload() != null) {
            UIEECItem uIEECItemTransform = new EECItemTransformer(UIEECItem.class).transform((NDREItem) event.getPayload(), 0);
            Intrinsics.checkNotNullExpressionValue(uIEECItemTransform, "transform(...)");
            checkInfoToDisplayDetail(uIEECItemTransform);
            return;
        }
        EECDetailsView eECDetailsView = (EECDetailsView) ((BasePresenter) this).view;
        if (eECDetailsView != null) {
            eECDetailsView.displayMissingInfoForDetailBanner();
        }
        MyPlansNewRelicManager myPlansNewRelicManager = this.newRelicManager;
        String planId = event.getPlanId();
        Intrinsics.checkNotNullExpressionValue(planId, "getPlanId(...)");
        myPlansNewRelicManager.recordEECPlanFromCatchNotFound(planId);
    }

    @Subscribe
    public final void onGetFacilityById(@NotNull n.e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        i.d(this.scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(this, event, null), 3, (Object) null);
    }

    public void register() {
        this.scope = q0.a(this.ioDispatcher.plus(b3.b((f2) null, 1, (Object) null)));
        super.register();
    }

    public final void setUiEECItem(@NotNull UIEECItem uIEECItem) {
        Intrinsics.checkNotNullParameter(uIEECItem, "<set-?>");
        this.uiEECItem = uIEECItem;
    }

    public final void trackAnalyticsCTAClick() {
        this.analyticsManager.trackActionCancelCTAButton(getUiEECItem());
    }

    public void unregister() {
        q0.f(this.scope, (CancellationException) null, 1, (Object) null);
        super.unregister();
    }
}
