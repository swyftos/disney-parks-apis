package kr0;

import fr0.o;
import java.security.Key;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class m implements nr0.b, nr0.a {
    private Key a;

    m(Key key) {
        this.a = key;
    }

    @Override // nr0.a
    public Key a(o oVar, List<lr0.c> list) {
        return this.a;
    }

    @Override // nr0.b
    public Key b(ir0.d dVar, List<lr0.c> list) {
        return this.a;
    }
}
