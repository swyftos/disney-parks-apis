package p000;

import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδααδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0214 {

    /* JADX INFO: renamed from: с04410441с04410441с, reason: contains not printable characters */
    public static final int f7520441044104410441 = 2;

    /* JADX INFO: renamed from: с0441с044104410441с, reason: contains not printable characters */
    public static final int f7530441044104410441 = 1;

    /* JADX INFO: renamed from: с0441сс04410441с, reason: contains not printable characters */
    public static final int f754044104410441 = 1;

    /* JADX INFO: renamed from: сс0441с04410441с, reason: contains not printable characters */
    public static final int f755044104410441 = 1;

    /* JADX INFO: renamed from: ссс044104410441с, reason: contains not printable characters */
    public static final int f756044104410441 = 31;

    /* JADX INFO: renamed from: с04410441044104410441с, reason: contains not printable characters */
    private final int f75704410441044104410441;

    /* JADX INFO: renamed from: сс0441044104410441с, reason: contains not printable characters */
    private final EnumC0215 f7580441044104410441;

    /* JADX INFO: renamed from: сссссс0441, reason: contains not printable characters */
    private final byte[] f7590441;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδααδα$αααδαδα, reason: contains not printable characters */
    public enum EnumC0215 {
        f76304410441((byte) -128),
        f76504410441((byte) 0),
        f761044104410441((byte) 64),
        f76604410441((byte) -64),
        f762044104410441(f764044104410441);


        /* JADX INFO: renamed from: сс04410441сс0441, reason: contains not printable characters */
        private static final byte f764044104410441 = -32;

        /* JADX INFO: renamed from: сссс0441с0441, reason: contains not printable characters */
        private final byte f76704410441;

        EnumC0215(byte b) {
            this.f76704410441 = b;
        }

        /* JADX INFO: renamed from: ѓ04530453ѓ0453ѓѓ, reason: contains not printable characters */
        public static EnumC0215 m1044045304530453(byte b) {
            for (EnumC0215 enumC0215 : values()) {
                if (enumC0215.f76704410441 == (b & f764044104410441)) {
                    return enumC0215;
                }
            }
            throw new EnumConstantNotPresentException(EnumC0215.class, HexUtils.toHex((byte) (b & f764044104410441)));
        }
    }

    public C0214(EnumC0215 enumC0215, int i, byte... bArr) {
        if (i > 31) {
            throw new IllegalArgumentException(C0441.m1557040F040F040F040F("}\u0007Z1\u0004R-7[${b 7R8\u0004aZ~N70V)\rTbvV1}\u0006%yb.", (char) (C0420.m1522046D046D() ^ 831682874), (char) (C0419.m1520046D046D046D() ^ 402053495), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        }
        this.f7580441044104410441 = enumC0215;
        this.f75704410441044104410441 = i;
        this.f7590441 = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0214)) {
            return false;
        }
        C0214 c0214 = (C0214) obj;
        return this.f75704410441044104410441 == c0214.f75704410441044104410441 && Arrays.equals(this.f7590441, c0214.f7590441) && this.f7580441044104410441 == c0214.f7580441044104410441;
    }

    public int hashCode() {
        EnumC0215 enumC0215 = this.f7580441044104410441;
        int iHashCode = (((enumC0215 != null ? enumC0215.hashCode() : 0) * 31) + this.f75704410441044104410441) * 31;
        byte[] bArr = this.f7590441;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    /* JADX INFO: renamed from: ѓ0453045304530453ѓѓ, reason: contains not printable characters */
    public boolean m10390453045304530453() {
        return this.f7580441044104410441 == EnumC0215.f762044104410441 && this.f75704410441044104410441 == 1;
    }

    /* JADX INFO: renamed from: ѓ0453ѓ04530453ѓѓ, reason: contains not printable characters */
    public byte[] m1040045304530453() {
        return ArrayUtils.copy(this.f7590441);
    }

    /* JADX INFO: renamed from: ѓ0453ѓѓѓ0453ѓ, reason: contains not printable characters */
    public EnumC0215 m104104530453() {
        return this.f7580441044104410441;
    }

    /* JADX INFO: renamed from: ѓѓ045304530453ѓѓ, reason: contains not printable characters */
    public int m1042045304530453() {
        return this.f75704410441044104410441;
    }

    /* JADX INFO: renamed from: ѓѓѓѓѓ0453ѓ, reason: contains not printable characters */
    public byte[] m10430453() {
        byte[] bArr = new byte[this.f7590441.length + 1];
        int i = 0;
        bArr[0] = (byte) (this.f7580441044104410441.f76704410441 | (this.f75704410441044104410441 & 255));
        int length = this.f7590441.length;
        int i2 = 1;
        while (i < length) {
            bArr[i2] = this.f7590441[i];
            i++;
            i2++;
        }
        return bArr;
    }
}
