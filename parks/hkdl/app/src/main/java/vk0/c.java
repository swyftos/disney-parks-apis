package vk0;

import com.twobigears.audio360exo2.OpusJNI;
import com.venuenext.vncoredata.data.Device;
import e6.f;
import e6.g;
import e6.h;
import e6.i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class c extends h<f, i, d> {
    private final int o;
    private final int p;
    private final int q;
    private final long r;
    private int s;

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [vk0.d] */
    public c(int i, int i2, int i3, List<byte[]> list) throws e6.e {
        int i4;
        int i5;
        super(new f[i], new i[i2]);
        if (!OpusJNI.a) {
            throw new d("Failed to load decoder native libraries.");
        }
        byte[] bArr = list.get(0);
        if (bArr.length < 19) {
            throw new d("Header size is too small.");
        }
        int i6 = bArr[9] & 255;
        this.o = i6;
        int iE = E(bArr, 10);
        int iE2 = E(bArr, 16);
        byte[] bArr2 = new byte[Device.SystemSettings.BRIGHTNESS_MAX_VALUE];
        if (bArr[18] == 0) {
            if (i6 > 2) {
                throw new d("Invalid Header, missing stream map.");
            }
            i5 = i6 == 2 ? 1 : 0;
            bArr2[0] = 0;
            bArr2[1] = 1;
            i4 = 1;
        } else {
            if (bArr.length < i6 + 21) {
                throw new d("Header size is too small.");
            }
            i4 = bArr[19] & 255;
            int i7 = bArr[20] & 255;
            System.arraycopy(bArr, 21, bArr2, 0, i6);
            i5 = i7;
        }
        if (list.size() != 3) {
            this.p = iE;
            this.q = 3840;
        } else {
            if (list.get(1).length != 8 || list.get(2).length != 8) {
                throw new d("Invalid Codec Delay or Seek Preroll");
            }
            long j = ByteBuffer.wrap(list.get(1)).order(ByteOrder.nativeOrder()).getLong();
            long j2 = ByteBuffer.wrap(list.get(2)).order(ByteOrder.nativeOrder()).getLong();
            this.p = D(j);
            this.q = D(j2);
        }
        long jOpusInit = OpusJNI.opusInit(48000, i6, i4, i5, iE2, bArr2);
        this.r = jOpusInit;
        if (jOpusInit == 0) {
            throw new d("Failed to initialize decoder");
        }
        w(i3);
    }

    private static int D(long j) {
        return (int) ((j * 48000) / 1000000000);
    }

    private static int E(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d l(f fVar, i iVar, boolean z) {
        if (z) {
            OpusJNI.opusReset(this.r);
            this.s = fVar.f == 0 ? this.p : this.q;
        }
        ByteBuffer byteBuffer = fVar.d;
        int iOpusDecode = OpusJNI.opusDecode(this.r, fVar.f, byteBuffer, byteBuffer.limit(), iVar, 48000, this.o);
        if (iOpusDecode < 0) {
            return new d("Decode error: " + iOpusDecode);
        }
        ByteBuffer byteBuffer2 = iVar.f;
        byteBuffer2.position(0);
        byteBuffer2.limit(iOpusDecode);
        int i = this.s;
        if (i <= 0) {
            return null;
        }
        int i2 = this.o * 2;
        int i3 = i * i2;
        if (iOpusDecode <= i3) {
            this.s = i - (iOpusDecode / i2);
            byteBuffer2.position(iOpusDecode);
            return null;
        }
        this.s = 0;
        byteBuffer2.position(i3);
        return null;
    }

    public int B() {
        return this.o;
    }

    public int C() {
        return 48000;
    }

    public String getName() {
        return "libopus";
    }

    public f i() {
        return new f(2);
    }

    public void release() {
        super.release();
        OpusJNI.opusClose(this.r);
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public i j() {
        return new i(new g.a() { // from class: vk0.b
            public final void a(g gVar) {
                this.a.t((i) gVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public d k(Throwable th) {
        return new d("Unexpected Opus decoder exception", th);
    }
}
