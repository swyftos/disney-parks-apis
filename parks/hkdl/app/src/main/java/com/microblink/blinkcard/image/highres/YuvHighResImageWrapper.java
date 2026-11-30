package com.microblink.blinkcard.image.highres;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import xg0.r1;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class YuvHighResImageWrapper implements HighResImageWrapper {
    public static final Parcelable.Creator<YuvHighResImageWrapper> CREATOR = new a();
    private Image a;
    private boolean b = false;

    public class a implements Parcelable.Creator<YuvHighResImageWrapper> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public YuvHighResImageWrapper createFromParcel(Parcel parcel) {
            return new YuvHighResImageWrapper((Image) parcel.readParcelable(Image.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public YuvHighResImageWrapper[] newArray(int i) {
            return new YuvHighResImageWrapper[i];
        }
    }

    YuvHighResImageWrapper(r1 r1Var, gg0.a aVar) {
        this.a = ImageBuilder.a(r1Var.a, aVar, Rectangle.b()).a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Image image;
        if (this.b || (image = this.a) == null) {
            return;
        }
        parcel.writeParcelable(image, i);
    }

    YuvHighResImageWrapper(Image image) {
        this.a = image;
    }
}
