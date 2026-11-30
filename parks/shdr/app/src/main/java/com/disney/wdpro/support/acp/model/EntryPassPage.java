package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/acp/model/EntryPassPage;", "Ljava/io/Serializable;", "myEntryPass", "", "noTicketBindTicketUrl", "noTicketBindTicketButton", "noTicketMyPartyButton", "noTicketMyPartyUrl", "hasTicketBindTicketButton", "hasTicketBindTicketUrl", "hasTicketMyPartyButton", "hasTicketMyPartyUrl", "userHasNoEntryPass", "emptyEntryPassDefaultImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMyEntryPass", "()Ljava/lang/String;", "getNoTicketBindTicketUrl", "getNoTicketBindTicketButton", "getNoTicketMyPartyButton", "getNoTicketMyPartyUrl", "getHasTicketBindTicketButton", "getHasTicketBindTicketUrl", "getHasTicketMyPartyButton", "getHasTicketMyPartyUrl", "getUserHasNoEntryPass", "getEmptyEntryPassDefaultImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EntryPassPage implements Serializable {
    private final String emptyEntryPassDefaultImage;
    private final String hasTicketBindTicketButton;
    private final String hasTicketBindTicketUrl;
    private final String hasTicketMyPartyButton;
    private final String hasTicketMyPartyUrl;
    private final String myEntryPass;
    private final String noTicketBindTicketButton;
    private final String noTicketBindTicketUrl;
    private final String noTicketMyPartyButton;
    private final String noTicketMyPartyUrl;
    private final String userHasNoEntryPass;

    public EntryPassPage() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public EntryPassPage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.myEntryPass = str;
        this.noTicketBindTicketUrl = str2;
        this.noTicketBindTicketButton = str3;
        this.noTicketMyPartyButton = str4;
        this.noTicketMyPartyUrl = str5;
        this.hasTicketBindTicketButton = str6;
        this.hasTicketBindTicketUrl = str7;
        this.hasTicketMyPartyButton = str8;
        this.hasTicketMyPartyUrl = str9;
        this.userHasNoEntryPass = str10;
        this.emptyEntryPassDefaultImage = str11;
    }

    public /* synthetic */ EntryPassPage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11);
    }

    public static /* synthetic */ EntryPassPage copy$default(EntryPassPage entryPassPage, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entryPassPage.myEntryPass;
        }
        if ((i & 2) != 0) {
            str2 = entryPassPage.noTicketBindTicketUrl;
        }
        if ((i & 4) != 0) {
            str3 = entryPassPage.noTicketBindTicketButton;
        }
        if ((i & 8) != 0) {
            str4 = entryPassPage.noTicketMyPartyButton;
        }
        if ((i & 16) != 0) {
            str5 = entryPassPage.noTicketMyPartyUrl;
        }
        if ((i & 32) != 0) {
            str6 = entryPassPage.hasTicketBindTicketButton;
        }
        if ((i & 64) != 0) {
            str7 = entryPassPage.hasTicketBindTicketUrl;
        }
        if ((i & 128) != 0) {
            str8 = entryPassPage.hasTicketMyPartyButton;
        }
        if ((i & 256) != 0) {
            str9 = entryPassPage.hasTicketMyPartyUrl;
        }
        if ((i & 512) != 0) {
            str10 = entryPassPage.userHasNoEntryPass;
        }
        if ((i & 1024) != 0) {
            str11 = entryPassPage.emptyEntryPassDefaultImage;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return entryPassPage.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMyEntryPass() {
        return this.myEntryPass;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUserHasNoEntryPass() {
        return this.userHasNoEntryPass;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEmptyEntryPassDefaultImage() {
        return this.emptyEntryPassDefaultImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNoTicketBindTicketUrl() {
        return this.noTicketBindTicketUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNoTicketBindTicketButton() {
        return this.noTicketBindTicketButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNoTicketMyPartyButton() {
        return this.noTicketMyPartyButton;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNoTicketMyPartyUrl() {
        return this.noTicketMyPartyUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHasTicketBindTicketButton() {
        return this.hasTicketBindTicketButton;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHasTicketBindTicketUrl() {
        return this.hasTicketBindTicketUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHasTicketMyPartyButton() {
        return this.hasTicketMyPartyButton;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHasTicketMyPartyUrl() {
        return this.hasTicketMyPartyUrl;
    }

    public final EntryPassPage copy(String myEntryPass, String noTicketBindTicketUrl, String noTicketBindTicketButton, String noTicketMyPartyButton, String noTicketMyPartyUrl, String hasTicketBindTicketButton, String hasTicketBindTicketUrl, String hasTicketMyPartyButton, String hasTicketMyPartyUrl, String userHasNoEntryPass, String emptyEntryPassDefaultImage) {
        return new EntryPassPage(myEntryPass, noTicketBindTicketUrl, noTicketBindTicketButton, noTicketMyPartyButton, noTicketMyPartyUrl, hasTicketBindTicketButton, hasTicketBindTicketUrl, hasTicketMyPartyButton, hasTicketMyPartyUrl, userHasNoEntryPass, emptyEntryPassDefaultImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryPassPage)) {
            return false;
        }
        EntryPassPage entryPassPage = (EntryPassPage) other;
        return Intrinsics.areEqual(this.myEntryPass, entryPassPage.myEntryPass) && Intrinsics.areEqual(this.noTicketBindTicketUrl, entryPassPage.noTicketBindTicketUrl) && Intrinsics.areEqual(this.noTicketBindTicketButton, entryPassPage.noTicketBindTicketButton) && Intrinsics.areEqual(this.noTicketMyPartyButton, entryPassPage.noTicketMyPartyButton) && Intrinsics.areEqual(this.noTicketMyPartyUrl, entryPassPage.noTicketMyPartyUrl) && Intrinsics.areEqual(this.hasTicketBindTicketButton, entryPassPage.hasTicketBindTicketButton) && Intrinsics.areEqual(this.hasTicketBindTicketUrl, entryPassPage.hasTicketBindTicketUrl) && Intrinsics.areEqual(this.hasTicketMyPartyButton, entryPassPage.hasTicketMyPartyButton) && Intrinsics.areEqual(this.hasTicketMyPartyUrl, entryPassPage.hasTicketMyPartyUrl) && Intrinsics.areEqual(this.userHasNoEntryPass, entryPassPage.userHasNoEntryPass) && Intrinsics.areEqual(this.emptyEntryPassDefaultImage, entryPassPage.emptyEntryPassDefaultImage);
    }

    public final String getEmptyEntryPassDefaultImage() {
        return this.emptyEntryPassDefaultImage;
    }

    public final String getHasTicketBindTicketButton() {
        return this.hasTicketBindTicketButton;
    }

    public final String getHasTicketBindTicketUrl() {
        return this.hasTicketBindTicketUrl;
    }

    public final String getHasTicketMyPartyButton() {
        return this.hasTicketMyPartyButton;
    }

    public final String getHasTicketMyPartyUrl() {
        return this.hasTicketMyPartyUrl;
    }

    public final String getMyEntryPass() {
        return this.myEntryPass;
    }

    public final String getNoTicketBindTicketButton() {
        return this.noTicketBindTicketButton;
    }

    public final String getNoTicketBindTicketUrl() {
        return this.noTicketBindTicketUrl;
    }

    public final String getNoTicketMyPartyButton() {
        return this.noTicketMyPartyButton;
    }

    public final String getNoTicketMyPartyUrl() {
        return this.noTicketMyPartyUrl;
    }

    public final String getUserHasNoEntryPass() {
        return this.userHasNoEntryPass;
    }

    public int hashCode() {
        String str = this.myEntryPass;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.noTicketBindTicketUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.noTicketBindTicketButton;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noTicketMyPartyButton;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.noTicketMyPartyUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hasTicketBindTicketButton;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.hasTicketBindTicketUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hasTicketMyPartyButton;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.hasTicketMyPartyUrl;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.userHasNoEntryPass;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.emptyEntryPassDefaultImage;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "EntryPassPage(myEntryPass=" + this.myEntryPass + ", noTicketBindTicketUrl=" + this.noTicketBindTicketUrl + ", noTicketBindTicketButton=" + this.noTicketBindTicketButton + ", noTicketMyPartyButton=" + this.noTicketMyPartyButton + ", noTicketMyPartyUrl=" + this.noTicketMyPartyUrl + ", hasTicketBindTicketButton=" + this.hasTicketBindTicketButton + ", hasTicketBindTicketUrl=" + this.hasTicketBindTicketUrl + ", hasTicketMyPartyButton=" + this.hasTicketMyPartyButton + ", hasTicketMyPartyUrl=" + this.hasTicketMyPartyUrl + ", userHasNoEntryPass=" + this.userHasNoEntryPass + ", emptyEntryPassDefaultImage=" + this.emptyEntryPassDefaultImage + ")";
    }
}
