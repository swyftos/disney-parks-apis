package S4;

import T4.s;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.F0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private final F0 a;

    /* JADX INFO: renamed from: S4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
    public interface InterfaceC0034a extends s {
    }

    public a(F0 f0) {
        this.a = f0;
    }

    public void a(String str, String str2, Bundle bundle) {
        this.a.F(str, str2, bundle);
    }

    public List<Bundle> b(String str, String str2) {
        return this.a.z(str, str2);
    }

    public int c(String str) {
        return this.a.o(str);
    }

    public Map<String, Object> d(String str, String str2, boolean z) {
        return this.a.A(str, str2, z);
    }

    public void e(String str, String str2, Bundle bundle) {
        this.a.I(str, str2, bundle);
    }

    public void f(InterfaceC0034a interfaceC0034a) {
        this.a.b(interfaceC0034a);
    }

    public void g(Bundle bundle) {
        this.a.c(bundle);
    }

    public void h(String str, String str2, Object obj) {
        this.a.g(str, str2, obj, true);
    }

    public final void i(boolean z) {
        this.a.e(z);
    }
}
