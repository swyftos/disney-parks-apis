package com.disney.wdpro.opp.dine.mvvm.home.data.db.dao;

import androidx.room.f0;
import androidx.room.j;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.converters.DBArrivalWindowTypeConverter;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.converters.DBAvailabilityMediaConverter;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.converters.DBToggleArrivalWindowTypeConverter;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindows;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindowsType;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import m9.n;
import m9.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao_Impl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindows;", "toggleArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "insertArrivalWindows", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "next", "saveArrivalWindows", "(ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToggleArrivalWindows", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "type", "getArrivalWindows", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "deleteArrivalWindows", "cleanArrivalWindows", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDBToggleArrivalWindows", "Landroidx/room/j;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBArrivalWindowTypeConverter;", "__dBArrivalWindowTypeConverter", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBArrivalWindowTypeConverter;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBToggleArrivalWindowTypeConverter;", "__dBToggleArrivalWindowTypeConverter", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBToggleArrivalWindowTypeConverter;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBAvailabilityMediaConverter;", "__dBAvailabilityMediaConverter", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBAvailabilityMediaConverter;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeScreenDao_Impl extends HomeScreenDao {

    @NotNull
    private final DBArrivalWindowTypeConverter __dBArrivalWindowTypeConverter;

    @NotNull
    private final DBAvailabilityMediaConverter __dBAvailabilityMediaConverter;

    @NotNull
    private final DBToggleArrivalWindowTypeConverter __dBToggleArrivalWindowTypeConverter;

    @NotNull
    private final f0 __db;

    @NotNull
    private final j<DBToggleArrivalWindows> __insertAdapterOfDBToggleArrivalWindows;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao_Impl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "getRequiredConverters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/reflect/KClass;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl$getToggleArrivalWindows$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindows;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl$getToggleArrivalWindows$2", f = "HomeScreenDao_Impl.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends DBToggleArrivalWindows>>, Object> {
        final /* synthetic */ boolean $next;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$next = z;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeScreenDao_Impl.this.new AnonymousClass2(this.$next, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HomeScreenDao_Impl homeScreenDao_Impl = HomeScreenDao_Impl.this;
            boolean z = this.$next;
            this.label = 1;
            Object toggleArrivalWindows = HomeScreenDao_Impl.super.getToggleArrivalWindows(z, this);
            return toggleArrivalWindows == coroutine_suspended ? coroutine_suspended : toggleArrivalWindows;
        }

        public final Object invoke(Continuation<? super List<DBToggleArrivalWindows>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl$saveArrivalWindows$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl$saveArrivalWindows$2", f = "HomeScreenDao_Impl.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00312 extends SuspendLambda implements Function1<Continuation<? super List<? extends Long>>, Object> {
        final /* synthetic */ boolean $next;
        final /* synthetic */ List<DBToggleArrivalWindows> $toggleArrivalWindows;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00312(boolean z, List<DBToggleArrivalWindows> list, Continuation<? super C00312> continuation) {
            super(1, continuation);
            this.$next = z;
            this.$toggleArrivalWindows = list;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeScreenDao_Impl.this.new C00312(this.$next, this.$toggleArrivalWindows, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HomeScreenDao_Impl homeScreenDao_Impl = HomeScreenDao_Impl.this;
            boolean z = this.$next;
            List<DBToggleArrivalWindows> list = this.$toggleArrivalWindows;
            this.label = 1;
            Object objSaveArrivalWindows = HomeScreenDao_Impl.super.saveArrivalWindows(z, list, this);
            return objSaveArrivalWindows == coroutine_suspended ? coroutine_suspended : objSaveArrivalWindows;
        }

        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HomeScreenDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__dBArrivalWindowTypeConverter = new DBArrivalWindowTypeConverter();
        this.__dBToggleArrivalWindowTypeConverter = new DBToggleArrivalWindowTypeConverter();
        this.__dBAvailabilityMediaConverter = new DBAvailabilityMediaConverter();
        this.__db = f0Var;
        this.__insertAdapterOfDBToggleArrivalWindows = new j<DBToggleArrivalWindows>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `mobile_order_arrival_windows` (`id`,`locationId`,`arrivalWindows`,`type`,`updatedAt`,`media`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, DBToggleArrivalWindows entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getId());
                statement.U0(2, entity.getLocationId());
                statement.U0(3, HomeScreenDao_Impl.this.__dBArrivalWindowTypeConverter.fromDBArrivalWindowItemListToString(entity.getArrivalWindows()));
                statement.U0(4, HomeScreenDao_Impl.this.__dBToggleArrivalWindowTypeConverter.fromDBToggleArrivalWindowsType(entity.getType()));
                statement.f(5, entity.getUpdatedAt());
                String strFromDBAvailabilityMediaToString = HomeScreenDao_Impl.this.__dBAvailabilityMediaConverter.fromDBAvailabilityMediaToString(entity.getMedia());
                if (strFromDBAvailabilityMediaToString == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strFromDBAvailabilityMediaToString);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int cleanArrivalWindows$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.B0();
            return n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteArrivalWindows$lambda$0(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            dVarD0.B0();
            return n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getArrivalWindows$lambda$0(String str, String str2, HomeScreenDao_Impl homeScreenDao_Impl, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            int iD = o.d(dVarD0, "id");
            int iD2 = o.d(dVarD0, "locationId");
            int iD3 = o.d(dVarD0, "arrivalWindows");
            int iD4 = o.d(dVarD0, "type");
            int iD5 = o.d(dVarD0, "updatedAt");
            int iD6 = o.d(dVarD0, "media");
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i = (int) dVarD0.getLong(iD);
                String strR1 = dVarD0.R1(iD2);
                List<DBArrivalWindow> dBArrivalWindowItemListFromString = homeScreenDao_Impl.__dBArrivalWindowTypeConverter.toDBArrivalWindowItemListFromString(dVarD0.R1(iD3));
                DBToggleArrivalWindowsType dBToggleArrivalWindowsType = homeScreenDao_Impl.__dBToggleArrivalWindowTypeConverter.toDBToggleArrivalWindowsType(dVarD0.R1(iD4));
                long j = dVarD0.getLong(iD5);
                String strR2 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                arrayList.add(new DBToggleArrivalWindows(i, strR1, dBArrivalWindowItemListFromString, dBToggleArrivalWindowsType, j, strR2 != null ? homeScreenDao_Impl.__dBAvailabilityMediaConverter.toDBAvailabilityMediaFromString(strR2) : null));
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List insertArrivalWindows$lambda$0(HomeScreenDao_Impl homeScreenDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return homeScreenDao_Impl.__insertAdapterOfDBToggleArrivalWindows.insertAndReturnIdsList(bVar, list);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object cleanArrivalWindows(@NotNull Continuation<? super Integer> continuation) {
        final String str = "DELETE FROM mobile_order_arrival_windows";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.a
            public final Object invoke(Object obj) {
                return Integer.valueOf(HomeScreenDao_Impl.cleanArrivalWindows$lambda$0(str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object deleteArrivalWindows(@NotNull final String str, @NotNull Continuation<? super Integer> continuation) {
        final String str2 = "DELETE FROM mobile_order_arrival_windows WHERE type = ?";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.c
            public final Object invoke(Object obj) {
                return Integer.valueOf(HomeScreenDao_Impl.deleteArrivalWindows$lambda$0(str2, str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object getArrivalWindows(@NotNull final String str, @NotNull Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        final String str2 = "SELECT * FROM mobile_order_arrival_windows WHERE type = ?";
        return m9.c.g(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.d
            public final Object invoke(Object obj) {
                return HomeScreenDao_Impl.getArrivalWindows$lambda$0(str2, str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object getToggleArrivalWindows(boolean z, @NotNull Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        return m9.c.f(this.__db, new AnonymousClass2(z, null), continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object insertArrivalWindows(@NotNull final List<DBToggleArrivalWindows> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.b
            public final Object invoke(Object obj) {
                return HomeScreenDao_Impl.insertArrivalWindows$lambda$0(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao
    @Nullable
    public Object saveArrivalWindows(boolean z, @NotNull List<DBToggleArrivalWindows> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.f(this.__db, new C00312(z, list, null), continuation);
    }
}
