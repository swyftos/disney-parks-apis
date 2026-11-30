package com.microblink.blinkcard.geometry;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class Point implements Parcelable {
    public static final Parcelable.Creator<Point> CREATOR = new d();
    private float a;
    private float b;
    private float c;

    public Point() {
        this.c = -1.0f;
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public float a() {
        return this.a;
    }

    public float b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Point)) {
            Point point = (Point) obj;
            if (this.a == point.a && this.b == point.b) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Point{mX=" + this.a + ", mY=" + this.b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
    }

    public Point(float f, float f2) {
        this.c = -1.0f;
        this.a = f;
        this.b = f2;
    }

    protected Point(Parcel parcel) {
        this.c = -1.0f;
        this.a = parcel.readFloat();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
    }
}
