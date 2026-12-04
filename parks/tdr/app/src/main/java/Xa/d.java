package Xa;

import Y3.a;
import android.content.Context;
import b4.n;
import com.disney.id.android.InterfaceC1121f;
import com.disney.id.android.InterfaceC1126k;
import com.disney.id.android.Z;
import com.disney.id.android.services.BundlerService;

/* JADX INFO: compiled from: OneIDBundler_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {
    public static void a(c cVar, Context context) {
        cVar.appContext = context;
    }

    public static void b(c cVar, BundlerService bundlerService) {
        cVar.bundlerService = bundlerService;
    }

    public static void c(c cVar, InterfaceC1121f interfaceC1121f) {
        cVar.configHandler = interfaceC1121f;
    }

    public static void d(c cVar, InterfaceC1126k interfaceC1126k) {
        cVar.guestHandler = interfaceC1126k;
    }

    public static void e(c cVar, a aVar) {
        cVar.logger = aVar;
    }

    public static void f(c cVar, Z z4) {
        cVar.swid = z4;
    }

    public static void g(c cVar, n nVar) {
        cVar.tracker = nVar;
    }
}
