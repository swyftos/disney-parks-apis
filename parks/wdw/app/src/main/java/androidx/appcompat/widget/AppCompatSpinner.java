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

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    private static final int[] f1482i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.b f1483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f1485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f1486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f1488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f1490h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1491a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeByte(this.f1491a ? (byte) 1 : (byte) 0);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f1491a = parcel.readByte() != 0;
        }
    }

    class a extends u {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ f f1492j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, f fVar) {
            super(view);
            this.f1492j = fVar;
        }

        @Override // androidx.appcompat.widget.u
        public n.b b() {
            return this.f1492j;
        }

        @Override // androidx.appcompat.widget.u
        public boolean c() {
            if (AppCompatSpinner.this.getInternalPopup().a()) {
                return true;
            }
            AppCompatSpinner.this.b();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().a()) {
                AppCompatSpinner.this.b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    private static final class c {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (x4.d.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    class d implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.app.c f1495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f1496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f1497c;

        d() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public boolean a() {
            androidx.appcompat.app.c cVar = this.f1495a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void b(Drawable drawable) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public Drawable d() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void dismiss() {
            androidx.appcompat.app.c cVar = this.f1495a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1495a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void e(int i6) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void f(int i6) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void g(int i6, int i7) {
            if (this.f1496b == null) {
                return;
            }
            androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f1497c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.c cVarCreate = aVar.p(this.f1496b, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f1495a = cVarCreate;
            ListView listView = cVarCreate.getListView();
            listView.setTextDirection(i6);
            listView.setTextAlignment(i7);
            this.f1495a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int h() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int k() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void l(int i6) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public CharSequence m() {
            return this.f1497c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void n(CharSequence charSequence) {
            this.f1497c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void o(ListAdapter listAdapter) {
            this.f1496b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AppCompatSpinner.this.setSelection(i6);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i6, this.f1496b.getItemId(i6));
            }
            dismiss();
        }
    }

    private static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f1499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f1500b;

        public e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1499a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1500b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    c.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof d0) {
                    d0 d0Var = (d0) spinnerAdapter;
                    if (d0Var.getDropDownViewTheme() == null) {
                        d0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1500b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i6, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i6);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i6);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i6) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            return getDropDownView(i6, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i6) {
            ListAdapter listAdapter = this.f1500b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i6);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1499a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    class f extends v implements g {
        private CharSequence G;
        ListAdapter H;
        private final Rect I;
        private int J;

        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppCompatSpinner f1501a;

            a(AppCompatSpinner appCompatSpinner) {
                this.f1501a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                AppCompatSpinner.this.setSelection(i6);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    f fVar = f.this;
                    AppCompatSpinner.this.performItemClick(view, i6, fVar.H.getItemId(i6));
                }
                f.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                f fVar = f.this;
                if (!fVar.U(AppCompatSpinner.this)) {
                    f.this.dismiss();
                } else {
                    f.this.S();
                    f.super.show();
                }
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1504a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1504a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1504a);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.I = new Rect();
            C(AppCompatSpinner.this);
            I(true);
            O(0);
            K(new a(AppCompatSpinner.this));
        }

        void S() {
            int i6;
            Drawable drawableD = d();
            if (drawableD != null) {
                drawableD.getPadding(AppCompatSpinner.this.f1490h);
                i6 = o0.b(AppCompatSpinner.this) ? AppCompatSpinner.this.f1490h.right : -AppCompatSpinner.this.f1490h.left;
            } else {
                Rect rect = AppCompatSpinner.this.f1490h;
                rect.right = 0;
                rect.left = 0;
                i6 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i7 = appCompatSpinner.f1489g;
            if (i7 == -2) {
                int iA = appCompatSpinner.a((SpinnerAdapter) this.H, d());
                int i8 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f1490h;
                int i9 = (i8 - rect2.left) - rect2.right;
                if (iA > i9) {
                    iA = i9;
                }
                E(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i7 == -1) {
                E((width - paddingLeft) - paddingRight);
            } else {
                E(i7);
            }
            l(o0.b(AppCompatSpinner.this) ? i6 + (((width - paddingRight) - y()) - T()) : i6 + paddingLeft + T());
        }

        public int T() {
            return this.J;
        }

        boolean U(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.I);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void f(int i6) {
            this.J = i6;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void g(int i6, int i7) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            S();
            H(2);
            super.show();
            ListView listViewJ = j();
            listViewJ.setChoiceMode(1);
            listViewJ.setTextDirection(i6);
            listViewJ.setTextAlignment(i7);
            P(AppCompatSpinner.this.getSelectedItemPosition());
            if (zA || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            J(new c(bVar));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public CharSequence m() {
            return this.G;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void n(CharSequence charSequence) {
            this.G = charSequence;
        }

        @Override // androidx.appcompat.widget.v, androidx.appcompat.widget.AppCompatSpinner.g
        public void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.H = listAdapter;
        }
    }

    interface g {
        boolean a();

        void b(Drawable drawable);

        Drawable d();

        void dismiss();

        void e(int i6);

        void f(int i6);

        void g(int i6, int i7);

        int h();

        int k();

        void l(int i6);

        CharSequence m();

        void n(CharSequence charSequence);

        void o(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.spinnerStyle);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i6 = 0;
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
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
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
        drawable.getPadding(this.f1490h);
        Rect rect = this.f1490h;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f1488f.g(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f1488f;
        return gVar != null ? gVar.k() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f1488f;
        return gVar != null ? gVar.h() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1488f != null ? this.f1489g : super.getDropDownWidth();
    }

    final g getInternalPopup() {
        return this.f1488f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f1488f;
        return gVar != null ? gVar.d() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1484b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f1488f;
        return gVar != null ? gVar.m() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            return bVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f1488f;
        if (gVar == null || !gVar.a()) {
            return;
        }
        this.f1488f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f1488f == null || View.MeasureSpec.getMode(i6) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f1491a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        g gVar = this.f1488f;
        savedState.f1491a = gVar != null && gVar.a();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u uVar = this.f1485c;
        if (uVar == null || !uVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        g gVar = this.f1488f;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.a()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            bVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            bVar.g(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i6) {
        g gVar = this.f1488f;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i6);
        } else {
            gVar.f(i6);
            this.f1488f.l(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i6) {
        g gVar = this.f1488f;
        if (gVar != null) {
            gVar.e(i6);
        } else {
            super.setDropDownVerticalOffset(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i6) {
        if (this.f1488f != null) {
            this.f1489g = i6;
        } else {
            super.setDropDownWidth(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f1488f;
        if (gVar != null) {
            gVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i6) {
        setPopupBackgroundDrawable(j.a.b(getPopupContext(), i6));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f1488f;
        if (gVar != null) {
            gVar.n(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            bVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.b bVar = this.f1483a;
        if (bVar != null) {
            bVar.j(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1487e) {
            this.f1486d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1488f != null) {
            Context context = this.f1484b;
            if (context == null) {
                context = getContext();
            }
            this.f1488f.o(new e(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(context, attributeSet, i6, i7, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i6, int i7, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i6);
        this.f1490h = new Rect();
        c0.a(this, getContext());
        h0 h0VarV = h0.v(context, attributeSet, i.j.Spinner, i6, 0);
        this.f1483a = new androidx.appcompat.widget.b(this);
        if (theme != null) {
            this.f1484b = new androidx.appcompat.view.d(context, theme);
        } else {
            int iN = h0VarV.n(i.j.Spinner_popupTheme, 0);
            if (iN != 0) {
                this.f1484b = new androidx.appcompat.view.d(context, iN);
            } else {
                this.f1484b = context;
            }
        }
        TypedArray typedArray = null;
        if (i7 == -1) {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1482i, i6, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i7 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception unused) {
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i7 != 0) {
                        d dVar = new d();
                        this.f1488f = dVar;
                        dVar.n(h0VarV.o(i.j.Spinner_android_prompt));
                    } else if (i7 == 1) {
                        f fVar = new f(this.f1484b, attributeSet, i6);
                        h0 h0VarV2 = h0.v(this.f1484b, attributeSet, i.j.Spinner, i6, 0);
                        this.f1489g = h0VarV2.m(i.j.Spinner_android_dropDownWidth, -2);
                        fVar.b(h0VarV2.g(i.j.Spinner_android_popupBackground));
                        fVar.n(h0VarV.o(i.j.Spinner_android_prompt));
                        h0VarV2.x();
                        this.f1488f = fVar;
                        this.f1485c = new a(this, fVar);
                    }
                    charSequenceArrQ = h0VarV.q(i.j.Spinner_android_entries);
                    if (charSequenceArrQ != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                        arrayAdapter.setDropDownViewResource(i.g.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    h0VarV.x();
                    this.f1487e = true;
                    spinnerAdapter = this.f1486d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f1486d = null;
                    }
                    this.f1483a.e(attributeSet, i6);
                } catch (Throwable th) {
                    th = th;
                    typedArray = typedArrayObtainStyledAttributes;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                typedArrayObtainStyledAttributes = null;
            } catch (Throwable th2) {
                th = th2;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i7 != 0) {
            d dVar2 = new d();
            this.f1488f = dVar2;
            dVar2.n(h0VarV.o(i.j.Spinner_android_prompt));
        } else if (i7 == 1) {
            f fVar2 = new f(this.f1484b, attributeSet, i6);
            h0 h0VarV3 = h0.v(this.f1484b, attributeSet, i.j.Spinner, i6, 0);
            this.f1489g = h0VarV3.m(i.j.Spinner_android_dropDownWidth, -2);
            fVar2.b(h0VarV3.g(i.j.Spinner_android_popupBackground));
            fVar2.n(h0VarV.o(i.j.Spinner_android_prompt));
            h0VarV3.x();
            this.f1488f = fVar2;
            this.f1485c = new a(this, fVar2);
        }
        charSequenceArrQ = h0VarV.q(i.j.Spinner_android_entries);
        if (charSequenceArrQ != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
            arrayAdapter2.setDropDownViewResource(i.g.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        h0VarV.x();
        this.f1487e = true;
        spinnerAdapter = this.f1486d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f1486d = null;
        }
        this.f1483a.e(attributeSet, i6);
    }
}
