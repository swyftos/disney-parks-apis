package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R$id;
import com.disney.wdpro.ma.support.list_ui.R$layout;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: MAStickyHeaderDelegateAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\r\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "Companion", "MAStickyHeaderViewHolder", "MAStickyHeaderViewType", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAStickyHeaderDelegateAdapter implements DelegateAdapter<MAStickyHeaderViewHolder, MAStickyHeaderViewType>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R$id.ma_sticky_header_view_type;

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public MAStickyHeaderViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAStickyHeaderViewHolder(this, ViewExtensionsKt.inflate$default(parent, R$layout.ma_sticky_header_title, false, 2, null));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(MAStickyHeaderViewHolder holder, MAStickyHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: MAStickyHeaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter;Landroid/view/View;)V", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ctaTextView", "Landroid/widget/TextView;", "sectionTitle", Bind.ELEMENT, "", "item", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class MAStickyHeaderViewHolder extends RecyclerView.ViewHolder implements MAViewGroupExtensions {
        private final ConstraintLayout container;
        private final TextView ctaTextView;
        private final TextView sectionTitle;
        final /* synthetic */ MAStickyHeaderDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAStickyHeaderViewHolder(MAStickyHeaderDelegateAdapter mAStickyHeaderDelegateAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = mAStickyHeaderDelegateAdapter;
            View viewFindViewById = itemView.findViewById(R$id.ma_sticky_header_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.…_sticky_header_container)");
            this.container = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.ma_sticky_header_title_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.…sticky_header_title_text)");
            this.sectionTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.ma_cta_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.ma_cta_text)");
            this.ctaTextView = (TextView) viewFindViewById3;
        }

        public void applyContainerConfig(ViewGroup viewGroup, MAContainerConfig mAContainerConfig) {
            MAViewGroupExtensions.DefaultImpls.applyContainerConfig(this, viewGroup, mAContainerConfig);
        }

        public final void bind(MAStickyHeaderViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(item.getAccessibilityRole(), this.container);
            applyContainerConfig(this.container, item.getContainerConfig());
            MATextStyleConfigKt.applyTextConfig(this.sectionTitle, item.getTextStyleConfig());
            this.sectionTitle.setImportantForAccessibility(2);
            item.getCtaConfig();
            this.ctaTextView.setVisibility(8);
            TextView textView = this.ctaTextView;
            item.getCtaConfig();
            MACtaConfigKt.applyCTAConfig(textView, null, this.container);
        }
    }

    /* JADX INFO: compiled from: MAStickyHeaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u001a\u0010\u000f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010 \u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0005R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "", "getViewType", "()I", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "toString", "()Ljava/lang/String;", "hashCode", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "isSticky", "Z", "()Z", "shouldPush", "getShouldPush", "accessibilityFocusId", "I", "getAccessibilityFocusId", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAStickyHeaderViewType implements MADiffUtilAdapterItem {
        private final int accessibilityFocusId;
        private final MAAccessibleViewType accessibilityRole;
        private final MAContainerConfig containerConfig;
        private final boolean isSticky;
        private final boolean shouldPush;
        private final MATextStyleConfig textStyleConfig;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAStickyHeaderViewType)) {
                return false;
            }
            MAStickyHeaderViewType mAStickyHeaderViewType = (MAStickyHeaderViewType) other;
            return Intrinsics.areEqual(this.containerConfig, mAStickyHeaderViewType.containerConfig) && Intrinsics.areEqual(this.textStyleConfig, mAStickyHeaderViewType.textStyleConfig) && this.isSticky == mAStickyHeaderViewType.isSticky && this.shouldPush == mAStickyHeaderViewType.shouldPush && Intrinsics.areEqual((Object) null, (Object) null) && this.accessibilityFocusId == mAStickyHeaderViewType.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityRole, mAStickyHeaderViewType.accessibilityRole);
        }

        public final MACtaConfig getCtaConfig() {
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = ((this.containerConfig.hashCode() * 31) + this.textStyleConfig.hashCode()) * 31;
            boolean z = this.isSticky;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            boolean z2 = this.shouldPush;
            return ((((i + (z2 ? 1 : z2)) * 961) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityRole.hashCode();
        }

        public String toString() {
            return "MAStickyHeaderViewType(containerConfig=" + this.containerConfig + ", textStyleConfig=" + this.textStyleConfig + ", isSticky=" + this.isSticky + ", shouldPush=" + this.shouldPush + ", ctaConfig=" + ((Object) null) + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return MAStickyHeaderDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MAStickyHeaderViewType) && Intrinsics.areEqual(other, this);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAStickyHeaderViewType;
        }
    }

    /* JADX INFO: compiled from: MAStickyHeaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$Companion;", "", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getVIEW_TYPE() {
            return MAStickyHeaderDelegateAdapter.VIEW_TYPE;
        }
    }
}
