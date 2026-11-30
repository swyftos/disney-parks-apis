package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϐϐϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0254 {

    /* JADX INFO: renamed from: ш04480448ш0448шш, reason: contains not printable characters */
    private static final Object f844044804480448 = new Object();

    /* JADX INFO: renamed from: ш0448ш04480448шш, reason: contains not printable characters */
    private static C0254 f845044804480448 = null;

    /* JADX INFO: renamed from: шш044804480448шш, reason: contains not printable characters */
    private static int f846044804480448 = 0;

    /* JADX INFO: renamed from: шшш04480448шш, reason: contains not printable characters */
    private static final int f84704480448 = 20;

    /* JADX INFO: renamed from: ш0448044804480448шш, reason: contains not printable characters */
    public C0254 f8480448044804480448;

    /* JADX INFO: renamed from: ш04480448шш0448ш, reason: contains not printable characters */
    private long f849044804480448;

    /* JADX INFO: renamed from: ш0448шшш0448ш, reason: contains not printable characters */
    private int f85004480448;

    /* JADX INFO: renamed from: шш0448шш0448ш, reason: contains not printable characters */
    private byte[] f85104480448;

    /* JADX INFO: renamed from: шшш0448ш0448ш, reason: contains not printable characters */
    private boolean f85204480448;

    /* JADX INFO: renamed from: шшшшш0448ш, reason: contains not printable characters */
    private String f8530448;

    private C0254() {
    }

    /* JADX INFO: renamed from: ћ045B045B045B045Bћ045B, reason: contains not printable characters */
    public static C0254 m1120045B045B045B045B045B(String str, int i, byte[] bArr, long j) {
        C0254 c0254;
        synchronized (f844044804480448) {
            c0254 = f845044804480448;
            if (c0254 != null) {
                f845044804480448 = c0254.f8480448044804480448;
                c0254.f8480448044804480448 = null;
                c0254.f85204480448 = false;
                f846044804480448--;
            } else {
                c0254 = new C0254();
            }
        }
        c0254.f8530448 = str;
        c0254.f85004480448 = i;
        c0254.f85104480448 = Arrays.copyOf(bArr, bArr.length);
        c0254.f849044804480448 = j;
        return c0254;
    }

    /* JADX INFO: renamed from: ћ045B045Bћ045Bћ045B, reason: contains not printable characters */
    public byte[] m1121045B045B045B045B() {
        byte[] bArr = this.f85104480448;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: ћ045Bћ045B045Bћ045B, reason: contains not printable characters */
    public boolean m1122045B045B045B045B() {
        return this.f85204480448;
    }

    /* JADX INFO: renamed from: ћ045Bћћћ045B045B, reason: contains not printable characters */
    public int m1123045B045B045B() {
        return this.f85004480448;
    }

    /* JADX INFO: renamed from: ћћ045B045B045Bћ045B, reason: contains not printable characters */
    public long m1124045B045B045B045B() {
        return this.f849044804480448;
    }

    /* JADX INFO: renamed from: ћћћ045B045Bћ045B, reason: contains not printable characters */
    public String m1125045B045B045B() {
        return this.f8530448;
    }

    /* JADX INFO: renamed from: ћћћћћ045B045B, reason: contains not printable characters */
    public void m1126045B045B() {
        synchronized (f844044804480448) {
            if (!this.f85204480448) {
                this.f85104480448 = null;
                this.f85004480448 = 0;
                this.f8530448 = null;
                this.f85204480448 = true;
                int i = f846044804480448;
                if (i < 20) {
                    this.f8480448044804480448 = f845044804480448;
                    f845044804480448 = this;
                    f846044804480448 = i + 1;
                }
            }
        }
    }
}
