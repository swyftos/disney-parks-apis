package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes35.dex */
@Instrumented
class h0 {
    private final lc0.e a;
    private final m0 b;
    private final Rpc c;
    private final zc0.b<id0.i> d;
    private final zc0.b<xc0.j> e;
    private final ad0.e f;

    h0(lc0.e eVar, m0 m0Var, zc0.b<id0.i> bVar, zc0.b<xc0.j> bVar2, ad0.e eVar2) {
        this(eVar, m0Var, new Rpc(eVar.j()), bVar, bVar2, eVar2);
    }

    public static /* synthetic */ String a(h0 h0Var, Task task) {
        h0Var.getClass();
        return h0Var.h((Bundle) task.getResult(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> d(Task<Bundle> task) {
        return task.continueWith(new androidx.profileinstaller.g(), new Continuation() { // from class: com.google.firebase.messaging.g0
            public final Object then(Task task2) {
                return h0.a(this.a, task2);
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
        LogInstrumentation.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void j(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        xc0.j.a aVarA;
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
            String strB = ((com.google.firebase.installations.g) Tasks.await(this.f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                LogInstrumentation.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e) {
            LogInstrumentation.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(this.f.getId()));
        bundle.putString("cliv", "fcm-24.1.1");
        xc0.j jVar = this.e.get();
        id0.i iVar = this.d.get();
        if (jVar == null || iVar == null || (aVarA = jVar.a("fire-iid")) == xc0.j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarA.getCode()));
        bundle.putString("Firebase-Client", iVar.getUserAgent());
    }

    private Task<Bundle> l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.c.send(bundle);
        } catch (InterruptedException | ExecutionException e) {
            return Tasks.forException(e);
        }
    }

    Task<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", AnalyticsContextData.NUMBER_ONE);
        return d(l(m0.c(this.a), "*", bundle));
    }

    Task<CloudMessage> f() {
        return this.c.getProxiedNotificationData();
    }

    Task<String> g() {
        return d(l(m0.c(this.a), "*", new Bundle()));
    }

    Task<Void> k(boolean z) {
        return this.c.setRetainProxiedNotifications(z);
    }

    Task<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    Task<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", AnalyticsContextData.NUMBER_ONE);
        return d(l(str, "/topics/" + str2, bundle));
    }

    h0(lc0.e eVar, m0 m0Var, Rpc rpc, zc0.b<id0.i> bVar, zc0.b<xc0.j> bVar2, ad0.e eVar2) {
        this.a = eVar;
        this.b = m0Var;
        this.c = rpc;
        this.d = bVar;
        this.e = bVar2;
        this.f = eVar2;
    }
}
