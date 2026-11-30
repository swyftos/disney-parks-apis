package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PtrUIHandlerHolder implements PtrUIHandler {
    private PtrUIHandler ptrHandler;
    private PtrUIHandlerHolder ptrHandlerHolder;

    private PtrUIHandlerHolder() {
    }

    public static void addHandler(PtrUIHandlerHolder ptrUIHandlerHolder, PtrUIHandler ptrUIHandler) {
        if (ptrUIHandler == null || ptrUIHandlerHolder == null) {
            return;
        }
        if (ptrUIHandlerHolder.ptrHandler == null) {
            ptrUIHandlerHolder.ptrHandler = ptrUIHandler;
            return;
        }
        while (!ptrUIHandlerHolder.contains(ptrUIHandler)) {
            PtrUIHandlerHolder ptrUIHandlerHolder2 = ptrUIHandlerHolder.ptrHandlerHolder;
            if (ptrUIHandlerHolder2 == null) {
                PtrUIHandlerHolder ptrUIHandlerHolder3 = new PtrUIHandlerHolder();
                ptrUIHandlerHolder3.ptrHandler = ptrUIHandler;
                ptrUIHandlerHolder.ptrHandlerHolder = ptrUIHandlerHolder3;
                return;
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder2;
        }
    }

    private boolean contains(PtrUIHandler ptrUIHandler) {
        PtrUIHandler ptrUIHandler2 = this.ptrHandler;
        return ptrUIHandler2 != null && ptrUIHandler2 == ptrUIHandler;
    }

    public static PtrUIHandlerHolder create() {
        return new PtrUIHandlerHolder();
    }

    private PtrUIHandler getHandler() {
        return this.ptrHandler;
    }

    public static PtrUIHandlerHolder removeHandler(PtrUIHandlerHolder ptrUIHandlerHolder, PtrUIHandler ptrUIHandler) {
        if (ptrUIHandlerHolder == null || ptrUIHandler == null || ptrUIHandlerHolder.ptrHandler == null) {
            return ptrUIHandlerHolder;
        }
        PtrUIHandlerHolder ptrUIHandlerHolder2 = ptrUIHandlerHolder;
        PtrUIHandlerHolder ptrUIHandlerHolder3 = null;
        do {
            if (!ptrUIHandlerHolder.contains(ptrUIHandler)) {
                ptrUIHandlerHolder3 = ptrUIHandlerHolder;
                ptrUIHandlerHolder = ptrUIHandlerHolder.ptrHandlerHolder;
            } else if (ptrUIHandlerHolder3 == null) {
                ptrUIHandlerHolder2 = ptrUIHandlerHolder.ptrHandlerHolder;
                ptrUIHandlerHolder.ptrHandlerHolder = null;
                ptrUIHandlerHolder = ptrUIHandlerHolder2;
            } else {
                ptrUIHandlerHolder3.ptrHandlerHolder = ptrUIHandlerHolder.ptrHandlerHolder;
                ptrUIHandlerHolder.ptrHandlerHolder = null;
                ptrUIHandlerHolder = ptrUIHandlerHolder3.ptrHandlerHolder;
            }
        } while (ptrUIHandlerHolder != null);
        return ptrUIHandlerHolder2 == null ? new PtrUIHandlerHolder() : ptrUIHandlerHolder2;
    }

    public boolean hasHandler() {
        return this.ptrHandler != null;
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, PtrIndicator ptrIndicator) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIPositionChange(ptrBaseContainer, z, b, ptrIndicator);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshBegin(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshComplete(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        if (hasHandler()) {
            do {
                PtrUIHandler handler = this.getHandler();
                if (handler != null) {
                    handler.onUIRefreshPrepare(ptrBaseContainer);
                }
                this = this.ptrHandlerHolder;
            } while (this != null);
        }
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIReset(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }
}
