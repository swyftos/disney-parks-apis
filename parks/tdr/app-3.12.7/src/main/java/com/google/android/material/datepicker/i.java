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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i<S> extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    static final Object f30951X = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    static final Object f30952Y = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    static final Object f30953Z = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CharSequence f30954A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f30955B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f30956C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f30957D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private CharSequence f30958E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f30959F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f30960G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private TextView f30961H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private CheckableImageButton f30962I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p189o5.g f30963J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Button f30964V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f30965W;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final LinkedHashSet<j<? super S>> f30966q = new LinkedHashSet<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f30967r = new LinkedHashSet<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f30968s = new LinkedHashSet<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f30969t = new LinkedHashSet<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f30970u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f30971v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p<S> f30972w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.material.datepicker.a f30973x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private h<S> f30974y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f30975z;

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.f30966q.iterator();
            while (it.hasNext()) {
                ((j) it.next()).a(i.this.e0());
            }
            i.this.w();
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.f30967r.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            i.this.w();
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class c implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f30978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f30979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f30980c;

        c(int i10, View view, int i11) {
            this.f30978a = i10;
            this.f30979b = view;
            this.f30980c = i11;
        }

        @Override // p159m0.G
        public f0 a(View view, f0 f0Var) {
            int i10 = f0Var.f(f0.k.e()).f22482b;
            if (this.f30978a >= 0) {
                this.f30979b.getLayoutParams().height = this.f30978a + i10;
                View view2 = this.f30979b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f30979b;
            view3.setPadding(view3.getPaddingLeft(), this.f30980c + i10, this.f30979b.getPaddingRight(), this.f30979b.getPaddingBottom());
            return f0Var;
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class d extends o<S> {
        d() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s10) {
            i.this.n0();
            i.this.f30964V.setEnabled(i.this.b0().O());
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.f30964V.setEnabled(i.this.b0().O());
            i.this.f30962I.toggle();
            i iVar = i.this;
            iVar.o0(iVar.f30962I);
            i.this.m0();
        }
    }

    private static Drawable Y(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, p053e.a.b(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], p053e.a.b(context, R$drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void Z(Window window) {
        if (this.f30965W) {
            return;
        }
        View viewFindViewById = requireView().findViewById(R$id.fullscreen_header);
        com.google.android.material.internal.d.a(window, true, com.google.android.material.internal.o.c(viewFindViewById), null);
        Q.y0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f30965W = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.datepicker.d<S> b0() {
        if (this.f30971v == null) {
            this.f30971v = (com.google.android.material.datepicker.d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f30971v;
    }

    private static int d0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        int i10 = l.m().f30991d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding));
    }

    private int f0(Context context) {
        int i10 = this.f30970u;
        return i10 != 0 ? i10 : b0().v(context);
    }

    private void g0(Context context) {
        this.f30962I.setTag(f30953Z);
        this.f30962I.setImageDrawable(Y(context));
        this.f30962I.setChecked(this.f30956C != 0);
        Q.k0(this.f30962I, null);
        o0(this.f30962I);
        this.f30962I.setOnClickListener(new e());
    }

    static boolean h0(Context context) {
        return l0(context, R.attr.windowFullscreen);
    }

    static boolean i0(Context context) {
        return l0(context, R$attr.nestedScrollable);
    }

    static boolean l0(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p151l5.b.d(context, R$attr.materialCalendarStyle, h.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        int iF0 = f0(requireContext());
        this.f30974y = h.M(b0(), iF0, this.f30973x);
        this.f30972w = this.f30962I.isChecked() ? k.v(b0(), iF0, this.f30973x) : this.f30974y;
        n0();
        androidx.fragment.app.Q qR = getChildFragmentManager().r();
        qR.p(R$id.mtrl_calendar_frame, this.f30972w);
        qR.k();
        this.f30972w.t(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        String strC0 = c0();
        this.f30961H.setContentDescription(String.format(getString(R$string.mtrl_picker_announce_current_selection), strC0));
        this.f30961H.setText(strC0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(CheckableImageButton checkableImageButton) {
        this.f30962I.setContentDescription(this.f30962I.isChecked() ? checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public final Dialog C(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), f0(requireContext()));
        Context context = dialog.getContext();
        this.f30955B = h0(context);
        int iD = p151l5.b.d(context, R$attr.colorSurface, i.class.getCanonicalName());
        p189o5.g gVar = new p189o5.g(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        this.f30963J = gVar;
        gVar.O(context);
        this.f30963J.Z(ColorStateList.valueOf(iD));
        this.f30963J.Y(Q.t(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public String c0() {
        return b0().C(getContext());
    }

    public final S e0() {
        return b0().R();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f30968s.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f30970u = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f30971v = (com.google.android.material.datepicker.d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f30973x = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f30975z = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f30954A = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f30956C = bundle.getInt("INPUT_MODE_KEY");
        this.f30957D = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f30958E = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f30959F = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f30960G = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f30955B ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f30955B) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(d0(context), -2));
        } else {
            viewInflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(d0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.f30961H = textView;
        Q.m0(textView, 1);
        this.f30962I = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        CharSequence charSequence = this.f30954A;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f30975z);
        }
        g0(context);
        this.f30964V = (Button) viewInflate.findViewById(R$id.confirm_button);
        if (b0().O()) {
            this.f30964V.setEnabled(true);
        } else {
            this.f30964V.setEnabled(false);
        }
        this.f30964V.setTag(f30951X);
        CharSequence charSequence2 = this.f30958E;
        if (charSequence2 != null) {
            this.f30964V.setText(charSequence2);
        } else {
            int i10 = this.f30957D;
            if (i10 != 0) {
                this.f30964V.setText(i10);
            }
        }
        this.f30964V.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R$id.cancel_button);
        button.setTag(f30952Y);
        CharSequence charSequence3 = this.f30960G;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f30959F;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f30969t.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f30970u);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f30971v);
        com.google.android.material.datepicker.a.b bVar = new com.google.android.material.datepicker.a.b(this.f30973x);
        if (this.f30974y.H() != null) {
            bVar.b(this.f30974y.H().f30993f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f30975z);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f30954A);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f30957D);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f30958E);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f30959F);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f30960G);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = G().getWindow();
        if (this.f30955B) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f30963J);
            Z(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f30963J, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new p059e5.a(G(), rect));
        }
        m0();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onStop() {
        this.f30972w.u();
        super.onStop();
    }
}
