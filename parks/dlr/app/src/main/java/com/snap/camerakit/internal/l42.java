package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l42 extends u25 {
    public static final int i = Float.floatToIntBits(Float.NaN);

    @Override // com.snap.camerakit.internal.fw1
    public final void b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferC;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.b.c;
        if (i3 == 536870912) {
            byteBufferC = c((i2 / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits == i) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBufferC.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else {
            if (i3 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferC = c(i2);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition) & UByte.MAX_VALUE) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == i) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBufferC.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
    }

    @Override // com.snap.camerakit.internal.u25
    public final es0 d(es0 es0Var) throws bc1 {
        int i2 = es0Var.c;
        if (i2 == 536870912 || i2 == 805306368 || i2 == 4) {
            return i2 != 4 ? new es0(es0Var.a, es0Var.b, 4) : es0.e;
        }
        throw new bc1(es0Var);
    }
}
