package com.disney.hkdluilib.view.optionpickerdialog;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u0091\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\nHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\rHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001b¨\u00063"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "containerContentDescriptionValue", "titleContentDescriptionValue", "optionItemContentDescriptionValueList", "", "doneButtonContentDescriptionValue", "title", "", "list", "defaultSelectedIndexList", "", "maxSelection", "minSelection", "doneText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/util/List;Ljava/util/List;IILjava/lang/CharSequence;)V", "getId", "()Ljava/lang/String;", "getContainerContentDescriptionValue", "getTitleContentDescriptionValue", "getOptionItemContentDescriptionValueList", "()Ljava/util/List;", "getDoneButtonContentDescriptionValue", "getTitle", "()Ljava/lang/CharSequence;", "getList", "getDefaultSelectedIndexList", "getMaxSelection", "()I", "getMinSelection", "getDoneText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionPickerDialogDisplayModel {
    public static final int $stable = 8;
    private final String containerContentDescriptionValue;
    private final List<Integer> defaultSelectedIndexList;
    private final String doneButtonContentDescriptionValue;
    private final CharSequence doneText;
    private final String id;
    private final List<CharSequence> list;
    private final int maxSelection;
    private final int minSelection;
    private final List<String> optionItemContentDescriptionValueList;
    private final CharSequence title;
    private final String titleContentDescriptionValue;

    /* JADX WARN: Multi-variable type inference failed */
    public OptionPickerDialogDisplayModel(String str, String str2, String str3, List<String> list, String str4, CharSequence charSequence, List<? extends CharSequence> list2, List<Integer> list3, int i, int i2, CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(list2, "list");
        Intrinsics.checkNotNullParameter(list3, "defaultSelectedIndexList");
        Intrinsics.checkNotNullParameter(charSequence2, "doneText");
        this.id = str;
        this.containerContentDescriptionValue = str2;
        this.titleContentDescriptionValue = str3;
        this.optionItemContentDescriptionValueList = list;
        this.doneButtonContentDescriptionValue = str4;
        this.title = charSequence;
        this.list = list2;
        this.defaultSelectedIndexList = list3;
        this.maxSelection = i;
        this.minSelection = i2;
        this.doneText = charSequence2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OptionPickerDialogDisplayModel copy$default(OptionPickerDialogDisplayModel optionPickerDialogDisplayModel, String str, String str2, String str3, List list, String str4, CharSequence charSequence, List list2, List list3, int i, int i2, CharSequence charSequence2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = optionPickerDialogDisplayModel.id;
        }
        if ((i3 & 2) != 0) {
            str2 = optionPickerDialogDisplayModel.containerContentDescriptionValue;
        }
        if ((i3 & 4) != 0) {
            str3 = optionPickerDialogDisplayModel.titleContentDescriptionValue;
        }
        if ((i3 & 8) != 0) {
            list = optionPickerDialogDisplayModel.optionItemContentDescriptionValueList;
        }
        if ((i3 & 16) != 0) {
            str4 = optionPickerDialogDisplayModel.doneButtonContentDescriptionValue;
        }
        if ((i3 & 32) != 0) {
            charSequence = optionPickerDialogDisplayModel.title;
        }
        if ((i3 & 64) != 0) {
            list2 = optionPickerDialogDisplayModel.list;
        }
        if ((i3 & Barcode.ITF) != 0) {
            list3 = optionPickerDialogDisplayModel.defaultSelectedIndexList;
        }
        if ((i3 & 256) != 0) {
            i = optionPickerDialogDisplayModel.maxSelection;
        }
        if ((i3 & Barcode.UPC_A) != 0) {
            i2 = optionPickerDialogDisplayModel.minSelection;
        }
        if ((i3 & Barcode.UPC_E) != 0) {
            charSequence2 = optionPickerDialogDisplayModel.doneText;
        }
        int i4 = i2;
        CharSequence charSequence3 = charSequence2;
        List list4 = list3;
        int i5 = i;
        CharSequence charSequence4 = charSequence;
        List list5 = list2;
        String str5 = str4;
        String str6 = str3;
        return optionPickerDialogDisplayModel.copy(str, str2, str6, list, str5, charSequence4, list5, list4, i5, i4, charSequence3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMinSelection() {
        return this.minSelection;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CharSequence getDoneText() {
        return this.doneText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    public final List<String> component4() {
        return this.optionItemContentDescriptionValueList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDoneButtonContentDescriptionValue() {
        return this.doneButtonContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    public final List<CharSequence> component7() {
        return this.list;
    }

    public final List<Integer> component8() {
        return this.defaultSelectedIndexList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMaxSelection() {
        return this.maxSelection;
    }

    public final OptionPickerDialogDisplayModel copy(String id, String containerContentDescriptionValue, String titleContentDescriptionValue, List<String> optionItemContentDescriptionValueList, String doneButtonContentDescriptionValue, CharSequence title, List<? extends CharSequence> list, List<Integer> defaultSelectedIndexList, int maxSelection, int minSelection, CharSequence doneText) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(defaultSelectedIndexList, "defaultSelectedIndexList");
        Intrinsics.checkNotNullParameter(doneText, "doneText");
        return new OptionPickerDialogDisplayModel(id, containerContentDescriptionValue, titleContentDescriptionValue, optionItemContentDescriptionValueList, doneButtonContentDescriptionValue, title, list, defaultSelectedIndexList, maxSelection, minSelection, doneText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionPickerDialogDisplayModel)) {
            return false;
        }
        OptionPickerDialogDisplayModel optionPickerDialogDisplayModel = (OptionPickerDialogDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionPickerDialogDisplayModel.id) && Intrinsics.areEqual(this.containerContentDescriptionValue, optionPickerDialogDisplayModel.containerContentDescriptionValue) && Intrinsics.areEqual(this.titleContentDescriptionValue, optionPickerDialogDisplayModel.titleContentDescriptionValue) && Intrinsics.areEqual(this.optionItemContentDescriptionValueList, optionPickerDialogDisplayModel.optionItemContentDescriptionValueList) && Intrinsics.areEqual(this.doneButtonContentDescriptionValue, optionPickerDialogDisplayModel.doneButtonContentDescriptionValue) && Intrinsics.areEqual(this.title, optionPickerDialogDisplayModel.title) && Intrinsics.areEqual(this.list, optionPickerDialogDisplayModel.list) && Intrinsics.areEqual(this.defaultSelectedIndexList, optionPickerDialogDisplayModel.defaultSelectedIndexList) && this.maxSelection == optionPickerDialogDisplayModel.maxSelection && this.minSelection == optionPickerDialogDisplayModel.minSelection && Intrinsics.areEqual(this.doneText, optionPickerDialogDisplayModel.doneText);
    }

    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    public final List<Integer> getDefaultSelectedIndexList() {
        return this.defaultSelectedIndexList;
    }

    public final String getDoneButtonContentDescriptionValue() {
        return this.doneButtonContentDescriptionValue;
    }

    public final CharSequence getDoneText() {
        return this.doneText;
    }

    public final String getId() {
        return this.id;
    }

    public final List<CharSequence> getList() {
        return this.list;
    }

    public final int getMaxSelection() {
        return this.maxSelection;
    }

    public final int getMinSelection() {
        return this.minSelection;
    }

    public final List<String> getOptionItemContentDescriptionValueList() {
        return this.optionItemContentDescriptionValueList;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.containerContentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleContentDescriptionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.optionItemContentDescriptionValueList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.doneButtonContentDescriptionValue;
        return ((((((((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.list.hashCode()) * 31) + this.defaultSelectedIndexList.hashCode()) * 31) + Integer.hashCode(this.maxSelection)) * 31) + Integer.hashCode(this.minSelection)) * 31) + this.doneText.hashCode();
    }

    public String toString() {
        String str = this.id;
        String str2 = this.containerContentDescriptionValue;
        String str3 = this.titleContentDescriptionValue;
        List<String> list = this.optionItemContentDescriptionValueList;
        String str4 = this.doneButtonContentDescriptionValue;
        CharSequence charSequence = this.title;
        return "OptionPickerDialogDisplayModel(id=" + str + ", containerContentDescriptionValue=" + str2 + ", titleContentDescriptionValue=" + str3 + ", optionItemContentDescriptionValueList=" + list + ", doneButtonContentDescriptionValue=" + str4 + ", title=" + ((Object) charSequence) + ", list=" + this.list + ", defaultSelectedIndexList=" + this.defaultSelectedIndexList + ", maxSelection=" + this.maxSelection + ", minSelection=" + this.minSelection + ", doneText=" + ((Object) this.doneText) + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionPickerDialogDisplayModel(String str, String str2, String str3, List list, String str4, CharSequence charSequence, List list2, List list3, int i, int i2, CharSequence charSequence2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : str4, charSequence, list2, list3, i, i2, charSequence2);
    }
}
