package com.sticky.emokeyboard.paginated;

import android.R;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.sticky.emokeyboard.R$color;
import com.sticky.emokeyboard.R$id;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.beans.Category;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public abstract class PaginatedKeyboardFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private View.OnClickListener mBackspaceClickListener;
    private int mKeyboardBackground;
    private int mKeyboardControlsBackground;
    private int mKeyboardGridSpanCount;
    private View.OnClickListener mReturnClickListener;
    private int mSlidingTabLayoutBackground;
    private SlidingTabLayout.TabColorizer mStripTabColorizer;
    private View.OnClickListener mWhitespaceClickListener;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    protected abstract Category[] getCategoryList();

    protected abstract Fragment getKeyboardPage(Category category);

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "PaginatedKeyboardFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PaginatedKeyboardFragment#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(R$layout.paginated_keyboard_fragment, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.mKeyboardBackground == 0) {
            this.mKeyboardBackground = getResources().getColor(R$color.keyboard_page_background);
        }
        if (this.mSlidingTabLayoutBackground == 0) {
            this.mSlidingTabLayoutBackground = getResources().getColor(R.color.black);
        }
        if (this.mKeyboardGridSpanCount == 0) {
            this.mKeyboardGridSpanCount = 3;
        }
        if (this.mKeyboardControlsBackground == 0) {
            this.mKeyboardControlsBackground = getResources().getColor(R$color.keyboard_page_background);
        }
        ViewPager viewPagerFindViewById = view.findViewById(R$id.pager);
        viewPagerFindViewById.setBackgroundColor(this.mKeyboardBackground);
        viewPagerFindViewById.setAdapter(new KeyboardPagerAdapter(getChildFragmentManager(), getCategoryList()));
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) view.findViewById(R$id.pager_tab);
        slidingTabLayout.setCustomTabView(R$layout.tab_indicator, R.id.text1);
        slidingTabLayout.setCustomTabColorizer(this.mStripTabColorizer);
        slidingTabLayout.setBackgroundColor(this.mSlidingTabLayoutBackground);
        slidingTabLayout.setViewPager(viewPagerFindViewById);
        slidingTabLayout.setDistributeEvenly(true);
        View viewFindViewById = view.findViewById(R$id.lnl_text_controls);
        viewFindViewById.setBackgroundColor(this.mKeyboardControlsBackground);
        View viewFindViewById2 = viewFindViewById.findViewById(R$id.btn_backspace);
        View viewFindViewById3 = viewFindViewById.findViewById(R$id.btn_return);
        View viewFindViewById4 = viewFindViewById.findViewById(R$id.btn_whitespace);
        viewFindViewById2.setOnClickListener(this.mBackspaceClickListener);
        viewFindViewById3.setOnClickListener(this.mReturnClickListener);
        viewFindViewById4.setOnClickListener(this.mWhitespaceClickListener);
    }

    public void setBackspaceClickListener(View.OnClickListener onClickListener) {
        this.mBackspaceClickListener = onClickListener;
    }

    public void setReturnClickListener(View.OnClickListener onClickListener) {
        this.mReturnClickListener = onClickListener;
    }

    public void setWhitespaceClickListener(View.OnClickListener onClickListener) {
        this.mWhitespaceClickListener = onClickListener;
    }

    private class KeyboardPagerAdapter extends FragmentStatePagerAdapter {
        private Category[] mCategories;

        public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        }

        public KeyboardPagerAdapter(FragmentManager fragmentManager, Category[] categoryArr) {
            super(fragmentManager);
            this.mCategories = categoryArr;
        }

        public Fragment getItem(int i) {
            return PaginatedKeyboardFragment.this.getKeyboardPage(this.mCategories[i]);
        }

        public int getCount() {
            Category[] categoryArr = this.mCategories;
            if (categoryArr == null) {
                return 0;
            }
            return categoryArr.length;
        }

        public CharSequence getPageTitle(int i) {
            return this.mCategories[i].getSpannable(true);
        }
    }
}
