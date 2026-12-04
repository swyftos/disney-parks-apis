package androidx.appcompat.app;

import Ta.C1310t;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o extends androidx.view.q implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f6104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1310t.a f6105e;

    public o(Context context, int i5) {
        super(context, f(context, i5));
        this.f6105e = new C1310t.a() { // from class: androidx.appcompat.app.n
            @Override // Ta.C1310t.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f6103a.g(keyEvent);
            }
        };
        f fVarE = e();
        fVarE.L(f(context, i5));
        fVarE.w(null);
    }

    private static int f(Context context, int i5) {
        if (i5 != 0) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.view.q, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C1310t.b(this.f6105e, getWindow().getDecorView(), this, keyEvent);
    }

    public f e() {
        if (this.f6104d == null) {
            this.f6104d = f.i(this, this);
        }
        return this.f6104d;
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i5) {
        return (T) e().j(i5);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i5) {
        return e().F(i5);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().t();
    }

    @Override // androidx.view.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().s();
        super.onCreate(bundle);
        e().w(bundle);
    }

    @Override // androidx.view.q, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().C();
    }

    @Override // androidx.view.q, android.app.Dialog
    public void setContentView(int i5) {
        e().G(i5);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().M(charSequence);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b x0(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // androidx.view.q, android.app.Dialog
    public void setContentView(View view) {
        e().H(view);
    }

    @Override // androidx.view.q, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e().I(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i5) {
        super.setTitle(i5);
        e().M(getContext().getString(i5));
    }

    @Override // androidx.appcompat.app.d
    public void j0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void o0(androidx.appcompat.view.b bVar) {
    }
}
