package org.jsoup.nodes;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class k extends h {
    private final eq0.c j;

    public k(org.jsoup.parser.h hVar, String str, b bVar) {
        super(hVar, str, bVar);
        this.j = new eq0.c();
    }

    @Override // org.jsoup.nodes.m
    protected void K(m mVar) {
        super.K(mVar);
        this.j.remove(mVar);
    }

    public k O0(h hVar) {
        this.j.add(hVar);
        return this;
    }

    @Override // org.jsoup.nodes.h, org.jsoup.nodes.m
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public k g0() {
        return (k) super.g0();
    }
}
