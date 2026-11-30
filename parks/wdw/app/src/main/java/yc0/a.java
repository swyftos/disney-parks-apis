package yc0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: loaded from: classes35.dex */
@KeepForSdk
public interface a {

    /* JADX INFO: renamed from: yc0.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public interface InterfaceC0044a {
    }

    @KeepForSdk
    void a(String str, String str2) throws IOException;

    @KeepForSdk
    void b(InterfaceC0044a interfaceC0044a);

    @KeepForSdk
    Task<String> c();

    @KeepForSdk
    String getToken();
}
