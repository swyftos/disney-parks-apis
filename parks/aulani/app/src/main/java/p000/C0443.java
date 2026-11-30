package p000;

import com.licel.jcardsim.base.AppletFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψψψψϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0443 implements InterfaceC0483 {
    public C0443() {
        C0408.m1486040D040D040D040D();
    }

    public C0443(byte b) {
        this();
        C0406.m1462040D040D040D040D(b);
    }

    /* JADX INFO: renamed from: а0430а0430а04300430, reason: contains not printable characters */
    private C0366 m15650430043004300430(C0366 c0366, byte[] bArr, short s, byte b) throws RuntimeException {
        C0366 c0366M166904500450045004500450 = C0467.m17870430043004300430().m166904500450045004500450();
        try {
            try {
                C0467.m17870430043004300430().m1661043004300430(c0366);
                AppletFactory appletFactoryM167004500450045004500450 = C0467.m17870430043004300430().m167004500450045004500450(c0366);
                if (appletFactoryM167004500450045004500450 == null) {
                    C0396.m1434040F040F((short) 4);
                }
                appletFactoryM167004500450045004500450.install(bArr, Short.valueOf(s), Byte.valueOf(b));
                C0467.m17870430043004300430().m1661043004300430(c0366M166904500450045004500450);
                return c0366;
            } catch (Exception e) {
                if (!(e instanceof C0396)) {
                    throw new RuntimeException("CreateApplet failed - message:" + e.getMessage() + ", cause: " + e.getCause());
                }
                throw new RuntimeException("CreateApplet failed - message:" + e.getMessage() + ", cause: " + e.getCause() + " Javacard reason: " + ((int) ((C0396) e).m1401040D040D040D()));
            }
        } catch (Throwable th) {
            C0467.m17870430043004300430().m1661043004300430(c0366M166904500450045004500450);
            throw th;
        }
    }

    /* JADX INFO: renamed from: аа04300430а04300430, reason: contains not printable characters */
    private C0366 m15660430043004300430(C0366 c0366, AppletFactory appletFactory) throws C0396 {
        if (appletFactory == null) {
            C0396.m1434040F040F((short) 1);
        }
        C0467.m17870430043004300430().m165804300430(c0366, appletFactory);
        return c0366;
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450045004500450ѐ0450, reason: contains not printable characters */
    public void mo156704500450045004500450() {
        C0467.m17870430043004300430().m166304300430();
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ04500450ѐ0450ѐ0450, reason: contains not printable characters */
    public AbstractC0390 mo15680450045004500450(C0366 c0366) {
        return C0467.m17870430043004300430().m16720450045004500450(c0366);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ04500450ѐѐ04500450, reason: contains not printable characters */
    public InterfaceC0446 mo15690450045004500450(InterfaceC0464 interfaceC0464) throws C0396 {
        return C0467.m1807043004300430(interfaceC0464);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450ѐ04500450ѐ0450, reason: contains not printable characters */
    public C0366 mo15700450045004500450(C0366 c0366, AppletFactory appletFactory, byte[] bArr, short s, byte b) throws C0396 {
        m15660430043004300430(c0366, appletFactory);
        return m15650430043004300430(c0366, bArr, s, b);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450ѐѐѐ04500450, reason: contains not printable characters */
    public InterfaceC0446 mo1571045004500450(C0366 c0366) throws C0396 {
        return C0467.m181204300430(c0366);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐ045004500450ѐ0450, reason: contains not printable characters */
    public C0366 mo15720450045004500450(byte[] bArr, short s, byte b) {
        return C0467.m1790043004300430(bArr, s, b);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐ0450ѐѐ04500450, reason: contains not printable characters */
    public void mo1573045004500450(byte b) {
        C0467.m1802043004300430(b);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐ04500450ѐ0450, reason: contains not printable characters */
    public C0366 mo1574045004500450(C0366 c0366, AppletFactory appletFactory) throws C0396 {
        return mo15700450045004500450(c0366, appletFactory, new byte[0], (short) 0, (byte) 0);
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐ0450ѐ04500450, reason: contains not printable characters */
    public void mo1575045004500450() {
        mo156704500450045004500450();
        C0467.m17870430043004300430().m16680430();
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐѐѐ04500450, reason: contains not printable characters */
    public InterfaceC0446 mo157604500450(InterfaceC0464 interfaceC0464) {
        return C0467.m177904300430043004300430(interfaceC0464);
    }
}
