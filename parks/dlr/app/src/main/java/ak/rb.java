package ak;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class rb {

    @NotNull
    public final ec a;

    public rb(@NotNull ec ecVar) {
        Intrinsics.checkNotNullParameter(ecVar, "batchWriterReader");
        this.a = ecVar;
    }

    public final void a(long j) {
        ec ecVar = this.a;
        String str = ecVar.e + File.separator + j;
        ecVar.c.f("deleting file on path: " + str);
        if (ecVar.a.b(str)) {
            return;
        }
        ecVar.c.h("failed to delete file for, file " + j + " in path " + str);
    }

    public final void b(@NotNull sa saVar) {
        Intrinsics.checkNotNullParameter(saVar, "batchToStore");
        e4 e4Var = new e4(saVar.b, saVar.a);
        ec ecVar = this.a;
        Intrinsics.checkNotNullParameter(e4Var, "storedBatch");
        String str = ecVar.e + File.separator + ((((long) ecVar.d.incrementAndGet()) % ((long) 524288)) + (System.currentTimeMillis() << 19));
        ecVar.c.f("Storing file to path: " + str);
        ecVar.a.o(ecVar.e);
        Exception excS = ecVar.a.s(str, e4Var.a(), true);
        if (excS != null) {
            wd.a(ecVar.c, "Failed storing file to a specific location", excS);
        }
        ec ecVar2 = this.a;
        long j = ecVar2.a.j(ecVar2.e);
        ecVar2.c.f("current size of path " + ecVar2.e + " is " + j + " bytes");
        if (ecVar2.b < j) {
            wd.a(ecVar2.c, "Space used has reached the limit. it will be deleted", new Exception("Space used on path " + ecVar2.e + " has reached " + j + " bytes."));
            ecVar2.a.c(new File(ecVar2.e));
        }
    }
}
