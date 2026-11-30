package com.google.android.material.textfield;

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
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.h0;
import androidx.core.view.q0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int Q0 = z90.l.n;
    private static final int[][] R0 = {new int[]{R.attr.state_pressed}, new int[0]};
    private ColorStateList A;
    private ColorStateList B;
    private ColorStateList B0;
    private ColorStateList C;
    private int C0;
    private boolean D;
    private int D0;
    private CharSequence E;
    private int E0;
    private boolean F;
    private int F0;
    private pa0.i G;
    private int G0;
    private pa0.i H;
    int H0;
    private StateListDrawable I;
    private boolean I0;
    private boolean J;
    final com.google.android.material.internal.a J0;
    private pa0.i K;
    private boolean K0;
    private pa0.i L;
    private boolean L0;
    private pa0.n M;
    private ValueAnimator M0;
    private boolean N;
    private boolean N0;
    private final int O;
    private boolean O0;
    private int P;
    private boolean P0;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private final Rect W;
    private final FrameLayout a;
    private final Rect a0;
    private final StartCompoundLayout b;
    private final RectF b0;
    private final EndCompoundLayout c;
    private Typeface c0;
    private final int d;
    private Drawable d0;
    EditText e;
    private int e0;
    private CharSequence f;
    private final LinkedHashSet<g> f0;
    private int g;
    private Drawable g0;
    private int h;
    private int h0;
    private int i;
    private Drawable i0;
    private int j;
    private ColorStateList j0;
    private final t k;
    private ColorStateList k0;
    boolean l;
    private int l0;
    private int m;
    private int m0;
    private boolean n;
    private int n0;
    private f o;
    private TextView p;
    private int q;
    private int r;
    private CharSequence s;
    private boolean t;
    private TextView u;
    private ColorStateList v;
    private int w;
    private androidx.transition.c x;
    private androidx.transition.c y;
    private ColorStateList z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        CharSequence c;
        boolean d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.c) + "}";
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.c, parcel, i);
            parcel.writeInt(this.d ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.d = parcel.readInt() == 1;
        }
    }

    class a implements TextWatcher {
        int a;
        final /* synthetic */ EditText b;

        a(EditText editText) {
            this.b = editText;
            this.a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.w0(!textInputLayout.O0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.l) {
                textInputLayout2.l0(editable);
            }
            if (TextInputLayout.this.t) {
                TextInputLayout.this.A0(editable);
            }
            int lineCount = this.b.getLineCount();
            int i = this.a;
            if (lineCount != i) {
                if (lineCount < i) {
                    int minimumHeight = this.b.getMinimumHeight();
                    int i2 = TextInputLayout.this.H0;
                    if (minimumHeight != i2) {
                        this.b.setMinimumHeight(i2);
                    }
                }
                this.a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.e1(false);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.c.h();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.J0.D0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {
        private final TextInputLayout a;

        public e(TextInputLayout textInputLayout) {
            this.a = textInputLayout;
        }

        public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            EditText editText = this.a.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.a.getHint();
            CharSequence error = this.a.getError();
            CharSequence placeholderText = this.a.getPlaceholderText();
            int counterMaxLength = this.a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zQ = this.a.Q();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.a.b.A(jVar);
            if (!zIsEmpty) {
                jVar.X0(text);
            } else if (!TextUtils.isEmpty(string)) {
                jVar.X0(string);
                if (!zQ && placeholderText != null) {
                    jVar.X0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                jVar.X0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                jVar.D0(string);
                jVar.U0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            jVar.I0(counterMaxLength);
            if (z) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                jVar.y0(error);
            }
            View viewT = this.a.k.t();
            if (viewT != null) {
                jVar.F0(viewT);
            }
            this.a.c.m().o(view, jVar);
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.a.c.m().p(view, accessibilityEvent);
        }
    }

    public interface f {
        int a(Editable editable);
    }

    public interface g {
        void a(TextInputLayout textInputLayout);
    }

    public interface h {
        void a(TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z90.c.o0);
    }

    private void A(boolean z) {
        ValueAnimator valueAnimator = this.M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.M0.cancel();
        }
        if (z && this.L0) {
            m(1.0f);
        } else {
            this.J0.D0(1.0f);
        }
        this.I0 = false;
        if (C()) {
            W();
        }
        z0();
        this.b.l(false);
        this.c.H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(Editable editable) {
        if (this.o.a(editable) != 0 || this.I0) {
            M();
        } else {
            g0();
        }
    }

    private androidx.transition.c B() {
        androidx.transition.c cVar = new androidx.transition.c();
        cVar.p0(ka0.h.f(getContext(), z90.c.N, 87));
        cVar.r0(ka0.h.g(getContext(), z90.c.T, aa0.a.a));
        return cVar;
    }

    private void B0(boolean z, boolean z2) {
        int defaultColor = this.B0.getDefaultColor();
        int colorForState = this.B0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.B0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.U = colorForState2;
        } else if (z2) {
            this.U = colorForState;
        } else {
            this.U = defaultColor;
        }
    }

    private boolean C() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof com.google.android.material.textfield.h);
    }

    private void D() {
        Iterator<g> it = this.f0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void E(Canvas canvas) {
        pa0.i iVar;
        if (this.L == null || (iVar = this.K) == null) {
            return;
        }
        iVar.draw(canvas);
        if (this.e.isFocused()) {
            Rect bounds = this.L.getBounds();
            Rect bounds2 = this.K.getBounds();
            float fH = this.J0.H();
            int iCenterX = bounds2.centerX();
            bounds.left = aa0.a.c(iCenterX, bounds2.left, fH);
            bounds.right = aa0.a.c(iCenterX, bounds2.right, fH);
            this.L.draw(canvas);
        }
    }

    private void F(Canvas canvas) {
        if (this.D) {
            this.J0.k(canvas);
        }
    }

    private void G(boolean z) {
        ValueAnimator valueAnimator = this.M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.M0.cancel();
        }
        if (z && this.L0) {
            m(0.0f);
        } else {
            this.J0.D0(0.0f);
        }
        if (C() && ((com.google.android.material.textfield.h) this.G).F0()) {
            z();
        }
        this.I0 = true;
        M();
        this.b.l(true);
        this.c.H(true);
    }

    private pa0.i H(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(z90.e.u0);
        float f2 = z ? dimensionPixelOffset : 0.0f;
        Object obj = this.e;
        float popupElevation = obj instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) obj).getPopupElevation() : getResources().getDimensionPixelOffset(z90.e.x);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(z90.e.o0);
        pa0.n nVarM = pa0.n.a().D(f2).H(f2).v(dimensionPixelOffset).z(dimensionPixelOffset).m();
        Object obj2 = this.e;
        pa0.i iVarR = pa0.i.r(getContext(), popupElevation, obj2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) obj2).getDropDownBackgroundTintList() : null);
        iVarR.setShapeAppearanceModel(nVarM);
        iVarR.l0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return iVarR;
    }

    private static Drawable I(pa0.i iVar, int i, int i2, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{fa0.a.j(i2, i, 0.1f), i}), iVar, iVar);
    }

    private int J(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.e.getCompoundPaddingLeft() : this.c.y();
        } else {
            compoundPaddingLeft = this.b.c();
        }
        return i + compoundPaddingLeft;
    }

    private int K(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.e.getCompoundPaddingRight() : this.b.c();
        } else {
            compoundPaddingRight = this.c.y();
        }
        return i - compoundPaddingRight;
    }

    private static Drawable L(Context context, pa0.i iVar, int i, int[][] iArr) {
        int iC = fa0.a.c(context, z90.c.l, "TextInputLayout");
        pa0.i iVar2 = new pa0.i(iVar.K());
        int iJ = fa0.a.j(i, iC, 0.1f);
        iVar2.i0(new ColorStateList(iArr, new int[]{iJ, 0}));
        iVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        pa0.i iVar3 = new pa0.i(iVar.K());
        iVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, iVar2, iVar3), iVar});
    }

    private void M() {
        TextView textView = this.u;
        if (textView == null || !this.t) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.s.a(this.a, this.y);
        this.u.setVisibility(4);
    }

    private boolean R() {
        return getHintMaxLines() == 1;
    }

    private boolean S() {
        if (d0()) {
            return true;
        }
        return this.p != null && this.n;
    }

    private boolean U() {
        return this.P == 1 && this.e.getMinLines() <= 1;
    }

    private void V() {
        q();
        s0();
        C0();
        h0();
        l();
        if (this.P != 0) {
            v0();
        }
        b0();
    }

    private void W() {
        if (C()) {
            RectF rectF = this.b0;
            this.J0.o(rectF, this.e.getWidth(), this.e.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            p(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.R);
            rectF.top = 0.0f;
            ((com.google.android.material.textfield.h) this.G).I0(rectF);
        }
    }

    private void X() {
        if (!C() || this.I0) {
            return;
        }
        z();
        W();
    }

    private static void Y(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt, z);
            }
        }
    }

    private void a0() {
        TextView textView = this.u;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void b0() {
        EditText editText = this.e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i = this.P;
                if (i == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean e0() {
        return (this.c.G() || ((this.c.A() && N()) || this.c.w() != null)) && this.c.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.b.getMeasuredWidth() > 0;
    }

    private void g0() {
        if (this.u == null || !this.t || TextUtils.isEmpty(this.s)) {
            return;
        }
        this.u.setText(this.s);
        androidx.transition.s.a(this.a, this.x);
        this.u.setVisibility(0);
        this.u.bringToFront();
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.e;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.G;
        }
        int iD = fa0.a.d(this.e, i.a.w);
        int i = this.P;
        if (i == 2) {
            return L(getContext(), this.G, iD, R0);
        }
        if (i == 1) {
            return I(this.G, this.V, iD, R0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.I.addState(new int[0], H(false));
        }
        return this.I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.H == null) {
            this.H = H(true);
        }
        return this.H;
    }

    private void h0() {
        if (this.P == 1) {
            if (ma0.c.i(getContext())) {
                this.Q = getResources().getDimensionPixelSize(z90.e.N);
            } else if (ma0.c.h(getContext())) {
                this.Q = getResources().getDimensionPixelSize(z90.e.M);
            }
        }
    }

    private void i0(Rect rect) {
        pa0.i iVar = this.K;
        if (iVar != null) {
            int i = rect.bottom;
            iVar.setBounds(rect.left, i - this.S, rect.right, i);
        }
        pa0.i iVar2 = this.L;
        if (iVar2 != null) {
            int i2 = rect.bottom;
            iVar2.setBounds(rect.left, i2 - this.T, rect.right, i2);
        }
    }

    private void j0(int i) {
        this.J0.U0(i);
        Rect rect = this.W;
        com.google.android.material.internal.c.a(this, this.e, rect);
        this.J0.g0(s(rect));
        v0();
        l();
        t0(i);
    }

    private void k() {
        TextView textView = this.u;
        if (textView != null) {
            this.a.addView(textView);
            this.u.setVisibility(0);
        }
    }

    private void k0() {
        if (this.p != null) {
            EditText editText = this.e;
            l0(editText == null ? null : editText.getText());
        }
    }

    private void l() {
        if (this.e == null || this.P != 1) {
            return;
        }
        if (!R()) {
            EditText editText = this.e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.J0.r() + this.d), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(z90.e.I));
        } else if (ma0.c.i(getContext())) {
            EditText editText2 = this.e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(z90.e.L), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(z90.e.K));
        } else if (ma0.c.h(getContext())) {
            EditText editText3 = this.e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(z90.e.J), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(z90.e.I));
        }
    }

    private static void m0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? z90.k.c : z90.k.b, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void n() {
        pa0.i iVar = this.G;
        if (iVar == null) {
            return;
        }
        pa0.n nVarK = iVar.K();
        pa0.n nVar = this.M;
        if (nVarK != nVar) {
            this.G.setShapeAppearanceModel(nVar);
        }
        if (x()) {
            this.G.s0(this.R, this.U);
        }
        int iR = r();
        this.V = iR;
        this.G.i0(ColorStateList.valueOf(iR));
        o();
        s0();
    }

    private void n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.p;
        if (textView != null) {
            c0(textView, this.n ? this.q : this.r);
            if (!this.n && (colorStateList2 = this.z) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (!this.n || (colorStateList = this.A) == null) {
                return;
            }
            this.p.setTextColor(colorStateList);
        }
    }

    private void o() {
        if (this.K == null || this.L == null) {
            return;
        }
        if (y()) {
            this.K.i0(this.e.isFocused() ? ColorStateList.valueOf(this.l0) : ColorStateList.valueOf(this.U));
            this.L.i0(ColorStateList.valueOf(this.U));
        }
        invalidate();
    }

    private void o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListG = this.B;
        if (colorStateListG == null) {
            colorStateListG = fa0.a.g(getContext(), i.a.v);
        }
        EditText editText = this.e;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = j4.a.r(this.e.getTextCursorDrawable()).mutate();
        if (S() && (colorStateList = this.C) != null) {
            colorStateListG = colorStateList;
        }
        drawableMutate.setTintList(colorStateListG);
    }

    private void p(RectF rectF) {
        float f2 = rectF.left;
        int i = this.O;
        rectF.left = f2 - i;
        rectF.right += i;
    }

    private void q() {
        int i = this.P;
        if (i == 0) {
            this.G = null;
            this.K = null;
            this.L = null;
            return;
        }
        if (i == 1) {
            this.G = new pa0.i(this.M);
            this.K = new pa0.i();
            this.L = new pa0.i();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.P + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.D || (this.G instanceof com.google.android.material.textfield.h)) {
                this.G = new pa0.i(this.M);
            } else {
                this.G = com.google.android.material.textfield.h.E0(this.M);
            }
            this.K = null;
            this.L = null;
        }
    }

    private int r() {
        return this.P == 1 ? fa0.a.i(fa0.a.e(this, z90.c.l, 0), this.V) : this.V;
    }

    private void r0() {
        this.e.setBackground(getEditTextBoxBackground());
    }

    private Rect s(Rect rect) {
        if (this.e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.a0;
        boolean zH = com.google.android.material.internal.o.h(this);
        rect2.bottom = rect.bottom;
        int i = this.P;
        if (i == 1) {
            rect2.left = J(rect.left, zH);
            rect2.top = rect.top + this.Q;
            rect2.right = K(rect.right, zH);
            return rect2;
        }
        if (i != 2) {
            rect2.left = J(rect.left, zH);
            rect2.top = getPaddingTop();
            rect2.right = K(rect.right, zH);
            return rect2;
        }
        rect2.left = rect.left + this.e.getPaddingLeft();
        rect2.top = rect.top - w();
        rect2.right = rect.right - this.e.getPaddingRight();
        return rect2;
    }

    private void setEditText(EditText editText) {
        if (this.e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            LogInstrumentation.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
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
        this.J = false;
        V();
        setTextInputAccessibilityDelegate(new e(this));
        this.J0.R0(this.e.getTypeface());
        this.J0.A0(this.e.getTextSize());
        this.J0.u0(this.e.getLetterSpacing());
        int gravity = this.e.getGravity();
        this.J0.m0((gravity & (-113)) | 48);
        this.J0.z0(gravity);
        this.H0 = editText.getMinimumHeight();
        this.e.addTextChangedListener(new a(editText));
        if (this.j0 == null) {
            this.j0 = this.e.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.e.getHint();
                this.f = hint;
                setHint(hint);
                this.e.setHint((CharSequence) null);
            }
            this.F = true;
        }
        o0();
        if (this.p != null) {
            l0(this.e.getText());
        }
        q0();
        this.k.f();
        this.b.bringToFront();
        this.c.bringToFront();
        D();
        this.c.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        this.J0.O0(charSequence);
        if (this.I0) {
            return;
        }
        W();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.t == z) {
            return;
        }
        if (z) {
            k();
        } else {
            a0();
            this.u = null;
        }
        this.t = z;
    }

    private int t(Rect rect, Rect rect2, float f2) {
        return U() ? (int) (rect2.top + f2) : rect.bottom - this.e.getCompoundPaddingBottom();
    }

    private void t0(int i) {
        if (this.e == null) {
            return;
        }
        float fD = this.J0.D();
        float height = 0.0f;
        if (this.s != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.u.getPaint());
            textPaint.setTextSize(this.u.getTextSize());
            textPaint.setTypeface(this.u.getTypeface());
            textPaint.setLetterSpacing(this.u.getLetterSpacing());
            StaticLayout staticLayoutA = com.google.android.material.internal.h.b(this.s, textPaint, i).g(getLayoutDirection() == 1).f(true).h(this.u.getLineSpacingExtra(), this.u.getLineSpacingMultiplier()).j(new com.google.android.material.internal.i() { // from class: com.google.android.material.textfield.z
                public final void a(StaticLayout.Builder builder) {
                    builder.setBreakStrategy(this.a.u.getBreakStrategy());
                }
            }).a();
            if (this.P == 1) {
                height = this.d + this.J0.r() + this.Q;
            }
            height += staticLayoutA.getHeight();
        }
        float fMax = Math.max(fD, height);
        if (this.e.getMeasuredHeight() < fMax) {
            this.e.setMinimumHeight(Math.round(fMax));
        }
    }

    private int u(Rect rect, float f2) {
        if (U()) {
            return (int) (rect.centerY() - (f2 / 2.0f));
        }
        return (rect.top + this.e.getCompoundPaddingTop()) - ((this.P != 0 || R()) ? 0 : (int) (this.J0.E() / 2.0f));
    }

    private boolean u0() {
        int iMax;
        if (this.e == null || this.e.getMeasuredHeight() >= (iMax = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            return false;
        }
        this.e.setMinimumHeight(iMax);
        return true;
    }

    private Rect v(Rect rect) {
        if (this.e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.a0;
        float fE = R() ? this.J0.E() : this.J0.B() * this.J0.z();
        rect2.left = rect.left + this.e.getCompoundPaddingLeft();
        rect2.top = u(rect, fE);
        rect2.right = rect.right - this.e.getCompoundPaddingRight();
        rect2.bottom = t(rect, rect2, fE);
        return rect2;
    }

    private void v0() {
        if (this.P != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int iW = w();
            if (iW != layoutParams.topMargin) {
                layoutParams.topMargin = iW;
                this.a.requestLayout();
            }
        }
    }

    private int w() {
        if (!this.D) {
            return 0;
        }
        int i = this.P;
        if (i == 0) {
            return (int) this.J0.r();
        }
        if (i != 2) {
            return 0;
        }
        return R() ? (int) (this.J0.r() / 2.0f) : Math.max(0, (int) (this.J0.r() - (this.J0.n() / 2.0f)));
    }

    private boolean x() {
        return this.P == 2 && y();
    }

    private void x0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.e;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.e;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        ColorStateList colorStateList2 = this.j0;
        if (colorStateList2 != null) {
            this.J0.e0(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.j0;
            this.J0.e0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.G0) : this.G0));
        } else if (d0()) {
            this.J0.e0(this.k.r());
        } else if (this.n && (textView = this.p) != null) {
            this.J0.e0(textView.getTextColors());
        } else if (z3 && (colorStateList = this.k0) != null) {
            this.J0.l0(colorStateList);
        }
        if (z4 || !this.K0 || (isEnabled() && z3)) {
            if (z2 || this.I0) {
                A(z);
                return;
            }
            return;
        }
        if (z2 || !this.I0) {
            G(z);
        }
    }

    private boolean y() {
        return this.R > -1 && this.U != 0;
    }

    private void y0() {
        EditText editText;
        if (this.u == null || (editText = this.e) == null) {
            return;
        }
        this.u.setGravity(editText.getGravity());
        this.u.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
    }

    private void z() {
        if (C()) {
            ((com.google.android.material.textfield.h) this.G).G0();
        }
    }

    private void z0() {
        EditText editText = this.e;
        A0(editText == null ? null : editText.getText());
    }

    void C0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.P == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.e) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.U = this.G0;
        } else if (d0()) {
            if (this.B0 != null) {
                B0(z2, z);
            } else {
                this.U = getErrorCurrentTextColors();
            }
        } else if (!this.n || (textView = this.p) == null) {
            if (z2) {
                this.U = this.n0;
            } else if (z) {
                this.U = this.m0;
            } else {
                this.U = this.l0;
            }
        } else if (this.B0 != null) {
            B0(z2, z);
        } else {
            this.U = textView.getCurrentTextColor();
        }
        o0();
        this.c.I();
        Z();
        if (this.P == 2) {
            int i = this.R;
            if (z2 && isEnabled()) {
                this.R = this.T;
            } else {
                this.R = this.S;
            }
            if (this.R != i) {
                X();
            }
        }
        if (this.P == 1) {
            if (!isEnabled()) {
                this.V = this.D0;
            } else if (z && !z2) {
                this.V = this.F0;
            } else if (z2) {
                this.V = this.E0;
            } else {
                this.V = this.C0;
            }
        }
        n();
    }

    public boolean N() {
        return this.c.F();
    }

    public boolean O() {
        return this.k.A();
    }

    public boolean P() {
        return this.k.B();
    }

    final boolean Q() {
        return this.I0;
    }

    public boolean T() {
        return this.F;
    }

    public void Z() {
        this.b.m();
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

    void c0(TextView textView, int i) {
        try {
            androidx.core.widget.i.l(textView, i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.i.l(textView, i.i.a);
        textView.setTextColor(androidx.core.content.a.getColor(getContext(), z90.d.a));
    }

    boolean d0() {
        return this.k.l();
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
            boolean z = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.e.setHint(hint);
                this.F = z;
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
        this.O0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.O0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        F(canvas);
        E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.N0) {
            return;
        }
        this.N0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.J0;
        boolean zM0 = aVar != null ? aVar.M0(drawableState) : false;
        if (this.e != null) {
            w0(isLaidOut() && isEnabled());
        }
        q0();
        C0();
        if (zM0) {
            invalidate();
        }
        this.N0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + w() : super.getBaseline();
    }

    pa0.i getBoxBackground() {
        int i = this.P;
        if (i == 1 || i == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.V;
    }

    public int getBoxBackgroundMode() {
        return this.P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.Q;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.o.h(this) ? this.M.j().a(this.b0) : this.M.l().a(this.b0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.o.h(this) ? this.M.l().a(this.b0) : this.M.j().a(this.b0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.o.h(this) ? this.M.r().a(this.b0) : this.M.t().a(this.b0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.o.h(this) ? this.M.t().a(this.b0) : this.M.r().a(this.b0);
    }

    public int getBoxStrokeColor() {
        return this.n0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.B0;
    }

    public int getBoxStrokeWidth() {
        return this.S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.T;
    }

    public int getCounterMaxLength() {
        return this.m;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.l && this.n && (textView = this.p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.A;
    }

    public ColorStateList getCounterTextColor() {
        return this.z;
    }

    public ColorStateList getCursorColor() {
        return this.B;
    }

    public ColorStateList getCursorErrorColor() {
        return this.C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.j0;
    }

    public EditText getEditText() {
        return this.e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.c.l();
    }

    public Drawable getEndIconDrawable() {
        return this.c.n();
    }

    public int getEndIconMinSize() {
        return this.c.o();
    }

    public int getEndIconMode() {
        return this.c.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.q();
    }

    CheckableImageButton getEndIconView() {
        return this.c.r();
    }

    public CharSequence getError() {
        if (this.k.A()) {
            return this.k.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.k.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.k.o();
    }

    public int getErrorCurrentTextColors() {
        return this.k.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.c.s();
    }

    public CharSequence getHelperText() {
        if (this.k.B()) {
            return this.k.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.k.u();
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.J0.r();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.J0.w();
    }

    public int getHintMaxLines() {
        return this.J0.A();
    }

    public ColorStateList getHintTextColor() {
        return this.k0;
    }

    public f getLengthCounter() {
        return this.o;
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
        return this.c.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.b.b();
    }

    public TextView getPrefixTextView() {
        return this.b.d();
    }

    public pa0.n getShapeAppearanceModel() {
        return this.M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.b.e();
    }

    public Drawable getStartIconDrawable() {
        return this.b.f();
    }

    public int getStartIconMinSize() {
        return this.b.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.b.h();
    }

    public CharSequence getSuffixText() {
        return this.c.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.c.x();
    }

    public TextView getSuffixTextView() {
        return this.c.z();
    }

    public Typeface getTypeface() {
        return this.c0;
    }

    public void j(g gVar) {
        this.f0.add(gVar);
        if (this.e != null) {
            gVar.a(this);
        }
    }

    void l0(Editable editable) {
        int iA = this.o.a(editable);
        boolean z = this.n;
        int i = this.m;
        if (i == -1) {
            this.p.setText(String.valueOf(iA));
            this.p.setContentDescription(null);
            this.n = false;
        } else {
            this.n = iA > i;
            m0(getContext(), this.p, iA, this.m, this.n);
            if (z != this.n) {
                n0();
            }
            this.p.setText(r4.a.c().j(getContext().getString(z90.k.d, Integer.valueOf(iA), Integer.valueOf(this.m))));
        }
        if (this.e == null || z == this.n) {
            return;
        }
        w0(false);
        C0();
        q0();
    }

    void m(float f2) {
        if (this.J0.H() == f2) {
            return;
        }
        if (this.M0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.M0 = valueAnimator;
            valueAnimator.setInterpolator(ka0.h.g(getContext(), z90.c.S, aa0.a.b));
            this.M0.setDuration(ka0.h.f(getContext(), z90.c.L, 167));
            this.M0.addUpdateListener(new d());
        }
        this.M0.setFloatValues(this.J0.H(), f2);
        this.M0.start();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.J0.Z(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.P0 = false;
        boolean zU0 = u0();
        boolean zP0 = p0();
        if (zU0 || zP0) {
            this.e.post(new Runnable() { // from class: com.google.android.material.textfield.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.W;
            com.google.android.material.internal.c.a(this, editText, rect);
            i0(rect);
            if (this.D) {
                this.J0.A0(this.e.getTextSize());
                int gravity = this.e.getGravity();
                this.J0.m0((gravity & (-113)) | 48);
                this.J0.z0(gravity);
                this.J0.g0(s(rect));
                this.J0.t0(v(rect));
                this.J0.b0();
                if (!C() || this.I0) {
                    return;
                }
                W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.P0) {
            this.c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.P0 = true;
        }
        y0();
        this.c.x0();
        if (R()) {
            return;
        }
        j0((this.e.getMeasuredWidth() - this.e.getCompoundPaddingLeft()) - this.e.getCompoundPaddingRight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setError(savedState.c);
        if (savedState.d) {
            post(new c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.N) {
            float fA = this.M.r().a(this.b0);
            float fA2 = this.M.t().a(this.b0);
            pa0.n nVarM = pa0.n.a().C(this.M.s()).G(this.M.q()).u(this.M.k()).y(this.M.i()).D(fA2).H(fA).v(this.M.l().a(this.b0)).z(this.M.j().a(this.b0)).m();
            this.N = z;
            setShapeAppearanceModel(nVarM);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.textfield.TextInputLayout$SavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        if (d0()) {
            savedState.c = getError();
        }
        savedState.d = this.c.E();
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean p0() {
        boolean z;
        if (this.e == null) {
            return false;
        }
        boolean z2 = true;
        if (f0()) {
            int measuredWidth = this.b.getMeasuredWidth() - this.e.getPaddingLeft();
            if (this.d0 == null || this.e0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.d0 = colorDrawable;
                this.e0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.e.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.d0;
            if (drawable != drawable2) {
                this.e.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.d0 != null) {
            Drawable[] compoundDrawablesRelative2 = this.e.getCompoundDrawablesRelative();
            this.e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.d0 = null;
            z = true;
        } else {
            z = false;
        }
        if (e0()) {
            int measuredWidth2 = this.c.z().getMeasuredWidth() - this.e.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.c.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams()).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.e.getCompoundDrawablesRelative();
            Drawable drawable3 = this.g0;
            if (drawable3 != null && this.h0 != measuredWidth2) {
                this.h0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.g0, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.g0 = colorDrawable2;
                this.h0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.g0;
            if (drawable4 != drawable5) {
                this.i0 = drawable4;
                this.e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.g0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.g0) {
                this.e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.i0, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.g0 = null;
            return z2;
        }
        return z;
    }

    void q0() {
        Drawable background;
        TextView textView;
        EditText editText = this.e;
        if (editText == null || this.P != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.s.a(background)) {
            background = background.mutate();
        }
        if (d0()) {
            background.setColorFilter(androidx.appcompat.widget.e.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.n && (textView = this.p) != null) {
            background.setColorFilter(androidx.appcompat.widget.e.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            j4.a.c(background);
            this.e.refreshDrawableState();
        }
    }

    void s0() {
        EditText editText = this.e;
        if (editText == null || this.G == null) {
            return;
        }
        if ((this.J || editText.getBackground() == null) && this.P != 0) {
            r0();
            this.J = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.V != i) {
            this.V = i;
            this.C0 = i;
            this.E0 = i;
            this.F0 = i;
            n();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(androidx.core.content.a.getColor(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.C0 = defaultColor;
        this.V = defaultColor;
        this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        n();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.P) {
            return;
        }
        this.P = i;
        if (this.e != null) {
            V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.Q = i;
    }

    public void setBoxCornerFamily(int i) {
        this.M = this.M.w().B(i, this.M.r()).F(i, this.M.t()).t(i, this.M.j()).x(i, this.M.l()).m();
        n();
    }

    public void setBoxStrokeColor(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            C0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.l0 = colorStateList.getDefaultColor();
            this.G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.m0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.n0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.n0 != colorStateList.getDefaultColor()) {
            this.n0 = colorStateList.getDefaultColor();
        }
        C0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            C0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.S = i;
        C0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.T = i;
        C0();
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
                this.p = appCompatTextView;
                appCompatTextView.setId(z90.g.P);
                Typeface typeface = this.c0;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                this.k.e(this.p, 2);
                ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(z90.e.H0));
                n0();
                k0();
            } else {
                this.k.C(this.p, 2);
                this.p = null;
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
                k0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.q != i) {
            this.q = i;
            n0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            n0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.r != i) {
            this.r = i;
            n0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            n0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            o0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (S()) {
                o0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.j0 = colorStateList;
        this.k0 = colorStateList;
        if (this.e != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Y(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.c.N(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.c.O(z);
    }

    public void setEndIconContentDescription(int i) {
        this.c.P(i);
    }

    public void setEndIconDrawable(int i) {
        this.c.R(i);
    }

    public void setEndIconMinSize(int i) {
        this.c.T(i);
    }

    public void setEndIconMode(int i) {
        this.c.U(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.c.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.c.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.c.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.c.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.c.Z(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.c.a0(z);
    }

    public void setError(CharSequence charSequence) {
        if (!this.k.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.k.w();
        } else {
            this.k.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.k.E(i);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.k.F(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.k.G(z);
    }

    public void setErrorIconDrawable(int i) {
        this.c.b0(i);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.c.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.c.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.c.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.c.g0(mode);
    }

    public void setErrorTextAppearance(int i) {
        this.k.H(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.k.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.K0 != z) {
            this.K0 = z;
            w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (P()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!P()) {
                setHelperTextEnabled(true);
            }
            this.k.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.k.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.k.K(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.k.J(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.L0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.D) {
            this.D = z;
            if (z) {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.e != null) {
                v0();
            }
        }
    }

    public void setHintMaxLines(int i) {
        this.J0.i0(i);
        this.J0.v0(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        this.J0.j0(i);
        this.k0 = this.J0.p();
        if (this.e != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.k0 != colorStateList) {
            if (this.j0 == null) {
                this.J0.l0(colorStateList);
            }
            this.k0 = colorStateList;
            if (this.e != null) {
                w0(false);
            }
        }
    }

    public void setLengthCounter(f fVar) {
        this.o = fVar;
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
        this.c.i0(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        this.c.k0(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.c.m0(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.c.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.c.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.u == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.u = appCompatTextView;
            appCompatTextView.setId(z90.g.S);
            this.u.setImportantForAccessibility(1);
            this.u.setAccessibilityLiveRegion(1);
            androidx.transition.c cVarB = B();
            this.x = cVarB;
            cVarB.u0(67L);
            this.y = B();
            setPlaceholderTextAppearance(this.w);
            setPlaceholderTextColor(this.v);
            q0.l0(this.u, new b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.w = i;
        TextView textView = this.u;
        if (textView != null) {
            androidx.core.widget.i.l(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            TextView textView = this.u;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.b.n(charSequence);
    }

    public void setPrefixTextAppearance(int i) {
        this.b.o(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.b.p(colorStateList);
    }

    public void setShapeAppearanceModel(pa0.n nVar) {
        pa0.i iVar = this.G;
        if (iVar == null || iVar.K() == nVar) {
            return;
        }
        this.M = nVar;
        n();
    }

    public void setStartIconCheckable(boolean z) {
        this.b.q(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        this.b.t(i);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.b.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.b.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.b.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.b.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.b.y(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.b.z(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.c.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i) {
        this.c.q0(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.c.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.e;
        if (editText != null) {
            q0.l0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.c0) {
            this.c0 = typeface;
            this.J0.R0(typeface);
            this.k.N(typeface);
            TextView textView = this.p;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void w0(boolean z) {
        x0(z, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2 = Q0;
        super(ra0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = new t(this);
        this.o = new f() { // from class: com.google.android.material.textfield.y
            @Override // com.google.android.material.textfield.TextInputLayout.f
            public final int a(Editable editable) {
                return TextInputLayout.c(editable);
            }
        };
        this.W = new Rect();
        this.a0 = new Rect();
        this.b0 = new RectF();
        this.f0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.J0 = aVar;
        this.P0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = aa0.a.a;
        aVar.P0(timeInterpolator);
        aVar.K0(timeInterpolator);
        aVar.m0(8388659);
        h0 h0VarJ = com.google.android.material.internal.l.j(context2, attributeSet, z90.m.b8, i, i2, new int[]{z90.m.y8, z90.m.w8, z90.m.Q8, z90.m.V8, z90.m.a9});
        StartCompoundLayout startCompoundLayout = new StartCompoundLayout(this, h0VarJ);
        this.b = startCompoundLayout;
        this.D = h0VarJ.a(z90.m.Y8, true);
        setHint(h0VarJ.p(z90.m.g8));
        this.L0 = h0VarJ.a(z90.m.X8, true);
        this.K0 = h0VarJ.a(z90.m.S8, true);
        if (h0VarJ.s(z90.m.i8)) {
            setMinEms(h0VarJ.k(z90.m.i8, -1));
        } else if (h0VarJ.s(z90.m.f8)) {
            setMinWidth(h0VarJ.f(z90.m.f8, -1));
        }
        if (h0VarJ.s(z90.m.h8)) {
            setMaxEms(h0VarJ.k(z90.m.h8, -1));
        } else if (h0VarJ.s(z90.m.e8)) {
            setMaxWidth(h0VarJ.f(z90.m.e8, -1));
        }
        this.M = pa0.n.e(context2, attributeSet, i, i2).m();
        this.O = context2.getResources().getDimensionPixelOffset(z90.e.E0);
        this.Q = h0VarJ.e(z90.m.l8, 0);
        this.d = getResources().getDimensionPixelSize(z90.e.y);
        this.S = h0VarJ.f(z90.m.s8, context2.getResources().getDimensionPixelSize(z90.e.F0));
        this.T = h0VarJ.f(z90.m.t8, context2.getResources().getDimensionPixelSize(z90.e.G0));
        this.R = this.S;
        float fD = h0VarJ.d(z90.m.p8, -1.0f);
        float fD2 = h0VarJ.d(z90.m.o8, -1.0f);
        float fD3 = h0VarJ.d(z90.m.m8, -1.0f);
        float fD4 = h0VarJ.d(z90.m.n8, -1.0f);
        pa0.n.b bVarW = this.M.w();
        if (fD >= 0.0f) {
            bVarW.D(fD);
        }
        if (fD2 >= 0.0f) {
            bVarW.H(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarW.z(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarW.v(fD4);
        }
        this.M = bVarW.m();
        ColorStateList colorStateListB = ma0.c.b(context2, h0VarJ, z90.m.j8);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.C0 = defaultColor;
            this.V = defaultColor;
            if (colorStateListB.isStateful()) {
                this.D0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.E0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.F0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.E0 = this.C0;
                ColorStateList colorStateListA = j.a.a(context2, z90.d.l);
                this.D0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.F0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.V = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
            this.F0 = 0;
        }
        if (h0VarJ.s(z90.m.d8)) {
            ColorStateList colorStateListC = h0VarJ.c(z90.m.d8);
            this.k0 = colorStateListC;
            this.j0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = ma0.c.b(context2, h0VarJ, z90.m.q8);
        this.n0 = h0VarJ.b(z90.m.q8, 0);
        this.l0 = androidx.core.content.a.getColor(context2, z90.d.m);
        this.G0 = androidx.core.content.a.getColor(context2, z90.d.n);
        this.m0 = androidx.core.content.a.getColor(context2, z90.d.o);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (h0VarJ.s(z90.m.r8)) {
            setBoxStrokeErrorColor(ma0.c.b(context2, h0VarJ, z90.m.r8));
        }
        if (h0VarJ.n(z90.m.a9, -1) != -1) {
            setHintTextAppearance(h0VarJ.n(z90.m.a9, 0));
        }
        this.B = h0VarJ.c(z90.m.A8);
        this.C = h0VarJ.c(z90.m.B8);
        int iN = h0VarJ.n(z90.m.Q8, 0);
        CharSequence charSequenceP = h0VarJ.p(z90.m.L8);
        int iK = h0VarJ.k(z90.m.K8, 1);
        boolean zA = h0VarJ.a(z90.m.M8, false);
        int iN2 = h0VarJ.n(z90.m.V8, 0);
        boolean zA2 = h0VarJ.a(z90.m.U8, false);
        CharSequence charSequenceP2 = h0VarJ.p(z90.m.T8);
        int iN3 = h0VarJ.n(z90.m.i9, 0);
        CharSequence charSequenceP3 = h0VarJ.p(z90.m.h9);
        boolean zA3 = h0VarJ.a(z90.m.u8, false);
        setCounterMaxLength(h0VarJ.k(z90.m.v8, -1));
        this.r = h0VarJ.n(z90.m.y8, 0);
        this.q = h0VarJ.n(z90.m.w8, 0);
        setBoxBackgroundMode(h0VarJ.k(z90.m.k8, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.q);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.r);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        if (h0VarJ.s(z90.m.R8)) {
            setErrorTextColor(h0VarJ.c(z90.m.R8));
        }
        if (h0VarJ.s(z90.m.W8)) {
            setHelperTextColor(h0VarJ.c(z90.m.W8));
        }
        if (h0VarJ.s(z90.m.b9)) {
            setHintTextColor(h0VarJ.c(z90.m.b9));
        }
        if (h0VarJ.s(z90.m.z8)) {
            setCounterTextColor(h0VarJ.c(z90.m.z8));
        }
        if (h0VarJ.s(z90.m.x8)) {
            setCounterOverflowTextColor(h0VarJ.c(z90.m.x8));
        }
        if (h0VarJ.s(z90.m.j9)) {
            setPlaceholderTextColor(h0VarJ.c(z90.m.j9));
        }
        EndCompoundLayout endCompoundLayout = new EndCompoundLayout(this, h0VarJ);
        this.c = endCompoundLayout;
        boolean zA4 = h0VarJ.a(z90.m.c8, true);
        setHintMaxLines(h0VarJ.k(z90.m.Z8, 1));
        h0VarJ.x();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
        frameLayout.addView(startCompoundLayout);
        frameLayout.addView(endCompoundLayout);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.c.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.c.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.c.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.c.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.c.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.b.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.b.s(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
