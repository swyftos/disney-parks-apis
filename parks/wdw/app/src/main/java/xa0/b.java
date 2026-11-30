package xa0;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.view.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import gb0.i;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
public class b extends androidx.appcompat.app.c.a {
    private static final int e = i.a.alertDialogStyle;
    private static final int f = l.MaterialAlertDialog_MaterialComponents;
    private static final int g = qa0.c.materialAlertDialogTheme;
    private Drawable c;
    private final Rect d;

    public b(Context context) {
        this(context, 0);
    }

    private static Context s(Context context) {
        int iT = t(context);
        Context contextD = ib0.a.d(context, null, e, f);
        return iT == 0 ? contextD : new d(contextD, iT);
    }

    private static int t(Context context) {
        TypedValue typedValueA = db0.b.a(context, g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private static int u(Context context, int i) {
        return i == 0 ? t(context) : i;
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b f(int i) {
        return (b) super.f(i);
    }

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b g(int i) {
        return (b) super.g(i);
    }

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b h(CharSequence charSequence) {
        return (b) super.h(charSequence);
    }

    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b i(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.i(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.setNegativeButton(i, onClickListener);
    }

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.j(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.k(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b l(DialogInterface.OnCancelListener onCancelListener) {
        return (b) super.l(onCancelListener);
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public b m(DialogInterface.OnDismissListener onDismissListener) {
        return (b) super.m(onDismissListener);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public b n(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.n(onKeyListener);
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.setPositiveButton(i, onClickListener);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b o(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.o(charSequence, onClickListener);
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b p(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.p(listAdapter, i, onClickListener);
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b q(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        return (b) super.q(charSequenceArr, i, onClickListener);
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public b setTitle(CharSequence charSequence) {
        return (b) super.setTitle(charSequence);
    }

    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b setView(View view) {
        return (b) super.setView(view);
    }

    public androidx.appcompat.app.c create() {
        androidx.appcompat.app.c cVarCreate = super.create();
        Window window = cVarCreate.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.c;
        if (drawable instanceof i) {
            ((i) drawable).h0(decorView.getElevation());
        }
        window.setBackgroundDrawable(c.b(this.c, this.d));
        decorView.setOnTouchListener(new a(cVarCreate, this.d));
        return cVarCreate;
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public b a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.a(listAdapter, onClickListener);
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public b b(boolean z) {
        return (b) super.b(z);
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public b c(View view) {
        return (b) super.c(view);
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b d(int i) {
        return (b) super.d(i);
    }

    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b e(Drawable drawable) {
        return (b) super.e(drawable);
    }

    public b(Context context, int i) {
        super(s(context), u(context, i));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = c.a(context2, i2, i3);
        int iC = wa0.a.c(context2, qa0.c.colorSurface, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, m.MaterialAlertDialog, i2, i3);
        int color = typedArrayObtainStyledAttributes.getColor(m.MaterialAlertDialog_backgroundTint, iC);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = new i(context2, null, i2, i3);
        iVar.W(context2);
        iVar.i0(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= BitmapDescriptorFactory.HUE_RED) {
            iVar.e0(dimension);
        }
        this.c = iVar;
    }
}
