package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.cloudmessaging.C2562a;
import com.google.android.gms.cloudmessaging.C2564c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e f31956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f31957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2564c f31958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p007a6.b<p125j6.i> f31959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p007a6.b<Y5.j> f31960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p021b6.f f31961f;

    H(com.google.firebase.e eVar, M m10, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this(eVar, m10, new C2564c(eVar.j()), bVar, bVar2, fVar);
    }

    public static /* synthetic */ String a(H h10, AbstractC2002j abstractC2002j) {
        h10.getClass();
        return h10.h((Bundle) abstractC2002j.o(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC2002j<String> d(AbstractC2002j<Bundle> abstractC2002j) {
        return abstractC2002j.k(new androidx.profileinstaller.g(), new InterfaceC1995c() { // from class: com.google.firebase.messaging.G
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j2) {
                return H.a(this.f31955a, abstractC2002j2);
            }
        });
    }

    private String e() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f31956a.l().getBytes()));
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
        Y5.j.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f31956a.m().c());
        bundle.putString("gmsv", Integer.toString(this.f31957b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f31957b.a());
        bundle.putString("app_ver_name", this.f31957b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String strB = ((com.google.firebase.installations.f) C2005m.a(this.f31961f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e10);
        }
        bundle.putString("appid", (String) C2005m.a(this.f31961f.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        Y5.j jVar = this.f31960e.get();
        p125j6.i iVar = this.f31959d.get();
        if (jVar == null || iVar == null || (aVarB = jVar.b("fire-iid")) == Y5.j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
        bundle.putString("Firebase-Client", iVar.getUserAgent());
    }

    private AbstractC2002j<Bundle> l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.f31958c.c(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return C2005m.e(e10);
        }
    }

    AbstractC2002j<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(l(M.c(this.f31956a), "*", bundle));
    }

    AbstractC2002j<C2562a> f() {
        return this.f31958c.a();
    }

    AbstractC2002j<String> g() {
        return d(l(M.c(this.f31956a), "*", new Bundle()));
    }

    AbstractC2002j<Void> k(boolean z10) {
        return this.f31958c.d(z10);
    }

    AbstractC2002j<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    AbstractC2002j<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    H(com.google.firebase.e eVar, M m10, C2564c c2564c, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this.f31956a = eVar;
        this.f31957b = m10;
        this.f31958c = c2564c;
        this.f31959d = bVar;
        this.f31960e = bVar2;
        this.f31961f = fVar;
    }
}
