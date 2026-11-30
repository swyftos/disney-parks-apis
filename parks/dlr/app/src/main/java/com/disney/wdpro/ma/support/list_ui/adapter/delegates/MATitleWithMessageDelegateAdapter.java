package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0004\u0011\u0012\u0013\u0010B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "AccessibilityConfig", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MATitleWithMessageDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_title_with_message;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;", "", "groupTitleAndMessage", "", "announceTitleAsHeading", "<init>", "(ZZ)V", "getGroupTitleAndMessage", "()Z", "getAnnounceTitleAsHeading", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AccessibilityConfig {
        private final boolean announceTitleAsHeading;
        private final boolean groupTitleAndMessage;

        /* JADX WARN: Illegal instructions before constructor call */
        public AccessibilityConfig() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public static /* synthetic */ AccessibilityConfig copy$default(AccessibilityConfig accessibilityConfig, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = accessibilityConfig.groupTitleAndMessage;
            }
            if ((i & 2) != 0) {
                z2 = accessibilityConfig.announceTitleAsHeading;
            }
            return accessibilityConfig.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getGroupTitleAndMessage() {
            return this.groupTitleAndMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAnnounceTitleAsHeading() {
            return this.announceTitleAsHeading;
        }

        @NotNull
        public final AccessibilityConfig copy(boolean groupTitleAndMessage, boolean announceTitleAsHeading) {
            return new AccessibilityConfig(groupTitleAndMessage, announceTitleAsHeading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibilityConfig)) {
                return false;
            }
            AccessibilityConfig accessibilityConfig = (AccessibilityConfig) other;
            return this.groupTitleAndMessage == accessibilityConfig.groupTitleAndMessage && this.announceTitleAsHeading == accessibilityConfig.announceTitleAsHeading;
        }

        public final boolean getAnnounceTitleAsHeading() {
            return this.announceTitleAsHeading;
        }

        public final boolean getGroupTitleAndMessage() {
            return this.groupTitleAndMessage;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.groupTitleAndMessage) * 31) + Boolean.hashCode(this.announceTitleAsHeading);
        }

        @NotNull
        public String toString() {
            return "AccessibilityConfig(groupTitleAndMessage=" + this.groupTitleAndMessage + ", announceTitleAsHeading=" + this.announceTitleAsHeading + ")";
        }

        public AccessibilityConfig(boolean z, boolean z2) {
            this.groupTitleAndMessage = z;
            this.announceTitleAsHeading = z2;
        }

        public /* synthetic */ AccessibilityConfig(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MATitleWithMessageDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;", "config", "", "applyAccessibilityConfig", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout container;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ MATitleWithMessageDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MATitleWithMessageDelegateAdapter mATitleWithMessageDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mATitleWithMessageDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.ma_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ma_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.messageTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.ma_no_guests_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById3;
        }

        private final void applyAccessibilityConfig(AccessibilityConfig config) {
            if (config.getGroupTitleAndMessage()) {
                this.titleTextView.setImportantForAccessibility(2);
                this.messageTextView.setImportantForAccessibility(2);
                this.container.setImportantForAccessibility(1);
                this.container.setFocusable(1);
                return;
            }
            this.titleTextView.setImportantForAccessibility(1);
            this.this$0.setMAAccessibilityHeading(this.titleTextView, config.getAnnounceTitleAsHeading());
            this.messageTextView.setImportantForAccessibility(1);
            this.container.setImportantForAccessibility(2);
            this.container.setFocusable(16);
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MATextStyleConfigKt.applyTextConfig(this.titleTextView, item.getTitleConfig());
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, item.getMessageConfig());
            applyAccessibilityConfig(item.getAccessibilityConfig());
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
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_title_with_message, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0013HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "titleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "messageConfig", "accessibilityConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;)V", "getTitleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getMessageConfig", "getAccessibilityConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MATitleWithMessageDelegateAdapter$AccessibilityConfig;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final AccessibilityConfig accessibilityConfig;

        @NotNull
        private final MATextStyleConfig messageConfig;

        @NotNull
        private final MATextStyleConfig titleConfig;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @NotNull AccessibilityConfig accessibilityConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig2, "messageConfig");
            Intrinsics.checkNotNullParameter(accessibilityConfig, "accessibilityConfig");
            this.titleConfig = mATextStyleConfig;
            this.messageConfig = mATextStyleConfig2;
            this.accessibilityConfig = accessibilityConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, AccessibilityConfig accessibilityConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = model.titleConfig;
            }
            if ((i & 2) != 0) {
                mATextStyleConfig2 = model.messageConfig;
            }
            if ((i & 4) != 0) {
                accessibilityConfig = model.accessibilityConfig;
            }
            return model.copy(mATextStyleConfig, mATextStyleConfig2, accessibilityConfig);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getMessageConfig() {
            return this.messageConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AccessibilityConfig getAccessibilityConfig() {
            return this.accessibilityConfig;
        }

        @NotNull
        public final Model copy(@NotNull MATextStyleConfig titleConfig, @NotNull MATextStyleConfig messageConfig, @NotNull AccessibilityConfig accessibilityConfig) {
            Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(messageConfig, "messageConfig");
            Intrinsics.checkNotNullParameter(accessibilityConfig, "accessibilityConfig");
            return new Model(titleConfig, messageConfig, accessibilityConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig) && Intrinsics.areEqual(this.accessibilityConfig, model.accessibilityConfig);
        }

        @NotNull
        public final AccessibilityConfig getAccessibilityConfig() {
            return this.accessibilityConfig;
        }

        @NotNull
        public final MATextStyleConfig getMessageConfig() {
            return this.messageConfig;
        }

        @NotNull
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MATitleWithMessageDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((this.titleConfig.hashCode() * 31) + this.messageConfig.hashCode()) * 31) + this.accessibilityConfig.hashCode();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig);
        }

        @NotNull
        public String toString() {
            return "Model(titleConfig=" + this.titleConfig + ", messageConfig=" + this.messageConfig + ", accessibilityConfig=" + this.accessibilityConfig + ")";
        }

        public /* synthetic */ Model(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, AccessibilityConfig accessibilityConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                boolean z = false;
                accessibilityConfig = new AccessibilityConfig(z, z, 3, null);
            }
            this(mATextStyleConfig, mATextStyleConfig2, accessibilityConfig);
        }
    }
}
