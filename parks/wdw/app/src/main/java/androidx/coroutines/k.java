package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import r9.g;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated(message = "No longer used by generated code.", replaceWith = @ReplaceWith(expression = "EntityInsertAdapter", imports = {}))
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\r\u0010\u0011J\u001b\u0010\r\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0019\u0010\u001bJ#\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u001c\u0010\u001eJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b \u0010!J!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b \u0010\"¨\u0006#"}, d2 = {"Landroidx/room/k;", "T", "Landroidx/room/v0;", "Landroidx/room/f0;", "database", "<init>", "(Landroidx/room/f0;)V", "Lr9/g;", "statement", "entity", ResidentOffersDataFactory.EMPTY_STRING, "bind", "(Lr9/g;Ljava/lang/Object;)V", "insert", "(Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "entities", "([Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "(Ljava/lang/Iterable;)V", ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnId", "(Ljava/lang/Object;)J", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnIdsArray", "(Ljava/util/Collection;)[J", "([Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Ljava/util/Collection;)[Ljava/lang/Long;", "([Ljava/lang/Object;)[Ljava/lang/Long;", ResidentOffersDataFactory.EMPTY_STRING, "insertAndReturnIdsList", "([Ljava/lang/Object;)Ljava/util/List;", "(Ljava/util/Collection;)Ljava/util/List;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntityInsertionAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityInsertionAdapter.android.kt\nandroidx/room/EntityInsertionAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n13472#2,2:233\n13537#2,3:240\n13472#2,2:243\n1869#3,2:235\n1878#3,3:237\n1869#3,2:245\n*S KotlinDebug\n*F\n+ 1 EntityInsertionAdapter.android.kt\nandroidx/room/EntityInsertionAdapter\n*L\n66#1:233,2\n138#1:240,3\n202#1:243,2\n83#1:235,2\n118#1:237,3\n222#1:245,2\n*E\n"})
public abstract class k<T> extends v0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull f0 f0Var) {
        super(f0Var);
        Intrinsics.checkNotNullParameter(f0Var, "database");
    }

    protected abstract void bind(@NotNull g statement, T entity);

    public final void insert(T entity) {
        g gVarAcquire = acquire();
        try {
            bind(gVarAcquire, entity);
            gVarAcquire.r1();
        } finally {
            release(gVarAcquire);
        }
    }

    public final long insertAndReturnId(T entity) {
        g gVarAcquire = acquire();
        try {
            bind(gVarAcquire, entity);
            return gVarAcquire.r1();
        } finally {
            release(gVarAcquire);
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            long[] jArr = new long[entities.size()];
            int i = 0;
            for (T t : entities) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                bind(gVarAcquire, t);
                jArr[i] = gVarAcquire.r1();
                i = i2;
            }
            return jArr;
        } finally {
            release(gVarAcquire);
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        Iterator<? extends T> it = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i = 0; i < size; i++) {
                bind(gVarAcquire, it.next());
                lArr[i] = Long.valueOf(gVarAcquire.r1());
            }
            release(gVarAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            for (T t : entities) {
                bind(gVarAcquire, t);
                listCreateListBuilder.add(Long.valueOf(gVarAcquire.r1()));
            }
            return CollectionsKt.build(listCreateListBuilder);
        } finally {
            release(gVarAcquire);
        }
    }

    public final void insert(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            for (T t : entities) {
                bind(gVarAcquire, t);
                gVarAcquire.r1();
            }
            release(gVarAcquire);
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                bind(gVarAcquire, entities[i]);
                jArr[i2] = gVarAcquire.r1();
                i++;
                i2 = i3;
            }
            release(gVarAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        Iterator it = ArrayIteratorKt.iterator(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i = 0; i < length; i++) {
                bind(gVarAcquire, it.next());
                lArr[i] = Long.valueOf(gVarAcquire.r1());
            }
            release(gVarAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                bind(gVarAcquire, it.next());
                listCreateListBuilder.add(Long.valueOf(gVarAcquire.r1()));
            }
            return CollectionsKt.build(listCreateListBuilder);
        } finally {
            release(gVarAcquire);
        }
    }

    public final void insert(@NotNull Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            Iterator<? extends T> it = entities.iterator();
            while (it.hasNext()) {
                bind(gVarAcquire, it.next());
                gVarAcquire.r1();
            }
            release(gVarAcquire);
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }
}
