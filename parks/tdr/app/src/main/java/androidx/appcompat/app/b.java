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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b extends o implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AlertController f5985f;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f5986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5987b;

        public a(Context context) {
            this(context, b.j(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f5986a;
            bVar.f5967w = listAdapter;
            bVar.f5968x = onClickListener;
            return this;
        }

        public a b(View view) {
            this.f5986a.f5951g = view;
            return this;
        }

        public a c(Drawable drawable) {
            this.f5986a.f5948d = drawable;
            return this;
        }

        public b create() {
            b bVar = new b(this.f5986a.f5945a, this.f5987b);
            this.f5986a.a(bVar.f5985f);
            bVar.setCancelable(this.f5986a.f5962r);
            if (this.f5986a.f5962r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f5986a.f5963s);
            bVar.setOnDismissListener(this.f5986a.f5964t);
            DialogInterface.OnKeyListener onKeyListener = this.f5986a.f5965u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public a d(CharSequence charSequence) {
            this.f5986a.f5952h = charSequence;
            return this;
        }

        public a e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f5986a;
            bVar.f5956l = charSequence;
            bVar.f5958n = onClickListener;
            return this;
        }

        public a f(DialogInterface.OnKeyListener onKeyListener) {
            this.f5986a.f5965u = onKeyListener;
            return this;
        }

        public a g(ListAdapter listAdapter, int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f5986a;
            bVar.f5967w = listAdapter;
            bVar.f5968x = onClickListener;
            bVar.f5938I = i5;
            bVar.f5937H = true;
            return this;
        }

        public Context getContext() {
            return this.f5986a.f5945a;
        }

        public a setNegativeButton(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f5986a;
            bVar.f5956l = bVar.f5945a.getText(i5);
            this.f5986a.f5958n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f5986a;
            bVar.f5953i = bVar.f5945a.getText(i5);
            this.f5986a.f5955k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f5986a.f5950f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f5986a;
            bVar.f5970z = view;
            bVar.f5969y = 0;
            bVar.f5934E = false;
            return this;
        }

        public a(Context context, int i5) {
            this.f5986a = new AlertController.b(new ContextThemeWrapper(context, b.j(context, i5)));
            this.f5987b = i5;
        }
    }

    protected b(Context context, int i5) {
        super(context, j(context, i5));
        this.f5985f = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i5) {
        if (((i5 >>> 24) & 255) >= 1) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f5985f.d();
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5985f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (this.f5985f.f(i5, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i5, KeyEvent keyEvent) {
        if (this.f5985f.g(i5, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i5, keyEvent);
    }

    @Override // androidx.appcompat.app.o, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f5985f.p(charSequence);
    }
}
