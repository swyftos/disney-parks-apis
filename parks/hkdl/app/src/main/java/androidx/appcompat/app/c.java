package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c extends m implements DialogInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AlertController f1052g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f1053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1054b;

        public a(Context context) {
            this(context, c.p(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f960w = listAdapter;
            bVar.f961x = onClickListener;
            return this;
        }

        public a b(boolean z6) {
            this.f1053a.f955r = z6;
            return this;
        }

        public a c(View view) {
            this.f1053a.f944g = view;
            return this;
        }

        public c create() {
            c cVar = new c(this.f1053a.f938a, this.f1054b);
            this.f1053a.a(cVar.f1052g);
            cVar.setCancelable(this.f1053a.f955r);
            if (this.f1053a.f955r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f1053a.f956s);
            cVar.setOnDismissListener(this.f1053a.f957t);
            DialogInterface.OnKeyListener onKeyListener = this.f1053a.f958u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public a d(int i6) {
            this.f1053a.f940c = i6;
            return this;
        }

        public a e(Drawable drawable) {
            this.f1053a.f941d = drawable;
            return this;
        }

        public a f(int i6) {
            TypedValue typedValue = new TypedValue();
            this.f1053a.f938a.getTheme().resolveAttribute(i6, typedValue, true);
            this.f1053a.f940c = typedValue.resourceId;
            return this;
        }

        public a g(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f959v = charSequenceArr;
            bVar.f961x = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.f1053a.f938a;
        }

        public a h(int i6) {
            AlertController.b bVar = this.f1053a;
            bVar.f945h = bVar.f938a.getText(i6);
            return this;
        }

        public a i(CharSequence charSequence) {
            this.f1053a.f945h = charSequence;
            return this;
        }

        public a j(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f959v = charSequenceArr;
            bVar.J = onMultiChoiceClickListener;
            bVar.F = zArr;
            bVar.G = true;
            return this;
        }

        public a k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f949l = charSequence;
            bVar.f951n = onClickListener;
            return this;
        }

        public a l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f952o = charSequence;
            bVar.f954q = onClickListener;
            return this;
        }

        public a m(DialogInterface.OnCancelListener onCancelListener) {
            this.f1053a.f956s = onCancelListener;
            return this;
        }

        public a n(DialogInterface.OnDismissListener onDismissListener) {
            this.f1053a.f957t = onDismissListener;
            return this;
        }

        public a o(DialogInterface.OnKeyListener onKeyListener) {
            this.f1053a.f958u = onKeyListener;
            return this;
        }

        public a p(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f946i = charSequence;
            bVar.f948k = onClickListener;
            return this;
        }

        public a q(ListAdapter listAdapter, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f960w = listAdapter;
            bVar.f961x = onClickListener;
            bVar.I = i6;
            bVar.H = true;
            return this;
        }

        public a r(CharSequence[] charSequenceArr, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f959v = charSequenceArr;
            bVar.f961x = onClickListener;
            bVar.I = i6;
            bVar.H = true;
            return this;
        }

        public c s() {
            c cVarCreate = create();
            cVarCreate.show();
            return cVarCreate;
        }

        public a setNegativeButton(int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f949l = bVar.f938a.getText(i6);
            this.f1053a.f951n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1053a;
            bVar.f946i = bVar.f938a.getText(i6);
            this.f1053a.f948k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f1053a.f943f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f1053a;
            bVar.f963z = view;
            bVar.f962y = 0;
            bVar.E = false;
            return this;
        }

        public a(Context context, int i6) {
            this.f1053a = new AlertController.b(new ContextThemeWrapper(context, c.p(context, i6)));
            this.f1054b = i6;
        }
    }

    protected c(Context context, int i6) {
        super(context, p(context, i6));
        this.f1052g = new AlertController(getContext(), this, getWindow());
    }

    static int p(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i.a.f16776o, typedValue, true);
        return typedValue.resourceId;
    }

    public Button n(int i6) {
        return this.f1052g.c(i6);
    }

    public ListView o() {
        return this.f1052g.e();
    }

    @Override // androidx.appcompat.app.m, androidx.p000activity.z, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1052g.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (this.f1052g.g(i6, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (this.f1052g.h(i6, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // androidx.appcompat.app.m, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1052g.q(charSequence);
    }
}
