package ga0;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.view.d;
import pa0.i;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class b extends androidx.appcompat.app.c.a {
    private static final int e = i.a.n;
    private static final int f = l.a;
    private static final int g = z90.c.x;
    private Drawable c;
    private final Rect d;

    public b(Context context) {
        this(context, 0);
    }

    private static Context t(Context context) {
        int iU = u(context);
        Context contextD = ra0.a.d(context, (AttributeSet) null, e, f);
        return iU == 0 ? contextD : new d(contextD, iU);
    }

    private static int u(Context context) {
        TypedValue typedValueA = ma0.b.a(context, g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private static int v(Context context, int i) {
        return i == 0 ? u(context) : i;
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b e(Drawable drawable) {
        return (b) super.e(drawable);
    }

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b f(int i) {
        return (b) super.f(i);
    }

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b g(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (b) super.g(charSequenceArr, onClickListener);
    }

    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b h(int i) {
        return (b) super.h(i);
    }

    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b i(CharSequence charSequence) {
        return (b) super.i(charSequence);
    }

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b j(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.j(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.setNegativeButton(i, onClickListener);
    }

    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.k(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public b l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.l(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public b m(DialogInterface.OnCancelListener onCancelListener) {
        return (b) super.m(onCancelListener);
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b n(DialogInterface.OnDismissListener onDismissListener) {
        return (b) super.n(onDismissListener);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b o(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.o(onKeyListener);
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.setPositiveButton(i, onClickListener);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b p(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.p(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public b q(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.q(listAdapter, i, onClickListener);
    }

    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b r(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.r(charSequenceArr, i, onClickListener);
    }

    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b setTitle(CharSequence charSequence) {
        return (b) super.setTitle(charSequence);
    }

    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b setView(View view) {
        return (b) super.setView(view);
    }

    public androidx.appcompat.app.c create() {
        androidx.appcompat.app.c cVarCreate = super.create();
        Window window = cVarCreate.getWindow();
        View decorView = window.getDecorView();
        i iVar = this.c;
        if (iVar instanceof i) {
            iVar.h0(decorView.getElevation());
        }
        window.setBackgroundDrawable(c.b(this.c, this.d));
        decorView.setOnTouchListener(new a(cVarCreate, this.d));
        return cVarCreate;
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public b a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.a(listAdapter, onClickListener);
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public b b(boolean z) {
        return (b) super.b(z);
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b c(View view) {
        return (b) super.c(view);
    }

    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b d(int i) {
        return (b) super.d(i);
    }

    public b(Context context, int i) {
        super(t(context), v(context, i));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = c.a(context2, i2, i3);
        int iC = fa0.a.c(context2, z90.c.l, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, m.q3, i2, i3);
        int color = typedArrayObtainStyledAttributes.getColor(m.v3, iC);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = new i(context2, (AttributeSet) null, i2, i3);
        iVar.W(context2);
        iVar.i0(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            iVar.e0(dimension);
        }
        this.c = iVar;
    }
}
