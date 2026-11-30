package rc0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public interface a {

    /* JADX INFO: renamed from: rc0.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public interface InterfaceC0045a {
    }

    @KeepForSdk
    String a();

    @KeepForSdk
    void b(String str, String str2) throws IOException;

    @KeepForSdk
    void c(InterfaceC0045a interfaceC0045a);

    @KeepForSdk
    Task<String> d();
}
