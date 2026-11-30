package qs;

import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class v {
    private final List<x> strategies;

    @Inject
    public v(List<x> list) {
        this.strategies = list;
    }

    public CharSequence a(au.x xVar, ws.i iVar, ws.g gVar) {
        com.google.common.base.p.t(xVar, "Tried to get status on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.d(xVar, xVar.getFacets(), iVar, gVar) : "";
    }

    public x b(au.x xVar, ws.i iVar, ws.g gVar) {
        if (gVar == null) {
            return null;
        }
        for (x xVar2 : this.strategies) {
            if (xVar2.e(xVar, iVar, gVar)) {
                return xVar2;
            }
        }
        return null;
    }

    public CharSequence c(au.x xVar, ws.i iVar, ws.g gVar) {
        com.google.common.base.p.t(xVar, "Tried to get status on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.c(xVar, iVar, gVar) : "";
    }

    public CharSequence d(au.x xVar, ws.i iVar, ws.g gVar) {
        com.google.common.base.p.t(xVar, "Tried to get icon on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.f(xVar) : "";
    }

    public CharSequence e(au.x xVar, ws.i iVar, ws.g gVar) {
        com.google.common.base.p.t(xVar, "Tried to get facility flag label on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.g(xVar) : "";
    }

    public CharSequence f(au.x xVar, ws.i iVar, ws.g gVar) {
        com.google.common.base.p.t(xVar, "Tried to get status on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.b(xVar, xVar.getFacets(), iVar, gVar) : "";
    }

    public CharSequence g(au.x xVar, ws.i iVar, ws.g gVar) {
        x xVarB;
        com.google.common.base.p.t(xVar, "Tried to get status on a null finder item");
        return (!h(xVar, iVar) || (xVarB = b(xVar, iVar, gVar)) == null) ? "" : xVarB.a(xVar, iVar);
    }

    public boolean h(au.x xVar, ws.i iVar) {
        com.google.common.base.p.t(xVar, "Tried to get status on a null finder item");
        if (iVar == null) {
            return false;
        }
        for (x xVar2 : this.strategies) {
            if ((xVar2 instanceof y) && xVar2.e(xVar, iVar, null)) {
                return !com.google.common.base.v.b(iVar.j(xVar));
            }
        }
        return false;
    }
}
