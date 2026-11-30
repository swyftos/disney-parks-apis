package com.disney.wdpro.mmdp.common.adapter;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$ViewHolder;", "Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$ViewHolder;Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$Model;)V", "Companion", "ViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DisclaimerTextDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 202;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "infoText", "", "textColor", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "viewMargins", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;ILcom/disney/wdpro/mmdp/common/ui/ViewMargins;)V", "getViewType", "()I", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getInfoText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "I", "getTextColor", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "getViewMargins", "()Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @NotNull
        private final MmdpAccessibilityText infoText;
        private final int textColor;

        @Nullable
        private final ViewMargins viewMargins;

        public Model(@NotNull MmdpAccessibilityText mmdpAccessibilityText, int i, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "infoText");
            this.infoText = mmdpAccessibilityText;
            this.textColor = i;
            this.viewMargins = viewMargins;
        }

        @NotNull
        public final MmdpAccessibilityText getInfoText() {
            return this.infoText;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return 202;
        }

        public /* synthetic */ Model(MmdpAccessibilityText mmdpAccessibilityText, int i, ViewMargins viewMargins, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mmdpAccessibilityText, (i2 & 2) != 0 ? R.color.text_dark_blue : i, (i2 & 4) != 0 ? null : viewMargins);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "viewMargins", "", "setMargins", "(Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;)V", "Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$Model;", "item", "bind", "(Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA$Model;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "title", "Landroid/widget/TextView;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        final /* synthetic */ DisclaimerTextDA this$0;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull DisclaimerTextDA disclaimerTextDA, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_disclaimer_text_item, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = disclaimerTextDA;
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.itemTitle);
        }

        private final void setMargins(ViewMargins viewMargins) {
            if (viewMargins != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                Resources resources = ((RecyclerView.g0) this).itemView.getResources();
                layoutParams.setMargins(resources.getDimensionPixelSize(viewMargins.getLeftMargin()), resources.getDimensionPixelSize(viewMargins.getTopMargin()), resources.getDimensionPixelSize(viewMargins.getRightMargin()), resources.getDimensionPixelSize(viewMargins.getBottomMargin()));
                ((RecyclerView.g0) this).itemView.setLayoutParams(layoutParams);
            }
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getInfoText().getText());
            this.title.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), item.getTextColor()));
            ((RecyclerView.g0) this).itemView.setContentDescription(item.getInfoText().getAccessibilityText());
            setMargins(item.getViewMargins());
        }
    }

    @Inject
    public DisclaimerTextDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
