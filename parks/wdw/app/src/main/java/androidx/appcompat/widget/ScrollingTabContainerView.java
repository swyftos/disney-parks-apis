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

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Interpolator f1549j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f1550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f1551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f1552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f1553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1558i;

    private class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.a.c f1560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f1561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f1562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f1563e;

        public TabView(Context context, androidx.appcompat.app.a.c cVar, boolean z5) {
            super(context, null, i.a.actionBarTabStyle);
            int[] iArr = {R.attr.background};
            this.f1559a = iArr;
            this.f1560b = cVar;
            h0 h0VarV = h0.v(context, null, iArr, i.a.actionBarTabStyle, 0);
            if (h0VarV.s(0)) {
                setBackgroundDrawable(h0VarV.g(0));
            }
            h0VarV.x();
            if (z5) {
                setGravity(8388627);
            }
            c();
        }

        public void a(androidx.appcompat.app.a.c cVar) {
            this.f1560b = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f1560b;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f1560b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f1563e = viewB;
                TextView textView = this.f1561c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1562d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1562d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1563e;
            if (view != null) {
                removeView(view);
                this.f1563e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f1562d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1562d = appCompatImageView;
                }
                this.f1562d.setImageDrawable(drawableC);
                this.f1562d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1562d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1562d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f1561c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1561c.setText((CharSequence) null);
                }
            } else {
                if (this.f1561c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, i.a.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1561c = appCompatTextView;
                }
                this.f1561c.setText(charSequenceD);
                this.f1561c.setVisibility(0);
            }
            ImageView imageView3 = this.f1562d;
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
            if (ScrollingTabContainerView.this.f1555f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = ScrollingTabContainerView.this.f1555f;
                if (measuredWidth > i8) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z5) {
            boolean z6 = isSelected() != z5;
            super.setSelected(z5);
            if (z6 && z5) {
                sendAccessibilityEvent(4);
            }
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1565a;

        a(View view) {
            this.f1565a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1565a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1565a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1550a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1552c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            return ((TabView) ScrollingTabContainerView.this.f1552c.getChildAt(i6)).b();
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
            int childCount = ScrollingTabContainerView.this.f1552c.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ScrollingTabContainerView.this.f1552c.getChildAt(i6);
                childAt.setSelected(childAt == view);
            }
        }
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, i.a.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private boolean d() {
        Spinner spinner = this.f1553d;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1553d == null) {
            this.f1553d = b();
        }
        removeView(this.f1552c);
        addView(this.f1553d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1553d.getAdapter() == null) {
            this.f1553d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1550a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1550a = null;
        }
        this.f1553d.setSelection(this.f1558i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1553d);
        addView(this.f1552c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1553d.getSelectedItemPosition());
        return false;
    }

    public void a(int i6) {
        View childAt = this.f1552c.getChildAt(i6);
        Runnable runnable = this.f1550a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1550a = aVar;
        post(aVar);
    }

    TabView c(androidx.appcompat.app.a.c cVar, boolean z5) {
        TabView tabView = new TabView(getContext(), cVar, z5);
        if (z5) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1557h));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f1551b == null) {
            this.f1551b = new c();
        }
        tabView.setOnClickListener(this.f1551b);
        return tabView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1550a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f1556g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1550a;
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
        boolean z5 = mode == 1073741824;
        setFillViewport(z5);
        int childCount = this.f1552c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1555f = -1;
        } else {
            if (childCount > 2) {
                this.f1555f = (int) (View.MeasureSpec.getSize(i6) * 0.4f);
            } else {
                this.f1555f = View.MeasureSpec.getSize(i6) / 2;
            }
            this.f1555f = Math.min(this.f1555f, this.f1556g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1557h, 1073741824);
        if (z5 || !this.f1554e) {
            f();
        } else {
            this.f1552c.measure(0, iMakeMeasureSpec);
            if (this.f1552c.getMeasuredWidth() > View.MeasureSpec.getSize(i6)) {
                e();
            } else {
                f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i6, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z5 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1558i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z5) {
        this.f1554e = z5;
    }

    public void setContentHeight(int i6) {
        this.f1557h = i6;
        requestLayout();
    }

    public void setTabSelected(int i6) {
        this.f1558i = i6;
        int childCount = this.f1552c.getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = this.f1552c.getChildAt(i7);
            boolean z5 = i7 == i6;
            childAt.setSelected(z5);
            if (z5) {
                a(i6);
            }
            i7++;
        }
        Spinner spinner = this.f1553d;
        if (spinner == null || i6 < 0) {
            return;
        }
        spinner.setSelection(i6);
    }
}
