package com.disney.wdpro.mmdp.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButton;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButtonStyle;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$ViewHolder;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$ViewHolder;Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;)V", "Companion", "ViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpCtaDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 204;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;", "item", "", "bind", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;)V", "Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButton;", "kotlin.jvm.PlatformType", "ctaView", "Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButton;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        private final MmdpButton ctaView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mmdp_cta_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.ctaView = (MmdpButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.ctaView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.invokeSelection();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            AppCompatTextView appCompatTextView = this.ctaView;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "ctaView");
            AccessibilityExtensionsKt.setTextWithButtonContentDescription(appCompatTextView, new MmdpAccessibilityText(item.getCtaText(), item.getCtaContentDescription()));
            AppCompatTextView appCompatTextView2 = this.ctaView;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "ctaView");
            ViewExtensionsKt.setOnDebouncedClickListener$default(appCompatTextView2, 0, new Function0() { // from class: com.disney.wdpro.mmdp.common.adapter.b
                public final Object invoke() {
                    return MmdpCtaDA.ViewHolder.bind$lambda$0(item);
                }
            }, 1, null);
            this.ctaView.setStyle(item.getIsPrimaryStyle() ? MmdpButtonStyle.PRIMARY : MmdpButtonStyle.SECONDARY);
            this.ctaView.setMargins(item.getViewMargins());
        }
    }

    @Inject
    public MmdpCtaDA() {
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

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0006\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "ctaText", "ctaContentDescription", "", "isPrimaryStyle", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "viewMargins", "Lkotlin/Function1;", "", "selectionListener", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/mmdp/common/ui/ViewMargins;Lkotlin/jvm/functions/Function1;)V", "invokeSelection", "()Lkotlin/Unit;", "", "getViewType", "()I", "Ljava/lang/String;", "getCtaText", "()Ljava/lang/String;", "getCtaContentDescription", "Z", "()Z", "Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "getViewMargins", "()Lcom/disney/wdpro/mmdp/common/ui/ViewMargins;", "Lkotlin/jvm/functions/Function1;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @NotNull
        private final String ctaContentDescription;

        @NotNull
        private final String ctaText;
        private final boolean isPrimaryStyle;

        @Nullable
        private final Function1<Model, Unit> selectionListener;

        @Nullable
        private final ViewMargins viewMargins;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull String str, @NotNull String str2, boolean z, @Nullable ViewMargins viewMargins, @Nullable Function1<? super Model, Unit> function1) {
            Intrinsics.checkNotNullParameter(str, "ctaText");
            Intrinsics.checkNotNullParameter(str2, "ctaContentDescription");
            this.ctaText = str;
            this.ctaContentDescription = str2;
            this.isPrimaryStyle = z;
            this.viewMargins = viewMargins;
            this.selectionListener = function1;
        }

        @NotNull
        public final String getCtaContentDescription() {
            return this.ctaContentDescription;
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return 204;
        }

        @Nullable
        public final Unit invokeSelection() {
            Function1<Model, Unit> function1 = this.selectionListener;
            if (function1 == null) {
                return null;
            }
            function1.invoke(this);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: isPrimaryStyle, reason: from getter */
        public final boolean getIsPrimaryStyle() {
            return this.isPrimaryStyle;
        }

        public /* synthetic */ Model(String str, String str2, boolean z, ViewMargins viewMargins, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? null : viewMargins, (i & 16) != 0 ? null : function1);
        }
    }
}
