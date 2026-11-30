package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f1369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.c f1370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f1371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k.a f1372d;

    public g(f fVar) {
        this.f1369a = fVar;
    }

    public void a() {
        androidx.appcompat.app.c cVar = this.f1370b;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void b(f fVar, boolean z6) {
        if (z6 || fVar == this.f1369a) {
            a();
        }
        k.a aVar = this.f1372d;
        if (aVar != null) {
            aVar.b(fVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c(f fVar) {
        k.a aVar = this.f1372d;
        if (aVar != null) {
            return aVar.c(fVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        f fVar = this.f1369a;
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(fVar.u());
        d dVar = new d(aVar.getContext(), i.g.f16869j);
        this.f1371c = dVar;
        dVar.h(this);
        this.f1369a.b(this.f1371c);
        aVar.a(this.f1371c.a(), this);
        View viewY = fVar.y();
        if (viewY != null) {
            aVar.c(viewY);
        } else {
            aVar.e(fVar.w()).setTitle(fVar.x());
        }
        aVar.o(this);
        androidx.appcompat.app.c cVarCreate = aVar.create();
        this.f1370b = cVarCreate;
        cVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1370b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1370b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i6) {
        this.f1369a.M((h) this.f1371c.a().getItem(i6), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1371c.b(this.f1369a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f1370b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1370b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1369a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1369a.performShortcut(i6, keyEvent, 0);
    }
}
