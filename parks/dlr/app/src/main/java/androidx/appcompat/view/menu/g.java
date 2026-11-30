package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f1289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.c f1290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f1291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k.a f1292d;

    public g(f fVar) {
        this.f1289a = fVar;
    }

    public void a() {
        androidx.appcompat.app.c cVar = this.f1290b;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void b(f fVar, boolean z5) {
        if (z5 || fVar == this.f1289a) {
            a();
        }
        k.a aVar = this.f1292d;
        if (aVar != null) {
            aVar.b(fVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c(f fVar) {
        k.a aVar = this.f1292d;
        if (aVar != null) {
            return aVar.c(fVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        f fVar = this.f1289a;
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(fVar.u());
        d dVar = new d(aVar.getContext(), i.g.f12254j);
        this.f1291c = dVar;
        dVar.h(this);
        this.f1289a.b(this.f1291c);
        aVar.a(this.f1291c.a(), this);
        View viewY = fVar.y();
        if (viewY != null) {
            aVar.c(viewY);
        } else {
            aVar.e(fVar.w()).setTitle(fVar.x());
        }
        aVar.n(this);
        androidx.appcompat.app.c cVarCreate = aVar.create();
        this.f1290b = cVarCreate;
        cVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1290b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1290b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i6) {
        this.f1289a.M((h) this.f1291c.a().getItem(i6), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1291c.b(this.f1289a, true);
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
                Window window2 = this.f1290b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1290b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1289a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1289a.performShortcut(i6, keyEvent, 0);
    }
}
