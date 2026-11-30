package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tl5 implements ey4 {
    public static final tl5 a = new tl5();

    public static j2 b(cc ccVar) {
        String strB;
        vc0.j(ccVar, "value");
        vh4 vh4VarF = j2.F();
        if (ccVar.a.size() >= 2) {
            strB = ccVar.b() + JwtParser.SEPARATOR_CHAR + wy4.i(ccVar.a, ".", null, null, null, 62);
        } else {
            strB = ccVar.b();
        }
        vh4VarF.c();
        j2.v((j2) vh4VarF.b, strB);
        nk4 nk4VarA = ku4.a(ccVar.getTimestamp());
        vh4VarF.c();
        j2.u((j2) vh4VarF.b, nk4VarA);
        if (ccVar instanceof ur4) {
            long j = ((ur4) ccVar).d;
            vh4VarF.c();
            j2.x((j2) vh4VarF.b, j);
        } else if (ccVar instanceof r56) {
            long j2 = ((r56) ccVar).d;
            vh4VarF.c();
            j2.t((j2) vh4VarF.b, j2);
        } else if (ccVar instanceof x15) {
            long j3 = ((x15) ccVar).d;
            vh4VarF.c();
            j2.w((j2) vh4VarF.b, j3);
        }
        return (j2) vh4VarF.a();
    }

    @Override // com.snap.camerakit.internal.ey4
    public final Object a(byte[] bArr) throws IOException {
        cc ur4Var;
        vc0.j(bArr, "byteArray");
        if (bArr.length == 0) {
            throw new IOException("Cannot parse OperationalMetric from an empty bytes array");
        }
        try {
            j2 j2VarS = j2.s(bArr);
            String strD = j2VarS.D();
            vc0.i(strD, "operationalMetric.name");
            List listK = rn.k(strD, new String[]{"."});
            int i = (listK.size() - 1) % 2 == 0 ? 0 : 1;
            int i2 = i + 1;
            String strI = wy4.i(wy4.p(i2, listK), ".", null, null, null, 62);
            boolean z = listK.size() > i + 2;
            yv5 yv5VarC = j2VarS.C();
            int i3 = yv5VarC == null ? -1 : ub5.a[yv5VarC.ordinal()];
            if (i3 == 1) {
                nk4 nk4VarE = j2VarS.E();
                vc0.i(nk4VarE, "operationalMetric.timestamp");
                ur4Var = new ur4(strI, (((long) nk4VarE.w()) / 1000000) + (nk4VarE.x() * 1000), j2VarS.z());
            } else if (i3 == 2) {
                nk4 nk4VarE2 = j2VarS.E();
                vc0.i(nk4VarE2, "operationalMetric.timestamp");
                ur4Var = new r56(strI, (((long) nk4VarE2.w()) / 1000000) + (nk4VarE2.x() * 1000), j2VarS.B());
            } else {
                if (i3 != 3) {
                    StringBuilder sb = new StringBuilder("OperationalMetric should have one of: count, latencyMillis, histogram, but was: [");
                    sb.append(j2VarS);
                    sb.append("] parsed from byte array ");
                    String string = Arrays.toString(bArr);
                    vc0.i(string, "toString(this)");
                    sb.append(string);
                    throw new IOException(sb.toString());
                }
                nk4 nk4VarE3 = j2VarS.E();
                vc0.i(nk4VarE3, "operationalMetric.timestamp");
                ur4Var = new x15(strI, (((long) nk4VarE3.w()) / 1000000) + (nk4VarE3.x() * 1000), j2VarS.A());
            }
            if (z) {
                ua2 ua2VarA = qy1.a(qy1.b(i2, listK.size()), 2);
                int i4 = ua2VarA.a;
                int i5 = ua2VarA.b;
                int i6 = ua2VarA.c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        ur4Var.a((String) listK.get(i4), (String) listK.get(i4 + 1));
                        if (i4 == i5) {
                            break;
                        }
                        i4 += i6;
                    }
                }
            }
            return ur4Var;
        } catch (hr1 e) {
            throw new IOException("Failure while trying to parse OperationalEvent", e);
        } catch (IllegalStateException e2) {
            throw new IOException("Failure while trying to construct OperationalEvent from a parsed proto", e2);
        }
    }

    @Override // com.snap.camerakit.internal.ey4
    public final void a(Object obj, OutputStream outputStream) throws IOException {
        cc ccVar = (cc) obj;
        vc0.j(ccVar, "value");
        vc0.j(outputStream, "outputStream");
        b(ccVar).c(outputStream);
    }
}
