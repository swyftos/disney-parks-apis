package com.disney.wdpro.hawkeye.ui.link.pairing.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import gu.i;
import gu.l;
import gu.n;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0010\b\u0011\rB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$d;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$d;", "holder", "item", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$d;Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$c;)V", "Companion", "d", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements com.disney.wdpro.commons.adapter.c<d, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 321002;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$b;", "", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", t.CONFIG_PROPERTY, "<init>", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "a", "()Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IconWithMarginsConfig {
        public static final int $stable = 8;

        @NotNull
        private final MAIconWithTextCompoundView.Config config;

        public IconWithMarginsConfig(@NotNull MAIconWithTextCompoundView.Config config) {
            Intrinsics.checkNotNullParameter(config, t.CONFIG_PROPERTY);
            this.config = config;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAIconWithTextCompoundView.Config getConfig() {
            return this.config;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconWithMarginsConfig) && Intrinsics.areEqual(this.config, ((IconWithMarginsConfig) other).config);
        }

        public int hashCode() {
            return this.config.hashCode();
        }

        @NotNull
        public String toString() {
            return "IconWithMarginsConfig(config=" + this.config + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$d;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$c;", "model", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$c;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "iconContainerGroup", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/helper/widget/Flow;", "iconDescriptionFlow", "Landroidx/constraintlayout/helper/widget/Flow;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeIconsWithDescriptionsDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeIconsWithDescriptionsDelegateAdapter.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/adapter/HawkeyeIconsWithDescriptionsDelegateAdapter$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1869#2,2:111\n1#3:113\n*S KotlinDebug\n*F\n+ 1 HawkeyeIconsWithDescriptionsDelegateAdapter.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/adapter/HawkeyeIconsWithDescriptionsDelegateAdapter$ViewHolder\n*L\n39#1:111,2\n*E\n"})
    public final class d extends RecyclerView.g0 {
        private final ConstraintLayout iconContainerGroup;

        @NotNull
        private final Flow iconDescriptionFlow;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull a aVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_icon_description, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aVar;
            this.iconContainerGroup = ((RecyclerView.g0) this).itemView.findViewById(l.iconContainerGroup);
            Flow flowFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.iconDescriptionFlow);
            Intrinsics.checkNotNullExpressionValue(flowFindViewById, "findViewById(...)");
            this.iconDescriptionFlow = flowFindViewById;
        }

        public final void c(@NotNull Model model) {
            float f;
            Intrinsics.checkNotNullParameter(model, "model");
            ConstraintLayout constraintLayout = this.iconContainerGroup;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "iconContainerGroup");
            int size = SequencesKt.toList(SequencesKt.filterIsInstance(x0.a(constraintLayout), MAIconWithTextCompoundView.class)).size();
            if (size != model.a().size()) {
                this.iconContainerGroup.removeViews(1, size);
                for (IconWithMarginsConfig iconWithMarginsConfig : model.a()) {
                    Context context = ((RecyclerView.g0) this).itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View mAIconWithTextCompoundView = new MAIconWithTextCompoundView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                    mAIconWithTextCompoundView.setId(View.generateViewId());
                    mAIconWithTextCompoundView.configure(iconWithMarginsConfig.getConfig());
                    this.iconContainerGroup.addView(mAIconWithTextCompoundView);
                    this.iconDescriptionFlow.h(mAIconWithTextCompoundView);
                }
            }
            ConstraintLayout constraintLayout2 = this.iconContainerGroup;
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (constraintLayout2.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.height = -2;
                    marginLayoutParams2.width = -1;
                    Resources resources = constraintLayout2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    int iPx = ResourcesExtensionsKt.px(resources, model.getViewMargins().getLeftMargin());
                    Resources resources2 = constraintLayout2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    int iPx2 = ResourcesExtensionsKt.px(resources2, model.getViewMargins().getTopMargin());
                    Resources resources3 = constraintLayout2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                    int iPx3 = ResourcesExtensionsKt.px(resources3, model.getViewMargins().getRightMargin());
                    Resources resources4 = constraintLayout2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                    marginLayoutParams2.setMargins(iPx, iPx2, iPx3, ResourcesExtensionsKt.px(resources4, model.getViewMargins().getBottomMargin()));
                    marginLayoutParams = marginLayoutParams2;
                }
            }
            constraintLayout2.setLayoutParams(marginLayoutParams);
            constraintLayout2.setImportantForAccessibility(1);
            int gravity = model.getGravity();
            if (gravity != 17) {
                f = 0.0f;
                if (gravity != 8388611 && gravity == 8388613) {
                    f = 1.0f;
                }
            } else {
                f = 0.5f;
            }
            this.iconDescriptionFlow.setHorizontalBias(f);
        }
    }

    @Inject
    public a() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull d holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new d(this, parent);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a$c, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a$b;", "configs", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewMargins", "", "gravity", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;I)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "c", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "I", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final List<IconWithMarginsConfig> configs;
        private final int gravity;

        @NotNull
        private final ViewMargins viewMargins;

        public Model(@NotNull List<IconWithMarginsConfig> list, @NotNull ViewMargins viewMargins, int i) {
            Intrinsics.checkNotNullParameter(list, "configs");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.configs = list;
            this.viewMargins = viewMargins;
            this.gravity = i;
        }

        @NotNull
        public final List<IconWithMarginsConfig> a() {
            return this.configs;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getGravity() {
            return this.gravity;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this, other);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.configs, model.configs) && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && this.gravity == model.gravity;
        }

        public int getViewType() {
            return a.VIEW_TYPE;
        }

        public int hashCode() {
            return (((this.configs.hashCode() * 31) + this.viewMargins.hashCode()) * 31) + Integer.hashCode(this.gravity);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(configs=" + this.configs + ", viewMargins=" + this.viewMargins + ", gravity=" + this.gravity + ")";
        }

        public /* synthetic */ Model(List list, ViewMargins viewMargins, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i2 & 2) != 0) {
                int i3 = i.zero_dimen;
                viewMargins = new ViewMargins(i3, i3, i3, i3);
            }
            this(list, viewMargins, (i2 & 4) != 0 ? 8388611 : i);
        }
    }
}
