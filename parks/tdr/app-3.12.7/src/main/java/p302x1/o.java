package p302x1;

import M0.m;
import M0.v;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f60264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f60265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f60266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f60267d;

        a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f60264a = uuid;
            this.f60265b = i10;
            this.f60266c = bArr;
            this.f60267d = uuidArr;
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
        v vVar = new v(bArr);
        if (vVar.g() < 32) {
            return null;
        }
        vVar.U(0);
        int iA = vVar.a();
        int iQ = vVar.q();
        if (iQ != iA) {
            m.h("PsshAtomUtil", "Advertised atom size (" + iQ + ") does not match buffer size: " + iA);
            return null;
        }
        int iQ2 = vVar.q();
        if (iQ2 != 1886614376) {
            m.h("PsshAtomUtil", "Atom type is not pssh: " + iQ2);
            return null;
        }
        int iC = p302x1.a.c(vVar.q());
        if (iC > 1) {
            m.h("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(vVar.A(), vVar.A());
        if (iC == 1) {
            int iL = vVar.L();
            uuidArr = new UUID[iL];
            for (int i10 = 0; i10 < iL; i10++) {
                uuidArr[i10] = new UUID(vVar.A(), vVar.A());
            }
        } else {
            uuidArr = null;
        }
        int iL2 = vVar.L();
        int iA2 = vVar.a();
        if (iL2 == iA2) {
            byte[] bArr2 = new byte[iL2];
            vVar.l(bArr2, 0, iL2);
            return new a(uuid, iC, bArr2, uuidArr);
        }
        m.h("PsshAtomUtil", "Atom data size (" + iL2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f60264a)) {
            return aVarD.f60266c;
        }
        m.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f60264a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f60264a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f60265b;
    }
}
