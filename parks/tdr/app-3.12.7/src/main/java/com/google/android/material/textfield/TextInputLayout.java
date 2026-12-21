package com.google.android.material.textfield;

import W1.C1964d;
import W1.o;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C2257k;
import androidx.appcompat.widget.G;
import androidx.appcompat.widget.Y;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p159m0.C4506a;
import p159m0.C4526v;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class TextInputLayout extends LinearLayout {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final int f31429b1 = R$style.Widget_Design_TextInputLayout;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CharSequence f31430A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private PorterDuff.Mode f31431A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final TextView f31432B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private Drawable f31433B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f31434C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f31435C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private CharSequence f31436D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private Drawable f31437D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f31438E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private View.OnLongClickListener f31439E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p189o5.g f31440F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private View.OnLongClickListener f31441F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p189o5.g f31442G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final CheckableImageButton f31443G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p189o5.g f31444H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private ColorStateList f31445H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private p189o5.k f31446I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private PorterDuff.Mode f31447I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f31448J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private ColorStateList f31449J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private ColorStateList f31450K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f31451L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f31452M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f31453N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private ColorStateList f31454O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f31455P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f31456Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f31457R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f31458S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f31459T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private boolean f31460U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final int f31461V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    final com.google.android.material.internal.b f31462V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f31463W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private boolean f31464W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private boolean f31465X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private ValueAnimator f31466Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private boolean f31467Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f31468a;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f31469a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f31470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f31471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FrameLayout f31472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    EditText f31473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f31474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f31476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f31477i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f31478i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f31479j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f31480j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.material.textfield.g f31481k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f31482k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f31483l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f31484l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f31485m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f31486m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f31487n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f31488n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f31489o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Rect f31490o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f31491p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Rect f31492p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31493q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final RectF f31494q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f31495r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Typeface f31496r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f31497s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Drawable f31498s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f31499t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f31500t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f31501u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final LinkedHashSet<f> f31502u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f31503v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f31504v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1964d f31505w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final SparseArray<com.google.android.material.textfield.e> f31506w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C1964d f31507x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final CheckableImageButton f31508x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f31509y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final LinkedHashSet<g> f31510y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f31511z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ColorStateList f31512z0;

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f31508x0.performClick();
            TextInputLayout.this.f31508x0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f31473e.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f31462V0.d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends C4506a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f31517d;

        public e(TextInputLayout textInputLayout) {
            this.f31517d = textInputLayout;
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            EditText editText = this.f31517d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f31517d.getHint();
            CharSequence error = this.f31517d.getError();
            CharSequence placeholderText = this.f31517d.getPlaceholderText();
            int counterMaxLength = this.f31517d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f31517d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zN = this.f31517d.N();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f31517d.f31470b.v(hVar);
            if (!zIsEmpty) {
                hVar.B0(text);
            } else if (!TextUtils.isEmpty(string)) {
                hVar.B0(string);
                if (!zN && placeholderText != null) {
                    hVar.B0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                hVar.B0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                hVar.o0(string);
                hVar.y0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            hVar.q0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                hVar.k0(error);
            }
            View viewS = this.f31517d.f31481k.s();
            if (viewS != null) {
                hVar.p0(viewS);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i10);
    }

    static class h extends p236s0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f31518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f31519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f31520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f31521f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        CharSequence f31522g;

        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f31518c) + " hint=" + ((Object) this.f31520e) + " helperText=" + ((Object) this.f31521f) + " placeholderText=" + ((Object) this.f31522g) + "}";
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f31518c, parcel, i10);
            parcel.writeInt(this.f31519d ? 1 : 0);
            TextUtils.writeToParcel(this.f31520e, parcel, i10);
            TextUtils.writeToParcel(this.f31521f, parcel, i10);
            TextUtils.writeToParcel(this.f31522g, parcel, i10);
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.f31518c = (CharSequence) creator.createFromParcel(parcel);
            this.f31519d = parcel.readInt() == 1;
            this.f31520e = (CharSequence) creator.createFromParcel(parcel);
            this.f31521f = (CharSequence) creator.createFromParcel(parcel);
            this.f31522g = (CharSequence) creator.createFromParcel(parcel);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    private boolean A() {
        return this.f31434C && !TextUtils.isEmpty(this.f31436D) && (this.f31440F instanceof com.google.android.material.textfield.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(int i10) {
        if (i10 != 0 || this.f31460U0) {
            J();
        } else {
            h0();
        }
    }

    private void B() {
        Iterator<f> it = this.f31502u0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void B0(boolean z10, boolean z11) {
        int defaultColor = this.f31454O0.getDefaultColor();
        int colorForState = this.f31454O0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f31454O0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f31486m0 = colorForState2;
        } else if (z11) {
            this.f31486m0 = colorForState;
        } else {
            this.f31486m0 = defaultColor;
        }
    }

    private void C(int i10) {
        Iterator<g> it = this.f31510y0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i10);
        }
    }

    private void C0() {
        if (this.f31473e == null) {
            return;
        }
        Q.z0(this.f31432B, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.f31473e.getPaddingTop(), (K() || L()) ? 0 : Q.C(this.f31473e), this.f31473e.getPaddingBottom());
    }

    private void D(Canvas canvas) {
        p189o5.g gVar;
        if (this.f31444H == null || (gVar = this.f31442G) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f31473e.isFocused()) {
            Rect bounds = this.f31444H.getBounds();
            Rect bounds2 = this.f31442G.getBounds();
            float fX = this.f31462V0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = X4.a.c(iCenterX, bounds2.left, fX);
            bounds.right = X4.a.c(iCenterX, bounds2.right, fX);
            this.f31444H.draw(canvas);
        }
    }

    private void D0() {
        int visibility = this.f31432B.getVisibility();
        int i10 = (this.f31430A == null || N()) ? 8 : 0;
        if (visibility != i10) {
            getEndIconDelegate().c(i10 == 0);
        }
        t0();
        this.f31432B.setVisibility(i10);
        q0();
    }

    private void E(Canvas canvas) {
        if (this.f31434C) {
            this.f31462V0.l(canvas);
        }
    }

    private void F(boolean z10) {
        ValueAnimator valueAnimator = this.f31466Y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f31466Y0.cancel();
        }
        if (z10 && this.f31465X0) {
            k(0.0f);
        } else {
            this.f31462V0.d0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.c) this.f31440F).m0()) {
            x();
        }
        this.f31460U0 = true;
        J();
        this.f31470b.i(true);
        D0();
    }

    private int G(int i10, boolean z10) {
        int compoundPaddingLeft = i10 + this.f31473e.getCompoundPaddingLeft();
        return (getPrefixText() == null || z10) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    private int H(int i10, boolean z10) {
        int compoundPaddingRight = i10 - this.f31473e.getCompoundPaddingRight();
        return (getPrefixText() == null || !z10) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    private boolean I() {
        return this.f31504v0 != 0;
    }

    private void J() {
        TextView textView = this.f31499t;
        if (textView == null || !this.f31497s) {
            return;
        }
        textView.setText((CharSequence) null);
        o.a(this.f31468a, this.f31507x);
        this.f31499t.setVisibility(4);
    }

    private boolean L() {
        return this.f31443G0.getVisibility() == 0;
    }

    private boolean P() {
        return this.f31463W == 1 && this.f31473e.getMinLines() <= 1;
    }

    private void Q() {
        o();
        Z();
        E0();
        j0();
        j();
        if (this.f31463W != 0) {
            v0();
        }
    }

    private void R() {
        if (A()) {
            RectF rectF = this.f31494q0;
            this.f31462V0.o(rectF, this.f31473e.getWidth(), this.f31473e.getGravity());
            n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f31480j0);
            ((com.google.android.material.textfield.c) this.f31440F).p0(rectF);
        }
    }

    private void S() {
        if (!A() || this.f31460U0) {
            return;
        }
        x();
        R();
    }

    private static void T(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                T((ViewGroup) childAt, z10);
            }
        }
    }

    private void X() {
        TextView textView = this.f31499t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        if (g0()) {
            Q.o0(this.f31473e, this.f31440F);
        }
    }

    private static void a0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zK = Q.K(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zK || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zK);
        checkableImageButton.setPressable(zK);
        checkableImageButton.setLongClickable(z10);
        Q.v0(checkableImageButton, z11 ? 1 : 2);
    }

    private static void b0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        a0(checkableImageButton, onLongClickListener);
    }

    private static void c0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        a0(checkableImageButton, onLongClickListener);
    }

    private boolean e0() {
        return (this.f31443G0.getVisibility() == 0 || ((I() && K()) || this.f31430A != null)) && this.f31471c.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f31470b.getMeasuredWidth() > 0;
    }

    private boolean g0() {
        EditText editText = this.f31473e;
        return (editText == null || this.f31440F == null || editText.getBackground() != null || this.f31463W == 0) ? false : true;
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = this.f31506w0.get(this.f31504v0);
        return eVar != null ? eVar : this.f31506w0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f31443G0.getVisibility() == 0) {
            return this.f31443G0;
        }
        if (I() && K()) {
            return this.f31508x0;
        }
        return null;
    }

    private void h0() {
        if (this.f31499t == null || !this.f31497s || TextUtils.isEmpty(this.f31495r)) {
            return;
        }
        this.f31499t.setText(this.f31495r);
        o.a(this.f31468a, this.f31505w);
        this.f31499t.setVisibility(0);
        this.f31499t.bringToFront();
        announceForAccessibility(this.f31495r);
    }

    private void i() {
        TextView textView = this.f31499t;
        if (textView != null) {
            this.f31468a.addView(textView);
            this.f31499t.setVisibility(0);
        }
    }

    private void i0(boolean z10) {
        if (!z10 || getEndIconDrawable() == null) {
            com.google.android.material.textfield.f.a(this, this.f31508x0, this.f31512z0, this.f31431A0);
            return;
        }
        Drawable drawableMutate = p028c0.a.l(getEndIconDrawable()).mutate();
        p028c0.a.h(drawableMutate, this.f31481k.p());
        this.f31508x0.setImageDrawable(drawableMutate);
    }

    private void j() {
        if (this.f31473e == null || this.f31463W != 1) {
            return;
        }
        if (p151l5.c.h(getContext())) {
            EditText editText = this.f31473e;
            Q.z0(editText, Q.D(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), Q.C(this.f31473e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (p151l5.c.g(getContext())) {
            EditText editText2 = this.f31473e;
            Q.z0(editText2, Q.D(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), Q.C(this.f31473e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    private void j0() {
        if (this.f31463W == 1) {
            if (p151l5.c.h(getContext())) {
                this.f31478i0 = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (p151l5.c.g(getContext())) {
                this.f31478i0 = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    private void k0(Rect rect) {
        p189o5.g gVar = this.f31442G;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.f31482k0, rect.right, i10);
        }
        p189o5.g gVar2 = this.f31444H;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.f31484l0, rect.right, i11);
        }
    }

    private void l() {
        p189o5.g gVar = this.f31440F;
        if (gVar == null) {
            return;
        }
        p189o5.k kVarE = gVar.E();
        p189o5.k kVar = this.f31446I;
        if (kVarE != kVar) {
            this.f31440F.setShapeAppearanceModel(kVar);
            p0();
        }
        if (v()) {
            this.f31440F.f0(this.f31480j0, this.f31486m0);
        }
        int iP = p();
        this.f31488n0 = iP;
        this.f31440F.Z(ColorStateList.valueOf(iP));
        if (this.f31504v0 == 3) {
            this.f31473e.getBackground().invalidateSelf();
        }
        m();
        invalidate();
    }

    private void l0() {
        if (this.f31489o != null) {
            EditText editText = this.f31473e;
            m0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void m() {
        if (this.f31442G == null || this.f31444H == null) {
            return;
        }
        if (w()) {
            this.f31442G.Z(this.f31473e.isFocused() ? ColorStateList.valueOf(this.f31451L0) : ColorStateList.valueOf(this.f31486m0));
            this.f31444H.Z(ColorStateList.valueOf(this.f31486m0));
        }
        invalidate();
    }

    private void n(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f31461V;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private static void n0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void o() {
        int i10 = this.f31463W;
        if (i10 == 0) {
            this.f31440F = null;
            this.f31442G = null;
            this.f31444H = null;
            return;
        }
        if (i10 == 1) {
            this.f31440F = new p189o5.g(this.f31446I);
            this.f31442G = new p189o5.g();
            this.f31444H = new p189o5.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f31463W + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f31434C || (this.f31440F instanceof com.google.android.material.textfield.c)) {
                this.f31440F = new p189o5.g(this.f31446I);
            } else {
                this.f31440F = new com.google.android.material.textfield.c(this.f31446I);
            }
            this.f31442G = null;
            this.f31444H = null;
        }
    }

    private void o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f31489o;
        if (textView != null) {
            d0(textView, this.f31487n ? this.f31491p : this.f31493q);
            if (!this.f31487n && (colorStateList2 = this.f31509y) != null) {
                this.f31489o.setTextColor(colorStateList2);
            }
            if (!this.f31487n || (colorStateList = this.f31511z) == null) {
                return;
            }
            this.f31489o.setTextColor(colorStateList);
        }
    }

    private int p() {
        return this.f31463W == 1 ? p046d5.a.g(p046d5.a.e(this, R$attr.colorSurface, 0), this.f31488n0) : this.f31488n0;
    }

    private void p0() {
        if (this.f31504v0 == 3 && this.f31463W == 2) {
            ((com.google.android.material.textfield.d) this.f31506w0.get(3)).O((AutoCompleteTextView) this.f31473e);
        }
    }

    private Rect q(Rect rect) {
        if (this.f31473e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f31492p0;
        boolean zE = com.google.android.material.internal.o.e(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f31463W;
        if (i10 == 1) {
            rect2.left = G(rect.left, zE);
            rect2.top = rect.top + this.f31478i0;
            rect2.right = H(rect.right, zE);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = G(rect.left, zE);
            rect2.top = getPaddingTop();
            rect2.right = H(rect.right, zE);
            return rect2;
        }
        rect2.left = rect.left + this.f31473e.getPaddingLeft();
        rect2.top = rect.top - u();
        rect2.right = rect.right - this.f31473e.getPaddingRight();
        return rect2;
    }

    private int r(Rect rect, Rect rect2, float f10) {
        return P() ? (int) (rect2.top + f10) : rect.bottom - this.f31473e.getCompoundPaddingBottom();
    }

    private int s(Rect rect, float f10) {
        return P() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f31473e.getCompoundPaddingTop();
    }

    private boolean s0() {
        int iMax;
        if (this.f31473e == null || this.f31473e.getMeasuredHeight() >= (iMax = Math.max(this.f31471c.getMeasuredHeight(), this.f31470b.getMeasuredHeight()))) {
            return false;
        }
        this.f31473e.setMinimumHeight(iMax);
        return true;
    }

    private void setEditText(EditText editText) {
        if (this.f31473e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f31504v0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f31473e = editText;
        int i10 = this.f31475g;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f31477i);
        }
        int i11 = this.f31476h;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f31479j);
        }
        Q();
        setTextInputAccessibilityDelegate(new e(this));
        this.f31462V0.j0(this.f31473e.getTypeface());
        this.f31462V0.b0(this.f31473e.getTextSize());
        this.f31462V0.X(this.f31473e.getLetterSpacing());
        int gravity = this.f31473e.getGravity();
        this.f31462V0.S((gravity & (-113)) | 48);
        this.f31462V0.a0(gravity);
        this.f31473e.addTextChangedListener(new a());
        if (this.f31449J0 == null) {
            this.f31449J0 = this.f31473e.getHintTextColors();
        }
        if (this.f31434C) {
            if (TextUtils.isEmpty(this.f31436D)) {
                CharSequence hint = this.f31473e.getHint();
                this.f31474f = hint;
                setHint(hint);
                this.f31473e.setHint((CharSequence) null);
            }
            this.f31438E = true;
        }
        if (this.f31489o != null) {
            m0(this.f31473e.getText().length());
        }
        r0();
        this.f31481k.f();
        this.f31470b.bringToFront();
        this.f31471c.bringToFront();
        this.f31472d.bringToFront();
        this.f31443G0.bringToFront();
        B();
        C0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f31436D)) {
            return;
        }
        this.f31436D = charSequence;
        this.f31462V0.h0(charSequence);
        if (this.f31460U0) {
            return;
        }
        R();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f31497s == z10) {
            return;
        }
        if (z10) {
            i();
        } else {
            X();
            this.f31499t = null;
        }
        this.f31497s = z10;
    }

    private Rect t(Rect rect) {
        if (this.f31473e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f31492p0;
        float fW = this.f31462V0.w();
        rect2.left = rect.left + this.f31473e.getCompoundPaddingLeft();
        rect2.top = s(rect, fW);
        rect2.right = rect.right - this.f31473e.getCompoundPaddingRight();
        rect2.bottom = r(rect, rect2, fW);
        return rect2;
    }

    private void t0() {
        this.f31472d.setVisibility((this.f31508x0.getVisibility() != 0 || L()) ? 8 : 0);
        this.f31471c.setVisibility(K() || L() || ((this.f31430A == null || N()) ? '\b' : (char) 0) == 0 ? 0 : 8);
    }

    private int u() {
        float fQ;
        if (!this.f31434C) {
            return 0;
        }
        int i10 = this.f31463W;
        if (i10 == 0) {
            fQ = this.f31462V0.q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fQ = this.f31462V0.q() / 2.0f;
        }
        return (int) fQ;
    }

    private void u0() {
        this.f31443G0.setVisibility(getErrorIconDrawable() != null && this.f31481k.z() && this.f31481k.l() ? 0 : 8);
        t0();
        C0();
        if (I()) {
            return;
        }
        q0();
    }

    private boolean v() {
        return this.f31463W == 2 && w();
    }

    private void v0() {
        if (this.f31463W != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f31468a.getLayoutParams();
            int iU = u();
            if (iU != layoutParams.topMargin) {
                layoutParams.topMargin = iU;
                this.f31468a.requestLayout();
            }
        }
    }

    private boolean w() {
        return this.f31480j0 > -1 && this.f31486m0 != 0;
    }

    private void x() {
        if (A()) {
            ((com.google.android.material.textfield.c) this.f31440F).n0();
        }
    }

    private void x0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f31473e;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f31473e;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        boolean zL = this.f31481k.l();
        ColorStateList colorStateList2 = this.f31449J0;
        if (colorStateList2 != null) {
            this.f31462V0.R(colorStateList2);
            this.f31462V0.Z(this.f31449J0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f31449J0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f31459T0) : this.f31459T0;
            this.f31462V0.R(ColorStateList.valueOf(colorForState));
            this.f31462V0.Z(ColorStateList.valueOf(colorForState));
        } else if (zL) {
            this.f31462V0.R(this.f31481k.q());
        } else if (this.f31487n && (textView = this.f31489o) != null) {
            this.f31462V0.R(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f31450K0) != null) {
            this.f31462V0.R(colorStateList);
        }
        if (z13 || !this.f31464W0 || (isEnabled() && z12)) {
            if (z11 || this.f31460U0) {
                y(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f31460U0) {
            F(z10);
        }
    }

    private void y(boolean z10) {
        ValueAnimator valueAnimator = this.f31466Y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f31466Y0.cancel();
        }
        if (z10 && this.f31465X0) {
            k(1.0f);
        } else {
            this.f31462V0.d0(1.0f);
        }
        this.f31460U0 = false;
        if (A()) {
            R();
        }
        z0();
        this.f31470b.i(false);
        D0();
    }

    private void y0() {
        EditText editText;
        if (this.f31499t == null || (editText = this.f31473e) == null) {
            return;
        }
        this.f31499t.setGravity(editText.getGravity());
        this.f31499t.setPadding(this.f31473e.getCompoundPaddingLeft(), this.f31473e.getCompoundPaddingTop(), this.f31473e.getCompoundPaddingRight(), this.f31473e.getCompoundPaddingBottom());
    }

    private C1964d z() {
        C1964d c1964d = new C1964d();
        c1964d.g0(87L);
        c1964d.i0(X4.a.f13141a);
        return c1964d;
    }

    private void z0() {
        EditText editText = this.f31473e;
        A0(editText == null ? 0 : editText.getText().length());
    }

    void E0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f31440F == null || this.f31463W == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f31473e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f31473e) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f31486m0 = this.f31459T0;
        } else if (this.f31481k.l()) {
            if (this.f31454O0 != null) {
                B0(z11, z10);
            } else {
                this.f31486m0 = this.f31481k.p();
            }
        } else if (!this.f31487n || (textView = this.f31489o) == null) {
            if (z11) {
                this.f31486m0 = this.f31453N0;
            } else if (z10) {
                this.f31486m0 = this.f31452M0;
            } else {
                this.f31486m0 = this.f31451L0;
            }
        } else if (this.f31454O0 != null) {
            B0(z11, z10);
        } else {
            this.f31486m0 = textView.getCurrentTextColor();
        }
        u0();
        V();
        W();
        U();
        if (getEndIconDelegate().d()) {
            i0(this.f31481k.l());
        }
        if (this.f31463W == 2) {
            int i10 = this.f31480j0;
            if (z11 && isEnabled()) {
                this.f31480j0 = this.f31484l0;
            } else {
                this.f31480j0 = this.f31482k0;
            }
            if (this.f31480j0 != i10) {
                S();
            }
        }
        if (this.f31463W == 1) {
            if (!isEnabled()) {
                this.f31488n0 = this.f31456Q0;
            } else if (z10 && !z11) {
                this.f31488n0 = this.f31458S0;
            } else if (z11) {
                this.f31488n0 = this.f31457R0;
            } else {
                this.f31488n0 = this.f31455P0;
            }
        }
        l();
    }

    public boolean K() {
        return this.f31472d.getVisibility() == 0 && this.f31508x0.getVisibility() == 0;
    }

    public boolean M() {
        return this.f31481k.A();
    }

    final boolean N() {
        return this.f31460U0;
    }

    public boolean O() {
        return this.f31438E;
    }

    public void U() {
        com.google.android.material.textfield.f.c(this, this.f31508x0, this.f31512z0);
    }

    public void V() {
        com.google.android.material.textfield.f.c(this, this.f31443G0, this.f31445H0);
    }

    public void W() {
        this.f31470b.j();
    }

    public void Y(float f10, float f11, float f12, float f13) {
        boolean zE = com.google.android.material.internal.o.e(this);
        this.f31448J = zE;
        float f14 = zE ? f11 : f10;
        if (!zE) {
            f10 = f11;
        }
        float f15 = zE ? f13 : f12;
        if (!zE) {
            f12 = f13;
        }
        p189o5.g gVar = this.f31440F;
        if (gVar != null && gVar.H() == f14 && this.f31440F.I() == f10 && this.f31440F.s() == f15 && this.f31440F.t() == f12) {
            return;
        }
        this.f31446I = this.f31446I.v().A(f14).E(f10).s(f15).w(f12).m();
        l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f31468a.addView(view, layoutParams2);
        this.f31468a.setLayoutParams(layoutParams);
        v0();
        setEditText((EditText) view);
    }

    void d0(TextView textView, int i10) {
        try {
            androidx.core.widget.i.n(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.i.n(textView, R$style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(androidx.core.content.a.c(getContext(), R$color.design_error));
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f31473e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f31474f != null) {
            boolean z10 = this.f31438E;
            this.f31438E = false;
            CharSequence hint = editText.getHint();
            this.f31473e.setHint(this.f31474f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f31473e.setHint(hint);
                this.f31438E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f31468a.getChildCount());
        for (int i11 = 0; i11 < this.f31468a.getChildCount(); i11++) {
            View childAt = this.f31468a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f31473e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f31469a1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f31469a1 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f31467Z0) {
            return;
        }
        this.f31467Z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.b bVar = this.f31462V0;
        boolean zG0 = bVar != null ? bVar.g0(drawableState) : false;
        if (this.f31473e != null) {
            w0(Q.P(this) && isEnabled());
        }
        r0();
        E0();
        if (zG0) {
            invalidate();
        }
        this.f31467Z0 = false;
    }

    public void g(f fVar) {
        this.f31502u0.add(fVar);
        if (this.f31473e != null) {
            fVar.a(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f31473e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + u() : super.getBaseline();
    }

    p189o5.g getBoxBackground() {
        int i10 = this.f31463W;
        if (i10 == 1 || i10 == 2) {
            return this.f31440F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f31488n0;
    }

    public int getBoxBackgroundMode() {
        return this.f31463W;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f31478i0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.o.e(this) ? this.f31446I.j().a(this.f31494q0) : this.f31446I.l().a(this.f31494q0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.o.e(this) ? this.f31446I.l().a(this.f31494q0) : this.f31446I.j().a(this.f31494q0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.o.e(this) ? this.f31446I.r().a(this.f31494q0) : this.f31446I.t().a(this.f31494q0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.o.e(this) ? this.f31446I.t().a(this.f31494q0) : this.f31446I.r().a(this.f31494q0);
    }

    public int getBoxStrokeColor() {
        return this.f31453N0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f31454O0;
    }

    public int getBoxStrokeWidth() {
        return this.f31482k0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f31484l0;
    }

    public int getCounterMaxLength() {
        return this.f31485m;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f31483l && this.f31487n && (textView = this.f31489o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f31509y;
    }

    public ColorStateList getCounterTextColor() {
        return this.f31509y;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f31449J0;
    }

    public EditText getEditText() {
        return this.f31473e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f31508x0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f31508x0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f31504v0;
    }

    CheckableImageButton getEndIconView() {
        return this.f31508x0;
    }

    public CharSequence getError() {
        if (this.f31481k.z()) {
            return this.f31481k.o();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f31481k.n();
    }

    public int getErrorCurrentTextColors() {
        return this.f31481k.p();
    }

    public Drawable getErrorIconDrawable() {
        return this.f31443G0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f31481k.p();
    }

    public CharSequence getHelperText() {
        if (this.f31481k.A()) {
            return this.f31481k.r();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f31481k.t();
    }

    public CharSequence getHint() {
        if (this.f31434C) {
            return this.f31436D;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f31462V0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f31462V0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f31450K0;
    }

    public int getMaxEms() {
        return this.f31476h;
    }

    public int getMaxWidth() {
        return this.f31479j;
    }

    public int getMinEms() {
        return this.f31475g;
    }

    public int getMinWidth() {
        return this.f31477i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f31508x0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f31508x0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f31497s) {
            return this.f31495r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f31503v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f31501u;
    }

    public CharSequence getPrefixText() {
        return this.f31470b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f31470b.b();
    }

    public TextView getPrefixTextView() {
        return this.f31470b.c();
    }

    public CharSequence getStartIconContentDescription() {
        return this.f31470b.d();
    }

    public Drawable getStartIconDrawable() {
        return this.f31470b.e();
    }

    public CharSequence getSuffixText() {
        return this.f31430A;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f31432B.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f31432B;
    }

    public Typeface getTypeface() {
        return this.f31496r0;
    }

    public void h(g gVar) {
        this.f31510y0.add(gVar);
    }

    void k(float f10) {
        if (this.f31462V0.x() == f10) {
            return;
        }
        if (this.f31466Y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f31466Y0 = valueAnimator;
            valueAnimator.setInterpolator(X4.a.f13142b);
            this.f31466Y0.setDuration(167L);
            this.f31466Y0.addUpdateListener(new d());
        }
        this.f31466Y0.setFloatValues(this.f31462V0.x(), f10);
        this.f31466Y0.start();
    }

    void m0(int i10) {
        boolean z10 = this.f31487n;
        int i11 = this.f31485m;
        if (i11 == -1) {
            this.f31489o.setText(String.valueOf(i10));
            this.f31489o.setContentDescription(null);
            this.f31487n = false;
        } else {
            this.f31487n = i10 > i11;
            n0(getContext(), this.f31489o, i10, this.f31485m, this.f31487n);
            if (z10 != this.f31487n) {
                o0();
            }
            this.f31489o.setText(p132k0.a.c().j(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i10), Integer.valueOf(this.f31485m))));
        }
        if (this.f31473e == null || z10 == this.f31487n) {
            return;
        }
        w0(false);
        E0();
        r0();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f31462V0.H(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f31473e;
        if (editText != null) {
            Rect rect = this.f31490o0;
            com.google.android.material.internal.c.a(this, editText, rect);
            k0(rect);
            if (this.f31434C) {
                this.f31462V0.b0(this.f31473e.getTextSize());
                int gravity = this.f31473e.getGravity();
                this.f31462V0.S((gravity & (-113)) | 48);
                this.f31462V0.a0(gravity);
                this.f31462V0.O(q(rect));
                this.f31462V0.W(t(rect));
                this.f31462V0.K();
                if (!A() || this.f31460U0) {
                    return;
                }
                R();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        boolean zS0 = s0();
        boolean zQ0 = q0();
        if (zS0 || zQ0) {
            this.f31473e.post(new c());
        }
        y0();
        C0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.f31518c);
        if (hVar.f31519d) {
            this.f31508x0.post(new b());
        }
        setHint(hVar.f31520e);
        setHelperText(hVar.f31521f);
        setPlaceholderText(hVar.f31522g);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = false;
        boolean z11 = i10 == 1;
        boolean z12 = this.f31448J;
        if (z11 != z12) {
            if (z11 && !z12) {
                z10 = true;
            }
            float fA = this.f31446I.r().a(this.f31494q0);
            float fA2 = this.f31446I.t().a(this.f31494q0);
            float fA3 = this.f31446I.j().a(this.f31494q0);
            float fA4 = this.f31446I.l().a(this.f31494q0);
            float f10 = z10 ? fA : fA2;
            if (z10) {
                fA = fA2;
            }
            float f11 = z10 ? fA3 : fA4;
            if (z10) {
                fA3 = fA4;
            }
            Y(f10, fA, f11, fA3);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f31481k.l()) {
            hVar.f31518c = getError();
        }
        hVar.f31519d = I() && this.f31508x0.isChecked();
        hVar.f31520e = getHint();
        hVar.f31521f = getHelperText();
        hVar.f31522g = getPlaceholderText();
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean q0() {
        boolean z10;
        if (this.f31473e == null) {
            return false;
        }
        boolean z11 = true;
        if (f0()) {
            int measuredWidth = this.f31470b.getMeasuredWidth() - this.f31473e.getPaddingLeft();
            if (this.f31498s0 == null || this.f31500t0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f31498s0 = colorDrawable;
                this.f31500t0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.f31473e);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.f31498s0;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f31473e, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f31498s0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.f31473e);
            androidx.core.widget.i.i(this.f31473e, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.f31498s0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (e0()) {
            int measuredWidth2 = this.f31432B.getMeasuredWidth() - this.f31473e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + C4526v.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.f31473e);
            Drawable drawable3 = this.f31433B0;
            if (drawable3 != null && this.f31435C0 != measuredWidth2) {
                this.f31435C0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f31473e, drawableArrA3[0], drawableArrA3[1], this.f31433B0, drawableArrA3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f31433B0 = colorDrawable2;
                this.f31435C0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrA3[2];
            Drawable drawable5 = this.f31433B0;
            if (drawable4 != drawable5) {
                this.f31437D0 = drawable4;
                androidx.core.widget.i.i(this.f31473e, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                return true;
            }
        } else if (this.f31433B0 != null) {
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.f31473e);
            if (drawableArrA4[2] == this.f31433B0) {
                androidx.core.widget.i.i(this.f31473e, drawableArrA4[0], drawableArrA4[1], this.f31437D0, drawableArrA4[3]);
            } else {
                z11 = z10;
            }
            this.f31433B0 = null;
            return z11;
        }
        return z10;
    }

    void r0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f31473e;
        if (editText == null || this.f31463W != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (G.a(background)) {
            background = background.mutate();
        }
        if (this.f31481k.l()) {
            background.setColorFilter(C2257k.e(this.f31481k.p(), PorterDuff.Mode.SRC_IN));
        } else if (this.f31487n && (textView = this.f31489o) != null) {
            background.setColorFilter(C2257k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            p028c0.a.a(background);
            this.f31473e.refreshDrawableState();
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f31488n0 != i10) {
            this.f31488n0 = i10;
            this.f31455P0 = i10;
            this.f31457R0 = i10;
            this.f31458S0 = i10;
            l();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.a.c(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f31455P0 = defaultColor;
        this.f31488n0 = defaultColor;
        this.f31456Q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f31457R0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f31458S0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        l();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f31463W) {
            return;
        }
        this.f31463W = i10;
        if (this.f31473e != null) {
            Q();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f31478i0 = i10;
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f31453N0 != i10) {
            this.f31453N0 = i10;
            E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f31451L0 = colorStateList.getDefaultColor();
            this.f31459T0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f31452M0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f31453N0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f31453N0 != colorStateList.getDefaultColor()) {
            this.f31453N0 = colorStateList.getDefaultColor();
        }
        E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f31454O0 != colorStateList) {
            this.f31454O0 = colorStateList;
            E0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f31482k0 = i10;
        E0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f31484l0 = i10;
        E0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f31483l != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f31489o = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.f31496r0;
                if (typeface != null) {
                    this.f31489o.setTypeface(typeface);
                }
                this.f31489o.setMaxLines(1);
                this.f31481k.e(this.f31489o, 2);
                C4526v.d((ViewGroup.MarginLayoutParams) this.f31489o.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                o0();
                l0();
            } else {
                this.f31481k.B(this.f31489o, 2);
                this.f31489o = null;
            }
            this.f31483l = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f31485m != i10) {
            if (i10 > 0) {
                this.f31485m = i10;
            } else {
                this.f31485m = -1;
            }
            if (this.f31483l) {
                l0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f31491p != i10) {
            this.f31491p = i10;
            o0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f31511z != colorStateList) {
            this.f31511z = colorStateList;
            o0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f31493q != i10) {
            this.f31493q = i10;
            o0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f31509y != colorStateList) {
            this.f31509y = colorStateList;
            o0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f31449J0 = colorStateList;
        this.f31450K0 = colorStateList;
        if (this.f31473e != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        T(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f31508x0.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f31508x0.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        setEndIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setEndIconDrawable(int i10) {
        setEndIconDrawable(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    public void setEndIconMode(int i10) {
        int i11 = this.f31504v0;
        if (i11 == i10) {
            return;
        }
        this.f31504v0 = i10;
        C(i11);
        setEndIconVisible(i10 != 0);
        if (getEndIconDelegate().b(this.f31463W)) {
            getEndIconDelegate().a();
            com.google.android.material.textfield.f.a(this, this.f31508x0, this.f31512z0, this.f31431A0);
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f31463W + " is not supported by the end icon mode " + i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        b0(this.f31508x0, onClickListener, this.f31439E0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f31439E0 = onLongClickListener;
        c0(this.f31508x0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f31512z0 != colorStateList) {
            this.f31512z0 = colorStateList;
            com.google.android.material.textfield.f.a(this, this.f31508x0, colorStateList, this.f31431A0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f31431A0 != mode) {
            this.f31431A0 = mode;
            com.google.android.material.textfield.f.a(this, this.f31508x0, this.f31512z0, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        if (K() != z10) {
            this.f31508x0.setVisibility(z10 ? 0 : 8);
            t0();
            C0();
            q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f31481k.z()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f31481k.v();
        } else {
            this.f31481k.O(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f31481k.D(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f31481k.E(z10);
    }

    public void setErrorIconDrawable(int i10) {
        setErrorIconDrawable(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
        V();
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        b0(this.f31443G0, onClickListener, this.f31441F0);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f31441F0 = onLongClickListener;
        c0(this.f31443G0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.f31445H0 != colorStateList) {
            this.f31445H0 = colorStateList;
            com.google.android.material.textfield.f.a(this, this.f31443G0, colorStateList, this.f31447I0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.f31447I0 != mode) {
            this.f31447I0 = mode;
            com.google.android.material.textfield.f.a(this, this.f31443G0, this.f31445H0, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        this.f31481k.F(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f31481k.G(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f31464W0 != z10) {
            this.f31464W0 = z10;
            w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (M()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!M()) {
                setHelperTextEnabled(true);
            }
            this.f31481k.P(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f31481k.J(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f31481k.I(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f31481k.H(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f31434C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f31465X0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f31434C) {
            this.f31434C = z10;
            if (z10) {
                CharSequence hint = this.f31473e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f31436D)) {
                        setHint(hint);
                    }
                    this.f31473e.setHint((CharSequence) null);
                }
                this.f31438E = true;
            } else {
                this.f31438E = false;
                if (!TextUtils.isEmpty(this.f31436D) && TextUtils.isEmpty(this.f31473e.getHint())) {
                    this.f31473e.setHint(this.f31436D);
                }
                setHintInternal(null);
            }
            if (this.f31473e != null) {
                v0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f31462V0.P(i10);
        this.f31450K0 = this.f31462V0.p();
        if (this.f31473e != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f31450K0 != colorStateList) {
            if (this.f31449J0 == null) {
                this.f31462V0.R(colorStateList);
            }
            this.f31450K0 = colorStateList;
            if (this.f31473e != null) {
                w0(false);
            }
        }
    }

    public void setMaxEms(int i10) {
        this.f31476h = i10;
        EditText editText = this.f31473e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f31479j = i10;
        EditText editText = this.f31473e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f31475g = i10;
        EditText editText = this.f31473e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f31477i = i10;
        EditText editText = this.f31473e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        setPasswordVisibilityToggleContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        setPasswordVisibilityToggleDrawable(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        if (z10 && this.f31504v0 != 1) {
            setEndIconMode(1);
        } else {
            if (z10) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f31512z0 = colorStateList;
        com.google.android.material.textfield.f.a(this, this.f31508x0, colorStateList, this.f31431A0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f31431A0 = mode;
        com.google.android.material.textfield.f.a(this, this.f31508x0, this.f31512z0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f31499t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f31499t = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            Q.v0(this.f31499t, 2);
            C1964d c1964dZ = z();
            this.f31505w = c1964dZ;
            c1964dZ.l0(67L);
            this.f31507x = z();
            setPlaceholderTextAppearance(this.f31503v);
            setPlaceholderTextColor(this.f31501u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f31497s) {
                setPlaceholderTextEnabled(true);
            }
            this.f31495r = charSequence;
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f31503v = i10;
        TextView textView = this.f31499t;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f31501u != colorStateList) {
            this.f31501u = colorStateList;
            TextView textView = this.f31499t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f31470b.k(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f31470b.l(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f31470b.m(colorStateList);
    }

    public void setStartIconCheckable(boolean z10) {
        this.f31470b.n(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f31470b.q(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f31470b.r(onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f31470b.s(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f31470b.t(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f31470b.u(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f31430A = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f31432B.setText(charSequence);
        D0();
    }

    public void setSuffixTextAppearance(int i10) {
        androidx.core.widget.i.n(this.f31432B, i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f31432B.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f31473e;
        if (editText != null) {
            Q.k0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f31496r0) {
            this.f31496r0 = typeface;
            this.f31462V0.j0(typeface);
            this.f31481k.L(typeface);
            TextView textView = this.f31489o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void w0(boolean z10) {
        x0(z10, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v41 */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        ?? r10;
        int i12 = f31429b1;
        super(p215q5.a.c(context, attributeSet, i10, i12), attributeSet, i10);
        this.f31475g = -1;
        this.f31476h = -1;
        this.f31477i = -1;
        this.f31479j = -1;
        this.f31481k = new com.google.android.material.textfield.g(this);
        this.f31490o0 = new Rect();
        this.f31492p0 = new Rect();
        this.f31494q0 = new RectF();
        this.f31502u0 = new LinkedHashSet<>();
        this.f31504v0 = 0;
        SparseArray<com.google.android.material.textfield.e> sparseArray = new SparseArray<>();
        this.f31506w0 = sparseArray;
        this.f31510y0 = new LinkedHashSet<>();
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.f31462V0 = bVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f31468a = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f31472d = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f31471c = linearLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f31432B = appCompatTextView;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        appCompatTextView.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R$layout.design_text_input_end_icon, (ViewGroup) linearLayout, false);
        this.f31443G0 = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R$layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f31508x0 = checkableImageButton2;
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = X4.a.f13141a;
        bVar.i0(timeInterpolator);
        bVar.f0(timeInterpolator);
        bVar.S(8388659);
        Y yI = m.i(context2, attributeSet, R$styleable.TextInputLayout, i10, i12, R$styleable.TextInputLayout_counterTextAppearance, R$styleable.TextInputLayout_counterOverflowTextAppearance, R$styleable.TextInputLayout_errorTextAppearance, R$styleable.TextInputLayout_helperTextTextAppearance, R$styleable.TextInputLayout_hintTextAppearance);
        k kVar = new k(this, yI);
        this.f31470b = kVar;
        this.f31434C = yI.a(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(yI.p(R$styleable.TextInputLayout_android_hint));
        this.f31465X0 = yI.a(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f31464W0 = yI.a(R$styleable.TextInputLayout_expandedHintEnabled, true);
        if (yI.s(R$styleable.TextInputLayout_android_minEms)) {
            i11 = -1;
            setMinEms(yI.k(R$styleable.TextInputLayout_android_minEms, -1));
        } else {
            i11 = -1;
            if (yI.s(R$styleable.TextInputLayout_android_minWidth)) {
                setMinWidth(yI.f(R$styleable.TextInputLayout_android_minWidth, -1));
            }
        }
        if (yI.s(R$styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(yI.k(R$styleable.TextInputLayout_android_maxEms, i11));
        } else if (yI.s(R$styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(yI.f(R$styleable.TextInputLayout_android_maxWidth, i11));
        }
        this.f31446I = p189o5.k.e(context2, attributeSet, i10, i12).m();
        this.f31461V = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.f31478i0 = yI.e(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f31482k0 = yI.f(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.f31484l0 = yI.f(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.f31480j0 = this.f31482k0;
        float fD = yI.d(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fD2 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fD3 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fD4 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        o5.k.b bVarV = this.f31446I.v();
        if (fD >= 0.0f) {
            bVarV.A(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.E(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.f31446I = bVarV.m();
        ColorStateList colorStateListB = p151l5.c.b(context2, yI, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f31455P0 = defaultColor;
            this.f31488n0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f31456Q0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f31457R0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f31458S0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f31457R0 = this.f31455P0;
                ColorStateList colorStateListA = p053e.a.a(context2, R$color.mtrl_filled_background_color);
                this.f31456Q0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.f31458S0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f31488n0 = 0;
            this.f31455P0 = 0;
            this.f31456Q0 = 0;
            this.f31457R0 = 0;
            this.f31458S0 = 0;
        }
        if (yI.s(R$styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListC = yI.c(R$styleable.TextInputLayout_android_textColorHint);
            this.f31450K0 = colorStateListC;
            this.f31449J0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = p151l5.c.b(context2, yI, R$styleable.TextInputLayout_boxStrokeColor);
        this.f31453N0 = yI.b(R$styleable.TextInputLayout_boxStrokeColor, 0);
        this.f31451L0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.f31459T0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_disabled_color);
        this.f31452M0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (yI.s(R$styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(p151l5.c.b(context2, yI, R$styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (yI.n(R$styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            r10 = 0;
            setHintTextAppearance(yI.n(R$styleable.TextInputLayout_hintTextAppearance, 0));
        } else {
            r10 = 0;
        }
        int iN = yI.n(R$styleable.TextInputLayout_errorTextAppearance, r10);
        CharSequence charSequenceP = yI.p(R$styleable.TextInputLayout_errorContentDescription);
        boolean zA = yI.a(R$styleable.TextInputLayout_errorEnabled, r10);
        checkableImageButton.setId(R$id.text_input_error_icon);
        if (p151l5.c.g(context2)) {
            C4526v.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), r10);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconTint)) {
            this.f31445H0 = p151l5.c.b(context2, yI, R$styleable.TextInputLayout_errorIconTint);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconTintMode)) {
            this.f31447I0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconDrawable)) {
            setErrorIconDrawable(yI.g(R$styleable.TextInputLayout_errorIconDrawable));
        }
        checkableImageButton.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        Q.v0(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iN2 = yI.n(R$styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean zA2 = yI.a(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceP2 = yI.p(R$styleable.TextInputLayout_helperText);
        int iN3 = yI.n(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceP3 = yI.p(R$styleable.TextInputLayout_placeholderText);
        int iN4 = yI.n(R$styleable.TextInputLayout_suffixTextAppearance, 0);
        CharSequence charSequenceP4 = yI.p(R$styleable.TextInputLayout_suffixText);
        boolean zA3 = yI.a(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(yI.k(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.f31493q = yI.n(R$styleable.TextInputLayout_counterTextAppearance, 0);
        this.f31491p = yI.n(R$styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(yI.k(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        if (p151l5.c.g(context2)) {
            C4526v.d((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        int iN5 = yI.n(R$styleable.TextInputLayout_endIconDrawable, 0);
        sparseArray.append(-1, new com.google.android.material.textfield.b(this, iN5));
        sparseArray.append(0, new i(this));
        sparseArray.append(1, new j(this, iN5 == 0 ? yI.n(R$styleable.TextInputLayout_passwordToggleDrawable, 0) : iN5));
        sparseArray.append(2, new com.google.android.material.textfield.a(this, iN5));
        sparseArray.append(3, new com.google.android.material.textfield.d(this, iN5));
        if (!yI.s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (yI.s(R$styleable.TextInputLayout_endIconTint)) {
                this.f31512z0 = p151l5.c.b(context2, yI, R$styleable.TextInputLayout_endIconTint);
            }
            if (yI.s(R$styleable.TextInputLayout_endIconTintMode)) {
                this.f31431A0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (yI.s(R$styleable.TextInputLayout_endIconMode)) {
            setEndIconMode(yI.k(R$styleable.TextInputLayout_endIconMode, 0));
            if (yI.s(R$styleable.TextInputLayout_endIconContentDescription)) {
                setEndIconContentDescription(yI.p(R$styleable.TextInputLayout_endIconContentDescription));
            }
            setEndIconCheckable(yI.a(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (yI.s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (yI.s(R$styleable.TextInputLayout_passwordToggleTint)) {
                this.f31512z0 = p151l5.c.b(context2, yI, R$styleable.TextInputLayout_passwordToggleTint);
            }
            if (yI.s(R$styleable.TextInputLayout_passwordToggleTintMode)) {
                this.f31431A0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            setEndIconMode(yI.a(R$styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            setEndIconContentDescription(yI.p(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        appCompatTextView.setId(R$id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        Q.m0(appCompatTextView, 1);
        setErrorContentDescription(charSequenceP);
        setCounterOverflowTextAppearance(this.f31491p);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.f31493q);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        setSuffixTextAppearance(iN4);
        if (yI.s(R$styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(yI.c(R$styleable.TextInputLayout_errorTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(yI.c(R$styleable.TextInputLayout_helperTextTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(yI.c(R$styleable.TextInputLayout_hintTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(yI.c(R$styleable.TextInputLayout_counterTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(yI.c(R$styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(yI.c(R$styleable.TextInputLayout_placeholderTextColor));
        }
        if (yI.s(R$styleable.TextInputLayout_suffixTextColor)) {
            setSuffixTextColor(yI.c(R$styleable.TextInputLayout_suffixTextColor));
        }
        setEnabled(yI.a(R$styleable.TextInputLayout_android_enabled, true));
        yI.w();
        Q.v0(this, 2);
        Q.x0(this, 1);
        frameLayout2.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        linearLayout.addView(checkableImageButton);
        linearLayout.addView(frameLayout2);
        frameLayout.addView(kVar);
        frameLayout.addView(linearLayout);
        addView(frameLayout);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
        setSuffixText(charSequenceP4);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f31508x0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f31508x0.setImageDrawable(drawable);
        if (drawable != null) {
            com.google.android.material.textfield.f.a(this, this.f31508x0, this.f31512z0, this.f31431A0);
            U();
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f31470b.o(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f31470b.p(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f31443G0.setImageDrawable(drawable);
        u0();
        com.google.android.material.textfield.f.a(this, this.f31443G0, this.f31445H0, this.f31447I0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f31508x0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f31508x0.setImageDrawable(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.w0(!textInputLayout.f31469a1);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f31483l) {
                textInputLayout2.m0(editable.length());
            }
            if (TextInputLayout.this.f31497s) {
                TextInputLayout.this.A0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
