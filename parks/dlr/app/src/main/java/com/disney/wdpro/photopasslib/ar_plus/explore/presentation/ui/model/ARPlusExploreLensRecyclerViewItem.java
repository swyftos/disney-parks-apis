package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", "", "<init>", "()V", "ARPlusExploreLensGenieInfo", "ARPlusExploreLens", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ARPlusExploreLensRecyclerViewItem {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", ARPlusLensActivity.LENS_ID, "", "lensPreview", "icon", "title", "isGeolocated", "", "locationIcon", "location", "imageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLensId", "()Ljava/lang/String;", "getLensPreview", "getIcon", "getTitle", "()Z", "getLocationIcon", "getLocation", "getImageAccessibility", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ARPlusExploreLens extends ARPlusExploreLensRecyclerViewItem {
        public static final int $stable = 0;

        @NotNull
        private final String icon;

        @NotNull
        private final String imageAccessibility;
        private final boolean isGeolocated;

        @NotNull
        private final String lensId;

        @NotNull
        private final String lensPreview;

        @NotNull
        private final String location;

        @NotNull
        private final String locationIcon;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ARPlusExploreLens(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(str, ARPlusLensActivity.LENS_ID);
            Intrinsics.checkNotNullParameter(str2, "lensPreview");
            Intrinsics.checkNotNullParameter(str3, "icon");
            Intrinsics.checkNotNullParameter(str4, "title");
            Intrinsics.checkNotNullParameter(str5, "locationIcon");
            Intrinsics.checkNotNullParameter(str6, "location");
            Intrinsics.checkNotNullParameter(str7, "imageAccessibility");
            this.lensId = str;
            this.lensPreview = str2;
            this.icon = str3;
            this.title = str4;
            this.isGeolocated = z;
            this.locationIcon = str5;
            this.location = str6;
            this.imageAccessibility = str7;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getImageAccessibility() {
            return this.imageAccessibility;
        }

        @NotNull
        public final String getLensId() {
            return this.lensId;
        }

        @NotNull
        public final String getLensPreview() {
            return this.lensPreview;
        }

        @NotNull
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        public final String getLocationIcon() {
            return this.locationIcon;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isGeolocated, reason: from getter */
        public final boolean getIsGeolocated() {
            return this.isGeolocated;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", "description", "", "hasGenieEntitlement", "", "primaryCTA", "disclosureText", "disclosureIcon", "disclosureIconAccessibility", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getHasGenieEntitlement", "()Z", "getPrimaryCTA", "getDisclosureText", "getDisclosureIcon", "getDisclosureIconAccessibility", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ARPlusExploreLensGenieInfo extends ARPlusExploreLensRecyclerViewItem {
        public static final int $stable = 0;

        @NotNull
        private final String description;

        @NotNull
        private final String disclosureIcon;

        @NotNull
        private final String disclosureIconAccessibility;

        @NotNull
        private final String disclosureText;
        private final boolean hasGenieEntitlement;

        @NotNull
        private final String primaryCTA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ARPlusExploreLensGenieInfo(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "description");
            Intrinsics.checkNotNullParameter(str2, "primaryCTA");
            Intrinsics.checkNotNullParameter(str3, "disclosureText");
            Intrinsics.checkNotNullParameter(str4, "disclosureIcon");
            Intrinsics.checkNotNullParameter(str5, "disclosureIconAccessibility");
            this.description = str;
            this.hasGenieEntitlement = z;
            this.primaryCTA = str2;
            this.disclosureText = str3;
            this.disclosureIcon = str4;
            this.disclosureIconAccessibility = str5;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getDisclosureIcon() {
            return this.disclosureIcon;
        }

        @NotNull
        public final String getDisclosureIconAccessibility() {
            return this.disclosureIconAccessibility;
        }

        @NotNull
        public final String getDisclosureText() {
            return this.disclosureText;
        }

        public final boolean getHasGenieEntitlement() {
            return this.hasGenieEntitlement;
        }

        @NotNull
        public final String getPrimaryCTA() {
            return this.primaryCTA;
        }
    }

    public /* synthetic */ ARPlusExploreLensRecyclerViewItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ARPlusExploreLensRecyclerViewItem() {
    }
}
