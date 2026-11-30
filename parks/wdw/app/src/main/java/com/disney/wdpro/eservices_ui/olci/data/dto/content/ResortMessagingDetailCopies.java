package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;", "", "title", "", "informationalText", "emailLabel", "textMessageLabel", "bothLabel", "emailPlaceholder", "textPlaceholder", "primaryButtonText", "mobileInfoTextAvailability", "errors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingErrors;", "messagingDetailsTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingErrors;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInformationalText", "getEmailLabel", "getTextMessageLabel", "getBothLabel", "getEmailPlaceholder", "getTextPlaceholder", "getPrimaryButtonText", "getMobileInfoTextAvailability", "getErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingErrors;", "getMessagingDetailsTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortMessagingDetailCopies {
    public static final int $stable = 0;

    @Nullable
    private final String bothLabel;

    @Nullable
    private final String emailLabel;

    @Nullable
    private final String emailPlaceholder;

    @Nullable
    private final ResortMessagingErrors errors;

    @Nullable
    private final String informationalText;

    @Nullable
    private final String messagingDetailsTitle;

    @Nullable
    private final String mobileInfoTextAvailability;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String textMessageLabel;

    @Nullable
    private final String textPlaceholder;

    @Nullable
    private final String title;

    public ResortMessagingDetailCopies(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable ResortMessagingErrors resortMessagingErrors, @Nullable String str10) {
        this.title = str;
        this.informationalText = str2;
        this.emailLabel = str3;
        this.textMessageLabel = str4;
        this.bothLabel = str5;
        this.emailPlaceholder = str6;
        this.textPlaceholder = str7;
        this.primaryButtonText = str8;
        this.mobileInfoTextAvailability = str9;
        this.errors = resortMessagingErrors;
        this.messagingDetailsTitle = str10;
    }

    public static /* synthetic */ ResortMessagingDetailCopies copy$default(ResortMessagingDetailCopies resortMessagingDetailCopies, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ResortMessagingErrors resortMessagingErrors, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resortMessagingDetailCopies.title;
        }
        if ((i & 2) != 0) {
            str2 = resortMessagingDetailCopies.informationalText;
        }
        if ((i & 4) != 0) {
            str3 = resortMessagingDetailCopies.emailLabel;
        }
        if ((i & 8) != 0) {
            str4 = resortMessagingDetailCopies.textMessageLabel;
        }
        if ((i & 16) != 0) {
            str5 = resortMessagingDetailCopies.bothLabel;
        }
        if ((i & 32) != 0) {
            str6 = resortMessagingDetailCopies.emailPlaceholder;
        }
        if ((i & 64) != 0) {
            str7 = resortMessagingDetailCopies.textPlaceholder;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = resortMessagingDetailCopies.primaryButtonText;
        }
        if ((i & 256) != 0) {
            str9 = resortMessagingDetailCopies.mobileInfoTextAvailability;
        }
        if ((i & 512) != 0) {
            resortMessagingErrors = resortMessagingDetailCopies.errors;
        }
        if ((i & 1024) != 0) {
            str10 = resortMessagingDetailCopies.messagingDetailsTitle;
        }
        ResortMessagingErrors resortMessagingErrors2 = resortMessagingErrors;
        String str11 = str10;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return resortMessagingDetailCopies.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, resortMessagingErrors2, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ResortMessagingErrors getErrors() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMessagingDetailsTitle() {
        return this.messagingDetailsTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailLabel() {
        return this.emailLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextMessageLabel() {
        return this.textMessageLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBothLabel() {
        return this.bothLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmailPlaceholder() {
        return this.emailPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextPlaceholder() {
        return this.textPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMobileInfoTextAvailability() {
        return this.mobileInfoTextAvailability;
    }

    @NotNull
    public final ResortMessagingDetailCopies copy(@Nullable String title, @Nullable String informationalText, @Nullable String emailLabel, @Nullable String textMessageLabel, @Nullable String bothLabel, @Nullable String emailPlaceholder, @Nullable String textPlaceholder, @Nullable String primaryButtonText, @Nullable String mobileInfoTextAvailability, @Nullable ResortMessagingErrors errors, @Nullable String messagingDetailsTitle) {
        return new ResortMessagingDetailCopies(title, informationalText, emailLabel, textMessageLabel, bothLabel, emailPlaceholder, textPlaceholder, primaryButtonText, mobileInfoTextAvailability, errors, messagingDetailsTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortMessagingDetailCopies)) {
            return false;
        }
        ResortMessagingDetailCopies resortMessagingDetailCopies = (ResortMessagingDetailCopies) other;
        return Intrinsics.areEqual(this.title, resortMessagingDetailCopies.title) && Intrinsics.areEqual(this.informationalText, resortMessagingDetailCopies.informationalText) && Intrinsics.areEqual(this.emailLabel, resortMessagingDetailCopies.emailLabel) && Intrinsics.areEqual(this.textMessageLabel, resortMessagingDetailCopies.textMessageLabel) && Intrinsics.areEqual(this.bothLabel, resortMessagingDetailCopies.bothLabel) && Intrinsics.areEqual(this.emailPlaceholder, resortMessagingDetailCopies.emailPlaceholder) && Intrinsics.areEqual(this.textPlaceholder, resortMessagingDetailCopies.textPlaceholder) && Intrinsics.areEqual(this.primaryButtonText, resortMessagingDetailCopies.primaryButtonText) && Intrinsics.areEqual(this.mobileInfoTextAvailability, resortMessagingDetailCopies.mobileInfoTextAvailability) && Intrinsics.areEqual(this.errors, resortMessagingDetailCopies.errors) && Intrinsics.areEqual(this.messagingDetailsTitle, resortMessagingDetailCopies.messagingDetailsTitle);
    }

    @Nullable
    public final String getBothLabel() {
        return this.bothLabel;
    }

    @Nullable
    public final String getEmailLabel() {
        return this.emailLabel;
    }

    @Nullable
    public final String getEmailPlaceholder() {
        return this.emailPlaceholder;
    }

    @Nullable
    public final ResortMessagingErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    public final String getMessagingDetailsTitle() {
        return this.messagingDetailsTitle;
    }

    @Nullable
    public final String getMobileInfoTextAvailability() {
        return this.mobileInfoTextAvailability;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getTextMessageLabel() {
        return this.textMessageLabel;
    }

    @Nullable
    public final String getTextPlaceholder() {
        return this.textPlaceholder;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.informationalText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emailLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textMessageLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bothLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.emailPlaceholder;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.textPlaceholder;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.primaryButtonText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mobileInfoTextAvailability;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ResortMessagingErrors resortMessagingErrors = this.errors;
        int iHashCode10 = (iHashCode9 + (resortMessagingErrors == null ? 0 : resortMessagingErrors.hashCode())) * 31;
        String str10 = this.messagingDetailsTitle;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResortMessagingDetailCopies(title=" + this.title + ", informationalText=" + this.informationalText + ", emailLabel=" + this.emailLabel + ", textMessageLabel=" + this.textMessageLabel + ", bothLabel=" + this.bothLabel + ", emailPlaceholder=" + this.emailPlaceholder + ", textPlaceholder=" + this.textPlaceholder + ", primaryButtonText=" + this.primaryButtonText + ", mobileInfoTextAvailability=" + this.mobileInfoTextAvailability + ", errors=" + this.errors + ", messagingDetailsTitle=" + this.messagingDetailsTitle + ")";
    }
}
