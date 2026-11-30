package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0013B'\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewType;", "Lkotlin/Function0;", "", "startCtaClickHandler", "endCtaClickHandler", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewType;)V", "Lkotlin/jvm/functions/Function0;", "Companion", "PassDetailsTwoCtasWithDescriptionViewHolder", "PassDetailsTwoCtasWithDescriptionViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsTwoCtasWithDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PassDetailsTwoCtasWithDescriptionViewHolder, PassDetailsTwoCtasWithDescriptionViewType> {
    public static final int VIEW_TYPE = 708;

    @NotNull
    private final Function0<Unit> endCtaClickHandler;

    @NotNull
    private final Function0<Unit> startCtaClickHandler;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "startContainerView", "Landroid/view/View;", "getStartContainerView", "()Landroid/view/View;", "endContainerView", "getEndContainerView", "Landroid/widget/TextView;", "startIconView", "Landroid/widget/TextView;", "getStartIconView", "()Landroid/widget/TextView;", "startDescriptionView", "getStartDescriptionView", "endIconView", "getEndIconView", "endDescriptionView", "getEndDescriptionView", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsTwoCtasWithDescriptionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View endContainerView;

        @NotNull
        private final TextView endDescriptionView;

        @NotNull
        private final TextView endIconView;

        @NotNull
        private final View startContainerView;

        @NotNull
        private final TextView startDescriptionView;

        @NotNull
        private final TextView startIconView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsTwoCtasWithDescriptionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.startCtaContainerView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.startContainerView = viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.endCtaContainerView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.endContainerView = viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.startIconCta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.startIconView = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.startCtaDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.startDescriptionView = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.endIconCta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.endIconView = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.endCtaDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.endDescriptionView = (TextView) viewFindViewById6;
        }

        @NotNull
        public final View getEndContainerView() {
            return this.endContainerView;
        }

        @NotNull
        public final TextView getEndDescriptionView() {
            return this.endDescriptionView;
        }

        @NotNull
        public final TextView getEndIconView() {
            return this.endIconView;
        }

        @NotNull
        public final View getStartContainerView() {
            return this.startContainerView;
        }

        @NotNull
        public final TextView getStartDescriptionView() {
            return this.startDescriptionView;
        }

        @NotNull
        public final TextView getStartIconView() {
            return this.startIconView;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "startIconResource", "", "startCtaDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "endIconResource", "endCtaDescription", "<init>", "(ILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getStartIconResource", "()I", "getStartCtaDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEndIconResource", "getEndCtaDescription", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsTwoCtasWithDescriptionViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility endCtaDescription;
        private final int endIconResource;

        @NotNull
        private final TextWithAccessibility startCtaDescription;
        private final int startIconResource;

        public PassDetailsTwoCtasWithDescriptionViewType(int i, @NotNull TextWithAccessibility textWithAccessibility, int i2, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "startCtaDescription");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "endCtaDescription");
            this.startIconResource = i;
            this.startCtaDescription = textWithAccessibility;
            this.endIconResource = i2;
            this.endCtaDescription = textWithAccessibility2;
        }

        public static /* synthetic */ PassDetailsTwoCtasWithDescriptionViewType copy$default(PassDetailsTwoCtasWithDescriptionViewType passDetailsTwoCtasWithDescriptionViewType, int i, TextWithAccessibility textWithAccessibility, int i2, TextWithAccessibility textWithAccessibility2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = passDetailsTwoCtasWithDescriptionViewType.startIconResource;
            }
            if ((i3 & 2) != 0) {
                textWithAccessibility = passDetailsTwoCtasWithDescriptionViewType.startCtaDescription;
            }
            if ((i3 & 4) != 0) {
                i2 = passDetailsTwoCtasWithDescriptionViewType.endIconResource;
            }
            if ((i3 & 8) != 0) {
                textWithAccessibility2 = passDetailsTwoCtasWithDescriptionViewType.endCtaDescription;
            }
            return passDetailsTwoCtasWithDescriptionViewType.copy(i, textWithAccessibility, i2, textWithAccessibility2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStartIconResource() {
            return this.startIconResource;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getStartCtaDescription() {
            return this.startCtaDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEndIconResource() {
            return this.endIconResource;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getEndCtaDescription() {
            return this.endCtaDescription;
        }

        @NotNull
        public final PassDetailsTwoCtasWithDescriptionViewType copy(int startIconResource, @NotNull TextWithAccessibility startCtaDescription, int endIconResource, @NotNull TextWithAccessibility endCtaDescription) {
            Intrinsics.checkNotNullParameter(startCtaDescription, "startCtaDescription");
            Intrinsics.checkNotNullParameter(endCtaDescription, "endCtaDescription");
            return new PassDetailsTwoCtasWithDescriptionViewType(startIconResource, startCtaDescription, endIconResource, endCtaDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsTwoCtasWithDescriptionViewType)) {
                return false;
            }
            PassDetailsTwoCtasWithDescriptionViewType passDetailsTwoCtasWithDescriptionViewType = (PassDetailsTwoCtasWithDescriptionViewType) other;
            return this.startIconResource == passDetailsTwoCtasWithDescriptionViewType.startIconResource && Intrinsics.areEqual(this.startCtaDescription, passDetailsTwoCtasWithDescriptionViewType.startCtaDescription) && this.endIconResource == passDetailsTwoCtasWithDescriptionViewType.endIconResource && Intrinsics.areEqual(this.endCtaDescription, passDetailsTwoCtasWithDescriptionViewType.endCtaDescription);
        }

        @NotNull
        public final TextWithAccessibility getEndCtaDescription() {
            return this.endCtaDescription;
        }

        public final int getEndIconResource() {
            return this.endIconResource;
        }

        @NotNull
        public final TextWithAccessibility getStartCtaDescription() {
            return this.startCtaDescription;
        }

        public final int getStartIconResource() {
            return this.startIconResource;
        }

        public int getViewType() {
            return 708;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.startIconResource) * 31) + this.startCtaDescription.hashCode()) * 31) + Integer.hashCode(this.endIconResource)) * 31) + this.endCtaDescription.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof PassDetailsTwoCtasWithDescriptionViewType)) {
                return false;
            }
            PassDetailsTwoCtasWithDescriptionViewType passDetailsTwoCtasWithDescriptionViewType = (PassDetailsTwoCtasWithDescriptionViewType) other;
            return Intrinsics.areEqual(this.startCtaDescription, passDetailsTwoCtasWithDescriptionViewType.startCtaDescription) && Intrinsics.areEqual(this.endCtaDescription, passDetailsTwoCtasWithDescriptionViewType.endCtaDescription);
        }

        @NotNull
        public String toString() {
            return "PassDetailsTwoCtasWithDescriptionViewType(startIconResource=" + this.startIconResource + ", startCtaDescription=" + this.startCtaDescription + ", endIconResource=" + this.endIconResource + ", endCtaDescription=" + this.endCtaDescription + ")";
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MADetailsTwoCtasWithDescriptionDelegateAdapter() {
        Function0 function0 = null;
        this(function0, function0, 3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(MADetailsTwoCtasWithDescriptionDelegateAdapter mADetailsTwoCtasWithDescriptionDelegateAdapter) {
        mADetailsTwoCtasWithDescriptionDelegateAdapter.startCtaClickHandler.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$1(MADetailsTwoCtasWithDescriptionDelegateAdapter mADetailsTwoCtasWithDescriptionDelegateAdapter) {
        mADetailsTwoCtasWithDescriptionDelegateAdapter.endCtaClickHandler.invoke();
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public MADetailsTwoCtasWithDescriptionDelegateAdapter(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "startCtaClickHandler");
        Intrinsics.checkNotNullParameter(function1, "endCtaClickHandler");
        this.startCtaClickHandler = function0;
        this.endCtaClickHandler = function1;
    }

    @NotNull
    public PassDetailsTwoCtasWithDescriptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsTwoCtasWithDescriptionViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_two_ctas_with_descriptions, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull PassDetailsTwoCtasWithDescriptionViewHolder holder, @NotNull PassDetailsTwoCtasWithDescriptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.getStartDescriptionView().setText(item.getStartCtaDescription().getText());
        holder.getStartIconView().setText(context.getString(item.getStartIconResource()));
        com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getStartContainerView(), 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.c
            public final Object invoke() {
                return MADetailsTwoCtasWithDescriptionDelegateAdapter.onBindViewHolder$lambda$0$0(this.a);
            }
        }, 1, (Object) null);
        holder.getStartContainerView().setContentDescription(item.getStartCtaDescription().getAccessibilityText());
        r0.n0(holder.getStartContainerView(), new androidx.core.view.a() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsTwoCtasWithDescriptionDelegateAdapter$onBindViewHolder$1$2
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
        holder.getEndDescriptionView().setText(item.getEndCtaDescription().getText());
        holder.getEndIconView().setText(context.getString(item.getEndIconResource()));
        com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getEndContainerView(), 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.d
            public final Object invoke() {
                return MADetailsTwoCtasWithDescriptionDelegateAdapter.onBindViewHolder$lambda$0$1(this.a);
            }
        }, 1, (Object) null);
        holder.getEndContainerView().setContentDescription(item.getEndCtaDescription().getAccessibilityText());
        r0.n0(holder.getEndContainerView(), new androidx.core.view.a() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsTwoCtasWithDescriptionDelegateAdapter$onBindViewHolder$1$4
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
    }

    public /* synthetic */ MADetailsTwoCtasWithDescriptionDelegateAdapter(Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 2) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1);
    }
}
