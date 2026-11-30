package f6;

import com.google.common.base.s;
import com.google.common.collect.v0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class k {
    private final v0<l> a;
    private final List<l> b = new ArrayList();
    private ByteBuffer[] c = new ByteBuffer[0];
    private l.a d;
    private l.a e;
    private boolean f;

    public k(v0<l> v0Var) {
        this.a = v0Var;
        l.a aVar = l.a.e;
        this.d = aVar;
        this.e = aVar;
        this.f = false;
    }

    private int d() {
        return this.c.length - 1;
    }

    private void h(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= d(); i++) {
                if (!this.c[i].hasRemaining()) {
                    l lVar = this.b.get(i);
                    if (!lVar.isEnded()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : l.a;
                        long jRemaining = byteBuffer2.remaining();
                        lVar.queueInput(byteBuffer2);
                        this.c[i] = lVar.getOutput();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < d()) {
                        this.b.get(i + 1).queueEndOfStream();
                    }
                }
            }
        }
    }

    public l.a a(l.a aVar) throws l.c {
        if (aVar.equals(l.a.e)) {
            throw new l.c(aVar);
        }
        for (int i = 0; i < this.a.size(); i++) {
            l lVar = (l) this.a.get(i);
            l.a aVarA = lVar.a(aVar);
            if (lVar.isActive()) {
                s.y(!aVarA.equals(l.a.e));
                aVar = aVarA;
            }
        }
        this.e = aVar;
        return aVar;
    }

    @Deprecated
    public void b() {
        c(l.b.b);
    }

    public void c(l.b bVar) {
        this.b.clear();
        this.d = this.e;
        this.f = false;
        long jC = bVar.a;
        for (int i = 0; i < this.a.size(); i++) {
            l lVar = (l) this.a.get(i);
            lVar.b(new l.b(jC));
            if (lVar.isActive()) {
                jC = lVar.c(jC);
                s.y(jC >= 0);
                this.b.add(lVar);
            }
        }
        this.c = new ByteBuffer[this.b.size()];
        for (int i2 = 0; i2 <= d(); i2++) {
            this.c[i2] = this.b.get(i2).getOutput();
        }
    }

    public ByteBuffer e() {
        if (!g()) {
            return l.a;
        }
        ByteBuffer byteBuffer = this.c[d()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        h(l.a);
        return this.c[d()];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.a.size() != kVar.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i) != kVar.a.get(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return this.f && this.b.get(d()).isEnded() && !this.c[d()].hasRemaining();
    }

    public boolean g() {
        return !this.b.isEmpty();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void i() {
        if (!g() || this.f) {
            return;
        }
        this.f = true;
        this.b.get(0).queueEndOfStream();
    }

    public void j(ByteBuffer byteBuffer) {
        if (!g() || this.f) {
            return;
        }
        h(byteBuffer);
    }

    public void k() {
        for (int i = 0; i < this.a.size(); i++) {
            l lVar = (l) this.a.get(i);
            lVar.b(l.b.b);
            lVar.reset();
        }
        this.b.clear();
        this.c = new ByteBuffer[0];
        l.a aVar = l.a.e;
        this.d = aVar;
        this.e = aVar;
        this.f = false;
    }
}
