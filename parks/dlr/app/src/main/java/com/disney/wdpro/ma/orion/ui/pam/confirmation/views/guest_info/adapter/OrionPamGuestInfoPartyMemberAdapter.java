package com.disney.wdpro.ma.orion.ui.pam.confirmation.views.guest_info.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionGuestInfoPartyMemberItemViewBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyMemberViewHolder;", "", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyModel;", "partyMembers", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "", "usesAdmissionTypeIcons", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyMemberViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyMemberViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Z", "OrionGuestInfoPartyModel", "OrionGuestInfoPartyMemberViewHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamGuestInfoPartyMemberAdapter extends RecyclerView.h<OrionGuestInfoPartyMemberViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final List<OrionGuestInfoPartyModel> partyMembers;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    private final boolean usesAdmissionTypeIcons;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGuestInfoPartyMemberItemViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGuestInfoPartyMemberItemViewBinding;)V", "", "position", "", "bind", "(I)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGuestInfoPartyMemberItemViewBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGuestInfoPartyMemberItemViewBinding;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "guestAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "partyMemberNameTextView", "Landroid/widget/TextView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrionGuestInfoPartyMemberViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionGuestInfoPartyMemberItemViewBinding binding;

        @NotNull
        private final MAAssetView guestAssetView;

        @NotNull
        private final TextView partyMemberNameTextView;
        final /* synthetic */ OrionPamGuestInfoPartyMemberAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionGuestInfoPartyMemberViewHolder(@NotNull OrionPamGuestInfoPartyMemberAdapter orionPamGuestInfoPartyMemberAdapter, OrionGuestInfoPartyMemberItemViewBinding orionGuestInfoPartyMemberItemViewBinding) {
            super(orionGuestInfoPartyMemberItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionGuestInfoPartyMemberItemViewBinding, "binding");
            this.this$0 = orionPamGuestInfoPartyMemberAdapter;
            this.binding = orionGuestInfoPartyMemberItemViewBinding;
            MAAssetView mAAssetView = orionGuestInfoPartyMemberItemViewBinding.partyMemberAssetView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView, "partyMemberAssetView");
            this.guestAssetView = mAAssetView;
            TextView textView = orionGuestInfoPartyMemberItemViewBinding.partyMemberName;
            Intrinsics.checkNotNullExpressionValue(textView, "partyMemberName");
            this.partyMemberNameTextView = textView;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(orionPamGuestInfoPartyMemberAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        public final void bind(int position) {
            MAImageConfigKt.applyImageConfig(this.guestAssetView, new MAImageConfig(((OrionGuestInfoPartyModel) this.this$0.partyMembers.get(position)).getGuestImage(), this.this$0.usesAdmissionTypeIcons ? R.dimen.orion_guest_info_wdw_party_member_icon_size : R.dimen.orion_guest_info_wdw_party_member_icon_size, 0, 4, (DefaultConstructorMarker) null));
            OrionGuestInfoPartyModel orionGuestInfoPartyModel = (OrionGuestInfoPartyModel) this.this$0.partyMembers.get(position);
            this.partyMemberNameTextView.setText(orionGuestInfoPartyModel.getDisplayedText());
            this.partyMemberNameTextView.setContentDescription(orionGuestInfoPartyModel.getContentDescription());
        }

        @NotNull
        public final OrionGuestInfoPartyMemberItemViewBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/guest_info/adapter/OrionPamGuestInfoPartyMemberAdapter$OrionGuestInfoPartyModel;", "Landroid/os/Parcelable;", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "", "contentDescription", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "()Ljava/lang/String;", "getContentDescription", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGuestInfoPartyModel implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionGuestInfoPartyModel> CREATOR = new Creator();

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String displayedText;

        @NotNull
        private final MAAssetType guestImage;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGuestInfoPartyModel> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGuestInfoPartyModel createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionGuestInfoPartyModel(parcel.readParcelable(OrionGuestInfoPartyModel.class.getClassLoader()), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGuestInfoPartyModel[] newArray(int i) {
                return new OrionGuestInfoPartyModel[i];
            }
        }

        public OrionGuestInfoPartyModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
            Intrinsics.checkNotNullParameter(str, "displayedText");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            this.guestImage = mAAssetType;
            this.displayedText = str;
            this.contentDescription = str2;
        }

        public static /* synthetic */ OrionGuestInfoPartyModel copy$default(OrionGuestInfoPartyModel orionGuestInfoPartyModel, MAAssetType mAAssetType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionGuestInfoPartyModel.guestImage;
            }
            if ((i & 2) != 0) {
                str = orionGuestInfoPartyModel.displayedText;
            }
            if ((i & 4) != 0) {
                str2 = orionGuestInfoPartyModel.contentDescription;
            }
            return orionGuestInfoPartyModel.copy(mAAssetType, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getGuestImage() {
            return this.guestImage;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayedText() {
            return this.displayedText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final OrionGuestInfoPartyModel copy(@NotNull MAAssetType guestImage, @NotNull String displayedText, @NotNull String contentDescription) {
            Intrinsics.checkNotNullParameter(guestImage, "guestImage");
            Intrinsics.checkNotNullParameter(displayedText, "displayedText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            return new OrionGuestInfoPartyModel(guestImage, displayedText, contentDescription);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGuestInfoPartyModel)) {
                return false;
            }
            OrionGuestInfoPartyModel orionGuestInfoPartyModel = (OrionGuestInfoPartyModel) other;
            return Intrinsics.areEqual(this.guestImage, orionGuestInfoPartyModel.guestImage) && Intrinsics.areEqual(this.displayedText, orionGuestInfoPartyModel.displayedText) && Intrinsics.areEqual(this.contentDescription, orionGuestInfoPartyModel.contentDescription);
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getDisplayedText() {
            return this.displayedText;
        }

        @NotNull
        public final MAAssetType getGuestImage() {
            return this.guestImage;
        }

        public int hashCode() {
            return (((this.guestImage.hashCode() * 31) + this.displayedText.hashCode()) * 31) + this.contentDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGuestInfoPartyModel(guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", contentDescription=" + this.contentDescription + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.guestImage, flags);
            dest.writeString(this.displayedText);
            dest.writeString(this.contentDescription);
        }
    }

    public OrionPamGuestInfoPartyMemberAdapter(@NotNull List<OrionGuestInfoPartyModel> list, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, boolean z) {
        Intrinsics.checkNotNullParameter(list, "partyMembers");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.partyMembers = list;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.usesAdmissionTypeIcons = z;
    }

    public int getItemCount() {
        return this.partyMembers.size();
    }

    public void onBindViewHolder(@NotNull OrionGuestInfoPartyMemberViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position);
    }

    @NotNull
    public OrionGuestInfoPartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionGuestInfoPartyMemberItemViewBinding orionGuestInfoPartyMemberItemViewBindingInflate = OrionGuestInfoPartyMemberItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionGuestInfoPartyMemberItemViewBindingInflate, "inflate(...)");
        return new OrionGuestInfoPartyMemberViewHolder(this, orionGuestInfoPartyMemberItemViewBindingInflate);
    }
}
