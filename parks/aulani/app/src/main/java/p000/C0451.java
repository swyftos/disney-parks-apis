package p000;

import com.licel.jcardsim.base.AppletFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕϕϕψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0451 {

    /* JADX INFO: renamed from: Ѳ04720472ѲѲѲ0472, reason: contains not printable characters */
    private static final byte[] f2084047204720472 = {0, InterfaceC0400.f12450415, 4, 0};

    /* JADX INFO: renamed from: Ѳ047204720472ѲѲ0472, reason: contains not printable characters */
    private C0366 f20850472047204720472;

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472ѲѲ0472, reason: contains not printable characters */
    private C0366 f2087047204720472;

    /* JADX INFO: renamed from: ѲѲ04720472ѲѲ0472, reason: contains not printable characters */
    private C0366 f2089047204720472;

    /* JADX INFO: renamed from: ѲѲѲ04720472Ѳ0472, reason: contains not printable characters */
    private AbstractC0390 f2091047204720472;

    /* JADX INFO: renamed from: ѲѲѲѲ0472Ѳ0472, reason: contains not printable characters */
    private byte[] f209304720472;

    /* JADX INFO: renamed from: ѲѲѲ0472ѲѲ0472, reason: contains not printable characters */
    private Map<C0366, C0452> f209204720472 = new HashMap();

    /* JADX INFO: renamed from: Ѳ0472ѲѲ0472Ѳ0472, reason: contains not printable characters */
    private byte[] f2088047204720472 = C0408.m1498040F(C0397.f120904100410, (byte) 1);

    /* JADX INFO: renamed from: ѲѲ0472Ѳ0472Ѳ0472, reason: contains not printable characters */
    private short f2090047204720472 = 0;

    /* JADX INFO: renamed from: Ѳ04720472Ѳ0472Ѳ0472, reason: contains not printable characters */
    private byte[] f20860472047204720472 = C0408.m1498040F(2, (byte) 1);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕϕϕψ$ψϕψϕϕϕψ, reason: contains not printable characters */
    public static class C0452 {

        /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
        public static final byte f209404720472047204720472 = 2;

        /* JADX INFO: renamed from: Ѳ0472Ѳ04720472Ѳ0472, reason: contains not printable characters */
        public static final byte f20950472047204720472 = 0;

        /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
        public static final byte f20960472047204720472 = 1;

        /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
        public static final byte f209704720472 = 3;

        /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
        private AppletFactory f20980472047204720472;

        /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
        private byte f2099047204720472;

        /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
        private AbstractC0390 f2100047204720472;

        public C0452(AppletFactory appletFactory) {
            this.f20980472047204720472 = appletFactory;
            this.f2099047204720472 = (byte) 1;
        }

        public C0452(AbstractC0390 abstractC0390, byte b) {
            this.f2100047204720472 = abstractC0390;
            this.f2099047204720472 = b;
        }

        /* JADX INFO: renamed from: ѐ045004500450ѐ04500450, reason: contains not printable characters */
        public AbstractC0390 m167504500450045004500450() {
            return this.f2100047204720472;
        }

        /* JADX INFO: renamed from: ѐ0450ѐѐ045004500450, reason: contains not printable characters */
        public byte m16760450045004500450() {
            return this.f2099047204720472;
        }

        /* JADX INFO: renamed from: ѐѐѐѐ045004500450, reason: contains not printable characters */
        public AppletFactory m1677045004500450() {
            return this.f20980472047204720472;
        }
    }

    /* JADX INFO: renamed from: ѐѐ0450ѐ045004500450, reason: contains not printable characters */
    private byte[] m16520450045004500450(C0366 c0366) throws IOException {
        byte[] bArr = new byte[64];
        byte bM1336040D040D040D = c0366.m1336040D040D040D(bArr, (short) 0);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(f2084047204720472);
        byteArrayOutputStream.write(bM1336040D040D040D);
        byteArrayOutputStream.write(bArr, 0, bM1336040D040D040D);
        byteArrayOutputStream.write(0);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: а0430043004300430аа, reason: contains not printable characters */
    public synchronized InterfaceC0446 m16530430043004300430(InterfaceC0464 interfaceC0464) throws C0396 {
        C0473 c0473;
        C0473 c0474;
        AbstractC0390 abstractC0390M16720450045004500450 = m16720450045004500450(m166904500450045004500450());
        C0372.m1358040F040F(this.f20860472047204720472, (short) 0, (short) 2, (byte) 0);
        if (abstractC0390M16720450045004500450 == null) {
            c0474 = new C0473(new byte[]{105, C0444.f1670040C040C});
        } else {
            try {
                byte[] bArrM1498040F = C0408.m1498040F((short) (interfaceC0464.mo17330450045004500450() + 5), (byte) 1);
                this.f209304720472 = bArrM1498040F;
                bArrM1498040F[0] = interfaceC0464.mo1735045004500450();
                this.f209304720472[1] = interfaceC0464.mo1736045004500450();
                this.f209304720472[2] = interfaceC0464.mo173104500450045004500450();
                this.f209304720472[3] = interfaceC0464.mo17370450();
                this.f209304720472[4] = (byte) interfaceC0464.mo17330450045004500450();
                if (interfaceC0464.mo17330450045004500450() > 0) {
                    C0372.m1352040F040F040F040F(interfaceC0464.mo17320450045004500450(), (short) 0, this.f209304720472, (short) 5, (short) interfaceC0464.mo17330450045004500450());
                }
                abstractC0390M16720450045004500450.mo1415040E040E040E(new C0406(this.f209304720472));
                if (interfaceC0464.mo17340450045004500450() > 0 && interfaceC0464.mo17340450045004500450() < this.f2090047204720472) {
                    C0384.m1400040D040D040D040D(InterfaceC0400.f1253047404740474);
                }
                byte[] bArrM1498040F2 = C0408.m1498040F((short) (this.f2090047204720472 + 2), (byte) 1);
                C0372.m1352040F040F040F040F(this.f2088047204720472, (short) 0, bArrM1498040F2, (short) 0, this.f2090047204720472);
                C0372.m1353040F040F040F040F(bArrM1498040F2, this.f2090047204720472, InterfaceC0400.f126104740474);
                c0473 = new C0473(bArrM1498040F2);
            } catch (Throwable th) {
                C0372.m1353040F040F040F040F(this.f20860472047204720472, (short) 0, InterfaceC0400.f12520474047404740474);
                if (th instanceof C0416) {
                    C0372.m1353040F040F040F040F(this.f20860472047204720472, (short) 0, ((C0416) th).m1512040D040D040D());
                } else if (th instanceof C0384) {
                    C0372.m1353040F040F040F040F(this.f20860472047204720472, (short) 0, ((C0384) th).m1401040D040D040D());
                }
                byte[] bArrM1498040F3 = C0408.m1498040F((short) (this.f2090047204720472 + 2), (byte) 1);
                C0372.m1352040F040F040F040F(this.f2088047204720472, (short) 0, bArrM1498040F3, (short) 0, this.f2090047204720472);
                C0372.m1353040F040F040F040F(bArrM1498040F3, this.f2090047204720472, C0372.m1355040F040F040F(this.f20860472047204720472, (short) 0));
                c0473 = new C0473(bArrM1498040F3);
            }
            c0474 = c0473;
            C0372.m1358040F040F(this.f2088047204720472, (short) 0, (short) 255, (byte) 0);
            this.f2090047204720472 = (short) 0;
        }
        return c0474;
    }

    /* JADX INFO: renamed from: а043004300430ааа, reason: contains not printable characters */
    public C0452 m1654043004300430(C0366 c0366) {
        for (C0366 c0367 : this.f209204720472.keySet()) {
            if (c0367.equals(c0366)) {
                return this.f209204720472.get(c0367);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[DONT_GENERATE] */
    /* JADX INFO: renamed from: а04300430а0430аа, reason: contains not printable characters */
    public InterfaceC0446 m1655043004300430(InterfaceC0464 interfaceC0464) {
        C0366 c0366 = new C0366(interfaceC0464.mo17320450045004500450(), (short) 0, (byte) interfaceC0464.mo17320450045004500450().length);
        AbstractC0390 abstractC0390M16720450045004500450 = m16720450045004500450(c0366);
        C0366 c0367 = this.f2087047204720472;
        if (c0367 != null) {
            try {
                m16720450045004500450(c0367).m1413040D040D();
                C0408.m1496040D040D((byte) 2);
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
            } catch (Exception unused) {
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
            } catch (Throwable th) {
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
                throw th;
            }
        }
        if (abstractC0390M16720450045004500450 == null) {
            return null;
        }
        try {
            if (abstractC0390M16720450045004500450.mo1416040E040E040E040E()) {
                this.f2091047204720472 = abstractC0390M16720450045004500450;
                this.f2089047204720472 = this.f2087047204720472;
                this.f2087047204720472 = c0366;
                return m16530430043004300430(interfaceC0464);
            }
        } catch (Exception unused2) {
        } finally {
            if (C0467.m177804300430043004300430() != 0) {
                C0467.m179404300430();
            }
            this.f2091047204720472 = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: а04300430аааа, reason: contains not printable characters */
    public boolean m165604300430(C0366 c0366) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /* JADX INFO: renamed from: а0430а04300430аа, reason: contains not printable characters */
    public void m1657043004300430(byte[] bArr, short s, short s2) {
        this.f2090047204720472 = C0372.m1352040F040F040F040F(bArr, s, this.f2088047204720472, this.f2090047204720472, s2);
    }

    /* JADX INFO: renamed from: а0430а0430ааа, reason: contains not printable characters */
    public void m165804300430(C0366 c0366, AppletFactory appletFactory) {
        if (m1654043004300430(c0366) != null) {
            throw new C0396((short) 4);
        }
        this.f209204720472.put(c0366, new C0452(appletFactory));
        this.f20850472047204720472 = c0366;
    }

    /* JADX INFO: renamed from: а0430аа0430аа, reason: contains not printable characters */
    public void m165904300430(C0366 c0366, AbstractC0390 abstractC0390) {
        C0452 c0452M1654043004300430;
        C0366 c0367;
        if (c0366 != null || (c0367 = this.f20850472047204720472) == null) {
            c0452M1654043004300430 = c0366 != null ? m1654043004300430(c0366) : null;
        } else {
            c0452M1654043004300430 = m1654043004300430(c0367);
        }
        if (c0452M1654043004300430 == null) {
            throw new C0396((short) 4);
        }
        c0452M1654043004300430.f2099047204720472 = (byte) 3;
        c0452M1654043004300430.f2100047204720472 = abstractC0390;
        this.f20850472047204720472 = null;
    }

    /* JADX INFO: renamed from: а0430ааааа, reason: contains not printable characters */
    public C0366 m16600430() {
        return this.f2089047204720472;
    }

    /* JADX INFO: renamed from: аа043004300430аа, reason: contains not printable characters */
    public void m1661043004300430(C0366 c0366) {
        this.f2087047204720472 = c0366;
    }

    /* JADX INFO: renamed from: аа04300430ааа, reason: contains not printable characters */
    public C0366 m166204300430(byte[] bArr, short s, byte b) {
        for (C0366 c0366 : this.f209204720472.keySet()) {
            if (c0366.m1339040D040D(bArr, s, b)) {
                return c0366;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: аа0430а0430аа, reason: contains not printable characters */
    public void m166304300430() {
        try {
            C0408.m1496040D040D((byte) 2);
        } catch (Exception unused) {
        }
        try {
            C0408.m1496040D040D((byte) 1);
        } catch (Exception unused2) {
        }
        byte[] bArr = this.f2088047204720472;
        C0372.m1358040F040F(bArr, (short) 0, (short) bArr.length, (byte) 0);
        this.f2090047204720472 = (short) 0;
        this.f2087047204720472 = null;
        this.f2089047204720472 = null;
        this.f20850472047204720472 = null;
    }

    /* JADX INFO: renamed from: аа0430аааа, reason: contains not printable characters */
    public InterfaceC0380 m16640430(C0366 c0366, byte b) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: ааа04300430аа, reason: contains not printable characters */
    public InterfaceC0446 m166504300430(C0366 c0366) {
        AbstractC0390 abstractC0390M16720450045004500450 = m16720450045004500450(c0366);
        C0366 c0367 = this.f2087047204720472;
        if (c0367 != null) {
            try {
                m16720450045004500450(c0367).m1413040D040D();
                C0408.m1496040D040D((byte) 2);
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
            } catch (Exception unused) {
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
            } catch (Throwable th) {
                if (C0467.m177804300430043004300430() != 0) {
                    C0467.m179404300430();
                }
                throw th;
            }
        }
        if (abstractC0390M16720450045004500450 == null) {
            return null;
        }
        try {
            C0408.m1496040D040D((byte) 1);
            if (abstractC0390M16720450045004500450.mo1416040E040E040E040E()) {
                this.f2091047204720472 = abstractC0390M16720450045004500450;
                this.f2089047204720472 = this.f2087047204720472;
                this.f2087047204720472 = c0366;
                return m16530430043004300430(new C0485(m16520450045004500450(c0366)));
            }
        } catch (Exception unused2) {
        } finally {
            if (C0467.m177804300430043004300430() != 0) {
                C0467.m179404300430();
            }
            this.f2091047204720472 = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: ааа0430ааа, reason: contains not printable characters */
    public boolean m16660430(AbstractC0390 abstractC0390) {
        return abstractC0390 == this.f2091047204720472;
    }

    /* JADX INFO: renamed from: аааа0430аа, reason: contains not printable characters */
    public short m16670430(byte[] bArr, short s) {
        byte[] bArr2 = this.f209304720472;
        if (bArr2[4] == 0) {
            return (short) 0;
        }
        C0372.m1352040F040F040F040F(bArr2, s, bArr, s, (short) (bArr2.length - s));
        return (short) (this.f209304720472.length - s);
    }

    /* JADX INFO: renamed from: ааааа0430а, reason: contains not printable characters */
    public void m16680430() {
        m166304300430();
        this.f209204720472.clear();
    }

    /* JADX INFO: renamed from: ѐ04500450ѐ045004500450, reason: contains not printable characters */
    public C0366 m166904500450045004500450() {
        return this.f2087047204720472;
    }

    /* JADX INFO: renamed from: ѐ0450ѐ0450045004500450, reason: contains not printable characters */
    public AppletFactory m167004500450045004500450(C0366 c0366) {
        C0452 c0452M1654043004300430;
        if (c0366 == null || (c0452M1654043004300430 = m1654043004300430(c0366)) == null) {
            return null;
        }
        return c0452M1654043004300430.m1677045004500450();
    }

    /* JADX INFO: renamed from: ѐѐ04500450045004500450, reason: contains not printable characters */
    public byte m167104500450045004500450() {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /* JADX INFO: renamed from: ѐѐѐ0450045004500450, reason: contains not printable characters */
    public AbstractC0390 m16720450045004500450(C0366 c0366) {
        C0452 c0452M1654043004300430;
        if (c0366 == null || (c0452M1654043004300430 = m1654043004300430(c0366)) == null) {
            return null;
        }
        return c0452M1654043004300430.m167504500450045004500450();
    }
}
