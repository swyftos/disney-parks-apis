package r6;

import android.text.TextUtils;
import e6.w;
import g8.s;
import g8.t;
import h6.c0;
import h6.l0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.u0;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l implements q {
    private static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    private final String a;
    private final l0 b;
    private final s.a d;
    private final boolean e;
    private j7.s f;
    private int h;
    private final c0 c = new c0();
    private byte[] g = new byte[1024];

    public l(String str, l0 l0Var, s.a aVar, boolean z) {
        this.a = str;
        this.b = l0Var;
        this.d = aVar;
        this.e = z;
    }

    private u0 a(long j2) {
        u0 u0VarTrack = this.f.track(0, 3);
        u0VarTrack.d(new androidx.media3.common.a.b().y0("text/vtt").n0(this.a).C0(j2).P());
        this.f.endTracks();
        return u0VarTrack;
    }

    private void g() throws w {
        c0 c0Var = new c0(this.g);
        p8.h.e(c0Var);
        long jH = 0;
        long jD = 0;
        for (String strB = c0Var.B(); !TextUtils.isEmpty(strB); strB = c0Var.B()) {
            if (strB.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = i.matcher(strB);
                if (!matcher.find()) {
                    throw w.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strB, null);
                }
                Matcher matcher2 = j.matcher(strB);
                if (!matcher2.find()) {
                    throw w.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strB, null);
                }
                jD = p8.h.d((String) com.google.common.base.s.s(matcher.group(1)));
                jH = l0.h(Long.parseLong((String) com.google.common.base.s.s(matcher2.group(1))));
            }
        }
        Matcher matcherA = p8.h.a(c0Var);
        if (matcherA == null) {
            a(0L);
            return;
        }
        long jD2 = p8.h.d((String) com.google.common.base.s.s(matcherA.group(1)));
        long jB = this.b.b(l0.l((jH + jD2) - jD));
        u0 u0VarA = a(jB - jD2);
        this.c.d0(this.g, this.h);
        u0VarA.e(this.c, this.h);
        u0VarA.c(jB, 1, this.h, 0, null);
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        if (this.e) {
            sVar = new t(sVar, this.d);
        }
        this.f = sVar;
        sVar.e(new n0.b(-9223372036854775807L));
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        com.google.common.base.s.s(this.f);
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
        g();
        return -1;
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        rVar.peekFully(this.g, 0, 6, false);
        this.c.d0(this.g, 6);
        if (p8.h.b(this.c)) {
            return true;
        }
        rVar.peekFully(this.g, 6, 3, false);
        this.c.d0(this.g, 9);
        return p8.h.b(this.c);
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j2, long j3) {
        throw new IllegalStateException();
    }
}
