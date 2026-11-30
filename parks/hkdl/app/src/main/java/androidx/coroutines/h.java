package androidx.coroutines;

import f9.n;
import j9.b;
import j9.d;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/room/h;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "bind", "(Lj9/d;Ljava/lang/Object;)V", "Lj9/b;", "connection", "", "handle", "(Lj9/b;Ljava/lang/Object;)I", "", "entities", "handleMultiple", "(Lj9/b;Ljava/lang/Iterable;)I", "", "(Lj9/b;[Ljava/lang/Object;)I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class h<T> {
    protected abstract void bind(d statement, T entity);

    protected abstract String createQuery();

    public final int handle(b connection, T entity) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return 0;
        }
        d dVarD0 = connection.D0(createQuery());
        try {
            bind(dVarD0, entity);
            dVarD0.B0();
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return n.b(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(b connection, Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iB = 0;
        if (entities == null) {
            return 0;
        }
        d dVarD0 = connection.D0(createQuery());
        try {
            for (T t : entities) {
                if (t != null) {
                    bind(dVarD0, t);
                    dVarD0.B0();
                    dVarD0.reset();
                    iB += n.b(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return iB;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int handleMultiple(b connection, T[] entities) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iB = 0;
        if (entities == null) {
            return 0;
        }
        d dVarD0 = connection.D0(createQuery());
        try {
            Iterator it = ArrayIteratorKt.iterator(entities);
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    bind(dVarD0, next);
                    dVarD0.B0();
                    dVarD0.reset();
                    iB += n.b(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return iB;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }
}
