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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Interpolator f1552j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f1553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f1554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f1555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f1556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1561i;

    private class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.a.c f1563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f1564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f1565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f1566e;

        public TabView(Context context, androidx.appcompat.app.a.c cVar, boolean z5) {
            super(context, null, i.a.f12150d);
            int[] iArr = {R.attr.background};
            this.f1562a = iArr;
            this.f1563b = cVar;
            h0 h0VarV = h0.v(context, null, iArr, i.a.f12150d, 0);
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
            this.f1563b = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f1563b;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f1563b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f1566e = viewB;
                TextView textView = this.f1564c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1565d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1565d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1566e;
            if (view != null) {
                removeView(view);
                this.f1566e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f1565d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1565d = appCompatImageView;
                }
                this.f1565d.setImageDrawable(drawableC);
                this.f1565d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1565d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1565d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f1564c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1564c.setText((CharSequence) null);
                }
            } else {
                if (this.f1564c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, i.a.f12151e);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1564c = appCompatTextView;
                }
                this.f1564c.setText(charSequenceD);
                this.f1564c.setVisibility(0);
            }
            ImageView imageView3 = this.f1565d;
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
            if (ScrollingTabContainerView.this.f1558f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = ScrollingTabContainerView.this.f1558f;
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
        final /* synthetic */ View f1568a;

        a(View view) {
            this.f1568a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1568a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1568a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1553a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1555c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            return ((TabView) ScrollingTabContainerView.this.f1555c.getChildAt(i6)).b();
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
            int childCount = ScrollingTabContainerView.this.f1555c.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ScrollingTabContainerView.this.f1555c.getChildAt(i6);
                childAt.setSelected(childAt == view);
            }
        }
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, i.a.f12154h);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private boolean d() {
        Spinner spinner = this.f1556d;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1556d == null) {
            this.f1556d = b();
        }
        removeView(this.f1555c);
        addView(this.f1556d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1556d.getAdapter() == null) {
            this.f1556d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1553a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1553a = null;
        }
        this.f1556d.setSelection(this.f1561i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1556d);
        addView(this.f1555c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1556d.getSelectedItemPosition());
        return false;
    }

    public void a(int i6) {
        View childAt = this.f1555c.getChildAt(i6);
        Runnable runnable = this.f1553a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1553a = aVar;
        post(aVar);
    }

    TabView c(androidx.appcompat.app.a.c cVar, boolean z5) {
        TabView tabView = new TabView(getContext(), cVar, z5);
        if (z5) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1560h));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f1554b == null) {
            this.f1554b = new c();
        }
        tabView.setOnClickListener(this.f1554b);
        return tabView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1553a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f1559g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1553a;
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
        int childCount = this.f1555c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1558f = -1;
        } else {
            if (childCount > 2) {
                this.f1558f = (int) (View.MeasureSpec.getSize(i6) * 0.4f);
            } else {
                this.f1558f = View.MeasureSpec.getSize(i6) / 2;
            }
            this.f1558f = Math.min(this.f1558f, this.f1559g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1560h, 1073741824);
        if (z5 || !this.f1557e) {
            f();
        } else {
            this.f1555c.measure(0, iMakeMeasureSpec);
            if (this.f1555c.getMeasuredWidth() > View.MeasureSpec.getSize(i6)) {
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
        setTabSelected(this.f1561i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z5) {
        this.f1557e = z5;
    }

    public void setContentHeight(int i6) {
        this.f1560h = i6;
        requestLayout();
    }

    public void setTabSelected(int i6) {
        this.f1561i = i6;
        int childCount = this.f1555c.getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = this.f1555c.getChildAt(i7);
            boolean z5 = i7 == i6;
            childAt.setSelected(z5);
            if (z5) {
                a(i6);
            }
            i7++;
        }
        Spinner spinner = this.f1556d;
        if (spinner == null || i6 < 0) {
            return;
        }
        spinner.setSelection(i6);
    }
}
