package com.disney.wdpro.facilityui.maps.provider;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface h {

    public interface a {
        void a(p pVar);
    }

    public interface b {
        float l();
    }

    void centerOnUserLocation();

    void displayBounds(q qVar);

    ViewGroup getMapView();

    int mapLayoutResourceId();

    void moveCamera(p pVar, float f);

    void moveCamera(q qVar, int i);

    void moveCamera(q qVar, int i, int i2);

    void onCreate(Bundle bundle, View view, e0 e0Var);

    void onDestroy();

    void onHiddenChanged(boolean z);

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();

    void setLocationChangeListener(g gVar);

    void setMyLocationEnabled(boolean z);

    void setOnMapClickListener(a aVar);

    void setPadding(int i, int i2, int i3, int i4);

    void setZoomLevelProvider(b bVar);
}
