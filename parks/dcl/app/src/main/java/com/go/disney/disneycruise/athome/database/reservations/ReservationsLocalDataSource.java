package com.go.disney.disneycruise.athome.database.reservations;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import com.go.disney.disneycruise.athome.database.reservations.entities.LinkJourneyEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.PastVoyageItemEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.ResAssetEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.ResProfileEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.ReservationItemEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.ReservationListLabelsEntity;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResAsset;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListLabels;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0002J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u001bJ\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u001fJ\u001c\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086@¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00120\u0011H\u0002J\u001c\u0010%\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020$0\u0012H\u0086@¢\u0006\u0002\u0010\"J\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00120\u0011H\u0002J\u001c\u0010(\u001a\u00020\u001b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u0012H\u0086@¢\u0006\u0002\u0010\"J\u0014\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00120\u0011H\u0002J\"\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00120\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H\u0007J\u001c\u0010.\u001a\u00020\u001b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u0012H\u0086@¢\u0006\u0002\u0010\"J\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u000202010\u0011J\"\u00103\u001a\u00020\u001b2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020201H\u0086@¢\u0006\u0002\u00105J\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u0011J\u0018\u00108\u001a\u00020\u001b2\b\u00109\u001a\u0004\u0018\u000107H\u0086@¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0011H\u0007J\u000e\u0010=\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;", "", "reservationsDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ReservationItemDao;", "pastVoyageItemDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/PastVoyageItemDao;", "assetsDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResAssetDao;", "profilesDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResProfileDao;", "linksDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LinksDao;", "labelsDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LabelsDao;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/daos/ReservationItemDao;Lcom/go/disney/disneycruise/athome/database/reservations/daos/PastVoyageItemDao;Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResAssetDao;Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResProfileDao;Lcom/go/disney/disneycruise/athome/database/reservations/daos/LinksDao;Lcom/go/disney/disneycruise/athome/database/reservations/daos/LabelsDao;)V", "getAllReservations", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "getReservation", "id", "", "getSelectedReservation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedReservationShipName", "setSelectedReservation", "", "setNoSelectedReservations", "updateReservation", "item", "(Lcom/go/disney/disneycruise/athome/model/reservation/Item;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReservations", OnBoardMetricsAnalyticsConstants.ITEMS, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPastVoyage", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "savePastReservations", "getAllAssets", "Lcom/go/disney/disneycruise/athome/model/reservation/ResAsset;", "saveAssets", "resAssets", "getAllProfiles", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "getProfilesByIds", "ids", "saveProfiles", "resProfiles", "getAllLinks", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "saveLinks", OTUXParamsKeys.OT_UX_LINKS, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLabels", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "saveLabels", "labels", "(Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllReservationsData", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "clearData", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationsLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n49#2:158\n51#2:162\n49#2:163\n51#2:167\n49#2:172\n51#2:176\n49#2:181\n51#2:185\n49#2:190\n51#2:194\n49#2:195\n51#2:199\n49#2:204\n51#2:208\n49#2:213\n51#2:217\n46#3:159\n51#3:161\n46#3:164\n51#3:166\n46#3:173\n51#3:175\n46#3:182\n51#3:184\n46#3:191\n51#3:193\n46#3:196\n51#3:198\n46#3:205\n51#3:207\n46#3:214\n51#3:216\n105#4:160\n105#4:165\n105#4:174\n105#4:183\n105#4:192\n105#4:197\n105#4:206\n105#4:215\n1557#5:168\n1628#5,3:169\n1557#5:177\n1628#5,3:178\n1557#5:186\n1628#5,3:187\n1557#5:200\n1628#5,3:201\n1557#5:209\n1628#5,3:210\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n44#1:158\n44#1:162\n48#1:163\n48#1:167\n81#1:172\n81#1:176\n89#1:181\n89#1:185\n97#1:190\n97#1:194\n101#1:195\n101#1:199\n109#1:204\n109#1:208\n118#1:213\n118#1:217\n44#1:159\n44#1:161\n48#1:164\n48#1:166\n81#1:173\n81#1:175\n89#1:182\n89#1:184\n97#1:191\n97#1:193\n101#1:196\n101#1:198\n109#1:205\n109#1:207\n118#1:214\n118#1:216\n44#1:160\n48#1:165\n81#1:174\n89#1:183\n97#1:192\n101#1:197\n109#1:206\n118#1:215\n77#1:168\n77#1:169,3\n84#1:177\n84#1:178,3\n92#1:186\n92#1:187,3\n104#1:200\n104#1:201,3\n113#1:209\n113#1:210,3\n*E\n"})
public final class ReservationsLocalDataSource {
    public static final int $stable = 0;
    private final ResAssetDao assetsDao;
    private final LabelsDao labelsDao;
    private final LinksDao linksDao;
    private final PastVoyageItemDao pastVoyageItemDao;
    private final ResProfileDao profilesDao;
    private final ReservationItemDao reservationsDao;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$clearData$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource", f = "ReservationsLocalDataSource.kt", i = {0, 1, 2, 3, 4}, l = {149, 150, 151, 152, 153, 154}, m = "clearData", n = {"this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationsLocalDataSource.this.clearData(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getSelectedReservation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "getSelectedReservation", n = {}, s = {})
    static final class C13031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13031(Continuation<? super C13031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationsLocalDataSource.this.getSelectedReservation(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getSelectedReservationShipName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource", f = "ReservationsLocalDataSource.kt", i = {}, l = {57}, m = "getSelectedReservationShipName", n = {}, s = {})
    static final class C13041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13041(Continuation<? super C13041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationsLocalDataSource.this.getSelectedReservationShipName(this);
        }
    }

    @Inject
    public ReservationsLocalDataSource(ReservationItemDao reservationsDao, PastVoyageItemDao pastVoyageItemDao, ResAssetDao assetsDao, ResProfileDao profilesDao, LinksDao linksDao, LabelsDao labelsDao) {
        Intrinsics.checkNotNullParameter(reservationsDao, "reservationsDao");
        Intrinsics.checkNotNullParameter(pastVoyageItemDao, "pastVoyageItemDao");
        Intrinsics.checkNotNullParameter(assetsDao, "assetsDao");
        Intrinsics.checkNotNullParameter(profilesDao, "profilesDao");
        Intrinsics.checkNotNullParameter(linksDao, "linksDao");
        Intrinsics.checkNotNullParameter(labelsDao, "labelsDao");
        this.reservationsDao = reservationsDao;
        this.pastVoyageItemDao = pastVoyageItemDao;
        this.assetsDao = assetsDao;
        this.profilesDao = profilesDao;
        this.linksDao = linksDao;
        this.labelsDao = labelsDao;
    }

    private final Flow<List<Item>> getAllReservations() {
        final Flow<List<ReservationItemEntity>> allReservationItemEntities = this.reservationsDao.getAllReservationItemEntities();
        return new Flow<List<? extends Item>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservations$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservations$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n44#3:51\n1557#4:52\n1628#4,3:53\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n44#1:52\n44#1:53,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservations$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservations$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ReservationItemEntity) it.next()).toItem());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends Item>> flowCollector, Continuation continuation) {
                Object objCollect = allReservationItemEntities.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<Item> getReservation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.reservationsDao.getReservationItemEntity(id));
        return new Flow<Item>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getReservation$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getReservation$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n1#1,49:1\n50#2:50\n48#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getReservation$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getReservation$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ReservationItemEntity reservationItemEntity = (ReservationItemEntity) obj;
                        Item item = reservationItemEntity != null ? reservationItemEntity.toItem() : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(item, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Item> flowCollector, Continuation continuation) {
                Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSelectedReservation(Continuation<? super Item> continuation) {
        C13031 c13031;
        if (continuation instanceof C13031) {
            c13031 = (C13031) continuation;
            int i = c13031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13031.label = i - Integer.MIN_VALUE;
            } else {
                c13031 = new C13031(continuation);
            }
        } else {
            c13031 = new C13031(continuation);
        }
        Object selectedReservationItemEntity = c13031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(selectedReservationItemEntity);
            ReservationItemDao reservationItemDao = this.reservationsDao;
            c13031.label = 1;
            selectedReservationItemEntity = reservationItemDao.getSelectedReservationItemEntity(c13031);
            if (selectedReservationItemEntity == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(selectedReservationItemEntity);
        }
        ReservationItemEntity reservationItemEntity = (ReservationItemEntity) selectedReservationItemEntity;
        if (reservationItemEntity != null) {
            return reservationItemEntity.toItem();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSelectedReservationShipName(Continuation<? super String> continuation) {
        C13041 c13041;
        ResAsset sailingAsset;
        ResShip resShip;
        String name;
        if (continuation instanceof C13041) {
            c13041 = (C13041) continuation;
            int i = c13041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13041.label = i - Integer.MIN_VALUE;
            } else {
                c13041 = new C13041(continuation);
            }
        } else {
            c13041 = new C13041(continuation);
        }
        Object selectedReservation = c13041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(selectedReservation);
            c13041.label = 1;
            selectedReservation = getSelectedReservation(c13041);
            if (selectedReservation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(selectedReservation);
        }
        Item item = (Item) selectedReservation;
        return (item == null || (sailingAsset = item.getSailingAsset()) == null || (resShip = sailingAsset.getResShip()) == null || (name = resShip.getName()) == null) ? "" : name;
    }

    public final void setSelectedReservation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.reservationsDao.setSelectedReservation(id);
    }

    public final void setNoSelectedReservations() {
        try {
            this.reservationsDao.setNoSelectedReservations();
        } catch (Exception e) {
            DLog.d("Corrupt database, exception: " + e.getMessage(), new Object[0]);
        }
    }

    public final Object updateReservation(Item item, Continuation<? super Unit> continuation) {
        Object objAddReservationItemEntity = this.reservationsDao.addReservationItemEntity(ReservationItemEntity.INSTANCE.fromItem(item), continuation);
        return objAddReservationItemEntity == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddReservationItemEntity : Unit.INSTANCE;
    }

    public final Object saveReservations(List<? extends Item> list, Continuation<? super Unit> continuation) {
        ReservationItemDao reservationItemDao = this.reservationsDao;
        List<? extends Item> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ReservationItemEntity.INSTANCE.fromItem((Item) it.next()));
        }
        Object objAddReservationItemEntities = reservationItemDao.addReservationItemEntities(arrayList, continuation);
        return objAddReservationItemEntities == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddReservationItemEntities : Unit.INSTANCE;
    }

    private final Flow<List<PastVoyageItem>> getAllPastVoyage() {
        final Flow<List<PastVoyageItemEntity>> allPastVoyageItemEntities = this.pastVoyageItemDao.getAllPastVoyageItemEntities();
        return new Flow<List<? extends PastVoyageItem>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllPastVoyage$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllPastVoyage$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n81#3:51\n1557#4:52\n1628#4,3:53\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n81#1:52\n81#1:53,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllPastVoyage$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllPastVoyage$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((PastVoyageItemEntity) it.next()).toPastVoyageItem());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends PastVoyageItem>> flowCollector, Continuation continuation) {
                Object objCollect = allPastVoyageItemEntities.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object savePastReservations(List<PastVoyageItem> list, Continuation<? super Unit> continuation) {
        PastVoyageItemDao pastVoyageItemDao = this.pastVoyageItemDao;
        List<PastVoyageItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(PastVoyageItemEntity.INSTANCE.fromPastVoyageItem((PastVoyageItem) it.next()));
        }
        Object objAddPastVoyageItemEntities = pastVoyageItemDao.addPastVoyageItemEntities(arrayList, continuation);
        return objAddPastVoyageItemEntities == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddPastVoyageItemEntities : Unit.INSTANCE;
    }

    private final Flow<List<ResAsset>> getAllAssets() {
        final Flow<List<ResAssetEntity>> allResAssetEntities = this.assetsDao.getAllResAssetEntities();
        return new Flow<List<? extends ResAsset>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllAssets$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllAssets$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n89#3:51\n1557#4:52\n1628#4,3:53\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n89#1:52\n89#1:53,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllAssets$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllAssets$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ResAssetEntity) it.next()).toResAsset());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends ResAsset>> flowCollector, Continuation continuation) {
                Object objCollect = allResAssetEntities.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object saveAssets(List<? extends ResAsset> list, Continuation<? super Unit> continuation) {
        ResAssetDao resAssetDao = this.assetsDao;
        List<? extends ResAsset> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ResAssetEntity.INSTANCE.fromResAsset((ResAsset) it.next()));
        }
        Object objAddResAssetEntities = resAssetDao.addResAssetEntities(arrayList, continuation);
        return objAddResAssetEntities == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddResAssetEntities : Unit.INSTANCE;
    }

    private final Flow<List<ResProfile>> getAllProfiles() {
        final Flow<List<ResProfileEntity>> allResProfileEntities = this.profilesDao.getAllResProfileEntities();
        return new Flow<List<? extends ResProfile>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllProfiles$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllProfiles$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n97#3:51\n1557#4:52\n1628#4,3:53\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n97#1:52\n97#1:53,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllProfiles$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllProfiles$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ResProfileEntity) it.next()).toResProfile());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends ResProfile>> flowCollector, Continuation continuation) {
                Object objCollect = allResProfileEntities.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<List<ResProfile>> getProfilesByIds(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.profilesDao.getResProfileEntitiesByIds(ids));
        return new Flow<List<? extends ResProfile>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getProfilesByIds$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getProfilesByIds$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n101#3:51\n1557#4:52\n1628#4,3:53\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n101#1:52\n101#1:53,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getProfilesByIds$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getProfilesByIds$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ResProfileEntity) it.next()).toResProfile());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends ResProfile>> flowCollector, Continuation continuation) {
                Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object saveProfiles(List<? extends ResProfile> list, Continuation<? super Unit> continuation) {
        ResProfileDao resProfileDao = this.profilesDao;
        List<? extends ResProfile> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ResProfileEntity.INSTANCE.fromResProfile((ResProfile) it.next()));
        }
        Object objAddResProfileEntities = resProfileDao.addResProfileEntities(arrayList, continuation);
        return objAddResProfileEntities == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddResProfileEntities : Unit.INSTANCE;
    }

    public final Flow<Map<String, ResMap>> getAllLinks() {
        final Flow<List<LinkJourneyEntity>> allLinksEntities = this.linksDao.getAllLinksEntities();
        return new Flow<Map<String, ? extends ResMap>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLinks$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLinks$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n109#3:51\n1187#4,2:52\n1261#4,4:54\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n109#1:52,2\n109#1:54,4\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLinks$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLinks$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List<LinkJourneyEntity> list = (List) obj;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                        for (LinkJourneyEntity linkJourneyEntity : list) {
                            Pair pair = TuplesKt.to(linkJourneyEntity.getId(), linkJourneyEntity.getResMap());
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(linkedHashMap, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Map<String, ? extends ResMap>> flowCollector, Continuation continuation) {
                Object objCollect = allLinksEntities.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object saveLinks(Map<String, ? extends ResMap> map, Continuation<? super Unit> continuation) {
        LinksDao linksDao = this.linksDao;
        List list = MapsKt.toList(map);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LinkJourneyEntity.INSTANCE.fromLinkJourney((Pair) it.next()));
        }
        Object objAddLinkEntities = linksDao.addLinkEntities(arrayList, continuation);
        return objAddLinkEntities == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddLinkEntities : Unit.INSTANCE;
    }

    public final Flow<ReservationListLabels> getAllLabels() {
        final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.labelsDao.getAllLabelsEntities());
        return new Flow<ReservationListLabels>() { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLabels$$inlined$map$1

            /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLabels$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource\n*L\n1#1,49:1\n50#2:50\n118#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLabels$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllLabels$$inlined$map$1$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ReservationListLabelsEntity reservationListLabelsEntity = (ReservationListLabelsEntity) obj;
                        ReservationListLabels reservationListLabels = reservationListLabelsEntity != null ? reservationListLabelsEntity.toReservationListLabels() : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(reservationListLabels, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ReservationListLabels> flowCollector, Continuation continuation) {
                Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object saveLabels(ReservationListLabels reservationListLabels, Continuation<? super Unit> continuation) {
        Object objAddLabelsEntities;
        return (reservationListLabels == null || (objAddLabelsEntities = this.labelsDao.addLabelsEntities(ReservationListLabelsEntity.INSTANCE.fromReservationListLabels(reservationListLabels), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objAddLabelsEntities;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "reservations", "", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "profiles", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$1", f = "ReservationsLocalDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReservationsLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource$getAllReservationsData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1557#2:158\n1628#2,3:159\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource$getAllReservationsData$1\n*L\n132#1:158\n132#1:159,3\n*E\n"})
    static final class C13021 extends SuspendLambda implements Function3<List<? extends Item>, List<? extends ResProfile>, Continuation<? super ReservationDataClass>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C13021(Continuation<? super C13021> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(List<? extends Item> list, List<? extends ResProfile> list2, Continuation<? super ReservationDataClass> continuation) {
            C13021 c13021 = new C13021(continuation);
            c13021.L$0 = list;
            c13021.L$1 = list2;
            return c13021.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Item> list = (List) this.L$0;
            List list2 = (List) this.L$1;
            ReservationDataClass reservationDataClass = new ReservationDataClass();
            reservationDataClass.setItems(list);
            List<ResProfile> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (ResProfile resProfile : list3) {
                arrayList.add(TuplesKt.to(resProfile.getId(), resProfile));
            }
            reservationDataClass.setProfiles(MapsKt.toMap(arrayList));
            return reservationDataClass;
        }
    }

    public final Flow<ReservationDataClass> getAllReservationsData() {
        return FlowKt.zip(FlowKt.zip(FlowKt.zip(FlowKt.zip(FlowKt.zip(getAllReservations(), getAllProfiles(), new C13021(null)), getAllPastVoyage(), new AnonymousClass2(null)), getAllAssets(), new AnonymousClass3(null)), getAllLinks(), new AnonymousClass4(null)), getAllLabels(), new AnonymousClass5(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "dataClass", "pastVoyages", "", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$2", f = "ReservationsLocalDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<ReservationDataClass, List<? extends PastVoyageItem>, Continuation<? super ReservationDataClass>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ReservationDataClass reservationDataClass, List<PastVoyageItem> list, Continuation<? super ReservationDataClass> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = reservationDataClass;
            anonymousClass2.L$1 = list;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(ReservationDataClass reservationDataClass, List<? extends PastVoyageItem> list, Continuation<? super ReservationDataClass> continuation) {
            return invoke2(reservationDataClass, (List<PastVoyageItem>) list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReservationDataClass reservationDataClass = (ReservationDataClass) this.L$0;
            reservationDataClass.setPastVoyageItems((List) this.L$1);
            return reservationDataClass;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$3, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "dataClass", "assets", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResAsset;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$3", f = "ReservationsLocalDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReservationsLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource$getAllReservationsData$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1557#2:158\n1628#2,3:159\n*S KotlinDebug\n*F\n+ 1 ReservationsLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource$getAllReservationsData$3\n*L\n138#1:158\n138#1:159,3\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<ReservationDataClass, List<? extends ResAsset>, Continuation<? super ReservationDataClass>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ReservationDataClass reservationDataClass, List<? extends ResAsset> list, Continuation<? super ReservationDataClass> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = reservationDataClass;
            anonymousClass3.L$1 = list;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReservationDataClass reservationDataClass = (ReservationDataClass) this.L$0;
            List<ResAsset> list = (List) this.L$1;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ResAsset resAsset : list) {
                arrayList.add(TuplesKt.to(resAsset.getId(), resAsset));
            }
            reservationDataClass.setAssets(MapsKt.toMap(arrayList));
            return reservationDataClass;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$4, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "dataClass", OTUXParamsKeys.OT_UX_LINKS, "", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$4", f = "ReservationsLocalDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function3<ReservationDataClass, Map<String, ? extends ResMap>, Continuation<? super ReservationDataClass>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ReservationDataClass reservationDataClass, Map<String, ? extends ResMap> map, Continuation<? super ReservationDataClass> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = reservationDataClass;
            anonymousClass4.L$1 = map;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReservationDataClass reservationDataClass = (ReservationDataClass) this.L$0;
            reservationDataClass.setLinks((Map) this.L$1);
            return reservationDataClass;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$5, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationsLocalDataSource.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "dataClass", "labels", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource$getAllReservationsData$5", f = "ReservationsLocalDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function3<ReservationDataClass, ReservationListLabels, Continuation<? super ReservationDataClass>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ReservationDataClass reservationDataClass, ReservationListLabels reservationListLabels, Continuation<? super ReservationDataClass> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.L$0 = reservationDataClass;
            anonymousClass5.L$1 = reservationListLabels;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReservationDataClass reservationDataClass = (ReservationDataClass) this.L$0;
            reservationDataClass.setLabels((ReservationListLabels) this.L$1);
            return reservationDataClass;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[PHI: r4
  0x0078: PHI (r4v4 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource) = 
  (r4v1 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
  (r4v6 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
 binds: [B:22:0x0075, B:16:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[PHI: r4
  0x0086: PHI (r4v7 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource) = 
  (r4v4 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
  (r4v9 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
 binds: [B:25:0x0083, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0094 A[PHI: r4
  0x0094: PHI (r4v10 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource) = 
  (r4v7 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
  (r4v12 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
 binds: [B:28:0x0091, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2 A[PHI: r4
  0x00a2: PHI (r4v13 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource) = 
  (r4v10 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
  (r4v17 'this' com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource)
 binds: [B:31:0x009f, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        if (r4.deleteAllPastVoyageItemEntities(r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearData(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ResAssetDao resAssetDao;
        ResProfileDao resProfileDao;
        LinksDao linksDao;
        LabelsDao labelsDao;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ReservationItemDao reservationItemDao = this.reservationsDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                if (reservationItemDao.deleteAllReservationItemEntities(anonymousClass1) != coroutine_suspended) {
                    resAssetDao = this.assetsDao;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 2;
                    if (resAssetDao.deleteAllResAssetEntities(anonymousClass1) != coroutine_suspended) {
                        resProfileDao = this.profilesDao;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 3;
                        if (resProfileDao.deleteAllResProfileEntities(anonymousClass1) != coroutine_suspended) {
                            linksDao = this.linksDao;
                            anonymousClass1.L$0 = this;
                            anonymousClass1.label = 4;
                            if (linksDao.deleteAllLinksEntities(anonymousClass1) != coroutine_suspended) {
                                labelsDao = this.labelsDao;
                                anonymousClass1.L$0 = this;
                                anonymousClass1.label = 5;
                                if (labelsDao.deleteLabels(anonymousClass1) != coroutine_suspended) {
                                    PastVoyageItemDao pastVoyageItemDao = this.pastVoyageItemDao;
                                    anonymousClass1.L$0 = null;
                                    anonymousClass1.label = 6;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                this = (ReservationsLocalDataSource) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                resAssetDao = this.assetsDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 2;
                if (resAssetDao.deleteAllResAssetEntities(anonymousClass1) != coroutine_suspended) {
                    resProfileDao = this.profilesDao;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 3;
                    if (resProfileDao.deleteAllResProfileEntities(anonymousClass1) != coroutine_suspended) {
                        linksDao = this.linksDao;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 4;
                        if (linksDao.deleteAllLinksEntities(anonymousClass1) != coroutine_suspended) {
                            labelsDao = this.labelsDao;
                            anonymousClass1.L$0 = this;
                            anonymousClass1.label = 5;
                            if (labelsDao.deleteLabels(anonymousClass1) != coroutine_suspended) {
                                PastVoyageItemDao pastVoyageItemDao2 = this.pastVoyageItemDao;
                                anonymousClass1.L$0 = null;
                                anonymousClass1.label = 6;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                this = (ReservationsLocalDataSource) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                resProfileDao = this.profilesDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 3;
                if (resProfileDao.deleteAllResProfileEntities(anonymousClass1) != coroutine_suspended) {
                    linksDao = this.linksDao;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 4;
                    if (linksDao.deleteAllLinksEntities(anonymousClass1) != coroutine_suspended) {
                        labelsDao = this.labelsDao;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 5;
                        if (labelsDao.deleteLabels(anonymousClass1) != coroutine_suspended) {
                            PastVoyageItemDao pastVoyageItemDao3 = this.pastVoyageItemDao;
                            anonymousClass1.L$0 = null;
                            anonymousClass1.label = 6;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 3:
                this = (ReservationsLocalDataSource) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                linksDao = this.linksDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 4;
                if (linksDao.deleteAllLinksEntities(anonymousClass1) != coroutine_suspended) {
                    labelsDao = this.labelsDao;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 5;
                    if (labelsDao.deleteLabels(anonymousClass1) != coroutine_suspended) {
                        PastVoyageItemDao pastVoyageItemDao4 = this.pastVoyageItemDao;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 6;
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                this = (ReservationsLocalDataSource) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                labelsDao = this.labelsDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 5;
                if (labelsDao.deleteLabels(anonymousClass1) != coroutine_suspended) {
                    PastVoyageItemDao pastVoyageItemDao5 = this.pastVoyageItemDao;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 6;
                    break;
                }
                return coroutine_suspended;
            case 5:
                this = (ReservationsLocalDataSource) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                PastVoyageItemDao pastVoyageItemDao6 = this.pastVoyageItemDao;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
