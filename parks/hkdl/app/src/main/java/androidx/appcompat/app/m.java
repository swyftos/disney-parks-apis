package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class m extends androidx.p000activity.z implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f1075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.core.view.n.a f1076f;

    public m(Context context, int i6) {
        super(context, k(context, i6));
        this.f1076f = new androidx.core.view.n.a() { // from class: androidx.appcompat.app.l
            @Override // androidx.core.view.n.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f1074a.l(keyEvent);
            }
        };
        g gVarJ = j();
        gVarJ.R(k(context, i6));
        gVarJ.z(null);
    }

    private static int k(Context context, int i6) {
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i.a.B, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        j().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        j().A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.n.b(this.f1076f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i6) {
        return (T) j().l(i6);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        j().w();
    }

    public g j() {
        if (this.f1075e == null) {
            this.f1075e = g.k(this, this);
        }
        return this.f1075e;
    }

    boolean l(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean m(int i6) {
        return j().J(i6);
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        j().v();
        super.onCreate(bundle);
        j().z(bundle);
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    protected void onStop() {
        super.onStop();
        j().F();
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void setContentView(int i6) {
        f();
        j().K(i6);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        j().S(charSequence);
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void setContentView(View view) {
        f();
        j().L(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i6) {
        super.setTitle(i6);
        j().S(getContext().getString(i6));
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        j().M(view, layoutParams);
    }
}
