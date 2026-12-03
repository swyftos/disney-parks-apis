package U4;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e {
    public static final com.google.android.gms.common.api.a.g a;
    public static final com.google.android.gms.common.api.a.g b;
    public static final com.google.android.gms.common.api.a.AbstractC0051a c;
    static final com.google.android.gms.common.api.a.AbstractC0051a d;
    public static final Scope e;
    public static final Scope f;
    public static final com.google.android.gms.common.api.a g;
    public static final com.google.android.gms.common.api.a h;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        a = gVar;
        com.google.android.gms.common.api.a.g gVar2 = new com.google.android.gms.common.api.a.g();
        b = gVar2;
        b bVar = new b();
        c = bVar;
        c cVar = new c();
        d = cVar;
        e = new Scope("profile");
        f = new Scope("email");
        g = new com.google.android.gms.common.api.a("SignIn.API", bVar, gVar);
        h = new com.google.android.gms.common.api.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
