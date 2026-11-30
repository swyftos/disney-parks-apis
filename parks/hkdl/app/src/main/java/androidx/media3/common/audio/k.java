package androidx.media3.common.audio;

import com.google.common.collect.j0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0<l> f8801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<l> f8802b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f8803c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l.a f8804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l.a f8805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8806f;

    public k(j0<l> j0Var) {
        this.f8801a = j0Var;
        l.a aVar = l.a.f8808e;
        this.f8804d = aVar;
        this.f8805e = aVar;
        this.f8806f = false;
    }

    private int d() {
        return this.f8803c.length - 1;
    }

    private void h(ByteBuffer byteBuffer) {
        boolean z6;
        for (boolean z7 = true; z7; z7 = z6) {
            z6 = false;
            for (int i6 = 0; i6 <= d(); i6++) {
                if (!this.f8803c[i6].hasRemaining()) {
                    l lVar = this.f8802b.get(i6);
                    if (!lVar.isEnded()) {
                        ByteBuffer byteBuffer2 = i6 > 0 ? this.f8803c[i6 - 1] : byteBuffer.hasRemaining() ? byteBuffer : l.f8807a;
                        long jRemaining = byteBuffer2.remaining();
                        lVar.queueInput(byteBuffer2);
                        this.f8803c[i6] = lVar.getOutput();
                        z6 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f8803c[i6].hasRemaining();
                    } else if (!this.f8803c[i6].hasRemaining() && i6 < d()) {
                        this.f8802b.get(i6 + 1).queueEndOfStream();
                    }
                }
            }
        }
    }

    public l.a a(l.a aVar) throws l.c {
        if (aVar.equals(l.a.f8808e)) {
            throw new l.c(aVar);
        }
        for (int i6 = 0; i6 < this.f8801a.size(); i6++) {
            l lVar = (l) this.f8801a.get(i6);
            l.a aVarConfigure = lVar.configure(aVar);
            if (lVar.isActive()) {
                com.google.common.base.p.y(!aVarConfigure.equals(l.a.f8808e));
                aVar = aVarConfigure;
            }
        }
        this.f8805e = aVar;
        return aVar;
    }

    @Deprecated
    public void b() {
        c(l.b.f8813b);
    }

    public void c(l.b bVar) {
        this.f8802b.clear();
        this.f8804d = this.f8805e;
        this.f8806f = false;
        long durationAfterProcessorApplied = bVar.f8814a;
        for (int i6 = 0; i6 < this.f8801a.size(); i6++) {
            l lVar = (l) this.f8801a.get(i6);
            lVar.flush(new l.b(durationAfterProcessorApplied));
            if (lVar.isActive()) {
                durationAfterProcessorApplied = lVar.getDurationAfterProcessorApplied(durationAfterProcessorApplied);
                com.google.common.base.p.y(durationAfterProcessorApplied >= 0);
                this.f8802b.add(lVar);
            }
        }
        this.f8803c = new ByteBuffer[this.f8802b.size()];
        for (int i7 = 0; i7 <= d(); i7++) {
            this.f8803c[i7] = this.f8802b.get(i7).getOutput();
        }
    }

    public ByteBuffer e() {
        if (!g()) {
            return l.f8807a;
        }
        ByteBuffer byteBuffer = this.f8803c[d()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        h(l.f8807a);
        return this.f8803c[d()];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f8801a.size() != kVar.f8801a.size()) {
            return false;
        }
        for (int i6 = 0; i6 < this.f8801a.size(); i6++) {
            if (this.f8801a.get(i6) != kVar.f8801a.get(i6)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return this.f8806f && this.f8802b.get(d()).isEnded() && !this.f8803c[d()].hasRemaining();
    }

    public boolean g() {
        return !this.f8802b.isEmpty();
    }

    public int hashCode() {
        return this.f8801a.hashCode();
    }

    public void i() {
        if (!g() || this.f8806f) {
            return;
        }
        this.f8806f = true;
        this.f8802b.get(0).queueEndOfStream();
    }

    public void j(ByteBuffer byteBuffer) {
        if (!g() || this.f8806f) {
            return;
        }
        h(byteBuffer);
    }

    public void k() {
        for (int i6 = 0; i6 < this.f8801a.size(); i6++) {
            l lVar = (l) this.f8801a.get(i6);
            lVar.flush(l.b.f8813b);
            lVar.reset();
        }
        this.f8802b.clear();
        this.f8803c = new ByteBuffer[0];
        l.a aVar = l.a.f8808e;
        this.f8804d = aVar;
        this.f8805e = aVar;
        this.f8806f = false;
    }
}
