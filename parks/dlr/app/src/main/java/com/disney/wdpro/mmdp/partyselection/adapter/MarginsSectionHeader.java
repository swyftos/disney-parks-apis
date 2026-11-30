package com.disney.wdpro.mmdp.partyselection.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001aB/\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$MarginsSectionHeaderViewHolder;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$Model;", "", "marginTop", "marginBottom", "marginStart", "marginEnd", "<init>", "(IIII)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$MarginsSectionHeaderViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$MarginsSectionHeaderViewHolder;Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$Model;)V", "I", "getMarginTop", "()I", "getMarginBottom", "getMarginStart", "getMarginEnd", "Companion", "Model", "MarginsSectionHeaderViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MarginsSectionHeader implements com.disney.wdpro.commons.adapter.c<MarginsSectionHeaderViewHolder, Model> {
    public static final int VIEW_TYPE = 902;
    private final int marginBottom;
    private final int marginEnd;
    private final int marginStart;
    private final int marginTop;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$MarginsSectionHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "marginTop", "marginBottom", "marginStart", "marginEnd", "<init>", "(Landroid/view/ViewGroup;IIII)V", "Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$Model;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class MarginsSectionHeaderViewHolder extends RecyclerView.g0 {
        /* JADX WARN: Illegal instructions before constructor call */
        public MarginsSectionHeaderViewHolder(@NotNull ViewGroup viewGroup, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewInflate$default = ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_margin_section_header, false, 2, null);
            ViewGroup.LayoutParams layoutParams = viewInflate$default.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(MathKt.roundToInt(viewInflate$default.getResources().getDimension(i3)));
                marginLayoutParams.setMarginEnd(MathKt.roundToInt(viewInflate$default.getResources().getDimension(i4)));
                marginLayoutParams.topMargin = MathKt.roundToInt(viewInflate$default.getResources().getDimension(i));
                marginLayoutParams.bottomMargin = MathKt.roundToInt(viewInflate$default.getResources().getDimension(i2));
            }
            super(viewInflate$default);
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText(model.getHeaderText());
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/MarginsSectionHeader$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "headerText", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements com.disney.wdpro.commons.adapter.g {

        @NotNull
        private final String headerText;

        public Model(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "headerText");
            this.headerText = str;
        }

        @NotNull
        public final String getHeaderText() {
            return this.headerText;
        }

        public int getViewType() {
            return 902;
        }
    }

    public MarginsSectionHeader(int i, int i2, int i3, int i4) {
        this.marginTop = i;
        this.marginBottom = i2;
        this.marginStart = i3;
        this.marginEnd = i4;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MarginsSectionHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MarginsSectionHeaderViewHolder(parent, this.marginTop, this.marginBottom, this.marginStart, this.marginEnd);
    }

    public void onBindViewHolder(@NotNull MarginsSectionHeaderViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
