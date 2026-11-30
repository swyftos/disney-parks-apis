package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/e;", "Lmw/c;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/f;", "resortItemEntities", C4Constants.LogDomain.DEFAULT, "b", "(Lsw/f;)V", "Lsw/e;", "accommodationEntities", "a", "(Lsw/e;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDlrResortItemEntity", "Landroidx/room/j;", "__insertAdapterOfDlrAccommodationEntity", "Companion", "c", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class e implements mw.c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.e> __insertAdapterOfDlrAccommodationEntity;
    private final androidx.room.j<sw.f> __insertAdapterOfDlrResortItemEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/e$a", "Landroidx/room/j;", "Lsw/f;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/f;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.f> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.f entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.c());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.a());
            if (strJ2 == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ2);
            }
            statement.d(3, entity.b() ? 1L : 0L);
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.e());
            if (strJ3 == null) {
                statement.p(4);
            } else {
                statement.S0(4, strJ3);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.f.a(entity.d());
            if (strA == null) {
                statement.p(5);
            } else {
                statement.S0(5, strA);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `dlr_resort_item` (`itinerary_id`,`confirmation_number`,`external_confirmation_number`,`reservation_number`,`olci_eligibility`) VALUES (?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/e$b", "Landroidx/room/j;", "Lsw/e;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/e;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends androidx.room.j<sw.e> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.e entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.e());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.f());
            if (strJ2 == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ2);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.b.a(entity.j());
            if (strA == null) {
                statement.p(3);
            } else {
                statement.S0(3, strA);
            }
            String strG = entity.g();
            if (strG == null) {
                statement.p(4);
            } else {
                statement.S0(4, strG);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.a());
            if (strB == null) {
                statement.p(5);
            } else {
                statement.S0(5, strB);
            }
            String strB2 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.c());
            if (strB2 == null) {
                statement.p(6);
            } else {
                statement.S0(6, strB2);
            }
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.d());
            if (strJ3 == null) {
                statement.p(7);
            } else {
                statement.S0(7, strJ3);
            }
            String strH = entity.h();
            if (strH == null) {
                statement.p(8);
            } else {
                statement.S0(8, strH);
            }
            String strA2 = com.disney.wdpro.itinerary_cache.model.util.e.a(entity.i());
            if (strA2 == null) {
                statement.p(9);
            } else {
                statement.S0(9, strA2);
            }
            String strB3 = com.disney.wdpro.itinerary_cache.model.util.e.b(entity.k());
            if (strB3 == null) {
                statement.p(10);
            } else {
                statement.S0(10, strB3);
            }
            String strJ4 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
            if (strJ4 == null) {
                statement.p(11);
            } else {
                statement.S0(11, strJ4);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `dlr_accommodation` (`id`,`itinerary_id`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`stay_length`,`code`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.e$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/e$c;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public e(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDlrResortItemEntity = new a();
        this.__insertAdapterOfDlrAccommodationEntity = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, sw.e eVar2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        eVar.__insertAdapterOfDlrAccommodationEntity.insert(bVar, eVar2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, sw.f fVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        eVar.__insertAdapterOfDlrResortItemEntity.insert(bVar, fVar);
        return Unit.INSTANCE;
    }

    @Override // mw.c
    public void a(final sw.e accommodationEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.d
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.e.e(this.a, accommodationEntities, (j9.b) obj);
            }
        });
    }

    @Override // mw.c
    public void b(final sw.f resortItemEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.e
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.e.f(this.a, resortItemEntities, (j9.b) obj);
            }
        });
    }
}
