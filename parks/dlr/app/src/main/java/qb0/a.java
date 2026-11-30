package qb0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@KeepForSdk
public interface a {

    /* JADX INFO: renamed from: qb0.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public interface InterfaceC0010a {
    }

    @KeepForSdk
    void a(String str, String str2) throws IOException;

    @KeepForSdk
    Task<String> b();

    @KeepForSdk
    void c(InterfaceC0010a interfaceC0010a);

    @KeepForSdk
    String getToken();
}
