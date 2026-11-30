package com.sticky.emokeyboard.paginated;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.sticky.emokeyboard.R$color;
import com.sticky.emokeyboard.R$id;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.beans.Category;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class KeyboardPageFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private Category mCategory;
    private int mKeyboardBackground;
    private RecyclerView mRecyclerView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    protected Bundle getCurrentArguments() {
        if (getArguments() == null) {
            return new Bundle();
        }
        return getArguments();
    }

    public void setCategory(Category category) {
        this.mCategory = category;
    }

    public Category getCategory() {
        return this.mCategory;
    }

    public void setSpanCount(int i) {
        Bundle currentArguments = getCurrentArguments();
        currentArguments.putInt("ARG_SPAN_COUNT", i);
        setArguments(currentArguments);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "KeyboardPageFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "KeyboardPageFragment#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(R$layout.keyboard_page_fragment, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mRecyclerView = (RecyclerView) view.findViewById(R$id.page_recycler);
        int i = getArguments() != null ? getArguments().getInt("ARG_SPAN_COUNT", 3) : 3;
        int i2 = i != 0 ? i : 3;
        if (this.mKeyboardBackground == 0) {
            this.mKeyboardBackground = getResources().getColor(R$color.keyboard_page_background);
        }
        this.mRecyclerView.setBackgroundColor(this.mKeyboardBackground);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setOverScrollMode(2);
        setLayoutManager(new GridLayoutManager((Context) getActivity(), i2, 0, false));
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(layoutManager);
        }
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.mRecyclerView.setAdapter(adapter);
    }
}
