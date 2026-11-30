package m9;

import j9.d;
import java.io.IOException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lm9/a;", "Lj9/b;", "Lk9/c;", "db", "<init>", "(Lk9/c;)V", "", "h", "()Z", "", "sql", "Lj9/d;", "D0", "(Ljava/lang/String;)Lj9/d;", "", "close", "()V", "a", "Lk9/c;", "()Lk9/c;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements j9.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k9.c db;

    public a(k9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "db");
        this.db = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // j9.b
    public d D0(String sql) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        if (this.db.isOpen()) {
            return c.INSTANCE.a(this.db, sql);
        }
        j9.a.b(21, "connection is closed");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final k9.c getDb() {
        return this.db;
    }

    @Override // j9.b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.db.close();
    }

    @Override // j9.b
    public boolean h() {
        return this.db.h();
    }
}
