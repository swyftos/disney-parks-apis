package po0;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import i9.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lna/p;", "Li9/b;", "<init>", "()V", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "migrate", "(Lr9/c;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p extends b {

    @NotNull
    public static final p a = new p();

    private p() {
        super(8, 9);
    }

    @Override // i9.b
    public void migrate(@NotNull c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        db.F0("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
