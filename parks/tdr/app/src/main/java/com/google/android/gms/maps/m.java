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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
final class m extends E4.a {
    private final ViewGroup e;
    private final Context f;
    protected E4.c g;
    private final GoogleMapOptions h;
    private final List i = new ArrayList();

    @VisibleForTesting
    m(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.e = viewGroup;
        this.f = context;
        this.h = googleMapOptions;
    }

    @Override // E4.a
    protected final void a(E4.c cVar) {
        this.g = cVar;
        s();
    }

    public final void r(f fVar) {
        if (b() != null) {
            ((l) b()).a(fVar);
        } else {
            this.i.add(fVar);
        }
    }

    public final void s() {
        if (this.g == null || b() != null) {
            return;
        }
        try {
            e.a(this.f);
            IMapViewDelegate iMapViewDelegateT3 = com.google.android.gms.maps.internal.a.a(this.f, null).T3(ObjectWrapper.r4(this.f), this.h);
            if (iMapViewDelegateT3 == null) {
                return;
            }
            this.g.a(new l(this.e, iMapViewDelegateT3));
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((l) b()).a((f) it.next());
            }
            this.i.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
