package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSpinner.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2271z extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    private static final int[] f16495i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2251e f16496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f16497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J f16498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f16499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f16501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f16502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f16503h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$a */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class a extends J {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ h f16504j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f16504j = hVar;
        }

        @Override // androidx.appcompat.widget.J
        public androidx.appcompat.view.menu.p b() {
            return this.f16504j;
        }

        @Override // androidx.appcompat.widget.J
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (C2271z.this.getInternalPopup().a()) {
                return true;
            }
            C2271z.this.b();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$b */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!C2271z.this.getInternalPopup().a()) {
                C2271z.this.b();
            }
            ViewTreeObserver viewTreeObserver = C2271z.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$c */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static final class c {
        static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$d */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static final class d {
        static int a(View view) {
            return view.getTextAlignment();
        }

        static int b(View view) {
            return view.getTextDirection();
        }

        static void c(View view, int i10) {
            view.setTextAlignment(i10);
        }

        static void d(View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$e */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static final class e {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (p146l0.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$f */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class f implements j, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.app.b f16507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f16508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f16509c;

        f() {
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public boolean a() {
            androidx.appcompat.app.b bVar = this.f16507a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f16507a;
            if (bVar != null) {
                bVar.dismiss();
                this.f16507a = null;
            }
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void f(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public CharSequence g() {
            return this.f16509c;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public Drawable h() {
            return null;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void i(CharSequence charSequence) {
            this.f16509c = charSequence;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void j(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void k(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void l(int i10, int i11) {
            if (this.f16508b == null) {
                return;
            }
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(C2271z.this.getPopupContext());
            CharSequence charSequence = this.f16509c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.b bVarCreate = aVar.g(this.f16508b, C2271z.this.getSelectedItemPosition(), this).create();
            this.f16507a = bVarCreate;
            ListView listViewI = bVarCreate.i();
            d.d(listViewI, i10);
            d.c(listViewI, i11);
            this.f16507a.show();
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public int m() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void n(ListAdapter listAdapter) {
            this.f16508b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C2271z.this.setSelection(i10);
            if (C2271z.this.getOnItemClickListener() != null) {
                C2271z.this.performItemClick(null, i10, this.f16508b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$g */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static class g implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f16511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f16512b;

        public g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f16511a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f16512b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof U) {
                    U u10 = (U) spinnerAdapter;
                    if (u10.getDropDownViewTheme() == null) {
                        u10.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f16512b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f16512b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f16511a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$h */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class h extends K implements j {

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private CharSequence f16513G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        ListAdapter f16514H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final Rect f16515I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f16516J;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2271z f16518a;

            a(C2271z c2271z) {
                this.f16518a = c2271z;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                C2271z.this.setSelection(i10);
                if (C2271z.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    C2271z.this.performItemClick(view, i10, hVar.f16514H.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$b */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.U(C2271z.this)) {
                    h.this.dismiss();
                } else {
                    h.this.S();
                    h.super.c();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$c */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f16521a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f16521a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C2271z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f16521a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f16515I = new Rect();
            D(C2271z.this);
            J(true);
            O(0);
            L(new a(C2271z.this));
        }

        void S() {
            int i10;
            Drawable drawableH = h();
            if (drawableH != null) {
                drawableH.getPadding(C2271z.this.f16503h);
                i10 = f0.b(C2271z.this) ? C2271z.this.f16503h.right : -C2271z.this.f16503h.left;
            } else {
                Rect rect = C2271z.this.f16503h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = C2271z.this.getPaddingLeft();
            int paddingRight = C2271z.this.getPaddingRight();
            int width = C2271z.this.getWidth();
            C2271z c2271z = C2271z.this;
            int i11 = c2271z.f16502g;
            if (i11 == -2) {
                int iA = c2271z.a((SpinnerAdapter) this.f16514H, h());
                int i12 = C2271z.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C2271z.this.f16503h;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iA > i13) {
                    iA = i13;
                }
                F(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                F((width - paddingLeft) - paddingRight);
            } else {
                F(i11);
            }
            f(f0.b(C2271z.this) ? i10 + (((width - paddingRight) - z()) - T()) : i10 + paddingLeft + T());
        }

        public int T() {
            return this.f16516J;
        }

        boolean U(View view) {
            return p159m0.Q.O(view) && view.getGlobalVisibleRect(this.f16515I);
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public CharSequence g() {
            return this.f16513G;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void i(CharSequence charSequence) {
            this.f16513G = charSequence;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void k(int i10) {
            this.f16516J = i10;
        }

        @Override // androidx.appcompat.widget.C2271z.j
        public void l(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            S();
            I(2);
            super.c();
            ListView listViewP = p();
            listViewP.setChoiceMode(1);
            d.d(listViewP, i10);
            d.c(listViewP, i11);
            P(C2271z.this.getSelectedItemPosition());
            if (zA || (viewTreeObserver = C2271z.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.K, androidx.appcompat.widget.C2271z.j
        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.f16514H = listAdapter;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$i */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16523a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$i$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class a implements Parcelable.Creator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f16523a ? (byte) 1 : (byte) 0);
        }

        i(Parcel parcel) {
            super(parcel);
            this.f16523a = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$j */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    interface j {
        boolean a();

        void b(Drawable drawable);

        int d();

        void dismiss();

        void f(int i10);

        CharSequence g();

        Drawable h();

        void i(CharSequence charSequence);

        void j(int i10);

        void k(int i10);

        void l(int i10, int i11);

        int m();

        void n(ListAdapter listAdapter);
    }

    public C2271z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f16503h);
        Rect rect = this.f16503h;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f16501f.l(d.b(this), d.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            c2251e.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.f16501f;
        return jVar != null ? jVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.f16501f;
        return jVar != null ? jVar.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f16501f != null ? this.f16502g : super.getDropDownWidth();
    }

    final j getInternalPopup() {
        return this.f16501f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.f16501f;
        return jVar != null ? jVar.h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f16497b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.f16501f;
        return jVar != null ? jVar.g() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            return c2251e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            return c2251e.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f16501f;
        if (jVar == null || !jVar.a()) {
            return;
        }
        this.f16501f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f16501f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (!iVar.f16523a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f16501f;
        iVar.f16523a = jVar != null && jVar.a();
        return iVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        J j10 = this.f16498c;
        if (j10 == null || !j10.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        j jVar = this.f16501f;
        if (jVar == null) {
            return super.performClick();
        }
        if (jVar.a()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            c2251e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            c2251e.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.f16501f;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            jVar.k(i10);
            this.f16501f.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.f16501f;
        if (jVar != null) {
            jVar.j(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f16501f != null) {
            this.f16502g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f16501f;
        if (jVar != null) {
            jVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(p053e.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f16501f;
        if (jVar != null) {
            jVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            c2251e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2251e c2251e = this.f16496a;
        if (c2251e != null) {
            c2251e.j(mode);
        }
    }

    public C2271z(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f16500e) {
            this.f16499d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f16501f != null) {
            Context context = this.f16497b;
            if (context == null) {
                context = getContext();
            }
            this.f16501f.n(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public C2271z(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.z] */
    public C2271z(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f16503h = new Rect();
        T.a(this, getContext());
        Y yV = Y.v(context, attributeSet, R$styleable.Spinner, i10, 0);
        this.f16496a = new C2251e(this);
        if (theme != null) {
            this.f16497b = new androidx.appcompat.view.d(context, theme);
        } else {
            int iN = yV.n(R$styleable.Spinner_popupTheme, 0);
            if (iN != 0) {
                this.f16497b = new androidx.appcompat.view.d(context, iN);
            } else {
                this.f16497b = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f16495i, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            f fVar = new f();
                            this.f16501f = fVar;
                            fVar.i(yV.o(R$styleable.Spinner_android_prompt));
                        } else if (i11 == 1) {
                            h hVar = new h(this.f16497b, attributeSet, i10);
                            Y yV2 = Y.v(this.f16497b, attributeSet, R$styleable.Spinner, i10, 0);
                            this.f16502g = yV2.m(R$styleable.Spinner_android_dropDownWidth, -2);
                            hVar.b(yV2.g(R$styleable.Spinner_android_popupBackground));
                            hVar.i(yV.o(R$styleable.Spinner_android_prompt));
                            yV2.w();
                            this.f16501f = hVar;
                            this.f16498c = new a(this, hVar);
                        }
                        charSequenceArrQ = yV.q(R$styleable.Spinner_android_entries);
                        if (charSequenceArrQ != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                            arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        yV.w();
                        this.f16500e = true;
                        spinnerAdapter = this.f16499d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f16499d = null;
                        }
                        this.f16496a.e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                f fVar2 = new f();
                this.f16501f = fVar2;
                fVar2.i(yV.o(R$styleable.Spinner_android_prompt));
            } else if (i11 == 1) {
                h hVar2 = new h(this.f16497b, attributeSet, i10);
                Y yV3 = Y.v(this.f16497b, attributeSet, R$styleable.Spinner, i10, 0);
                this.f16502g = yV3.m(R$styleable.Spinner_android_dropDownWidth, -2);
                hVar2.b(yV3.g(R$styleable.Spinner_android_popupBackground));
                hVar2.i(yV.o(R$styleable.Spinner_android_prompt));
                yV3.w();
                this.f16501f = hVar2;
                this.f16498c = new a(this, hVar2);
            }
            charSequenceArrQ = yV.q(R$styleable.Spinner_android_entries);
            if (charSequenceArrQ != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            yV.w();
            this.f16500e = true;
            spinnerAdapter = this.f16499d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f16499d = null;
            }
            this.f16496a.e(attributeSet, i10);
        } catch (Throwable th2) {
            th = th2;
            r10 = r11;
        }
    }
}
