package p119y1;

import N0.m;
import N0.v;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f21620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f21622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f21623d;

        a(UUID uuid, int i5, byte[] bArr, UUID[] uuidArr) {
            this.f21620a = uuid;
            this.f21621b = i5;
            this.f21622c = bArr;
            this.f21623d = uuidArr;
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
        int iC = p119y1.a.c(vVar.q());
        if (iC > 1) {
            m.h("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(vVar.A(), vVar.A());
        if (iC == 1) {
            int iL = vVar.L();
            uuidArr = new UUID[iL];
            for (int i5 = 0; i5 < iL; i5++) {
                uuidArr[i5] = new UUID(vVar.A(), vVar.A());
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
        if (uuid.equals(aVarD.f21620a)) {
            return aVarD.f21622c;
        }
        m.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f21620a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f21620a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f21621b;
    }
}
