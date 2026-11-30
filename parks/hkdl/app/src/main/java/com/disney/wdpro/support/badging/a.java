package com.disney.wdpro.support.badging;

import androidx.lifecycle.m0;
import androidx.room.f0;
import androidx.room.j;
import f9.c;
import f9.o;
import j9.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import q70.b;
import q70.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/badging/a;", "Lq70/b;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq70/g;", "badgeCounterEntity", "", "b", "(Lq70/g;)V", "", "subscriber", "Landroidx/lifecycle/m0;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "c", "(Ljava/lang/String;)Lq70/g;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfBadgeCounterEntity", "Landroidx/room/j;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {
    private final f0 __db;
    private final j<g> __insertAdapterOfBadgeCounterEntity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.badging.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/support/badging/a$a", "Landroidx/room/j;", "Lq70/g;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lq70/g;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0009a extends j<g> {
        C0009a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(d statement, g entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getSubscriber());
            statement.d(2, entity.getMessages());
            String badgeMessageString = entity.getBadgeMessageString();
            if (badgeMessageString == null) {
                statement.p(3);
            } else {
                statement.S0(3, badgeMessageString);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `badge_counter` (`subscriber`,`messages`,`badgeMessageString`) VALUES (?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.badging.a$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/badging/a$b;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public a(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfBadgeCounterEntity = new C0009a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g g(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = o.d(dVarD0, "subscriber");
            int iD2 = o.d(dVarD0, "messages");
            int iD3 = o.d(dVarD0, "badgeMessageString");
            g gVar = null;
            String strV1 = null;
            if (dVarD0.B0()) {
                String strV2 = dVarD0.V1(iD);
                int i = (int) dVarD0.getLong(iD2);
                if (!dVarD0.isNull(iD3)) {
                    strV1 = dVarD0.V1(iD3);
                }
                gVar = new g(strV2, i, strV1);
            }
            return gVar;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g h(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = o.d(dVarD0, "subscriber");
            int iD2 = o.d(dVarD0, "messages");
            int iD3 = o.d(dVarD0, "badgeMessageString");
            g gVar = null;
            String strV1 = null;
            if (dVarD0.B0()) {
                String strV2 = dVarD0.V1(iD);
                int i = (int) dVarD0.getLong(iD2);
                if (!dVarD0.isNull(iD3)) {
                    strV1 = dVarD0.V1(iD3);
                }
                gVar = new g(strV2, i, strV1);
            }
            return gVar;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(a aVar, g gVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        aVar.__insertAdapterOfBadgeCounterEntity.insert(bVar, gVar);
        return Unit.INSTANCE;
    }

    @Override // q70.b
    public m0<g> a(final String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final String str = "SELECT * FROM badge_counter WHERE subscriber = ?";
        return this.__db.getInvalidationTracker().n(new String[]{"badge_counter"}, false, new Function1() { // from class: q70.e
            public final Object invoke(Object obj) {
                return com.disney.wdpro.support.badging.a.h(str, subscriber, (j9.b) obj);
            }
        });
    }

    @Override // q70.b
    public void b(final g badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterEntity, "badgeCounterEntity");
        c.e(this.__db, false, true, new Function1() { // from class: q70.c
            public final Object invoke(Object obj) {
                return com.disney.wdpro.support.badging.a.i(this.a, badgeCounterEntity, (j9.b) obj);
            }
        });
    }

    @Override // q70.b
    public g c(final String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final String str = "SELECT * FROM badge_counter WHERE subscriber = ?";
        return (g) c.e(this.__db, true, false, new Function1() { // from class: q70.d
            public final Object invoke(Object obj) {
                return com.disney.wdpro.support.badging.a.g(str, subscriber, (j9.b) obj);
            }
        });
    }
}
