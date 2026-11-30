package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.media.Image;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class z51 extends ec2 implements hx {
    public static final z51 b = new z51();

    public z51() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Image image = (Image) obj;
        vc0.j(image, StorageUtil.StorageKeyNames.IMAGE);
        if (image.getFormat() != 256) {
            throw new IllegalArgumentException("Unsupported ImageFormat " + image.getFormat());
        }
        ByteBuffer buffer = image.getPlanes()[0].getBuffer();
        int iCapacity = buffer.capacity();
        byte[] bArr = new byte[iCapacity];
        buffer.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, iCapacity);
        vc0.i(bitmapDecodeByteArray, "{\n            val buffer… 0, bytes.size)\n        }");
        return bitmapDecodeByteArray;
    }
}
