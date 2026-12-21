package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutAdapter;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ButtonsLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ#\u0010\u0013\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ButtonsLayoutView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "invalidateView", "()V", "", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "roundedButtonViewStates", "setButtons", "(Ljava/util/List;)V", "clear", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setAdapterWithListener", "(Ljava/util/List;Ljava/lang/Object;)V", "Lcom/go/disney/disneycruise/common/adapter/ButtonsLayoutAdapter;", "buttonsLayoutAdapter", "Lcom/go/disney/disneycruise/common/adapter/ButtonsLayoutAdapter;", "", "buttonViewStateList", "Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nButtonsLayoutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ButtonsLayoutView.kt\ncom/go/disney/disneycruise/common/view/ButtonsLayoutView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1863#2,2:90\n*S KotlinDebug\n*F\n+ 1 ButtonsLayoutView.kt\ncom/go/disney/disneycruise/common/view/ButtonsLayoutView\n*L\n68#1:90,2\n*E\n"})
public final class ButtonsLayoutView extends RecyclerView {
    private final List<RoundedButtonViewState> buttonViewStateList;
    private ButtonsLayoutAdapter buttonsLayoutAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonsLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.buttonsLayoutAdapter = new ButtonsLayoutAdapter(defaultConstructorMarker, 1, defaultConstructorMarker);
        this.buttonViewStateList = new ArrayList();
        setAdapter(this.buttonsLayoutAdapter);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setButtons(List<? extends RoundedButtonViewState> roundedButtonViewStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(roundedButtonViewStates, "roundedButtonViewStates");
        clear();
        this.buttonViewStateList.addAll(roundedButtonViewStates);
        invalidateView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void clear() throws NoWhenBranchMatchedException {
        removeAllViews();
        this.buttonViewStateList.clear();
        this.buttonsLayoutAdapter.clearItemsAndNotify();
        invalidateView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void invalidateView() throws NoWhenBranchMatchedException {
        GridLayoutManager linearLayoutManager;
        if (this.buttonViewStateList.size() > 1) {
            getLayoutParams().width = -1;
            linearLayoutManager = new GridLayoutManager(getContext(), 2);
        } else {
            getLayoutParams().width = -1;
            linearLayoutManager = new LinearLayoutManager(getContext());
        }
        setLayoutManager(linearLayoutManager);
        for (RoundedButtonViewState roundedButtonViewState : this.buttonViewStateList) {
            if (!(roundedButtonViewState instanceof RoundedButtonModel)) {
                throw new NoWhenBranchMatchedException();
            }
            this.buttonsLayoutAdapter.addViewTypeOnceAndNotify(new RoundedButtonRM(roundedButtonViewState));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setAdapterWithListener(List<? extends RoundedButtonViewState> roundedButtonViewStates, Object listener) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(roundedButtonViewStates, "roundedButtonViewStates");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ButtonsLayoutAdapter buttonsLayoutAdapter = new ButtonsLayoutAdapter(listener);
        this.buttonsLayoutAdapter = buttonsLayoutAdapter;
        setAdapter(buttonsLayoutAdapter);
        setButtons(roundedButtonViewStates);
    }
}
