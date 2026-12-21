package com.microblink.blinkcard.image.highres;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import com.microblink.blinkcard.secured.IlIllIlllI;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class YuvHighResImageWrapper implements HighResImageWrapper {
    public static final Parcelable.Creator<YuvHighResImageWrapper> CREATOR = new Parcelable.Creator<YuvHighResImageWrapper>() { // from class: com.microblink.blinkcard.image.highres.YuvHighResImageWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public YuvHighResImageWrapper createFromParcel(Parcel parcel) {
            return new YuvHighResImageWrapper((Image) parcel.readParcelable(Image.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public YuvHighResImageWrapper[] newArray(int i) {
            return new YuvHighResImageWrapper[i];
        }
    };
    private boolean IlIllIlIIl = false;
    private Image llIIlIlIIl;

    YuvHighResImageWrapper(IlIllIlllI ilIllIlllI, Orientation orientation) {
        this.llIIlIlIIl = ImageBuilder.buildInputImageFromCamera2Image(ilIllIlllI.llIIlIlIIl, orientation, Rectangle.getDefaultROI()).llIIIlllll();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public void dispose() {
        if (this.IlIllIlIIl) {
            return;
        }
        this.IlIllIlIIl = true;
        Image image = this.llIIlIlIIl;
        if (image != null) {
            image.dispose();
            this.llIIlIlIIl = null;
        }
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public Image getImage() {
        if (this.IlIllIlIIl) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        return this.llIIlIlIIl;
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public void saveToFile(File file) throws IOException {
        if (this.IlIllIlIIl) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        Bitmap bitmapConvertToBitmap = this.llIIlIlIIl.convertToBitmap();
        if (bitmapConvertToBitmap != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapConvertToBitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Image image;
        if (this.IlIllIlIIl || (image = this.llIIlIlIIl) == null) {
            return;
        }
        parcel.writeParcelable(image, i);
    }

    YuvHighResImageWrapper(Image image) {
        this.llIIlIlIIl = image;
    }
}
