package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import gu.l;
import gu.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\b\u0010\u0011\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$d;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$d;", "holder", "item", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$d;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$c;)V", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements com.disney.wdpro.commons.adapter.c<d, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = l.ma_title;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.i$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;", "", "", "groupTitleAndMessage", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.i$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$b;", "", "<init>", "()V", "", "VIEW_TYPE", "I", "a", "()I", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return i.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.i$c, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "titleConfig", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;", "accessibilityConfig", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "b", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final AccessibilityConfig accessibilityConfig;

        @NotNull
        private final MATextStyleConfig titleConfig;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull AccessibilityConfig accessibilityConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(accessibilityConfig, "accessibilityConfig");
            this.titleConfig = mATextStyleConfig;
            this.accessibilityConfig = accessibilityConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AccessibilityConfig getAccessibilityConfig() {
            return this.accessibilityConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.accessibilityConfig, model.accessibilityConfig);
        }

        public int getViewType() {
            return i.INSTANCE.a();
        }

        public int hashCode() {
            return (this.titleConfig.hashCode() * 31) + this.accessibilityConfig.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.titleConfig, ((Model) other).titleConfig);
        }

        @NotNull
        public String toString() {
            return "Model(titleConfig=" + this.titleConfig + ", accessibilityConfig=" + this.accessibilityConfig + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$d;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i;Landroid/view/View;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;", t.CONFIG_PROPERTY, "", "c", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$a;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$c;", "item", "d", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/i$c;)V", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout container;
        final /* synthetic */ i this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull i iVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = iVar;
            View viewFindViewById = view.findViewById(l.ma_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(l.ma_no_guests_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById2;
        }

        private final void c(AccessibilityConfig config) {
            if (config.getGroupTitleAndMessage()) {
                this.titleTextView.setImportantForAccessibility(2);
                this.container.setImportantForAccessibility(1);
                this.container.setFocusable(1);
            } else {
                this.titleTextView.setImportantForAccessibility(1);
                this.container.setImportantForAccessibility(2);
                this.container.setFocusable(16);
            }
        }

        public final void d(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MATextStyleConfigKt.applyTextConfig(this.titleTextView, item.getTitleConfig());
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
        return new d(this, ViewExtensionsKt.inflate$default(parent, n.ma_title, false, 2, (Object) null));
    }
}
