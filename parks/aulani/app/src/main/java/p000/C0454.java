package p000;

import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕψψψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0454 {

    /* JADX INFO: renamed from: Ѹ04780478ѸѸѸѸ, reason: contains not printable characters */
    private static final int f210204780478 = 22;

    /* JADX INFO: renamed from: ѸѸ0478ѸѸѸѸ, reason: contains not printable characters */
    private static final byte[] f21030478 = HexUtils.toBytes("000000000000000000 02 00");

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕψψψψ$ψϕϕψψψψ, reason: contains not printable characters */
    public static class C0455 {

        /* JADX INFO: renamed from: Ѹ0478Ѹ0478ѸѸѸ, reason: contains not printable characters */
        private final byte[] f210404780478;

        /* JADX INFO: renamed from: ѸѸѸ0478ѸѸѸ, reason: contains not printable characters */
        private final byte[] f21050478;

        public C0455(byte[] bArr, byte[] bArr2) {
            this.f21050478 = ArrayUtils.copy(bArr);
            this.f210404780478 = ArrayUtils.copy(bArr2);
        }

        /* JADX INFO: renamed from: о043Eооооо, reason: contains not printable characters */
        public byte[] m1679043E() {
            return ArrayUtils.copy(this.f21050478);
        }

        /* JADX INFO: renamed from: ѼѼ047C047C047C047C047C, reason: contains not printable characters */
        public byte[] m1680047C047C047C047C047C() {
            return ArrayUtils.copy(this.f210404780478);
        }
    }

    private C0454() {
    }

    /* JADX INFO: renamed from: оо043Eоооо, reason: contains not printable characters */
    public static C0455 m1678043E(SymmetricKeyPair symmetricKeyPair, short s) {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        byte b = 1;
        while (fluentOutputStream.size() < f210204780478) {
            fluentOutputStream.write(symmetricKeyPair.macKey().cmac(new FluentOutputStream().write(ByteUtils.shortToByteArray(s)).write(f21030478).write(ByteUtils.shortToByteArray((short) 176)).write(b).toByteArray()));
            b = (byte) (b + 1);
        }
        byte[] byteArray = fluentOutputStream.toByteArray();
        return new C0455(new FluentOutputStream().write(ByteUtils.shortToByteArray(s)).write(Arrays.copyOfRange(byteArray, 0, 6)).toByteArray(), Arrays.copyOfRange(byteArray, 6, f210204780478));
    }
}
