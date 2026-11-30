package com.disney.wdpro.opp.dine.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\u0013J^\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u001a\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b,\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b-\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b.\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b/\u0010\u001aR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b\n\u0010 \"\u0004\b1\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u0013¨\u00066"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", OppStringUtils.EMPTY_STRING, "id", "title", "message", "link", "mediaUrl", OppStringUtils.EMPTY_STRING, "isExpanded", OppStringUtils.EMPTY_STRING, "defaultIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "getViewType", "()I", "flags", OppStringUtils.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitle", "getMessage", "getLink", "getMediaUrl", "Z", "setExpanded", "(Z)V", "I", "getDefaultIcon", "CREATOR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductInlineDisclaimerRecyclerModel implements com.disney.wdpro.commons.adapter.g, Parcelable {
    private final int defaultIcon;

    @NotNull
    private final String id;
    private boolean isExpanded;

    @Nullable
    private final String link;

    @Nullable
    private final String mediaUrl;

    @Nullable
    private final String message;

    @Nullable
    private final String title;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", OppStringUtils.EMPTY_STRING, "size", OppStringUtils.EMPTY_STRING, "(I)[Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ProductInlineDisclaimerRecyclerModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ProductInlineDisclaimerRecyclerModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductInlineDisclaimerRecyclerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ProductInlineDisclaimerRecyclerModel[] newArray(int size) {
            return new ProductInlineDisclaimerRecyclerModel[size];
        }
    }

    public ProductInlineDisclaimerRecyclerModel(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.title = str2;
        this.message = str3;
        this.link = str4;
        this.mediaUrl = str5;
        this.isExpanded = z;
        this.defaultIcon = i;
    }

    public static /* synthetic */ ProductInlineDisclaimerRecyclerModel copy$default(ProductInlineDisclaimerRecyclerModel productInlineDisclaimerRecyclerModel, String str, String str2, String str3, String str4, String str5, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productInlineDisclaimerRecyclerModel.id;
        }
        if ((i2 & 2) != 0) {
            str2 = productInlineDisclaimerRecyclerModel.title;
        }
        if ((i2 & 4) != 0) {
            str3 = productInlineDisclaimerRecyclerModel.message;
        }
        if ((i2 & 8) != 0) {
            str4 = productInlineDisclaimerRecyclerModel.link;
        }
        if ((i2 & 16) != 0) {
            str5 = productInlineDisclaimerRecyclerModel.mediaUrl;
        }
        if ((i2 & 32) != 0) {
            z = productInlineDisclaimerRecyclerModel.isExpanded;
        }
        if ((i2 & 64) != 0) {
            i = productInlineDisclaimerRecyclerModel.defaultIcon;
        }
        boolean z2 = z;
        int i3 = i;
        String str6 = str5;
        String str7 = str3;
        return productInlineDisclaimerRecyclerModel.copy(str, str2, str7, str4, str6, z2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDefaultIcon() {
        return this.defaultIcon;
    }

    @NotNull
    public final ProductInlineDisclaimerRecyclerModel copy(@NotNull String id, @Nullable String title, @Nullable String message, @Nullable String link, @Nullable String mediaUrl, boolean isExpanded, int defaultIcon) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ProductInlineDisclaimerRecyclerModel(id, title, message, link, mediaUrl, isExpanded, defaultIcon);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInlineDisclaimerRecyclerModel)) {
            return false;
        }
        ProductInlineDisclaimerRecyclerModel productInlineDisclaimerRecyclerModel = (ProductInlineDisclaimerRecyclerModel) other;
        return Intrinsics.areEqual(this.id, productInlineDisclaimerRecyclerModel.id) && Intrinsics.areEqual(this.title, productInlineDisclaimerRecyclerModel.title) && Intrinsics.areEqual(this.message, productInlineDisclaimerRecyclerModel.message) && Intrinsics.areEqual(this.link, productInlineDisclaimerRecyclerModel.link) && Intrinsics.areEqual(this.mediaUrl, productInlineDisclaimerRecyclerModel.mediaUrl) && this.isExpanded == productInlineDisclaimerRecyclerModel.isExpanded && this.defaultIcon == productInlineDisclaimerRecyclerModel.defaultIcon;
    }

    public final int getDefaultIcon() {
        return this.defaultIcon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.PRODUCT_INLINE_DISCLAIMER_VIEW_TYPE;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mediaUrl;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.isExpanded)) * 31) + Integer.hashCode(this.defaultIcon);
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    @NotNull
    public String toString() {
        return "ProductInlineDisclaimerRecyclerModel(id=" + this.id + ", title=" + this.title + ", message=" + this.message + ", link=" + this.link + ", mediaUrl=" + this.mediaUrl + ", isExpanded=" + this.isExpanded + ", defaultIcon=" + this.defaultIcon + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.message);
        parcel.writeString(this.link);
        parcel.writeString(this.mediaUrl);
        parcel.writeByte(this.isExpanded ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.defaultIcon);
    }

    public /* synthetic */ ProductInlineDisclaimerRecyclerModel(String str, String str2, String str3, String str4, String str5, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4, str5, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? -1 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProductInlineDisclaimerRecyclerModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? OppStringUtils.EMPTY_STRING : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? OppStringUtils.EMPTY_STRING : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? OppStringUtils.EMPTY_STRING : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? OppStringUtils.EMPTY_STRING : string4;
        String string5 = parcel.readString();
        this(str, str2, str3, str4, string5 == null ? OppStringUtils.EMPTY_STRING : string5, parcel.readByte() != 0, parcel.readInt());
    }
}
