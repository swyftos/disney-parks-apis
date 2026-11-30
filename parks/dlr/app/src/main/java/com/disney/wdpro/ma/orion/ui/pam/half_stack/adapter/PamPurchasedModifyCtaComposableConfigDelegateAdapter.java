package com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.halfStack.PamPurchasedModifyCtaComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.half_stack.MAPamBookingModifyCtaComposeKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$Model;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedModifyCtaComposableConfigDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1013;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "input", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ PamPurchasedModifyCtaComposableConfigDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedModifyCtaComposableConfigDelegateAdapter pamPurchasedModifyCtaComposableConfigDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = pamPurchasedModifyCtaComposableConfigDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1065193432, i, -1, "com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter.PamPurchasedModifyCtaComposableConfigDelegateAdapter.ViewHolder.bind.<anonymous> (PamPurchasedModifyCtaComposableConfigDelegateAdapter.kt:29)");
                }
                MAPamBookingModifyCtaComposeKt.MAPamBookingModifyCompose((e) null, new PamPurchasedModifyCtaComposableConfig(model.getGuestName(), model.getImageAssetType(), model.getCtaHandlers()), mVar, PamPurchasedModifyCtaComposableConfig.$stable << 3, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull final Model input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.composeView.setContent(v.c(1065193432, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter.a
                public final Object invoke(Object obj, Object obj2) {
                    return PamPurchasedModifyCtaComposableConfigDelegateAdapter.ViewHolder.bind$lambda$0(input, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m550onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "guestName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ctaHandlers", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "getGuestName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCtaHandlers", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final Function0<Unit> ctaHandlers;

        @NotNull
        private final TextWithAccessibility guestName;

        @NotNull
        private final MAAssetType imageAssetType;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
            Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
            this.guestName = textWithAccessibility;
            this.imageAssetType = mAAssetType;
            this.ctaHandlers = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.guestName;
            }
            if ((i & 2) != 0) {
                mAAssetType = model.imageAssetType;
            }
            if ((i & 4) != 0) {
                function0 = model.ctaHandlers;
            }
            return model.copy(textWithAccessibility, mAAssetType, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getGuestName() {
            return this.guestName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getImageAssetType() {
            return this.imageAssetType;
        }

        @Nullable
        public final Function0<Unit> component3() {
            return this.ctaHandlers;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility guestName, @NotNull MAAssetType imageAssetType, @Nullable Function0<Unit> ctaHandlers) {
            Intrinsics.checkNotNullParameter(guestName, "guestName");
            Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
            return new Model(guestName, imageAssetType, ctaHandlers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.guestName, model.guestName) && Intrinsics.areEqual(this.imageAssetType, model.imageAssetType) && Intrinsics.areEqual(this.ctaHandlers, model.ctaHandlers);
        }

        @Nullable
        public final Function0<Unit> getCtaHandlers() {
            return this.ctaHandlers;
        }

        @NotNull
        public final TextWithAccessibility getGuestName() {
            return this.guestName;
        }

        @NotNull
        public final MAAssetType getImageAssetType() {
            return this.imageAssetType;
        }

        public int getViewType() {
            return 1013;
        }

        public int hashCode() {
            int iHashCode = ((this.guestName.hashCode() * 31) + this.imageAssetType.hashCode()) * 31;
            Function0<Unit> function0 = this.ctaHandlers;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(guestName=" + this.guestName + ", imageAssetType=" + this.imageAssetType + ", ctaHandlers=" + this.ctaHandlers + ")";
        }

        public /* synthetic */ Model(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, mAAssetType, (i & 4) != 0 ? null : function0);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
