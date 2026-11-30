package com.disney.wdpro.hawkeye.ui.common.adapter;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import gu.i;
import gu.l;
import gu.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\b\rB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/adapter/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$b;", "Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$b;", "holder", "item", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$b;Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$c;)V", "Companion", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements com.disney.wdpro.commons.adapter.c<b, c> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 321003;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$c;", "model", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$c;)V", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "kotlin.jvm.PlatformType", "iconWithText", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RecyclerView.g0 {
        public static final int $stable = 8;
        private final MAIconWithTextCompoundView iconWithText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_icon_with_text, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.iconWithText = ((RecyclerView.g0) this).itemView.findViewById(l.iconWithText);
        }

        public final void c(@NotNull c model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.iconWithText.configure(model.getViewConfig());
            this.iconWithText.setGravity(model.getGravity());
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            Intrinsics.checkNotNull(resources);
            ViewMargins viewMargins = model.getViewMargins();
            int iPx = ResourcesExtensionsKt.px(resources, viewMargins != null ? viewMargins.getLeftMargin() : i.margin_normal);
            ViewMargins viewMargins2 = model.getViewMargins();
            int iPx2 = ResourcesExtensionsKt.px(resources, viewMargins2 != null ? viewMargins2.getTopMargin() : i.margin_large);
            ViewMargins viewMargins3 = model.getViewMargins();
            int iPx3 = ResourcesExtensionsKt.px(resources, viewMargins3 != null ? viewMargins3.getRightMargin() : i.margin_normal);
            ViewMargins viewMargins4 = model.getViewMargins();
            layoutParams.setMargins(iPx, iPx2, iPx3, ResourcesExtensionsKt.px(resources, viewMargins4 != null ? viewMargins4.getBottomMargin() : i.margin_large));
            this.iconWithText.setLayoutParams(layoutParams);
        }
    }

    @Inject
    public a() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, @NotNull c item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(parent);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/adapter/a$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "viewConfig", "", "gravity", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewMargins", "<init>", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;ILcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "getViewType", "()I", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "b", "()Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "I", "a", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "c", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements MADiffUtilAdapterItem {
        public static final int $stable = 8;
        private final int gravity;

        @NotNull
        private final MAIconWithTextCompoundView.Config viewConfig;

        @Nullable
        private final ViewMargins viewMargins;

        public c(@NotNull MAIconWithTextCompoundView.Config config, int i, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(config, "viewConfig");
            this.viewConfig = config;
            this.gravity = i;
            this.viewMargins = viewMargins;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getGravity() {
            return this.gravity;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAIconWithTextCompoundView.Config getViewConfig() {
            return this.viewConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return true;
        }

        public int getViewType() {
            return a.VIEW_TYPE;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof c) && Intrinsics.areEqual(this.viewConfig, ((c) other).viewConfig);
        }

        public /* synthetic */ c(MAIconWithTextCompoundView.Config config, int i, ViewMargins viewMargins, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(config, (i2 & 2) != 0 ? 17 : i, (i2 & 4) != 0 ? null : viewMargins);
        }
    }
}
