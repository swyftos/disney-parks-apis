package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0013B\u001d\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;", "Lkotlin/Function1;", "", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;)V", "Lkotlin/jvm/functions/Function1;", "Companion", "PassDetailsCtaWithDescriptionViewHolder", "PassDetailsCtaWithDescriptionViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsIconCtaWithDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PassDetailsCtaWithDescriptionViewHolder, PassDetailsCtaWithDescriptionViewType> {
    public static final int VIEW_TYPE = 702;

    @NotNull
    private final Function1<String, Unit> onClick;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainerView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "iconView", "Landroid/widget/TextView;", "getIconView", "()Landroid/widget/TextView;", "descriptionView", "getDescriptionView", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsCtaWithDescriptionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ConstraintLayout containerView;

        @NotNull
        private final TextView descriptionView;

        @NotNull
        private final TextView iconView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsCtaWithDescriptionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.ctaContainer);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.containerView = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.detail_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.iconView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.detail_cta_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.descriptionView = (TextView) viewFindViewById2;
        }

        @NotNull
        public final ConstraintLayout getContainerView() {
            return this.containerView;
        }

        @NotNull
        public final TextView getDescriptionView() {
            return this.descriptionView;
        }

        @NotNull
        public final TextView getIconView() {
            return this.iconView;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "iconResource", "", "description", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(ILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIconResource", "()I", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "isTheSameAs", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsCtaWithDescriptionViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility description;
        private final int iconResource;

        public PassDetailsCtaWithDescriptionViewType(int i, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "description");
            this.iconResource = i;
            this.description = textWithAccessibility;
        }

        public static /* synthetic */ PassDetailsCtaWithDescriptionViewType copy$default(PassDetailsCtaWithDescriptionViewType passDetailsCtaWithDescriptionViewType, int i, TextWithAccessibility textWithAccessibility, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = passDetailsCtaWithDescriptionViewType.iconResource;
            }
            if ((i2 & 2) != 0) {
                textWithAccessibility = passDetailsCtaWithDescriptionViewType.description;
            }
            return passDetailsCtaWithDescriptionViewType.copy(i, textWithAccessibility);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIconResource() {
            return this.iconResource;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final PassDetailsCtaWithDescriptionViewType copy(int iconResource, @NotNull TextWithAccessibility description) {
            Intrinsics.checkNotNullParameter(description, "description");
            return new PassDetailsCtaWithDescriptionViewType(iconResource, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsCtaWithDescriptionViewType)) {
                return false;
            }
            PassDetailsCtaWithDescriptionViewType passDetailsCtaWithDescriptionViewType = (PassDetailsCtaWithDescriptionViewType) other;
            return this.iconResource == passDetailsCtaWithDescriptionViewType.iconResource && Intrinsics.areEqual(this.description, passDetailsCtaWithDescriptionViewType.description);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        public final int getIconResource() {
            return this.iconResource;
        }

        public int getViewType() {
            return 702;
        }

        public int hashCode() {
            return (Integer.hashCode(this.iconResource) * 31) + this.description.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return (other instanceof PassDetailsCtaWithDescriptionViewType) && Intrinsics.areEqual(this.description, ((PassDetailsCtaWithDescriptionViewType) other).description);
        }

        @NotNull
        public String toString() {
            return "PassDetailsCtaWithDescriptionViewType(iconResource=" + this.iconResource + ", description=" + this.description + ")";
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MADetailsIconCtaWithDescriptionDelegateAdapter() {
        Function1 function1 = null;
        this(function1, 1, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(MADetailsIconCtaWithDescriptionDelegateAdapter mADetailsIconCtaWithDescriptionDelegateAdapter, PassDetailsCtaWithDescriptionViewType passDetailsCtaWithDescriptionViewType) {
        mADetailsIconCtaWithDescriptionDelegateAdapter.onClick.invoke(passDetailsCtaWithDescriptionViewType.getDescription().getText());
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MADetailsIconCtaWithDescriptionDelegateAdapter(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onClick");
        this.onClick = function1;
    }

    @NotNull
    public PassDetailsCtaWithDescriptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsCtaWithDescriptionViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_cta_with_description, false, 2, (Object) null));
    }

    public /* synthetic */ MADetailsIconCtaWithDescriptionDelegateAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.a
            public final Object invoke(Object obj) {
                return MADetailsIconCtaWithDescriptionDelegateAdapter._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    public void onBindViewHolder(@NotNull PassDetailsCtaWithDescriptionViewHolder holder, @NotNull final PassDetailsCtaWithDescriptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getDescriptionView().setText(item.getDescription().getText());
        holder.getIconView().setText(holder.getIconView().getContext().getString(item.getIconResource()));
        com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getContainerView(), 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.b
            public final Object invoke() {
                return MADetailsIconCtaWithDescriptionDelegateAdapter.onBindViewHolder$lambda$0$0(this.a, item);
            }
        }, 1, (Object) null);
        r0.n0(holder.getContainerView(), new androidx.core.view.a() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsIconCtaWithDescriptionDelegateAdapter$onBindViewHolder$1$2
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
        holder.getContainerView().setContentDescription(item.getDescription().getAccessibilityText());
    }
}
