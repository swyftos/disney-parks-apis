package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.support.widget.l;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0017\u0018\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewType;", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Landroid/graphics/drawable/Drawable;", "setCircularImage", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewType;)V", "Companion", "PassDetailsAttractionInfoViewHolder", "PassDetailsAttractionInfoViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Instrumented
public final class MADetailsAttractionInfoDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PassDetailsAttractionInfoViewHolder, PassDetailsAttractionInfoViewType> {
    public static final int VIEW_TYPE = 701;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "attractionImageView", "Landroid/widget/ImageView;", "getAttractionImageView", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "passTypeDescription", "Landroid/widget/TextView;", "getPassTypeDescription", "()Landroid/widget/TextView;", "attractionNameView", "getAttractionNameView", "attractionParkView", "getAttractionParkView", "attractionLocationView", "getAttractionLocationView", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsAttractionInfoViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView attractionImageView;

        @NotNull
        private final TextView attractionLocationView;

        @NotNull
        private final TextView attractionNameView;

        @NotNull
        private final TextView attractionParkView;

        @NotNull
        private final TextView passTypeDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsAttractionInfoViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.attractionImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.attractionImageView = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.passTypeDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.passTypeDescription = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.attractionName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.attractionNameView = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.attractionPark);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.attractionParkView = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.attractionLocation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.attractionLocationView = (TextView) viewFindViewById5;
        }

        @NotNull
        public final ImageView getAttractionImageView() {
            return this.attractionImageView;
        }

        @NotNull
        public final TextView getAttractionLocationView() {
            return this.attractionLocationView;
        }

        @NotNull
        public final TextView getAttractionNameView() {
            return this.attractionNameView;
        }

        @NotNull
        public final TextView getAttractionParkView() {
            return this.attractionParkView;
        }

        @NotNull
        public final TextView getPassTypeDescription() {
            return this.passTypeDescription;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0017HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "attractionImage", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "attractionName", "", "attractionPark", "attractionLocation", "passTypeDescription", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionImage", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getAttractionName", "()Ljava/lang/String;", "getAttractionPark", "getAttractionLocation", "getPassTypeDescription", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsAttractionInfoViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final MAImageAssetType attractionImage;

        @Nullable
        private final String attractionLocation;

        @NotNull
        private final String attractionName;

        @NotNull
        private final String attractionPark;

        @Nullable
        private final String passTypeDescription;

        public PassDetailsAttractionInfoViewType(@NotNull MAImageAssetType mAImageAssetType, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(mAImageAssetType, "attractionImage");
            Intrinsics.checkNotNullParameter(str, "attractionName");
            Intrinsics.checkNotNullParameter(str2, "attractionPark");
            this.attractionImage = mAImageAssetType;
            this.attractionName = str;
            this.attractionPark = str2;
            this.attractionLocation = str3;
            this.passTypeDescription = str4;
        }

        public static /* synthetic */ PassDetailsAttractionInfoViewType copy$default(PassDetailsAttractionInfoViewType passDetailsAttractionInfoViewType, MAImageAssetType mAImageAssetType, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                mAImageAssetType = passDetailsAttractionInfoViewType.attractionImage;
            }
            if ((i & 2) != 0) {
                str = passDetailsAttractionInfoViewType.attractionName;
            }
            if ((i & 4) != 0) {
                str2 = passDetailsAttractionInfoViewType.attractionPark;
            }
            if ((i & 8) != 0) {
                str3 = passDetailsAttractionInfoViewType.attractionLocation;
            }
            if ((i & 16) != 0) {
                str4 = passDetailsAttractionInfoViewType.passTypeDescription;
            }
            String str5 = str4;
            String str6 = str2;
            return passDetailsAttractionInfoViewType.copy(mAImageAssetType, str, str6, str3, str5);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAImageAssetType getAttractionImage() {
            return this.attractionImage;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAttractionPark() {
            return this.attractionPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAttractionLocation() {
            return this.attractionLocation;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPassTypeDescription() {
            return this.passTypeDescription;
        }

        @NotNull
        public final PassDetailsAttractionInfoViewType copy(@NotNull MAImageAssetType attractionImage, @NotNull String attractionName, @NotNull String attractionPark, @Nullable String attractionLocation, @Nullable String passTypeDescription) {
            Intrinsics.checkNotNullParameter(attractionImage, "attractionImage");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(attractionPark, "attractionPark");
            return new PassDetailsAttractionInfoViewType(attractionImage, attractionName, attractionPark, attractionLocation, passTypeDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsAttractionInfoViewType)) {
                return false;
            }
            PassDetailsAttractionInfoViewType passDetailsAttractionInfoViewType = (PassDetailsAttractionInfoViewType) other;
            return Intrinsics.areEqual(this.attractionImage, passDetailsAttractionInfoViewType.attractionImage) && Intrinsics.areEqual(this.attractionName, passDetailsAttractionInfoViewType.attractionName) && Intrinsics.areEqual(this.attractionPark, passDetailsAttractionInfoViewType.attractionPark) && Intrinsics.areEqual(this.attractionLocation, passDetailsAttractionInfoViewType.attractionLocation) && Intrinsics.areEqual(this.passTypeDescription, passDetailsAttractionInfoViewType.passTypeDescription);
        }

        @NotNull
        public final MAImageAssetType getAttractionImage() {
            return this.attractionImage;
        }

        @Nullable
        public final String getAttractionLocation() {
            return this.attractionLocation;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final String getAttractionPark() {
            return this.attractionPark;
        }

        @Nullable
        public final String getPassTypeDescription() {
            return this.passTypeDescription;
        }

        public int getViewType() {
            return 701;
        }

        public int hashCode() {
            int iHashCode = ((((this.attractionImage.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.attractionPark.hashCode()) * 31;
            String str = this.attractionLocation;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.passTypeDescription;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof PassDetailsAttractionInfoViewType)) {
                return false;
            }
            PassDetailsAttractionInfoViewType passDetailsAttractionInfoViewType = (PassDetailsAttractionInfoViewType) other;
            return Intrinsics.areEqual(this.attractionName, passDetailsAttractionInfoViewType.attractionName) && Intrinsics.areEqual(this.attractionPark, passDetailsAttractionInfoViewType.attractionPark);
        }

        @NotNull
        public String toString() {
            return "PassDetailsAttractionInfoViewType(attractionImage=" + this.attractionImage + ", attractionName=" + this.attractionName + ", attractionPark=" + this.attractionPark + ", attractionLocation=" + this.attractionLocation + ", passTypeDescription=" + this.passTypeDescription + ")";
        }
    }

    private final Drawable setCircularImage(Context context, int id) {
        return new l(BitmapFactoryInstrumentation.decodeResource(context.getResources(), id));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PassDetailsAttractionInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsAttractionInfoViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_attraction_info, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull PassDetailsAttractionInfoViewHolder holder, @NotNull PassDetailsAttractionInfoViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable circularImage = setCircularImage(context, R.drawable.ic_avatar_default_square);
        if (item.getAttractionImage() instanceof MAImageAssetType.MAImageUrl) {
            v.h().l(item.getAttractionImage().getUrl()).r(circularImage).u(new com.disney.wdpro.support.util.f()).j(holder.getAttractionImageView());
        }
        if (item.getAttractionImage() instanceof MAImageAssetType.MAResourceImage) {
            v.h().j(item.getAttractionImage().getResourceId()).r(circularImage).u(new com.disney.wdpro.support.util.f()).j(holder.getAttractionImageView());
        }
        if (item.getPassTypeDescription() != null) {
            holder.getPassTypeDescription().setVisibility(0);
            holder.getPassTypeDescription().setText(item.getPassTypeDescription());
        } else {
            holder.getPassTypeDescription().setVisibility(8);
        }
        holder.getAttractionNameView().setText(item.getAttractionName());
        holder.getAttractionParkView().setText(item.getAttractionPark());
        if (item.getAttractionLocation() != null) {
            holder.getAttractionLocationView().setVisibility(0);
            holder.getAttractionLocationView().setText(item.getAttractionLocation());
        } else {
            holder.getAttractionLocationView().setVisibility(8);
        }
    }
}
