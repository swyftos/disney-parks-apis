package com.google.android.material.textfield;

import X1.o;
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
import androidx.appcompat.widget.G;
import androidx.appcompat.widget.Y;
import androidx.appcompat.widget.p;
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
import n0.Q;
import n0.v;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class TextInputLayout extends LinearLayout {
    private static final int b1 = R$style.Widget_Design_TextInputLayout;
    private CharSequence A;
    private PorterDuff.Mode A0;
    private final TextView B;
    private Drawable B0;
    private boolean C;
    private int C0;
    private CharSequence D;
    private Drawable D0;
    private boolean E;
    private View.OnLongClickListener E0;
    private p043p5.g F;
    private View.OnLongClickListener F0;
    private p043p5.g G;
    private final CheckableImageButton G0;
    private p043p5.g H;
    private ColorStateList H0;
    private p043p5.k I;
    private PorterDuff.Mode I0;
    private boolean J;
    private ColorStateList J0;
    private ColorStateList K0;
    private int L0;
    private int M0;
    private int N0;
    private ColorStateList O0;
    private int P0;
    private int Q0;
    private int R0;
    private int S0;
    private int T0;
    private boolean U0;
    private final int V;
    final com.google.android.material.internal.b V0;
    private int W;
    private boolean W0;
    private boolean X0;
    private ValueAnimator Y0;
    private boolean Z0;
    private final FrameLayout a;
    private boolean a1;
    private final k b;
    private final LinearLayout c;
    private final FrameLayout d;
    EditText e;
    private CharSequence f;
    private int g;
    private int h;
    private int i;
    private int i0;
    private int j;
    private int j0;
    private final com.google.android.material.textfield.g k;
    private int k0;
    boolean l;
    private int l0;
    private int m;
    private int m0;
    private boolean n;
    private int n0;
    private TextView o;
    private final Rect o0;
    private int p;
    private final Rect p0;
    private int q;
    private final RectF q0;
    private CharSequence r;
    private Typeface r0;
    private boolean s;
    private Drawable s0;
    private TextView t;
    private int t0;
    private ColorStateList u;
    private final LinkedHashSet<f> u0;
    private int v;
    private int v0;
    private X1.d w;
    private final SparseArray<com.google.android.material.textfield.e> w0;
    private X1.d x;
    private final CheckableImageButton x0;
    private ColorStateList y;
    private final LinkedHashSet<g> y0;
    private ColorStateList z;
    private ColorStateList z0;

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.x0.performClick();
            TextInputLayout.this.x0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.e.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.V0.d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends n0.a {
        private final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        public void g(View view, o0.h hVar) {
            super.g(view, hVar);
            EditText editText = this.d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.d.getHint();
            CharSequence error = this.d.getError();
            CharSequence placeholderText = this.d.getPlaceholderText();
            int counterMaxLength = this.d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zN = this.d.N();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.d.b.v(hVar);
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
            if (z) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                hVar.k0(error);
            }
            View viewS = this.d.k.s();
            if (viewS != null) {
                hVar.p0(viewS);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    static class h extends t0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();
        CharSequence c;
        boolean d;
        CharSequence e;
        CharSequence f;
        CharSequence g;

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
            public h[] newArray(int i) {
                return new h[i];
            }
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.c) + " hint=" + ((Object) this.e) + " helperText=" + ((Object) this.f) + " placeholderText=" + ((Object) this.g) + "}";
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.c, parcel, i);
            parcel.writeInt(this.d ? 1 : 0);
            TextUtils.writeToParcel(this.e, parcel, i);
            TextUtils.writeToParcel(this.f, parcel, i);
            TextUtils.writeToParcel(this.g, parcel, i);
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.c = (CharSequence) creator.createFromParcel(parcel);
            this.d = parcel.readInt() == 1;
            this.e = (CharSequence) creator.createFromParcel(parcel);
            this.f = (CharSequence) creator.createFromParcel(parcel);
            this.g = (CharSequence) creator.createFromParcel(parcel);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    private boolean A() {
        return this.C && !TextUtils.isEmpty(this.D) && (this.F instanceof com.google.android.material.textfield.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(int i) {
        if (i != 0 || this.U0) {
            J();
        } else {
            h0();
        }
    }

    private void B() {
        Iterator<f> it = this.u0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void B0(boolean z, boolean z2) {
        int defaultColor = this.O0.getDefaultColor();
        int colorForState = this.O0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.O0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.m0 = colorForState2;
        } else if (z2) {
            this.m0 = colorForState;
        } else {
            this.m0 = defaultColor;
        }
    }

    private void C(int i) {
        Iterator<g> it = this.y0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i);
        }
    }

    private void C0() {
        if (this.e == null) {
            return;
        }
        Q.z0(this.B, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.e.getPaddingTop(), (K() || L()) ? 0 : Q.C(this.e), this.e.getPaddingBottom());
    }

    private void D(Canvas canvas) {
        p043p5.g gVar;
        if (this.H == null || (gVar = this.G) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.e.isFocused()) {
            Rect bounds = this.H.getBounds();
            Rect bounds2 = this.G.getBounds();
            float fX = this.V0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = Y4.a.c(iCenterX, bounds2.left, fX);
            bounds.right = Y4.a.c(iCenterX, bounds2.right, fX);
            this.H.draw(canvas);
        }
    }

    private void D0() {
        int visibility = this.B.getVisibility();
        int i = (this.A == null || N()) ? 8 : 0;
        if (visibility != i) {
            getEndIconDelegate().c(i == 0);
        }
        t0();
        this.B.setVisibility(i);
        q0();
    }

    private void E(Canvas canvas) {
        if (this.C) {
            this.V0.l(canvas);
        }
    }

    private void F(boolean z) {
        ValueAnimator valueAnimator = this.Y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.Y0.cancel();
        }
        if (z && this.X0) {
            k(0.0f);
        } else {
            this.V0.d0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.c) this.F).m0()) {
            x();
        }
        this.U0 = true;
        J();
        this.b.i(true);
        D0();
    }

    private int G(int i, boolean z) {
        int compoundPaddingLeft = i + this.e.getCompoundPaddingLeft();
        return (getPrefixText() == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    private int H(int i, boolean z) {
        int compoundPaddingRight = i - this.e.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    private boolean I() {
        return this.v0 != 0;
    }

    private void J() {
        TextView textView = this.t;
        if (textView == null || !this.s) {
            return;
        }
        textView.setText((CharSequence) null);
        o.a(this.a, this.x);
        this.t.setVisibility(4);
    }

    private boolean L() {
        return this.G0.getVisibility() == 0;
    }

    private boolean P() {
        return this.W == 1 && this.e.getMinLines() <= 1;
    }

    private void Q() {
        o();
        Z();
        E0();
        j0();
        j();
        if (this.W != 0) {
            v0();
        }
    }

    private void R() {
        if (A()) {
            RectF rectF = this.q0;
            this.V0.o(rectF, this.e.getWidth(), this.e.getGravity());
            n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.j0);
            ((com.google.android.material.textfield.c) this.F).p0(rectF);
        }
    }

    private void S() {
        if (!A() || this.U0) {
            return;
        }
        x();
        R();
    }

    private static void T(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                T((ViewGroup) childAt, z);
            }
        }
    }

    private void X() {
        TextView textView = this.t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        if (g0()) {
            Q.o0(this.e, this.F);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zK = Q.K(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zK || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zK);
        checkableImageButton.setPressable(zK);
        checkableImageButton.setLongClickable(z);
        Q.v0(checkableImageButton, z2 ? 1 : 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void b0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        a0(checkableImageButton, onLongClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void c0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        a0(checkableImageButton, onLongClickListener);
    }

    private boolean e0() {
        return (this.G0.getVisibility() == 0 || ((I() && K()) || this.A != null)) && this.c.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.b.getMeasuredWidth() > 0;
    }

    private boolean g0() {
        EditText editText = this.e;
        return (editText == null || this.F == null || editText.getBackground() != null || this.W == 0) ? false : true;
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = this.w0.get(this.v0);
        return eVar != null ? eVar : this.w0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.G0.getVisibility() == 0) {
            return this.G0;
        }
        if (I() && K()) {
            return this.x0;
        }
        return null;
    }

    private void h0() {
        if (this.t == null || !this.s || TextUtils.isEmpty(this.r)) {
            return;
        }
        this.t.setText(this.r);
        o.a(this.a, this.w);
        this.t.setVisibility(0);
        this.t.bringToFront();
        announceForAccessibility(this.r);
    }

    private void i() {
        TextView textView = this.t;
        if (textView != null) {
            this.a.addView(textView);
            this.t.setVisibility(0);
        }
    }

    private void i0(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            com.google.android.material.textfield.f.a(this, this.x0, this.z0, this.A0);
            return;
        }
        Drawable drawableMutate = d0.a.l(getEndIconDrawable()).mutate();
        d0.a.h(drawableMutate, this.k.p());
        this.x0.setImageDrawable(drawableMutate);
    }

    private void j() {
        if (this.e == null || this.W != 1) {
            return;
        }
        if (p034m5.c.h(getContext())) {
            EditText editText = this.e;
            Q.z0(editText, Q.D(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), Q.C(this.e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (p034m5.c.g(getContext())) {
            EditText editText2 = this.e;
            Q.z0(editText2, Q.D(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), Q.C(this.e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    private void j0() {
        if (this.W == 1) {
            if (p034m5.c.h(getContext())) {
                this.i0 = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (p034m5.c.g(getContext())) {
                this.i0 = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    private void k0(Rect rect) {
        p043p5.g gVar = this.G;
        if (gVar != null) {
            int i = rect.bottom;
            gVar.setBounds(rect.left, i - this.k0, rect.right, i);
        }
        p043p5.g gVar2 = this.H;
        if (gVar2 != null) {
            int i2 = rect.bottom;
            gVar2.setBounds(rect.left, i2 - this.l0, rect.right, i2);
        }
    }

    private void l() {
        p043p5.g gVar = this.F;
        if (gVar == null) {
            return;
        }
        p043p5.k kVarE = gVar.E();
        p043p5.k kVar = this.I;
        if (kVarE != kVar) {
            this.F.setShapeAppearanceModel(kVar);
            p0();
        }
        if (v()) {
            this.F.f0(this.j0, this.m0);
        }
        int iP = p();
        this.n0 = iP;
        this.F.Z(ColorStateList.valueOf(iP));
        if (this.v0 == 3) {
            this.e.getBackground().invalidateSelf();
        }
        m();
        invalidate();
    }

    private void l0() {
        if (this.o != null) {
            EditText editText = this.e;
            m0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void m() {
        if (this.G == null || this.H == null) {
            return;
        }
        if (w()) {
            this.G.Z(this.e.isFocused() ? ColorStateList.valueOf(this.L0) : ColorStateList.valueOf(this.m0));
            this.H.Z(ColorStateList.valueOf(this.m0));
        }
        invalidate();
    }

    private void n(RectF rectF) {
        float f2 = rectF.left;
        int i = this.V;
        rectF.left = f2 - i;
        rectF.right += i;
    }

    private static void n0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void o() {
        int i = this.W;
        if (i == 0) {
            this.F = null;
            this.G = null;
            this.H = null;
            return;
        }
        if (i == 1) {
            this.F = new p043p5.g(this.I);
            this.G = new p043p5.g();
            this.H = new p043p5.g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.W + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.C || (this.F instanceof com.google.android.material.textfield.c)) {
                this.F = new p043p5.g(this.I);
            } else {
                this.F = new com.google.android.material.textfield.c(this.I);
            }
            this.G = null;
            this.H = null;
        }
    }

    private void o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.o;
        if (textView != null) {
            d0(textView, this.n ? this.p : this.q);
            if (!this.n && (colorStateList2 = this.y) != null) {
                this.o.setTextColor(colorStateList2);
            }
            if (!this.n || (colorStateList = this.z) == null) {
                return;
            }
            this.o.setTextColor(colorStateList);
        }
    }

    private int p() {
        return this.W == 1 ? p010e5.a.g(p010e5.a.e(this, R$attr.colorSurface, 0), this.n0) : this.n0;
    }

    private void p0() {
        if (this.v0 == 3 && this.W == 2) {
            ((com.google.android.material.textfield.d) this.w0.get(3)).O((AutoCompleteTextView) this.e);
        }
    }

    private Rect q(Rect rect) {
        if (this.e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.p0;
        boolean zE = com.google.android.material.internal.o.e(this);
        rect2.bottom = rect.bottom;
        int i = this.W;
        if (i == 1) {
            rect2.left = G(rect.left, zE);
            rect2.top = rect.top + this.i0;
            rect2.right = H(rect.right, zE);
            return rect2;
        }
        if (i != 2) {
            rect2.left = G(rect.left, zE);
            rect2.top = getPaddingTop();
            rect2.right = H(rect.right, zE);
            return rect2;
        }
        rect2.left = rect.left + this.e.getPaddingLeft();
        rect2.top = rect.top - u();
        rect2.right = rect.right - this.e.getPaddingRight();
        return rect2;
    }

    private int r(Rect rect, Rect rect2, float f2) {
        return P() ? (int) (rect2.top + f2) : rect.bottom - this.e.getCompoundPaddingBottom();
    }

    private int s(Rect rect, float f2) {
        return P() ? (int) (rect.centerY() - (f2 / 2.0f)) : rect.top + this.e.getCompoundPaddingTop();
    }

    private boolean s0() {
        int iMax;
        if (this.e == null || this.e.getMeasuredHeight() >= (iMax = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            return false;
        }
        this.e.setMinimumHeight(iMax);
        return true;
    }

    private void setEditText(EditText editText) {
        if (this.e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.v0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.e = editText;
        int i = this.g;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.i);
        }
        int i2 = this.h;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.j);
        }
        Q();
        setTextInputAccessibilityDelegate(new e(this));
        this.V0.j0(this.e.getTypeface());
        this.V0.b0(this.e.getTextSize());
        this.V0.X(this.e.getLetterSpacing());
        int gravity = this.e.getGravity();
        this.V0.S((gravity & (-113)) | 48);
        this.V0.a0(gravity);
        this.e.addTextChangedListener(new a());
        if (this.J0 == null) {
            this.J0 = this.e.getHintTextColors();
        }
        if (this.C) {
            if (TextUtils.isEmpty(this.D)) {
                CharSequence hint = this.e.getHint();
                this.f = hint;
                setHint(hint);
                this.e.setHint((CharSequence) null);
            }
            this.E = true;
        }
        if (this.o != null) {
            m0(this.e.getText().length());
        }
        r0();
        this.k.f();
        this.b.bringToFront();
        this.c.bringToFront();
        this.d.bringToFront();
        this.G0.bringToFront();
        B();
        C0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.D)) {
            return;
        }
        this.D = charSequence;
        this.V0.h0(charSequence);
        if (this.U0) {
            return;
        }
        R();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.s == z) {
            return;
        }
        if (z) {
            i();
        } else {
            X();
            this.t = null;
        }
        this.s = z;
    }

    private Rect t(Rect rect) {
        if (this.e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.p0;
        float fW = this.V0.w();
        rect2.left = rect.left + this.e.getCompoundPaddingLeft();
        rect2.top = s(rect, fW);
        rect2.right = rect.right - this.e.getCompoundPaddingRight();
        rect2.bottom = r(rect, rect2, fW);
        return rect2;
    }

    private void t0() {
        this.d.setVisibility((this.x0.getVisibility() != 0 || L()) ? 8 : 0);
        this.c.setVisibility(K() || L() || ((this.A == null || N()) ? '\b' : (char) 0) == 0 ? 0 : 8);
    }

    private int u() {
        float fQ;
        if (!this.C) {
            return 0;
        }
        int i = this.W;
        if (i == 0) {
            fQ = this.V0.q();
        } else {
            if (i != 2) {
                return 0;
            }
            fQ = this.V0.q() / 2.0f;
        }
        return (int) fQ;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void u0() {
        this.G0.setVisibility(getErrorIconDrawable() != null && this.k.z() && this.k.l() ? 0 : 8);
        t0();
        C0();
        if (I()) {
            return;
        }
        q0();
    }

    private boolean v() {
        return this.W == 2 && w();
    }

    private void v0() {
        if (this.W != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int iU = u();
            if (iU != layoutParams.topMargin) {
                layoutParams.topMargin = iU;
                this.a.requestLayout();
            }
        }
    }

    private boolean w() {
        return this.j0 > -1 && this.m0 != 0;
    }

    private void x() {
        if (A()) {
            ((com.google.android.material.textfield.c) this.F).n0();
        }
    }

    private void x0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.e;
        boolean z3 = false;
        boolean z8 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.e;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        boolean zL = this.k.l();
        ColorStateList colorStateList2 = this.J0;
        if (colorStateList2 != null) {
            this.V0.R(colorStateList2);
            this.V0.Z(this.J0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.J0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.T0) : this.T0;
            this.V0.R(ColorStateList.valueOf(colorForState));
            this.V0.Z(ColorStateList.valueOf(colorForState));
        } else if (zL) {
            this.V0.R(this.k.q());
        } else if (this.n && (textView = this.o) != null) {
            this.V0.R(textView.getTextColors());
        } else if (z3 && (colorStateList = this.K0) != null) {
            this.V0.R(colorStateList);
        }
        if (z8 || !this.W0 || (isEnabled() && z3)) {
            if (z2 || this.U0) {
                y(z);
                return;
            }
            return;
        }
        if (z2 || !this.U0) {
            F(z);
        }
    }

    private void y(boolean z) {
        ValueAnimator valueAnimator = this.Y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.Y0.cancel();
        }
        if (z && this.X0) {
            k(1.0f);
        } else {
            this.V0.d0(1.0f);
        }
        this.U0 = false;
        if (A()) {
            R();
        }
        z0();
        this.b.i(false);
        D0();
    }

    private void y0() {
        EditText editText;
        if (this.t == null || (editText = this.e) == null) {
            return;
        }
        this.t.setGravity(editText.getGravity());
        this.t.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
    }

    private X1.d z() {
        X1.d dVar = new X1.d();
        dVar.g0(87L);
        dVar.i0(Y4.a.a);
        return dVar;
    }

    private void z0() {
        EditText editText = this.e;
        A0(editText == null ? 0 : editText.getText().length());
    }

    void E0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.F == null || this.W == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.e) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.m0 = this.T0;
        } else if (this.k.l()) {
            if (this.O0 != null) {
                B0(z2, z);
            } else {
                this.m0 = this.k.p();
            }
        } else if (!this.n || (textView = this.o) == null) {
            if (z2) {
                this.m0 = this.N0;
            } else if (z) {
                this.m0 = this.M0;
            } else {
                this.m0 = this.L0;
            }
        } else if (this.O0 != null) {
            B0(z2, z);
        } else {
            this.m0 = textView.getCurrentTextColor();
        }
        u0();
        V();
        W();
        U();
        if (getEndIconDelegate().d()) {
            i0(this.k.l());
        }
        if (this.W == 2) {
            int i = this.j0;
            if (z2 && isEnabled()) {
                this.j0 = this.l0;
            } else {
                this.j0 = this.k0;
            }
            if (this.j0 != i) {
                S();
            }
        }
        if (this.W == 1) {
            if (!isEnabled()) {
                this.n0 = this.Q0;
            } else if (z && !z2) {
                this.n0 = this.S0;
            } else if (z2) {
                this.n0 = this.R0;
            } else {
                this.n0 = this.P0;
            }
        }
        l();
    }

    public boolean K() {
        return this.d.getVisibility() == 0 && this.x0.getVisibility() == 0;
    }

    public boolean M() {
        return this.k.A();
    }

    final boolean N() {
        return this.U0;
    }

    public boolean O() {
        return this.E;
    }

    public void U() {
        com.google.android.material.textfield.f.c(this, this.x0, this.z0);
    }

    public void V() {
        com.google.android.material.textfield.f.c(this, this.G0, this.H0);
    }

    public void W() {
        this.b.j();
    }

    public void Y(float f2, float f3, float f4, float f9) {
        boolean zE = com.google.android.material.internal.o.e(this);
        this.J = zE;
        float f10 = zE ? f3 : f2;
        if (!zE) {
            f2 = f3;
        }
        float f11 = zE ? f9 : f4;
        if (!zE) {
            f4 = f9;
        }
        p043p5.g gVar = this.F;
        if (gVar != null && gVar.H() == f10 && this.F.I() == f2 && this.F.s() == f11 && this.F.t() == f4) {
            return;
        }
        this.I = this.I.v().A(f10).E(f2).s(f11).w(f4).m();
        l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.a.addView(view, layoutParams2);
        this.a.setLayoutParams(layoutParams);
        v0();
        setEditText((EditText) view);
    }

    void d0(TextView textView, int i) {
        try {
            androidx.core.widget.i.n(textView, i);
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
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f != null) {
            boolean z = this.E;
            this.E = false;
            CharSequence hint = editText.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.e.setHint(hint);
                this.E = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.a.getChildCount());
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.a1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.a1 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.Z0) {
            return;
        }
        this.Z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.b bVar = this.V0;
        boolean zG0 = bVar != null ? bVar.g0(drawableState) : false;
        if (this.e != null) {
            w0(Q.P(this) && isEnabled());
        }
        r0();
        E0();
        if (zG0) {
            invalidate();
        }
        this.Z0 = false;
    }

    public void g(f fVar) {
        this.u0.add(fVar);
        if (this.e != null) {
            fVar.a(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + u() : super.getBaseline();
    }

    p043p5.g getBoxBackground() {
        int i = this.W;
        if (i == 1 || i == 2) {
            return this.F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.n0;
    }

    public int getBoxBackgroundMode() {
        return this.W;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.i0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.o.e(this) ? this.I.j().a(this.q0) : this.I.l().a(this.q0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.o.e(this) ? this.I.l().a(this.q0) : this.I.j().a(this.q0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.o.e(this) ? this.I.r().a(this.q0) : this.I.t().a(this.q0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.o.e(this) ? this.I.t().a(this.q0) : this.I.r().a(this.q0);
    }

    public int getBoxStrokeColor() {
        return this.N0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.O0;
    }

    public int getBoxStrokeWidth() {
        return this.k0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.l0;
    }

    public int getCounterMaxLength() {
        return this.m;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.l && this.n && (textView = this.o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.y;
    }

    public ColorStateList getCounterTextColor() {
        return this.y;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.J0;
    }

    public EditText getEditText() {
        return this.e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.x0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.x0.getDrawable();
    }

    public int getEndIconMode() {
        return this.v0;
    }

    CheckableImageButton getEndIconView() {
        return this.x0;
    }

    public CharSequence getError() {
        if (this.k.z()) {
            return this.k.o();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.k.n();
    }

    public int getErrorCurrentTextColors() {
        return this.k.p();
    }

    public Drawable getErrorIconDrawable() {
        return this.G0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.k.p();
    }

    public CharSequence getHelperText() {
        if (this.k.A()) {
            return this.k.r();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.k.t();
    }

    public CharSequence getHint() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.V0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.V0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.K0;
    }

    public int getMaxEms() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public int getMinEms() {
        return this.g;
    }

    public int getMinWidth() {
        return this.i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.x0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.x0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.s) {
            return this.r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.u;
    }

    public CharSequence getPrefixText() {
        return this.b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.b.b();
    }

    public TextView getPrefixTextView() {
        return this.b.c();
    }

    public CharSequence getStartIconContentDescription() {
        return this.b.d();
    }

    public Drawable getStartIconDrawable() {
        return this.b.e();
    }

    public CharSequence getSuffixText() {
        return this.A;
    }

    public ColorStateList getSuffixTextColor() {
        return this.B.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.B;
    }

    public Typeface getTypeface() {
        return this.r0;
    }

    public void h(g gVar) {
        this.y0.add(gVar);
    }

    void k(float f2) {
        if (this.V0.x() == f2) {
            return;
        }
        if (this.Y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.Y0 = valueAnimator;
            valueAnimator.setInterpolator(Y4.a.b);
            this.Y0.setDuration(167L);
            this.Y0.addUpdateListener(new d());
        }
        this.Y0.setFloatValues(this.V0.x(), f2);
        this.Y0.start();
    }

    void m0(int i) {
        boolean z = this.n;
        int i2 = this.m;
        if (i2 == -1) {
            this.o.setText(String.valueOf(i));
            this.o.setContentDescription(null);
            this.n = false;
        } else {
            this.n = i > i2;
            n0(getContext(), this.o, i, this.m, this.n);
            if (z != this.n) {
                o0();
            }
            this.o.setText(l0.a.c().j(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.m))));
        }
        if (this.e == null || z == this.n) {
            return;
        }
        w0(false);
        E0();
        r0();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.V0.H(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.o0;
            com.google.android.material.internal.c.a(this, editText, rect);
            k0(rect);
            if (this.C) {
                this.V0.b0(this.e.getTextSize());
                int gravity = this.e.getGravity();
                this.V0.S((gravity & (-113)) | 48);
                this.V0.a0(gravity);
                this.V0.O(q(rect));
                this.V0.W(t(rect));
                this.V0.K();
                if (!A() || this.U0) {
                    return;
                }
                R();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean zS0 = s0();
        boolean zQ0 = q0();
        if (zS0 || zQ0) {
            this.e.post(new c());
        }
        y0();
        C0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.c);
        if (hVar.d) {
            this.x0.post(new b());
        }
        setHint(hVar.e);
        setHelperText(hVar.f);
        setPlaceholderText(hVar.g);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = false;
        boolean z2 = i == 1;
        boolean z3 = this.J;
        if (z2 != z3) {
            if (z2 && !z3) {
                z = true;
            }
            float fA = this.I.r().a(this.q0);
            float fA2 = this.I.t().a(this.q0);
            float fA3 = this.I.j().a(this.q0);
            float fA4 = this.I.l().a(this.q0);
            float f2 = z ? fA : fA2;
            if (z) {
                fA = fA2;
            }
            float f3 = z ? fA3 : fA4;
            if (z) {
                fA3 = fA4;
            }
            Y(f2, fA, f3, fA3);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.textfield.TextInputLayout$h] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ?? hVar = new h(super.onSaveInstanceState());
        if (this.k.l()) {
            hVar.c = getError();
        }
        hVar.d = I() && this.x0.isChecked();
        hVar.e = getHint();
        hVar.f = getHelperText();
        hVar.g = getPlaceholderText();
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean q0() {
        boolean z;
        if (this.e == null) {
            return false;
        }
        boolean z2 = true;
        if (f0()) {
            int measuredWidth = this.b.getMeasuredWidth() - this.e.getPaddingLeft();
            if (this.s0 == null || this.t0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.s0 = colorDrawable;
                this.t0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.e);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.s0;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.e, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.s0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.e);
            androidx.core.widget.i.i(this.e, (Drawable) null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.s0 = null;
            z = true;
        } else {
            z = false;
        }
        if (e0()) {
            int measuredWidth2 = this.B.getMeasuredWidth() - this.e.getPaddingRight();
            p endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + v.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.e);
            Drawable drawable3 = this.B0;
            if (drawable3 != null && this.C0 != measuredWidth2) {
                this.C0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.e, drawableArrA3[0], drawableArrA3[1], this.B0, drawableArrA3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.B0 = colorDrawable2;
                this.C0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrA3[2];
            Drawable drawable5 = this.B0;
            if (drawable4 != drawable5) {
                this.D0 = drawable4;
                androidx.core.widget.i.i(this.e, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                return true;
            }
        } else if (this.B0 != null) {
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.e);
            if (drawableArrA4[2] == this.B0) {
                androidx.core.widget.i.i(this.e, drawableArrA4[0], drawableArrA4[1], this.D0, drawableArrA4[3]);
            } else {
                z2 = z;
            }
            this.B0 = null;
            return z2;
        }
        return z;
    }

    void r0() {
        Drawable background;
        TextView textView;
        EditText editText = this.e;
        if (editText == null || this.W != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (G.a(background)) {
            background = background.mutate();
        }
        if (this.k.l()) {
            background.setColorFilter(androidx.appcompat.widget.k.e(this.k.p(), PorterDuff.Mode.SRC_IN));
        } else if (this.n && (textView = this.o) != null) {
            background.setColorFilter(androidx.appcompat.widget.k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            d0.a.a(background);
            this.e.refreshDrawableState();
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            this.P0 = i;
            this.R0 = i;
            this.S0 = i;
            l();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(androidx.core.content.a.c(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.P0 = defaultColor;
        this.n0 = defaultColor;
        this.Q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.R0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.S0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        l();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.W) {
            return;
        }
        this.W = i;
        if (this.e != null) {
            Q();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.i0 = i;
    }

    public void setBoxStrokeColor(int i) {
        if (this.N0 != i) {
            this.N0 = i;
            E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.L0 = colorStateList.getDefaultColor();
            this.T0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.M0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.N0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.N0 != colorStateList.getDefaultColor()) {
            this.N0 = colorStateList.getDefaultColor();
        }
        E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.O0 != colorStateList) {
            this.O0 = colorStateList;
            E0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.k0 = i;
        E0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.l0 = i;
        E0();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.l != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.o = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.r0;
                if (typeface != null) {
                    this.o.setTypeface(typeface);
                }
                this.o.setMaxLines(1);
                this.k.e(this.o, 2);
                v.d((ViewGroup.MarginLayoutParams) this.o.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                o0();
                l0();
            } else {
                this.k.B(this.o, 2);
                this.o = null;
            }
            this.l = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.m != i) {
            if (i > 0) {
                this.m = i;
            } else {
                this.m = -1;
            }
            if (this.l) {
                l0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.p != i) {
            this.p = i;
            o0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            o0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.q != i) {
            this.q = i;
            o0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            o0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.J0 = colorStateList;
        this.K0 = colorStateList;
        if (this.e != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        T(this, z);
        super.setEnabled(z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setEndIconActivated(boolean z) {
        this.x0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.x0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? e.a.b(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.v0;
        if (i2 == i) {
            return;
        }
        this.v0 = i;
        C(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.W)) {
            getEndIconDelegate().a();
            com.google.android.material.textfield.f.a(this, this.x0, this.z0, this.A0);
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.W + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        b0(this.x0, onClickListener, this.E0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.E0 = onLongClickListener;
        c0(this.x0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.z0 != colorStateList) {
            this.z0 = colorStateList;
            com.google.android.material.textfield.f.a(this, this.x0, colorStateList, this.A0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.A0 != mode) {
            this.A0 = mode;
            com.google.android.material.textfield.f.a(this, this.x0, this.z0, mode);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setEndIconVisible(boolean z) {
        if (K() != z) {
            this.x0.setVisibility(z ? 0 : 8);
            t0();
            C0();
            q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.k.z()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.k.v();
        } else {
            this.k.O(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.k.D(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.k.E(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? e.a.b(getContext(), i) : null);
        V();
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        b0(this.G0, onClickListener, this.F0);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.F0 = onLongClickListener;
        c0(this.G0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.H0 != colorStateList) {
            this.H0 = colorStateList;
            com.google.android.material.textfield.f.a(this, this.G0, colorStateList, this.I0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.I0 != mode) {
            this.I0 = mode;
            com.google.android.material.textfield.f.a(this, this.G0, this.H0, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.k.F(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.k.G(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.W0 != z) {
            this.W0 = z;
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
            this.k.P(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.k.J(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.k.I(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.k.H(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.X0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.C) {
            this.C = z;
            if (z) {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.D)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.E = true;
            } else {
                this.E = false;
                if (!TextUtils.isEmpty(this.D) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.D);
                }
                setHintInternal(null);
            }
            if (this.e != null) {
                v0();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.V0.P(i);
        this.K0 = this.V0.p();
        if (this.e != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.K0 != colorStateList) {
            if (this.J0 == null) {
                this.V0.R(colorStateList);
            }
            this.K0 = colorStateList;
            if (this.e != null) {
                w0(false);
            }
        }
    }

    public void setMaxEms(int i) {
        this.h = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.j = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.g = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.i = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? e.a.b(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.v0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.z0 = colorStateList;
        com.google.android.material.textfield.f.a(this, this.x0, colorStateList, this.A0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.A0 = mode;
        com.google.android.material.textfield.f.a(this, this.x0, this.z0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.t = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            Q.v0(this.t, 2);
            X1.d dVarZ = z();
            this.w = dVarZ;
            dVarZ.l0(67L);
            this.x = z();
            setPlaceholderTextAppearance(this.v);
            setPlaceholderTextColor(this.u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.s) {
                setPlaceholderTextEnabled(true);
            }
            this.r = charSequence;
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.v = i;
        TextView textView = this.t;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            TextView textView = this.t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.b.k(charSequence);
    }

    public void setPrefixTextAppearance(int i) {
        this.b.l(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.b.m(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.b.n(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? e.a.b(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.b.q(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.b.r(onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.b.s(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.b.t(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.b.u(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.A = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.B.setText(charSequence);
        D0();
    }

    public void setSuffixTextAppearance(int i) {
        androidx.core.widget.i.n(this.B, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.B.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.e;
        if (editText != null) {
            Q.k0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.r0) {
            this.r0 = typeface;
            this.V0.j0(typeface);
            this.k.L(typeface);
            TextView textView = this.o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void w0(boolean z) {
        x0(z, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2;
        ?? r4;
        int i3 = b1;
        super(p049r5.a.c(context, attributeSet, i, i3), attributeSet, i);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = new com.google.android.material.textfield.g(this);
        this.o0 = new Rect();
        this.p0 = new Rect();
        this.q0 = new RectF();
        this.u0 = new LinkedHashSet<>();
        this.v0 = 0;
        SparseArray<com.google.android.material.textfield.e> sparseArray = new SparseArray<>();
        this.w0 = sparseArray;
        this.y0 = new LinkedHashSet<>();
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.V0 = bVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.c = linearLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.B = appCompatTextView;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        appCompatTextView.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        ?? r15 = (CheckableImageButton) layoutInflaterFrom.inflate(R$layout.design_text_input_end_icon, (ViewGroup) linearLayout, false);
        this.G0 = r15;
        ?? r9 = (CheckableImageButton) layoutInflaterFrom.inflate(R$layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.x0 = r9;
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = Y4.a.a;
        bVar.i0(timeInterpolator);
        bVar.f0(timeInterpolator);
        bVar.S(8388659);
        Y yI = m.i(context2, attributeSet, R$styleable.TextInputLayout, i, i3, R$styleable.TextInputLayout_counterTextAppearance, R$styleable.TextInputLayout_counterOverflowTextAppearance, R$styleable.TextInputLayout_errorTextAppearance, R$styleable.TextInputLayout_helperTextTextAppearance, R$styleable.TextInputLayout_hintTextAppearance);
        k kVar = new k(this, yI);
        this.b = kVar;
        this.C = yI.a(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(yI.p(R$styleable.TextInputLayout_android_hint));
        this.X0 = yI.a(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.W0 = yI.a(R$styleable.TextInputLayout_expandedHintEnabled, true);
        if (yI.s(R$styleable.TextInputLayout_android_minEms)) {
            i2 = -1;
            setMinEms(yI.k(R$styleable.TextInputLayout_android_minEms, -1));
        } else {
            i2 = -1;
            if (yI.s(R$styleable.TextInputLayout_android_minWidth)) {
                setMinWidth(yI.f(R$styleable.TextInputLayout_android_minWidth, -1));
            }
        }
        if (yI.s(R$styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(yI.k(R$styleable.TextInputLayout_android_maxEms, i2));
        } else if (yI.s(R$styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(yI.f(R$styleable.TextInputLayout_android_maxWidth, i2));
        }
        this.I = p043p5.k.e(context2, attributeSet, i, i3).m();
        this.V = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.i0 = yI.e(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.k0 = yI.f(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.l0 = yI.f(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.j0 = this.k0;
        float fD = yI.d(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fD2 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fD3 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fD4 = yI.d(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        p5.k.b bVarV = this.I.v();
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
        this.I = bVarV.m();
        ColorStateList colorStateListB = p034m5.c.b(context2, yI, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.P0 = defaultColor;
            this.n0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.Q0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.R0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.S0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.R0 = this.P0;
                ColorStateList colorStateListA = e.a.a(context2, R$color.mtrl_filled_background_color);
                this.Q0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.S0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.n0 = 0;
            this.P0 = 0;
            this.Q0 = 0;
            this.R0 = 0;
            this.S0 = 0;
        }
        if (yI.s(R$styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListC = yI.c(R$styleable.TextInputLayout_android_textColorHint);
            this.K0 = colorStateListC;
            this.J0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = p034m5.c.b(context2, yI, R$styleable.TextInputLayout_boxStrokeColor);
        this.N0 = yI.b(R$styleable.TextInputLayout_boxStrokeColor, 0);
        this.L0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.T0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_disabled_color);
        this.M0 = androidx.core.content.a.c(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (yI.s(R$styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(p034m5.c.b(context2, yI, R$styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (yI.n(R$styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            r4 = 0;
            setHintTextAppearance(yI.n(R$styleable.TextInputLayout_hintTextAppearance, 0));
        } else {
            r4 = 0;
        }
        int iN = yI.n(R$styleable.TextInputLayout_errorTextAppearance, (int) r4);
        CharSequence charSequenceP = yI.p(R$styleable.TextInputLayout_errorContentDescription);
        boolean zA = yI.a(R$styleable.TextInputLayout_errorEnabled, (boolean) r4);
        r15.setId(R$id.text_input_error_icon);
        if (p034m5.c.g(context2)) {
            v.d((ViewGroup.MarginLayoutParams) r15.getLayoutParams(), (int) r4);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconTint)) {
            this.H0 = p034m5.c.b(context2, yI, R$styleable.TextInputLayout_errorIconTint);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconTintMode)) {
            this.I0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (yI.s(R$styleable.TextInputLayout_errorIconDrawable)) {
            setErrorIconDrawable(yI.g(R$styleable.TextInputLayout_errorIconDrawable));
        }
        r15.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        Q.v0((View) r15, 2);
        r15.setClickable(false);
        r15.setPressable(false);
        r15.setFocusable(false);
        int iN2 = yI.n(R$styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean zA2 = yI.a(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceP2 = yI.p(R$styleable.TextInputLayout_helperText);
        int iN3 = yI.n(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceP3 = yI.p(R$styleable.TextInputLayout_placeholderText);
        int iN4 = yI.n(R$styleable.TextInputLayout_suffixTextAppearance, 0);
        CharSequence charSequenceP4 = yI.p(R$styleable.TextInputLayout_suffixText);
        boolean zA3 = yI.a(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(yI.k(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.q = yI.n(R$styleable.TextInputLayout_counterTextAppearance, 0);
        this.p = yI.n(R$styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(yI.k(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        if (p034m5.c.g(context2)) {
            v.d((ViewGroup.MarginLayoutParams) r9.getLayoutParams(), 0);
        }
        int iN5 = yI.n(R$styleable.TextInputLayout_endIconDrawable, 0);
        sparseArray.append(-1, new com.google.android.material.textfield.b(this, iN5));
        sparseArray.append(0, new i(this));
        sparseArray.append(1, new j(this, iN5 == 0 ? yI.n(R$styleable.TextInputLayout_passwordToggleDrawable, 0) : iN5));
        sparseArray.append(2, new com.google.android.material.textfield.a(this, iN5));
        sparseArray.append(3, new com.google.android.material.textfield.d(this, iN5));
        if (!yI.s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (yI.s(R$styleable.TextInputLayout_endIconTint)) {
                this.z0 = p034m5.c.b(context2, yI, R$styleable.TextInputLayout_endIconTint);
            }
            if (yI.s(R$styleable.TextInputLayout_endIconTintMode)) {
                this.A0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_endIconTintMode, -1), null);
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
                this.z0 = p034m5.c.b(context2, yI, R$styleable.TextInputLayout_passwordToggleTint);
            }
            if (yI.s(R$styleable.TextInputLayout_passwordToggleTintMode)) {
                this.A0 = com.google.android.material.internal.o.f(yI.k(R$styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            setEndIconMode(yI.a(R$styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            setEndIconContentDescription(yI.p(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        appCompatTextView.setId(R$id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        Q.m0(appCompatTextView, 1);
        setErrorContentDescription(charSequenceP);
        setCounterOverflowTextAppearance(this.p);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.q);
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
        frameLayout2.addView(r9);
        linearLayout.addView(appCompatTextView);
        linearLayout.addView(r15);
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
            this.x0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.x0.setImageDrawable(drawable);
        if (drawable != null) {
            com.google.android.material.textfield.f.a(this, this.x0, this.z0, this.A0);
            U();
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.b.o(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.b.p(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.G0.setImageDrawable(drawable);
        u0();
        com.google.android.material.textfield.f.a(this, this.G0, this.H0, this.I0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.x0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.x0.setImageDrawable(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.w0(!textInputLayout.a1);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.l) {
                textInputLayout2.m0(editable.length());
            }
            if (TextInputLayout.this.s) {
                TextInputLayout.this.A0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
