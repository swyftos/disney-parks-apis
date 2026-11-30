package com.disney.hkdluilib.view.labelcontent;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewLabelContentListBinding;
import com.disney.hkdluilib.view.decoration.VerticalSpaceItemDecoration;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import j70.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u0007H\u0002J.\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewLabelContentListBinding;", "setDecorationSize", "", "decorationSizeRes", "setItemList", "list", "", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "onClickItem", "Lkotlin/Function1;", "bind", "displayModel", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LabelContentListView extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewLabelContentListBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LabelContentListView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setDecorationSize(int decorationSizeRes) {
        Object objValueOf;
        while (this.binding.recyclerview.getItemDecorationCount() > 0) {
            this.binding.recyclerview.y1(0);
        }
        RecyclerView recyclerView = this.binding.recyclerview;
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(decorationSizeRes)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(getResources().getDimensionPixelSize(d.margin_normal));
        }
        recyclerView.s(new VerticalSpaceItemDecoration(((Number) objValueOf).intValue()));
    }

    private final void setItemList(List<LabelContentDisplayModel> list, Function1<? super Integer, Unit> onClickItem) {
        RecyclerView recyclerView = this.binding.recyclerview;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        LabelContentAdapter labelContentAdapter = new LabelContentAdapter(onClickItem);
        labelContentAdapter.setItemList(list);
        recyclerView.setAdapter(labelContentAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void setItemList$default(LabelContentListView labelContentListView, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        labelContentListView.setItemList(list, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(LabelContentListDisplayModel displayModel) {
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        setContentDescription(displayModel.getContentDescriptionValue());
        setItemList(displayModel.getItemList(), displayModel.getOnClickItem());
        setDecorationSize(displayModel.getDecorationSizeRes());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LabelContentListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public LabelContentListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewLabelContentListBinding viewLabelContentListBindingInflate = ViewLabelContentListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewLabelContentListBindingInflate, "inflate(...)");
        this.binding = viewLabelContentListBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.LabelAndContentListView, 0, 0);
        try {
            setDecorationSize(typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentListView_decorationSize, -1));
            this.binding.recyclerview.setNestedScrollingEnabled(false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ LabelContentListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
