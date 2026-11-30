package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u001b\u001a\u00020\b2\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/w;", "Lmw/u;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/r;", "itineraryItemEntities", C4Constants.LogDomain.DEFAULT, "b", "(Lsw/r;)V", "Lsw/p;", "itineraryGuestEntities", C4Constants.LogDomain.DEFAULT, "d", "(Lsw/p;)J", "Lsw/q;", "list", "a", "(Lsw/q;)V", C4Constants.LogDomain.DEFAULT, "Luw/f;", MethodChannelParams.IDS, "Lsw/g;", "entityStatus", "Ljava/util/Date;", "lastUpdate", "c", "(Ljava/util/List;Lsw/g;Ljava/util/Date;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfItineraryItemEntity", "Landroidx/room/j;", "__insertAdapterOfItineraryGuestEntity", "__insertAdapterOfItineraryGuestRoleEntity", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class w implements mw.u {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.p> __insertAdapterOfItineraryGuestEntity;
    private final androidx.room.j<sw.q> __insertAdapterOfItineraryGuestRoleEntity;
    private final androidx.room.j<sw.r> __insertAdapterOfItineraryItemEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/w$a", "Landroidx/room/j;", "Lsw/r;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/r;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.r> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.r entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.d());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.k());
            if (strJ2 == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ2);
            }
            String strD = com.disney.wdpro.itinerary_cache.model.util.d.d(entity.c());
            if (strD == null) {
                statement.p(3);
            } else {
                statement.S0(3, strD);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.e());
            if (strB == null) {
                statement.p(4);
            } else {
                statement.S0(4, strB);
            }
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.g());
            if (strJ3 == null) {
                statement.p(5);
            } else {
                statement.S0(5, strJ3);
            }
            String strJ4 = entity.j();
            if (strJ4 == null) {
                statement.p(6);
            } else {
                statement.S0(6, strJ4);
            }
            statement.d(7, entity.l() ? 1L : 0L);
            String strB2 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.i());
            if (strB2 == null) {
                statement.p(8);
            } else {
                statement.S0(8, strB2);
            }
            String strB3 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.b());
            if (strB3 == null) {
                statement.p(9);
            } else {
                statement.S0(9, strB3);
            }
            String strF = com.disney.wdpro.itinerary_cache.model.util.d.f(entity.h());
            if (strF == null) {
                statement.p(10);
            } else {
                statement.S0(10, strF);
            }
            String strA = entity.a();
            if (strA == null) {
                statement.p(11);
            } else {
                statement.S0(11, strA);
            }
            String strE = com.disney.wdpro.itinerary_cache.model.util.d.e(entity.f());
            if (strE == null) {
                statement.p(12);
            } else {
                statement.S0(12, strE);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `itinerary_item` (`id`,`user_swid`,`entity_status`,`last_update`,`owner_id`,`type`,`manageable`,`start_date_time`,`end_date_time`,`party_mix`,`asset`,`links`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/w$b", "Landroidx/room/j;", "Lsw/p;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/p;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends androidx.room.j<sw.p> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.p entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.d());
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.c());
            if (strJ == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.f());
            if (strJ2 == null) {
                statement.p(3);
            } else {
                statement.S0(3, strJ2);
            }
            statement.d(4, entity.m() ? 1L : 0L);
            String strH = com.disney.wdpro.itinerary_cache.model.util.d.h(entity.i());
            if (strH == null) {
                statement.p(5);
            } else {
                statement.S0(5, strH);
            }
            String strH2 = com.disney.wdpro.itinerary_cache.model.util.d.h(entity.j());
            if (strH2 == null) {
                statement.p(6);
            } else {
                statement.S0(6, strH2);
            }
            String strB = entity.b();
            if (strB == null) {
                statement.p(7);
            } else {
                statement.S0(7, strB);
            }
            String strH3 = entity.h();
            if (strH3 == null) {
                statement.p(8);
            } else {
                statement.S0(8, strH3);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.p(9);
            } else {
                statement.S0(9, strE);
            }
            String strG = entity.g();
            if (strG == null) {
                statement.p(10);
            } else {
                statement.S0(10, strG);
            }
            String strA = entity.a();
            if (strA == null) {
                statement.p(11);
            } else {
                statement.S0(11, strA);
            }
            statement.d(12, entity.l() ? 1L : 0L);
            statement.d(13, entity.k() ? 1L : 0L);
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `itinerary_guest` (`id`,`guest_id`,`itinerary_id`,`redeemable`,`redemptions_allowed`,`redemptions_remaining`,`entitlement_id`,`order_id`,`item_id`,`mep_serial_number`,`booking_id`,`modifiable`,`cancellable`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/w$c", "Landroidx/room/j;", "Lsw/q;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/q;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c extends androidx.room.j<sw.q> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.q entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.a());
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
            if (strJ == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `itinerary_guest_role` (`itinerary_guest_id`,`role`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.w$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/w$d;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public w(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfItineraryItemEntity = new a();
        this.__insertAdapterOfItineraryGuestEntity = new b();
        this.__insertAdapterOfItineraryGuestRoleEntity = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(w wVar, sw.r rVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        wVar.__insertAdapterOfItineraryItemEntity.insert(bVar, rVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(w wVar, sw.p pVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return wVar.__insertAdapterOfItineraryGuestEntity.insertAndReturnId(bVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(w wVar, sw.q qVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        wVar.__insertAdapterOfItineraryGuestRoleEntity.insert(bVar, qVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, sw.g gVar, Date date, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            String strD = com.disney.wdpro.itinerary_cache.model.util.d.d(gVar);
            if (strD == null) {
                dVarD0.p(1);
            } else {
                dVarD0.S0(1, strD);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.d.b(date);
            if (strB == null) {
                dVarD0.p(2);
            } else {
                dVarD0.S0(2, strB);
            }
            int i = 3;
            if (list == null) {
                dVarD0.p(3);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j((uw.f) it.next());
                    if (strJ == null) {
                        dVarD0.p(i);
                    } else {
                        dVarD0.S0(i, strJ);
                    }
                    i++;
                }
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    @Override // mw.u
    public void a(final sw.q list) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.x
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.w.k(this.a, list, (j9.b) obj);
            }
        });
    }

    @Override // mw.u
    public void b(final sw.r itineraryItemEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.w
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.w.i(this.a, itineraryItemEntities, (j9.b) obj);
            }
        });
    }

    @Override // mw.u
    public void c(final List<uw.f> ids, final sw.g entityStatus, final Date lastUpdate) {
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE itinerary_item SET entity_status = ");
        sb.append("?");
        sb.append(",last_update = ");
        sb.append("?");
        sb.append(" WHERE id in (");
        f9.s.a(sb, ids == null ? 1 : ids.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.v
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.w.l(string, entityStatus, lastUpdate, ids, (j9.b) obj);
            }
        });
    }

    @Override // mw.u
    public long d(final sw.p itineraryGuestEntities) {
        return ((Number) f9.c.e(this.__db, false, true, new Function1() { // from class: mw.y
            public final Object invoke(Object obj) {
                return Long.valueOf(com.disney.wdpro.itinerary_cache.domain.interactor.w.j(this.a, itineraryGuestEntities, (j9.b) obj));
            }
        })).longValue();
    }
}
