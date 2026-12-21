package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R$layout;

/* JADX INFO: compiled from: MenuDialogHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f15761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.b f15762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f15763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m.a f15764d;

    public h(g gVar) {
        this.f15761a = gVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f15762b;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void b(g gVar, boolean z10) {
        if (z10 || gVar == this.f15761a) {
            a();
        }
        m.a aVar = this.f15764d;
        if (aVar != null) {
            aVar.b(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean c(g gVar) {
        m.a aVar = this.f15764d;
        if (aVar != null) {
            return aVar.c(gVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        g gVar = this.f15761a;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(gVar.u());
        e eVar = new e(aVar.getContext(), R$layout.abc_list_menu_item_layout);
        this.f15763c = eVar;
        eVar.e(this);
        this.f15761a.b(this.f15763c);
        aVar.a(this.f15763c.a(), this);
        View viewY = gVar.y();
        if (viewY != null) {
            aVar.b(viewY);
        } else {
            aVar.c(gVar.w()).setTitle(gVar.x());
        }
        aVar.f(this);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        this.f15762b = bVarCreate;
        bVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f15762b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f15762b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f15761a.L((i) this.f15763c.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f15763c.b(this.f15761a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f15762b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f15762b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f15761a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f15761a.performShortcut(i10, keyEvent, 0);
    }
}
