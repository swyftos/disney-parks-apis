package com.microblink.blinkcard.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl;

/* JADX INFO: loaded from: classes3.dex */
public class Quadrilateral implements Parcelable {
    public static final Parcelable.Creator<Quadrilateral> CREATOR = new b();
    private Point a;
    private Point b;
    private Point c;
    private Point d;
    private int e;
    private boolean f;

    public Quadrilateral() {
        this.e = -1;
        this.f = false;
        d(100, 100, CheckInRepositoryImpl.CODE_UNCLAIMED_GUESTS, CheckInRepositoryImpl.CODE_UNCLAIMED_GUESTS, 1);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Quadrilateral clone() {
        Quadrilateral quadrilateral = new Quadrilateral(this.a, this.b, this.c, this.d);
        quadrilateral.c(this.f);
        quadrilateral.b(this.e);
        return quadrilateral;
    }

    public void b(int i) {
        this.e = i;
    }

    public void c(boolean z) {
        this.f = z;
    }

    public void d(int i, int i2, int i3, int i4, int i5) {
        com.microblink.blinkcard.util.b.k(this, "Setting margins: top={}, bottom={}, left={}, right={}", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        if (i5 == 1 || i5 == 9) {
            float f = i4;
            float f2 = i;
            this.a = new Point(f, f2);
            float f3 = i3;
            this.b = new Point(f3, f2);
            float f4 = i2;
            this.c = new Point(f, f4);
            this.d = new Point(f3, f4);
            return;
        }
        float f5 = i3;
        float f6 = i;
        this.a = new Point(f5, f6);
        float f7 = i2;
        this.b = new Point(f5, f7);
        float f8 = i4;
        this.c = new Point(f8, f6);
        this.d = new Point(f8, f7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(Point point, Point point2, Point point3, Point point4) {
        this.a = point;
        this.b = point2;
        this.c = point3;
        this.d = point4;
    }

    public String toString() {
        return "Quadrilateral{mUpperLeft=" + this.a + ", mUpperRight=" + this.b + ", mLowerLeft=" + this.c + ", mLowerRight=" + this.d + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, 0);
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeInt(this.e);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
    }

    public Quadrilateral(Point point, Point point2, Point point3, Point point4) {
        this.e = -1;
        this.f = false;
        e(point, point2, point3, point4);
    }

    @Keep
    public Quadrilateral(float[] fArr) {
        this.e = -1;
        this.f = false;
        e(new Point(fArr[0], fArr[1]), new Point(fArr[2], fArr[3]), new Point(fArr[6], fArr[7]), new Point(fArr[4], fArr[5]));
    }

    protected Quadrilateral(Parcel parcel) {
        this.e = -1;
        this.f = false;
        this.a = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.b = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.c = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.d = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.e = parcel.readInt();
        this.f = parcel.readByte() != 0;
    }
}
