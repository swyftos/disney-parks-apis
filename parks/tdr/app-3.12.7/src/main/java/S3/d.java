package S3;

import android.content.Context;
import com.disney.id.android.InterfaceC2537f;
import com.disney.id.android.InterfaceC2542k;
import com.disney.id.android.Z;
import com.disney.id.android.services.BundlerService;
import p005a4.n;

/* JADX INFO: compiled from: OneIDBundler_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {
    public static void a(c cVar, Context context) {
        cVar.appContext = context;
    }

    public static void b(c cVar, BundlerService bundlerService) {
        cVar.bundlerService = bundlerService;
    }

    public static void c(c cVar, InterfaceC2537f interfaceC2537f) {
        cVar.configHandler = interfaceC2537f;
    }

    public static void d(c cVar, InterfaceC2542k interfaceC2542k) {
        cVar.guestHandler = interfaceC2542k;
    }

    public static void e(c cVar, X3.a aVar) {
        cVar.logger = aVar;
    }

    public static void f(c cVar, Z z10) {
        cVar.swid = z10;
    }

    public static void g(c cVar, n nVar) {
        cVar.tracker = nVar;
    }
}
