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
import mw.z1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/i1;", "Lmw/z1;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/z;", "resortItemEntities", C4Constants.LogDomain.DEFAULT, "b", "(Lsw/z;)V", "Lsw/a;", "accommodationEntities", "d", "(Lsw/a;)V", "Lsw/b;", "accommodationGuestEntities", C4Constants.LogDomain.DEFAULT, "c", "(Lsw/b;)J", "Lsw/c;", "accommodationGuestRoleEntities", "a", "(Lsw/c;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfResortItemEntity", "Landroidx/room/j;", "__insertAdapterOfAccommodationEntity", "__insertAdapterOfAccommodationGuestEntity", "__insertAdapterOfAccommodationGuestRoleEntity", "Companion", "e", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class i1 implements z1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.a> __insertAdapterOfAccommodationEntity;
    private final androidx.room.j<sw.b> __insertAdapterOfAccommodationGuestEntity;
    private final androidx.room.j<sw.c> __insertAdapterOfAccommodationGuestRoleEntity;
    private final androidx.room.j<sw.z> __insertAdapterOfResortItemEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/i1$a", "Landroidx/room/j;", "Lsw/z;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/z;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.z> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.z entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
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
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.d());
            if (strJ3 == null) {
                statement.p(3);
            } else {
                statement.S0(3, strJ3);
            }
            String strJ4 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.f());
            if (strJ4 == null) {
                statement.p(4);
            } else {
                statement.S0(4, strJ4);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.p(5);
            } else {
                statement.S0(5, strE);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.j.a(entity.c());
            if (strA == null) {
                statement.p(6);
            } else {
                statement.S0(6, strA);
            }
            statement.d(7, entity.g() ? 1L : 0L);
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `resort_item` (`itinerary_id`,`confirmation_number`,`reservation_number`,`travel_plan_id`,`status`,`olci_eligibility`,`waterpark_access_eligible`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/i1$b", "Landroidx/room/j;", "Lsw/a;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/a;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends androidx.room.j<sw.a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.a entity) {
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
            String strK = entity.k();
            if (strK == null) {
                statement.p(3);
            } else {
                statement.S0(3, strK);
            }
            String strL = entity.l();
            if (strL == null) {
                statement.p(4);
            } else {
                statement.S0(4, strL);
            }
            String strN = entity.n();
            if (strN == null) {
                statement.p(5);
            } else {
                statement.S0(5, strN);
            }
            String strG = entity.g();
            if (strG == null) {
                statement.p(6);
            } else {
                statement.S0(6, strG);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.a());
            if (strB == null) {
                statement.p(7);
            } else {
                statement.S0(7, strB);
            }
            String strB2 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.c());
            if (strB2 == null) {
                statement.p(8);
            } else {
                statement.S0(8, strB2);
            }
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.d());
            if (strJ3 == null) {
                statement.p(9);
            } else {
                statement.S0(9, strJ3);
            }
            String strJ4 = entity.j();
            if (strJ4 == null) {
                statement.p(10);
            } else {
                statement.S0(10, strJ4);
            }
            String strI = com.disney.wdpro.itinerary_cache.model.util.d.i(entity.m());
            if (strI == null) {
                statement.p(11);
            } else {
                statement.S0(11, strI);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.a.a(entity.h());
            if (strA == null) {
                statement.p(12);
            } else {
                statement.S0(12, strA);
            }
            String strF = com.disney.wdpro.itinerary_cache.model.util.d.f(entity.i());
            if (strF == null) {
                statement.p(13);
            } else {
                statement.S0(13, strF);
            }
            String strJ5 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
            if (strJ5 == null) {
                statement.p(14);
            } else {
                statement.S0(14, strJ5);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `accommodation` (`id`,`itinerary_id`,`resort_check_in_time`,`resort_check_out_time`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`package_entitlement`,`party_mix`,`code`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/i1$c", "Landroidx/room/j;", "Lsw/b;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/b;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c extends androidx.room.j<sw.b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.b entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.c());
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.a());
            if (strJ == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
            if (strJ2 == null) {
                statement.p(3);
            } else {
                statement.S0(3, strJ2);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `accommodation_guest` (`id`,`accommodation_id`,`guest_id`) VALUES (nullif(?, 0),?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/i1$d", "Landroidx/room/j;", "Lsw/c;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/c;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class d extends androidx.room.j<sw.c> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.a());
            String strB = entity.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getRole(...)");
            statement.S0(2, strB);
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `accommodation_guest_role` (`accommodation_guest_id`,`role`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.i1$e, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/i1$e;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public i1(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfResortItemEntity = new a();
        this.__insertAdapterOfAccommodationEntity = new b();
        this.__insertAdapterOfAccommodationGuestEntity = new c();
        this.__insertAdapterOfAccommodationGuestRoleEntity = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(i1 i1Var, sw.b bVar, j9.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar2, "_connection");
        return i1Var.__insertAdapterOfAccommodationGuestEntity.insertAndReturnId(bVar2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(i1 i1Var, sw.c cVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        i1Var.__insertAdapterOfAccommodationGuestRoleEntity.insert(bVar, cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(i1 i1Var, sw.a aVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        i1Var.__insertAdapterOfAccommodationEntity.insert(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(i1 i1Var, sw.z zVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        i1Var.__insertAdapterOfResortItemEntity.insert(bVar, zVar);
        return Unit.INSTANCE;
    }

    @Override // mw.z1
    public void a(final sw.c accommodationGuestRoleEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.c2
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.i1.j(this.a, accommodationGuestRoleEntities, (j9.b) obj);
            }
        });
    }

    @Override // mw.z1
    public void b(final sw.z resortItemEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.b2
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.i1.l(this.a, resortItemEntities, (j9.b) obj);
            }
        });
    }

    @Override // mw.z1
    public long c(final sw.b accommodationGuestEntities) {
        return ((Number) f9.c.e(this.__db, false, true, new Function1() { // from class: mw.a2
            public final Object invoke(Object obj) {
                return Long.valueOf(com.disney.wdpro.itinerary_cache.domain.interactor.i1.i(this.a, accommodationGuestEntities, (j9.b) obj));
            }
        })).longValue();
    }

    @Override // mw.z1
    public void d(final sw.a accommodationEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.d2
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.i1.k(this.a, accommodationEntities, (j9.b) obj);
            }
        });
    }
}
