package com.sticky.emokeyboard.continuous;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.sticky.emokeyboard.EmoKeyboardEditText;
import com.sticky.emokeyboard.EmoKeyboardView;
import com.sticky.emokeyboard.R$dimen;
import com.sticky.emokeyboard.R$id;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.EmoMain;
import disney.com.stickies.lib.beans.Category;
import disney.com.stickies.lib.beans.EmoLibrary;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class ContinuousKeyboardFragment extends Fragment implements TraceFieldInterface {
    private static int mCategoryIndicatorColor;
    public Trace _nr_trace;
    private View.OnClickListener mBackspaceClickListener;
    private int mCategoryBackgroundColor;
    private RecyclerView mCategoryRecyclerView;
    private RecyclerView mEmoRecyclerView;
    private int mEmoRowCount;
    private int mKeyboardBackgroundColor;
    private int mKeyboardControlsBackground;
    private EmoKeyboardView.OnEmoClickListener mOnEmoClickListener;
    private View.OnClickListener mReturnClickListener;
    private View.OnClickListener mWhitespaceClickListener;
    private final RecyclerView.ItemDecoration mCategoryItemDecoration = new RecyclerView.ItemDecoration() { // from class: com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment.1
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            try {
                if (ContinuousKeyboardFragment.this.getActivity() == null || ContinuousKeyboardFragment.this.getActivity().getApplicationContext().getResources() == null) {
                    return;
                }
                int dimensionPixelOffset = ContinuousKeyboardFragment.this.getActivity().getApplicationContext().getResources().getDimensionPixelOffset(R$dimen.medium_margin);
                rect.left = dimensionPixelOffset;
                rect.top = ContinuousKeyboardFragment.this.getResources().getDimensionPixelOffset(R$dimen.large_margin);
                rect.right = dimensionPixelOffset;
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception ItemDecoration mCategoryItemDecoration " + e.getMessage(), e);
            }
        }
    };
    private final RecyclerView.OnScrollListener mOnEmoRecyclerScrollListener = new RecyclerView.OnScrollListener() { // from class: com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment.3
        private int previousState;
        private boolean shouldScroll;

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (this.shouldScroll) {
                ContinuousKeyboardFragment.this.scrollToCurrentCategory(recyclerView);
            }
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            try {
                boolean z = true;
                if (this.previousState != 1) {
                    z = false;
                }
                this.shouldScroll = z;
                this.previousState = i;
                if (i == 0) {
                    ContinuousKeyboardFragment.this.scrollToCurrentCategory(recyclerView);
                    ContinuousKeyboardFragment.this.setEmoScrollSpeed(700);
                    int iFindFirstVisibleItemPosition = recyclerView.getLayoutManager().findFirstVisibleItemPosition();
                    if (!((EmoRecyclerAdapter) recyclerView.getAdapter()).isEmoViewType(iFindFirstVisibleItemPosition)) {
                        iFindFirstVisibleItemPosition--;
                    }
                    recyclerView.smoothScrollToPosition(iFindFirstVisibleItemPosition);
                }
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception onScrollStateChanged " + e.getMessage(), e);
            }
        }
    };
    private final CategoryRecyclerAdapter.OnCategoryClickListener mOnCategoryClickListener = new CategoryRecyclerAdapter.OnCategoryClickListener() { // from class: com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment.4
        @Override // com.sticky.emokeyboard.continuous.CategoryRecyclerAdapter.OnCategoryClickListener
        public void onCategoryClick(CategoryListItem categoryListItem, int i) {
            try {
                ((CategoryRecyclerAdapter) ContinuousKeyboardFragment.this.mCategoryRecyclerView.getAdapter()).select(i);
                int categoryStartPosition = ((EmoRecyclerAdapter) ContinuousKeyboardFragment.this.mEmoRecyclerView.getAdapter()).getCategoryStartPosition(i);
                ContinuousKeyboardFragment.this.setEmoScrollSpeed(50);
                ContinuousKeyboardFragment.this.mEmoRecyclerView.smoothScrollToPosition(categoryStartPosition);
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception OnCategoryClickListener " + e.getMessage(), e);
            }
        }
    };

    protected void onStart() {
        super.onStart();
    }

    public ContinuousKeyboardFragment setEmoRowCount(int i) {
        this.mEmoRowCount = i;
        return this;
    }

    public ContinuousKeyboardFragment setEmoKeyboardListener(EmoKeyboardView.OnEmoClickListener onEmoClickListener) {
        this.mOnEmoClickListener = onEmoClickListener;
        return this;
    }

    public ContinuousKeyboardFragment setBackspaceClickListener(View.OnClickListener onClickListener) {
        this.mBackspaceClickListener = onClickListener;
        return this;
    }

    public ContinuousKeyboardFragment setReturnClickListener(View.OnClickListener onClickListener) {
        this.mReturnClickListener = onClickListener;
        return this;
    }

    public ContinuousKeyboardFragment setWhitespaceClickListener(View.OnClickListener onClickListener) {
        this.mWhitespaceClickListener = onClickListener;
        return this;
    }

    public ContinuousKeyboardFragment setKeyboardControlsBackground(int i) {
        this.mKeyboardControlsBackground = i;
        return this;
    }

    public ContinuousKeyboardFragment setCategoryIndicatorColor(int i) {
        mCategoryIndicatorColor = i;
        return this;
    }

    public ContinuousKeyboardFragment setKeyboardBackgroundColor(int i) {
        this.mKeyboardBackgroundColor = i;
        return this;
    }

    public ContinuousKeyboardFragment setCategoryBackgroundColor(int i) {
        this.mCategoryBackgroundColor = i;
        return this;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ContinuousKeyboardFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ContinuousKeyboardFragment#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(R$layout.continuous_keyboard_fragment, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() == null || !isAdded()) {
            return;
        }
        initRecyclerView(view);
        initTextControls(view);
    }

    private void initTextControls(View view) {
        try {
            View viewFindViewById = view.findViewById(R$id.lnl_text_controls);
            View viewFindViewById2 = viewFindViewById.findViewById(R$id.btn_backspace);
            View viewFindViewById3 = viewFindViewById.findViewById(R$id.btn_return);
            TextView textView = (TextView) viewFindViewById.findViewById(R$id.btn_whitespace);
            viewFindViewById2.setOnClickListener(this.mBackspaceClickListener);
            viewFindViewById3.setOnClickListener(this.mReturnClickListener);
            textView.setOnClickListener(this.mWhitespaceClickListener);
            int i = this.mKeyboardControlsBackground;
            if (i != 0) {
                viewFindViewById.setBackgroundColor(i);
            }
            setSpacebarFont(textView);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception initTextControls " + e.getMessage(), e);
        }
    }

    private void setSpacebarFont(TextView textView) {
        textView.setTypeface(Typeface.createFromAsset(getActivity().getAssets(), "fonts/avenir-85-heavy-latin-1.ttf"));
    }

    private void initRecyclerView(View view) {
        Category[] categoriesFromLibrary = getCategoriesFromLibrary();
        initCategories(view, categoriesFromLibrary);
        initEmos(view, categoriesFromLibrary);
    }

    private void initCategories(View view, Category[] categoryArr) {
        try {
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.category_recycler);
            this.mCategoryRecyclerView = recyclerViewFindViewById;
            recyclerViewFindViewById.setHasFixedSize(true);
            int i = this.mCategoryBackgroundColor;
            if (i != 0) {
                this.mCategoryRecyclerView.setBackgroundColor(i);
            }
            SmoothScrollManager smoothScrollManager = new SmoothScrollManager(getActivity(), 1);
            smoothScrollManager.setSnapToStart(false);
            smoothScrollManager.setMillisecondsPerInch(300);
            this.mCategoryRecyclerView.setLayoutManager(smoothScrollManager);
            CategoryRecyclerAdapter categoryRecyclerAdapter = new CategoryRecyclerAdapter(categoryArr, this.mOnCategoryClickListener);
            int i2 = mCategoryIndicatorColor;
            if (i2 != 0) {
                categoryRecyclerAdapter.setIndicatorColor(i2);
            }
            this.mCategoryRecyclerView.setAdapter(categoryRecyclerAdapter);
            this.mCategoryRecyclerView.addItemDecoration(this.mCategoryItemDecoration);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception initCategories " + e.getMessage(), e);
        }
    }

    private void initEmos(View view, Category[] categoryArr) {
        try {
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.emo_recycler);
            this.mEmoRecyclerView = recyclerViewFindViewById;
            recyclerViewFindViewById.setHasFixedSize(true);
            int i = this.mKeyboardBackgroundColor;
            if (i != 0) {
                this.mEmoRecyclerView.setBackgroundColor(i);
            }
            if (this.mEmoRowCount == 0) {
                this.mEmoRowCount = 3;
            }
            SmoothScrollManager smoothScrollManager = new SmoothScrollManager(getActivity(), this.mEmoRowCount);
            final EmoRecyclerAdapter emoRecyclerAdapter = new EmoRecyclerAdapter(categoryArr, 3, this.mOnEmoClickListener);
            smoothScrollManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment.2
                public int getSpanSize(int i2) {
                    return emoRecyclerAdapter.getSpanSize(i2);
                }
            });
            this.mEmoRecyclerView.setLayoutManager(smoothScrollManager);
            this.mEmoRecyclerView.setAdapter(emoRecyclerAdapter);
            this.mEmoRecyclerView.addOnScrollListener(this.mOnEmoRecyclerScrollListener);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception initEmos " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmoScrollSpeed(int i) {
        this.mEmoRecyclerView.getLayoutManager().setMillisecondsPerInch(i);
    }

    public void onResume() {
        super.onResume();
        try {
            this.mEmoRecyclerView.post(new Runnable() { // from class: com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ContinuousKeyboardFragment continuousKeyboardFragment = ContinuousKeyboardFragment.this;
                        continuousKeyboardFragment.scrollToCurrentCategory(continuousKeyboardFragment.mEmoRecyclerView);
                    } catch (Exception e) {
                        EmoKeyboardEditText.logException("Exception scrollToCurrentCategory " + e.getMessage(), e);
                    }
                }
            });
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onResume mEmoRecyclerView " + e.getMessage(), e);
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onStop() {
        super.onStop();
    }

    public void onViewStateRestored(Bundle bundle) {
        if (bundle != null) {
            try {
                mCategoryIndicatorColor = bundle.getInt("CategoryIndicatorColor");
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception onViewStateRestored " + e.getMessage(), e);
            }
        }
        super.onViewStateRestored(bundle);
    }

    public void onSaveInstanceState(Bundle bundle) {
        try {
            bundle.putInt("CategoryIndicatorColor", mCategoryIndicatorColor);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onSaveInstanceState " + e.getMessage(), e);
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToCurrentCategory(RecyclerView recyclerView) {
        try {
            int categoryByEmoPosition = ((EmoRecyclerAdapter) recyclerView.getAdapter()).getCategoryByEmoPosition(recyclerView.getLayoutManager().findFirstVisibleItemPosition());
            this.mCategoryRecyclerView.smoothScrollToPosition(categoryByEmoPosition);
            ((CategoryRecyclerAdapter) this.mCategoryRecyclerView.getAdapter()).select(categoryByEmoPosition);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception scrollToCurrentCategory " + e.getMessage(), e);
        }
    }

    private Category[] getCategoriesFromLibrary() {
        Category[] categories;
        Category[] categoryArr = new Category[0];
        try {
            EmoLibrary libraryObject = EmoMain.getEmoMainInstance().getLibraryObject();
            if (libraryObject == null) {
                categories = new Category[0];
            } else {
                categories = libraryObject.getCategories();
            }
            categoryArr = categories;
            Arrays.sort(categoryArr);
            return categoryArr;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception getCategoriesFromLibrary " + e.getMessage(), e);
            return categoryArr;
        }
    }
}
