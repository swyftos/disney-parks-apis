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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.fragment.app.n0;
import com.google.android.material.internal.CheckableImageButton;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes30.dex */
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
    private gb0.i z;

    class a implements d0 {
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

        public l1 a(View view, l1 l1Var) {
            m4.e eVarG = l1Var.g(l1.r.i());
            if (this.a >= 0) {
                this.b.getLayoutParams().height = this.a + eVarG.b;
                View view2 = this.b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.b;
            view3.setPadding(this.c + eVarG.a, this.d + eVarG.b, this.e + eVarG.c, view3.getPaddingBottom());
            return l1Var;
        }
    }

    class b extends n {
        b() {
        }

        @Override // com.google.android.material.datepicker.n
        public void a(Object obj) {
            i iVar = i.this;
            iVar.C0(iVar.q0());
            i.this.A.setEnabled(i.this.o0().m0());
        }
    }

    static boolean A0(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(db0.b.f(context, qa0.c.materialCalendarStyle, e.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    private void B0() {
        int iT0 = t0(requireContext());
        e<Object> eVarC0 = e.C0(o0(), iT0, this.h, this.i);
        this.j = eVarC0;
        o oVarK0 = eVarC0;
        if (this.n == 1) {
            oVarK0 = k.k0(o0(), iT0, this.h);
        }
        this.g = oVarK0;
        D0();
        C0(q0());
        n0 n0VarR = getChildFragmentManager().r();
        n0VarR.v(qa0.g.mtrl_calendar_frame, this.g);
        n0VarR.m();
        this.g.h0(new b());
    }

    private void D0() {
        this.w.setText((this.n == 1 && w0()) ? this.D : this.C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void E0(CheckableImageButton checkableImageButton) {
        this.y.setContentDescription(this.n == 1 ? checkableImageButton.getContext().getString(qa0.k.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(qa0.k.mtrl_picker_toggle_to_text_input_mode));
    }

    private String getHeaderContentDescription() {
        return o0().g1(requireContext());
    }

    public static /* synthetic */ void h0(i iVar, View view) {
        iVar.A.setEnabled(iVar.o0().m0());
        iVar.y.toggle();
        iVar.n = iVar.n == 1 ? 0 : 1;
        iVar.E0(iVar.y);
        iVar.B0();
    }

    private static Drawable l0(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, j.a.b(context, qa0.f.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], j.a.b(context, qa0.f.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void m0(Window window) {
        if (this.B) {
            return;
        }
        View viewFindViewById = requireView().findViewById(qa0.g.fullscreen_header);
        com.google.android.material.internal.d.a(window, true, com.google.android.material.internal.o.e(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        r0.A0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.B = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector<Object> o0() {
        if (this.f == null) {
            this.f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f;
    }

    private static CharSequence p0(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private static int r0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_content_padding);
        int i = Month.e().d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(qa0.e.mtrl_calendar_day_width) * i) + ((i - 1) * resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_month_horizontal_padding));
    }

    private int t0(Context context) {
        int i = this.e;
        return i != 0 ? i : o0().E(context);
    }

    private void u0(Context context) {
        this.y.setTag(H);
        this.y.setImageDrawable(l0(context));
        this.y.setChecked(this.n != 0);
        r0.n0(this.y, (androidx.core.view.a) null);
        E0(this.y);
        this.y.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.h0(this.a, view);
            }
        });
    }

    static boolean v0(Context context) {
        return A0(context, R.attr.windowFullscreen);
    }

    private boolean w0() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean x0(Context context) {
        return A0(context, qa0.c.nestedScrollable);
    }

    void C0(String str) {
        this.x.setContentDescription(getHeaderContentDescription());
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
        this.D = p0(text);
        TraceMachine.exitMethod();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), t0(requireContext()));
        Context context = dialog.getContext();
        this.m = v0(context);
        this.z = new gb0.i(context, null, qa0.c.materialCalendarStyle, qa0.l.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, qa0.m.MaterialCalendar, qa0.c.materialCalendarStyle, qa0.l.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(qa0.m.MaterialCalendar_backgroundTint, 0);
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
        View viewInflate = layoutInflater.inflate(this.m ? qa0.i.mtrl_picker_fullscreen : qa0.i.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.i;
        if (dayViewDecorator != null) {
            dayViewDecorator.h(context);
        }
        if (this.m) {
            viewInflate.findViewById(qa0.g.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(r0(context), -2));
        } else {
            viewInflate.findViewById(qa0.g.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(r0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(qa0.g.mtrl_picker_header_selection_text);
        this.x = textView;
        textView.setAccessibilityLiveRegion(1);
        this.y = (CheckableImageButton) viewInflate.findViewById(qa0.g.mtrl_picker_header_toggle);
        this.w = (TextView) viewInflate.findViewById(qa0.g.mtrl_picker_title_text);
        u0(context);
        this.A = (Button) viewInflate.findViewById(qa0.g.confirm_button);
        if (o0().m0()) {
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
                this.a.z0(view);
            }
        });
        Button button = (Button) viewInflate.findViewById(qa0.g.cancel_button);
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
                this.a.y0(view);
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
        Month monthY0 = eVar == null ? null : eVar.y0();
        if (monthY0 != null) {
            bVar.b(monthY0.f);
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
            m0(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(qa0.e.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.z, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new xa0.a(requireDialog(), rect));
        }
        B0();
    }

    public void onStop() {
        this.g.j0();
        super.onStop();
    }

    public String q0() {
        return o0().u1(getContext());
    }

    public final Object s0() {
        return o0().u0();
    }

    public void y0(View view) {
        Iterator<View.OnClickListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        dismiss();
    }

    public void z0(View view) {
        Iterator<j<Object>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(s0());
        }
        dismiss();
    }
}
