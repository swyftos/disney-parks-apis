package com.google.firebase.iid;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.cloudmessaging.C0775c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class k {
    private final com.google.firebase.e a;
    private final n b;
    private final C0775c c;
    private final p008d6.b<p035m6.i> d;
    private final p008d6.b<p003b6.j> e;
    private final p011e6.f f;

    k(com.google.firebase.e eVar, n nVar, C0775c c0775c, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
        this.a = eVar;
        this.b = nVar;
        this.c = c0775c;
        this.d = bVar;
        this.e = bVar2;
        this.f = fVar;
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC0766j<String> c(AbstractC0766j<Bundle> abstractC0766j) {
        return abstractC0766j.k(b.a(), new InterfaceC0759c(this) { // from class: com.google.firebase.iid.j
            private final k a;

            {
                this.a = this;
            }

            @Override // X4.InterfaceC0759c
            public Object a(AbstractC0766j abstractC0766j2) {
                return this.a.h(abstractC0766j2);
            }
        });
    }

    private String d() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.a.l().getBytes()));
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
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private Bundle i(String str, String str2, String str3, Bundle bundle) {
        b6.j.a aVarB;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.a.m().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.f) C0769m.a(this.f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        p003b6.j jVar = this.e.get();
        p035m6.i iVar = this.d.get();
        if (jVar != null && iVar != null && (aVarB = jVar.b("fire-iid")) != b6.j.a.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
            bundle.putString("Firebase-Client", iVar.getUserAgent());
        }
        return bundle;
    }

    private AbstractC0766j<Bundle> j(String str, String str2, String str3, Bundle bundle) {
        i(str, str2, str3, bundle);
        return this.c.c(bundle);
    }

    public AbstractC0766j<?> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return c(j(str, str2, str3, bundle));
    }

    public AbstractC0766j<String> e(String str, String str2, String str3) {
        return c(j(str, str2, str3, new Bundle()));
    }

    final /* synthetic */ String h(AbstractC0766j abstractC0766j) throws Exception {
        return f((Bundle) abstractC0766j.o(IOException.class));
    }

    public k(com.google.firebase.e eVar, n nVar, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
        this(eVar, nVar, new C0775c(eVar.j()), bVar, bVar2, fVar);
    }
}
