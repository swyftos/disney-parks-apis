package com.disney.wdpro.family_and_friends_ui.flutter;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "", "GuestConnection", "Party", "LinkResolution", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$LinkResolution;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$Party;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FnfEmbedLaunch {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$LinkResolution;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "Resolution", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$LinkResolution$Resolution;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LinkResolution extends FnfEmbedLaunch {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$LinkResolution$Resolution;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$LinkResolution;", DeepLinkFamilyAndFriends.LINK_ID, "", "edgeToEdge", "", "<init>", "(Ljava/lang/String;Z)V", "getLinkId", "()Ljava/lang/String;", "getEdgeToEdge", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Resolution implements LinkResolution {
            private final boolean edgeToEdge;

            @NotNull
            private final String linkId;

            public Resolution(@NotNull String str, boolean z) {
                Intrinsics.checkNotNullParameter(str, DeepLinkFamilyAndFriends.LINK_ID);
                this.linkId = str;
                this.edgeToEdge = z;
            }

            public static /* synthetic */ Resolution copy$default(Resolution resolution, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resolution.linkId;
                }
                if ((i & 2) != 0) {
                    z = resolution.edgeToEdge;
                }
                return resolution.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLinkId() {
                return this.linkId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final Resolution copy(@NotNull String linkId, boolean edgeToEdge) {
                Intrinsics.checkNotNullParameter(linkId, DeepLinkFamilyAndFriends.LINK_ID);
                return new Resolution(linkId, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Resolution)) {
                    return false;
                }
                Resolution resolution = (Resolution) other;
                return Intrinsics.areEqual(this.linkId, resolution.linkId) && this.edgeToEdge == resolution.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final String getLinkId() {
                return this.linkId;
            }

            public int hashCode() {
                return (this.linkId.hashCode() * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "Resolution(linkId=" + this.linkId + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public /* synthetic */ Resolution(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$Party;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "MyParty", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$Party$MyParty;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Party extends FnfEmbedLaunch {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$Party$MyParty;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$Party;", DeepLinkFamilyAndFriends.TRIP_ID, "", "edgeToEdge", "", "<init>", "(Ljava/lang/String;Z)V", "getTripId", "()Ljava/lang/String;", "getEdgeToEdge", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MyParty implements Party {
            private final boolean edgeToEdge;

            @NotNull
            private final String tripId;

            public MyParty(@NotNull String str, boolean z) {
                Intrinsics.checkNotNullParameter(str, DeepLinkFamilyAndFriends.TRIP_ID);
                this.tripId = str;
                this.edgeToEdge = z;
            }

            public static /* synthetic */ MyParty copy$default(MyParty myParty, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = myParty.tripId;
                }
                if ((i & 2) != 0) {
                    z = myParty.edgeToEdge;
                }
                return myParty.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTripId() {
                return this.tripId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final MyParty copy(@NotNull String tripId, boolean edgeToEdge) {
                Intrinsics.checkNotNullParameter(tripId, DeepLinkFamilyAndFriends.TRIP_ID);
                return new MyParty(tripId, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MyParty)) {
                    return false;
                }
                MyParty myParty = (MyParty) other;
                return Intrinsics.areEqual(this.tripId, myParty.tripId) && this.edgeToEdge == myParty.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final String getTripId() {
                return this.tripId;
            }

            public int hashCode() {
                return (this.tripId.hashCode() * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "MyParty(tripId=" + this.tripId + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public /* synthetic */ MyParty(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "Hub", "InviteById", "QrScanResult", AnalyticsConstants.ACTION_RESEND_INVITE, "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$Hub;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$InviteById;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$QrScanResult;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$ResendInvite;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface GuestConnection extends FnfEmbedLaunch {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$Hub;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", DeepLinkFamilyAndFriends.TRIP_ID, "", "edgeToEdge", "", "<init>", "(Ljava/lang/String;Z)V", "getTripId", "()Ljava/lang/String;", "getEdgeToEdge", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Hub implements GuestConnection {
            private final boolean edgeToEdge;

            @Nullable
            private final String tripId;

            /* JADX WARN: Illegal instructions before constructor call */
            public Hub() {
                String str = null;
                this(str, false, 3, str);
            }

            public static /* synthetic */ Hub copy$default(Hub hub, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = hub.tripId;
                }
                if ((i & 2) != 0) {
                    z = hub.edgeToEdge;
                }
                return hub.copy(str, z);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTripId() {
                return this.tripId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final Hub copy(@Nullable String tripId, boolean edgeToEdge) {
                return new Hub(tripId, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Hub)) {
                    return false;
                }
                Hub hub = (Hub) other;
                return Intrinsics.areEqual(this.tripId, hub.tripId) && this.edgeToEdge == hub.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @Nullable
            public final String getTripId() {
                return this.tripId;
            }

            public int hashCode() {
                String str = this.tripId;
                return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "Hub(tripId=" + this.tripId + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public Hub(@Nullable String str, boolean z) {
                this.tripId = str;
                this.edgeToEdge = z;
            }

            public /* synthetic */ Hub(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$QrScanResult;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", DeepLinkFamilyAndFriends.LINK_ID, "", "edgeToEdge", "", "<init>", "(Ljava/lang/String;Z)V", "getLinkId", "()Ljava/lang/String;", "getEdgeToEdge", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class QrScanResult implements GuestConnection {
            private final boolean edgeToEdge;

            @NotNull
            private final String linkId;

            public QrScanResult(@NotNull String str, boolean z) {
                Intrinsics.checkNotNullParameter(str, DeepLinkFamilyAndFriends.LINK_ID);
                this.linkId = str;
                this.edgeToEdge = z;
            }

            public static /* synthetic */ QrScanResult copy$default(QrScanResult qrScanResult, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = qrScanResult.linkId;
                }
                if ((i & 2) != 0) {
                    z = qrScanResult.edgeToEdge;
                }
                return qrScanResult.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLinkId() {
                return this.linkId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final QrScanResult copy(@NotNull String linkId, boolean edgeToEdge) {
                Intrinsics.checkNotNullParameter(linkId, DeepLinkFamilyAndFriends.LINK_ID);
                return new QrScanResult(linkId, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof QrScanResult)) {
                    return false;
                }
                QrScanResult qrScanResult = (QrScanResult) other;
                return Intrinsics.areEqual(this.linkId, qrScanResult.linkId) && this.edgeToEdge == qrScanResult.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final String getLinkId() {
                return this.linkId;
            }

            public int hashCode() {
                return (this.linkId.hashCode() * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "QrScanResult(linkId=" + this.linkId + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public /* synthetic */ QrScanResult(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$ResendInvite;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", DeepLinkFamilyAndFriends.GUID, "", DeepLinkFamilyAndFriends.TRIP_ID, "guestName", "edgeToEdge", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getGuid", "()Ljava/lang/String;", "getTripId", "getGuestName", "getEdgeToEdge", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResendInvite implements GuestConnection {
            private final boolean edgeToEdge;

            @Nullable
            private final String guestName;

            @NotNull
            private final String guid;

            @Nullable
            private final String tripId;

            public ResendInvite(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
                Intrinsics.checkNotNullParameter(str, DeepLinkFamilyAndFriends.GUID);
                this.guid = str;
                this.tripId = str2;
                this.guestName = str3;
                this.edgeToEdge = z;
            }

            public static /* synthetic */ ResendInvite copy$default(ResendInvite resendInvite, String str, String str2, String str3, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resendInvite.guid;
                }
                if ((i & 2) != 0) {
                    str2 = resendInvite.tripId;
                }
                if ((i & 4) != 0) {
                    str3 = resendInvite.guestName;
                }
                if ((i & 8) != 0) {
                    z = resendInvite.edgeToEdge;
                }
                return resendInvite.copy(str, str2, str3, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGuid() {
                return this.guid;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTripId() {
                return this.tripId;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getGuestName() {
                return this.guestName;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final ResendInvite copy(@NotNull String guid, @Nullable String tripId, @Nullable String guestName, boolean edgeToEdge) {
                Intrinsics.checkNotNullParameter(guid, DeepLinkFamilyAndFriends.GUID);
                return new ResendInvite(guid, tripId, guestName, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResendInvite)) {
                    return false;
                }
                ResendInvite resendInvite = (ResendInvite) other;
                return Intrinsics.areEqual(this.guid, resendInvite.guid) && Intrinsics.areEqual(this.tripId, resendInvite.tripId) && Intrinsics.areEqual(this.guestName, resendInvite.guestName) && this.edgeToEdge == resendInvite.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @Nullable
            public final String getGuestName() {
                return this.guestName;
            }

            @NotNull
            public final String getGuid() {
                return this.guid;
            }

            @Nullable
            public final String getTripId() {
                return this.tripId;
            }

            public int hashCode() {
                int iHashCode = this.guid.hashCode() * 31;
                String str = this.tripId;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.guestName;
                return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "ResendInvite(guid=" + this.guid + ", tripId=" + this.tripId + ", guestName=" + this.guestName + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public /* synthetic */ ResendInvite(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection$InviteById;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch$GuestConnection;", DeepLinkFamilyAndFriends.GUID, "", DeepLinkFamilyAndFriends.GUEST_ID_TYPE, DeepLinkFamilyAndFriends.GUEST_ID_VALUE, DeepLinkFamilyAndFriends.TRIP_ID, "edgeToEdge", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getGuid", "()Ljava/lang/String;", "getGuestIdType", "getGuestIdValue", "getTripId", "getEdgeToEdge", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InviteById implements GuestConnection {
            private final boolean edgeToEdge;

            @Nullable
            private final String guestIdType;

            @Nullable
            private final String guestIdValue;

            @Nullable
            private final String guid;

            @Nullable
            private final String tripId;

            public InviteById(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z) {
                this.guid = str;
                this.guestIdType = str2;
                this.guestIdValue = str3;
                this.tripId = str4;
                this.edgeToEdge = z;
            }

            public static /* synthetic */ InviteById copy$default(InviteById inviteById, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = inviteById.guid;
                }
                if ((i & 2) != 0) {
                    str2 = inviteById.guestIdType;
                }
                if ((i & 4) != 0) {
                    str3 = inviteById.guestIdValue;
                }
                if ((i & 8) != 0) {
                    str4 = inviteById.tripId;
                }
                if ((i & 16) != 0) {
                    z = inviteById.edgeToEdge;
                }
                boolean z2 = z;
                String str5 = str3;
                return inviteById.copy(str, str2, str5, str4, z2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGuid() {
                return this.guid;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGuestIdType() {
                return this.guestIdType;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getGuestIdValue() {
                return this.guestIdValue;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTripId() {
                return this.tripId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @NotNull
            public final InviteById copy(@Nullable String guid, @Nullable String guestIdType, @Nullable String guestIdValue, @Nullable String tripId, boolean edgeToEdge) {
                return new InviteById(guid, guestIdType, guestIdValue, tripId, edgeToEdge);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InviteById)) {
                    return false;
                }
                InviteById inviteById = (InviteById) other;
                return Intrinsics.areEqual(this.guid, inviteById.guid) && Intrinsics.areEqual(this.guestIdType, inviteById.guestIdType) && Intrinsics.areEqual(this.guestIdValue, inviteById.guestIdValue) && Intrinsics.areEqual(this.tripId, inviteById.tripId) && this.edgeToEdge == inviteById.edgeToEdge;
            }

            public final boolean getEdgeToEdge() {
                return this.edgeToEdge;
            }

            @Nullable
            public final String getGuestIdType() {
                return this.guestIdType;
            }

            @Nullable
            public final String getGuestIdValue() {
                return this.guestIdValue;
            }

            @Nullable
            public final String getGuid() {
                return this.guid;
            }

            @Nullable
            public final String getTripId() {
                return this.tripId;
            }

            public int hashCode() {
                String str = this.guid;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.guestIdType;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.guestIdValue;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.tripId;
                return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.edgeToEdge);
            }

            @NotNull
            public String toString() {
                return "InviteById(guid=" + this.guid + ", guestIdType=" + this.guestIdType + ", guestIdValue=" + this.guestIdValue + ", tripId=" + this.tripId + ", edgeToEdge=" + this.edgeToEdge + ")";
            }

            public /* synthetic */ InviteById(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, (i & 16) != 0 ? false : z);
            }
        }
    }
}
