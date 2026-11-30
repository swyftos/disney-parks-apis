package com.disney.hkdluilib.view.labelcontent;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u001f\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentAdapter$LabelContentViewHolder;", "Lkotlin/Function1;", "", "", "onClickItem", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/hkdluilib/view/labelcontent/LabelContentAdapter$LabelContentViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/hkdluilib/view/labelcontent/LabelContentAdapter$LabelContentViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "value", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "LabelContentViewHolder", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LabelContentAdapter extends RecyclerView.h<LabelContentViewHolder> {
    public static final int $stable = 8;
    private List<LabelContentDisplayModel> itemList;
    private final Function1<Integer, Unit> onClickItem;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentAdapter$LabelContentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentView;", "labelContentView", "<init>", "(Lcom/disney/hkdluilib/view/labelcontent/LabelContentView;)V", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentView;", "getLabelContentView", "()Lcom/disney/hkdluilib/view/labelcontent/LabelContentView;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LabelContentViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final LabelContentView labelContentView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LabelContentViewHolder(LabelContentView labelContentView) {
            super(labelContentView);
            Intrinsics.checkNotNullParameter(labelContentView, "labelContentView");
            this.labelContentView = labelContentView;
        }

        public final LabelContentView getLabelContentView() {
            return this.labelContentView;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LabelContentAdapter() {
        Function1 function1 = null;
        this(function1, 1, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(LabelContentAdapter labelContentAdapter, int i) {
        Function1<Integer, Unit> function1 = labelContentAdapter.onClickItem;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<LabelContentDisplayModel> getItemList() {
        return this.itemList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItemList(List<LabelContentDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.itemList = list;
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LabelContentAdapter(Function1<? super Integer, Unit> function1) {
        this.onClickItem = function1;
        this.itemList = new ArrayList();
    }

    public void onBindViewHolder(LabelContentViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getLabelContentView().bind(LabelContentDisplayModel.copy$default(this.itemList.get(position), null, null, null, new Function0() { // from class: com.disney.hkdluilib.view.labelcontent.a
            public final Object invoke() {
                return LabelContentAdapter.onBindViewHolder$lambda$0$0(this.a, position);
            }
        }, null, null, 0, 0, 0, 0.0f, 0, 0, null, null, null, 0, 0, 0, 0, 524279, null));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.hkdluilib.view.labelcontent.LabelContentView] */
    public LabelContentViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? labelContentView = new LabelContentView(context, null, 0, 6, null);
        labelContentView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new LabelContentViewHolder(labelContentView);
    }

    public /* synthetic */ LabelContentAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }
}
