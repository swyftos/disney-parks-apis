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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b#\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b$\u0010\u0015¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", OppStringUtils.EMPTY_STRING, "title", "message", "mediaUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "flags", OppStringUtils.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getMessage", "getMediaUrl", "CREATOR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDisclaimerRecyclerModel implements com.disney.wdpro.commons.adapter.g, Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String mediaUrl;

    @Nullable
    private final String message;

    @Nullable
    private final String title;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.ui.model.ProductDisclaimerRecyclerModel$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", OppStringUtils.EMPTY_STRING, "size", OppStringUtils.EMPTY_STRING, "(I)[Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ProductDisclaimerRecyclerModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ProductDisclaimerRecyclerModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductDisclaimerRecyclerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ProductDisclaimerRecyclerModel[] newArray(int size) {
            return new ProductDisclaimerRecyclerModel[size];
        }
    }

    public ProductDisclaimerRecyclerModel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.title = str;
        this.message = str2;
        this.mediaUrl = str3;
    }

    public static /* synthetic */ ProductDisclaimerRecyclerModel copy$default(ProductDisclaimerRecyclerModel productDisclaimerRecyclerModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productDisclaimerRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = productDisclaimerRecyclerModel.message;
        }
        if ((i & 4) != 0) {
            str3 = productDisclaimerRecyclerModel.mediaUrl;
        }
        return productDisclaimerRecyclerModel.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    public final ProductDisclaimerRecyclerModel copy(@Nullable String title, @Nullable String message, @Nullable String mediaUrl) {
        return new ProductDisclaimerRecyclerModel(title, message, mediaUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDisclaimerRecyclerModel)) {
            return false;
        }
        ProductDisclaimerRecyclerModel productDisclaimerRecyclerModel = (ProductDisclaimerRecyclerModel) other;
        return Intrinsics.areEqual(this.title, productDisclaimerRecyclerModel.title) && Intrinsics.areEqual(this.message, productDisclaimerRecyclerModel.message) && Intrinsics.areEqual(this.mediaUrl, productDisclaimerRecyclerModel.mediaUrl);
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
        return OPPAdapterConstants.PRODUCT_DISCLAIMER_VIEW_TYPE;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mediaUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductDisclaimerRecyclerModel(title=" + this.title + ", message=" + this.message + ", mediaUrl=" + this.mediaUrl + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.title);
        parcel.writeString(this.message);
        parcel.writeString(this.mediaUrl);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProductDisclaimerRecyclerModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = OppStringUtils.EMPTY_STRING;
        string = string == null ? OppStringUtils.EMPTY_STRING : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? OppStringUtils.EMPTY_STRING : string2;
        String string3 = parcel.readString();
        this(string, string2, string3 != null ? string3 : str);
    }
}
