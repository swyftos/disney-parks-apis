package com.disney.wdpro.commons.utils;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class q implements Serializable {
    private static final long serialVersionUID = -791978361378315121L;
    private final p northeast;
    private final p southwest;

    public static final class a {
        private boolean empty = true;
        private double northLatitude;
        private double northLongitude;
        private double southLatitude;
        private double southLongitude;

        public q a() {
            return new q(new p(this.southLatitude, this.southLongitude), new p(this.northLatitude, this.northLongitude));
        }

        public a b(p pVar) {
            if (this.empty) {
                this.empty = false;
                double latitude = pVar.getLatitude();
                this.northLatitude = latitude;
                this.southLatitude = latitude;
                double longitude = pVar.getLongitude();
                this.northLongitude = longitude;
                this.southLongitude = longitude;
            }
            double latitude2 = pVar.getLatitude();
            double longitude2 = pVar.getLongitude();
            if (latitude2 > this.northLatitude) {
                this.northLatitude = latitude2;
            }
            if (latitude2 < this.southLatitude) {
                this.southLatitude = latitude2;
            }
            if (longitude2 > this.northLongitude) {
                this.northLongitude = longitude2;
            }
            if (longitude2 < this.southLongitude) {
                this.southLongitude = longitude2;
            }
            return this;
        }
    }

    public q(p pVar, p pVar2) {
        this.southwest = (p) com.google.common.base.s.s(pVar);
        this.northeast = (p) com.google.common.base.s.s(pVar2);
    }

    private boolean a(double d) {
        if (this.southwest.getLongitude() <= this.northeast.getLongitude()) {
            return this.southwest.getLongitude() <= d && d <= this.northeast.getLongitude();
        }
        return this.southwest.getLongitude() <= d || d <= this.northeast.getLongitude();
    }

    public final boolean b(p pVar) {
        double latitude = pVar.getLatitude();
        return this.southwest.getLatitude() <= latitude && latitude <= this.northeast.getLatitude() && a(pVar.getLongitude());
    }

    public p c() {
        return this.northeast;
    }

    public p d() {
        return this.southwest;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (this.southwest.equals(qVar.southwest) && this.northeast.equals(qVar.northeast)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.southwest.hashCode() * 31) + this.northeast.hashCode();
    }

    public String toString() {
        return com.google.common.base.m.c(this).d("southwest", this.southwest).d("northeast", this.northeast).toString();
    }
}
