package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψψψψϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0470 implements InterfaceC0459 {

    /* JADX INFO: renamed from: ѲѲѲ0472047204720472, reason: contains not printable characters */
    private ThreadLocal<C0471> f22040472047204720472 = new ThreadLocal<C0471>() { // from class: νεββρλνλοϕγώγθθ.ψϕψψψψϕ.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: а043004300430а04300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0471 initialValue() {
            return new C0471();
        }
    };

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private ThreadLocal<C0451> f220204720472047204720472 = new ThreadLocal<C0451>() { // from class: νεββρλνλοϕγώγθθ.ψϕψψψψϕ.2
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: аааа043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0451 initialValue() {
            return new C0451();
        }
    };

    /* JADX INFO: renamed from: ѲѲ04720472047204720472, reason: contains not printable characters */
    private ThreadLocal<Byte> f220304720472047204720472 = new ThreadLocal<Byte>() { // from class: νεββρλνλοϕγώγθθ.ψϕψψψψϕ.3
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: а0430аа043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Byte initialValue() {
            return (byte) 0;
        }
    };

    /* JADX INFO: renamed from: С0421ССССС, reason: contains not printable characters */
    private ThreadLocal<Byte> f22010421 = new ThreadLocal<Byte>() { // from class: νεββρλνλοϕγώγθθ.ψϕψψψψϕ.4
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: аа0430а043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Byte initialValue() {
            return (byte) 0;
        }
    };

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ045004500450ѐѐ0450 */
    public C0471 mo16920450045004500450() {
        return this.f22040472047204720472.get();
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ04500450ѐѐѐ0450 */
    public void mo1693045004500450() {
        if (this.f220304720472047204720472.get().byteValue() != 0) {
            C0364.m1332040F040F040F((short) 1);
        }
        this.f220304720472047204720472.set((byte) 1);
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ0450ѐ0450ѐѐ0450 */
    public byte mo1694045004500450() {
        return this.f22010421.get().byteValue();
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐ0450ѐѐ0450ѐ0450 */
    public C0451 mo1695045004500450() {
        return this.f220204720472047204720472.get();
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ04500450ѐѐ0450 */
    public byte mo1696045004500450() {
        return this.f220304720472047204720472.get().byteValue();
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ0450ѐ0450ѐ0450 */
    public void mo1697045004500450(byte b) {
        this.f22010421.set(Byte.valueOf(b));
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐ0450ѐѐѐ0450 */
    public void mo169804500450() {
        if (this.f220304720472047204720472.get().byteValue() == 0) {
            C0364.m1332040F040F040F((short) 2);
        }
        this.f220304720472047204720472.set((byte) 0);
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐѐ0450ѐѐ0450 */
    public void mo169904500450() {
        this.f220304720472047204720472.set((byte) 0);
    }

    @Override // p000.InterfaceC0459
    /* JADX INFO: renamed from: ѐѐѐѐ0450ѐ0450 */
    public void mo170004500450() {
        this.f220204720472047204720472.get().m166304300430();
        this.f220204720472047204720472.remove();
    }
}
