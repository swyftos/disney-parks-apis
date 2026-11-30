package m6;

import android.text.TextUtils;
import b8.s;
import b8.t;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.base.p;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.u0;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x5.w;
import z5.e0;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l implements q {
    private static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    private final String a;
    private final o0 b;
    private final s.a d;
    private final boolean e;
    private e7.s f;
    private int h;
    private final e0 c = new e0();
    private byte[] g = new byte[BmLocated.HALF_TOP];

    public l(String str, o0 o0Var, s.a aVar, boolean z) {
        this.a = str;
        this.b = o0Var;
        this.d = aVar;
        this.e = z;
    }

    private u0 g(long j2) {
        u0 u0VarD = this.f.d(0, 3);
        u0VarD.g(new androidx.media3.common.a.b().y0("text/vtt").n0(this.a).C0(j2).P());
        this.f.p();
        return u0VarD;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void h() throws w {
        e0 e0Var = new e0(this.g);
        k8.h.e(e0Var);
        long jH = 0;
        long jD = 0;
        for (String strB = e0Var.B(); !TextUtils.isEmpty(strB); strB = e0Var.B()) {
            if (strB.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = i.matcher(strB);
                if (!matcher.find()) {
                    throw w.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strB, (Throwable) null);
                }
                Matcher matcher2 = j.matcher(strB);
                if (!matcher2.find()) {
                    throw w.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strB, (Throwable) null);
                }
                jD = k8.h.d((String) p.s(matcher.group(1)));
                jH = o0.h(Long.parseLong((String) p.s(matcher2.group(1))));
            }
        }
        Matcher matcherA = k8.h.a(e0Var);
        if (matcherA == null) {
            g(0L);
            return;
        }
        long jD2 = k8.h.d((String) p.s(matcherA.group(1)));
        long jB = this.b.b(o0.l((jH + jD2) - jD));
        u0 u0VarG = g(jB - jD2);
        this.c.d0(this.g, this.h);
        u0VarG.a(this.c, this.h);
        u0VarG.b(jB, 1, this.h, 0, null);
    }

    @Override // e7.q
    public void a(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        if (this.e) {
            sVar = new t(sVar, this.d);
        }
        this.f = sVar;
        sVar.k(new n0.b(-9223372036854775807L));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws w, IOException {
        p.s(this.f);
        int length = (int) rVar.getLength();
        int i2 = this.h;
        byte[] bArr = this.g;
        if (i2 == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i3 = this.h;
        int i4 = rVar.read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.h + i4;
            this.h = i5;
            if (length == -1 || i5 != length) {
                return 0;
            }
        }
        h();
        return -1;
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        rVar.h(this.g, 0, 6, false);
        this.c.d0(this.g, 6);
        if (k8.h.b(this.c)) {
            return true;
        }
        rVar.h(this.g, 6, 3, false);
        this.c.d0(this.g, 9);
        return k8.h.b(this.c);
    }

    @Override // e7.q
    public void release() {
    }
}
