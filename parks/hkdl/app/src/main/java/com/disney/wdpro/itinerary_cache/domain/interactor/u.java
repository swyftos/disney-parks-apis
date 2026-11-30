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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/u;", "Lmw/n;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/l;", "guestEntities", C4Constants.LogDomain.DEFAULT, "b", "(Lsw/l;)V", "Lsw/m;", "guestIdentifierEntities", "c", "(Lsw/m;)V", "Lsw/n;", "guestRelationshipEntity", "a", "(Lsw/n;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfGuestEntity", "Landroidx/room/j;", "__insertAdapterOfGuestIdentifierEntity", "__insertAdapterOfGuestRelationshipEntity", "Companion", "d", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class u implements mw.n {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.l> __insertAdapterOfGuestEntity;
    private final androidx.room.j<sw.m> __insertAdapterOfGuestIdentifierEntity;
    private final androidx.room.j<sw.n> __insertAdapterOfGuestRelationshipEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/u$a", "Landroidx/room/j;", "Lsw/l;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/l;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.l> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.l entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.s());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strR = entity.r();
            if (strR == null) {
                statement.p(2);
            } else {
                statement.S0(2, strR);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.q());
            if (strJ2 == null) {
                statement.p(3);
            } else {
                statement.S0(3, strJ2);
            }
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.m());
            if (strJ3 == null) {
                statement.p(4);
            } else {
                statement.S0(4, strJ3);
            }
            String strJ4 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.c());
            if (strJ4 == null) {
                statement.p(5);
            } else {
                statement.S0(5, strJ4);
            }
            String strP = entity.p();
            if (strP == null) {
                statement.p(6);
            } else {
                statement.S0(6, strP);
            }
            String strJ5 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.g());
            if (strJ5 == null) {
                statement.p(7);
            } else {
                statement.S0(7, strJ5);
            }
            String strJ6 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.n());
            if (strJ6 == null) {
                statement.p(8);
            } else {
                statement.S0(8, strJ6);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.p(9);
            } else {
                statement.S0(9, strE);
            }
            String strK = entity.k();
            if (strK == null) {
                statement.p(10);
            } else {
                statement.S0(10, strK);
            }
            String strJ7 = entity.j();
            if (strJ7 == null) {
                statement.p(11);
            } else {
                statement.S0(11, strJ7);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.h.a(entity.a());
            if (strA == null) {
                statement.p(12);
            } else {
                statement.S0(12, strA);
            }
            String strD = com.disney.wdpro.itinerary_cache.model.util.h.d(entity.h());
            if (strD == null) {
                statement.p(13);
            } else {
                statement.S0(13, strD);
            }
            String strI = entity.i();
            if (strI == null) {
                statement.p(14);
            } else {
                statement.S0(14, strI);
            }
            statement.d(15, entity.b());
            String strL = entity.l();
            if (strL == null) {
                statement.p(16);
            } else {
                statement.S0(16, strL);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.h.b(entity.d());
            if (strB == null) {
                statement.p(17);
            } else {
                statement.S0(17, strB);
            }
            String strC = com.disney.wdpro.itinerary_cache.model.util.h.c(entity.f());
            if (strC == null) {
                statement.p(18);
            } else {
                statement.S0(18, strC);
            }
            String strE2 = com.disney.wdpro.itinerary_cache.model.util.h.e(entity.o());
            if (strE2 == null) {
                statement.p(19);
            } else {
                statement.S0(19, strE2);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `guest` (`id`,`user_swid`,`swid`,`guid`,`age_group`,`profile_href`,`first_name`,`last_name`,`avatar_id`,`guest_id`,`group_id`,`access_classification`,`group_classification`,`group_classification_description`,`age`,`guest_type`,`avatar`,`emails`,`phones`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/u$b", "Landroidx/room/j;", "Lsw/m;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/m;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends androidx.room.j<sw.m> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.m entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.a());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strC = entity.c();
            Intrinsics.checkNotNullExpressionValue(strC, "getValue(...)");
            statement.S0(2, strC);
            String strB = entity.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getType(...)");
            statement.S0(3, strB);
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `guest_identifier` (`guest_id`,`value`,`type`) VALUES (?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/u$c", "Landroidx/room/j;", "Lsw/n;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/n;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c extends androidx.room.j<sw.n> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.n entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.a());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strB = entity.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getRelationship(...)");
            statement.S0(2, strB);
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `guest_relationship` (`guest_id`,`relationship`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.u$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/u$d;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public u(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfGuestEntity = new a();
        this.__insertAdapterOfGuestIdentifierEntity = new b();
        this.__insertAdapterOfGuestRelationshipEntity = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(u uVar, sw.m mVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        uVar.__insertAdapterOfGuestIdentifierEntity.insert(bVar, mVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(u uVar, sw.n nVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        uVar.__insertAdapterOfGuestRelationshipEntity.insert(bVar, nVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(u uVar, sw.l lVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        uVar.__insertAdapterOfGuestEntity.insert(bVar, lVar);
        return Unit.INSTANCE;
    }

    @Override // mw.n
    public void a(final sw.n guestRelationshipEntity) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.p
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.u.h(this.a, guestRelationshipEntity, (j9.b) obj);
            }
        });
    }

    @Override // mw.n
    public void b(final sw.l guestEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.o
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.u.i(this.a, guestEntities, (j9.b) obj);
            }
        });
    }

    @Override // mw.n
    public void c(final sw.m guestIdentifierEntities) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.q
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.u.g(this.a, guestIdentifierEntities, (j9.b) obj);
            }
        });
    }
}
