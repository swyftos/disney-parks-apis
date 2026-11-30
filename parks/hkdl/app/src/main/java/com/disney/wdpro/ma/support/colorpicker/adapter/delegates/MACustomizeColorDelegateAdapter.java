package com.disney.wdpro.ma.support.colorpicker.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.databinding.MaCustomizeColorItemViewBinding;
import com.disney.wdpro.ma.support.colorpicker.view.MAColorCustomizeView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$ViewHolder;", "holder", "item", MMEConstants.EMPTY, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;", "Companion", "ViewHolder", "Model", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MACustomizeColorDelegateAdapter implements c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_customize_color_view_type;
    private final MAColorCustomizeView.Listener listener;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Companion;", MMEConstants.EMPTY, "<init>", "()V", "VIEW_TYPE", MMEConstants.EMPTY, "getVIEW_TYPE", "()I", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MACustomizeColorDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "state", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "<init>", "(Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;)V", "getState", "()Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "compareContentTo", MMEConstants.EMPTY, "other", "isTheSameAs", "getViewType", MMEConstants.EMPTY, "component1", "copy", "equals", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final MAColorCustomizeView.ColorPickerState state;

        public Model(MAColorCustomizeView.ColorPickerState colorPickerState) {
            Intrinsics.checkNotNullParameter(colorPickerState, "state");
            this.state = colorPickerState;
        }

        public static /* synthetic */ Model copy$default(Model model, MAColorCustomizeView.ColorPickerState colorPickerState, int i, Object obj) {
            if ((i & 1) != 0) {
                colorPickerState = model.state;
            }
            return model.copy(colorPickerState);
        }

        public boolean compareContentTo(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.state, ((Model) other).state);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAColorCustomizeView.ColorPickerState getState() {
            return this.state;
        }

        public final Model copy(MAColorCustomizeView.ColorPickerState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Model(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.state, ((Model) other).state);
        }

        public final MAColorCustomizeView.ColorPickerState getState() {
            return this.state;
        }

        public int getViewType() {
            return MACustomizeColorDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public boolean isTheSameAs(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.state, ((Model) other).state);
        }

        public String toString() {
            return "Model(state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaCustomizeColorItemViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter;Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaCustomizeColorItemViewBinding;)V", "Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Model;", "item", MMEConstants.EMPTY, "bind", "(Lcom/disney/wdpro/ma/support/colorpicker/adapter/delegates/MACustomizeColorDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView;", "colorPickerView", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView;", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public final class ViewHolder extends RecyclerView.f0 {
        private final MAColorCustomizeView colorPickerView;
        final /* synthetic */ MACustomizeColorDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MACustomizeColorDelegateAdapter mACustomizeColorDelegateAdapter, MaCustomizeColorItemViewBinding maCustomizeColorItemViewBinding) {
            super(maCustomizeColorItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(maCustomizeColorItemViewBinding, "binding");
            this.this$0 = mACustomizeColorDelegateAdapter;
            MAColorCustomizeView mAColorCustomizeView = maCustomizeColorItemViewBinding.customizeColorView;
            Intrinsics.checkNotNullExpressionValue(mAColorCustomizeView, "customizeColorView");
            this.colorPickerView = mAColorCustomizeView;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(Model item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            MAColorCustomizeView.initView$default(this.colorPickerView, item.getState(), this.this$0.listener, null, null, null, 28, null);
        }
    }

    @Inject
    public MACustomizeColorDelegateAdapter(MAColorCustomizeView.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, g gVar, List list) {
        super.onBindViewHolder(f0Var, gVar, list);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaCustomizeColorItemViewBinding maCustomizeColorItemViewBindingInflate = MaCustomizeColorItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maCustomizeColorItemViewBindingInflate, "inflate(...)");
        return new ViewHolder(this, maCustomizeColorItemViewBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
