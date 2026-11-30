package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class h0 extends xa0.g0 {
    private final h2 g;
    private final n1 h;
    private final a1 i;
    private final q1 j;
    private final c3 k;
    private final Handler l;
    private final xa0.r m;
    private final xa0.r n;
    private final xa0.r o;

    h0(Context context, h2 h2Var, n1 n1Var, xa0.r rVar, q1 q1Var, a1 a1Var, xa0.r rVar2, xa0.r rVar3, c3 c3Var) {
        super(new xa0.h0("AssetPackServiceListenerRegistry"), new IntentFilter("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"), context);
        this.l = new Handler(Looper.getMainLooper());
        this.g = h2Var;
        this.h = n1Var;
        this.m = rVar;
        this.j = q1Var;
        this.i = a1Var;
        this.n = rVar2;
        this.o = rVar3;
        this.k = c3Var;
    }

    @Override // xa0.g0
    protected final void b(Context context, Intent intent) {
        final Bundle bundleExtra = intent.getBundleExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE");
        if (bundleExtra == null) {
            this.a.b("Empty bundle received from broadcast.", new Object[0]);
            return;
        }
        ArrayList<String> stringArrayList = bundleExtra.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.size() != 1) {
            this.a.b("Corrupt bundle received from broadcast.", new Object[0]);
            return;
        }
        final AssetPackState assetPackStateC = AssetPackState.c(bundleExtra, stringArrayList.get(0), this.j, this.k, new k0() { // from class: com.google.android.play.core.assetpacks.j0
            @Override // com.google.android.play.core.assetpacks.k0
            public final int a(int i, String str) {
                return i;
            }
        });
        this.a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", assetPackStateC);
        PendingIntent pendingIntent = (PendingIntent) bundleExtra.getParcelable("confirmation_intent");
        if (pendingIntent != null) {
            this.i.b(pendingIntent);
        }
        ((Executor) this.o.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(bundleExtra, assetPackStateC);
            }
        });
        ((Executor) this.n.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h(bundleExtra);
            }
        });
    }

    final /* synthetic */ void h(Bundle bundle) {
        if (this.g.p(bundle)) {
            this.h.a();
        }
    }

    final /* synthetic */ void i(Bundle bundle, AssetPackState assetPackState) {
        if (this.g.o(bundle)) {
            j(assetPackState);
            ((j4) this.m.a()).f();
        }
    }

    final void j(final AssetPackState assetPackState) {
        this.l.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f(assetPackState);
            }
        });
    }
}
