package com.disney.wdpro.ma.ui.views.party;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.ui.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyMemberViewHolder;", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "partyMembers", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "", "usesAdmissionTypeIcons", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyMemberViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyMemberViewHolder;I)V", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Z", "MAPartyGuestModel", "MAPartyMemberViewHolder", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMemberAdapter extends RecyclerView.h<MAPartyMemberViewHolder> {

    @NotNull
    private final List<MAPartyGuestModel> partyMembers;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    private final boolean usesAdmissionTypeIcons;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter;Landroid/view/View;)V", "", "displayedText", "sanitizeForDisplay", "(Ljava/lang/String;)Ljava/lang/String;", "", "position", "", "bind", "(I)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "displayIcon", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayName", "Landroid/widget/TextView;", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAPartyMemberViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView displayIcon;

        @NotNull
        private final TextView displayName;
        final /* synthetic */ MAPartyMemberAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAPartyMemberViewHolder(@NotNull MAPartyMemberAdapter mAPartyMemberAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAPartyMemberAdapter;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.partyMemberIcon);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.displayIcon = mAAssetView;
            View viewFindViewById = view.findViewById(R.id.partyMemberName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.displayName = (TextView) viewFindViewById;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mAPartyMemberAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        private final String sanitizeForDisplay(String displayedText) {
            return new Regex("\\s").replace(displayedText, "\n");
        }

        public final void bind(int position) {
            int i = this.this$0.usesAdmissionTypeIcons ? R.dimen.ma_admission_icon_size : R.dimen.ma_character_avatar_size;
            MAPartyGuestModel mAPartyGuestModel = (MAPartyGuestModel) this.this$0.partyMembers.get(position);
            int dimensionPixelSize = ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(i);
            MAAssetView mAAssetView = this.displayIcon;
            mAAssetView.drawAsset(mAPartyGuestModel.getGuestImage());
            mAAssetView.getLayoutParams().height = dimensionPixelSize;
            mAAssetView.getLayoutParams().width = dimensionPixelSize;
            mAAssetView.setVisibility(0);
            this.displayName.setMaxWidth(dimensionPixelSize * 2);
            this.displayName.setText(sanitizeForDisplay(mAPartyGuestModel.getDisplayedText()));
            i.n(this.displayName, mAPartyGuestModel.getDisplayedTextStyle());
            ((RecyclerView.g0) this).itemView.setContentDescription(mAPartyGuestModel.getContentDescription());
        }
    }

    public MAPartyMemberAdapter(@NotNull List<MAPartyGuestModel> list, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, boolean z) {
        Intrinsics.checkNotNullParameter(list, "partyMembers");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.partyMembers = list;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.usesAdmissionTypeIcons = z;
    }

    public int getItemCount() {
        return this.partyMembers.size();
    }

    public void onBindViewHolder(@NotNull MAPartyMemberViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position);
    }

    @NotNull
    public MAPartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAPartyMemberViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_party_member_item_view, false, 2, (Object) null));
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\bJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "Landroid/os/Parcelable;", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "", "contentDescription", "displayedTextStyle", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;I)V", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "()Ljava/lang/String;", "getContentDescription", "getDisplayedTextStyle", "()I", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAPartyGuestModel implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<MAPartyGuestModel> CREATOR = new Creator();

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String displayedText;
        private final int displayedTextStyle;

        @NotNull
        private final MAAssetType guestImage;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAPartyGuestModel> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPartyGuestModel createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAPartyGuestModel(parcel.readParcelable(MAPartyGuestModel.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPartyGuestModel[] newArray(int i) {
                return new MAPartyGuestModel[i];
            }
        }

        public MAPartyGuestModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
            Intrinsics.checkNotNullParameter(str, "displayedText");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            this.guestImage = mAAssetType;
            this.displayedText = str;
            this.contentDescription = str2;
            this.displayedTextStyle = i;
        }

        public static /* synthetic */ MAPartyGuestModel copy$default(MAPartyGuestModel mAPartyGuestModel, MAAssetType mAAssetType, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mAAssetType = mAPartyGuestModel.guestImage;
            }
            if ((i2 & 2) != 0) {
                str = mAPartyGuestModel.displayedText;
            }
            if ((i2 & 4) != 0) {
                str2 = mAPartyGuestModel.contentDescription;
            }
            if ((i2 & 8) != 0) {
                i = mAPartyGuestModel.displayedTextStyle;
            }
            return mAPartyGuestModel.copy(mAAssetType, str, str2, i);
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

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDisplayedTextStyle() {
            return this.displayedTextStyle;
        }

        @NotNull
        public final MAPartyGuestModel copy(@NotNull MAAssetType guestImage, @NotNull String displayedText, @NotNull String contentDescription, int displayedTextStyle) {
            Intrinsics.checkNotNullParameter(guestImage, "guestImage");
            Intrinsics.checkNotNullParameter(displayedText, "displayedText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            return new MAPartyGuestModel(guestImage, displayedText, contentDescription, displayedTextStyle);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPartyGuestModel)) {
                return false;
            }
            MAPartyGuestModel mAPartyGuestModel = (MAPartyGuestModel) other;
            return Intrinsics.areEqual(this.guestImage, mAPartyGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, mAPartyGuestModel.displayedText) && Intrinsics.areEqual(this.contentDescription, mAPartyGuestModel.contentDescription) && this.displayedTextStyle == mAPartyGuestModel.displayedTextStyle;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getDisplayedText() {
            return this.displayedText;
        }

        public final int getDisplayedTextStyle() {
            return this.displayedTextStyle;
        }

        @NotNull
        public final MAAssetType getGuestImage() {
            return this.guestImage;
        }

        public int hashCode() {
            return (((((this.guestImage.hashCode() * 31) + this.displayedText.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + Integer.hashCode(this.displayedTextStyle);
        }

        @NotNull
        public String toString() {
            return "MAPartyGuestModel(guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", contentDescription=" + this.contentDescription + ", displayedTextStyle=" + this.displayedTextStyle + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.guestImage, flags);
            dest.writeString(this.displayedText);
            dest.writeString(this.contentDescription);
            dest.writeInt(this.displayedTextStyle);
        }

        public /* synthetic */ MAPartyGuestModel(MAAssetType mAAssetType, String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetType, str, str2, (i2 & 8) != 0 ? R.style.TWDCFont_Light_C2_D : i);
        }
    }
}
