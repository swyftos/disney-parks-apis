package com.google.firebase.iid;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.cloudmessaging.C2564c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e f31858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f31859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2564c f31860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p007a6.b<p125j6.i> f31861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p007a6.b<Y5.j> f31862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p021b6.f f31863f;

    k(com.google.firebase.e eVar, n nVar, C2564c c2564c, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this.f31858a = eVar;
        this.f31859b = nVar;
        this.f31860c = c2564c;
        this.f31861d = bVar;
        this.f31862e = bVar2;
        this.f31863f = fVar;
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC2002j<String> c(AbstractC2002j<Bundle> abstractC2002j) {
        return abstractC2002j.k(b.a(), new InterfaceC1995c(this) { // from class: com.google.firebase.iid.j

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f31857a;

            {
                this.f31857a = this;
            }

            @Override // W4.InterfaceC1995c
            public Object a(AbstractC2002j abstractC2002j2) {
                return this.f31857a.h(abstractC2002j2);
            }
        });
    }

    private String d() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.f31858a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String f(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
        sb2.append("Unexpected response: ");
        sb2.append(strValueOf);
        Log.w("FirebaseInstanceId", sb2.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private Bundle i(String str, String str2, String str3, Bundle bundle) {
        Y5.j.a aVarB;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f31858a.m().c());
        bundle.putString("gmsv", Integer.toString(this.f31859b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f31859b.a());
        bundle.putString("app_ver_name", this.f31859b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.f) C2005m.a(this.f31863f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e10);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        Y5.j jVar = this.f31862e.get();
        p125j6.i iVar = this.f31861d.get();
        if (jVar != null && iVar != null && (aVarB = jVar.b("fire-iid")) != Y5.j.a.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
            bundle.putString("Firebase-Client", iVar.getUserAgent());
        }
        return bundle;
    }

    private AbstractC2002j<Bundle> j(String str, String str2, String str3, Bundle bundle) {
        i(str, str2, str3, bundle);
        return this.f31860c.c(bundle);
    }

    public AbstractC2002j<?> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return c(j(str, str2, str3, bundle));
    }

    public AbstractC2002j<String> e(String str, String str2, String str3) {
        return c(j(str, str2, str3, new Bundle()));
    }

    final /* synthetic */ String h(AbstractC2002j abstractC2002j) throws Exception {
        return f((Bundle) abstractC2002j.o(IOException.class));
    }

    public k(com.google.firebase.e eVar, n nVar, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this(eVar, nVar, new C2564c(eVar.j()), bVar, bVar2, fVar);
    }
}
