package vc0;

import java.io.IOException;

/* JADX INFO: loaded from: classes35.dex */
class i implements sc0.g {
    private boolean a = false;
    private boolean b = false;
    private sc0.c c;
    private final f d;

    i(f fVar) {
        this.d = fVar;
    }

    private void a() {
        if (this.a) {
            throw new sc0.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // sc0.g
    public sc0.g add(String str) throws IOException {
        a();
        this.d.d(this.c, str, this.b);
        return this;
    }

    void b(sc0.c cVar, boolean z) {
        this.a = false;
        this.c = cVar;
        this.b = z;
    }

    @Override // sc0.g
    public sc0.g add(boolean z) throws IOException {
        a();
        this.d.i(this.c, z, this.b);
        return this;
    }
}
