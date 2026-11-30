package m9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lq9/b;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lq9/b;)J", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lq9/b;)I", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "SQLiteConnectionUtil")
public final class n {
    public static final long a(@NotNull q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        if (b(bVar) == 0) {
            return -1L;
        }
        q9.d dVarC0 = bVar.C0("SELECT last_insert_rowid()");
        try {
            dVarC0.A0();
            long j = dVarC0.getLong(0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return j;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    public static final int b(@NotNull q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        q9.d dVarC0 = bVar.C0("SELECT changes()");
        try {
            dVarC0.A0();
            int i = (int) dVarC0.getLong(0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return i;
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
