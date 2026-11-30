package f9;

import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lj9/b;", "connection", "", "a", "(Lj9/b;)J", "", "b", "(Lj9/b;)I", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "SQLiteConnectionUtil")
public final class n {
    public static final long a(j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        if (b(bVar) == 0) {
            return -1L;
        }
        j9.d dVarD0 = bVar.D0("SELECT last_insert_rowid()");
        try {
            dVarD0.B0();
            long j = dVarD0.getLong(0);
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return j;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    public static final int b(j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        j9.d dVarD0 = bVar.D0("SELECT changes()");
        try {
            dVarD0.B0();
            int i = (int) dVarD0.getLong(0);
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return i;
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
