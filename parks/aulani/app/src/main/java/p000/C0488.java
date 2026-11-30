package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕϕϕϕψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0488 implements InterfaceC0459 {

    /* JADX INFO: renamed from: Ѳ04720472Ѳ047204720472, reason: contains not printable characters */
    private static byte f227504720472047204720472;

    /* JADX INFO: renamed from: Ѳ0472ѲѲ047204720472, reason: contains not printable characters */
    private static C0451 f22760472047204720472;

    /* JADX INFO: renamed from: ѲѲ0472Ѳ047204720472, reason: contains not printable characters */
    private static byte f22770472047204720472;

    /* JADX INFO: renamed from: ѲѲѲѲ047204720472, reason: contains not printable characters */
    private static C0471 f2278047204720472;

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ045004500450ѐѐ0450 */
    public synchronized C0471 mo16920450045004500450() {
        if (f2278047204720472 == null) {
            f2278047204720472 = new C0471();
        }
        return f2278047204720472;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ04500450ѐѐѐ0450 */
    public synchronized void mo1693045004500450() {
        if (f22770472047204720472 != 0) {
            C0364.m1332040F040F040F((short) 1);
        }
        f22770472047204720472 = (byte) 1;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ0450ѐ0450ѐѐ0450 */
    public byte mo1694045004500450() {
        return f227504720472047204720472;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ0450ѐѐ0450ѐ0450 */
    public synchronized C0451 mo1695045004500450() {
        if (f22760472047204720472 == null) {
            f22760472047204720472 = new C0451();
        }
        return f22760472047204720472;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ04500450ѐѐ0450 */
    public synchronized byte mo1696045004500450() {
        return f22770472047204720472;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ0450ѐ0450ѐ0450 */
    public void mo1697045004500450(byte b) {
        f227504720472047204720472 = b;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ0450ѐѐѐ0450 */
    public synchronized void mo169804500450() {
        if (f22770472047204720472 == 0) {
            C0364.m1332040F040F040F((short) 2);
        }
        f22770472047204720472 = (byte) 0;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐѐ0450ѐѐ0450 */
    public synchronized void mo169904500450() {
        f22770472047204720472 = (byte) 0;
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐѐѐ0450ѐ0450 */
    public void mo170004500450() {
        f22760472047204720472.m166304300430();
    }
}
