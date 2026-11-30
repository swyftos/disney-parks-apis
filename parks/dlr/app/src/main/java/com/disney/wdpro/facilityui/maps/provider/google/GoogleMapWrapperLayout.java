package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class GoogleMapWrapperLayout extends FrameLayout {
    private View infoWindow;
    private GoogleMap map;
    private Marker marker;

    public GoogleMapWrapperLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(GoogleMap googleMap) {
        this.map = googleMap;
    }

    public void b(Marker marker, View view) {
        this.marker = marker;
        this.infoWindow = view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent;
        GoogleMap googleMap;
        Marker marker = this.marker;
        if (marker == null || !marker.isInfoWindowShown() || (googleMap = this.map) == null || this.infoWindow == null) {
            zDispatchTouchEvent = false;
        } else {
            Point screenLocation = googleMap.getProjection().toScreenLocation(this.marker.getPosition());
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.offsetLocation((-screenLocation.x) + (this.infoWindow.getWidth() / 2.0f), (-screenLocation.y) + this.infoWindow.getHeight());
            zDispatchTouchEvent = this.infoWindow.dispatchTouchEvent(motionEventObtain);
        }
        return zDispatchTouchEvent || super.dispatchTouchEvent(motionEvent);
    }
}
