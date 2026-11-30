package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξήήξήξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0392 implements InterfaceC0360 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    private static final byte f1175041504150415 = 0;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    private static final byte f117604150415 = 1;

    /* JADX INFO: renamed from: Е0415041504150415ЕЕ, reason: contains not printable characters */
    private byte[] f11770415041504150415;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    private byte f1178041504150415;

    /* JADX INFO: renamed from: Е0415ЕЕЕ0415Е, reason: contains not printable characters */
    private boolean[] f117904150415;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    private byte f1180041504150415;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕ0415Е, reason: contains not printable characters */
    private byte[] f118104150415;

    /* JADX INFO: renamed from: ЕЕЕЕЕ0415Е, reason: contains not printable characters */
    private byte f11820415;

    public C0392(byte b, byte b2) throws C0412 {
        if (b < 1 || b2 < 1) {
            C0412.m1506040F040F((short) 1);
        }
        this.f11770415041504150415 = new byte[b2];
        this.f11820415 = b2;
        this.f1180041504150415 = b2;
        this.f1178041504150415 = b;
        this.f118104150415 = new byte[1];
        m1420040F040F040F();
        this.f117904150415 = C0408.m1488040D040D040D040D040D((short) 1, (byte) 1);
        m1422040F040F040F040F(false);
    }

    /* JADX INFO: renamed from: ЏЏ040F040F040FЏЏ, reason: contains not printable characters */
    private void m1420040F040F040F() {
        C0372.m1358040F040F(this.f118104150415, (short) 0, (short) 1, this.f1178041504150415);
    }

    /* JADX INFO: renamed from: ЏЏЏЏ040FЏЏ, reason: contains not printable characters */
    private void m1421040F() {
        byte[] bArr = this.f118104150415;
        C0372.m1358040F040F(bArr, (short) 0, (short) 1, (byte) (bArr[0] - 1));
    }

    /* JADX INFO: renamed from: Џ040F040F040F040FЏЏ, reason: contains not printable characters */
    public void m1422040F040F040F040F(boolean z) {
        this.f117904150415[0] = z;
    }

    @Override // p000.InterfaceC0360
    /* JADX INFO: renamed from: Џ040F040F040FЏЏЏ */
    public boolean mo1320040F040F040F(byte[] bArr, short s, byte b) throws ArrayIndexOutOfBoundsException, NullPointerException {
        boolean z;
        m1422040F040F040F040F(false);
        if (mo1322040F040F() == 0) {
            z = true;
        } else {
            m1421040F();
            z = false;
        }
        if (b > 0) {
            byte b2 = bArr[(short) ((s + b) - 1)];
            if (b != this.f11820415 || z) {
                return false;
            }
        }
        if (C0372.m1354040F040F040F(bArr, s, this.f11770415041504150415, (short) 0, b) != 0 || b != this.f11820415) {
            return false;
        }
        m1422040F040F040F040F(true);
        m1420040F040F040F();
        return true;
    }

    @Override // p000.InterfaceC0360
    /* JADX INFO: renamed from: Џ040F040FЏ040FЏЏ */
    public boolean mo1321040F040F040F() {
        return m1424040F040F();
    }

    /* JADX INFO: renamed from: Џ040FЏ040F040FЏЏ, reason: contains not printable characters */
    public void m1423040F040F040F() {
        m1420040F040F040F();
        m1422040F040F040F040F(false);
    }

    @Override // p000.InterfaceC0360
    /* JADX INFO: renamed from: Џ040FЏЏ040FЏЏ */
    public byte mo1322040F040F() {
        return this.f118104150415[0];
    }

    /* JADX INFO: renamed from: ЏЏ040FЏ040FЏЏ, reason: contains not printable characters */
    public boolean m1424040F040F() {
        return this.f117904150415[0];
    }

    @Override // p000.InterfaceC0360
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏЏ */
    public void mo1323040F040F() {
        if (mo1321040F040F040F()) {
            m1423040F040F040F();
        }
    }

    /* JADX INFO: renamed from: ЏЏЏЏЏ040FЏ, reason: contains not printable characters */
    public void m1425040F(byte[] bArr, short s, byte b) throws C0412 {
        if (b > this.f1180041504150415) {
            C0412.m1506040F040F((short) 1);
        }
        C0372.m1356040F040F040F(bArr, s, this.f11770415041504150415, (short) 0, b);
        this.f11820415 = b;
        this.f118104150415[0] = this.f1178041504150415;
        m1422040F040F040F040F(false);
    }
}
