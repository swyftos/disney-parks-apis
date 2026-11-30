package com.disney.wdpro.mmdp.common.adapter;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$ViewHolder;Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DividerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 207;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewMargins", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "<init>", "(Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;)V", "getViewMargins", "()Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "hashCode", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @Nullable
        private final ViewMargins viewMargins;

        /* JADX WARN: Illegal instructions before constructor call */
        public Model() {
            ViewMargins viewMargins = null;
            this(viewMargins, 1, viewMargins);
        }

        public static /* synthetic */ Model copy$default(Model model, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                viewMargins = model.viewMargins;
            }
            return model.copy(viewMargins);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final Model copy(@Nullable ViewMargins viewMargins) {
            return new Model(viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.viewMargins, ((Model) other).viewMargins);
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return 207;
        }

        public int hashCode() {
            ViewMargins viewMargins = this.viewMargins;
            if (viewMargins == null) {
                return 0;
            }
            return viewMargins.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this, other);
        }

        @NotNull
        public String toString() {
            return "Model(viewMargins=" + this.viewMargins + ")";
        }

        public Model(@Nullable ViewMargins viewMargins) {
            this.viewMargins = viewMargins;
        }

        public /* synthetic */ Model(ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : viewMargins);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "viewMargins", "", "setMargins", "(Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;)V", "Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$Model;", "model", "bind", "(Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter$Model;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_divider, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
        }

        private final void setMargins(ViewMargins viewMargins) {
            if (viewMargins != null) {
                Resources resources = ((RecyclerView.g0) this).itemView.getResources();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, resources.getDimensionPixelSize(R.dimen.mmdp_divider_height));
                layoutParams.setMargins(resources.getDimensionPixelSize(viewMargins.getLeftMargin()), resources.getDimensionPixelSize(viewMargins.getTopMargin()), resources.getDimensionPixelSize(viewMargins.getRightMargin()), resources.getDimensionPixelSize(viewMargins.getBottomMargin()));
                ((RecyclerView.g0) this).itemView.setLayoutParams(layoutParams);
            }
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            setMargins(model.getViewMargins());
        }
    }

    @Inject
    public DividerDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
