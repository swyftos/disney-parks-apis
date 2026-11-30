package com.disney.wdpro.lambdareportinglib.repository.db;

import androidx.room.f0;
import gz.AnalyticEvent;
import gz.AnalyticEventBatchUpdate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import m9.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/j;", "Lcom/disney/wdpro/lambdareportinglib/repository/db/b;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lgz/c;", "_value", "", "o", "(Lgz/c;)Ljava/lang/String;", "p", "(Ljava/lang/String;)Lgz/c;", "Lgz/a;", "analyticEvent", "", "a", "(Lgz/a;)J", "", "Lgz/b;", "batch", "", "e", "(Ljava/util/List;)V", "batchID", "b", "(Ljava/lang/String;)Ljava/util/List;", "id", "f", "(J)V", "eventID", "uploadState", "g", "(JLgz/c;)V", "batchId", "c", "(Ljava/lang/String;)V", "d", "(Ljava/lang/String;Lgz/c;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfAnalyticEvent", "Landroidx/room/j;", "Landroidx/room/h;", "__updateAdapterOfAnalyticEventBatchUpdateAsAnalyticEvent", "Landroidx/room/h;", "Companion", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements com.disney.wdpro.lambdareportinglib.repository.db.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.j<AnalyticEvent> __insertAdapterOfAnalyticEvent;

    @NotNull
    private final androidx.room.h<AnalyticEventBatchUpdate> __updateAdapterOfAnalyticEventBatchUpdateAsAnalyticEvent;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/lambdareportinglib/repository/db/j$a", "Landroidx/room/j;", "Lgz/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lgz/a;)V", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends androidx.room.j<AnalyticEvent> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, AnalyticEvent entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getEventId());
            statement.f(2, entity.getEventTime());
            statement.R0(3, entity.getBatchId());
            statement.R0(4, j.this.o(entity.getUploadState()));
            statement.R0(5, entity.getPayload());
        }

        protected String createQuery() {
            return "INSERT OR ABORT INTO `analytics` (`eventId`,`eventTime`,`batchId`,`uploadState`,`payload`) VALUES (nullif(?, 0),?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/lambdareportinglib/repository/db/j$b", "Landroidx/room/h;", "Lgz/b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lgz/b;)V", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.room.h<AnalyticEventBatchUpdate> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, AnalyticEventBatchUpdate entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getEventId());
            statement.R0(2, entity.getBatchId());
            statement.R0(3, j.this.o(entity.getUploadState()));
            statement.f(4, entity.getEventId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `analytics` SET `eventId` = ?,`batchId` = ?,`uploadState` = ? WHERE `eventId` = ?";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.lambdareportinglib.repository.db.j$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/j$c;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[gz.c.values().length];
            try {
                iArr[gz.c.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gz.c.SERVICE_BAD_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gz.c.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public j(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfAnalyticEvent = new a();
        this.__updateAdapterOfAnalyticEventBatchUpdateAsAnalyticEvent = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String o(gz.c _value) throws NoWhenBranchMatchedException {
        int i = d.$EnumSwitchMapping$0[_value.ordinal()];
        if (i == 1) {
            return "PENDING";
        }
        if (i == 2) {
            return "SERVICE_BAD_REQUEST";
        }
        if (i == 3) {
            return "FAILED";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final gz.c p(String _value) {
        int iHashCode = _value.hashCode();
        if (iHashCode != -330897045) {
            if (iHashCode != 35394935) {
                if (iHashCode == 2066319421 && _value.equals("FAILED")) {
                    return gz.c.FAILED;
                }
            } else if (_value.equals("PENDING")) {
                return gz.c.PENDING;
            }
        } else if (_value.equals("SERVICE_BAD_REQUEST")) {
            return gz.c.SERVICE_BAD_REQUEST;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, long j, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, j);
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List t(String str, String str2, j jVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, "eventId");
            int iD2 = o.d(dVarC0, "eventTime");
            int iD3 = o.d(dVarC0, "batchId");
            int iD4 = o.d(dVarC0, "uploadState");
            int iD5 = o.d(dVarC0, "payload");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                arrayList.add(new AnalyticEvent(dVarC0.getLong(iD), dVarC0.getLong(iD2), dVarC0.L1(iD3), jVar.p(dVarC0.L1(iD4)), dVarC0.L1(iD5)));
            }
            dVarC0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(j jVar, AnalyticEvent analyticEvent, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfAnalyticEvent.insertAndReturnId(bVar, analyticEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String str, j jVar, gz.c cVar, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, jVar.o(cVar));
            dVarC0.R0(2, str2);
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(j jVar, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        jVar.__updateAdapterOfAnalyticEventBatchUpdateAsAnalyticEvent.handleMultiple(bVar, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(String str, j jVar, gz.c cVar, long j, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, jVar.o(cVar));
            dVarC0.f(2, j);
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public long a(@NotNull final AnalyticEvent analyticEvent) {
        Intrinsics.checkNotNullParameter(analyticEvent, "analyticEvent");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.h
            public final Object invoke(Object obj) {
                return Long.valueOf(j.u(this.a, analyticEvent, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    @NotNull
    public List<AnalyticEvent> b(@NotNull final String batchID) {
        Intrinsics.checkNotNullParameter(batchID, "batchID");
        final String str = "SELECT * FROM analytics WHERE batchId = ?";
        return (List) m9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.f
            public final Object invoke(Object obj) {
                return j.t(str, batchID, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public void c(@NotNull final String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        final String str = "DELETE FROM analytics WHERE batchId = ?";
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.c
            public final Object invoke(Object obj) {
                return j.r(str, batchId, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public void d(@NotNull final String batchID, @NotNull final gz.c uploadState) {
        Intrinsics.checkNotNullParameter(batchID, "batchID");
        Intrinsics.checkNotNullParameter(uploadState, "uploadState");
        final String str = "UPDATE analytics SET uploadState = ? WHERE batchId =?";
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.d
            public final Object invoke(Object obj) {
                return j.v(str, this, uploadState, batchID, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public void e(@NotNull final List<AnalyticEventBatchUpdate> batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.e
            public final Object invoke(Object obj) {
                return j.w(this.a, batch, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public void f(final long id) {
        final String str = "DELETE FROM analytics WHERE eventId = ?";
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.g
            public final Object invoke(Object obj) {
                return j.s(str, id, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.lambdareportinglib.repository.db.b
    public void g(final long eventID, @NotNull final gz.c uploadState) {
        Intrinsics.checkNotNullParameter(uploadState, "uploadState");
        final String str = "UPDATE analytics SET uploadState =? WHERE eventId =?";
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.lambdareportinglib.repository.db.i
            public final Object invoke(Object obj) {
                return j.x(str, this, uploadState, eventID, (q9.b) obj);
            }
        });
    }
}
