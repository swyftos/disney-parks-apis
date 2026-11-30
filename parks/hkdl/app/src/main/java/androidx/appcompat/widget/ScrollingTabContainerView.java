package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Interpolator f1638j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f1639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f1640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f1641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f1642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1647i;

    private class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.a.c f1649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f1650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f1651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f1652e;

        public TabView(Context context, androidx.appcompat.app.a.c cVar, boolean z6) {
            super(context, null, i.a.f16765d);
            int[] iArr = {R.attr.background};
            this.f1648a = iArr;
            this.f1649b = cVar;
            h0 h0VarV = h0.v(context, null, iArr, i.a.f16765d, 0);
            if (h0VarV.s(0)) {
                setBackgroundDrawable(h0VarV.g(0));
            }
            h0VarV.x();
            if (z6) {
                setGravity(8388627);
            }
            c();
        }

        public void a(androidx.appcompat.app.a.c cVar) {
            this.f1649b = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f1649b;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f1649b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f1652e = viewB;
                TextView textView = this.f1650c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1651d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1651d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1652e;
            if (view != null) {
                removeView(view);
                this.f1652e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f1651d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1651d = appCompatImageView;
                }
                this.f1651d.setImageDrawable(drawableC);
                this.f1651d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1651d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1651d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f1650c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1650c.setText((CharSequence) null);
                }
            } else {
                if (this.f1650c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, i.a.f16766e);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1650c = appCompatTextView;
                }
                this.f1650c.setText(charSequenceD);
                this.f1650c.setVisibility(0);
            }
            ImageView imageView3 = this.f1651d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            m0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i6, int i7) {
            super.onMeasure(i6, i7);
            if (ScrollingTabContainerView.this.f1644f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = ScrollingTabContainerView.this.f1644f;
                if (measuredWidth > i8) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z6) {
            boolean z7 = isSelected() != z6;
            super.setSelected(z6);
            if (z7 && z6) {
                sendAccessibilityEvent(4);
            }
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1654a;

        a(View view) {
            this.f1654a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1654a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1654a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1639a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1641c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            return ((TabView) ScrollingTabContainerView.this.f1641c.getChildAt(i6)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.c((androidx.appcompat.app.a.c) getItem(i6), true);
            }
            ((TabView) view).a((androidx.appcompat.app.a.c) getItem(i6));
            return view;
        }
    }

    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).b().e();
            int childCount = ScrollingTabContainerView.this.f1641c.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ScrollingTabContainerView.this.f1641c.getChildAt(i6);
                childAt.setSelected(childAt == view);
            }
        }
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, i.a.f16769h);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private boolean d() {
        Spinner spinner = this.f1642d;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1642d == null) {
            this.f1642d = b();
        }
        removeView(this.f1641c);
        addView(this.f1642d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1642d.getAdapter() == null) {
            this.f1642d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1639a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1639a = null;
        }
        this.f1642d.setSelection(this.f1647i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1642d);
        addView(this.f1641c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1642d.getSelectedItemPosition());
        return false;
    }

    public void a(int i6) {
        View childAt = this.f1641c.getChildAt(i6);
        Runnable runnable = this.f1639a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1639a = aVar;
        post(aVar);
    }

    TabView c(androidx.appcompat.app.a.c cVar, boolean z6) {
        TabView tabView = new TabView(getContext(), cVar, z6);
        if (z6) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1646h));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f1640b == null) {
            this.f1640b = new c();
        }
        tabView.setOnClickListener(this.f1640b);
        return tabView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1639a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f1645g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1639a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
        ((TabView) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        boolean z6 = mode == 1073741824;
        setFillViewport(z6);
        int childCount = this.f1641c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1644f = -1;
        } else {
            if (childCount > 2) {
                this.f1644f = (int) (View.MeasureSpec.getSize(i6) * 0.4f);
            } else {
                this.f1644f = View.MeasureSpec.getSize(i6) / 2;
            }
            this.f1644f = Math.min(this.f1644f, this.f1645g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1646h, 1073741824);
        if (z6 || !this.f1643e) {
            f();
        } else {
            this.f1641c.measure(0, iMakeMeasureSpec);
            if (this.f1641c.getMeasuredWidth() > View.MeasureSpec.getSize(i6)) {
                e();
            } else {
                f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i6, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z6 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1647i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z6) {
        this.f1643e = z6;
    }

    public void setContentHeight(int i6) {
        this.f1646h = i6;
        requestLayout();
    }

    public void setTabSelected(int i6) {
        this.f1647i = i6;
        int childCount = this.f1641c.getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = this.f1641c.getChildAt(i7);
            boolean z6 = i7 == i6;
            childAt.setSelected(z6);
            if (z6) {
                a(i6);
            }
            i7++;
        }
        Spinner spinner = this.f1642d;
        if (spinner == null || i6 < 0) {
            return;
        }
        spinner.setSelection(i6);
    }
}
