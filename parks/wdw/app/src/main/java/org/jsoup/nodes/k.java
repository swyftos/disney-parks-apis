package org.jsoup.nodes;

/* JADX INFO: loaded from: classes10.dex */
public class k extends h {
    private final ur0.c j;

    public k(org.jsoup.parser.h hVar, String str, b bVar) {
        super(hVar, str, bVar);
        this.j = new ur0.c();
    }

    @Override // org.jsoup.nodes.m
    protected void J(m mVar) {
        super.J(mVar);
        this.j.remove(mVar);
    }

    public k K0(h hVar) {
        this.j.add(hVar);
        return this;
    }

    @Override // org.jsoup.nodes.h, org.jsoup.nodes.m
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public k f0() {
        return (k) super.f0();
    }
}
