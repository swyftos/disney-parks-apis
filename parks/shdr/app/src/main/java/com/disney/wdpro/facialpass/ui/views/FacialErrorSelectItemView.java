package com.disney.wdpro.facialpass.ui.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.databinding.FacialErrorSelectItemViewBinding;
import com.disney.wdpro.facialpass.service.models.GidTypeItem;
import com.disney.wdpro.facialpass.ui.views.adapter.FacialSelectListAdapter;
import com.disney.wdpro.facialpass.ui.views.adapter.model.FacialSelectModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0002$%B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0016J\u0014\u0010\u001f\u001a\u00020\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\u0006\u0010#\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/FacialErrorSelectItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/FacialErrorSelectItemViewBinding;", "facialSelectListAdapter", "Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter;", "onSelectChangeListener", "Lcom/disney/wdpro/facialpass/ui/views/FacialErrorSelectItemView$OnSelectChangeListener;", "itemValueList", "", "Lcom/disney/wdpro/facialpass/ui/views/adapter/model/FacialSelectModel;", "selectGidType", "", "isSelectListViewShowed", "", "setOnSelectChangeListener", "", "initLayout", "initView", "showSelectListView", "hideSelectListView", "changeSelectStatus", "isSelect", "initCardList", "gidList", "", "Lcom/disney/wdpro/facialpass/service/models/GidTypeItem;", "getSelectGidType", "Companion", "OnSelectChangeListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialErrorSelectItemView extends LinearLayout {
    public static final long ANIMATION_FADE_TIME = 500;
    private FacialSelectListAdapter facialSelectListAdapter;
    private boolean isSelectListViewShowed;
    private final List<FacialSelectModel> itemValueList;
    private OnSelectChangeListener onSelectChangeListener;
    private String selectGidType;
    private FacialErrorSelectItemViewBinding viewBinding;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/FacialErrorSelectItemView$OnSelectChangeListener;", "", "onSelectListViewShowing", "", "v", "Landroid/view/View;", "select", "", "onCardTypeSelect", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSelectChangeListener {
        void onCardTypeSelect();

        void onSelectListViewShowing(View v, boolean select);
    }

    public FacialErrorSelectItemView(Context context) {
        this(context, null, 0, 6, null);
    }

    public FacialErrorSelectItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public FacialErrorSelectItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.itemValueList = new ArrayList();
        this.selectGidType = "ID_CARD";
        setOrientation(1);
        initLayout();
        initView();
    }

    public /* synthetic */ FacialErrorSelectItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideSelectListView() {
        changeSelectStatus(false);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding = this.viewBinding;
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding2 = null;
        if (facialErrorSelectItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding = null;
        }
        facialErrorSelectItemViewBinding.pullDownImageView.setImageResource(R.drawable.ic_pull_down_list);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding3 = this.viewBinding;
        if (facialErrorSelectItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorSelectItemViewBinding2 = facialErrorSelectItemViewBinding3;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(facialErrorSelectItemViewBinding2.selectionListRecyclerView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView.hideSelectListView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding4 = FacialErrorSelectItemView.this.viewBinding;
                if (facialErrorSelectItemViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    facialErrorSelectItemViewBinding4 = null;
                }
                facialErrorSelectItemViewBinding4.selectionListRecyclerView.setVisibility(8);
            }
        });
    }

    private final void initLayout() {
        this.viewBinding = FacialErrorSelectItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    private final void initView() {
        this.facialSelectListAdapter = new FacialSelectListAdapter(this.itemValueList);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding = this.viewBinding;
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding2 = null;
        if (facialErrorSelectItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding = null;
        }
        facialErrorSelectItemViewBinding.selectionListRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding3 = this.viewBinding;
        if (facialErrorSelectItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding3 = null;
        }
        RecyclerView recyclerView = facialErrorSelectItemViewBinding3.selectionListRecyclerView;
        FacialSelectListAdapter facialSelectListAdapter = this.facialSelectListAdapter;
        if (facialSelectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facialSelectListAdapter");
            facialSelectListAdapter = null;
        }
        recyclerView.setAdapter(facialSelectListAdapter);
        FacialSelectListAdapter facialSelectListAdapter2 = this.facialSelectListAdapter;
        if (facialSelectListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facialSelectListAdapter");
            facialSelectListAdapter2 = null;
        }
        facialSelectListAdapter2.setOnSelectItemClickListener(new FacialSelectListAdapter.OnSelectItemClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView.initView.1
            @Override // com.disney.wdpro.facialpass.ui.views.adapter.FacialSelectListAdapter.OnSelectItemClickListener
            public void onSelectItemClick(int position, String value, View view) {
                Intrinsics.checkNotNullParameter(value, "value");
                FacialErrorSelectItemView facialErrorSelectItemView = FacialErrorSelectItemView.this;
                facialErrorSelectItemView.selectGidType = ((FacialSelectModel) facialErrorSelectItemView.itemValueList.get(position)).getCardType();
                OnSelectChangeListener onSelectChangeListener = FacialErrorSelectItemView.this.onSelectChangeListener;
                if (onSelectChangeListener != null) {
                    onSelectChangeListener.onCardTypeSelect();
                }
                FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding4 = FacialErrorSelectItemView.this.viewBinding;
                if (facialErrorSelectItemViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    facialErrorSelectItemViewBinding4 = null;
                }
                facialErrorSelectItemViewBinding4.valueTextview.setText(value);
                FacialErrorSelectItemView.this.hideSelectListView();
                FacialErrorSelectItemView.this.isSelectListViewShowed = false;
            }
        });
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding4 = this.viewBinding;
        if (facialErrorSelectItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorSelectItemViewBinding2 = facialErrorSelectItemViewBinding4;
        }
        facialErrorSelectItemViewBinding2.hintTextview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacialErrorSelectItemView.initView$lambda$0(this.f$0, view);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacialErrorSelectItemView.initView$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(FacialErrorSelectItemView facialErrorSelectItemView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialErrorSelectItemView.showSelectListView();
        facialErrorSelectItemView.isSelectListViewShowed = true;
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$1(FacialErrorSelectItemView facialErrorSelectItemView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (facialErrorSelectItemView.isSelectListViewShowed) {
            facialErrorSelectItemView.hideSelectListView();
        } else {
            facialErrorSelectItemView.showSelectListView();
        }
        facialErrorSelectItemView.isSelectListViewShowed = !facialErrorSelectItemView.isSelectListViewShowed;
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void showSelectListView() {
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding = this.viewBinding;
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding2 = null;
        if (facialErrorSelectItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding = null;
        }
        facialErrorSelectItemViewBinding.pullDownImageView.setImageResource(R.drawable.ic_pull_up_list);
        OnSelectChangeListener onSelectChangeListener = this.onSelectChangeListener;
        if (onSelectChangeListener != null) {
            onSelectChangeListener.onSelectListViewShowing(this, true);
        }
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding3 = this.viewBinding;
        if (facialErrorSelectItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding3 = null;
        }
        RecyclerView selectionListRecyclerView = facialErrorSelectItemViewBinding3.selectionListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(selectionListRecyclerView, "selectionListRecyclerView");
        if (selectionListRecyclerView.getVisibility() == 0) {
            return;
        }
        changeSelectStatus(true);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding4 = this.viewBinding;
        if (facialErrorSelectItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(facialErrorSelectItemViewBinding4.selectionListRecyclerView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding5 = this.viewBinding;
        if (facialErrorSelectItemViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorSelectItemViewBinding2 = facialErrorSelectItemViewBinding5;
        }
        facialErrorSelectItemViewBinding2.selectionListRecyclerView.setVisibility(0);
    }

    public final void changeSelectStatus(boolean isSelect) {
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding = this.viewBinding;
        if (facialErrorSelectItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding = null;
        }
        facialErrorSelectItemViewBinding.selectItemLayout.setBackgroundResource(isSelect ? R.drawable.bg_pass_verify_edit_shape_select : R.drawable.bg_pass_verify_edit_shape_normal);
    }

    public final String getSelectGidType() {
        return this.selectGidType;
    }

    public final void initCardList(List<GidTypeItem> gidList) {
        Intrinsics.checkNotNullParameter(gidList, "gidList");
        this.itemValueList.clear();
        int i = 0;
        for (GidTypeItem gidTypeItem : gidList) {
            int i2 = i + 1;
            this.itemValueList.add(new FacialSelectModel(gidTypeItem.getValue(), gidTypeItem.getKey(), i == 0));
            i = i2;
        }
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding = this.viewBinding;
        FacialSelectListAdapter facialSelectListAdapter = null;
        if (facialErrorSelectItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding = null;
        }
        facialErrorSelectItemViewBinding.hintTextview.setVisibility(this.itemValueList.isEmpty() ? 0 : 8);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding2 = this.viewBinding;
        if (facialErrorSelectItemViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding2 = null;
        }
        facialErrorSelectItemViewBinding2.hintTitleTextview.setVisibility(this.itemValueList.isEmpty() ? 8 : 0);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding3 = this.viewBinding;
        if (facialErrorSelectItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding3 = null;
        }
        facialErrorSelectItemViewBinding3.valueTextview.setVisibility(this.itemValueList.isEmpty() ? 8 : 0);
        FacialErrorSelectItemViewBinding facialErrorSelectItemViewBinding4 = this.viewBinding;
        if (facialErrorSelectItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorSelectItemViewBinding4 = null;
        }
        facialErrorSelectItemViewBinding4.valueTextview.setText(this.itemValueList.get(0).getValue());
        this.selectGidType = this.itemValueList.get(0).getCardType();
        FacialSelectListAdapter facialSelectListAdapter2 = this.facialSelectListAdapter;
        if (facialSelectListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facialSelectListAdapter");
        } else {
            facialSelectListAdapter = facialSelectListAdapter2;
        }
        facialSelectListAdapter.notifyDataSetChanged();
    }

    public final void setOnSelectChangeListener(OnSelectChangeListener onSelectChangeListener) {
        Intrinsics.checkNotNullParameter(onSelectChangeListener, "onSelectChangeListener");
        this.onSelectChangeListener = onSelectChangeListener;
    }
}
