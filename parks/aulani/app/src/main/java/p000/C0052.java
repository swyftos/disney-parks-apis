package p000;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρράρρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0052 {

    /* JADX INFO: renamed from: Ч042704270427ЧЧ0427, reason: contains not printable characters */
    public static int f3260427042704270427 = 1;

    /* JADX INFO: renamed from: Ч0427Ч0427ЧЧ0427, reason: contains not printable characters */
    public static int f327042704270427 = 52;

    /* JADX INFO: renamed from: ЧЧ04270427ЧЧ0427, reason: contains not printable characters */
    public static int f328042704270427 = 0;

    /* JADX INFO: renamed from: ЧЧЧЧ0427Ч0427, reason: contains not printable characters */
    public static int f32904270427 = 2;

    /* JADX INFO: renamed from: Ч0427ЧЧ0427Ч0427, reason: contains not printable characters */
    public static int m461042704270427() {
        return 1;
    }

    /* JADX INFO: renamed from: ЧЧ0427Ч0427Ч0427, reason: contains not printable characters */
    public static int m462042704270427() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽ047Dѽ, reason: contains not printable characters */
    public static byte[] m463047D047D047D047D(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        int i2 = f327042704270427;
        int i3 = f3260427042704270427;
        int i4 = f32904270427;
        if (((i2 + i3) * i2) % i4 != f328042704270427) {
            if (((i3 + i2) * i2) % i4 != m462042704270427()) {
                f327042704270427 = 87;
                f328042704270427 = m461042704270427();
            }
            f327042704270427 = 85;
            f328042704270427 = m461042704270427();
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: ѽѽѽѽ047D047Dѽ, reason: contains not printable characters */
    public static byte[] m464047D047D(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        int i = f327042704270427;
        if (((f3260427042704270427 + i) * i) % f32904270427 != f328042704270427) {
            f327042704270427 = m461042704270427();
            f328042704270427 = m461042704270427();
        }
        byteBufferAllocate.putLong(j);
        int i2 = f327042704270427;
        if (((f3260427042704270427 + i2) * i2) % f32904270427 != f328042704270427) {
            f327042704270427 = m461042704270427();
            f328042704270427 = m461042704270427();
        }
        return byteBufferAllocate.array();
    }
}
