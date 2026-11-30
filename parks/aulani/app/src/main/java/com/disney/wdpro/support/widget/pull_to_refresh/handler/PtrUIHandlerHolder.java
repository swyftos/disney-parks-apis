package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PtrUIHandlerHolder implements PtrUIHandler {
    private PtrUIHandler ptrHandler;
    private PtrUIHandlerHolder ptrHandlerHolder;

    private boolean contains(PtrUIHandler handler) {
        PtrUIHandler ptrUIHandler = this.ptrHandler;
        return ptrUIHandler != null && ptrUIHandler == handler;
    }

    private PtrUIHandlerHolder() {
    }

    public boolean hasHandler() {
        return this.ptrHandler != null;
    }

    private PtrUIHandler getHandler() {
        return this.ptrHandler;
    }

    public static void addHandler(PtrUIHandlerHolder head, PtrUIHandler handler) {
        if (handler == null || head == null) {
            return;
        }
        if (head.ptrHandler == null) {
            head.ptrHandler = handler;
            return;
        }
        while (!head.contains(handler)) {
            PtrUIHandlerHolder ptrUIHandlerHolder = head.ptrHandlerHolder;
            if (ptrUIHandlerHolder == null) {
                PtrUIHandlerHolder ptrUIHandlerHolder2 = new PtrUIHandlerHolder();
                ptrUIHandlerHolder2.ptrHandler = handler;
                head.ptrHandlerHolder = ptrUIHandlerHolder2;
                return;
            }
            head = ptrUIHandlerHolder;
        }
    }

    public static PtrUIHandlerHolder create() {
        return new PtrUIHandlerHolder();
    }

    public static PtrUIHandlerHolder removeHandler(PtrUIHandlerHolder head, PtrUIHandler handler) {
        if (head == null || handler == null || head.ptrHandler == null) {
            return head;
        }
        PtrUIHandlerHolder ptrUIHandlerHolder = head;
        PtrUIHandlerHolder ptrUIHandlerHolder2 = null;
        do {
            if (!head.contains(handler)) {
                ptrUIHandlerHolder2 = head;
                head = head.ptrHandlerHolder;
            } else if (ptrUIHandlerHolder2 == null) {
                ptrUIHandlerHolder = head.ptrHandlerHolder;
                head.ptrHandlerHolder = null;
                head = ptrUIHandlerHolder;
            } else {
                ptrUIHandlerHolder2.ptrHandlerHolder = head.ptrHandlerHolder;
                head.ptrHandlerHolder = null;
                head = ptrUIHandlerHolder2.ptrHandlerHolder;
            }
        } while (head != null);
        return ptrUIHandlerHolder == null ? new PtrUIHandlerHolder() : ptrUIHandlerHolder;
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer frame) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIReset(frame);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer frame) {
        if (hasHandler()) {
            do {
                PtrUIHandler handler = this.getHandler();
                if (handler != null) {
                    handler.onUIRefreshPrepare(frame);
                }
                this = this.ptrHandlerHolder;
            } while (this != null);
        }
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer frame) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshBegin(frame);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer frame) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIRefreshComplete(frame);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, PtrIndicator ptrIndicator) {
        do {
            PtrUIHandler handler = this.getHandler();
            if (handler != null) {
                handler.onUIPositionChange(frame, isUnderTouch, status, ptrIndicator);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }
}
