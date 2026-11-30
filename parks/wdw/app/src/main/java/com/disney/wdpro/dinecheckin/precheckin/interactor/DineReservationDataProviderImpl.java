package com.disney.wdpro.dinecheckin.precheckin.interactor;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.y0;
import com.google.common.util.concurrent.i;
import gp.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010!0 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010\u001fJ\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0004\b.\u0010/J\u0018\u00101\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u000100H\u0096@¢\u0006\u0004\b1\u0010/J\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020!022\u0006\u0010&\u001a\u00020\u001cH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b5\u00104J!\u00106\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b6\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010=¨\u0006>"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProviderImpl;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityUIManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/itinerary/ItineraryApiClient;", "itineraryApiClient", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/LoadItineraryItemsInteractor;", "loadItineraryItemsInteractor", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/service/business/itinerary/ItineraryApiClient;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/domain/interactor/LoadItineraryItemsInteractor;)V", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "filterEligibleReservations", "()Lcom/google/common/base/t;", "Ljava/util/Date;", "startDateTime", "", "getExtendedReservationStartTimeInMillis", "(Ljava/util/Date;)J", "filterDiningItemsForToday", "", "facilityId", "getFilterDiningReservationWithFacilityId", "(Ljava/lang/String;)Lcom/google/common/base/t;", "Lcom/google/common/base/k;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getFunctionItineraryItemToDiningItem", "()Lcom/google/common/base/k;", "Lcom/disney/wdpro/service/business/itinerary/ItineraryApiRequest;", "request", "itineraryId", "getDiningItem", "(Lcom/disney/wdpro/service/business/itinerary/ItineraryApiRequest;Ljava/lang/String;)Lcom/disney/wdpro/service/model/dining/DiningItem;", "getFilterDiningReservationWithId", "Lgp/x;", "getFinderItem", "(Ljava/lang/String;)Lgp/x;", "Lcom/disney/wdpro/service/model/Profile;", "retrieveProfileInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "retrieveProfileAffiliations", "Ljava/util/concurrent/Future;", "retrieveReservationDiningItem", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "retrieveNextReservationForFacility", "getClosestDiningItem", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/service/business/itinerary/ItineraryApiClient;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/LoadItineraryItemsInteractor;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineReservationDataProviderImpl implements DineReservationDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final p facilityUIManager;

    @NotNull
    private final ItineraryApiClient itineraryApiClient;

    @NotNull
    private final LoadItineraryItemsInteractor loadItineraryItemsInteractor;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileAffiliations$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl", f = "DineReservationDataProviderImpl.kt", i = {0}, l = {81}, m = "retrieveProfileAffiliations", n = {"result"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DineReservationDataProviderImpl.this.retrieveProfileAffiliations(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileAffiliations$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileAffiliations$2", f = "DineReservationDataProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDineReservationDataProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineReservationDataProviderImpl.kt\ncom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProviderImpl$retrieveProfileAffiliations$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1563#2:247\n1634#2,3:248\n*S KotlinDebug\n*F\n+ 1 DineReservationDataProviderImpl.kt\ncom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProviderImpl$retrieveProfileAffiliations$2\n*L\n87#1:247\n87#1:248,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<List<String>> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<List<String>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$result = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineReservationDataProviderImpl.this.new AnonymousClass2(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            EnumSet enumSet;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (DineReservationDataProviderImpl.this.authenticationManager.isUserAuthenticated() && (enumSet = (EnumSet) DineReservationDataProviderImpl.this.profileManager.getAffiliationsAsync(com.disney.wdpro.fnb.commons.util.a.a(DineReservationDataProviderImpl.this.authenticationManager)).b()) != null) {
                Ref.ObjectRef<List<String>> objectRef = this.$result;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSet, 10));
                Iterator it = enumSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).name());
                }
                objectRef.element = arrayList;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl", f = "DineReservationDataProviderImpl.kt", i = {0}, l = {64}, m = "retrieveProfileInfo", n = {"result"}, s = {"L$0"}, v = 1)
    static final class C00321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00321(Continuation<? super C00321> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DineReservationDataProviderImpl.this.retrieveProfileInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl$retrieveProfileInfo$2", f = "DineReservationDataProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00332 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Profile> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00332(Ref.ObjectRef<Profile> objectRef, Continuation<? super C00332> continuation) {
            super(2, continuation);
            this.$result = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineReservationDataProviderImpl.this.new C00332(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Profile profile;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (DineReservationDataProviderImpl.this.authenticationManager.isUserAuthenticated() && (profile = DineReservationDataProviderImpl.this.profileManager.getProfile()) != null) {
                this.$result.element = profile;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DineReservationDataProviderImpl(@Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull DestinationCode destinationCode, @NotNull ItineraryApiClient itineraryApiClient, @NotNull x xVar, @NotNull LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        Intrinsics.checkNotNullParameter(pVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(itineraryApiClient, "itineraryApiClient");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(loadItineraryItemsInteractor, "loadItineraryItemsInteractor");
        this.facilityUIManager = pVar;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.destinationCode = destinationCode;
        this.itineraryApiClient = itineraryApiClient;
        this.time = xVar;
        this.loadItineraryItemsInteractor = loadItineraryItemsInteractor;
    }

    private final t<ItineraryItem> filterDiningItemsForToday() {
        return new t() { // from class: com.disney.wdpro.dinecheckin.precheckin.interactor.b
            public final boolean apply(Object obj) {
                return DineReservationDataProviderImpl.filterDiningItemsForToday$lambda$0(this.a, (ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterDiningItemsForToday$lambda$0(DineReservationDataProviderImpl dineReservationDataProviderImpl, ItineraryItem itineraryItem) {
        Date startDateTime;
        if (itineraryItem != null) {
            y.b(itineraryItem.getId());
        }
        return dineReservationDataProviderImpl.time.L((itineraryItem == null || (startDateTime = itineraryItem.getStartDateTime()) == null) ? 0L : startDateTime.getTime());
    }

    private final t<ItineraryItem> filterEligibleReservations() {
        return new t() { // from class: com.disney.wdpro.dinecheckin.precheckin.interactor.e
            public final boolean apply(Object obj) {
                return DineReservationDataProviderImpl.filterEligibleReservations$lambda$0(this.a, (ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterEligibleReservations$lambda$0(DineReservationDataProviderImpl dineReservationDataProviderImpl, ItineraryItem itineraryItem) {
        if (itineraryItem != null && itineraryItem.getStartDateTime() != null) {
            long time = dineReservationDataProviderImpl.time.w().getTime();
            Date startDateTime = itineraryItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            if (time <= dineReservationDataProviderImpl.getExtendedReservationStartTimeInMillis(startDateTime)) {
                return true;
            }
        }
        return false;
    }

    private final DiningItem getDiningItem(ItineraryApiRequest request, String itineraryId) {
        try {
            g0 g0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(request);
            if (g0VarRetrieveItineraryItems == null) {
                return null;
            }
            com.google.common.base.p pVarO = g0VarRetrieveItineraryItems.k(getFilterDiningReservationWithId(itineraryId)).y(getFunctionItineraryItemToDiningItem()).k(u.j()).o();
            if (pVarO.d()) {
                return (DiningItem) pVarO.c();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    private final long getExtendedReservationStartTimeInMillis(Date startDateTime) {
        Calendar calendarI = this.time.i();
        calendarI.setTime(startDateTime);
        calendarI.add(12, 60);
        return calendarI.getTimeInMillis();
    }

    private final t<ItineraryItem> getFilterDiningReservationWithFacilityId(final String facilityId) {
        return new t() { // from class: com.disney.wdpro.dinecheckin.precheckin.interactor.a
            public final boolean apply(Object obj) {
                return DineReservationDataProviderImpl.getFilterDiningReservationWithFacilityId$lambda$0(facilityId, (ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFilterDiningReservationWithFacilityId$lambda$0(String str, ItineraryItem itineraryItem) {
        if (itineraryItem == null || y.b(itineraryItem.getId())) {
            return false;
        }
        return Intrinsics.areEqual(((DiningItem) itineraryItem).getFacilityId(), str);
    }

    private final t<ItineraryItem> getFilterDiningReservationWithId(final String itineraryId) {
        return new t() { // from class: com.disney.wdpro.dinecheckin.precheckin.interactor.c
            public final boolean apply(Object obj) {
                return DineReservationDataProviderImpl.getFilterDiningReservationWithId$lambda$0(itineraryId, (ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFilterDiningReservationWithId$lambda$0(String str, ItineraryItem itineraryItem) {
        if (itineraryItem != null) {
            y.b(itineraryItem.getId());
        }
        return Intrinsics.areEqual(itineraryItem != null ? itineraryItem.getId() : null, str);
    }

    private final k<ItineraryItem, DiningItem> getFunctionItineraryItemToDiningItem() {
        return new k() { // from class: com.disney.wdpro.dinecheckin.precheckin.interactor.d
            public final Object apply(Object obj) {
                return DineReservationDataProviderImpl.getFunctionItineraryItemToDiningItem$lambda$0((ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiningItem getFunctionItineraryItemToDiningItem$lambda$0(ItineraryItem itineraryItem) {
        if (itineraryItem instanceof DiningItem) {
            return (DiningItem) itineraryItem;
        }
        return null;
    }

    @Nullable
    public final DiningItem getClosestDiningItem(@NotNull ItineraryApiRequest request, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        try {
            g0 g0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(request);
            Intrinsics.checkNotNullExpressionValue(g0VarRetrieveItineraryItems, "retrieveItineraryItems(...)");
            y0 y0VarU = g0VarRetrieveItineraryItems.y(getFunctionItineraryItemToDiningItem()).k(getFilterDiningReservationWithFacilityId(facilityId)).k(filterDiningItemsForToday()).k(filterEligibleReservations()).u();
            Intrinsics.checkNotNullExpressionValue(y0VarU, "toList(...)");
            if (y0VarU.isEmpty()) {
                return null;
            }
            return (DiningItem) y0VarU.get(0);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider
    @Nullable
    public gp.x getFinderItem(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        try {
            v vVar = (v) this.facilityUIManager.j(facilityId).get();
            if (vVar == null) {
                return null;
            }
            return vVar;
        } catch (Exception unused) {
            throw new IllegalStateException("Unable to retrieve finder item");
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider
    @NotNull
    public Future<DiningItem> retrieveNextReservationForFacility(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        String strA = com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager);
        s.u(strA, "Profile SWID is required.", new Object[0]);
        y0 y0VarY = y0.y(ItineraryType.DINING_ITINERARY_TYPE);
        Intrinsics.checkNotNullExpressionValue(y0VarY, "of(...)");
        ItineraryApiRequest itineraryApiRequestBuild = new ItineraryApiRequest.Builder(strA, this.destinationCode).withItineraryTypes(y0VarY).withGuestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE}).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).build();
        Intrinsics.checkNotNull(itineraryApiRequestBuild);
        com.google.common.util.concurrent.p pVarE = i.e(getClosestDiningItem(itineraryApiRequestBuild, facilityId));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider
    @Nullable
    public Object retrieveProfileAffiliations(@NotNull Continuation<? super List<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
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
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                l0 l0VarB = g1.b();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(objectRef2, null);
                anonymousClass1.L$0 = objectRef2;
                anonymousClass1.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused) {
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
            }
        }
        return objectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider
    @Nullable
    public Object retrieveProfileInfo(@NotNull Continuation<? super Profile> continuation) {
        C00321 c00321;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C00321) {
            c00321 = (C00321) continuation;
            int i = c00321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00321.label = i - Integer.MIN_VALUE;
            } else {
                c00321 = new C00321(continuation);
            }
        } else {
            c00321 = new C00321(continuation);
        }
        Object obj = c00321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                l0 l0VarB = g1.b();
                C00332 c00332 = new C00332(objectRef2, null);
                c00321.L$0 = objectRef2;
                c00321.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, c00332, c00321) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused) {
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c00321.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
            }
        }
        return objectRef.element;
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider
    @NotNull
    public Future<DiningItem> retrieveReservationDiningItem(@NotNull String itineraryId) {
        DiningItem diningItem;
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        LoadItineraryItemsInteractor loadItineraryItemsInteractor = this.loadItineraryItemsInteractor;
        ItineraryType itineraryType = ItineraryType.DINING_ITINERARY_TYPE;
        ItineraryItem planFromCache = loadItineraryItemsInteractor.getPlanFromCache(itineraryType, itineraryId);
        if (planFromCache instanceof DiningItem) {
            diningItem = (DiningItem) planFromCache;
        } else {
            String strA = com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager);
            s.u(strA, "Profile SWID is required.", new Object[0]);
            y0 y0VarY = y0.y(itineraryType);
            Intrinsics.checkNotNullExpressionValue(y0VarY, "of(...)");
            ItineraryApiRequest itineraryApiRequestBuild = new ItineraryApiRequest.Builder(strA, this.destinationCode).withItineraryTypes(y0VarY).withGuestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE}).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).build();
            Intrinsics.checkNotNull(itineraryApiRequestBuild);
            diningItem = getDiningItem(itineraryApiRequestBuild, itineraryId);
        }
        if (diningItem == null) {
            throw new IllegalStateException("Error in DineReservationOrchestrationManager#retrieveReservationDiningItem()");
        }
        com.google.common.util.concurrent.p pVarE = i.e(diningItem);
        Intrinsics.checkNotNull(pVarE);
        return pVarE;
    }
}
