package com.disney.commerce.hkdlcommercelib.view.genericpopup;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\u009b\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0006\u00103\u001a\u00020\u0012J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0012HÖ\u0001J\t\u00109\u001a\u00020\tHÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006?"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "Landroid/os/Parcelable;", "type", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/PopUpType;", "title", C4Constants.LogDomain.DEFAULT, "contentList", C4Constants.LogDomain.DEFAULT, "leftButtonText", C4Constants.LogDomain.DEFAULT, "confirmButtonText", "bottomButtonText", "titleContentDescription", "contentListContentDescription", "leftButtonContentDescription", "confirmButtonContentDescription", "bottomButtonContentDescription", "overlayColor", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/PopUpType;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getType", "()Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/PopUpType;", "getTitle", "()Ljava/lang/CharSequence;", "getContentList", "()Ljava/util/List;", "getLeftButtonText", "()Ljava/lang/String;", "getConfirmButtonText", "getBottomButtonText", "getTitleContentDescription", "getContentListContentDescription", "getLeftButtonContentDescription", "getConfirmButtonContentDescription", "getBottomButtonContentDescription", "getOverlayColor", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GenericPopUpDialogDisplayModel implements Parcelable {
    private final String bottomButtonContentDescription;
    private final String bottomButtonText;
    private final String confirmButtonContentDescription;
    private final String confirmButtonText;
    private final List<CharSequence> contentList;
    private final String contentListContentDescription;
    private final String leftButtonContentDescription;
    private final String leftButtonText;
    private final int overlayColor;
    private final CharSequence title;
    private final String titleContentDescription;
    private final PopUpType type;
    public static final Parcelable.Creator<GenericPopUpDialogDisplayModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<GenericPopUpDialogDisplayModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericPopUpDialogDisplayModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PopUpType popUpType = (PopUpType) parcel.readParcelable(GenericPopUpDialogDisplayModel.class.getClassLoader());
            CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new GenericPopUpDialogDisplayModel(popUpType, charSequence, arrayList, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericPopUpDialogDisplayModel[] newArray(int i) {
            return new GenericPopUpDialogDisplayModel[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericPopUpDialogDisplayModel(PopUpType popUpType, CharSequence charSequence, List<? extends CharSequence> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        Intrinsics.checkNotNullParameter(popUpType, "type");
        this.type = popUpType;
        this.title = charSequence;
        this.contentList = list;
        this.leftButtonText = str;
        this.confirmButtonText = str2;
        this.bottomButtonText = str3;
        this.titleContentDescription = str4;
        this.contentListContentDescription = str5;
        this.leftButtonContentDescription = str6;
        this.confirmButtonContentDescription = str7;
        this.bottomButtonContentDescription = str8;
        this.overlayColor = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenericPopUpDialogDisplayModel copy$default(GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel, PopUpType popUpType, CharSequence charSequence, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            popUpType = genericPopUpDialogDisplayModel.type;
        }
        if ((i2 & 2) != 0) {
            charSequence = genericPopUpDialogDisplayModel.title;
        }
        if ((i2 & 4) != 0) {
            list = genericPopUpDialogDisplayModel.contentList;
        }
        if ((i2 & 8) != 0) {
            str = genericPopUpDialogDisplayModel.leftButtonText;
        }
        if ((i2 & 16) != 0) {
            str2 = genericPopUpDialogDisplayModel.confirmButtonText;
        }
        if ((i2 & 32) != 0) {
            str3 = genericPopUpDialogDisplayModel.bottomButtonText;
        }
        if ((i2 & 64) != 0) {
            str4 = genericPopUpDialogDisplayModel.titleContentDescription;
        }
        if ((i2 & 128) != 0) {
            str5 = genericPopUpDialogDisplayModel.contentListContentDescription;
        }
        if ((i2 & 256) != 0) {
            str6 = genericPopUpDialogDisplayModel.leftButtonContentDescription;
        }
        if ((i2 & 512) != 0) {
            str7 = genericPopUpDialogDisplayModel.confirmButtonContentDescription;
        }
        if ((i2 & 1024) != 0) {
            str8 = genericPopUpDialogDisplayModel.bottomButtonContentDescription;
        }
        if ((i2 & 2048) != 0) {
            i = genericPopUpDialogDisplayModel.overlayColor;
        }
        String str9 = str8;
        int i3 = i;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        String str14 = str2;
        String str15 = str3;
        return genericPopUpDialogDisplayModel.copy(popUpType, charSequence, list, str, str14, str15, str12, str13, str10, str11, str9, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PopUpType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getConfirmButtonContentDescription() {
        return this.confirmButtonContentDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBottomButtonContentDescription() {
        return this.bottomButtonContentDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getOverlayColor() {
        return this.overlayColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    public final List<CharSequence> component3() {
        return this.contentList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLeftButtonText() {
        return this.leftButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBottomButtonText() {
        return this.bottomButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContentListContentDescription() {
        return this.contentListContentDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLeftButtonContentDescription() {
        return this.leftButtonContentDescription;
    }

    public final GenericPopUpDialogDisplayModel copy(PopUpType type, CharSequence title, List<? extends CharSequence> contentList, String leftButtonText, String confirmButtonText, String bottomButtonText, String titleContentDescription, String contentListContentDescription, String leftButtonContentDescription, String confirmButtonContentDescription, String bottomButtonContentDescription, int overlayColor) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new GenericPopUpDialogDisplayModel(type, title, contentList, leftButtonText, confirmButtonText, bottomButtonText, titleContentDescription, contentListContentDescription, leftButtonContentDescription, confirmButtonContentDescription, bottomButtonContentDescription, overlayColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericPopUpDialogDisplayModel)) {
            return false;
        }
        GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = (GenericPopUpDialogDisplayModel) other;
        return Intrinsics.areEqual(this.type, genericPopUpDialogDisplayModel.type) && Intrinsics.areEqual(this.title, genericPopUpDialogDisplayModel.title) && Intrinsics.areEqual(this.contentList, genericPopUpDialogDisplayModel.contentList) && Intrinsics.areEqual(this.leftButtonText, genericPopUpDialogDisplayModel.leftButtonText) && Intrinsics.areEqual(this.confirmButtonText, genericPopUpDialogDisplayModel.confirmButtonText) && Intrinsics.areEqual(this.bottomButtonText, genericPopUpDialogDisplayModel.bottomButtonText) && Intrinsics.areEqual(this.titleContentDescription, genericPopUpDialogDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.contentListContentDescription, genericPopUpDialogDisplayModel.contentListContentDescription) && Intrinsics.areEqual(this.leftButtonContentDescription, genericPopUpDialogDisplayModel.leftButtonContentDescription) && Intrinsics.areEqual(this.confirmButtonContentDescription, genericPopUpDialogDisplayModel.confirmButtonContentDescription) && Intrinsics.areEqual(this.bottomButtonContentDescription, genericPopUpDialogDisplayModel.bottomButtonContentDescription) && this.overlayColor == genericPopUpDialogDisplayModel.overlayColor;
    }

    public final String getBottomButtonContentDescription() {
        return this.bottomButtonContentDescription;
    }

    public final String getBottomButtonText() {
        return this.bottomButtonText;
    }

    public final String getConfirmButtonContentDescription() {
        return this.confirmButtonContentDescription;
    }

    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final List<CharSequence> getContentList() {
        return this.contentList;
    }

    public final String getContentListContentDescription() {
        return this.contentListContentDescription;
    }

    public final String getLeftButtonContentDescription() {
        return this.leftButtonContentDescription;
    }

    public final String getLeftButtonText() {
        return this.leftButtonText;
    }

    public final int getOverlayColor() {
        return this.overlayColor;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public final PopUpType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        CharSequence charSequence = this.title;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        List<CharSequence> list = this.contentList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.leftButtonText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.confirmButtonText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bottomButtonText;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.titleContentDescription;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentListContentDescription;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.leftButtonContentDescription;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.confirmButtonContentDescription;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bottomButtonContentDescription;
        return ((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31) + Integer.hashCode(this.overlayColor);
    }

    public String toString() {
        PopUpType popUpType = this.type;
        CharSequence charSequence = this.title;
        return "GenericPopUpDialogDisplayModel(type=" + popUpType + ", title=" + ((Object) charSequence) + ", contentList=" + this.contentList + ", leftButtonText=" + this.leftButtonText + ", confirmButtonText=" + this.confirmButtonText + ", bottomButtonText=" + this.bottomButtonText + ", titleContentDescription=" + this.titleContentDescription + ", contentListContentDescription=" + this.contentListContentDescription + ", leftButtonContentDescription=" + this.leftButtonContentDescription + ", confirmButtonContentDescription=" + this.confirmButtonContentDescription + ", bottomButtonContentDescription=" + this.bottomButtonContentDescription + ", overlayColor=" + this.overlayColor + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.type, flags);
        TextUtils.writeToParcel(this.title, dest, flags);
        List<CharSequence> list = this.contentList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CharSequence> it = list.iterator();
            while (it.hasNext()) {
                TextUtils.writeToParcel(it.next(), dest, flags);
            }
        }
        dest.writeString(this.leftButtonText);
        dest.writeString(this.confirmButtonText);
        dest.writeString(this.bottomButtonText);
        dest.writeString(this.titleContentDescription);
        dest.writeString(this.contentListContentDescription);
        dest.writeString(this.leftButtonContentDescription);
        dest.writeString(this.confirmButtonContentDescription);
        dest.writeString(this.bottomButtonContentDescription);
        dest.writeInt(this.overlayColor);
    }

    public /* synthetic */ GenericPopUpDialogDisplayModel(PopUpType popUpType, CharSequence charSequence, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(popUpType, charSequence, list, (i2 & 8) != 0 ? null : str, str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : str8, (i2 & 2048) != 0 ? R.color.dialog_background_color_80_opacity : i);
    }
}
