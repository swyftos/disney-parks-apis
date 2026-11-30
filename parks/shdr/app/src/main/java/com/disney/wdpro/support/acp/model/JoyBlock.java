package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/acp/model/JoyBlock;", "Ljava/io/Serializable;", "preArrivalText", "", "preArrivalStaticJoyImage", "preArrivalDynamicImage", "onDayText", "onDayStaticJoyImage", "onDayDynamicJoyImage", "showTimeReminderText", "showTimeReminderBtnText", "showTimeReminderStaticImage", "showTimeReminderDynamicImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPreArrivalText", "()Ljava/lang/String;", "getPreArrivalStaticJoyImage", "getPreArrivalDynamicImage", "getOnDayText", "getOnDayStaticJoyImage", "getOnDayDynamicJoyImage", "getShowTimeReminderText", "getShowTimeReminderBtnText", "getShowTimeReminderStaticImage", "getShowTimeReminderDynamicImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JoyBlock implements Serializable {
    private final String onDayDynamicJoyImage;
    private final String onDayStaticJoyImage;
    private final String onDayText;
    private final String preArrivalDynamicImage;
    private final String preArrivalStaticJoyImage;
    private final String preArrivalText;
    private final String showTimeReminderBtnText;
    private final String showTimeReminderDynamicImage;
    private final String showTimeReminderStaticImage;
    private final String showTimeReminderText;

    public JoyBlock(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.preArrivalText = str;
        this.preArrivalStaticJoyImage = str2;
        this.preArrivalDynamicImage = str3;
        this.onDayText = str4;
        this.onDayStaticJoyImage = str5;
        this.onDayDynamicJoyImage = str6;
        this.showTimeReminderText = str7;
        this.showTimeReminderBtnText = str8;
        this.showTimeReminderStaticImage = str9;
        this.showTimeReminderDynamicImage = str10;
    }

    public /* synthetic */ JoyBlock(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, str7, str8, str9, str10);
    }

    public static /* synthetic */ JoyBlock copy$default(JoyBlock joyBlock, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joyBlock.preArrivalText;
        }
        if ((i & 2) != 0) {
            str2 = joyBlock.preArrivalStaticJoyImage;
        }
        if ((i & 4) != 0) {
            str3 = joyBlock.preArrivalDynamicImage;
        }
        if ((i & 8) != 0) {
            str4 = joyBlock.onDayText;
        }
        if ((i & 16) != 0) {
            str5 = joyBlock.onDayStaticJoyImage;
        }
        if ((i & 32) != 0) {
            str6 = joyBlock.onDayDynamicJoyImage;
        }
        if ((i & 64) != 0) {
            str7 = joyBlock.showTimeReminderText;
        }
        if ((i & 128) != 0) {
            str8 = joyBlock.showTimeReminderBtnText;
        }
        if ((i & 256) != 0) {
            str9 = joyBlock.showTimeReminderStaticImage;
        }
        if ((i & 512) != 0) {
            str10 = joyBlock.showTimeReminderDynamicImage;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return joyBlock.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreArrivalText() {
        return this.preArrivalText;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getShowTimeReminderDynamicImage() {
        return this.showTimeReminderDynamicImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreArrivalStaticJoyImage() {
        return this.preArrivalStaticJoyImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreArrivalDynamicImage() {
        return this.preArrivalDynamicImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOnDayText() {
        return this.onDayText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOnDayStaticJoyImage() {
        return this.onDayStaticJoyImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnDayDynamicJoyImage() {
        return this.onDayDynamicJoyImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShowTimeReminderText() {
        return this.showTimeReminderText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShowTimeReminderBtnText() {
        return this.showTimeReminderBtnText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShowTimeReminderStaticImage() {
        return this.showTimeReminderStaticImage;
    }

    public final JoyBlock copy(String preArrivalText, String preArrivalStaticJoyImage, String preArrivalDynamicImage, String onDayText, String onDayStaticJoyImage, String onDayDynamicJoyImage, String showTimeReminderText, String showTimeReminderBtnText, String showTimeReminderStaticImage, String showTimeReminderDynamicImage) {
        return new JoyBlock(preArrivalText, preArrivalStaticJoyImage, preArrivalDynamicImage, onDayText, onDayStaticJoyImage, onDayDynamicJoyImage, showTimeReminderText, showTimeReminderBtnText, showTimeReminderStaticImage, showTimeReminderDynamicImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoyBlock)) {
            return false;
        }
        JoyBlock joyBlock = (JoyBlock) other;
        return Intrinsics.areEqual(this.preArrivalText, joyBlock.preArrivalText) && Intrinsics.areEqual(this.preArrivalStaticJoyImage, joyBlock.preArrivalStaticJoyImage) && Intrinsics.areEqual(this.preArrivalDynamicImage, joyBlock.preArrivalDynamicImage) && Intrinsics.areEqual(this.onDayText, joyBlock.onDayText) && Intrinsics.areEqual(this.onDayStaticJoyImage, joyBlock.onDayStaticJoyImage) && Intrinsics.areEqual(this.onDayDynamicJoyImage, joyBlock.onDayDynamicJoyImage) && Intrinsics.areEqual(this.showTimeReminderText, joyBlock.showTimeReminderText) && Intrinsics.areEqual(this.showTimeReminderBtnText, joyBlock.showTimeReminderBtnText) && Intrinsics.areEqual(this.showTimeReminderStaticImage, joyBlock.showTimeReminderStaticImage) && Intrinsics.areEqual(this.showTimeReminderDynamicImage, joyBlock.showTimeReminderDynamicImage);
    }

    public final String getOnDayDynamicJoyImage() {
        return this.onDayDynamicJoyImage;
    }

    public final String getOnDayStaticJoyImage() {
        return this.onDayStaticJoyImage;
    }

    public final String getOnDayText() {
        return this.onDayText;
    }

    public final String getPreArrivalDynamicImage() {
        return this.preArrivalDynamicImage;
    }

    public final String getPreArrivalStaticJoyImage() {
        return this.preArrivalStaticJoyImage;
    }

    public final String getPreArrivalText() {
        return this.preArrivalText;
    }

    public final String getShowTimeReminderBtnText() {
        return this.showTimeReminderBtnText;
    }

    public final String getShowTimeReminderDynamicImage() {
        return this.showTimeReminderDynamicImage;
    }

    public final String getShowTimeReminderStaticImage() {
        return this.showTimeReminderStaticImage;
    }

    public final String getShowTimeReminderText() {
        return this.showTimeReminderText;
    }

    public int hashCode() {
        String str = this.preArrivalText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.preArrivalStaticJoyImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preArrivalDynamicImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.onDayText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.onDayStaticJoyImage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.onDayDynamicJoyImage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.showTimeReminderText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.showTimeReminderBtnText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.showTimeReminderStaticImage;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.showTimeReminderDynamicImage;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "JoyBlock(preArrivalText=" + this.preArrivalText + ", preArrivalStaticJoyImage=" + this.preArrivalStaticJoyImage + ", preArrivalDynamicImage=" + this.preArrivalDynamicImage + ", onDayText=" + this.onDayText + ", onDayStaticJoyImage=" + this.onDayStaticJoyImage + ", onDayDynamicJoyImage=" + this.onDayDynamicJoyImage + ", showTimeReminderText=" + this.showTimeReminderText + ", showTimeReminderBtnText=" + this.showTimeReminderBtnText + ", showTimeReminderStaticImage=" + this.showTimeReminderStaticImage + ", showTimeReminderDynamicImage=" + this.showTimeReminderDynamicImage + ")";
    }
}
