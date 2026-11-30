package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.fragment.app.m0;
import com.google.android.material.internal.CheckableImageButton;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Instrumented
public class i extends androidx.fragment.app.l implements TraceFieldInterface {
    static final Object F = "CONFIRM_BUTTON_TAG";
    static final Object G = "CANCEL_BUTTON_TAG";
    static final Object H = "TOGGLE_BUTTON_TAG";
    private Button A;
    private boolean B;
    private CharSequence C;
    private CharSequence D;
    public Trace E;
    private final LinkedHashSet<j<Object>> a = new LinkedHashSet<>();
    private final LinkedHashSet<View.OnClickListener> b = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnCancelListener> c = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> d = new LinkedHashSet<>();
    private int e;
    private DateSelector<Object> f;
    private o g;
    private CalendarConstraints h;
    private DayViewDecorator i;
    private e<Object> j;
    private int k;
    private CharSequence l;
    private boolean m;
    private int n;
    private int o;
    private CharSequence p;
    private int q;
    private CharSequence r;
    private int s;
    private CharSequence t;
    private int u;
    private CharSequence v;
    private TextView w;
    private TextView x;
    private CheckableImageButton y;
    private pa0.i z;

    class a implements c0 {
        final /* synthetic */ int a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(int i, View view, int i2, int i3, int i4) {
            this.a = i;
            this.b = view;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public k1 b(View view, k1 k1Var) {
            i4.e eVarG = k1Var.g(k1.r.i());
            if (this.a >= 0) {
                this.b.getLayoutParams().height = this.a + eVarG.b;
                View view2 = this.b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.b;
            view3.setPadding(this.c + eVarG.a, this.d + eVarG.b, this.e + eVarG.c, view3.getPaddingBottom());
            return k1Var;
        }
    }

    class b extends n {
        b() {
        }

        @Override // com.google.android.material.datepicker.n
        public void a(Object obj) {
            i iVar = i.this;
            iVar.J2(iVar.x2());
            i.this.A.setEnabled(i.this.u2().j0());
        }
    }

    private int A2(Context context) {
        int i = this.e;
        return i != 0 ? i : u2().A(context);
    }

    private void B2(Context context) {
        this.y.setTag(H);
        this.y.setImageDrawable(s2(context));
        this.y.setChecked(this.n != 0);
        q0.l0(this.y, (androidx.core.view.a) null);
        L2(this.y);
        this.y.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.p2(this.a, view);
            }
        });
    }

    static boolean C2(Context context) {
        return H2(context, R.attr.windowFullscreen);
    }

    private boolean D2() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean E2(Context context) {
        return H2(context, z90.c.W);
    }

    static boolean H2(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ma0.b.f(context, z90.c.B, e.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    private void I2() {
        int iA2 = A2(requireContext());
        e<Object> eVarI2 = e.I2(u2(), iA2, this.h, this.i);
        this.j = eVarI2;
        o oVarR2 = eVarI2;
        if (this.n == 1) {
            oVarR2 = k.r2(u2(), iA2, this.h);
        }
        this.g = oVarR2;
        K2();
        J2(x2());
        m0 m0VarR = getChildFragmentManager().r();
        m0VarR.v(z90.g.z, this.g);
        m0VarR.m();
        this.g.p2(new b());
    }

    private void K2() {
        this.w.setText((this.n == 1 && D2()) ? this.D : this.C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L2(CheckableImageButton checkableImageButton) {
        this.y.setContentDescription(this.n == 1 ? checkableImageButton.getContext().getString(z90.k.z) : checkableImageButton.getContext().getString(z90.k.B));
    }

    public static /* synthetic */ void p2(i iVar, View view) {
        iVar.A.setEnabled(iVar.u2().j0());
        iVar.y.toggle();
        iVar.n = iVar.n == 1 ? 0 : 1;
        iVar.L2(iVar.y);
        iVar.I2();
    }

    private static Drawable s2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, j.a.b(context, z90.f.e));
        stateListDrawable.addState(new int[0], j.a.b(context, z90.f.f));
        return stateListDrawable;
    }

    private void t2(Window window) {
        if (this.B) {
            return;
        }
        View viewFindViewById = requireView().findViewById(z90.g.i);
        com.google.android.material.internal.d.a(window, true, com.google.android.material.internal.o.d(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        q0.y0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.B = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector<Object> u2() {
        if (this.f == null) {
            this.f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f;
    }

    private static CharSequence v2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String w2() {
        return u2().j1(requireContext());
    }

    private static int y2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(z90.e.d0);
        int i = Month.e().d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(z90.e.f0) * i) + ((i - 1) * resources.getDimensionPixelOffset(z90.e.i0));
    }

    public void F2(View view) {
        Iterator<View.OnClickListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        dismiss();
    }

    public void G2(View view) {
        Iterator<j<Object>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(z2());
        }
        dismiss();
    }

    void J2(String str) {
        this.x.setContentDescription(w2());
        this.x.setText(str);
    }

    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("MaterialDatePicker");
        try {
            TraceMachine.enterMethod(this.E, "MaterialDatePicker#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MaterialDatePicker#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.i = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.n = bundle.getInt("INPUT_MODE_KEY");
        this.o = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.p = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.r = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.s = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.t = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.u = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.v = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.l;
        if (text == null) {
            text = requireContext().getResources().getText(this.k);
        }
        this.C = text;
        this.D = v2(text);
        TraceMachine.exitMethod();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), A2(requireContext()));
        Context context = dialog.getContext();
        this.m = C2(context);
        this.z = new pa0.i(context, (AttributeSet) null, z90.c.B, z90.l.F);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, z90.m.p4, z90.c.B, z90.l.F);
        int color = typedArrayObtainStyledAttributes.getColor(z90.m.q4, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.z.W(context);
        this.z.i0(ColorStateList.valueOf(color));
        this.z.h0(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.E, "MaterialDatePicker#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MaterialDatePicker#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(this.m ? z90.i.y : z90.i.x, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.i;
        if (dayViewDecorator != null) {
            dayViewDecorator.i(context);
        }
        if (this.m) {
            viewInflate.findViewById(z90.g.z).setLayoutParams(new LinearLayout.LayoutParams(y2(context), -2));
        } else {
            viewInflate.findViewById(z90.g.A).setLayoutParams(new LinearLayout.LayoutParams(y2(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(z90.g.G);
        this.x = textView;
        textView.setAccessibilityLiveRegion(1);
        this.y = (CheckableImageButton) viewInflate.findViewById(z90.g.H);
        this.w = (TextView) viewInflate.findViewById(z90.g.I);
        B2(context);
        this.A = (Button) viewInflate.findViewById(z90.g.d);
        if (u2().j0()) {
            this.A.setEnabled(true);
        } else {
            this.A.setEnabled(false);
        }
        this.A.setTag(F);
        CharSequence charSequence = this.p;
        if (charSequence != null) {
            this.A.setText(charSequence);
        } else {
            int i = this.o;
            if (i != 0) {
                this.A.setText(i);
            }
        }
        CharSequence charSequence2 = this.r;
        if (charSequence2 != null) {
            this.A.setContentDescription(charSequence2);
        } else if (this.q != 0) {
            this.A.setContentDescription(getContext().getResources().getText(this.q));
        }
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.G2(view);
            }
        });
        Button button = (Button) viewInflate.findViewById(z90.g.a);
        button.setTag(G);
        CharSequence charSequence3 = this.t;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i2 = this.s;
            if (i2 != 0) {
                button.setText(i2);
            }
        }
        CharSequence charSequence4 = this.v;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.u != 0) {
            button.setContentDescription(getContext().getResources().getText(this.u));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.F2(view);
            }
        });
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.h);
        e<Object> eVar = this.j;
        Month monthE2 = eVar == null ? null : eVar.E2();
        if (monthE2 != null) {
            bVar.b(monthE2.f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.i);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.l);
        bundle.putInt("INPUT_MODE_KEY", this.n);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.o);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.p);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.r);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.s);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.t);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.u);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.v);
    }

    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.z);
            t2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(z90.e.h0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.z, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ga0.a(requireDialog(), rect));
        }
        I2();
    }

    public void onStop() {
        this.g.q2();
        super.onStop();
    }

    public String x2() {
        return u2().B1(getContext());
    }

    public final Object z2() {
        return u2().t0();
    }
}
