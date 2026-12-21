package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import p159m0.C4524t;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o extends androidx.view.q implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f15456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C4524t.a f15457e;

    public o(Context context, int i10) {
        super(context, f(context, i10));
        this.f15457e = new C4524t.a() { // from class: androidx.appcompat.app.n
            @Override // p159m0.C4524t.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f15455a.g(keyEvent);
            }
        };
        f fVarE = e();
        fVarE.L(f(context, i10));
        fVarE.w(null);
    }

    private static int f(Context context, int i10) {
        if (i10 != 0) {
            return i10;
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
        return C4524t.b(this.f15457e, getWindow().getDecorView(), this, keyEvent);
    }

    public f e() {
        if (this.f15456d == null) {
            this.f15456d = f.i(this, this);
        }
        return this.f15456d;
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        return (T) e().j(i10);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i10) {
        return e().F(i10);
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
    public void setContentView(int i10) {
        e().G(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().M(charSequence);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b y0(androidx.appcompat.view.b.a aVar) {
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
    public void setTitle(int i10) {
        super.setTitle(i10);
        e().M(getContext().getString(i10));
    }

    @Override // androidx.appcompat.app.d
    public void m0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void p0(androidx.appcompat.view.b bVar) {
    }
}
