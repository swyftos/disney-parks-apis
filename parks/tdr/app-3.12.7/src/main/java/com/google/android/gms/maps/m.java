package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
final class m extends D4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f29376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f29377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected D4.c f29378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final GoogleMapOptions f29379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f29380i = new ArrayList();

    @VisibleForTesting
    m(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f29376e = viewGroup;
        this.f29377f = context;
        this.f29379h = googleMapOptions;
    }

    @Override // D4.a
    protected final void a(D4.c cVar) {
        this.f29378g = cVar;
        s();
    }

    public final void r(f fVar) {
        if (b() != null) {
            ((l) b()).a(fVar);
        } else {
            this.f29380i.add(fVar);
        }
    }

    public final void s() {
        if (this.f29378g == null || b() != null) {
            return;
        }
        try {
            e.a(this.f29377f);
            IMapViewDelegate iMapViewDelegateU3 = com.google.android.gms.maps.internal.a.a(this.f29377f, null).U3(ObjectWrapper.r4(this.f29377f), this.f29379h);
            if (iMapViewDelegateU3 == null) {
                return;
            }
            this.f29378g.a(new l(this.f29376e, iMapViewDelegateU3));
            Iterator it = this.f29380i.iterator();
            while (it.hasNext()) {
                ((l) b()).a((f) it.next());
            }
            this.f29380i.clear();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
