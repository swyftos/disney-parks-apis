package e80;

import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: classes26.dex */
public class d implements c {
    private c ptrHandler;
    private d ptrHandlerHolder;

    private d() {
    }

    public static void a(d dVar, c cVar) {
        if (cVar == null || dVar == null) {
            return;
        }
        if (dVar.ptrHandler == null) {
            dVar.ptrHandler = cVar;
            return;
        }
        while (!dVar.b(cVar)) {
            d dVar2 = dVar.ptrHandlerHolder;
            if (dVar2 == null) {
                d dVar3 = new d();
                dVar3.ptrHandler = cVar;
                dVar.ptrHandlerHolder = dVar3;
                return;
            }
            dVar = dVar2;
        }
    }

    private boolean b(c cVar) {
        c cVar2 = this.ptrHandler;
        return cVar2 != null && cVar2 == cVar;
    }

    public static d c() {
        return new d();
    }

    private c d() {
        return this.ptrHandler;
    }

    public static d f(d dVar, c cVar) {
        if (dVar == null || cVar == null || dVar.ptrHandler == null) {
            return dVar;
        }
        d dVar2 = dVar;
        d dVar3 = null;
        do {
            if (!dVar.b(cVar)) {
                dVar3 = dVar;
                dVar = dVar.ptrHandlerHolder;
            } else if (dVar3 == null) {
                dVar2 = dVar.ptrHandlerHolder;
                dVar.ptrHandlerHolder = null;
                dVar = dVar2;
            } else {
                dVar3.ptrHandlerHolder = dVar.ptrHandlerHolder;
                dVar.ptrHandlerHolder = null;
                dVar = dVar3.ptrHandlerHolder;
            }
        } while (dVar != null);
        return dVar2 == null ? new d() : dVar2;
    }

    public boolean e() {
        return this.ptrHandler != null;
    }

    @Override // e80.c
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIPositionChange(ptrBaseContainer, z, b, aVar);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // e80.c
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIRefreshBegin(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // e80.c
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIRefreshComplete(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // e80.c
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        if (e()) {
            do {
                c cVarD = this.d();
                if (cVarD != null) {
                    cVarD.onUIRefreshPrepare(ptrBaseContainer);
                }
                this = this.ptrHandlerHolder;
            } while (this != null);
        }
    }

    @Override // e80.c
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIReset(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }
}
