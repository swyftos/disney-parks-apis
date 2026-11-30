package bi0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    private static c a;

    static class a {
        static void a(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws IllegalArgumentException {
            if (f(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || f(b3) || f(b4)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iK = ((b & 7) << 18) | (k(b2) << 12) | (k(b3) << 6) | k(b4);
            cArr[i] = e(iK);
            cArr[i + 1] = j(iK);
        }

        static void b(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        static void c(byte b, byte b2, byte b3, char[] cArr, int i) throws IllegalArgumentException {
            if (f(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || f(b3)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i] = (char) (((b & 15) << 12) | (k(b2) << 6) | k(b3));
        }

        static void d(byte b, byte b2, char[] cArr, int i) throws IllegalArgumentException {
            if (b < -62 || f(b2)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i] = (char) (((b & 31) << 6) | k(b2));
        }

        private static char e(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        private static boolean f(byte b) {
            return b > -65;
        }

        static boolean g(byte b) {
            return b >= 0;
        }

        static boolean h(byte b) {
            return b < -16;
        }

        static boolean i(byte b) {
            return b < -32;
        }

        private static char j(int i) {
            return (char) ((i & 1023) + 56320);
        }

        private static int k(byte b) {
            return b & 63;
        }
    }

    public static c d() {
        if (a == null) {
            a = new d();
        }
        return a;
    }

    public abstract String a(ByteBuffer byteBuffer, int i, int i2);

    public abstract void b(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int c(CharSequence charSequence);
}
