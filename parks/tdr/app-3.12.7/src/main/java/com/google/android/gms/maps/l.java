package com.google.android.gms.maps;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
final class l implements D4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f29373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IMapViewDelegate f29374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f29375c;

    public l(ViewGroup viewGroup, IMapViewDelegate iMapViewDelegate) {
        this.f29374b = (IMapViewDelegate) C2608m.l(iMapViewDelegate);
        this.f29373a = (ViewGroup) C2608m.l(viewGroup);
    }

    @Override // D4.b
    public final void F(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            Q4.b.b(bundle, bundle2);
            this.f29374b.F(bundle2);
            Q4.b.b(bundle2, bundle);
            this.f29375c = (View) ObjectWrapper.V(this.f29374b.O1());
            this.f29373a.removeAllViews();
            this.f29373a.addView(this.f29375c);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void K() {
        try {
            this.f29374b.K();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void M(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            Q4.b.b(bundle, bundle2);
            this.f29374b.M(bundle2);
            Q4.b.b(bundle2, bundle);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void a(f fVar) {
        try {
            this.f29374b.A1(new zzaf(this, fVar));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void o() {
        try {
            this.f29374b.o();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void onLowMemory() {
        try {
            this.f29374b.onLowMemory();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void r() {
        try {
            this.f29374b.r();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void v() {
        try {
            this.f29374b.v();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    @Override // D4.b
    public final void w() {
        try {
            this.f29374b.w();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
