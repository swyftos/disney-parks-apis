package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b extends o implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AlertController f15337f;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f15338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15339b;

        public a(Context context) {
            this(context, b.j(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f15338a;
            bVar.f15319w = listAdapter;
            bVar.f15320x = onClickListener;
            return this;
        }

        public a b(View view) {
            this.f15338a.f15303g = view;
            return this;
        }

        public a c(Drawable drawable) {
            this.f15338a.f15300d = drawable;
            return this;
        }

        public b create() {
            b bVar = new b(this.f15338a.f15297a, this.f15339b);
            this.f15338a.a(bVar.f15337f);
            bVar.setCancelable(this.f15338a.f15314r);
            if (this.f15338a.f15314r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f15338a.f15315s);
            bVar.setOnDismissListener(this.f15338a.f15316t);
            DialogInterface.OnKeyListener onKeyListener = this.f15338a.f15317u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public a d(CharSequence charSequence) {
            this.f15338a.f15304h = charSequence;
            return this;
        }

        public a e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f15338a;
            bVar.f15308l = charSequence;
            bVar.f15310n = onClickListener;
            return this;
        }

        public a f(DialogInterface.OnKeyListener onKeyListener) {
            this.f15338a.f15317u = onKeyListener;
            return this;
        }

        public a g(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f15338a;
            bVar.f15319w = listAdapter;
            bVar.f15320x = onClickListener;
            bVar.f15290I = i10;
            bVar.f15289H = true;
            return this;
        }

        public Context getContext() {
            return this.f15338a.f15297a;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f15338a;
            bVar.f15308l = bVar.f15297a.getText(i10);
            this.f15338a.f15310n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f15338a;
            bVar.f15305i = bVar.f15297a.getText(i10);
            this.f15338a.f15307k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f15338a.f15302f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f15338a;
            bVar.f15322z = view;
            bVar.f15321y = 0;
            bVar.f15286E = false;
            return this;
        }

        public a(Context context, int i10) {
            this.f15338a = new AlertController.b(new ContextThemeWrapper(context, b.j(context, i10)));
            this.f15339b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, j(context, i10));
        this.f15337f = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f15337f.d();
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15337f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f15337f.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f15337f.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.o, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f15337f.p(charSequence);
    }
}
