package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yk.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "", "<init>", "()V", "ShowErrorBanner", "ShowTooltipBubble", "NavigateToConsent", "NavigateToTutorial", "NavigateToDefaultLens", "FindAndSelectLens", "NavigateToBack", "UnlockModalValidation", "GateModalValidation", "ApplyLens", "RestartLens", "NavigateToPreview", "NavigateToLensInfoDrawer", "UpdateLensItemsCarousel", "NavigateToDeepLink", "NavigateToURL", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ApplyLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$FindAndSelectLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$GateModalValidation;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToBack;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToConsent;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToDeepLink;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToDefaultLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToLensInfoDrawer;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToPreview;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToTutorial;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToURL;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$RestartLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ShowErrorBanner;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ShowTooltipBubble;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$UnlockModalValidation;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$UpdateLensItemsCarousel;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ARPlusLensNavigation {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ApplyLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "Lyk/a;", "disneyCarouselLens", "<init>", "(Lyk/a;)V", "component1", "()Lyk/a;", "copy", "(Lyk/a;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ApplyLens;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyk/a;", "getDisneyCarouselLens", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ApplyLens extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final a disneyCarouselLens;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplyLens(@NotNull a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "disneyCarouselLens");
            this.disneyCarouselLens = aVar;
        }

        public static /* synthetic */ ApplyLens copy$default(ApplyLens applyLens, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = applyLens.disneyCarouselLens;
            }
            return applyLens.copy(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        @NotNull
        public final ApplyLens copy(@NotNull a disneyCarouselLens) {
            Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
            return new ApplyLens(disneyCarouselLens);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ApplyLens) && Intrinsics.areEqual(this.disneyCarouselLens, ((ApplyLens) other).disneyCarouselLens);
        }

        @NotNull
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        public int hashCode() {
            return this.disneyCarouselLens.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyLens(disneyCarouselLens=" + this.disneyCarouselLens + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$FindAndSelectLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FindAndSelectLens extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final FindAndSelectLens INSTANCE = new FindAndSelectLens();

        private FindAndSelectLens() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$GateModalValidation;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "Lyk/a;", "disneyCarouselLens", "", "errorMessage", "genericLensIconUri", "<init>", "(Lyk/a;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lyk/a;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lyk/a;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$GateModalValidation;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyk/a;", "getDisneyCarouselLens", "Ljava/lang/String;", "getErrorMessage", "getGenericLensIconUri", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GateModalValidation extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final a disneyCarouselLens;

        @NotNull
        private final String errorMessage;

        @NotNull
        private final String genericLensIconUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GateModalValidation(@NotNull a aVar, @NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "disneyCarouselLens");
            Intrinsics.checkNotNullParameter(str, "errorMessage");
            Intrinsics.checkNotNullParameter(str2, "genericLensIconUri");
            this.disneyCarouselLens = aVar;
            this.errorMessage = str;
            this.genericLensIconUri = str2;
        }

        public static /* synthetic */ GateModalValidation copy$default(GateModalValidation gateModalValidation, a aVar, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = gateModalValidation.disneyCarouselLens;
            }
            if ((i & 2) != 0) {
                str = gateModalValidation.errorMessage;
            }
            if ((i & 4) != 0) {
                str2 = gateModalValidation.genericLensIconUri;
            }
            return gateModalValidation.copy(aVar, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGenericLensIconUri() {
            return this.genericLensIconUri;
        }

        @NotNull
        public final GateModalValidation copy(@NotNull a disneyCarouselLens, @NotNull String errorMessage, @NotNull String genericLensIconUri) {
            Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(genericLensIconUri, "genericLensIconUri");
            return new GateModalValidation(disneyCarouselLens, errorMessage, genericLensIconUri);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GateModalValidation)) {
                return false;
            }
            GateModalValidation gateModalValidation = (GateModalValidation) other;
            return Intrinsics.areEqual(this.disneyCarouselLens, gateModalValidation.disneyCarouselLens) && Intrinsics.areEqual(this.errorMessage, gateModalValidation.errorMessage) && Intrinsics.areEqual(this.genericLensIconUri, gateModalValidation.genericLensIconUri);
        }

        @NotNull
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getGenericLensIconUri() {
            return this.genericLensIconUri;
        }

        public int hashCode() {
            return (((this.disneyCarouselLens.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.genericLensIconUri.hashCode();
        }

        @NotNull
        public String toString() {
            return "GateModalValidation(disneyCarouselLens=" + this.disneyCarouselLens + ", errorMessage=" + this.errorMessage + ", genericLensIconUri=" + this.genericLensIconUri + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToBack;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToBack extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToBack INSTANCE = new NavigateToBack();

        private NavigateToBack() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToConsent;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToConsent extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToConsent INSTANCE = new NavigateToConsent();

        private NavigateToConsent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToDeepLink;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "deepLink", "", "<init>", "(Ljava/lang/String;)V", "getDeepLink", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToDeepLink extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        private final String deepLink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToDeepLink(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "deepLink");
            this.deepLink = str;
        }

        public static /* synthetic */ NavigateToDeepLink copy$default(NavigateToDeepLink navigateToDeepLink, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigateToDeepLink.deepLink;
            }
            return navigateToDeepLink.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final NavigateToDeepLink copy(@NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            return new NavigateToDeepLink(deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToDeepLink) && Intrinsics.areEqual(this.deepLink, ((NavigateToDeepLink) other).deepLink);
        }

        @NotNull
        public final String getDeepLink() {
            return this.deepLink;
        }

        public int hashCode() {
            return this.deepLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToDeepLink(deepLink=" + this.deepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToDefaultLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToDefaultLens extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToDefaultLens INSTANCE = new NavigateToDefaultLens();

        private NavigateToDefaultLens() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToLensInfoDrawer;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "uiInfoDrawerState", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "iconUri", "", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;Ljava/lang/String;)V", "getUiInfoDrawerState", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "getIconUri", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToLensInfoDrawer extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final String iconUri;

        @NotNull
        private final ARPlusLensInfoDrawerState uiInfoDrawerState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToLensInfoDrawer(@NotNull ARPlusLensInfoDrawerState aRPlusLensInfoDrawerState, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(aRPlusLensInfoDrawerState, "uiInfoDrawerState");
            Intrinsics.checkNotNullParameter(str, "iconUri");
            this.uiInfoDrawerState = aRPlusLensInfoDrawerState;
            this.iconUri = str;
        }

        public static /* synthetic */ NavigateToLensInfoDrawer copy$default(NavigateToLensInfoDrawer navigateToLensInfoDrawer, ARPlusLensInfoDrawerState aRPlusLensInfoDrawerState, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                aRPlusLensInfoDrawerState = navigateToLensInfoDrawer.uiInfoDrawerState;
            }
            if ((i & 2) != 0) {
                str = navigateToLensInfoDrawer.iconUri;
            }
            return navigateToLensInfoDrawer.copy(aRPlusLensInfoDrawerState, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ARPlusLensInfoDrawerState getUiInfoDrawerState() {
            return this.uiInfoDrawerState;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIconUri() {
            return this.iconUri;
        }

        @NotNull
        public final NavigateToLensInfoDrawer copy(@NotNull ARPlusLensInfoDrawerState uiInfoDrawerState, @NotNull String iconUri) {
            Intrinsics.checkNotNullParameter(uiInfoDrawerState, "uiInfoDrawerState");
            Intrinsics.checkNotNullParameter(iconUri, "iconUri");
            return new NavigateToLensInfoDrawer(uiInfoDrawerState, iconUri);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToLensInfoDrawer)) {
                return false;
            }
            NavigateToLensInfoDrawer navigateToLensInfoDrawer = (NavigateToLensInfoDrawer) other;
            return Intrinsics.areEqual(this.uiInfoDrawerState, navigateToLensInfoDrawer.uiInfoDrawerState) && Intrinsics.areEqual(this.iconUri, navigateToLensInfoDrawer.iconUri);
        }

        @NotNull
        public final String getIconUri() {
            return this.iconUri;
        }

        @NotNull
        public final ARPlusLensInfoDrawerState getUiInfoDrawerState() {
            return this.uiInfoDrawerState;
        }

        public int hashCode() {
            return (this.uiInfoDrawerState.hashCode() * 31) + this.iconUri.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToLensInfoDrawer(uiInfoDrawerState=" + this.uiInfoDrawerState + ", iconUri=" + this.iconUri + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToPreview;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "file", "Ljava/io/File;", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "", "fileName", ARPlusLensActivity.LENS_ID, "<init>", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "getMimeType", "()Ljava/lang/String;", "getFileName", "getLensId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToPreview extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final File file;

        @NotNull
        private final String fileName;

        @NotNull
        private final String lensId;

        @NotNull
        private final String mimeType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToPreview(@NotNull File file, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(str, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
            Intrinsics.checkNotNullParameter(str2, "fileName");
            Intrinsics.checkNotNullParameter(str3, ARPlusLensActivity.LENS_ID);
            this.file = file;
            this.mimeType = str;
            this.fileName = str2;
            this.lensId = str3;
        }

        public static /* synthetic */ NavigateToPreview copy$default(NavigateToPreview navigateToPreview, File file, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                file = navigateToPreview.file;
            }
            if ((i & 2) != 0) {
                str = navigateToPreview.mimeType;
            }
            if ((i & 4) != 0) {
                str2 = navigateToPreview.fileName;
            }
            if ((i & 8) != 0) {
                str3 = navigateToPreview.lensId;
            }
            return navigateToPreview.copy(file, str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLensId() {
            return this.lensId;
        }

        @NotNull
        public final NavigateToPreview copy(@NotNull File file, @NotNull String mimeType, @NotNull String fileName, @NotNull String lensId) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mimeType, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
            return new NavigateToPreview(file, mimeType, fileName, lensId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToPreview)) {
                return false;
            }
            NavigateToPreview navigateToPreview = (NavigateToPreview) other;
            return Intrinsics.areEqual(this.file, navigateToPreview.file) && Intrinsics.areEqual(this.mimeType, navigateToPreview.mimeType) && Intrinsics.areEqual(this.fileName, navigateToPreview.fileName) && Intrinsics.areEqual(this.lensId, navigateToPreview.lensId);
        }

        @NotNull
        public final File getFile() {
            return this.file;
        }

        @NotNull
        public final String getFileName() {
            return this.fileName;
        }

        @NotNull
        public final String getLensId() {
            return this.lensId;
        }

        @NotNull
        public final String getMimeType() {
            return this.mimeType;
        }

        public int hashCode() {
            return (((((this.file.hashCode() * 31) + this.mimeType.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.lensId.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToPreview(file=" + this.file + ", mimeType=" + this.mimeType + ", fileName=" + this.fileName + ", lensId=" + this.lensId + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToTutorial;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToTutorial extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToTutorial INSTANCE = new NavigateToTutorial();

        private NavigateToTutorial() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToURL;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToURL extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToURL(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
        }

        public static /* synthetic */ NavigateToURL copy$default(NavigateToURL navigateToURL, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigateToURL.url;
            }
            return navigateToURL.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final NavigateToURL copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToURL(url);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToURL) && Intrinsics.areEqual(this.url, ((NavigateToURL) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToURL(url=" + this.url + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$RestartLens;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "Lyk/a;", "disneyCarouselLens", "<init>", "(Lyk/a;)V", "component1", "()Lyk/a;", "copy", "(Lyk/a;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$RestartLens;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyk/a;", "getDisneyCarouselLens", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RestartLens extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final a disneyCarouselLens;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RestartLens(@NotNull a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "disneyCarouselLens");
            this.disneyCarouselLens = aVar;
        }

        public static /* synthetic */ RestartLens copy$default(RestartLens restartLens, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = restartLens.disneyCarouselLens;
            }
            return restartLens.copy(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        @NotNull
        public final RestartLens copy(@NotNull a disneyCarouselLens) {
            Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
            return new RestartLens(disneyCarouselLens);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestartLens) && Intrinsics.areEqual(this.disneyCarouselLens, ((RestartLens) other).disneyCarouselLens);
        }

        @NotNull
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        public int hashCode() {
            return this.disneyCarouselLens.hashCode();
        }

        @NotNull
        public String toString() {
            return "RestartLens(disneyCarouselLens=" + this.disneyCarouselLens + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ShowErrorBanner;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowErrorBanner extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final ShowErrorBanner INSTANCE = new ShowErrorBanner();

        private ShowErrorBanner() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$ShowTooltipBubble;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowTooltipBubble extends ARPlusLensNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final ShowTooltipBubble INSTANCE = new ShowTooltipBubble();

        private ShowTooltipBubble() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$UnlockModalValidation;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "Lyk/a;", "disneyCarouselLens", "<init>", "(Lyk/a;)V", "component1", "()Lyk/a;", "copy", "(Lyk/a;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$UnlockModalValidation;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyk/a;", "getDisneyCarouselLens", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnlockModalValidation extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final a disneyCarouselLens;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnlockModalValidation(@NotNull a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "disneyCarouselLens");
            this.disneyCarouselLens = aVar;
        }

        public static /* synthetic */ UnlockModalValidation copy$default(UnlockModalValidation unlockModalValidation, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = unlockModalValidation.disneyCarouselLens;
            }
            return unlockModalValidation.copy(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        @NotNull
        public final UnlockModalValidation copy(@NotNull a disneyCarouselLens) {
            Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
            return new UnlockModalValidation(disneyCarouselLens);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnlockModalValidation) && Intrinsics.areEqual(this.disneyCarouselLens, ((UnlockModalValidation) other).disneyCarouselLens);
        }

        @NotNull
        public final a getDisneyCarouselLens() {
            return this.disneyCarouselLens;
        }

        public int hashCode() {
            return this.disneyCarouselLens.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnlockModalValidation(disneyCarouselLens=" + this.disneyCarouselLens + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$UpdateLensItemsCarousel;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "items", "", "Lcom/disney/media/ar/plus/model/DisneyLens;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateLensItemsCarousel extends ARPlusLensNavigation {
        public static final int $stable = 8;

        @NotNull
        private final List<DisneyLens> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateLensItemsCarousel(@NotNull List<DisneyLens> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "items");
            this.items = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateLensItemsCarousel copy$default(UpdateLensItemsCarousel updateLensItemsCarousel, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = updateLensItemsCarousel.items;
            }
            return updateLensItemsCarousel.copy(list);
        }

        @NotNull
        public final List<DisneyLens> component1() {
            return this.items;
        }

        @NotNull
        public final UpdateLensItemsCarousel copy(@NotNull List<DisneyLens> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new UpdateLensItemsCarousel(items);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateLensItemsCarousel) && Intrinsics.areEqual(this.items, ((UpdateLensItemsCarousel) other).items);
        }

        @NotNull
        public final List<DisneyLens> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateLensItemsCarousel(items=" + this.items + ")";
        }
    }

    public /* synthetic */ ARPlusLensNavigation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ARPlusLensNavigation() {
    }
}
