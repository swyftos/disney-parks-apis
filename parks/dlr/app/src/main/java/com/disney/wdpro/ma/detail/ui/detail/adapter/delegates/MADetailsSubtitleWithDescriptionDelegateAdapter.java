package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$MADetailsSubtitleWithDescriptionViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$MADetailsSubtitleWithDescriptionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$MADetailsSubtitleWithDescriptionViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;)V", "Companion", "MADetailsSubtitleWithDescriptionViewHolder", "PassDetailsSubtitleWithDescriptionViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsSubtitleWithDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MADetailsSubtitleWithDescriptionViewHolder, PassDetailsSubtitleWithDescriptionViewType> {
    public static final int VIEW_TYPE = 703;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$MADetailsSubtitleWithDescriptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "subTitleView", "Landroid/widget/TextView;", "getSubTitleView", "()Landroid/widget/TextView;", "descriptionLine1View", "getDescriptionLine1View", "descriptionLine2View", "getDescriptionLine2View", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class MADetailsSubtitleWithDescriptionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView descriptionLine1View;

        @NotNull
        private final TextView descriptionLine2View;

        @NotNull
        private final TextView subTitleView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADetailsSubtitleWithDescriptionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.subtitleTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.subTitleView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.subtitleDescription1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.descriptionLine1View = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.subtitleDescription2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.descriptionLine2View = (TextView) viewFindViewById3;
        }

        @NotNull
        public final TextView getDescriptionLine1View() {
            return this.descriptionLine1View;
        }

        @NotNull
        public final TextView getDescriptionLine2View() {
            return this.descriptionLine2View;
        }

        @NotNull
        public final TextView getSubTitleView() {
            return this.subTitleView;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MADetailsSubtitleWithDescriptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MADetailsSubtitleWithDescriptionViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_detail_subtitle_description, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MADetailsSubtitleWithDescriptionViewHolder holder, @NotNull PassDetailsSubtitleWithDescriptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getSubTitleView().setText(item.getSubTitle());
        holder.getDescriptionLine1View().setText(item.getDescription1());
        holder.getSubTitleView().setGravity(item.getAlignment());
        holder.getDescriptionLine1View().setGravity(item.getAlignment());
        if (item.getDescription2() != null) {
            holder.getDescriptionLine2View().setVisibility(0);
            holder.getDescriptionLine2View().setText(item.getDescription2());
            holder.getDescriptionLine2View().setGravity(item.getAlignment());
        } else {
            holder.getDescriptionLine2View().setVisibility(8);
        }
        if (item.getContentDescription() != null) {
            ((RecyclerView.g0) holder).itemView.setContentDescription(item.getContentDescription());
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "subTitle", "", "alignment", "", "description1", "description2", "contentDescription", "", "<init>", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;)V", "getSubTitle", "()Ljava/lang/CharSequence;", "getAlignment", "()I", "getDescription1", "getDescription2", "getContentDescription", "()Ljava/lang/String;", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsSubtitleWithDescriptionViewType implements MADiffUtilAdapterItem {
        private final int alignment;

        @Nullable
        private final String contentDescription;

        @NotNull
        private final CharSequence description1;

        @Nullable
        private final CharSequence description2;

        @NotNull
        private final CharSequence subTitle;

        public PassDetailsSubtitleWithDescriptionViewType(@NotNull CharSequence charSequence, int i, @NotNull CharSequence charSequence2, @Nullable CharSequence charSequence3, @Nullable String str) {
            Intrinsics.checkNotNullParameter(charSequence, "subTitle");
            Intrinsics.checkNotNullParameter(charSequence2, "description1");
            this.subTitle = charSequence;
            this.alignment = i;
            this.description1 = charSequence2;
            this.description2 = charSequence3;
            this.contentDescription = str;
        }

        public static /* synthetic */ PassDetailsSubtitleWithDescriptionViewType copy$default(PassDetailsSubtitleWithDescriptionViewType passDetailsSubtitleWithDescriptionViewType, CharSequence charSequence, int i, CharSequence charSequence2, CharSequence charSequence3, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                charSequence = passDetailsSubtitleWithDescriptionViewType.subTitle;
            }
            if ((i2 & 2) != 0) {
                i = passDetailsSubtitleWithDescriptionViewType.alignment;
            }
            if ((i2 & 4) != 0) {
                charSequence2 = passDetailsSubtitleWithDescriptionViewType.description1;
            }
            if ((i2 & 8) != 0) {
                charSequence3 = passDetailsSubtitleWithDescriptionViewType.description2;
            }
            if ((i2 & 16) != 0) {
                str = passDetailsSubtitleWithDescriptionViewType.contentDescription;
            }
            String str2 = str;
            CharSequence charSequence4 = charSequence2;
            return passDetailsSubtitleWithDescriptionViewType.copy(charSequence, i, charSequence4, charSequence3, str2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CharSequence getSubTitle() {
            return this.subTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAlignment() {
            return this.alignment;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CharSequence getDescription1() {
            return this.description1;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CharSequence getDescription2() {
            return this.description2;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final PassDetailsSubtitleWithDescriptionViewType copy(@NotNull CharSequence subTitle, int alignment, @NotNull CharSequence description1, @Nullable CharSequence description2, @Nullable String contentDescription) {
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(description1, "description1");
            return new PassDetailsSubtitleWithDescriptionViewType(subTitle, alignment, description1, description2, contentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsSubtitleWithDescriptionViewType)) {
                return false;
            }
            PassDetailsSubtitleWithDescriptionViewType passDetailsSubtitleWithDescriptionViewType = (PassDetailsSubtitleWithDescriptionViewType) other;
            return Intrinsics.areEqual(this.subTitle, passDetailsSubtitleWithDescriptionViewType.subTitle) && this.alignment == passDetailsSubtitleWithDescriptionViewType.alignment && Intrinsics.areEqual(this.description1, passDetailsSubtitleWithDescriptionViewType.description1) && Intrinsics.areEqual(this.description2, passDetailsSubtitleWithDescriptionViewType.description2) && Intrinsics.areEqual(this.contentDescription, passDetailsSubtitleWithDescriptionViewType.contentDescription);
        }

        public final int getAlignment() {
            return this.alignment;
        }

        @Nullable
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final CharSequence getDescription1() {
            return this.description1;
        }

        @Nullable
        public final CharSequence getDescription2() {
            return this.description2;
        }

        @NotNull
        public final CharSequence getSubTitle() {
            return this.subTitle;
        }

        public int getViewType() {
            return 703;
        }

        public int hashCode() {
            int iHashCode = ((((this.subTitle.hashCode() * 31) + Integer.hashCode(this.alignment)) * 31) + this.description1.hashCode()) * 31;
            CharSequence charSequence = this.description2;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            String str = this.contentDescription;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof PassDetailsSubtitleWithDescriptionViewType)) {
                return false;
            }
            PassDetailsSubtitleWithDescriptionViewType passDetailsSubtitleWithDescriptionViewType = (PassDetailsSubtitleWithDescriptionViewType) other;
            return Intrinsics.areEqual(this.subTitle, passDetailsSubtitleWithDescriptionViewType.subTitle) && Intrinsics.areEqual(this.description1, passDetailsSubtitleWithDescriptionViewType.description1) && Intrinsics.areEqual(this.description2, passDetailsSubtitleWithDescriptionViewType.description2);
        }

        @NotNull
        public String toString() {
            CharSequence charSequence = this.subTitle;
            int i = this.alignment;
            CharSequence charSequence2 = this.description1;
            CharSequence charSequence3 = this.description2;
            return "PassDetailsSubtitleWithDescriptionViewType(subTitle=" + ((Object) charSequence) + ", alignment=" + i + ", description1=" + ((Object) charSequence2) + ", description2=" + ((Object) charSequence3) + ", contentDescription=" + this.contentDescription + ")";
        }

        public /* synthetic */ PassDetailsSubtitleWithDescriptionViewType(CharSequence charSequence, int i, CharSequence charSequence2, CharSequence charSequence3, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, i, charSequence2, (i2 & 8) != 0 ? null : charSequence3, (i2 & 16) != 0 ? null : str);
        }
    }
}
