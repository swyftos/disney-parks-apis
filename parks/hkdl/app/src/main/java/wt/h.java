package wt;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import bp.p;
import bp.q;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface h {

    public interface a {
        void a(p pVar);
    }

    public interface b {
        float getZoomLevel();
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
