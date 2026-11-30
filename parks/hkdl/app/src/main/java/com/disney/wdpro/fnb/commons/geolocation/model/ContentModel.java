package com.disney.wdpro.fnb.commons.geolocation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "Landroid/os/Parcelable;", "", "titlePage", "header", "subHeader", ResortConfigurationModel.MB_PRIMARY_BTN, ResortConfigurationModel.MB_SECONDARY_BTN, "Lgv/a;", "modelType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgv/a;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "a", "e", "c", "d", "Lgv/a;", "b", "()Lgv/a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContentModel implements Parcelable {
    private final String header;
    private final gv.a modelType;
    private final String primaryButton;
    private final String secondaryButton;
    private final String subHeader;
    private final String titlePage;
    public static final Parcelable.Creator<ContentModel> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ContentModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ContentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContentModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), gv.a.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ContentModel[] newArray(int i) {
            return new ContentModel[i];
        }
    }

    public ContentModel(String str, String str2, String str3, String str4, String str5, gv.a aVar) {
        Intrinsics.checkNotNullParameter(str2, "header");
        Intrinsics.checkNotNullParameter(str3, "subHeader");
        Intrinsics.checkNotNullParameter(str4, ResortConfigurationModel.MB_PRIMARY_BTN);
        Intrinsics.checkNotNullParameter(str5, ResortConfigurationModel.MB_SECONDARY_BTN);
        Intrinsics.checkNotNullParameter(aVar, "modelType");
        this.titlePage = str;
        this.header = str2;
        this.subHeader = str3;
        this.primaryButton = str4;
        this.secondaryButton = str5;
        this.modelType = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final gv.a getModelType() {
        return this.modelType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPrimaryButton() {
        return this.primaryButton;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSecondaryButton() {
        return this.secondaryButton;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentModel)) {
            return false;
        }
        ContentModel contentModel = (ContentModel) other;
        return Intrinsics.areEqual(this.titlePage, contentModel.titlePage) && Intrinsics.areEqual(this.header, contentModel.header) && Intrinsics.areEqual(this.subHeader, contentModel.subHeader) && Intrinsics.areEqual(this.primaryButton, contentModel.primaryButton) && Intrinsics.areEqual(this.secondaryButton, contentModel.secondaryButton) && this.modelType == contentModel.modelType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitlePage() {
        return this.titlePage;
    }

    public int hashCode() {
        String str = this.titlePage;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.header.hashCode()) * 31) + this.subHeader.hashCode()) * 31) + this.primaryButton.hashCode()) * 31) + this.secondaryButton.hashCode()) * 31) + this.modelType.hashCode();
    }

    public String toString() {
        return "ContentModel(titlePage=" + this.titlePage + ", header=" + this.header + ", subHeader=" + this.subHeader + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ", modelType=" + this.modelType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.titlePage);
        dest.writeString(this.header);
        dest.writeString(this.subHeader);
        dest.writeString(this.primaryButton);
        dest.writeString(this.secondaryButton);
        dest.writeString(this.modelType.name());
    }

    public /* synthetic */ ContentModel(String str, String str2, String str3, String str4, String str5, gv.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, str3, str4, (i & 16) != 0 ? "" : str5, aVar);
    }
}
