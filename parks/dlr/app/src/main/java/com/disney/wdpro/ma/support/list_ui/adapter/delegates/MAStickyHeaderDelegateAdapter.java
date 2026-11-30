package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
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

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0011\u0012\u0010B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;)V", "Companion", "MAStickyHeaderViewHolder", "MAStickyHeaderViewType", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAStickyHeaderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MAStickyHeaderViewHolder, MAStickyHeaderViewType>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_sticky_header_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAStickyHeaderDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "sectionTitle", "Landroid/widget/TextView;", "ctaTextView", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAStickyHeaderViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final TextView ctaTextView;

        @NotNull
        private final TextView sectionTitle;
        final /* synthetic */ MAStickyHeaderDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAStickyHeaderViewHolder(@NotNull MAStickyHeaderDelegateAdapter mAStickyHeaderDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAStickyHeaderDelegateAdapter;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.ma_sticky_header_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.ma_sticky_header_title_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.sectionTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ma_cta_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ctaTextView = (TextView) viewFindViewById2;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull MAStickyHeaderViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(item.getAccessibilityRole(), this.container);
            applyContainerConfig(this.container, item.getContainerConfig());
            MATextStyleConfigKt.applyTextConfig(this.sectionTitle, item.getTextStyleConfig());
            this.sectionTitle.setImportantForAccessibility(2);
            if (item.getCtaConfig() != null) {
                this.ctaTextView.setVisibility(0);
            } else {
                this.ctaTextView.setVisibility(8);
            }
            MACtaConfigKt.applyCTAConfig(this.ctaTextView, item.getCtaConfig(), this.container);
        }
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    @NotNull
    public MAStickyHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAStickyHeaderViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_sticky_header_title, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MAStickyHeaderViewHolder holder, @NotNull MAStickyHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BK\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0001H\u0016J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0001H\u0016J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003JQ\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/accessibility/MAAccessibilityFocusableTitleViewType;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "textStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "isSticky", "", "shouldPush", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "accessibilityFocusId", "", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;ZZLcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;ILcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "()Z", "getShouldPush", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getAccessibilityFocusId", "()I", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getViewType", "compareContentTo", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAStickyHeaderViewType implements MADiffUtilAdapterItem, MAStickyViewType, MAAccessibilityFocusableTitleViewType {
        private final int accessibilityFocusId;

        @NotNull
        private final MAAccessibleViewType accessibilityRole;

        @NotNull
        private final MAContainerConfig containerConfig;

        @Nullable
        private final MACtaConfig ctaConfig;
        private final boolean isSticky;
        private final boolean shouldPush;

        @NotNull
        private final MATextStyleConfig textStyleConfig;

        public MAStickyHeaderViewType(@NotNull MAContainerConfig mAContainerConfig, @NotNull MATextStyleConfig mATextStyleConfig, boolean z, boolean z2, @Nullable MACtaConfig mACtaConfig, int i, @NotNull MAAccessibleViewType mAAccessibleViewType) {
            Intrinsics.checkNotNullParameter(mAContainerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyleConfig");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "accessibilityRole");
            this.containerConfig = mAContainerConfig;
            this.textStyleConfig = mATextStyleConfig;
            this.isSticky = z;
            this.shouldPush = z2;
            this.ctaConfig = mACtaConfig;
            this.accessibilityFocusId = i;
            this.accessibilityRole = mAAccessibleViewType;
        }

        public static /* synthetic */ MAStickyHeaderViewType copy$default(MAStickyHeaderViewType mAStickyHeaderViewType, MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, boolean z, boolean z2, MACtaConfig mACtaConfig, int i, MAAccessibleViewType mAAccessibleViewType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mAContainerConfig = mAStickyHeaderViewType.containerConfig;
            }
            if ((i2 & 2) != 0) {
                mATextStyleConfig = mAStickyHeaderViewType.textStyleConfig;
            }
            if ((i2 & 4) != 0) {
                z = mAStickyHeaderViewType.isSticky;
            }
            if ((i2 & 8) != 0) {
                z2 = mAStickyHeaderViewType.shouldPush;
            }
            if ((i2 & 16) != 0) {
                mACtaConfig = mAStickyHeaderViewType.ctaConfig;
            }
            if ((i2 & 32) != 0) {
                i = mAStickyHeaderViewType.accessibilityFocusId;
            }
            if ((i2 & 64) != 0) {
                mAAccessibleViewType = mAStickyHeaderViewType.accessibilityRole;
            }
            int i3 = i;
            MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
            MACtaConfig mACtaConfig2 = mACtaConfig;
            boolean z3 = z;
            return mAStickyHeaderViewType.copy(mAContainerConfig, mATextStyleConfig, z3, z2, mACtaConfig2, i3, mAAccessibleViewType2);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MAStickyHeaderViewType) && Intrinsics.areEqual(other, this);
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

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSticky() {
            return this.isSticky;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShouldPush() {
            return this.shouldPush;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getAccessibilityFocusId() {
            return this.accessibilityFocusId;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @NotNull
        public final MAStickyHeaderViewType copy(@NotNull MAContainerConfig containerConfig, @NotNull MATextStyleConfig textStyleConfig, boolean isSticky, boolean shouldPush, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(textStyleConfig, "textStyleConfig");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            return new MAStickyHeaderViewType(containerConfig, textStyleConfig, isSticky, shouldPush, ctaConfig, accessibilityFocusId, accessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAStickyHeaderViewType)) {
                return false;
            }
            MAStickyHeaderViewType mAStickyHeaderViewType = (MAStickyHeaderViewType) other;
            return Intrinsics.areEqual(this.containerConfig, mAStickyHeaderViewType.containerConfig) && Intrinsics.areEqual(this.textStyleConfig, mAStickyHeaderViewType.textStyleConfig) && this.isSticky == mAStickyHeaderViewType.isSticky && this.shouldPush == mAStickyHeaderViewType.shouldPush && Intrinsics.areEqual(this.ctaConfig, mAStickyHeaderViewType.ctaConfig) && this.accessibilityFocusId == mAStickyHeaderViewType.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityRole, mAStickyHeaderViewType.accessibilityRole);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.accessibility.MAAccessibilityFocusableTitleViewType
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

        public final boolean getShouldPush() {
            return this.shouldPush;
        }

        @NotNull
        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAStickyHeaderDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.containerConfig.hashCode() * 31) + this.textStyleConfig.hashCode()) * 31) + Boolean.hashCode(this.isSticky)) * 31) + Boolean.hashCode(this.shouldPush)) * 31;
            MACtaConfig mACtaConfig = this.ctaConfig;
            return ((((iHashCode + (mACtaConfig == null ? 0 : mACtaConfig.hashCode())) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityRole.hashCode();
        }

        public final boolean isSticky() {
            return this.isSticky;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAStickyHeaderViewType;
        }

        @NotNull
        public String toString() {
            return "MAStickyHeaderViewType(containerConfig=" + this.containerConfig + ", textStyleConfig=" + this.textStyleConfig + ", isSticky=" + this.isSticky + ", shouldPush=" + this.shouldPush + ", ctaConfig=" + this.ctaConfig + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public /* synthetic */ MAStickyHeaderViewType(MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, boolean z, boolean z2, MACtaConfig mACtaConfig, int i, MAAccessibleViewType mAAccessibleViewType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAContainerConfig, mATextStyleConfig, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : mACtaConfig, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? MAAccessibleViewType.Header.INSTANCE : mAAccessibleViewType);
        }
    }
}
