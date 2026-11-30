package wt;

import android.view.View;
import au.x;
import bp.p;
import com.google.common.collect.k0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface a extends wt.b {

    /* JADX INFO: renamed from: wt.a$a, reason: collision with other inner class name */
    public interface InterfaceC0143a {
        View getInfoWindow(ut.d dVar);
    }

    public interface b {
        void R0(ut.d dVar);
    }

    void followUser(boolean z);

    void reloadWaitTimes(ws.i iVar, ws.g gVar);

    void setFacilities(k0<p, x> k0Var);

    void setOnFacilitySelectedListener(ut.e eVar);

    void showFacilityPin();
}
