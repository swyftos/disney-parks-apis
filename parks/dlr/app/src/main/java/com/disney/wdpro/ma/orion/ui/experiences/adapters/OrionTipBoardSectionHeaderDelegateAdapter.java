package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.accessibility.MAAccessibilityFocusableTitleViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$OrionTipBoardSectionHeaderViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$OrionTipBoardSectionHeaderViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$OrionTipBoardSectionHeaderViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Model;)V", "Companion", "OrionTipBoardSectionHeaderViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSectionHeaderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<OrionTipBoardSectionHeaderViewHolder, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_tipboard_section_header_id;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionTipBoardSectionHeaderDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$OrionTipBoardSectionHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Model;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "sectionTitle", "Landroid/widget/TextView;", "Landroid/widget/FrameLayout;", "orionCtaContainer", "Landroid/widget/FrameLayout;", "ctaTextView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrionTipBoardSectionHeaderViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final TextView ctaTextView;

        @NotNull
        private final FrameLayout orionCtaContainer;

        @NotNull
        private final TextView sectionTitle;
        final /* synthetic */ OrionTipBoardSectionHeaderDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionTipBoardSectionHeaderViewHolder(@NotNull OrionTipBoardSectionHeaderDelegateAdapter orionTipBoardSectionHeaderDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = orionTipBoardSectionHeaderDelegateAdapter;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.orion_sticky_header_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.orion_sticky_header_title_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.sectionTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.orion_sticky_header_cta_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.orionCtaContainer = (FrameLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.orion_cta_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ctaTextView = (TextView) viewFindViewById3;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(item.getAccessibilityRole(), this.sectionTitle);
            applyContainerConfig(this.container, item.getContainerConfig());
            MATextStyleConfigKt.applyTextConfig(this.sectionTitle, item.getTextStyleConfig());
            this.sectionTitle.setImportantForAccessibility(1);
            if (item.getCtaConfig() != null) {
                this.orionCtaContainer.setVisibility(0);
            } else {
                this.orionCtaContainer.setVisibility(8);
            }
            MACtaConfigKt.applyCTAConfig(this.ctaTextView, item.getCtaConfig(), this.orionCtaContainer);
            r0.n0(this.ctaTextView, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardSectionHeaderDelegateAdapter$OrionTipBoardSectionHeaderViewHolder$bind$1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OrionTipBoardSectionHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new OrionTipBoardSectionHeaderViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.orion_tipboard_sticky_header, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull OrionTipBoardSectionHeaderViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001a\u001a\u00020\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J=\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardSectionHeaderDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/accessibility/MAAccessibilityFocusableTitleViewType;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "textStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "accessibilityFocusId", "", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;ILcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getAccessibilityFocusId", "()I", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MAStickyViewType, MAAccessibilityFocusableTitleViewType {
        public static final int $stable = 8;
        private final int accessibilityFocusId;

        @NotNull
        private final MAAccessibleViewType accessibilityRole;

        @NotNull
        private final MAContainerConfig containerConfig;

        @Nullable
        private final MACtaConfig ctaConfig;

        @NotNull
        private final MATextStyleConfig textStyleConfig;

        public Model(@NotNull MAContainerConfig mAContainerConfig, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable MACtaConfig mACtaConfig, int i, @NotNull MAAccessibleViewType mAAccessibleViewType) {
            Intrinsics.checkNotNullParameter(mAContainerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyleConfig");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "accessibilityRole");
            this.containerConfig = mAContainerConfig;
            this.textStyleConfig = mATextStyleConfig;
            this.ctaConfig = mACtaConfig;
            this.accessibilityFocusId = i;
            this.accessibilityRole = mAAccessibleViewType;
        }

        public static /* synthetic */ Model copy$default(Model model, MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, MACtaConfig mACtaConfig, int i, MAAccessibleViewType mAAccessibleViewType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mAContainerConfig = model.containerConfig;
            }
            if ((i2 & 2) != 0) {
                mATextStyleConfig = model.textStyleConfig;
            }
            if ((i2 & 4) != 0) {
                mACtaConfig = model.ctaConfig;
            }
            if ((i2 & 8) != 0) {
                i = model.accessibilityFocusId;
            }
            if ((i2 & 16) != 0) {
                mAAccessibleViewType = model.accessibilityRole;
            }
            MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
            MACtaConfig mACtaConfig2 = mACtaConfig;
            return model.copy(mAContainerConfig, mATextStyleConfig, mACtaConfig2, i, mAAccessibleViewType2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.textStyleConfig.getTextWithAccessibility().getText(), ((Model) other).textStyleConfig.getTextWithAccessibility().getText());
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAccessibilityFocusId() {
            return this.accessibilityFocusId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @NotNull
        public final Model copy(@NotNull MAContainerConfig containerConfig, @NotNull MATextStyleConfig textStyleConfig, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(textStyleConfig, "textStyleConfig");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            return new Model(containerConfig, textStyleConfig, ctaConfig, accessibilityFocusId, accessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.containerConfig, model.containerConfig) && Intrinsics.areEqual(this.textStyleConfig, model.textStyleConfig) && Intrinsics.areEqual(this.ctaConfig, model.ctaConfig) && this.accessibilityFocusId == model.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityRole, model.accessibilityRole);
        }

        public int getAccessibilityFocusId() {
            return this.accessibilityFocusId;
        }

        @NotNull
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @NotNull
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @Nullable
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        @NotNull
        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        public int getViewType() {
            return OrionTipBoardSectionHeaderDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((this.containerConfig.hashCode() * 31) + this.textStyleConfig.hashCode()) * 31;
            MACtaConfig mACtaConfig = this.ctaConfig;
            return ((((iHashCode + (mACtaConfig == null ? 0 : mACtaConfig.hashCode())) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityRole.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return compareContentTo(other);
        }

        @NotNull
        public String toString() {
            return "Model(containerConfig=" + this.containerConfig + ", textStyleConfig=" + this.textStyleConfig + ", ctaConfig=" + this.ctaConfig + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public /* synthetic */ Model(MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, MACtaConfig mACtaConfig, int i, MAAccessibleViewType mAAccessibleViewType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAContainerConfig, mATextStyleConfig, (i2 & 4) != 0 ? null : mACtaConfig, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? MAAccessibleViewType.Header.INSTANCE : mAAccessibleViewType);
        }
    }
}
