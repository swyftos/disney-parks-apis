package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.eservices_ui.resort.business.DTRApiClient;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.UpdateItineraryItemTransaction;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.v;
import gp.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.w0;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 c2\u00020\u0001:\u0001cBi\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0092@¢\u0006\u0004\b\"\u0010#J,\u0010)\u001a\u00020(2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&H\u0092@¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0012¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0012¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u00020!H\u0012¢\u0006\u0004\b4\u00105J/\u0010<\u001a\u0014\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020;06092\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0012¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020\u001cH\u0012¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u001c2\b\u0010>\u001a\u0004\u0018\u00010\u001cH\u0012¢\u0006\u0004\bB\u0010CJ \u0010F\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010E\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0004\bF\u0010GJ\u001c\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$060 H\u0096@¢\u0006\u0004\bH\u0010IJ(\u0010J\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\bJ\u0010#J\u0019\u0010L\u001a\u00020(2\b\u0010K\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020(H\u0016¢\u0006\u0004\bN\u0010OJ\u001e\u0010P\u001a\b\u0012\u0004\u0012\u00020?0 2\u0006\u0010>\u001a\u00020\u001cH\u0096@¢\u0006\u0004\bP\u0010QJ0\u0010U\u001a\b\u0012\u0004\u0012\u00020T0 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010R\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020:H\u0096@¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010[R\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\\R\u0014\u0010\u000f\u001a\u00020\u000e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010]R\u0014\u0010\u0011\u001a\u00020\u00108\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010^R\u0014\u0010\u0013\u001a\u00020\u00128\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010_R\u0014\u0010\u0015\u001a\u00020\u00148\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010`R\u0014\u0010\u0017\u001a\u00020\u00168\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010aR\u0014\u0010\u0019\u001a\u00020\u00188\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManagerImpl;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "reservationRetriever", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClient;", "dtrApiClient", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/UpdateItineraryItemInteractor;", "updateItineraryItemInteractor", "Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;", "resortCacheUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executor", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Loo/m;Lcom/disney/wdpro/facilityui/manager/m;Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/itinerary_cache/domain/interactor/UpdateItineraryItemInteractor;Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "", "reservationNumber", "", "readStaticData", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getReservationInfo", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "resortReservationModelBuilder", "", "determineShowDTRHub", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldValidateReservationList", "(Z)Z", "determineShowViewAll", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;Z)V", "getResortReservationModel", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getResortReservationModelBuilder", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "resortModel", "shouldCallDTRService", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Z", "", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "accommodations", "", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "getPartyWithAvatars", "(Ljava/util/List;)Ljava/util/Map;", "avatarId", "Lcom/disney/wdpro/facility/model/Avatar;", "getGuestAvatar", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Avatar;", "getAvatarId", "(Ljava/lang/String;)Ljava/lang/String;", "Lgp/x;", "finderItem", "fetchReservationForFacility", "(Lgp/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAllReservations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchReservationDetails", "reservationModel", "updateOlciEligibilityItinerary", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "invalidateCache", "()V", "getAvatarById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldFetchOlciEligibility", "facilityId", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "fetchDTRDetails", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "Loo/m;", "Lcom/disney/wdpro/facilityui/manager/m;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/UpdateItineraryItemInteractor;", "Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortUIManagerImpl implements ResortUIManager {

    @NotNull
    private static final String DEFAULT_TYPE_AVATAR = "15655408";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String ENTITY_TYPE_AVATAR = ";entityType=Avatar";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final DTRApiClient dtrApiClient;

    @NotNull
    private final Executor executor;

    @NotNull
    private final m facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    @NotNull
    private final ResortCacheUtils resortCacheUtils;

    @NotNull
    private final ResortConfigurationChecker resortConfigurationChecker;

    @NotNull
    private final UpdateItineraryItemInteractor updateItineraryItemInteractor;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$determineShowDTRHub$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl", f = "ResortUIManagerImpl.kt", i = {0, 0, 0, 0, 0, 0}, l = {160}, m = "determineShowDTRHub", n = {"reservationNumber", "resortItem", "resortReservationModelBuilder", "resortModel", "shouldFetchOlciEligibility", "facilityId"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortUIManagerImpl.this.determineShowDTRHub(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchAllReservations$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "", "Lcom/disney/wdpro/service/model/resort/ResortItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchAllReservations$2", f = "ResortUIManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends List<? extends ResortItem>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortUIManagerImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(ResortUIManagerImpl.this.reservationRetriever.getReservationList());
            } catch (Exception e) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends List<? extends ResortItem>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchDTRDetails$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchDTRDetails$2", f = "ResortUIManagerImpl.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02422 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DTRDetails>>, Object> {
        final /* synthetic */ int $facilityId;
        final /* synthetic */ String $reservationNumber;
        final /* synthetic */ boolean $shouldFetchOlciEligibility;
        int label;
        final /* synthetic */ ResortUIManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02422(String str, ResortUIManagerImpl resortUIManagerImpl, boolean z, int i, Continuation<? super C02422> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.this$0 = resortUIManagerImpl;
            this.$shouldFetchOlciEligibility = z;
            this.$facilityId = i;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02422(this.$reservationNumber, this.this$0, this.$shouldFetchOlciEligibility, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.$reservationNumber;
                    if (str == null || str.length() == 0) {
                        return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
                    }
                    DTRApiClient dTRApiClient = this.this$0.dtrApiClient;
                    String str2 = this.$reservationNumber;
                    String jwt = this.this$0.profileUserInfoManager.getJwt();
                    if (jwt == null) {
                        jwt = "";
                    }
                    w0<DTRDetails> w0VarFetchDTRDetails = dTRApiClient.fetchDTRDetails(str2, jwt, this.$shouldFetchOlciEligibility, this.$facilityId);
                    this.label = 1;
                    obj = w0VarFetchDTRDetails.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(obj);
            } catch (Exception e) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DTRDetails>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchReservationDetails$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchReservationDetails$2", f = "ResortUIManagerImpl.kt", i = {0, 0}, l = {141, 145}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-run-ResortUIManagerImpl$fetchReservationDetails$2$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C02432 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>>, Object> {
        final /* synthetic */ boolean $readStaticData;
        final /* synthetic */ String $reservationNumber;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ ResortUIManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02432(String str, ResortUIManagerImpl resortUIManagerImpl, boolean z, Continuation<? super C02432> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.this$0 = resortUIManagerImpl;
            this.$readStaticData = z;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02432(this.$reservationNumber, this.this$0, this.$readStaticData, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r6 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
        
            if (r6 == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$reservationNumber;
                if (str == null || str.length() == 0) {
                    DisneyResortItem earliestNonCheckoutReservation = this.this$0.reservationRetriever.getEarliestNonCheckoutReservation(2);
                    if (earliestNonCheckoutReservation != null) {
                        ResortUIManagerImpl resortUIManagerImpl = this.this$0;
                        boolean z = this.$readStaticData;
                        String reservationNumber = earliestNonCheckoutReservation.getReservationNumber();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(earliestNonCheckoutReservation);
                        this.I$0 = 0;
                        this.label = 1;
                        obj = resortUIManagerImpl.getReservationInfo(reservationNumber, z, this);
                    }
                } else {
                    ResortUIManagerImpl resortUIManagerImpl2 = this.this$0;
                    String str2 = this.$reservationNumber;
                    boolean z2 = this.$readStaticData;
                    this.label = 2;
                    obj = resortUIManagerImpl2.getReservationInfo(str2, z2, this);
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.eservices_ui.commons.utils.Result result = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
            if (result != null) {
                return result;
            }
            return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchReservationForFacility$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$fetchReservationForFacility$2", f = "ResortUIManagerImpl.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02442 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>>, Object> {
        final /* synthetic */ x $finderItem;
        int label;
        final /* synthetic */ ResortUIManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02442(x xVar, ResortUIManagerImpl resortUIManagerImpl, Continuation<? super C02442> continuation) {
            super(1, continuation);
            this.$finderItem = xVar;
            this.this$0 = resortUIManagerImpl;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02442(this.$finderItem, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    x xVar = this.$finderItem;
                    if (xVar == null || xVar.getId() == null) {
                        return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(new IllegalArgumentException("FinderItem and facility id cannot be null"));
                    }
                    w0 w0VarFetchResortItemByFacilityId = this.this$0.reservationRetriever.fetchResortItemByFacilityId(this.$finderItem.getId());
                    this.label = 1;
                    obj = w0VarFetchResortItemByFacilityId.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(this.this$0.getResortReservationModel(disneyResortItem != null ? disneyResortItem.getResortItem() : null));
            } catch (IOException e) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
            } catch (NullPointerException e2) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e2);
            }
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$getAvatarById$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/facility/model/Avatar;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$getAvatarById$2", f = "ResortUIManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02452 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Avatar>>, Object> {
        final /* synthetic */ String $avatarId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02452(String str, Continuation<? super C02452> continuation) {
            super(1, continuation);
            this.$avatarId = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortUIManagerImpl.this.new C02452(this.$avatarId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Avatar guestAvatar = ResortUIManagerImpl.this.getGuestAvatar(this.$avatarId);
            return guestAvatar != null ? new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(guestAvatar) : new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(new Exception("Avatar info is null or empty"));
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Avatar>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl$getReservationInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortUIManagerImpl", f = "ResortUIManagerImpl.kt", i = {0, 0, 1, 1, 2, 2, 2, 2}, l = {95, 98, 108}, m = "getReservationInfo", n = {"reservationNumber", "readStaticData", "reservationNumber", "readStaticData", "reservationNumber", "resortItem", "resortReservationModelBuilder", "readStaticData"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0"}, v = 1)
    static final class C02461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02461(Continuation<? super C02461> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortUIManagerImpl.this.getReservationInfo(null, false, this);
        }
    }

    @Inject
    public ResortUIManagerImpl(@NotNull ReservationRetriever reservationRetriever, @NotNull m mVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar2, @NotNull AvatarApiClient avatarApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull DTRApiClient dTRApiClient, @NotNull AccessManager accessManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull UpdateItineraryItemInteractor updateItineraryItemInteractor, @NotNull ResortCacheUtils resortCacheUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar2, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(dTRApiClient, "dtrApiClient");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(updateItineraryItemInteractor, "updateItineraryItemInteractor");
        Intrinsics.checkNotNullParameter(resortCacheUtils, "resortCacheUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.reservationRetriever = reservationRetriever;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
        this.avatarApiClient = avatarApiClient;
        this.profileUserInfoManager = profileUserInfoManager;
        this.dtrApiClient = dTRApiClient;
        this.accessManager = accessManager;
        this.dateTimeUtils = dateTimeUtils;
        this.resortConfigurationChecker = resortConfigurationChecker;
        this.updateItineraryItemInteractor = updateItineraryItemInteractor;
        this.resortCacheUtils = resortCacheUtils;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object determineShowDTRHub(String str, ResortItem resortItem, ResortReservationModel.Builder builder, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ResortReservationModel resortReservationModel;
        ResortReservationModel.Builder builder2;
        OlciEligibility olciEligibility;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ResortReservationModel resortReservationModelBuild = builder.build();
            if (shouldCallDTRService(resortReservationModelBuild)) {
                boolean z = !StringsKt.equals((resortItem == null || (olciEligibility = resortItem.getOlciEligibility()) == null) ? null : olciEligibility.getStatus(), ResortCacheUtils.OLCI_COMPLETED_STATUS, true);
                String facilityId = FacilityUtilsKt.getFacilityId(resortItem != null ? resortItem.getFacilityId() : null);
                int i3 = facilityId != null ? Integer.parseInt(facilityId) : 0;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(resortItem);
                anonymousClass1.L$2 = builder;
                anonymousClass1.L$3 = resortReservationModelBuild;
                anonymousClass1.I$0 = z ? 1 : 0;
                anonymousClass1.I$1 = i3;
                anonymousClass1.label = 1;
                Object objFetchDTRDetails = fetchDTRDetails(str, z, i3, anonymousClass1);
                if (objFetchDTRDetails == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objFetchDTRDetails;
                resortReservationModel = resortReservationModelBuild;
                builder2 = builder;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        resortReservationModel = (ResortReservationModel) anonymousClass1.L$3;
        builder2 = (ResortReservationModel.Builder) anonymousClass1.L$2;
        ResultKt.throwOnFailure(obj);
        com.disney.wdpro.eservices_ui.commons.utils.Result.Success success = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
        DTRDetails dTRDetails = success instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success ? (DTRDetails) success.getData() : new DTRDetails(true, null, null, null, null, null, 62, null);
        boolean z2 = resortReservationModel.getIsAdult() || (!resortReservationModel.getIsAdult() && dTRDetails.isWelcomeMomentActive()) == true;
        if (dTRDetails.getShowDTRHub() && z2) {
            builder2.withDTRDetails(dTRDetails);
        }
        return Unit.INSTANCE;
    }

    private void determineShowViewAll(ResortReservationModel.Builder resortReservationModelBuilder, boolean readStaticData) {
        if (resortReservationModelBuilder.build().getIsAdult() && shouldValidateReservationList(readStaticData)) {
            resortReservationModelBuilder.withViewAll();
        }
    }

    static /* synthetic */ Object fetchAllReservations$suspendImpl(ResortUIManagerImpl resortUIManagerImpl, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends List<? extends ResortItem>>> continuation) {
        return resortUIManagerImpl.executor.launchInNetWorkThread(resortUIManagerImpl.new AnonymousClass2(null), continuation);
    }

    static /* synthetic */ Object fetchDTRDetails$suspendImpl(ResortUIManagerImpl resortUIManagerImpl, String str, boolean z, int i, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DTRDetails>> continuation) {
        return resortUIManagerImpl.executor.launchInNetWorkThread(new C02422(str, resortUIManagerImpl, z, i, null), continuation);
    }

    static /* synthetic */ Object fetchReservationDetails$suspendImpl(ResortUIManagerImpl resortUIManagerImpl, String str, boolean z, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
        return resortUIManagerImpl.executor.launchInNetWorkThread(new C02432(str, resortUIManagerImpl, z, null), continuation);
    }

    static /* synthetic */ Object fetchReservationForFacility$suspendImpl(ResortUIManagerImpl resortUIManagerImpl, x xVar, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
        return resortUIManagerImpl.executor.launchInNetWorkThread(new C02442(xVar, resortUIManagerImpl, null), continuation);
    }

    static /* synthetic */ Object getAvatarById$suspendImpl(ResortUIManagerImpl resortUIManagerImpl, String str, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Avatar>> continuation) {
        return resortUIManagerImpl.executor.launchInNetWorkThread(resortUIManagerImpl.new C02452(str, null), continuation);
    }

    private String getAvatarId(String avatarId) {
        if (avatarId == null || StringsKt.contains$default(avatarId, "err-", false, 2, (Object) null)) {
            return "15655408;entityType=Avatar";
        }
        if (StringsKt.contains$default(avatarId, ";", false, 2, (Object) null)) {
            return avatarId;
        }
        return avatarId + ENTITY_TYPE_AVATAR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Avatar getGuestAvatar(String avatarId) {
        Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClient.retrieveAvatarByIdSync(getAvatarId(avatarId));
        if (avatarRetrieveAvatarByIdSync != null) {
            return avatarRetrieveAvatarByIdSync;
        }
        AvatarApiClient avatarApiClient = this.avatarApiClient;
        avatarApiClient.loadAvatars();
        return avatarApiClient.retrieveAvatarByIdSync(getAvatarId(avatarId));
    }

    private Map<Integer, List<TravelPartyMember>> getPartyWithAvatars(List<? extends Accommodation> accommodations) {
        HashMap map = new HashMap();
        int size = accommodations.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = new ArrayList();
            for (Guest guest : accommodations.get(i).getGuests()) {
                try {
                    String avatarId = guest.getAvatarId();
                    Intrinsics.checkNotNullExpressionValue(avatarId, "getAvatarId(...)");
                    Avatar guestAvatar = getGuestAvatar(avatarId);
                    Intrinsics.checkNotNull(guest);
                    ProfileUserInfoManager profileUserInfoManager = this.profileUserInfoManager;
                    String xid = guest.getXid();
                    Intrinsics.checkNotNullExpressionValue(xid, "getXid(...)");
                    arrayList.add(new TravelPartyMember(guest, guestAvatar, profileUserInfoManager.isCurrentUser(xid)));
                } catch (Exception unused) {
                }
            }
            Collections.sort(arrayList, new GuestListComparator());
            map.put(Integer.valueOf(i), arrayList);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:14:0x003a, B:45:0x00d8, B:19:0x004d, B:35:0x0090, B:37:0x0094, B:39:0x009a, B:41:0x00a7, B:22:0x0057, B:29:0x0074, B:31:0x0078, B:26:0x0060, B:32:0x007d), top: B:50:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:14:0x003a, B:45:0x00d8, B:19:0x004d, B:35:0x0090, B:37:0x0094, B:39:0x009a, B:41:0x00a7, B:22:0x0057, B:29:0x0074, B:31:0x0078, B:26:0x0060, B:32:0x007d), top: B:50:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object getReservationInfo(String str, boolean z, Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
        C02461 c02461;
        DisneyResortItem disneyResortItem;
        boolean z2;
        ResortReservationModel.Builder builder;
        DisneyResortItem disneyResortItem2;
        if (continuation instanceof C02461) {
            c02461 = (C02461) continuation;
            int i = c02461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02461.label = i - Integer.MIN_VALUE;
            } else {
                c02461 = new C02461(continuation);
            }
        } else {
            c02461 = new C02461(continuation);
        }
        Object objAwait = c02461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02461.label;
        ResortItem resortItem = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if (z) {
                    w0 w0VarFetchResortItemFromStaticItineraryAsync = this.reservationRetriever.fetchResortItemFromStaticItineraryAsync(str);
                    c02461.L$0 = str;
                    c02461.Z$0 = z;
                    c02461.label = 2;
                    objAwait = w0VarFetchResortItemFromStaticItineraryAsync.await(c02461);
                    if (objAwait != coroutine_suspended) {
                        disneyResortItem2 = (DisneyResortItem) objAwait;
                        if (disneyResortItem2 != null) {
                            resortItem = disneyResortItem2.getResortItem();
                        }
                    }
                } else {
                    w0 w0VarFetchResortItemFromItineraryAsync$default = ReservationRetriever.fetchResortItemFromItineraryAsync$default(this.reservationRetriever, str, 0, 2, (Object) null);
                    c02461.L$0 = str;
                    c02461.Z$0 = z;
                    c02461.label = 1;
                    objAwait = w0VarFetchResortItemFromItineraryAsync$default.await(c02461);
                    if (objAwait != coroutine_suspended) {
                        disneyResortItem = (DisneyResortItem) objAwait;
                        if (disneyResortItem != null) {
                            resortItem = disneyResortItem.getResortItem();
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                z = c02461.Z$0;
                str = (String) c02461.L$0;
                ResultKt.throwOnFailure(objAwait);
                disneyResortItem = (DisneyResortItem) objAwait;
                if (disneyResortItem != null) {
                    resortItem = disneyResortItem.getResortItem();
                }
            } else if (i2 == 2) {
                z = c02461.Z$0;
                str = (String) c02461.L$0;
                ResultKt.throwOnFailure(objAwait);
                disneyResortItem2 = (DisneyResortItem) objAwait;
                if (disneyResortItem2 != null) {
                    resortItem = disneyResortItem2.getResortItem();
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = c02461.Z$0;
                builder = (ResortReservationModel.Builder) c02461.L$2;
                ResultKt.throwOnFailure(objAwait);
            }
            determineShowViewAll(builder, z2);
            return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(builder.build());
            if (resortItem == null) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
            }
            ResortReservationModel.Builder resortReservationModelBuilder = getResortReservationModelBuilder(resortItem);
            resortReservationModelBuilder.withDTRToggleON(this.resortConfigurationChecker.isDTREnabled());
            resortReservationModelBuilder.withCheckOutToggleON(this.accessManager.isCheckOutEnabled(resortItem));
            c02461.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02461.L$1 = SpillingKt.nullOutSpilledVariable(resortItem);
            c02461.L$2 = resortReservationModelBuilder;
            c02461.Z$0 = z;
            c02461.label = 3;
            if (determineShowDTRHub(str, resortItem, resortReservationModelBuilder, c02461) != coroutine_suspended) {
                z2 = z;
                builder = resortReservationModelBuilder;
                determineShowViewAll(builder, z2);
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(builder.build());
            }
            return coroutine_suspended;
        } catch (Exception e) {
            return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ResortReservationModel getResortReservationModel(ResortItem resortItem) {
        return getResortReservationModelBuilder(resortItem).build();
    }

    private ResortReservationModel.Builder getResortReservationModelBuilder(ResortItem resortItem) {
        String facilityId;
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            throw new NullPointerException("We cannot find the facility associated with the facility ID");
        }
        Facility facilityFindWithId = this.facilityRepository.findWithId(facilityId);
        List<FacilityFacet> facets = !ListUtils.isEmpty(facilityFindWithId.getFacets()) ? facilityFindWithId.getFacets() : this.facilityRepository.k(facilityId);
        Address address = facilityFindWithId.getAddress() != null ? facilityFindWithId.getAddress() : this.facilityRepository.o(facilityId);
        v vVar = new v(facilityFindWithId, facets, this.facilityTypeContainer.d(facilityFindWithId));
        List<? extends Accommodation> accommodations = resortItem.getAccommodations();
        Intrinsics.checkNotNullExpressionValue(accommodations, "getAccommodations(...)");
        ResortReservationModel.Builder builderWithResortAddress = new ResortReservationModel.Builder(resortItem, getPartyWithAvatars(accommodations), this.profileUserInfoManager.isLoggedInUserAdult()).withFinderItem(vVar).withResortAddress(address);
        ArrayList arrayList = new ArrayList();
        arrayList.add(vVar);
        builderWithResortAddress.withBuildingLocations(arrayList);
        return builderWithResortAddress;
    }

    private boolean shouldCallDTRService(ResortReservationModel resortModel) {
        if (!resortModel.isResortIsDisneyOwned()) {
            return false;
        }
        AccessManager accessManager = this.accessManager;
        ResortItem reservation = resortModel.getReservation();
        if (!accessManager.isCurrentGuestPartOfReservation(reservation != null ? reservation.getAccommodations() : null) && !this.accessManager.isGuestManaged(resortModel.getReservation())) {
            return false;
        }
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        ResortItem reservation2 = resortModel.getReservation();
        return dateTimeUtils.daysUntil(reservation2 != null ? reservation2.getStartDateTime() : null) >= 0 && this.resortConfigurationChecker.isDTREnabled();
    }

    private boolean shouldValidateReservationList(boolean readStaticData) {
        return readStaticData || this.reservationRetriever.getReservationListInternal(2).size() >= 2;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    @Nullable
    public Object fetchAllReservations(@NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends List<? extends ResortItem>>> continuation) {
        return fetchAllReservations$suspendImpl(this, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    @Nullable
    public Object fetchDTRDetails(@Nullable String str, boolean z, int i, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DTRDetails>> continuation) {
        return fetchDTRDetails$suspendImpl(this, str, z, i, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    @Nullable
    public Object fetchReservationDetails(@Nullable String str, boolean z, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
        return fetchReservationDetails$suspendImpl(this, str, z, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    @Nullable
    public Object fetchReservationForFacility(@Nullable x xVar, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation) {
        return fetchReservationForFacility$suspendImpl(this, xVar, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    @Nullable
    public Object getAvatarById(@NotNull String str, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Avatar>> continuation) {
        return getAvatarById$suspendImpl(this, str, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    public void invalidateCache() {
        this.reservationRetriever.invalidateCache();
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager
    public void updateOlciEligibilityItinerary(@Nullable ResortReservationModel reservationModel) {
        if (reservationModel != null) {
            try {
                if (reservationModel.isDTREnable()) {
                    ResortItem reservation = reservationModel.getReservation();
                    if (Intrinsics.areEqual(reservation != null ? Boolean.valueOf(reservation.isOlciFlowCompleted(reservation.getOlciEligibility())) : null, Boolean.FALSE)) {
                        DTRDetails dtrDetails = reservationModel.getDtrDetails();
                        if ((dtrDetails != null ? dtrDetails.getOlciEligibilityStatus() : null) != null) {
                            DTRDetails dtrDetails2 = reservationModel.getDtrDetails();
                            String olciEligibilityStatus = dtrDetails2 != null ? dtrDetails2.getOlciEligibilityStatus() : null;
                            OlciEligibility olciEligibility = reservation.getOlciEligibility();
                            if (StringsKt.equals(olciEligibilityStatus, olciEligibility != null ? olciEligibility.getStatus() : null, true)) {
                                return;
                            }
                            ResortCacheUtils resortCacheUtils = this.resortCacheUtils;
                            if (olciEligibilityStatus == null) {
                                olciEligibilityStatus = "";
                            }
                            this.updateItineraryItemInteractor.execute(new UpdateItineraryItemTransaction.Builder(reservation, resortCacheUtils.updateOlciEligibilityStatus(reservation, olciEligibilityStatus)).build());
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
