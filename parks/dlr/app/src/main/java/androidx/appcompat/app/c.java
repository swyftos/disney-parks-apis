package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c extends m implements DialogInterface {
    static final int LAYOUT_HINT_NONE = 0;
    static final int LAYOUT_HINT_SIDE = 1;
    final AlertController mAlert;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f976b;

        public a(Context context) {
            this(context, c.resolveDialogTheme(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f881w = listAdapter;
            bVar.f882x = onClickListener;
            return this;
        }

        public a b(boolean z5) {
            this.f975a.f876r = z5;
            return this;
        }

        public a c(View view) {
            this.f975a.f865g = view;
            return this;
        }

        public c create() {
            c cVar = new c(this.f975a.f859a, this.f976b);
            this.f975a.a(cVar.mAlert);
            cVar.setCancelable(this.f975a.f876r);
            if (this.f975a.f876r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f975a.f877s);
            cVar.setOnDismissListener(this.f975a.f878t);
            DialogInterface.OnKeyListener onKeyListener = this.f975a.f879u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public a d(int i6) {
            this.f975a.f861c = i6;
            return this;
        }

        public a e(Drawable drawable) {
            this.f975a.f862d = drawable;
            return this;
        }

        public a f(int i6) {
            TypedValue typedValue = new TypedValue();
            this.f975a.f859a.getTheme().resolveAttribute(i6, typedValue, true);
            this.f975a.f861c = typedValue.resourceId;
            return this;
        }

        public a g(int i6) {
            AlertController.b bVar = this.f975a;
            bVar.f866h = bVar.f859a.getText(i6);
            return this;
        }

        public Context getContext() {
            return this.f975a.f859a;
        }

        public a h(CharSequence charSequence) {
            this.f975a.f866h = charSequence;
            return this;
        }

        public a i(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f880v = charSequenceArr;
            bVar.J = onMultiChoiceClickListener;
            bVar.F = zArr;
            bVar.G = true;
            return this;
        }

        public a j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f870l = charSequence;
            bVar.f872n = onClickListener;
            return this;
        }

        public a k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f873o = charSequence;
            bVar.f875q = onClickListener;
            return this;
        }

        public a l(DialogInterface.OnCancelListener onCancelListener) {
            this.f975a.f877s = onCancelListener;
            return this;
        }

        public a m(DialogInterface.OnDismissListener onDismissListener) {
            this.f975a.f878t = onDismissListener;
            return this;
        }

        public a n(DialogInterface.OnKeyListener onKeyListener) {
            this.f975a.f879u = onKeyListener;
            return this;
        }

        public a o(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f867i = charSequence;
            bVar.f869k = onClickListener;
            return this;
        }

        public a p(ListAdapter listAdapter, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f881w = listAdapter;
            bVar.f882x = onClickListener;
            bVar.I = i6;
            bVar.H = true;
            return this;
        }

        public a q(CharSequence[] charSequenceArr, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f880v = charSequenceArr;
            bVar.f882x = onClickListener;
            bVar.I = i6;
            bVar.H = true;
            return this;
        }

        public c r() {
            c cVarCreate = create();
            cVarCreate.show();
            return cVarCreate;
        }

        public a setNegativeButton(int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f870l = bVar.f859a.getText(i6);
            this.f975a.f872n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f975a;
            bVar.f867i = bVar.f859a.getText(i6);
            this.f975a.f869k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f975a.f864f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f975a;
            bVar.f884z = view;
            bVar.f883y = 0;
            bVar.E = false;
            return this;
        }

        public a(Context context, int i6) {
            this.f975a = new AlertController.b(new ContextThemeWrapper(context, c.resolveDialogTheme(context, i6)));
            this.f976b = i6;
        }
    }

    protected c(Context context) {
        this(context, 0);
    }

    static int resolveDialogTheme(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i.a.f12161o, typedValue, true);
        return typedValue.resourceId;
    }

    public Button getButton(int i6) {
        return this.mAlert.c(i6);
    }

    public ListView getListView() {
        return this.mAlert.e();
    }

    @Override // androidx.appcompat.app.m, androidx.p000activity.z, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mAlert.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (this.mAlert.g(i6, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (this.mAlert.h(i6, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    public void setButton(int i6, CharSequence charSequence, Message message) {
        this.mAlert.k(i6, charSequence, null, message, null);
    }

    void setButtonPanelLayoutHint(int i6) {
        this.mAlert.l(i6);
    }

    public void setCustomTitle(View view) {
        this.mAlert.m(view);
    }

    public void setIcon(int i6) {
        this.mAlert.n(i6);
    }

    public void setIconAttribute(int i6) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i6, typedValue, true);
        this.mAlert.n(typedValue.resourceId);
    }

    public void setMessage(CharSequence charSequence) {
        this.mAlert.p(charSequence);
    }

    @Override // androidx.appcompat.app.m, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.mAlert.r(charSequence);
    }

    public void setView(View view) {
        this.mAlert.t(view);
    }

    protected c(Context context, int i6) {
        super(context, resolveDialogTheme(context, i6));
        this.mAlert = new AlertController(getContext(), this, getWindow());
    }

    public void setButton(int i6, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.k(i6, charSequence, onClickListener, null, null);
    }

    public void setIcon(Drawable drawable) {
        this.mAlert.o(drawable);
    }

    public void setView(View view, int i6, int i7, int i8, int i9) {
        this.mAlert.u(view, i6, i7, i8, i9);
    }

    public void setButton(int i6, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.k(i6, charSequence, onClickListener, null, drawable);
    }

    protected c(Context context, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z5);
        setOnCancelListener(onCancelListener);
    }
}
