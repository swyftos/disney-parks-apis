package com.google.android.gms.maps;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
final class l implements E4.b {
    private final ViewGroup a;
    private final IMapViewDelegate b;
    private View c;

    public l(ViewGroup viewGroup, IMapViewDelegate iMapViewDelegate) {
        this.b = (IMapViewDelegate) C0819m.l(iMapViewDelegate);
        this.a = (ViewGroup) C0819m.l(viewGroup);
    }

    @Override // E4.b
    public final void F(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            R4.b.b(bundle, bundle2);
            this.b.F(bundle2);
            R4.b.b(bundle2, bundle);
            this.c = (View) ObjectWrapper.V(this.b.O1());
            this.a.removeAllViews();
            this.a.addView(this.c);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void K() {
        try {
            this.b.K();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void M(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            R4.b.b(bundle, bundle2);
            this.b.M(bundle2);
            R4.b.b(bundle2, bundle);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void a(f fVar) {
        try {
            this.b.B1(new zzaf(this, fVar));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void o() {
        try {
            this.b.o();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void onLowMemory() {
        try {
            this.b.onLowMemory();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void r() {
        try {
            this.b.r();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void v() {
        try {
            this.b.v();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // E4.b
    public final void w() {
        try {
            this.b.w();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
