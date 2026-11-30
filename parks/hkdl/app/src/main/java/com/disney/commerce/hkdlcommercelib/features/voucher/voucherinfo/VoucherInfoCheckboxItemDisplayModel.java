package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxItemDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "defaultSelected", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "subtitle", "containerContentDescription", "checkboxContentDescription", "titleContentDescription", "subtitleContentDescription", "<init>", "(Ljava/lang/String;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDefaultSelected", "()Z", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getContainerContentDescription", "getCheckboxContentDescription", "getTitleContentDescription", "getSubtitleContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherInfoCheckboxItemDisplayModel {
    public static final int $stable = 8;
    private final String checkboxContentDescription;
    private final String containerContentDescription;
    private final boolean defaultSelected;
    private final String id;
    private final CharSequence subtitle;
    private final String subtitleContentDescription;
    private final CharSequence title;
    private final String titleContentDescription;

    public VoucherInfoCheckboxItemDisplayModel(String str, boolean z, CharSequence charSequence, CharSequence charSequence2, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        this.id = str;
        this.defaultSelected = z;
        this.title = charSequence;
        this.subtitle = charSequence2;
        this.containerContentDescription = str2;
        this.checkboxContentDescription = str3;
        this.titleContentDescription = str4;
        this.subtitleContentDescription = str5;
    }

    public static /* synthetic */ VoucherInfoCheckboxItemDisplayModel copy$default(VoucherInfoCheckboxItemDisplayModel voucherInfoCheckboxItemDisplayModel, String str, boolean z, CharSequence charSequence, CharSequence charSequence2, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voucherInfoCheckboxItemDisplayModel.id;
        }
        if ((i & 2) != 0) {
            z = voucherInfoCheckboxItemDisplayModel.defaultSelected;
        }
        if ((i & 4) != 0) {
            charSequence = voucherInfoCheckboxItemDisplayModel.title;
        }
        if ((i & 8) != 0) {
            charSequence2 = voucherInfoCheckboxItemDisplayModel.subtitle;
        }
        if ((i & 16) != 0) {
            str2 = voucherInfoCheckboxItemDisplayModel.containerContentDescription;
        }
        if ((i & 32) != 0) {
            str3 = voucherInfoCheckboxItemDisplayModel.checkboxContentDescription;
        }
        if ((i & 64) != 0) {
            str4 = voucherInfoCheckboxItemDisplayModel.titleContentDescription;
        }
        if ((i & 128) != 0) {
            str5 = voucherInfoCheckboxItemDisplayModel.subtitleContentDescription;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        return voucherInfoCheckboxItemDisplayModel.copy(str, z, charSequence, charSequence2, str8, str9, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDefaultSelected() {
        return this.defaultSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCheckboxContentDescription() {
        return this.checkboxContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final VoucherInfoCheckboxItemDisplayModel copy(String id, boolean defaultSelected, CharSequence title, CharSequence subtitle, String containerContentDescription, String checkboxContentDescription, String titleContentDescription, String subtitleContentDescription) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        return new VoucherInfoCheckboxItemDisplayModel(id, defaultSelected, title, subtitle, containerContentDescription, checkboxContentDescription, titleContentDescription, subtitleContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherInfoCheckboxItemDisplayModel)) {
            return false;
        }
        VoucherInfoCheckboxItemDisplayModel voucherInfoCheckboxItemDisplayModel = (VoucherInfoCheckboxItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, voucherInfoCheckboxItemDisplayModel.id) && this.defaultSelected == voucherInfoCheckboxItemDisplayModel.defaultSelected && Intrinsics.areEqual(this.title, voucherInfoCheckboxItemDisplayModel.title) && Intrinsics.areEqual(this.subtitle, voucherInfoCheckboxItemDisplayModel.subtitle) && Intrinsics.areEqual(this.containerContentDescription, voucherInfoCheckboxItemDisplayModel.containerContentDescription) && Intrinsics.areEqual(this.checkboxContentDescription, voucherInfoCheckboxItemDisplayModel.checkboxContentDescription) && Intrinsics.areEqual(this.titleContentDescription, voucherInfoCheckboxItemDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, voucherInfoCheckboxItemDisplayModel.subtitleContentDescription);
    }

    public final String getCheckboxContentDescription() {
        return this.checkboxContentDescription;
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final boolean getDefaultSelected() {
        return this.defaultSelected;
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.defaultSelected)) * 31;
        CharSequence charSequence = this.title;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str = this.containerContentDescription;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.checkboxContentDescription;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleContentDescription;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleContentDescription;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        boolean z = this.defaultSelected;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "VoucherInfoCheckboxItemDisplayModel(id=" + str + ", defaultSelected=" + z + ", title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", containerContentDescription=" + this.containerContentDescription + ", checkboxContentDescription=" + this.checkboxContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ")";
    }

    public /* synthetic */ VoucherInfoCheckboxItemDisplayModel(String str, boolean z, CharSequence charSequence, CharSequence charSequence2, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : charSequence, (i & 8) != 0 ? null : charSequence2, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5);
    }
}
