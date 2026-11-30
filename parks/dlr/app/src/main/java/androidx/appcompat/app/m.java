package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class m extends androidx.p000activity.z implements e {
    private g mDelegate;
    private final androidx.core.view.p.a mKeyDispatcher;

    public m(Context context) {
        this(context, 0);
    }

    private static int getThemeResId(Context context, int i6) {
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i.a.B, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().f(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().D();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.p.b(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i6) {
        return (T) getDelegate().n(i6);
    }

    public g getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = g.m(this, this);
        }
        return this.mDelegate;
    }

    public a getSupportActionBar() {
        return getDelegate().x();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().z();
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        getDelegate().y();
        super.onCreate(bundle);
        getDelegate().C(bundle);
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    protected void onStop() {
        super.onStop();
        getDelegate().I();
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
        initializeViewTreeOwners();
        getDelegate().M(i6);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().U(charSequence);
    }

    boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i6) {
        return getDelegate().L(i6);
    }

    public m(Context context, int i6) {
        super(context, getThemeResId(context, i6));
        this.mKeyDispatcher = new androidx.core.view.p.a() { // from class: androidx.appcompat.app.l
            @Override // androidx.core.view.p.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f996a.superDispatchKeyEvent(keyEvent);
            }
        };
        g delegate = getDelegate();
        delegate.T(getThemeResId(context, i6));
        delegate.C(null);
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().N(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i6) {
        super.setTitle(i6);
        getDelegate().U(getContext().getString(i6));
    }

    @Override // androidx.p000activity.z, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().O(view, layoutParams);
    }

    protected m(Context context, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.mKeyDispatcher = new androidx.core.view.p.a() { // from class: androidx.appcompat.app.l
            @Override // androidx.core.view.p.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f996a.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z5);
        setOnCancelListener(onCancelListener);
    }
}
