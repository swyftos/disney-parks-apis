package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010/\u001a\u000200H\u0016J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jù\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010F\u001a\u0002002\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0016\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001a¨\u0006K"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "", "autoLocateEntryTitle", "", "autoLocaterowListSubtitle", "manualLocaterowListSubtitle", "manualEntryTitle", "parkListTitle", "parkTileTitle", "parkTitleButtonText", "sectionListTitle", "sectionTileTitle", "sectionTitleButtonText", "levelListTitle", "rowListTitle", "rowListSubtitle", "rowListAccessibility", "confirmAndSaveButtonText", "tooFarTitle", "tooFarDescription", "manualButtonText", "exitButtonText", "pleaseSelectText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAutoLocateEntryTitle", "()Ljava/lang/String;", "getAutoLocaterowListSubtitle", "getManualLocaterowListSubtitle", "getManualEntryTitle", "getParkListTitle", "getParkTileTitle", "getParkTitleButtonText", "getSectionListTitle", "getSectionTileTitle", "getSectionTitleButtonText", "getLevelListTitle", "getRowListTitle", "getRowListSubtitle", "getRowListAccessibility", "getConfirmAndSaveButtonText", "getTooFarTitle", "getTooFarDescription", "getManualButtonText", "getExitButtonText", "getPleaseSelectText", "getPickerSubtitle", "isManual", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class ParkListCopiesModel {

    @Nullable
    private final String autoLocateEntryTitle;

    @Nullable
    private final String autoLocaterowListSubtitle;

    @Nullable
    private final String confirmAndSaveButtonText;

    @Nullable
    private final String exitButtonText;

    @Nullable
    private final String levelListTitle;

    @Nullable
    private final String manualButtonText;

    @Nullable
    private final String manualEntryTitle;

    @Nullable
    private final String manualLocaterowListSubtitle;

    @Nullable
    private final String parkListTitle;

    @Nullable
    private final String parkTileTitle;

    @Nullable
    private final String parkTitleButtonText;

    @Nullable
    private final String pleaseSelectText;

    @Nullable
    private final String rowListAccessibility;

    @Nullable
    private final String rowListSubtitle;

    @Nullable
    private final String rowListTitle;

    @Nullable
    private final String sectionListTitle;

    @Nullable
    private final String sectionTileTitle;

    @Nullable
    private final String sectionTitleButtonText;

    @Nullable
    private final String tooFarDescription;

    @Nullable
    private final String tooFarTitle;

    public ParkListCopiesModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ ParkListCopiesModel copy$default(ParkListCopiesModel parkListCopiesModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, Object obj) {
        if (obj == null) {
            return parkListCopiesModel.copy((i & 1) != 0 ? parkListCopiesModel.getAutoLocateEntryTitle() : str, (i & 2) != 0 ? parkListCopiesModel.getAutoLocaterowListSubtitle() : str2, (i & 4) != 0 ? parkListCopiesModel.getManualLocaterowListSubtitle() : str3, (i & 8) != 0 ? parkListCopiesModel.getManualEntryTitle() : str4, (i & 16) != 0 ? parkListCopiesModel.getParkListTitle() : str5, (i & 32) != 0 ? parkListCopiesModel.getParkTileTitle() : str6, (i & 64) != 0 ? parkListCopiesModel.getParkTitleButtonText() : str7, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? parkListCopiesModel.getSectionListTitle() : str8, (i & 256) != 0 ? parkListCopiesModel.getSectionTileTitle() : str9, (i & 512) != 0 ? parkListCopiesModel.getSectionTitleButtonText() : str10, (i & 1024) != 0 ? parkListCopiesModel.getLevelListTitle() : str11, (i & 2048) != 0 ? parkListCopiesModel.getRowListTitle() : str12, (i & 4096) != 0 ? parkListCopiesModel.getRowListSubtitle() : str13, (i & 8192) != 0 ? parkListCopiesModel.getRowListAccessibility() : str14, (i & 16384) != 0 ? parkListCopiesModel.getConfirmAndSaveButtonText() : str15, (i & 32768) != 0 ? parkListCopiesModel.getTooFarTitle() : str16, (i & 65536) != 0 ? parkListCopiesModel.getTooFarDescription() : str17, (i & 131072) != 0 ? parkListCopiesModel.getManualButtonText() : str18, (i & 262144) != 0 ? parkListCopiesModel.getExitButtonText() : str19, (i & 524288) != 0 ? parkListCopiesModel.getPleaseSelectText() : str20);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @Nullable
    public final String component1() {
        return getAutoLocateEntryTitle();
    }

    @Nullable
    public final String component10() {
        return getSectionTitleButtonText();
    }

    @Nullable
    public final String component11() {
        return getLevelListTitle();
    }

    @Nullable
    public final String component12() {
        return getRowListTitle();
    }

    @Nullable
    public final String component13() {
        return getRowListSubtitle();
    }

    @Nullable
    public final String component14() {
        return getRowListAccessibility();
    }

    @Nullable
    public final String component15() {
        return getConfirmAndSaveButtonText();
    }

    @Nullable
    public final String component16() {
        return getTooFarTitle();
    }

    @Nullable
    public final String component17() {
        return getTooFarDescription();
    }

    @Nullable
    public final String component18() {
        return getManualButtonText();
    }

    @Nullable
    public final String component19() {
        return getExitButtonText();
    }

    @Nullable
    public final String component2() {
        return getAutoLocaterowListSubtitle();
    }

    @Nullable
    public final String component20() {
        return getPleaseSelectText();
    }

    @Nullable
    public final String component3() {
        return getManualLocaterowListSubtitle();
    }

    @Nullable
    public final String component4() {
        return getManualEntryTitle();
    }

    @Nullable
    public final String component5() {
        return getParkListTitle();
    }

    @Nullable
    public final String component6() {
        return getParkTileTitle();
    }

    @Nullable
    public final String component7() {
        return getParkTitleButtonText();
    }

    @Nullable
    public final String component8() {
        return getSectionListTitle();
    }

    @Nullable
    public final String component9() {
        return getSectionTileTitle();
    }

    @NotNull
    public final ParkListCopiesModel copy(@Nullable String autoLocateEntryTitle, @Nullable String autoLocaterowListSubtitle, @Nullable String manualLocaterowListSubtitle, @Nullable String manualEntryTitle, @Nullable String parkListTitle, @Nullable String parkTileTitle, @Nullable String parkTitleButtonText, @Nullable String sectionListTitle, @Nullable String sectionTileTitle, @Nullable String sectionTitleButtonText, @Nullable String levelListTitle, @Nullable String rowListTitle, @Nullable String rowListSubtitle, @Nullable String rowListAccessibility, @Nullable String confirmAndSaveButtonText, @Nullable String tooFarTitle, @Nullable String tooFarDescription, @Nullable String manualButtonText, @Nullable String exitButtonText, @Nullable String pleaseSelectText) {
        return new ParkListCopiesModel(autoLocateEntryTitle, autoLocaterowListSubtitle, manualLocaterowListSubtitle, manualEntryTitle, parkListTitle, parkTileTitle, parkTitleButtonText, sectionListTitle, sectionTileTitle, sectionTitleButtonText, levelListTitle, rowListTitle, rowListSubtitle, rowListAccessibility, confirmAndSaveButtonText, tooFarTitle, tooFarDescription, manualButtonText, exitButtonText, pleaseSelectText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkListCopiesModel)) {
            return false;
        }
        ParkListCopiesModel parkListCopiesModel = (ParkListCopiesModel) other;
        return Intrinsics.areEqual(getAutoLocateEntryTitle(), parkListCopiesModel.getAutoLocateEntryTitle()) && Intrinsics.areEqual(getAutoLocaterowListSubtitle(), parkListCopiesModel.getAutoLocaterowListSubtitle()) && Intrinsics.areEqual(getManualLocaterowListSubtitle(), parkListCopiesModel.getManualLocaterowListSubtitle()) && Intrinsics.areEqual(getManualEntryTitle(), parkListCopiesModel.getManualEntryTitle()) && Intrinsics.areEqual(getParkListTitle(), parkListCopiesModel.getParkListTitle()) && Intrinsics.areEqual(getParkTileTitle(), parkListCopiesModel.getParkTileTitle()) && Intrinsics.areEqual(getParkTitleButtonText(), parkListCopiesModel.getParkTitleButtonText()) && Intrinsics.areEqual(getSectionListTitle(), parkListCopiesModel.getSectionListTitle()) && Intrinsics.areEqual(getSectionTileTitle(), parkListCopiesModel.getSectionTileTitle()) && Intrinsics.areEqual(getSectionTitleButtonText(), parkListCopiesModel.getSectionTitleButtonText()) && Intrinsics.areEqual(getLevelListTitle(), parkListCopiesModel.getLevelListTitle()) && Intrinsics.areEqual(getRowListTitle(), parkListCopiesModel.getRowListTitle()) && Intrinsics.areEqual(getRowListSubtitle(), parkListCopiesModel.getRowListSubtitle()) && Intrinsics.areEqual(getRowListAccessibility(), parkListCopiesModel.getRowListAccessibility()) && Intrinsics.areEqual(getConfirmAndSaveButtonText(), parkListCopiesModel.getConfirmAndSaveButtonText()) && Intrinsics.areEqual(getTooFarTitle(), parkListCopiesModel.getTooFarTitle()) && Intrinsics.areEqual(getTooFarDescription(), parkListCopiesModel.getTooFarDescription()) && Intrinsics.areEqual(getManualButtonText(), parkListCopiesModel.getManualButtonText()) && Intrinsics.areEqual(getExitButtonText(), parkListCopiesModel.getExitButtonText()) && Intrinsics.areEqual(getPleaseSelectText(), parkListCopiesModel.getPleaseSelectText());
    }

    @Nullable
    public String getAutoLocateEntryTitle() {
        return this.autoLocateEntryTitle;
    }

    @Nullable
    public String getAutoLocaterowListSubtitle() {
        return this.autoLocaterowListSubtitle;
    }

    @Nullable
    public String getConfirmAndSaveButtonText() {
        return this.confirmAndSaveButtonText;
    }

    @Nullable
    public String getExitButtonText() {
        return this.exitButtonText;
    }

    @Nullable
    public String getLevelListTitle() {
        return this.levelListTitle;
    }

    @Nullable
    public String getManualButtonText() {
        return this.manualButtonText;
    }

    @Nullable
    public String getManualEntryTitle() {
        return this.manualEntryTitle;
    }

    @Nullable
    public String getManualLocaterowListSubtitle() {
        return this.manualLocaterowListSubtitle;
    }

    @Nullable
    public String getParkListTitle() {
        return this.parkListTitle;
    }

    @Nullable
    public String getParkTileTitle() {
        return this.parkTileTitle;
    }

    @Nullable
    public String getParkTitleButtonText() {
        return this.parkTitleButtonText;
    }

    @Nullable
    public String getPickerSubtitle(boolean isManual) {
        return isManual ? getManualLocaterowListSubtitle() : getAutoLocaterowListSubtitle();
    }

    @Nullable
    public String getPleaseSelectText() {
        return this.pleaseSelectText;
    }

    @Nullable
    public String getRowListAccessibility() {
        return this.rowListAccessibility;
    }

    @Nullable
    public String getRowListSubtitle() {
        return this.rowListSubtitle;
    }

    @Nullable
    public String getRowListTitle() {
        return this.rowListTitle;
    }

    @Nullable
    public String getSectionListTitle() {
        return this.sectionListTitle;
    }

    @Nullable
    public String getSectionTileTitle() {
        return this.sectionTileTitle;
    }

    @Nullable
    public String getSectionTitleButtonText() {
        return this.sectionTitleButtonText;
    }

    @Nullable
    public String getTooFarDescription() {
        return this.tooFarDescription;
    }

    @Nullable
    public String getTooFarTitle() {
        return this.tooFarTitle;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((getAutoLocateEntryTitle() == null ? 0 : getAutoLocateEntryTitle().hashCode()) * 31) + (getAutoLocaterowListSubtitle() == null ? 0 : getAutoLocaterowListSubtitle().hashCode())) * 31) + (getManualLocaterowListSubtitle() == null ? 0 : getManualLocaterowListSubtitle().hashCode())) * 31) + (getManualEntryTitle() == null ? 0 : getManualEntryTitle().hashCode())) * 31) + (getParkListTitle() == null ? 0 : getParkListTitle().hashCode())) * 31) + (getParkTileTitle() == null ? 0 : getParkTileTitle().hashCode())) * 31) + (getParkTitleButtonText() == null ? 0 : getParkTitleButtonText().hashCode())) * 31) + (getSectionListTitle() == null ? 0 : getSectionListTitle().hashCode())) * 31) + (getSectionTileTitle() == null ? 0 : getSectionTileTitle().hashCode())) * 31) + (getSectionTitleButtonText() == null ? 0 : getSectionTitleButtonText().hashCode())) * 31) + (getLevelListTitle() == null ? 0 : getLevelListTitle().hashCode())) * 31) + (getRowListTitle() == null ? 0 : getRowListTitle().hashCode())) * 31) + (getRowListSubtitle() == null ? 0 : getRowListSubtitle().hashCode())) * 31) + (getRowListAccessibility() == null ? 0 : getRowListAccessibility().hashCode())) * 31) + (getConfirmAndSaveButtonText() == null ? 0 : getConfirmAndSaveButtonText().hashCode())) * 31) + (getTooFarTitle() == null ? 0 : getTooFarTitle().hashCode())) * 31) + (getTooFarDescription() == null ? 0 : getTooFarDescription().hashCode())) * 31) + (getManualButtonText() == null ? 0 : getManualButtonText().hashCode())) * 31) + (getExitButtonText() == null ? 0 : getExitButtonText().hashCode())) * 31) + (getPleaseSelectText() != null ? getPleaseSelectText().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkListCopiesModel(autoLocateEntryTitle=" + getAutoLocateEntryTitle() + ", autoLocaterowListSubtitle=" + getAutoLocaterowListSubtitle() + ", manualLocaterowListSubtitle=" + getManualLocaterowListSubtitle() + ", manualEntryTitle=" + getManualEntryTitle() + ", parkListTitle=" + getParkListTitle() + ", parkTileTitle=" + getParkTileTitle() + ", parkTitleButtonText=" + getParkTitleButtonText() + ", sectionListTitle=" + getSectionListTitle() + ", sectionTileTitle=" + getSectionTileTitle() + ", sectionTitleButtonText=" + getSectionTitleButtonText() + ", levelListTitle=" + getLevelListTitle() + ", rowListTitle=" + getRowListTitle() + ", rowListSubtitle=" + getRowListSubtitle() + ", rowListAccessibility=" + getRowListAccessibility() + ", confirmAndSaveButtonText=" + getConfirmAndSaveButtonText() + ", tooFarTitle=" + getTooFarTitle() + ", tooFarDescription=" + getTooFarDescription() + ", manualButtonText=" + getManualButtonText() + ", exitButtonText=" + getExitButtonText() + ", pleaseSelectText=" + getPleaseSelectText() + ")";
    }

    public ParkListCopiesModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20) {
        this.autoLocateEntryTitle = str;
        this.autoLocaterowListSubtitle = str2;
        this.manualLocaterowListSubtitle = str3;
        this.manualEntryTitle = str4;
        this.parkListTitle = str5;
        this.parkTileTitle = str6;
        this.parkTitleButtonText = str7;
        this.sectionListTitle = str8;
        this.sectionTileTitle = str9;
        this.sectionTitleButtonText = str10;
        this.levelListTitle = str11;
        this.rowListTitle = str12;
        this.rowListSubtitle = str13;
        this.rowListAccessibility = str14;
        this.confirmAndSaveButtonText = str15;
        this.tooFarTitle = str16;
        this.tooFarDescription = str17;
        this.manualButtonText = str18;
        this.exitButtonText = str19;
        this.pleaseSelectText = str20;
    }

    public /* synthetic */ ParkListCopiesModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18, (i & 262144) != 0 ? null : str19, (i & 524288) != 0 ? null : str20);
    }
}
