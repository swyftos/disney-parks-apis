package org.jsoup.nodes;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class k extends h {
    private final bq0.c j;

    public k(org.jsoup.parser.h hVar, String str, b bVar) {
        super(hVar, str, bVar);
        this.j = new bq0.c();
    }

    @Override // org.jsoup.nodes.m
    protected void M(m mVar) {
        super.M(mVar);
        this.j.remove(mVar);
    }

    public k R0(h hVar) {
        this.j.add(hVar);
        return this;
    }

    @Override // org.jsoup.nodes.h
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public k m() {
        return (k) super.m();
    }
}
