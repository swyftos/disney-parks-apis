package a90;

import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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

    public boolean e() {
        return this.ptrHandler != null;
    }

    @Override // a90.c
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, b90.a aVar) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIPositionChange(ptrBaseContainer, z, b, aVar);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // a90.c
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIRefreshBegin(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // a90.c
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        do {
            c cVarD = this.d();
            if (cVarD != null) {
                cVarD.onUIRefreshComplete(ptrBaseContainer);
            }
            this = this.ptrHandlerHolder;
        } while (this != null);
    }

    @Override // a90.c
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

    @Override // a90.c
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
