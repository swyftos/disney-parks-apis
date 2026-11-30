package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m9.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.b;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001eJ/\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J1\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001f\u0010!J/\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b#\u0010%¨\u0006&"}, d2 = {"Landroidx/room/j;", "T", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", ResidentOffersDataFactory.EMPTY_STRING, "bind", "(Lq9/d;Ljava/lang/Object;)V", "Lq9/b;", "connection", "insert", "(Lq9/b;Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "entities", "(Lq9/b;[Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "(Lq9/b;Ljava/lang/Iterable;)V", ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnId", "(Lq9/b;Ljava/lang/Object;)J", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnIdsArray", "(Lq9/b;Ljava/util/Collection;)[J", "(Lq9/b;[Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Lq9/b;Ljava/util/Collection;)[Ljava/lang/Long;", "(Lq9/b;[Ljava/lang/Object;)[Ljava/lang/Long;", ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnIdsList", "(Lq9/b;[Ljava/lang/Object;)Ljava/util/List;", "(Lq9/b;Ljava/util/Collection;)Ljava/util/List;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntityInsertAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n13472#2,2:271\n1869#3,2:273\n*S KotlinDebug\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n*L\n229#1:271,2\n256#1:273,2\n*E\n"})
public abstract class j<T> {
    protected abstract void bind(@NotNull d statement, T entity);

    @NotNull
    protected abstract String createQuery();

    public final void insert(@NotNull b connection, @Nullable T entity) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return;
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            bind(dVarC0, entity);
            dVarC0.A0();
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    public final long insertAndReturnId(@NotNull b connection, @Nullable T entity) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return -1L;
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            bind(dVarC0, entity);
            dVarC0.A0();
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return n.a(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull b connection, @Nullable Collection<? extends T> entities) {
        long jA;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            int size = entities.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                Object objElementAt = CollectionsKt.elementAt(entities, i);
                if (objElementAt != null) {
                    bind(dVarC0, objElementAt);
                    dVarC0.A0();
                    dVarC0.reset();
                    jA = n.a(connection);
                } else {
                    jA = -1;
                }
                jArr[i] = jA;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull b connection, @Nullable Collection<? extends T> entities) {
        long jA;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i = 0; i < size; i++) {
                Object objElementAt = CollectionsKt.elementAt(entities, i);
                if (objElementAt != null) {
                    bind(dVarC0, objElementAt);
                    dVarC0.A0();
                    dVarC0.reset();
                    jA = n.a(connection);
                } else {
                    jA = -1;
                }
                lArr[i] = Long.valueOf(jA);
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull b connection, @Nullable T[] entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return CollectionsKt.emptyList();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        d dVarC0 = connection.C0(createQuery());
        try {
            for (T t : entities) {
                if (t != null) {
                    bind(dVarC0, t);
                    dVarC0.A0();
                    dVarC0.reset();
                    listCreateListBuilder.add(Long.valueOf(n.a(connection)));
                } else {
                    listCreateListBuilder.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return CollectionsKt.build(listCreateListBuilder);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void insert(@NotNull b connection, @Nullable T[] entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return;
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            Iterator it = ArrayIteratorKt.iterator(entities);
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    bind(dVarC0, next);
                    dVarC0.A0();
                    dVarC0.reset();
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull b connection, @Nullable T[] entities) {
        long jA;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            int length = entities.length;
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                T t = entities[i];
                if (t != null) {
                    bind(dVarC0, t);
                    dVarC0.A0();
                    dVarC0.reset();
                    jA = n.a(connection);
                } else {
                    jA = -1;
                }
                jArr[i] = jA;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull b connection, @Nullable T[] entities) {
        long jA;
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i = 0; i < length; i++) {
                T t = entities[i];
                if (t != null) {
                    bind(dVarC0, t);
                    dVarC0.A0();
                    dVarC0.reset();
                    jA = n.a(connection);
                } else {
                    jA = -1;
                }
                lArr[i] = Long.valueOf(jA);
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    public final void insert(@NotNull b connection, @Nullable Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return;
        }
        d dVarC0 = connection.C0(createQuery());
        try {
            for (T t : entities) {
                if (t != null) {
                    bind(dVarC0, t);
                    dVarC0.A0();
                    dVarC0.reset();
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull b connection, @Nullable Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return CollectionsKt.emptyList();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        d dVarC0 = connection.C0(createQuery());
        try {
            for (T t : entities) {
                if (t != null) {
                    bind(dVarC0, t);
                    dVarC0.A0();
                    dVarC0.reset();
                    listCreateListBuilder.add(Long.valueOf(n.a(connection)));
                } else {
                    listCreateListBuilder.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return CollectionsKt.build(listCreateListBuilder);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }
}
