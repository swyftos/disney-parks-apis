package T4;

import com.disney.id.android.Guest;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g f11309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g f11310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.AbstractC0285a f11311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.android.gms.common.api.a.AbstractC0285a f11312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Scope f11313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Scope f11314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a f11315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a f11316h;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f11309a = gVar;
        com.google.android.gms.common.api.a.g gVar2 = new com.google.android.gms.common.api.a.g();
        f11310b = gVar2;
        b bVar = new b();
        f11311c = bVar;
        c cVar = new c();
        f11312d = cVar;
        f11313e = new Scope(Guest.PROFILE);
        f11314f = new Scope("email");
        f11315g = new com.google.android.gms.common.api.a("SignIn.API", bVar, gVar);
        f11316h = new com.google.android.gms.common.api.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
