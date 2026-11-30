package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i4 implements tk0.e<com.disney.wdpro.facilityui.datasources.z> {
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.map.i> recommenderMapDataSourceProvider;

    private i4(n1 n1Var, tk0.j<com.disney.wdpro.park.map.i> jVar) {
        this.module = n1Var;
        this.recommenderMapDataSourceProvider = jVar;
    }

    public static i4 a(n1 n1Var, tk0.j<com.disney.wdpro.park.map.i> jVar) {
        return new i4(n1Var, jVar);
    }

    public static com.disney.wdpro.facilityui.datasources.z c(n1 n1Var, com.disney.wdpro.park.map.i iVar) {
        return (com.disney.wdpro.facilityui.datasources.z) tk0.i.e(n1Var.T0(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.datasources.z get() {
        return c(this.module, (com.disney.wdpro.park.map.i) this.recommenderMapDataSourceProvider.get());
    }
}
