package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.OrionNoExperiencesBinding;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGenieNoExperiencesDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 833;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionNoExperiencesBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/databinding/OrionNoExperiencesBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionNoExperiencesBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionNoExperiencesBinding;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "textViewContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "noExperiencesText", "Landroid/widget/TextView;", "noExperiencesCta", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final OrionNoExperiencesBinding binding;

        @NotNull
        private final TextView noExperiencesCta;

        @NotNull
        private final TextView noExperiencesText;

        @NotNull
        private final ConstraintLayout textViewContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionNoExperiencesBinding orionNoExperiencesBinding) {
            super(orionNoExperiencesBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionNoExperiencesBinding, "binding");
            this.binding = orionNoExperiencesBinding;
            ConstraintLayout constraintLayout = orionNoExperiencesBinding.clTextContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "clTextContainer");
            this.textViewContainer = constraintLayout;
            TextView textView = orionNoExperiencesBinding.noExperiencesText;
            Intrinsics.checkNotNullExpressionValue(textView, "noExperiencesText");
            this.noExperiencesText = textView;
            TextView textView2 = orionNoExperiencesBinding.noExperiencesCta;
            Intrinsics.checkNotNullExpressionValue(textView2, "noExperiencesCta");
            this.noExperiencesCta = textView2;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            MATextStyleConfigKt.applyTextConfig(this.noExperiencesText, model.getTextConfig());
            MACtaConfigKt.applyCTAConfig(this.noExperiencesCta, model.getCtaConfig(), this.textViewContainer);
        }

        @NotNull
        public final OrionNoExperiencesBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionNoExperiencesBinding orionNoExperiencesBindingInflate = OrionNoExperiencesBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionNoExperiencesBindingInflate, "inflate(...)");
        return new ViewHolder(orionNoExperiencesBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieNoExperiencesDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/experiences/views/MADividerDecorationViewType;", "textConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "dividerSize", "", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;ILcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;)V", "getTextConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "getDividerSize", "()I", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "getDividerDecorationHeight", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MADividerDecorationViewType {
        public static final int $stable = 8;

        @Nullable
        private final MACtaConfig ctaConfig;
        private final int dividerSize;

        @NotNull
        private final MATextStyleConfig textConfig;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, int i, @Nullable MACtaConfig mACtaConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textConfig");
            this.textConfig = mATextStyleConfig;
            this.dividerSize = i;
            this.ctaConfig = mACtaConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, MATextStyleConfig mATextStyleConfig, int i, MACtaConfig mACtaConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mATextStyleConfig = model.textConfig;
            }
            if ((i2 & 2) != 0) {
                i = model.dividerSize;
            }
            if ((i2 & 4) != 0) {
                mACtaConfig = model.ctaConfig;
            }
            return model.copy(mATextStyleConfig, i, mACtaConfig);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).textConfig, this.textConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDividerSize() {
            return this.dividerSize;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        @NotNull
        public final Model copy(@NotNull MATextStyleConfig textConfig, int dividerSize, @Nullable MACtaConfig ctaConfig) {
            Intrinsics.checkNotNullParameter(textConfig, "textConfig");
            return new Model(textConfig, dividerSize, ctaConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.textConfig, model.textConfig) && this.dividerSize == model.dividerSize && Intrinsics.areEqual(this.ctaConfig, model.ctaConfig);
        }

        @Nullable
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        @Override // com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType
        public int getDividerDecorationHeight() {
            return this.dividerSize;
        }

        public final int getDividerSize() {
            return this.dividerSize;
        }

        @NotNull
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        public int getViewType() {
            return 833;
        }

        public int hashCode() {
            int iHashCode = ((this.textConfig.hashCode() * 31) + Integer.hashCode(this.dividerSize)) * 31;
            MACtaConfig mACtaConfig = this.ctaConfig;
            return iHashCode + (mACtaConfig == null ? 0 : mACtaConfig.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).textConfig, this.textConfig);
        }

        @NotNull
        public String toString() {
            return "Model(textConfig=" + this.textConfig + ", dividerSize=" + this.dividerSize + ", ctaConfig=" + this.ctaConfig + ")";
        }

        public /* synthetic */ Model(MATextStyleConfig mATextStyleConfig, int i, MACtaConfig mACtaConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mATextStyleConfig, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : mACtaConfig);
        }
    }
}
