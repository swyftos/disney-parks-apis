package com.microblink.blinkcard.image.highres;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class JpegHighResImageWrapper implements HighResImageWrapper {
    public static final Parcelable.Creator<JpegHighResImageWrapper> CREATOR = new Parcelable.Creator<JpegHighResImageWrapper>() { // from class: com.microblink.blinkcard.image.highres.JpegHighResImageWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JpegHighResImageWrapper createFromParcel(Parcel parcel) {
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            return new JpegHighResImageWrapper(bArr, parcel.readInt(), 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JpegHighResImageWrapper[] newArray(int i) {
            return new JpegHighResImageWrapper[i];
        }
    };
    private byte[] IlIllIlIIl;
    private final int IllIIIllII;
    private boolean llIIIlllll;
    private Image llIIlIlIIl;

    /* synthetic */ JpegHighResImageWrapper(byte[] bArr, int i, int i2) {
        this(bArr, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public void dispose() {
        if (this.llIIIlllll) {
            return;
        }
        this.llIIIlllll = true;
        Image image = this.llIIlIlIIl;
        if (image != null) {
            image.dispose();
            this.llIIlIlIIl = null;
        }
        this.IlIllIlIIl = null;
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public Image getImage() {
        if (this.llIIIlllll) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.llIIlIlIIl == null) {
            this.llIIlIlIIl = ImageBuilder.buildImageFromJpegBytes(this.IlIllIlIIl, this.IllIIIllII);
        }
        return this.llIIlIlIIl;
    }

    @Override // com.microblink.blinkcard.image.highres.HighResImageWrapper
    public void saveToFile(File file) throws IOException {
        if (this.llIIIlllll) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        FileChannel channel = new FileOutputStream(file, false).getChannel();
        channel.write(ByteBuffer.wrap(this.IlIllIlIIl));
        channel.close();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.llIIIlllll) {
            return;
        }
        parcel.writeInt(this.IlIllIlIIl.length);
        parcel.writeByteArray(this.IlIllIlIIl);
        parcel.writeInt(this.IllIIIllII);
    }

    JpegHighResImageWrapper(byte[] bArr, Orientation orientation) {
        this(bArr, orientation.intValue());
    }

    private JpegHighResImageWrapper(byte[] bArr, int i) {
        this.llIIIlllll = false;
        this.IlIllIlIIl = bArr;
        this.IllIIIllII = i;
    }
}
