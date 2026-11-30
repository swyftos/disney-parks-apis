package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u009f\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006:"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "", "title", "", "titleAccessibility", "setPin", "enterPinPlaceHolder", "confirmPinPlaceHolder", "alreadyPinSet", "pinCheckBoxMessage", "managePin", "yourPin", "disableMessage", "pinError", "pinNumberError", "pinNumberSequentialError", "confirmPinError", "pinMissMatch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getSetPin", "getEnterPinPlaceHolder", "getConfirmPinPlaceHolder", "getAlreadyPinSet", "getPinCheckBoxMessage", "getManagePin", "getYourPin", "getDisableMessage", "getPinError", "getPinNumberError", "getPinNumberSequentialError", "getConfirmPinError", "getPinMissMatch", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SetPinSection {
    public static final int $stable = 0;

    @NotNull
    private final String alreadyPinSet;

    @NotNull
    private final String confirmPinError;

    @NotNull
    private final String confirmPinPlaceHolder;

    @NotNull
    private final String disableMessage;

    @NotNull
    private final String enterPinPlaceHolder;

    @NotNull
    private final String managePin;

    @NotNull
    private final String pinCheckBoxMessage;

    @NotNull
    private final String pinError;

    @NotNull
    private final String pinMissMatch;

    @NotNull
    private final String pinNumberError;

    @NotNull
    private final String pinNumberSequentialError;

    @NotNull
    private final String setPin;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String yourPin;

    public SetPinSection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public static /* synthetic */ SetPinSection copy$default(SetPinSection setPinSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i, Object obj) {
        if (obj == null) {
            return setPinSection.copy((i & 1) != 0 ? setPinSection.getTitle() : str, (i & 2) != 0 ? setPinSection.getTitleAccessibility() : str2, (i & 4) != 0 ? setPinSection.getSetPin() : str3, (i & 8) != 0 ? setPinSection.getEnterPinPlaceHolder() : str4, (i & 16) != 0 ? setPinSection.getConfirmPinPlaceHolder() : str5, (i & 32) != 0 ? setPinSection.getAlreadyPinSet() : str6, (i & 64) != 0 ? setPinSection.getPinCheckBoxMessage() : str7, (i & 128) != 0 ? setPinSection.getManagePin() : str8, (i & 256) != 0 ? setPinSection.getYourPin() : str9, (i & 512) != 0 ? setPinSection.getDisableMessage() : str10, (i & 1024) != 0 ? setPinSection.getPinError() : str11, (i & 2048) != 0 ? setPinSection.getPinNumberError() : str12, (i & 4096) != 0 ? setPinSection.getPinNumberSequentialError() : str13, (i & 8192) != 0 ? setPinSection.getConfirmPinError() : str14, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? setPinSection.getPinMissMatch() : str15);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component10() {
        return getDisableMessage();
    }

    @NotNull
    public final String component11() {
        return getPinError();
    }

    @NotNull
    public final String component12() {
        return getPinNumberError();
    }

    @NotNull
    public final String component13() {
        return getPinNumberSequentialError();
    }

    @NotNull
    public final String component14() {
        return getConfirmPinError();
    }

    @NotNull
    public final String component15() {
        return getPinMissMatch();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getSetPin();
    }

    @NotNull
    public final String component4() {
        return getEnterPinPlaceHolder();
    }

    @NotNull
    public final String component5() {
        return getConfirmPinPlaceHolder();
    }

    @NotNull
    public final String component6() {
        return getAlreadyPinSet();
    }

    @NotNull
    public final String component7() {
        return getPinCheckBoxMessage();
    }

    @NotNull
    public final String component8() {
        return getManagePin();
    }

    @NotNull
    public final String component9() {
        return getYourPin();
    }

    @NotNull
    public final SetPinSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String setPin, @NotNull String enterPinPlaceHolder, @NotNull String confirmPinPlaceHolder, @NotNull String alreadyPinSet, @NotNull String pinCheckBoxMessage, @NotNull String managePin, @NotNull String yourPin, @NotNull String disableMessage, @NotNull String pinError, @NotNull String pinNumberError, @NotNull String pinNumberSequentialError, @NotNull String confirmPinError, @NotNull String pinMissMatch) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(setPin, "setPin");
        Intrinsics.checkNotNullParameter(enterPinPlaceHolder, "enterPinPlaceHolder");
        Intrinsics.checkNotNullParameter(confirmPinPlaceHolder, "confirmPinPlaceHolder");
        Intrinsics.checkNotNullParameter(alreadyPinSet, "alreadyPinSet");
        Intrinsics.checkNotNullParameter(pinCheckBoxMessage, "pinCheckBoxMessage");
        Intrinsics.checkNotNullParameter(managePin, "managePin");
        Intrinsics.checkNotNullParameter(yourPin, "yourPin");
        Intrinsics.checkNotNullParameter(disableMessage, "disableMessage");
        Intrinsics.checkNotNullParameter(pinError, "pinError");
        Intrinsics.checkNotNullParameter(pinNumberError, "pinNumberError");
        Intrinsics.checkNotNullParameter(pinNumberSequentialError, "pinNumberSequentialError");
        Intrinsics.checkNotNullParameter(confirmPinError, "confirmPinError");
        Intrinsics.checkNotNullParameter(pinMissMatch, "pinMissMatch");
        return new SetPinSection(title, titleAccessibility, setPin, enterPinPlaceHolder, confirmPinPlaceHolder, alreadyPinSet, pinCheckBoxMessage, managePin, yourPin, disableMessage, pinError, pinNumberError, pinNumberSequentialError, confirmPinError, pinMissMatch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetPinSection)) {
            return false;
        }
        SetPinSection setPinSection = (SetPinSection) other;
        return Intrinsics.areEqual(getTitle(), setPinSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), setPinSection.getTitleAccessibility()) && Intrinsics.areEqual(getSetPin(), setPinSection.getSetPin()) && Intrinsics.areEqual(getEnterPinPlaceHolder(), setPinSection.getEnterPinPlaceHolder()) && Intrinsics.areEqual(getConfirmPinPlaceHolder(), setPinSection.getConfirmPinPlaceHolder()) && Intrinsics.areEqual(getAlreadyPinSet(), setPinSection.getAlreadyPinSet()) && Intrinsics.areEqual(getPinCheckBoxMessage(), setPinSection.getPinCheckBoxMessage()) && Intrinsics.areEqual(getManagePin(), setPinSection.getManagePin()) && Intrinsics.areEqual(getYourPin(), setPinSection.getYourPin()) && Intrinsics.areEqual(getDisableMessage(), setPinSection.getDisableMessage()) && Intrinsics.areEqual(getPinError(), setPinSection.getPinError()) && Intrinsics.areEqual(getPinNumberError(), setPinSection.getPinNumberError()) && Intrinsics.areEqual(getPinNumberSequentialError(), setPinSection.getPinNumberSequentialError()) && Intrinsics.areEqual(getConfirmPinError(), setPinSection.getConfirmPinError()) && Intrinsics.areEqual(getPinMissMatch(), setPinSection.getPinMissMatch());
    }

    @NotNull
    public String getAlreadyPinSet() {
        return this.alreadyPinSet;
    }

    @NotNull
    public String getConfirmPinError() {
        return this.confirmPinError;
    }

    @NotNull
    public String getConfirmPinPlaceHolder() {
        return this.confirmPinPlaceHolder;
    }

    @NotNull
    public String getDisableMessage() {
        return this.disableMessage;
    }

    @NotNull
    public String getEnterPinPlaceHolder() {
        return this.enterPinPlaceHolder;
    }

    @NotNull
    public String getManagePin() {
        return this.managePin;
    }

    @NotNull
    public String getPinCheckBoxMessage() {
        return this.pinCheckBoxMessage;
    }

    @NotNull
    public String getPinError() {
        return this.pinError;
    }

    @NotNull
    public String getPinMissMatch() {
        return this.pinMissMatch;
    }

    @NotNull
    public String getPinNumberError() {
        return this.pinNumberError;
    }

    @NotNull
    public String getPinNumberSequentialError() {
        return this.pinNumberSequentialError;
    }

    @NotNull
    public String getSetPin() {
        return this.setPin;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getYourPin() {
        return this.yourPin;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getSetPin().hashCode()) * 31) + getEnterPinPlaceHolder().hashCode()) * 31) + getConfirmPinPlaceHolder().hashCode()) * 31) + getAlreadyPinSet().hashCode()) * 31) + getPinCheckBoxMessage().hashCode()) * 31) + getManagePin().hashCode()) * 31) + getYourPin().hashCode()) * 31) + getDisableMessage().hashCode()) * 31) + getPinError().hashCode()) * 31) + getPinNumberError().hashCode()) * 31) + getPinNumberSequentialError().hashCode()) * 31) + getConfirmPinError().hashCode()) * 31) + getPinMissMatch().hashCode();
    }

    @NotNull
    public String toString() {
        return "SetPinSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", setPin=" + getSetPin() + ", enterPinPlaceHolder=" + getEnterPinPlaceHolder() + ", confirmPinPlaceHolder=" + getConfirmPinPlaceHolder() + ", alreadyPinSet=" + getAlreadyPinSet() + ", pinCheckBoxMessage=" + getPinCheckBoxMessage() + ", managePin=" + getManagePin() + ", yourPin=" + getYourPin() + ", disableMessage=" + getDisableMessage() + ", pinError=" + getPinError() + ", pinNumberError=" + getPinNumberError() + ", pinNumberSequentialError=" + getPinNumberSequentialError() + ", confirmPinError=" + getConfirmPinError() + ", pinMissMatch=" + getPinMissMatch() + ")";
    }

    public SetPinSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, "setPin");
        Intrinsics.checkNotNullParameter(str4, "enterPinPlaceHolder");
        Intrinsics.checkNotNullParameter(str5, "confirmPinPlaceHolder");
        Intrinsics.checkNotNullParameter(str6, "alreadyPinSet");
        Intrinsics.checkNotNullParameter(str7, "pinCheckBoxMessage");
        Intrinsics.checkNotNullParameter(str8, "managePin");
        Intrinsics.checkNotNullParameter(str9, "yourPin");
        Intrinsics.checkNotNullParameter(str10, "disableMessage");
        Intrinsics.checkNotNullParameter(str11, "pinError");
        Intrinsics.checkNotNullParameter(str12, "pinNumberError");
        Intrinsics.checkNotNullParameter(str13, "pinNumberSequentialError");
        Intrinsics.checkNotNullParameter(str14, "confirmPinError");
        Intrinsics.checkNotNullParameter(str15, "pinMissMatch");
        this.title = str;
        this.titleAccessibility = str2;
        this.setPin = str3;
        this.enterPinPlaceHolder = str4;
        this.confirmPinPlaceHolder = str5;
        this.alreadyPinSet = str6;
        this.pinCheckBoxMessage = str7;
        this.managePin = str8;
        this.yourPin = str9;
        this.disableMessage = str10;
        this.pinError = str11;
        this.pinNumberError = str12;
        this.pinNumberSequentialError = str13;
        this.confirmPinError = str14;
        this.pinMissMatch = str15;
    }

    public /* synthetic */ SetPinSection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? "" : str15);
    }
}
