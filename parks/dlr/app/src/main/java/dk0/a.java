package dk0;

import com.snap.camerakit.internal.ao4;
import com.snap.camerakit.internal.e12;
import com.snap.camerakit.internal.gg2;
import com.snap.camerakit.internal.vc0;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "executorService", "Ldk0/t;", "Lcom/snap/camerakit/a;", "b", "(Ljava/util/concurrent/ExecutorService;)Ldk0/t;", "", "buffer", "", "samplesCount", "Lcom/snap/camerakit/a$a$a;", "a", "([BI)Lcom/snap/camerakit/a$a$a;", "camera-kit-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a {
    public static final com.snap.camerakit.a.InterfaceC0015a.InterfaceC0016a a(byte[] bArr, int i) {
        vc0.j(bArr, "buffer");
        ao4 ao4Var = (ao4) gg2.a.acquire();
        if (ao4Var == null) {
            ao4Var = new ao4();
        }
        ao4Var.a = bArr;
        ao4Var.b = i;
        return ao4Var;
    }

    public static final t<com.snap.camerakit.a> b(ExecutorService executorService) {
        vc0.j(executorService, "executorService");
        return new e12(executorService);
    }
}
