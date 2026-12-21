package com.google.android.gms.common.api.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.AbstractC2603h;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ServiceConnectionC2580j implements com.google.android.gms.common.api.a.f, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f26485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f26486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2574d f26487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f26488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC2581k f26489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IBinder f26490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f26492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f26493k;

    private final void s() {
        if (Thread.currentThread() != this.f26488f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void a() {
        s();
        String.valueOf(this.f26490h);
        try {
            this.f26486d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f26491i = false;
        this.f26490h = null;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean b() {
        s();
        return this.f26490h != null;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void c(String str) {
        s();
        this.f26492j = str;
        a();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean d() {
        s();
        return this.f26491i;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final String e() {
        String str = this.f26483a;
        if (str != null) {
            return str;
        }
        C2608m.l(this.f26485c);
        return this.f26485c.getPackageName();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void f(AbstractC2597b.c cVar) {
        s();
        String.valueOf(this.f26490h);
        if (b()) {
            try {
                c("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f26485c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f26483a).setAction(this.f26484b);
            }
            boolean zBindService = this.f26486d.bindService(intent, this, AbstractC2603h.a());
            this.f26491i = zBindService;
            if (!zBindService) {
                this.f26490h = null;
                this.f26489g.V(new com.google.android.gms.common.b(16));
            }
            String.valueOf(this.f26490h);
        } catch (SecurityException e10) {
            this.f26491i = false;
            this.f26490h = null;
            throw e10;
        }
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean g() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean h() {
        return false;
    }

    final /* synthetic */ void i() {
        this.f26491i = false;
        this.f26490h = null;
        this.f26487e.S(1);
    }

    @Override // com.google.android.gms.common.api.a.f
    public final Set<Scope> j() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final int n() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final com.google.android.gms.common.d[] o() {
        return new com.google.android.gms.common.d[0];
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f26488f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.W
            @Override // java.lang.Runnable
            public final void run() {
                this.f26434a.q(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f26488f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.V
            @Override // java.lang.Runnable
            public final void run() {
                this.f26433a.i();
            }
        });
    }

    @Override // com.google.android.gms.common.api.a.f
    public final String p() {
        return this.f26492j;
    }

    final /* synthetic */ void q(IBinder iBinder) {
        this.f26491i = false;
        this.f26490h = iBinder;
        String.valueOf(iBinder);
        this.f26487e.G(new Bundle());
    }

    public final void r(String str) {
        this.f26493k = str;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void l(AbstractC2597b.e eVar) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void k(IAccountAccessor iAccountAccessor, Set<Scope> set) {
    }
}
