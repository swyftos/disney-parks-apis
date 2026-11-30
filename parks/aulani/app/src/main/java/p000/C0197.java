package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδδαδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0197 {

    /* JADX INFO: renamed from: с044104410441с04410441, reason: contains not printable characters */
    public static final int f70104410441044104410441 = 1;

    /* JADX INFO: renamed from: с04410441сс04410441, reason: contains not printable characters */
    private static final Logger f7020441044104410441 = LoggerFactory.getLogger((Class<?>) C0197.class);

    /* JADX INFO: renamed from: с0441с0441с04410441, reason: contains not printable characters */
    public static final int f7030441044104410441 = 517;

    /* JADX INFO: renamed from: сс04410441с04410441, reason: contains not printable characters */
    public static final int f7040441044104410441 = 3;

    /* JADX INFO: renamed from: ссс0441с04410441, reason: contains not printable characters */
    public static final int f705044104410441 = 23;

    /* JADX INFO: renamed from: с0441сс044104410441, reason: contains not printable characters */
    private int f7060441044104410441;

    /* JADX INFO: renamed from: сссс044104410441, reason: contains not printable characters */
    private int f707044104410441;

    public C0197() {
        m9960453045304530453(23);
    }

    /* JADX INFO: renamed from: ѓ04530453045304530453ѓ, reason: contains not printable characters */
    private List<byte[]> m99204530453045304530453(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int iMin = Math.min(i, byteArrayInputStream.available());
            byte[] bArr2 = new byte[iMin];
            if (byteArrayInputStream.read(bArr2, 0, iMin) != iMin) {
                throw new IllegalStateException(C0441.m1559040F040F040F("6PWYQO\n]W\u0007XJEG\u0002Cyscp\u001calhe\u0017_cdhf\u0011CC@2-8i@002*c62-ISRFJBy\u001a(\u001b+", (char) (C0419.m1520046D046D046D() ^ 402053556), (char) (C0420.m1522046D046D() ^ 831682817)));
            }
            arrayList.add(bArr2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ѓ0453ѓ045304530453ѓ, reason: contains not printable characters */
    private static byte[] m9930453045304530453(byte[] bArr, byte b) {
        if (bArr == null) {
            return new byte[]{b};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        int i = 0;
        int i2 = 1;
        while (i < length) {
            bArr2[i2] = bArr[i];
            i++;
            i2++;
        }
        bArr2[0] = b;
        return bArr2;
    }

    /* JADX INFO: renamed from: ѓ04530453ѓ04530453ѓ, reason: contains not printable characters */
    public int m9940453045304530453() {
        return this.f707044104410441;
    }

    /* JADX INFO: renamed from: ѓ0453ѓѓ04530453ѓ, reason: contains not printable characters */
    public List<C0214> m995045304530453(byte[] bArr) {
        C0214 c0214;
        ArrayList arrayList = new ArrayList();
        List<byte[]> listM99204530453045304530453 = m99204530453045304530453(bArr, this.f7060441044104410441);
        int size = listM99204530453045304530453.size();
        if (size == 1) {
            arrayList.add(new C0214(C0214.EnumC0215.f76604410441, 0, bArr));
            return arrayList;
        }
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                c0214 = new C0214(C0214.EnumC0215.f76304410441, size - 1, listM99204530453045304530453.get(i));
            } else {
                int i2 = size - 1;
                if (i == i2) {
                    c0214 = new C0214(C0214.EnumC0215.f761044104410441, 0, listM99204530453045304530453.get(i));
                } else {
                    arrayList.add(new C0214(C0214.EnumC0215.f76504410441, i2 - i, listM99204530453045304530453.get(i)));
                }
            }
            arrayList.add(c0214);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ѓѓ0453045304530453ѓ, reason: contains not printable characters */
    public void m9960453045304530453(int i) {
        if (i < 23 || i > 517) {
            throw new IllegalArgumentException(C0441.m1559040F040F040F("Uyztojv+QY['sj|hV=", (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0419.m1520046D046D046D() ^ 402053595)) + i);
        }
        this.f707044104410441 = i - 3;
        int i2 = i - 4;
        this.f7060441044104410441 = i2;
        Integer.valueOf(i2);
    }

    /* JADX INFO: renamed from: ѓѓ0453ѓ04530453ѓ, reason: contains not printable characters */
    public List<C0214> m997045304530453(C0210 c0210) {
        if (c0210.m1028045304530453() == null || c0210.m1028045304530453().length <= this.f7060441044104410441) {
            return Collections.singletonList(new C0214(C0214.EnumC0215.f762044104410441, 1, m9930453045304530453(c0210.m1028045304530453(), c0210.m103004530453())));
        }
        throw new IllegalArgumentException(GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("b6S\u0002\u0010dA(\"x\u007f\u0017v+dzN\f\u0018&u\u0019m7x\u00100h\u001e-@,un3vQ?JA\u001d\\", (char) (C0420.m1522046D046D() ^ 831683056), (char) (C0418.m1516046D046D046D() ^ 1672317500))).append(this.f7060441044104410441).append(C0441.m1559040F040F040F("\u007f,-;Q\u001bv_\u0014\"y}", (char) (C0419.m1520046D046D046D() ^ 402053385), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)))).append(c0210.m1028045304530453().length).toString());
    }

    /* JADX INFO: renamed from: ѓѓѓ045304530453ѓ, reason: contains not printable characters */
    public C0214 m998045304530453(byte[] bArr) {
        if (bArr.length <= this.f707044104410441) {
            return new C0214(C0214.EnumC0215.m1044045304530453(bArr[0]), (byte) (bArr[0] & 31), bArr.length > 1 ? Arrays.copyOfRange(bArr, 1, bArr.length) : new byte[0]);
        }
        throw new IllegalArgumentException(GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("s\u001f\r\u0012\u0017\u000e\u0016\u001bE\u0007\u0013\u0007\u001b@\r\u007f\u0016<\u000f\u0004\u0014}7{\u000ewxwuus<-Mwvx\u007flj?$", (char) (C0418.m1516046D046D046D() ^ 1672317692), (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))).append(this.f707044104410441).append(C0441.m1559040F040F040F("!<\u0001W-\u0001\rUonB\n", (char) (C0420.m1522046D046D() ^ 831682885), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)))).append(bArr.length).toString());
    }
}
