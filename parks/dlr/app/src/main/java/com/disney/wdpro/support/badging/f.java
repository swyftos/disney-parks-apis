package com.disney.wdpro.support.badging;

import androidx.lifecycle.m0;
import androidx.room.f0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/badging/f;", "Lcom/disney/wdpro/support/badging/b;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/support/badging/h;", "badgeCounterEntity", "", "b", "(Lcom/disney/wdpro/support/badging/h;)V", "", "subscriber", "Landroidx/lifecycle/m0;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "c", "(Ljava/lang/String;)Lcom/disney/wdpro/support/badging/h;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfBadgeCounterEntity", "Landroidx/room/j;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements b {

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.j<h> __insertAdapterOfBadgeCounterEntity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/support/badging/f$a", "Landroidx/room/j;", "Lcom/disney/wdpro/support/badging/h;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lcom/disney/wdpro/support/badging/h;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends androidx.room.j<h> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, h entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getSubscriber());
            statement.f(2, entity.getMessages());
            String badgeMessageString = entity.getBadgeMessageString();
            if (badgeMessageString == null) {
                statement.h(3);
            } else {
                statement.U0(3, badgeMessageString);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `badge_counter` (`subscriber`,`messages`,`badgeMessageString`) VALUES (?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.badging.f$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/badging/f$b;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public f(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfBadgeCounterEntity = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            int iD = m9.o.d(dVarD0, "subscriber");
            int iD2 = m9.o.d(dVarD0, "messages");
            int iD3 = m9.o.d(dVarD0, "badgeMessageString");
            h hVar = null;
            String strR1 = null;
            if (dVarD0.B0()) {
                String strR2 = dVarD0.R1(iD);
                int i = (int) dVarD0.getLong(iD2);
                if (!dVarD0.isNull(iD3)) {
                    strR1 = dVarD0.R1(iD3);
                }
                hVar = new h(strR2, i, strR1);
            }
            return hVar;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h h(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            int iD = m9.o.d(dVarD0, "subscriber");
            int iD2 = m9.o.d(dVarD0, "messages");
            int iD3 = m9.o.d(dVarD0, "badgeMessageString");
            h hVar = null;
            String strR1 = null;
            if (dVarD0.B0()) {
                String strR2 = dVarD0.R1(iD);
                int i = (int) dVarD0.getLong(iD2);
                if (!dVarD0.isNull(iD3)) {
                    strR1 = dVarD0.R1(iD3);
                }
                hVar = new h(strR2, i, strR1);
            }
            return hVar;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(f fVar, h hVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        fVar.__insertAdapterOfBadgeCounterEntity.insert(bVar, hVar);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.support.badging.b
    @NotNull
    public m0<h> a(@NotNull final String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final String str = "SELECT * FROM badge_counter WHERE subscriber = ?";
        return this.__db.getInvalidationTracker().n(new String[]{"badge_counter"}, false, new Function1() { // from class: com.disney.wdpro.support.badging.e
            public final Object invoke(Object obj) {
                return f.h(str, subscriber, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.badging.b
    public void b(@NotNull final h badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterEntity, "badgeCounterEntity");
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.support.badging.c
            public final Object invoke(Object obj) {
                return f.i(this.a, badgeCounterEntity, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.badging.b
    @Nullable
    public h c(@NotNull final String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final String str = "SELECT * FROM badge_counter WHERE subscriber = ?";
        return (h) m9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.support.badging.d
            public final Object invoke(Object obj) {
                return f.g(str, subscriber, (q9.b) obj);
            }
        });
    }
}
