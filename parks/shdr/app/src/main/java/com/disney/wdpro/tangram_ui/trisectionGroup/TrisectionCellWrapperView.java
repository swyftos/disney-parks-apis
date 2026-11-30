package com.disney.wdpro.tangram_ui.trisectionGroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.tangram_ui.databinding.ViewTrisectionGroupWrapperBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/trisectionGroup/TrisectionCellWrapperView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewTrisectionGroupWrapperBinding;", "viewList", "", "Landroid/view/ViewGroup;", "getViewList", "()Ljava/util/List;", "init", "", "clear", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TrisectionCellWrapperView extends FrameLayout {
    private final ViewTrisectionGroupWrapperBinding viewBinding;
    private final List<ViewGroup> viewList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrisectionCellWrapperView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrisectionCellWrapperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrisectionCellWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewTrisectionGroupWrapperBinding viewTrisectionGroupWrapperBindingInflate = ViewTrisectionGroupWrapperBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewTrisectionGroupWrapperBindingInflate, "inflate(...)");
        this.viewBinding = viewTrisectionGroupWrapperBindingInflate;
        this.viewList = new ArrayList();
        init();
    }

    public /* synthetic */ TrisectionCellWrapperView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void init() {
        addView(this.viewBinding.getRoot());
        List<ViewGroup> list = this.viewList;
        FrameLayout sectionOne = this.viewBinding.trisectionGroupView.sectionOne;
        Intrinsics.checkNotNullExpressionValue(sectionOne, "sectionOne");
        list.add(sectionOne);
        List<ViewGroup> list2 = this.viewList;
        FrameLayout sectionTwo = this.viewBinding.trisectionGroupView.sectionTwo;
        Intrinsics.checkNotNullExpressionValue(sectionTwo, "sectionTwo");
        list2.add(sectionTwo);
        List<ViewGroup> list3 = this.viewList;
        FrameLayout sectionThree = this.viewBinding.trisectionGroupView.sectionThree;
        Intrinsics.checkNotNullExpressionValue(sectionThree, "sectionThree");
        list3.add(sectionThree);
    }

    public final void clear() {
        Iterator<T> it = this.viewList.iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).removeAllViews();
        }
    }

    public final List<ViewGroup> getViewList() {
        return this.viewList;
    }
}
