package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import gu.l;
import gu.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\b\u0010\u0011\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$d;", "holder", "item", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$d;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$c;)V", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements com.disney.wdpro.commons.adapter.c<d, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = l.ma_asset_view;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.j$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;", "", "", "groupTitleAndMessage", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AccessibilityConfig {
        public static final int $stable = 0;
        private final boolean groupTitleAndMessage;

        public AccessibilityConfig(boolean z) {
            this.groupTitleAndMessage = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getGroupTitleAndMessage() {
            return this.groupTitleAndMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AccessibilityConfig) && this.groupTitleAndMessage == ((AccessibilityConfig) other).groupTitleAndMessage;
        }

        public int hashCode() {
            return Boolean.hashCode(this.groupTitleAndMessage);
        }

        @NotNull
        public String toString() {
            return "AccessibilityConfig(groupTitleAndMessage=" + this.groupTitleAndMessage + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.j$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$b;", "", "<init>", "()V", "", "VIEW_TYPE", "I", "a", "()I", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return j.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.j$c, reason: from toString */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u001a\u0010\u001c\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "titleConfig", "messageConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetConfig", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;", "accessibilityConfig", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "assetSize", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "f", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "e", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "b", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "c", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final AccessibilityConfig accessibilityConfig;

        @NotNull
        private final MAAssetView.MAAssetViewConfig assetConfig;

        @NotNull
        private final MADimensionSpec assetSize;

        @Nullable
        private final MAAssetType assetType;

        @NotNull
        private final MATextStyleConfig messageConfig;

        @NotNull
        private final MATextStyleConfig titleConfig;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @NotNull MAAssetView.MAAssetViewConfig mAAssetViewConfig, @NotNull AccessibilityConfig accessibilityConfig, @Nullable MAAssetType mAAssetType, @NotNull MADimensionSpec mADimensionSpec) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig2, "messageConfig");
            Intrinsics.checkNotNullParameter(mAAssetViewConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(accessibilityConfig, "accessibilityConfig");
            Intrinsics.checkNotNullParameter(mADimensionSpec, "assetSize");
            this.titleConfig = mATextStyleConfig;
            this.messageConfig = mATextStyleConfig2;
            this.assetConfig = mAAssetViewConfig;
            this.accessibilityConfig = accessibilityConfig;
            this.assetType = mAAssetType;
            this.assetSize = mADimensionSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AccessibilityConfig getAccessibilityConfig() {
            return this.accessibilityConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetView.MAAssetViewConfig getAssetConfig() {
            return this.assetConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MADimensionSpec getAssetSize() {
            return this.assetSize;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final MATextStyleConfig getMessageConfig() {
            return this.messageConfig;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig) && Intrinsics.areEqual(this.assetConfig, model.assetConfig) && Intrinsics.areEqual(this.accessibilityConfig, model.accessibilityConfig) && Intrinsics.areEqual(this.assetType, model.assetType) && Intrinsics.areEqual(this.assetSize, model.assetSize);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        public int getViewType() {
            return j.INSTANCE.a();
        }

        public int hashCode() {
            int iHashCode = ((((((this.titleConfig.hashCode() * 31) + this.messageConfig.hashCode()) * 31) + this.assetConfig.hashCode()) * 31) + this.accessibilityConfig.hashCode()) * 31;
            MAAssetType mAAssetType = this.assetType;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.assetSize.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig) && Intrinsics.areEqual(this.assetConfig, model.assetConfig) && Intrinsics.areEqual(this.assetSize, model.assetSize);
        }

        @NotNull
        public String toString() {
            return "Model(titleConfig=" + this.titleConfig + ", messageConfig=" + this.messageConfig + ", assetConfig=" + this.assetConfig + ", accessibilityConfig=" + this.accessibilityConfig + ", assetType=" + this.assetType + ", assetSize=" + this.assetSize + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$d;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j;Landroid/view/View;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;", t.CONFIG_PROPERTY, "", "c", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$a;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$c;", "item", "d", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/j$c;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "assetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMATitleWithMessageAndAssetDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MATitleWithMessageAndAssetDelegateAdapter.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/MATitleWithMessageAndAssetDelegateAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
    public final class d extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView assetView;

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ j this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull j jVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = jVar;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(l.ma_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(l.ma_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(l.ma_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.messageTextView = (TextView) viewFindViewById2;
            MAAssetView mAAssetViewFindViewById = view.findViewById(l.ma_asset_view);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            this.assetView = mAAssetViewFindViewById;
        }

        private final void c(AccessibilityConfig config) {
            if (!config.getGroupTitleAndMessage()) {
                this.container.setImportantForAccessibility(2);
                this.titleTextView.setImportantForAccessibility(1);
                this.messageTextView.setImportantForAccessibility(1);
                return;
            }
            ConstraintLayout constraintLayout = this.container;
            constraintLayout.setImportantForAccessibility(1);
            constraintLayout.setContentDescription(((Object) this.titleTextView.getContentDescription()) + " " + ((Object) this.messageTextView.getContentDescription()));
            this.titleTextView.setImportantForAccessibility(2);
            this.messageTextView.setImportantForAccessibility(2);
        }

        public final void d(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MATextStyleConfigKt.applyTextConfig(this.titleTextView, item.getTitleConfig());
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, item.getMessageConfig());
            this.assetView.configure(item.getAssetConfig());
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int px2 = mADimensionToPixelTransformer.transform(context, item.getAssetSize()).getPx();
            MAAssetView mAAssetView = this.assetView;
            ViewGroup.LayoutParams layoutParams = mAAssetView.getLayoutParams();
            layoutParams.height = px2;
            layoutParams.width = px2;
            mAAssetView.setLayoutParams(layoutParams);
            MAAssetType assetType = item.getAssetType();
            if (assetType != null) {
                this.assetView.drawAsset(assetType);
            }
            c(item.getAccessibilityConfig());
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull d holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.d(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new d(this, ViewExtensionsKt.inflate$default(parent, n.hawkeye_item_current_admission, false, 2, (Object) null));
    }
}
