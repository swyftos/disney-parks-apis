package com.disney.wdpro.mmdp.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$ViewHolder;Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class TitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 201;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "accessibilityText", "", "isHeading", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Z)V", "", "getViewType", "()I", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getAccessibilityText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "Z", "()Z", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @NotNull
        private final MmdpAccessibilityText accessibilityText;
        private final boolean isHeading;

        public Model(@NotNull MmdpAccessibilityText mmdpAccessibilityText, boolean z) {
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "accessibilityText");
            this.accessibilityText = mmdpAccessibilityText;
            this.isHeading = z;
        }

        @NotNull
        public final MmdpAccessibilityText getAccessibilityText() {
            return this.accessibilityText;
        }

        public int getViewType() {
            return 201;
        }

        /* JADX INFO: renamed from: isHeading, reason: from getter */
        public final boolean getIsHeading() {
            return this.isHeading;
        }

        public /* synthetic */ Model(MmdpAccessibilityText mmdpAccessibilityText, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mmdpAccessibilityText, (i & 2) != 0 ? true : z);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "title", "Landroid/widget/TextView;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        final /* synthetic */ TitleDelegateAdapter this$0;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull TitleDelegateAdapter titleDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mmdp_quick_tips_title_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = titleDelegateAdapter;
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.itemTitle);
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getIsHeading()) {
                TextView textView = this.title;
                Intrinsics.checkNotNullExpressionValue(textView, "title");
                AccessibilityExtensionsKt.setTextWithContentDescriptionAsHeading(textView, item.getAccessibilityText());
            } else {
                TextView textView2 = this.title;
                Intrinsics.checkNotNullExpressionValue(textView2, "title");
                AccessibilityExtensionsKt.setTextWithContentDescription(textView2, item.getAccessibilityText());
            }
        }
    }

    @Inject
    public TitleDelegateAdapter() {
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
