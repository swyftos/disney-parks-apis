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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0798z extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    private static final int[] f7143i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f7144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f7145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J f7146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f7147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f7149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f7150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f7151h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$a */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class a extends J {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ h f7152j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f7152j = hVar;
        }

        @Override // androidx.appcompat.widget.J
        public androidx.appcompat.view.menu.p b() {
            return this.f7152j;
        }

        @Override // androidx.appcompat.widget.J
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (C0798z.this.getInternalPopup().a()) {
                return true;
            }
            C0798z.this.b();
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
            if (!C0798z.this.getInternalPopup().a()) {
                C0798z.this.b();
            }
            ViewTreeObserver viewTreeObserver = C0798z.this.getViewTreeObserver();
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

        static void c(View view, int i5) {
            view.setTextAlignment(i5);
        }

        static void d(View view, int i5) {
            view.setTextDirection(i5);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$e */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static final class e {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (p062m0.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$f */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class f implements j, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.app.b f7155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f7156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f7157c;

        f() {
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public boolean a() {
            androidx.appcompat.app.b bVar = this.f7155a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f7155a;
            if (bVar != null) {
                bVar.dismiss();
                this.f7155a = null;
            }
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void f(int i5) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public CharSequence g() {
            return this.f7157c;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public Drawable h() {
            return null;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void i(CharSequence charSequence) {
            this.f7157c = charSequence;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void j(int i5) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void k(int i5) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void l(int i5, int i6) {
            if (this.f7156b == null) {
                return;
            }
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(C0798z.this.getPopupContext());
            CharSequence charSequence = this.f7157c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.b bVarCreate = aVar.g(this.f7156b, C0798z.this.getSelectedItemPosition(), this).create();
            this.f7155a = bVarCreate;
            ListView listViewI = bVarCreate.i();
            d.d(listViewI, i5);
            d.c(listViewI, i6);
            this.f7155a.show();
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public int m() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void n(ListAdapter listAdapter) {
            this.f7156b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i5) {
            C0798z.this.setSelection(i5);
            if (C0798z.this.getOnItemClickListener() != null) {
                C0798z.this.performItemClick(null, i5, this.f7156b.getItemId(i5));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$g */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static class g implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f7159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f7160b;

        public g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f7159a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f7160b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof U) {
                    U u4 = (U) spinnerAdapter;
                    if (u4.getDropDownViewTheme() == null) {
                        u4.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f7160b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i5, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i5) {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i5);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i5) {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i5);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i5) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            return getDropDownView(i5, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i5) {
            ListAdapter listAdapter = this.f7160b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i5);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f7159a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$h */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class h extends K implements j {

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private CharSequence f7161G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        ListAdapter f7162H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final Rect f7163I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f7164J;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0798z f7166a;

            a(C0798z c0798z) {
                this.f7166a = c0798z;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
                C0798z.this.setSelection(i5);
                if (C0798z.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    C0798z.this.performItemClick(view, i5, hVar.f7162H.getItemId(i5));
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
                if (!hVar.U(C0798z.this)) {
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
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f7169a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f7169a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C0798z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f7169a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i5) {
            super(context, attributeSet, i5);
            this.f7163I = new Rect();
            D(C0798z.this);
            J(true);
            O(0);
            L(new a(C0798z.this));
        }

        void S() {
            int i5;
            Drawable drawableH = h();
            if (drawableH != null) {
                drawableH.getPadding(C0798z.this.f7151h);
                i5 = f0.b(C0798z.this) ? C0798z.this.f7151h.right : -C0798z.this.f7151h.left;
            } else {
                Rect rect = C0798z.this.f7151h;
                rect.right = 0;
                rect.left = 0;
                i5 = 0;
            }
            int paddingLeft = C0798z.this.getPaddingLeft();
            int paddingRight = C0798z.this.getPaddingRight();
            int width = C0798z.this.getWidth();
            C0798z c0798z = C0798z.this;
            int i6 = c0798z.f7150g;
            if (i6 == -2) {
                int iA = c0798z.a((SpinnerAdapter) this.f7162H, h());
                int i7 = C0798z.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C0798z.this.f7151h;
                int i8 = (i7 - rect2.left) - rect2.right;
                if (iA > i8) {
                    iA = i8;
                }
                F(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i6 == -1) {
                F((width - paddingLeft) - paddingRight);
            } else {
                F(i6);
            }
            f(f0.b(C0798z.this) ? i5 + (((width - paddingRight) - z()) - T()) : i5 + paddingLeft + T());
        }

        public int T() {
            return this.f7164J;
        }

        boolean U(View view) {
            return Ta.Q.O(view) && view.getGlobalVisibleRect(this.f7163I);
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public CharSequence g() {
            return this.f7161G;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void i(CharSequence charSequence) {
            this.f7161G = charSequence;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void k(int i5) {
            this.f7164J = i5;
        }

        @Override // androidx.appcompat.widget.C0798z.j
        public void l(int i5, int i6) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            S();
            I(2);
            super.c();
            ListView listViewP = p();
            listViewP.setChoiceMode(1);
            d.d(listViewP, i5);
            d.c(listViewP, i6);
            P(C0798z.this.getSelectedItemPosition());
            if (zA || (viewTreeObserver = C0798z.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.K, androidx.appcompat.widget.C0798z.j
        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.f7162H = listAdapter;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$i */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f7171a;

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
            public i[] newArray(int i5) {
                return new i[i5];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeByte(this.f7171a ? (byte) 1 : (byte) 0);
        }

        i(Parcel parcel) {
            super(parcel);
            this.f7171a = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$j */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    interface j {
        boolean a();

        void b(Drawable drawable);

        int d();

        void dismiss();

        void f(int i5);

        CharSequence g();

        Drawable h();

        void i(CharSequence charSequence);

        void j(int i5);

        void k(int i5);

        void l(int i5, int i6);

        int m();

        void n(ListAdapter listAdapter);
    }

    public C0798z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i5 = 0;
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
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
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
        drawable.getPadding(this.f7151h);
        Rect rect = this.f7151h;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f7149f.l(d.b(this), d.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            c0778e.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.f7149f;
        return jVar != null ? jVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.f7149f;
        return jVar != null ? jVar.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f7149f != null ? this.f7150g : super.getDropDownWidth();
    }

    final j getInternalPopup() {
        return this.f7149f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.f7149f;
        return jVar != null ? jVar.h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f7145b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.f7149f;
        return jVar != null ? jVar.g() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f7149f;
        if (jVar == null || !jVar.a()) {
            return;
        }
        this.f7149f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (this.f7149f == null || View.MeasureSpec.getMode(i5) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i5)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (!iVar.f7171a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f7149f;
        iVar.f7171a = jVar != null && jVar.a();
        return iVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        J j5 = this.f7146c;
        if (j5 == null || !j5.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        j jVar = this.f7149f;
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
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i5) {
        j jVar = this.f7149f;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i5);
        } else {
            jVar.k(i5);
            this.f7149f.f(i5);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i5) {
        j jVar = this.f7149f;
        if (jVar != null) {
            jVar.j(i5);
        } else {
            super.setDropDownVerticalOffset(i5);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i5) {
        if (this.f7149f != null) {
            this.f7150g = i5;
        } else {
            super.setDropDownWidth(i5);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f7149f;
        if (jVar != null) {
            jVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i5) {
        setPopupBackgroundDrawable(p021e.a.b(getPopupContext(), i5));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f7149f;
        if (jVar != null) {
            jVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f7144a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public C0798z(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f7148e) {
            this.f7147d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f7149f != null) {
            Context context = this.f7145b;
            if (context == null) {
                context = getContext();
            }
            this.f7149f.n(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public C0798z(Context context, AttributeSet attributeSet, int i5, int i6) {
        this(context, attributeSet, i5, i6, null);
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
    public C0798z(Context context, AttributeSet attributeSet, int i5, int i6, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i5);
        this.f7151h = new Rect();
        T.a(this, getContext());
        Y yV = Y.v(context, attributeSet, R$styleable.Spinner, i5, 0);
        this.f7144a = new C0778e(this);
        if (theme != null) {
            this.f7145b = new androidx.appcompat.view.d(context, theme);
        } else {
            int iN = yV.n(R$styleable.Spinner_popupTheme, 0);
            if (iN != 0) {
                this.f7145b = new androidx.appcompat.view.d(context, iN);
            } else {
                this.f7145b = context;
            }
        }
        ?? r11 = -1;
        ?? r5 = 0;
        try {
            if (i6 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7143i, i5, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i6 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i6 != 0) {
                            f fVar = new f();
                            this.f7149f = fVar;
                            fVar.i(yV.o(R$styleable.Spinner_android_prompt));
                        } else if (i6 == 1) {
                            h hVar = new h(this.f7145b, attributeSet, i5);
                            Y yV2 = Y.v(this.f7145b, attributeSet, R$styleable.Spinner, i5, 0);
                            this.f7150g = yV2.m(R$styleable.Spinner_android_dropDownWidth, -2);
                            hVar.b(yV2.g(R$styleable.Spinner_android_popupBackground));
                            hVar.i(yV.o(R$styleable.Spinner_android_prompt));
                            yV2.w();
                            this.f7149f = hVar;
                            this.f7146c = new a(this, hVar);
                        }
                        charSequenceArrQ = yV.q(R$styleable.Spinner_android_entries);
                        if (charSequenceArrQ != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                            arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        yV.w();
                        this.f7148e = true;
                        spinnerAdapter = this.f7147d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f7147d = null;
                        }
                        this.f7144a.e(attributeSet, i5);
                    }
                } catch (Exception e6) {
                    e = e6;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r5 != 0) {
                        r5.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i6 != 0) {
                f fVar2 = new f();
                this.f7149f = fVar2;
                fVar2.i(yV.o(R$styleable.Spinner_android_prompt));
            } else if (i6 == 1) {
                h hVar2 = new h(this.f7145b, attributeSet, i5);
                Y yV3 = Y.v(this.f7145b, attributeSet, R$styleable.Spinner, i5, 0);
                this.f7150g = yV3.m(R$styleable.Spinner_android_dropDownWidth, -2);
                hVar2.b(yV3.g(R$styleable.Spinner_android_popupBackground));
                hVar2.i(yV.o(R$styleable.Spinner_android_prompt));
                yV3.w();
                this.f7149f = hVar2;
                this.f7146c = new a(this, hVar2);
            }
            charSequenceArrQ = yV.q(R$styleable.Spinner_android_entries);
            if (charSequenceArrQ != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            yV.w();
            this.f7148e = true;
            spinnerAdapter = this.f7147d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f7147d = null;
            }
            this.f7144a.e(attributeSet, i5);
        } catch (Throwable th2) {
            th = th2;
            r5 = r11;
        }
    }
}
