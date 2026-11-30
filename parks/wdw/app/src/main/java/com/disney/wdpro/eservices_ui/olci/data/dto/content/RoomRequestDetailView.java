package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "", "title", "", "informationalText", "prioritizeTitle", "prioritizeDescription", "requestLabel", "roomRequestPlaceholder1", "roomRequestPlaceholder2", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInformationalText", "getPrioritizeTitle", "getPrioritizeDescription", "getRequestLabel", "getRoomRequestPlaceholder1", "getRoomRequestPlaceholder2", "getPrimaryButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RoomRequestDetailView {
    public static final int $stable = 0;

    @Nullable
    private final String informationalText;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String prioritizeDescription;

    @Nullable
    private final String prioritizeTitle;

    @Nullable
    private final String requestLabel;

    @Nullable
    private final String roomRequestPlaceholder1;

    @Nullable
    private final String roomRequestPlaceholder2;

    @Nullable
    private final String title;

    public RoomRequestDetailView(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.title = str;
        this.informationalText = str2;
        this.prioritizeTitle = str3;
        this.prioritizeDescription = str4;
        this.requestLabel = str5;
        this.roomRequestPlaceholder1 = str6;
        this.roomRequestPlaceholder2 = str7;
        this.primaryButtonText = str8;
    }

    public static /* synthetic */ RoomRequestDetailView copy$default(RoomRequestDetailView roomRequestDetailView, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = roomRequestDetailView.title;
        }
        if ((i & 2) != 0) {
            str2 = roomRequestDetailView.informationalText;
        }
        if ((i & 4) != 0) {
            str3 = roomRequestDetailView.prioritizeTitle;
        }
        if ((i & 8) != 0) {
            str4 = roomRequestDetailView.prioritizeDescription;
        }
        if ((i & 16) != 0) {
            str5 = roomRequestDetailView.requestLabel;
        }
        if ((i & 32) != 0) {
            str6 = roomRequestDetailView.roomRequestPlaceholder1;
        }
        if ((i & 64) != 0) {
            str7 = roomRequestDetailView.roomRequestPlaceholder2;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = roomRequestDetailView.primaryButtonText;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return roomRequestDetailView.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrioritizeTitle() {
        return this.prioritizeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrioritizeDescription() {
        return this.prioritizeDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestLabel() {
        return this.requestLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRoomRequestPlaceholder1() {
        return this.roomRequestPlaceholder1;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRoomRequestPlaceholder2() {
        return this.roomRequestPlaceholder2;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    public final RoomRequestDetailView copy(@Nullable String title, @Nullable String informationalText, @Nullable String prioritizeTitle, @Nullable String prioritizeDescription, @Nullable String requestLabel, @Nullable String roomRequestPlaceholder1, @Nullable String roomRequestPlaceholder2, @Nullable String primaryButtonText) {
        return new RoomRequestDetailView(title, informationalText, prioritizeTitle, prioritizeDescription, requestLabel, roomRequestPlaceholder1, roomRequestPlaceholder2, primaryButtonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRequestDetailView)) {
            return false;
        }
        RoomRequestDetailView roomRequestDetailView = (RoomRequestDetailView) other;
        return Intrinsics.areEqual(this.title, roomRequestDetailView.title) && Intrinsics.areEqual(this.informationalText, roomRequestDetailView.informationalText) && Intrinsics.areEqual(this.prioritizeTitle, roomRequestDetailView.prioritizeTitle) && Intrinsics.areEqual(this.prioritizeDescription, roomRequestDetailView.prioritizeDescription) && Intrinsics.areEqual(this.requestLabel, roomRequestDetailView.requestLabel) && Intrinsics.areEqual(this.roomRequestPlaceholder1, roomRequestDetailView.roomRequestPlaceholder1) && Intrinsics.areEqual(this.roomRequestPlaceholder2, roomRequestDetailView.roomRequestPlaceholder2) && Intrinsics.areEqual(this.primaryButtonText, roomRequestDetailView.primaryButtonText);
    }

    @Nullable
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getPrioritizeDescription() {
        return this.prioritizeDescription;
    }

    @Nullable
    public final String getPrioritizeTitle() {
        return this.prioritizeTitle;
    }

    @Nullable
    public final String getRequestLabel() {
        return this.requestLabel;
    }

    @Nullable
    public final String getRoomRequestPlaceholder1() {
        return this.roomRequestPlaceholder1;
    }

    @Nullable
    public final String getRoomRequestPlaceholder2() {
        return this.roomRequestPlaceholder2;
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
        String str3 = this.prioritizeTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.prioritizeDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.requestLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.roomRequestPlaceholder1;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.roomRequestPlaceholder2;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.primaryButtonText;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomRequestDetailView(title=" + this.title + ", informationalText=" + this.informationalText + ", prioritizeTitle=" + this.prioritizeTitle + ", prioritizeDescription=" + this.prioritizeDescription + ", requestLabel=" + this.requestLabel + ", roomRequestPlaceholder1=" + this.roomRequestPlaceholder1 + ", roomRequestPlaceholder2=" + this.roomRequestPlaceholder2 + ", primaryButtonText=" + this.primaryButtonText + ")";
    }
}
