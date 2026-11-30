package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class m {
    protected g a;
    a b;
    k c;
    protected org.jsoup.nodes.f d;
    protected ArrayList<org.jsoup.nodes.h> e;
    protected String f;
    protected i g;
    protected f h;
    private i.h i = new i.h();
    private i.g j = new i.g();

    m() {
    }

    protected org.jsoup.nodes.h a() {
        int size = this.e.size();
        if (size > 0) {
            return this.e.get(size - 1);
        }
        return null;
    }

    abstract f b();

    protected void c(String str) {
        e eVarA = this.a.a();
        if (eVarA.a()) {
            eVarA.add(new d(this.b.H(), str));
        }
    }

    protected void d(Reader reader, String str, g gVar) {
        zp0.b.j(reader, "String input must not be null");
        zp0.b.j(str, "BaseURI must not be null");
        org.jsoup.nodes.f fVar = new org.jsoup.nodes.f(str);
        this.d = fVar;
        fVar.T0(gVar);
        this.a = gVar;
        this.h = gVar.d();
        this.b = new a(reader);
        this.g = null;
        this.c = new k(this.b, gVar.a());
        this.e = new ArrayList<>(32);
        this.f = str;
    }

    org.jsoup.nodes.f e(Reader reader, String str, g gVar) {
        d(reader, str, gVar);
        k();
        this.b.d();
        this.b = null;
        this.c = null;
        this.e = null;
        return this.d;
    }

    abstract List<org.jsoup.nodes.m> f(String str, org.jsoup.nodes.h hVar, String str2, g gVar);

    protected abstract boolean g(i iVar);

    protected boolean h(String str) {
        i iVar = this.g;
        i.g gVar = this.j;
        return iVar == gVar ? g(new i.g().B(str)) : g(gVar.m().B(str));
    }

    protected boolean i(String str) {
        i.h hVar = this.i;
        return this.g == hVar ? g(new i.h().B(str)) : g(hVar.m().B(str));
    }

    public boolean j(String str, org.jsoup.nodes.b bVar) {
        i.h hVar = this.i;
        if (this.g == hVar) {
            return g(new i.h().G(str, bVar));
        }
        hVar.m();
        hVar.G(str, bVar);
        return g(hVar);
    }

    protected void k() {
        i iVarU;
        k kVar = this.c;
        i.j jVar = i.j.EOF;
        do {
            iVarU = kVar.u();
            g(iVarU);
            iVarU.m();
        } while (iVarU.a != jVar);
    }
}
