package nd0;

import android.view.View;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

/* JADX INFO: loaded from: classes36.dex */
public class b extends nd0.a<Marker, a> implements GoogleMap.OnInfoWindowClickListener, GoogleMap.OnMarkerClickListener, GoogleMap.OnMarkerDragListener, GoogleMap.InfoWindowAdapter, GoogleMap.OnInfoWindowLongClickListener {

    public class a extends nd0.a.b {
        private GoogleMap.OnInfoWindowClickListener c;
        private GoogleMap.OnInfoWindowLongClickListener d;
        private GoogleMap.OnMarkerClickListener e;
        private GoogleMap.OnMarkerDragListener f;
        private GoogleMap.InfoWindowAdapter g;

        public a() {
            super();
        }

        public Marker i(MarkerOptions markerOptions) {
            Marker markerAddMarker = b.this.a.addMarker(markerOptions);
            super.a(markerAddMarker);
            return markerAddMarker;
        }

        public void j(GoogleMap.InfoWindowAdapter infoWindowAdapter) {
            this.g = infoWindowAdapter;
        }

        public void k(GoogleMap.OnInfoWindowClickListener onInfoWindowClickListener) {
            this.c = onInfoWindowClickListener;
        }

        public void l(GoogleMap.OnInfoWindowLongClickListener onInfoWindowLongClickListener) {
            this.d = onInfoWindowLongClickListener;
        }

        public void m(GoogleMap.OnMarkerClickListener onMarkerClickListener) {
            this.e = onMarkerClickListener;
        }
    }

    public b(GoogleMap googleMap) {
        super(googleMap);
    }

    @Override // nd0.a
    public /* bridge */ /* synthetic */ boolean a(Marker marker) {
        return super.a(marker);
    }

    @Override // nd0.a
    void c() {
        GoogleMap googleMap = this.a;
        if (googleMap != null) {
            googleMap.setOnInfoWindowClickListener(this);
            this.a.setOnInfoWindowLongClickListener(this);
            this.a.setOnMarkerClickListener(this);
            this.a.setOnMarkerDragListener(this);
            this.a.setInfoWindowAdapter(this);
        }
    }

    public a d() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nd0.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void b(Marker marker) {
        marker.remove();
    }

    public View getInfoContents(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.g == null) {
            return null;
        }
        return aVar.g.getInfoContents(marker);
    }

    public View getInfoWindow(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.g == null) {
            return null;
        }
        return aVar.g.getInfoWindow(marker);
    }

    public void onInfoWindowClick(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.c == null) {
            return;
        }
        aVar.c.onInfoWindowClick(marker);
    }

    public void onInfoWindowLongClick(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.d == null) {
            return;
        }
        aVar.d.onInfoWindowLongClick(marker);
    }

    public boolean onMarkerClick(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.e == null) {
            return false;
        }
        return aVar.e.onMarkerClick(marker);
    }

    public void onMarkerDrag(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.onMarkerDrag(marker);
    }

    public void onMarkerDragEnd(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.onMarkerDragEnd(marker);
    }

    public void onMarkerDragStart(Marker marker) {
        a aVar = (a) this.c.get(marker);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.onMarkerDragStart(marker);
    }
}
