package com.microblink.blinkcard.image.highres;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.secured.IlIllIlllI;
import com.microblink.blinkcard.secured.lIIIIIlIlI;
import com.microblink.blinkcard.secured.llllllIllI;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface HighResImageWrapper extends Parcelable {

    /* JADX INFO: compiled from: line */
    public static final class Factory {
        @SuppressLint({"NewApi"})
        public static HighResImageWrapper createFromFrame(llllllIllI llllllilli, Orientation orientation) {
            if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
                throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
            }
            if (llllllilli instanceof IlIllIlllI) {
                IlIllIlllI ilIllIlllI = (IlIllIlllI) llllllilli;
                int format = ilIllIlllI.llIIlIlIIl.getFormat();
                if (format == 35) {
                    return new YuvHighResImageWrapper(ilIllIlllI, orientation);
                }
                if (format == 256) {
                    ByteBuffer buffer = ilIllIlllI.llIIlIlIIl.getPlanes()[0].getBuffer();
                    byte[] bArr = new byte[buffer.capacity()];
                    buffer.get(bArr);
                    return new JpegHighResImageWrapper(bArr, orientation);
                }
            } else if (llllllilli instanceof lIIIIIlIlI) {
                return new JpegHighResImageWrapper(((lIIIIIlIlI) llllllilli).llIIlIlIIl, orientation);
            }
            throw new IllegalArgumentException("Camera image must be in YUV_420_888 or JPEG format. Other formats are not supported!");
        }
    }

    void dispose();

    Image getImage();

    void saveToFile(File file) throws IOException;
}
