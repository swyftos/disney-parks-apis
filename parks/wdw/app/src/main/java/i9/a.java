package i9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Li9/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "onPostMigrate", "(Lr9/c;)V", "Lq9/b;", "connection", "(Lq9/b;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    default void onPostMigrate(@NotNull c db) {
        Intrinsics.checkNotNullParameter(db, "db");
    }

    default void onPostMigrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (connection instanceof t9.a) {
            onPostMigrate(((t9.a) connection).getDb());
        }
    }
}
