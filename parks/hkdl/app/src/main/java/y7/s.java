package y7;

import java.nio.ByteBuffer;
import java.util.UUID;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s {

    public static final class a {
        public final UUID a;
        public final int b;
        public final byte[] c;
        public final UUID[] d;

        a(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
            this.d = uuidArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        e0 e0Var = new e0(bArr);
        if (e0Var.j() < 32) {
            return null;
        }
        e0Var.f0(0);
        int iA = e0Var.a();
        int iZ = e0Var.z();
        if (iZ != iA) {
            z5.v.h("PsshAtomUtil", "Advertised atom size (" + iZ + ") does not match buffer size: " + iA);
            return null;
        }
        int iZ2 = e0Var.z();
        if (iZ2 != 1886614376) {
            z5.v.h("PsshAtomUtil", "Atom type is not pssh: " + iZ2);
            return null;
        }
        int iQ = b.q(e0Var.z());
        if (iQ > 1) {
            z5.v.h("PsshAtomUtil", "Unsupported pssh version: " + iQ);
            return null;
        }
        UUID uuid = new UUID(e0Var.J(), e0Var.J());
        if (iQ == 1) {
            int iU = e0Var.U();
            uuidArr = new UUID[iU];
            for (int i = 0; i < iU; i++) {
                uuidArr[i] = new UUID(e0Var.J(), e0Var.J());
            }
        } else {
            uuidArr = null;
        }
        int iU2 = e0Var.U();
        int iA2 = e0Var.a();
        if (iU2 == iA2) {
            byte[] bArr2 = new byte[iU2];
            e0Var.u(bArr2, 0, iU2);
            return new a(uuid, iQ, bArr2, uuidArr);
        }
        z5.v.h("PsshAtomUtil", "Atom data size (" + iU2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.a)) {
            return aVarD.c;
        }
        z5.v.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.b;
    }
}
