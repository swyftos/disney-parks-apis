package com.disney.wdpro.fnb.commons.geolocation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "titlePage", "header", "subHeader", "primaryButton", "secondaryButton", "Lcq/a;", "modelType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcq/a;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "a", "e", "c", "d", "Lcq/a;", "b", "()Lcq/a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContentModel implements Parcelable {

    @NotNull
    private final String header;

    @NotNull
    private final cq.a modelType;

    @NotNull
    private final String primaryButton;

    @NotNull
    private final String secondaryButton;

    @NotNull
    private final String subHeader;

    @Nullable
    private final String titlePage;

    @NotNull
    public static final Parcelable.Creator<ContentModel> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ContentModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ContentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContentModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), cq.a.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ContentModel[] newArray(int i) {
            return new ContentModel[i];
        }
    }

    public ContentModel(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull cq.a aVar) {
        Intrinsics.checkNotNullParameter(str2, "header");
        Intrinsics.checkNotNullParameter(str3, "subHeader");
        Intrinsics.checkNotNullParameter(str4, "primaryButton");
        Intrinsics.checkNotNullParameter(str5, "secondaryButton");
        Intrinsics.checkNotNullParameter(aVar, "modelType");
        this.titlePage = str;
        this.header = str2;
        this.subHeader = str3;
        this.primaryButton = str4;
        this.secondaryButton = str5;
        this.modelType = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final cq.a getModelType() {
        return this.modelType;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPrimaryButton() {
        return this.primaryButton;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSecondaryButton() {
        return this.secondaryButton;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentModel)) {
            return false;
        }
        ContentModel contentModel = (ContentModel) other;
        return Intrinsics.areEqual(this.titlePage, contentModel.titlePage) && Intrinsics.areEqual(this.header, contentModel.header) && Intrinsics.areEqual(this.subHeader, contentModel.subHeader) && Intrinsics.areEqual(this.primaryButton, contentModel.primaryButton) && Intrinsics.areEqual(this.secondaryButton, contentModel.secondaryButton) && this.modelType == contentModel.modelType;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitlePage() {
        return this.titlePage;
    }

    public int hashCode() {
        String str = this.titlePage;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.header.hashCode()) * 31) + this.subHeader.hashCode()) * 31) + this.primaryButton.hashCode()) * 31) + this.secondaryButton.hashCode()) * 31) + this.modelType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentModel(titlePage=" + this.titlePage + ", header=" + this.header + ", subHeader=" + this.subHeader + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ", modelType=" + this.modelType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.titlePage);
        dest.writeString(this.header);
        dest.writeString(this.subHeader);
        dest.writeString(this.primaryButton);
        dest.writeString(this.secondaryButton);
        dest.writeString(this.modelType.name());
    }

    public /* synthetic */ ContentModel(String str, String str2, String str3, String str4, String str5, cq.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, str3, str4, (i & 16) != 0 ? StringUtils.EMPTY : str5, aVar);
    }
}
