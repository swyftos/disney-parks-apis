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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/l;", "Lmw/h;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsw/i;", "fastPassItemEntity", C4Constants.LogDomain.DEFAULT, "a", "(Lsw/i;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfFastPassItemEntity", "Landroidx/room/j;", "Companion", "b", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class l implements mw.h {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final androidx.room.f0 __db;
    private final androidx.room.j<sw.i> __insertAdapterOfFastPassItemEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/l$a", "Landroidx/room/j;", "Lsw/i;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/i;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.j<sw.i> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, sw.i entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.h());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strD = com.disney.wdpro.itinerary_cache.model.util.i.d(entity.i());
            if (strD == null) {
                statement.p(2);
            } else {
                statement.S0(2, strD);
            }
            String strA = com.disney.wdpro.itinerary_cache.model.util.i.a(entity.q());
            if (strA == null) {
                statement.p(3);
            } else {
                statement.S0(3, strA);
            }
            String strC = com.disney.wdpro.itinerary_cache.model.util.i.c(entity.r());
            if (strC == null) {
                statement.p(4);
            } else {
                statement.S0(4, strC);
            }
            statement.d(5, entity.u() ? 1L : 0L);
            statement.d(6, entity.y() ? 1L : 0L);
            statement.d(7, entity.z() ? 1L : 0L);
            statement.d(8, entity.x() ? 1L : 0L);
            statement.d(9, entity.s() ? 1L : 0L);
            String strH = com.disney.wdpro.itinerary_cache.model.util.d.h(entity.g());
            if (strH == null) {
                statement.p(10);
            } else {
                statement.S0(10, strH);
            }
            String strK = entity.k();
            if (strK == null) {
                statement.p(11);
            } else {
                statement.S0(11, strK);
            }
            String strL = entity.l();
            if (strL == null) {
                statement.p(12);
            } else {
                statement.S0(12, strL);
            }
            statement.d(13, entity.t() ? 1L : 0L);
            String strD2 = entity.d();
            if (strD2 == null) {
                statement.p(14);
            } else {
                statement.S0(14, strD2);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.p(15);
            } else {
                statement.S0(15, strE);
            }
            String strB = entity.b();
            if (strB == null) {
                statement.p(16);
            } else {
                statement.S0(16, strB);
            }
            String strC2 = entity.c();
            if (strC2 == null) {
                statement.p(17);
            } else {
                statement.S0(17, strC2);
            }
            String strO = entity.o();
            if (strO == null) {
                statement.p(18);
            } else {
                statement.S0(18, strO);
            }
            String strJ2 = entity.j();
            if (strJ2 == null) {
                statement.p(19);
            } else {
                statement.S0(19, strJ2);
            }
            String strP = entity.p();
            if (strP == null) {
                statement.p(20);
            } else {
                statement.S0(20, strP);
            }
            statement.d(21, entity.w() ? 1L : 0L);
            statement.d(22, entity.v() ? 1L : 0L);
            statement.d(23, entity.A() ? 1L : 0L);
            String strA2 = com.disney.wdpro.itinerary_cache.model.util.d.a(entity.a());
            if (strA2 == null) {
                statement.p(24);
            } else {
                statement.S0(24, strA2);
            }
            statement.d(25, entity.f() ? 1L : 0L);
            String strB2 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.n());
            if (strB2 == null) {
                statement.p(26);
            } else {
                statement.S0(26, strB2);
            }
            String strB3 = com.disney.wdpro.itinerary_cache.model.util.d.b(entity.m());
            if (strB3 == null) {
                statement.p(27);
            } else {
                statement.S0(27, strB3);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `fast_pass_item` (`itinerary_id`,`kind`,`status`,`sub_type`,`all_day`,`multiple_experiencies`,`multiple_locations`,`multi_day`,`multiple_parks`,`guests_with_redemptions_remaining`,`productName`,`reservation_type`,`override_times`,`displayStartDate`,`displayStartTime`,`displayEndDate`,`displayEndTime`,`showStartTime`,`operationalDay`,`slot`,`modifiable`,`cancellable`,`recommendation`,`assets`,`experience_ends_before_park_close`,`show_start_date_time`,`show_end_date_time`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.itinerary_cache.domain.interactor.l$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/l$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public l(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfFastPassItemEntity = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(l lVar, sw.i iVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        lVar.__insertAdapterOfFastPassItemEntity.insert(bVar, iVar);
        return Unit.INSTANCE;
    }

    @Override // mw.h
    public void a(final sw.i fastPassItemEntity) {
        f9.c.e(this.__db, false, true, new Function1() { // from class: mw.i
            public final Object invoke(Object obj) {
                return com.disney.wdpro.itinerary_cache.domain.interactor.l.c(this.a, fastPassItemEntity, (j9.b) obj);
            }
        });
    }
}
