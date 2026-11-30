package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class UiSettings {
    private com.baidu.mapsdkplatform.comapi.map.b a;

    UiSettings(com.baidu.mapsdkplatform.comapi.map.b bVar) {
        this.a = bVar;
    }

    public boolean isCompassEnabled() {
        return this.a.k();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.a.N();
    }

    public boolean isRotateGesturesEnabled() {
        return this.a.O();
    }

    public boolean isScrollGesturesEnabled() {
        return this.a.Q();
    }

    public boolean isZoomGesturesEnabled() {
        return this.a.S();
    }

    public void setAllGesturesEnabled(boolean z) {
        setRotateGesturesEnabled(z);
        setScrollGesturesEnabled(z);
        setOverlookingGesturesEnabled(z);
        setZoomGesturesEnabled(z);
        setDoubleClickZoomEnabled(z);
        setTwoTouchClickZoomEnabled(z);
        setDoubleClickMoveZoomEnable(z);
    }

    public void setCompassEnabled(boolean z) {
        this.a.f(z);
    }

    public void setDoubleClickGesturesCenter(boolean z) {
        this.a.i(z);
    }

    public void setDoubleClickMoveZoomEnable(boolean z) {
        this.a.j(z);
    }

    public void setDoubleClickZoomEnabled(boolean z) {
        this.a.k(z);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z) {
        this.a.l(z);
    }

    public void setFlingEnable(boolean z) {
        this.a.m(z);
    }

    public void setInertialAnimation(boolean z) {
        this.a.p(z);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.a.a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z) {
        this.a.u(z);
    }

    public void setPointGesturesCenter(Point point) {
        this.a.b(point);
    }

    public void setRotateGesturesEnabled(boolean z) {
        this.a.v(z);
    }

    public void setScrollGesturesEnabled(boolean z) {
        this.a.y(z);
    }

    public void setTwoTouchClickZoomEnabled(boolean z) {
        this.a.A(z);
    }

    public void setZoomGesturesEnabled(boolean z) {
        this.a.B(z);
    }
}
