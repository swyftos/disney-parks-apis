package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;", C4Constants.LogDomain.DEFAULT, "imageContentDescription", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "descriptionContentDescription", "buttonContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageContentDescription", "()Ljava/lang/String;", "getTitleContentDescription", "getDescriptionContentDescription", "getButtonContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EmptyStatusDisplayModel {
    public static final int $stable = 0;
    private final String buttonContentDescription;
    private final String descriptionContentDescription;
    private final String imageContentDescription;
    private final String titleContentDescription;

    public EmptyStatusDisplayModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ EmptyStatusDisplayModel copy$default(EmptyStatusDisplayModel emptyStatusDisplayModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emptyStatusDisplayModel.imageContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = emptyStatusDisplayModel.titleContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = emptyStatusDisplayModel.descriptionContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = emptyStatusDisplayModel.buttonContentDescription;
        }
        return emptyStatusDisplayModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButtonContentDescription() {
        return this.buttonContentDescription;
    }

    public final EmptyStatusDisplayModel copy(String imageContentDescription, String titleContentDescription, String descriptionContentDescription, String buttonContentDescription) {
        return new EmptyStatusDisplayModel(imageContentDescription, titleContentDescription, descriptionContentDescription, buttonContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyStatusDisplayModel)) {
            return false;
        }
        EmptyStatusDisplayModel emptyStatusDisplayModel = (EmptyStatusDisplayModel) other;
        return Intrinsics.areEqual(this.imageContentDescription, emptyStatusDisplayModel.imageContentDescription) && Intrinsics.areEqual(this.titleContentDescription, emptyStatusDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.descriptionContentDescription, emptyStatusDisplayModel.descriptionContentDescription) && Intrinsics.areEqual(this.buttonContentDescription, emptyStatusDisplayModel.buttonContentDescription);
    }

    public final String getButtonContentDescription() {
        return this.buttonContentDescription;
    }

    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.imageContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonContentDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "EmptyStatusDisplayModel(imageContentDescription=" + this.imageContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", descriptionContentDescription=" + this.descriptionContentDescription + ", buttonContentDescription=" + this.buttonContentDescription + ")";
    }

    public EmptyStatusDisplayModel(String str, String str2, String str3, String str4) {
        this.imageContentDescription = str;
        this.titleContentDescription = str2;
        this.descriptionContentDescription = str3;
        this.buttonContentDescription = str4;
    }

    public /* synthetic */ EmptyStatusDisplayModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
