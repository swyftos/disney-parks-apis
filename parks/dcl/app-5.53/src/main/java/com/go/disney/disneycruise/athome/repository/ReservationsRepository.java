package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResAsset;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListLabels;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ReservationsRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007J\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u0012J\"\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0007J\u001c\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001bJ\u001c\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u001bJ\u0016\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "", "reservationsLocalDataSource", "Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;", "apiRepo", "Lcom/go/disney/disneycruise/athome/manager/APIRepo;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;Lcom/go/disney/disneycruise/athome/manager/APIRepo;)V", "getReservationsData", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "getReservation", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", AnalyticsConstants.EVENT_ID, "", "getSelectedReservation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSelectedReservation", "", "setNoSelectedReservations", "getProfilesByIds", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "ids", "fetchReservations", "swidId", "responseListener", "Lcom/go/disney/disneycruise/athome/manager/ResponseListener;", "fetchReservationDetails", "reservationId", "updateReservation", "item", "(Lcom/go/disney/disneycruise/athome/model/reservation/Item;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReservationsData", "reservationDataClass", "(Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearReservationsData", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ReservationsRepository {
    public static final int $stable = 8;
    private final APIRepo apiRepo;
    private final ReservationsLocalDataSource reservationsLocalDataSource;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.repository.ReservationsRepository$saveReservationsData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationsRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.repository.ReservationsRepository", f = "ReservationsRepository.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {74, 75, 76, 77, 78, 79, 80}, m = "saveReservationsData", n = {"this", "reservationDataClass", "this", "reservationDataClass", "this", "reservationDataClass", "this", "reservationDataClass", "this", "reservationDataClass", "this", "reservationDataClass"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C05061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05061(Continuation<? super C05061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationsRepository.this.saveReservationsData(null, this);
        }
    }

    @Inject
    public ReservationsRepository(ReservationsLocalDataSource reservationsLocalDataSource, APIRepo aPIRepo) {
        Intrinsics.checkNotNullParameter(reservationsLocalDataSource, "reservationsLocalDataSource");
        Intrinsics.checkNotNullParameter(aPIRepo, "apiRepo");
        this.reservationsLocalDataSource = reservationsLocalDataSource;
        this.apiRepo = aPIRepo;
    }

    public final Flow<ReservationDataClass> getReservationsData() {
        return this.reservationsLocalDataSource.getAllReservationsData();
    }

    public final Flow<Item> getReservation(String id) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        return this.reservationsLocalDataSource.getReservation(id);
    }

    public final Object getSelectedReservation(Continuation<? super Item> continuation) {
        return this.reservationsLocalDataSource.getSelectedReservation(continuation);
    }

    public final void setSelectedReservation(String id) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        this.reservationsLocalDataSource.setSelectedReservation(id);
    }

    public final void setNoSelectedReservations() {
        this.reservationsLocalDataSource.setNoSelectedReservations();
    }

    public final Flow<List<ResProfile>> getProfilesByIds(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.reservationsLocalDataSource.getProfilesByIds(ids);
    }

    public final void fetchReservations(String swidId, final ResponseListener<ReservationDataClass> responseListener) {
        Intrinsics.checkNotNullParameter(swidId, "swidId");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        this.apiRepo.getReservationList(new ResponseListener<ReservationDataClass>() { // from class: com.go.disney.disneycruise.athome.repository.ReservationsRepository.fetchReservations.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(ReservationDataClass response) {
                Intrinsics.checkNotNullParameter(response, "response");
                responseListener.onSuccess(response);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                responseListener.onError(msg);
            }
        }, swidId);
    }

    public final void fetchReservationDetails(String reservationId, final ResponseListener<Item> responseListener) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        this.apiRepo.getReservationDetails(new ResponseListener<Item>() { // from class: com.go.disney.disneycruise.athome.repository.ReservationsRepository.fetchReservationDetails.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(Item item) {
                Intrinsics.checkNotNullParameter(item, "item");
                responseListener.onSuccess(item);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                responseListener.onError(msg);
            }
        }, reservationId);
    }

    public final Object updateReservation(Item item, Continuation<? super Unit> continuation) {
        Object objUpdateReservation = this.reservationsLocalDataSource.updateReservation(item, continuation);
        return objUpdateReservation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateReservation : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6 A[PHI: r5 r6
  0x00c6: PHI (r5v9 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass) = 
  (r5v6 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
  (r5v11 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
 binds: [B:27:0x00c3, B:16:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r6v8 com.go.disney.disneycruise.athome.repository.ReservationsRepository) = 
  (r6v5 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
  (r6v10 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
 binds: [B:27:0x00c3, B:16:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00df A[PHI: r5 r6
  0x00df: PHI (r5v12 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass) = 
  (r5v9 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
  (r5v14 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
 binds: [B:30:0x00dc, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r6v11 com.go.disney.disneycruise.athome.repository.ReservationsRepository) = 
  (r6v8 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
  (r6v13 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
 binds: [B:30:0x00dc, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fc A[PHI: r5 r6
  0x00fc: PHI (r5v15 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass) = 
  (r5v12 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
  (r5v17 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
 binds: [B:33:0x00f9, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00fc: PHI (r6v14 com.go.disney.disneycruise.athome.repository.ReservationsRepository) = 
  (r6v11 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
  (r6v16 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
 binds: [B:33:0x00f9, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0115 A[PHI: r5 r6
  0x0115: PHI (r5v18 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass) = 
  (r5v15 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
  (r5v22 com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass)
 binds: [B:36:0x0112, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r6v17 com.go.disney.disneycruise.athome.repository.ReservationsRepository) = 
  (r6v14 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
  (r6v20 com.go.disney.disneycruise.athome.repository.ReservationsRepository)
 binds: [B:36:0x0112, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0127, code lost:
    
        if (r6.saveLabels(r5, r0) == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object saveReservationsData(ReservationDataClass reservationDataClass, Continuation<? super Unit> continuation) {
        C05061 c05061;
        ReservationsLocalDataSource reservationsLocalDataSource;
        List<Item> items;
        ReservationsRepository reservationsRepository;
        ReservationDataClass reservationDataClass2;
        ReservationsLocalDataSource reservationsLocalDataSource2;
        List<PastVoyageItem> pastVoyageItems;
        ReservationsLocalDataSource reservationsLocalDataSource3;
        List<ResAsset> assets;
        ReservationsLocalDataSource reservationsLocalDataSource4;
        List<? extends ResProfile> listAsList;
        ReservationsLocalDataSource reservationsLocalDataSource5;
        Map<String, ResMap> links;
        if (continuation instanceof C05061) {
            c05061 = (C05061) continuation;
            int i = c05061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05061.label = i - Integer.MIN_VALUE;
            } else {
                c05061 = new C05061(continuation);
            }
        } else {
            c05061 = new C05061(continuation);
        }
        Object obj = c05061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05061.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ReservationsLocalDataSource reservationsLocalDataSource6 = this.reservationsLocalDataSource;
                c05061.L$0 = this;
                c05061.L$1 = reservationDataClass;
                c05061.label = 1;
                if (reservationsLocalDataSource6.clearData(c05061) != coroutine_suspended) {
                    reservationsLocalDataSource = this.reservationsLocalDataSource;
                    items = reservationDataClass.getItems();
                    Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                    c05061.L$0 = this;
                    c05061.L$1 = reservationDataClass;
                    c05061.label = 2;
                    if (reservationsLocalDataSource.saveReservations(items, c05061) != coroutine_suspended) {
                        ReservationDataClass reservationDataClass3 = reservationDataClass;
                        reservationsRepository = this;
                        reservationDataClass2 = reservationDataClass3;
                        reservationsLocalDataSource2 = reservationsRepository.reservationsLocalDataSource;
                        pastVoyageItems = reservationDataClass2.getPastVoyageItems();
                        Intrinsics.checkNotNullExpressionValue(pastVoyageItems, "getPastVoyageItems(...)");
                        c05061.L$0 = reservationsRepository;
                        c05061.L$1 = reservationDataClass2;
                        c05061.label = 3;
                        if (reservationsLocalDataSource2.savePastReservations(pastVoyageItems, c05061) != coroutine_suspended) {
                            reservationsLocalDataSource3 = reservationsRepository.reservationsLocalDataSource;
                            assets = reservationDataClass2.getAssets();
                            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                            c05061.L$0 = reservationsRepository;
                            c05061.L$1 = reservationDataClass2;
                            c05061.label = 4;
                            if (reservationsLocalDataSource3.saveAssets(assets, c05061) != coroutine_suspended) {
                                reservationsLocalDataSource4 = reservationsRepository.reservationsLocalDataSource;
                                ResProfile[] profiles = reservationDataClass2.getProfiles();
                                Intrinsics.checkNotNullExpressionValue(profiles, "getProfiles(...)");
                                listAsList = ArraysKt.asList(profiles);
                                c05061.L$0 = reservationsRepository;
                                c05061.L$1 = reservationDataClass2;
                                c05061.label = 5;
                                if (reservationsLocalDataSource4.saveProfiles(listAsList, c05061) != coroutine_suspended) {
                                    reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                                    links = reservationDataClass2.getLinks();
                                    Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                                    c05061.L$0 = reservationsRepository;
                                    c05061.L$1 = reservationDataClass2;
                                    c05061.label = 6;
                                    if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                                        ReservationsLocalDataSource reservationsLocalDataSource7 = reservationsRepository.reservationsLocalDataSource;
                                        ReservationListLabels labels = reservationDataClass2.getLabels();
                                        c05061.L$0 = null;
                                        c05061.L$1 = null;
                                        c05061.label = 7;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                reservationDataClass = (ReservationDataClass) c05061.L$1;
                this = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                reservationsLocalDataSource = this.reservationsLocalDataSource;
                items = reservationDataClass.getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                c05061.L$0 = this;
                c05061.L$1 = reservationDataClass;
                c05061.label = 2;
                if (reservationsLocalDataSource.saveReservations(items, c05061) != coroutine_suspended) {
                    ReservationDataClass reservationDataClass4 = reservationDataClass;
                    reservationsRepository = this;
                    reservationDataClass2 = reservationDataClass4;
                    reservationsLocalDataSource2 = reservationsRepository.reservationsLocalDataSource;
                    pastVoyageItems = reservationDataClass2.getPastVoyageItems();
                    Intrinsics.checkNotNullExpressionValue(pastVoyageItems, "getPastVoyageItems(...)");
                    c05061.L$0 = reservationsRepository;
                    c05061.L$1 = reservationDataClass2;
                    c05061.label = 3;
                    if (reservationsLocalDataSource2.savePastReservations(pastVoyageItems, c05061) != coroutine_suspended) {
                        reservationsLocalDataSource3 = reservationsRepository.reservationsLocalDataSource;
                        assets = reservationDataClass2.getAssets();
                        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                        c05061.L$0 = reservationsRepository;
                        c05061.L$1 = reservationDataClass2;
                        c05061.label = 4;
                        if (reservationsLocalDataSource3.saveAssets(assets, c05061) != coroutine_suspended) {
                            reservationsLocalDataSource4 = reservationsRepository.reservationsLocalDataSource;
                            ResProfile[] profiles2 = reservationDataClass2.getProfiles();
                            Intrinsics.checkNotNullExpressionValue(profiles2, "getProfiles(...)");
                            listAsList = ArraysKt.asList(profiles2);
                            c05061.L$0 = reservationsRepository;
                            c05061.L$1 = reservationDataClass2;
                            c05061.label = 5;
                            if (reservationsLocalDataSource4.saveProfiles(listAsList, c05061) != coroutine_suspended) {
                                reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                                links = reservationDataClass2.getLinks();
                                Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                                c05061.L$0 = reservationsRepository;
                                c05061.L$1 = reservationDataClass2;
                                c05061.label = 6;
                                if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                                    ReservationsLocalDataSource reservationsLocalDataSource8 = reservationsRepository.reservationsLocalDataSource;
                                    ReservationListLabels labels2 = reservationDataClass2.getLabels();
                                    c05061.L$0 = null;
                                    c05061.L$1 = null;
                                    c05061.label = 7;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                reservationDataClass2 = (ReservationDataClass) c05061.L$1;
                reservationsRepository = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                reservationsLocalDataSource2 = reservationsRepository.reservationsLocalDataSource;
                pastVoyageItems = reservationDataClass2.getPastVoyageItems();
                Intrinsics.checkNotNullExpressionValue(pastVoyageItems, "getPastVoyageItems(...)");
                c05061.L$0 = reservationsRepository;
                c05061.L$1 = reservationDataClass2;
                c05061.label = 3;
                if (reservationsLocalDataSource2.savePastReservations(pastVoyageItems, c05061) != coroutine_suspended) {
                    reservationsLocalDataSource3 = reservationsRepository.reservationsLocalDataSource;
                    assets = reservationDataClass2.getAssets();
                    Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                    c05061.L$0 = reservationsRepository;
                    c05061.L$1 = reservationDataClass2;
                    c05061.label = 4;
                    if (reservationsLocalDataSource3.saveAssets(assets, c05061) != coroutine_suspended) {
                        reservationsLocalDataSource4 = reservationsRepository.reservationsLocalDataSource;
                        ResProfile[] profiles3 = reservationDataClass2.getProfiles();
                        Intrinsics.checkNotNullExpressionValue(profiles3, "getProfiles(...)");
                        listAsList = ArraysKt.asList(profiles3);
                        c05061.L$0 = reservationsRepository;
                        c05061.L$1 = reservationDataClass2;
                        c05061.label = 5;
                        if (reservationsLocalDataSource4.saveProfiles(listAsList, c05061) != coroutine_suspended) {
                            reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                            links = reservationDataClass2.getLinks();
                            Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                            c05061.L$0 = reservationsRepository;
                            c05061.L$1 = reservationDataClass2;
                            c05061.label = 6;
                            if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                                ReservationsLocalDataSource reservationsLocalDataSource9 = reservationsRepository.reservationsLocalDataSource;
                                ReservationListLabels labels3 = reservationDataClass2.getLabels();
                                c05061.L$0 = null;
                                c05061.L$1 = null;
                                c05061.label = 7;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 3:
                reservationDataClass2 = (ReservationDataClass) c05061.L$1;
                reservationsRepository = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                reservationsLocalDataSource3 = reservationsRepository.reservationsLocalDataSource;
                assets = reservationDataClass2.getAssets();
                Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                c05061.L$0 = reservationsRepository;
                c05061.L$1 = reservationDataClass2;
                c05061.label = 4;
                if (reservationsLocalDataSource3.saveAssets(assets, c05061) != coroutine_suspended) {
                    reservationsLocalDataSource4 = reservationsRepository.reservationsLocalDataSource;
                    ResProfile[] profiles4 = reservationDataClass2.getProfiles();
                    Intrinsics.checkNotNullExpressionValue(profiles4, "getProfiles(...)");
                    listAsList = ArraysKt.asList(profiles4);
                    c05061.L$0 = reservationsRepository;
                    c05061.L$1 = reservationDataClass2;
                    c05061.label = 5;
                    if (reservationsLocalDataSource4.saveProfiles(listAsList, c05061) != coroutine_suspended) {
                        reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                        links = reservationDataClass2.getLinks();
                        Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                        c05061.L$0 = reservationsRepository;
                        c05061.L$1 = reservationDataClass2;
                        c05061.label = 6;
                        if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                            ReservationsLocalDataSource reservationsLocalDataSource10 = reservationsRepository.reservationsLocalDataSource;
                            ReservationListLabels labels4 = reservationDataClass2.getLabels();
                            c05061.L$0 = null;
                            c05061.L$1 = null;
                            c05061.label = 7;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                reservationDataClass2 = (ReservationDataClass) c05061.L$1;
                reservationsRepository = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                reservationsLocalDataSource4 = reservationsRepository.reservationsLocalDataSource;
                ResProfile[] profiles5 = reservationDataClass2.getProfiles();
                Intrinsics.checkNotNullExpressionValue(profiles5, "getProfiles(...)");
                listAsList = ArraysKt.asList(profiles5);
                c05061.L$0 = reservationsRepository;
                c05061.L$1 = reservationDataClass2;
                c05061.label = 5;
                if (reservationsLocalDataSource4.saveProfiles(listAsList, c05061) != coroutine_suspended) {
                    reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                    links = reservationDataClass2.getLinks();
                    Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                    c05061.L$0 = reservationsRepository;
                    c05061.L$1 = reservationDataClass2;
                    c05061.label = 6;
                    if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                        ReservationsLocalDataSource reservationsLocalDataSource11 = reservationsRepository.reservationsLocalDataSource;
                        ReservationListLabels labels5 = reservationDataClass2.getLabels();
                        c05061.L$0 = null;
                        c05061.L$1 = null;
                        c05061.label = 7;
                    }
                    break;
                }
                return coroutine_suspended;
            case 5:
                reservationDataClass2 = (ReservationDataClass) c05061.L$1;
                reservationsRepository = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                reservationsLocalDataSource5 = reservationsRepository.reservationsLocalDataSource;
                links = reservationDataClass2.getLinks();
                Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                c05061.L$0 = reservationsRepository;
                c05061.L$1 = reservationDataClass2;
                c05061.label = 6;
                if (reservationsLocalDataSource5.saveLinks(links, c05061) != coroutine_suspended) {
                    ReservationsLocalDataSource reservationsLocalDataSource12 = reservationsRepository.reservationsLocalDataSource;
                    ReservationListLabels labels6 = reservationDataClass2.getLabels();
                    c05061.L$0 = null;
                    c05061.L$1 = null;
                    c05061.label = 7;
                    break;
                }
                return coroutine_suspended;
            case 6:
                reservationDataClass2 = (ReservationDataClass) c05061.L$1;
                reservationsRepository = (ReservationsRepository) c05061.L$0;
                ResultKt.throwOnFailure(obj);
                ReservationsLocalDataSource reservationsLocalDataSource13 = reservationsRepository.reservationsLocalDataSource;
                ReservationListLabels labels7 = reservationDataClass2.getLabels();
                c05061.L$0 = null;
                c05061.L$1 = null;
                c05061.label = 7;
                break;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object clearReservationsData(Continuation<? super Unit> continuation) {
        Object objClearData = this.reservationsLocalDataSource.clearData(continuation);
        return objClearData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClearData : Unit.INSTANCE;
    }
}
