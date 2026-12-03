package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.cloudmessaging.C0773a;
import com.google.android.gms.cloudmessaging.C0775c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class H {
    private final com.google.firebase.e a;
    private final M b;
    private final C0775c c;
    private final p008d6.b<p035m6.i> d;
    private final p008d6.b<p003b6.j> e;
    private final p011e6.f f;

    H(com.google.firebase.e eVar, M m, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
        this(eVar, m, new C0775c(eVar.j()), bVar, bVar2, fVar);
    }

    public static /* synthetic */ String a(H h, AbstractC0766j abstractC0766j) {
        h.getClass();
        return h.h((Bundle) abstractC0766j.o(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC0766j<String> d(AbstractC0766j<Bundle> abstractC0766j) {
        return abstractC0766j.k(new androidx.profileinstaller.g(), new InterfaceC0759c() { // from class: com.google.firebase.messaging.G
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j2) {
                return H.a(this.a, abstractC0766j2);
            }
        });
    }

    private String e() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String h(Bundle bundle) throws IOException {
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
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void j(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        b6.j.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.a.m().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String strB = ((com.google.firebase.installations.f) C0769m.a(this.f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) C0769m.a(this.f.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        p003b6.j jVar = this.e.get();
        p035m6.i iVar = this.d.get();
        if (jVar == null || iVar == null || (aVarB = jVar.b("fire-iid")) == b6.j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
        bundle.putString("Firebase-Client", iVar.getUserAgent());
    }

    private AbstractC0766j<Bundle> l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.c.c(bundle);
        } catch (InterruptedException | ExecutionException e) {
            return C0769m.e(e);
        }
    }

    AbstractC0766j<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(l(M.c(this.a), "*", bundle));
    }

    AbstractC0766j<C0773a> f() {
        return this.c.a();
    }

    AbstractC0766j<String> g() {
        return d(l(M.c(this.a), "*", new Bundle()));
    }

    AbstractC0766j<Void> k(boolean z) {
        return this.c.d(z);
    }

    AbstractC0766j<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    AbstractC0766j<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    H(com.google.firebase.e eVar, M m, C0775c c0775c, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
        this.a = eVar;
        this.b = m;
        this.c = c0775c;
        this.d = bVar;
        this.e = bVar2;
        this.f = fVar;
    }
}
