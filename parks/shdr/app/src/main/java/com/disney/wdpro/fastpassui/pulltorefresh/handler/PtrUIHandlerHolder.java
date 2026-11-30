package com.disney.wdpro.fastpassui.pulltorefresh.handler;

import com.disney.wdpro.fastpassui.pulltorefresh.indicator.PtrIndicator;
import com.disney.wdpro.fastpassui.pulltorefresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PtrUIHandlerHolder implements PtrUIHandler {
    private PtrUIHandler mHandler;
    private PtrUIHandlerHolder mNext;

    private PtrUIHandlerHolder() {
    }

    public static void addHandler(PtrUIHandlerHolder ptrUIHandlerHolder, PtrUIHandler ptrUIHandler) {
        if (ptrUIHandler == null || ptrUIHandlerHolder == null) {
            return;
        }
        if (ptrUIHandlerHolder.mHandler == null) {
            ptrUIHandlerHolder.mHandler = ptrUIHandler;
            return;
        }
        while (!ptrUIHandlerHolder.contains(ptrUIHandler)) {
            PtrUIHandlerHolder ptrUIHandlerHolder2 = ptrUIHandlerHolder.mNext;
            if (ptrUIHandlerHolder2 == null) {
                PtrUIHandlerHolder ptrUIHandlerHolder3 = new PtrUIHandlerHolder();
                ptrUIHandlerHolder3.mHandler = ptrUIHandler;
                ptrUIHandlerHolder.mNext = ptrUIHandlerHolder3;
                return;
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder2;
        }
    }

    private boolean contains(PtrUIHandler ptrUIHandler) {
        PtrUIHandler ptrUIHandler2 = this.mHandler;
        return ptrUIHandler2 != null && ptrUIHandler2 == ptrUIHandler;
    }

    public static PtrUIHandlerHolder create() {
        return new PtrUIHandlerHolder();
    }

    private PtrUIHandler getHandler() {
        return this.mHandler;
    }

    public static PtrUIHandlerHolder removeHandler(PtrUIHandlerHolder ptrUIHandlerHolder, PtrUIHandler ptrUIHandler) {
        if (ptrUIHandlerHolder == null || ptrUIHandler == null || ptrUIHandlerHolder.mHandler == null) {
            return ptrUIHandlerHolder;
        }
        PtrUIHandlerHolder ptrUIHandlerHolder2 = ptrUIHandlerHolder;
        PtrUIHandlerHolder ptrUIHandlerHolder3 = null;
        do {
            if (!ptrUIHandlerHolder.contains(ptrUIHandler)) {
                ptrUIHandlerHolder3 = ptrUIHandlerHolder;
                ptrUIHandlerHolder = ptrUIHandlerHolder.mNext;
            } else if (ptrUIHandlerHolder3 == null) {
                ptrUIHandlerHolder2 = ptrUIHandlerHolder.mNext;
                ptrUIHandlerHolder.mNext = null;
                ptrUIHandlerHolder = ptrUIHandlerHolder2;
            } else {
                ptrUIHandlerHolder3.mNext = ptrUIHandlerHolder.mNext;
                ptrUIHandlerHolder.mNext = null;
                ptrUIHandlerHolder = ptrUIHandlerHolder3.mNext;
            }
        } while (ptrUIHandlerHolder != null);
        return ptrUIHandlerHolder2 == null ? new PtrUIHandlerHolder() : ptrUIHandlerHolder2;
    }

    public boolean hasHandler() {
        return this.mHandler != null;
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, PtrIndicator ptrIndicator) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIPositionChange(ptrBaseContainer, z, b, ptrIndicator);
            }
            this = this.mNext;
        } while (this != null);
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshBegin(ptrBaseContainer);
            }
            this = this.mNext;
        } while (this != null);
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshComplete(ptrBaseContainer);
            }
            this = this.mNext;
        } while (this != null);
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        if (hasHandler()) {
            do {
                PtrUIHandler handler = this.getHandler();
                if (handler != null) {
                    handler.onUIRefreshPrepare(ptrBaseContainer);
                }
                this = this.mNext;
            } while (this != null);
        }
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIReset(ptrBaseContainer);
            }
            this = this.mNext;
        } while (this != null);
    }
}
