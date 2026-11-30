package com.disney.wdpro.mmdp.manage.adapter;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$ViewHolder;Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class NoPassesDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 503;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "noPassesTitleAccessibilityText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "noPassesMessageAccessibilityText", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getNoPassesTitleAccessibilityText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getNoPassesMessageAccessibilityText", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "hashCode", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MmdpAccessibilityText noPassesMessageAccessibilityText;

        @NotNull
        private final MmdpAccessibilityText noPassesTitleAccessibilityText;

        public Model(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2) {
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "noPassesTitleAccessibilityText");
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "noPassesMessageAccessibilityText");
            this.noPassesTitleAccessibilityText = mmdpAccessibilityText;
            this.noPassesMessageAccessibilityText = mmdpAccessibilityText2;
        }

        public static /* synthetic */ Model copy$default(Model model, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, int i, Object obj) {
            if ((i & 1) != 0) {
                mmdpAccessibilityText = model.noPassesTitleAccessibilityText;
            }
            if ((i & 2) != 0) {
                mmdpAccessibilityText2 = model.noPassesMessageAccessibilityText;
            }
            return model.copy(mmdpAccessibilityText, mmdpAccessibilityText2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MmdpAccessibilityText getNoPassesTitleAccessibilityText() {
            return this.noPassesTitleAccessibilityText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MmdpAccessibilityText getNoPassesMessageAccessibilityText() {
            return this.noPassesMessageAccessibilityText;
        }

        @NotNull
        public final Model copy(@NotNull MmdpAccessibilityText noPassesTitleAccessibilityText, @NotNull MmdpAccessibilityText noPassesMessageAccessibilityText) {
            Intrinsics.checkNotNullParameter(noPassesTitleAccessibilityText, "noPassesTitleAccessibilityText");
            Intrinsics.checkNotNullParameter(noPassesMessageAccessibilityText, "noPassesMessageAccessibilityText");
            return new Model(noPassesTitleAccessibilityText, noPassesMessageAccessibilityText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.noPassesTitleAccessibilityText, model.noPassesTitleAccessibilityText) && Intrinsics.areEqual(this.noPassesMessageAccessibilityText, model.noPassesMessageAccessibilityText);
        }

        @NotNull
        public final MmdpAccessibilityText getNoPassesMessageAccessibilityText() {
            return this.noPassesMessageAccessibilityText;
        }

        @NotNull
        public final MmdpAccessibilityText getNoPassesTitleAccessibilityText() {
            return this.noPassesTitleAccessibilityText;
        }

        public int getViewType() {
            return 503;
        }

        public int hashCode() {
            return (this.noPassesTitleAccessibilityText.hashCode() * 31) + this.noPassesMessageAccessibilityText.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        public String toString() {
            return "Model(noPassesTitleAccessibilityText=" + this.noPassesTitleAccessibilityText + ", noPassesMessageAccessibilityText=" + this.noPassesMessageAccessibilityText + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "noPassesTitle", "Landroid/widget/TextView;", "noPassesDescription", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        private final TextView noPassesDescription;
        private final TextView noPassesTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_manage_passes_empty, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.noPassesTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.noPassesTitle);
            this.noPassesDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.noPassesDescription);
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            TextView textView = this.noPassesTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "noPassesTitle");
            AccessibilityExtensionsKt.setTextWithContentDescription(textView, model.getNoPassesTitleAccessibilityText());
            TextView textView2 = this.noPassesDescription;
            Intrinsics.checkNotNullExpressionValue(textView2, "noPassesDescription");
            AccessibilityExtensionsKt.setTextWithContentDescription(textView2, model.getNoPassesMessageAccessibilityText());
        }
    }

    @Inject
    public NoPassesDelegateAdapter() {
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
