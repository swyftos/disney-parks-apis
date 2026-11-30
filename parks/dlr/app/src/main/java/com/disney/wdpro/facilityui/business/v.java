package com.disney.wdpro.facilityui.business;

import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class v {
    private static final String EMPTY_STRING = "";
    private static final String NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE = "Tried to get status on a null finder item";
    private final List<x> strategies;

    @Inject
    public v(List<x> list) {
        this.strategies = list;
    }

    public CharSequence a(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        com.google.common.base.s.t(xVar, NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE);
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.f(xVar, xVar.getFacets(), iVar, gVar) : "";
    }

    public x b(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (gVar == null) {
            return null;
        }
        for (x xVar2 : this.strategies) {
            if (xVar2.d(xVar, iVar, gVar)) {
                return xVar2;
            }
        }
        return null;
    }

    public CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        com.google.common.base.s.t(xVar, NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE);
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.c(xVar, iVar, gVar) : "";
    }

    public CharSequence d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        com.google.common.base.s.t(xVar, "Tried to get icon on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.a(xVar) : "";
    }

    public CharSequence e(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        com.google.common.base.s.t(xVar, "Tried to get facility flag label on a null finder item");
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.g(xVar) : "";
    }

    public CharSequence f(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        com.google.common.base.s.t(xVar, NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE);
        x xVarB = b(xVar, iVar, gVar);
        return xVarB != null ? xVarB.e(xVar, xVar.getFacets(), iVar, gVar) : "";
    }

    public CharSequence g(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        x xVarB;
        com.google.common.base.s.t(xVar, NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE);
        return (!h(xVar, iVar) || (xVarB = b(xVar, iVar, gVar)) == null) ? "" : xVarB.b(xVar, iVar);
    }

    public boolean h(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        com.google.common.base.s.t(xVar, NULL_FINDER_ITEM_STATUS_ERROR_MESSAGE);
        if (iVar == null) {
            return false;
        }
        for (x xVar2 : this.strategies) {
            if ((xVar2 instanceof y) && xVar2.d(xVar, iVar, null)) {
                return !com.google.common.base.y.b(iVar.j(xVar));
            }
        }
        return false;
    }
}
