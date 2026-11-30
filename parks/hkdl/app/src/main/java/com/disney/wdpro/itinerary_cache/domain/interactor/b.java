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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/b;", "Lmw/a;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/d;", "diningItemEntity", C4Constants.LogDomain.DEFAULT, "a", "(Lsw/d;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDiningItemEntity", "Landroidx/room/j;", "Companion", "b", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b implements mw.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.d> __insertAdapterOfDiningItemEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/b$a", "Landroidx/room/j;", "Lsw/d;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/d;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.d> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.d entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.g());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.b());
            if (strJ2 == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ2);
            }
            String strH = entity.h();
            if (strH == null) {
                statement.p(3);
            } else {
                statement.S0(3, strH);
            }
            statement.d(4, entity.k() ? 1L : 0L);
            String strG = com.disney.wdpro.itinerary_cache.model.util.d.g(entity.e());
            if (strG == null) {
                statement.p(5);
            } else {
                statement.S0(5, strG);
            }
            String strG2 = com.disney.wdpro.itinerary_cache.model.util.d.g(entity.f());
            if (strG2 == null) {
                statement.p(6);
            } else {
                statement.S0(6, strG2);
            }
            String strD = entity.d();
            if (strD == null) {
                statement.p(7);
            } else {
                statement.S0(7, strD);
            }
            String strC = com.disney.wdpro.itinerary_cache.model.util.d.c(entity.c());
            if (strC == null) {
                statement.p(8);
            } else {
                statement.S0(8, strC);
            }
            String strF = com.disney.wdpro.itinerary_cache.model.util.i.f(entity.j());
            if (strF == null) {
                statement.p(9);
            } else {
                statement.S0(9, strF);
            }
            String strB = com.disney.wdpro.itinerary_cache.model.util.i.b(entity.a());
            if (strB == null) {
                statement.p(10);
            } else {
                statement.S0(10, strB);
            }
            String strE = com.disney.wdpro.itinerary_cache.model.util.i.e(entity.i());
            if (strE == null) {
                statement.p(11);
            } else {
                statement.S0(11, strE);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `dining_item` (`itinerary_id`,`confirmation_number`,`meal_period`,`credit_card_guaranteed`,`allergies`,`special_request`,`dining_asset`,`dining_addons`,`specialRequests`,`allergies_list`,`prepaid`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/b$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public b(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDiningItemEntity = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(b bVar, sw.d dVar, j9.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar2, "_connection");
        bVar.__insertAdapterOfDiningItemEntity.insert(bVar2, dVar);
        return Unit.INSTANCE;
    }

    @Override // mw.a
    public void a(final sw.d diningItemEntity) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.b
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.b.c(this.a, diningItemEntity, (j9.b) obj);
            }
        });
    }
}
