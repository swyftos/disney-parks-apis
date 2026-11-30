package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import r9.g;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated(message = "No longer used by generated code.", replaceWith = @ReplaceWith(expression = "EntityDeleteOrUpdateAdapter", imports = {}))
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0015\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/room/i;", "T", "Landroidx/room/v0;", "Landroidx/room/f0;", "database", "<init>", "(Landroidx/room/f0;)V", ResidentOffersDataFactory.EMPTY_STRING, "createQuery", "()Ljava/lang/String;", "Lr9/g;", "statement", "entity", ResidentOffersDataFactory.EMPTY_STRING, "bind", "(Lr9/g;Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "handle", "(Ljava/lang/Object;)I", ResidentOffersDataFactory.EMPTY_STRING, "entities", "handleMultiple", "(Ljava/lang/Iterable;)I", ResidentOffersDataFactory.EMPTY_STRING, "([Ljava/lang/Object;)I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntityDeletionOrUpdateAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityDeletionOrUpdateAdapter.android.kt\nandroidx/room/EntityDeletionOrUpdateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n1869#2,2:106\n13472#3,2:108\n*S KotlinDebug\n*F\n+ 1 EntityDeletionOrUpdateAdapter.android.kt\nandroidx/room/EntityDeletionOrUpdateAdapter\n*L\n75#1:106,2\n95#1:108,2\n*E\n"})
public abstract class i<T> extends v0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull f0 f0Var) {
        super(f0Var);
        Intrinsics.checkNotNullParameter(f0Var, "database");
    }

    protected abstract void bind(@NotNull g statement, T entity);

    @Override // androidx.coroutines.v0
    @NotNull
    protected abstract String createQuery();

    public final int handle(T entity) {
        g gVarAcquire = acquire();
        try {
            bind(gVarAcquire, entity);
            return gVarAcquire.v();
        } finally {
            release(gVarAcquire);
        }
    }

    public final int handleMultiple(@NotNull Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            Iterator<? extends T> it = entities.iterator();
            int iV = 0;
            while (it.hasNext()) {
                bind(gVarAcquire, it.next());
                iV += gVarAcquire.v();
            }
            release(gVarAcquire);
            return iV;
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }

    public final int handleMultiple(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        g gVarAcquire = acquire();
        try {
            int iV = 0;
            for (T t : entities) {
                bind(gVarAcquire, t);
                iV += gVarAcquire.v();
            }
            release(gVarAcquire);
            return iV;
        } catch (Throwable th2) {
            release(gVarAcquire);
            throw th2;
        }
    }
}
