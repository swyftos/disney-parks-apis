package yh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lyh0/p;", "Lb9/b;", "<init>", "()V", "Lj9/b;", "connection", "", "migrate", "(Lj9/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends b9.b {
    public p() {
        super(4, 5);
    }

    public void migrate(j9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        j9.a.a(connection, "ALTER TABLE `DatabaseConversationEntry` ADD COLUMN `isDirty` INTEGER NOT NULL DEFAULT true");
    }
}
