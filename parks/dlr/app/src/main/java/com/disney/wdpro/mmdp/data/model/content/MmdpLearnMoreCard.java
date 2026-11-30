package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;", "", "title", "", "message", "accessibility", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "destination", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getAccessibility", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getDestination", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "getCtaText", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "LearnMoreCardDestination", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpLearnMoreCard {

    @NotNull
    private final String accessibility;

    @NotNull
    private final String ctaText;

    @NotNull
    private final LearnMoreCardDestination destination;

    @Nullable
    private final MAAssetType.MAImageAsset icon;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "", "<init>", "()V", "Deeplink", "InternalLearnMore", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination$Deeplink;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination$InternalLearnMore;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class LearnMoreCardDestination {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination$Deeplink;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Deeplink extends LearnMoreCardDestination {

            @NotNull
            private final String value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Deeplink(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "value");
                this.value = str;
            }

            public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = deeplink.value;
                }
                return deeplink.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Deeplink copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new Deeplink(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Deeplink) && Intrinsics.areEqual(this.value, ((Deeplink) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "Deeplink(value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination$InternalLearnMore;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "<init>", "()V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class InternalLearnMore extends LearnMoreCardDestination {

            @NotNull
            public static final InternalLearnMore INSTANCE = new InternalLearnMore();

            private InternalLearnMore() {
                super(null);
            }
        }

        public /* synthetic */ LearnMoreCardDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LearnMoreCardDestination() {
        }
    }

    public MmdpLearnMoreCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType.MAImageAsset mAImageAsset, @NotNull LearnMoreCardDestination learnMoreCardDestination, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "accessibility");
        Intrinsics.checkNotNullParameter(learnMoreCardDestination, "destination");
        Intrinsics.checkNotNullParameter(str4, "ctaText");
        this.title = str;
        this.message = str2;
        this.accessibility = str3;
        this.icon = mAImageAsset;
        this.destination = learnMoreCardDestination;
        this.ctaText = str4;
    }

    public static /* synthetic */ MmdpLearnMoreCard copy$default(MmdpLearnMoreCard mmdpLearnMoreCard, String str, String str2, String str3, MAAssetType.MAImageAsset mAImageAsset, LearnMoreCardDestination learnMoreCardDestination, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpLearnMoreCard.title;
        }
        if ((i & 2) != 0) {
            str2 = mmdpLearnMoreCard.message;
        }
        if ((i & 4) != 0) {
            str3 = mmdpLearnMoreCard.accessibility;
        }
        if ((i & 8) != 0) {
            mAImageAsset = mmdpLearnMoreCard.icon;
        }
        if ((i & 16) != 0) {
            learnMoreCardDestination = mmdpLearnMoreCard.destination;
        }
        if ((i & 32) != 0) {
            str4 = mmdpLearnMoreCard.ctaText;
        }
        LearnMoreCardDestination learnMoreCardDestination2 = learnMoreCardDestination;
        String str5 = str4;
        return mmdpLearnMoreCard.copy(str, str2, str3, mAImageAsset, learnMoreCardDestination2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType.MAImageAsset getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LearnMoreCardDestination getDestination() {
        return this.destination;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final MmdpLearnMoreCard copy(@NotNull String title, @NotNull String message, @NotNull String accessibility, @Nullable MAAssetType.MAImageAsset icon, @NotNull LearnMoreCardDestination destination, @NotNull String ctaText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        return new MmdpLearnMoreCard(title, message, accessibility, icon, destination, ctaText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpLearnMoreCard)) {
            return false;
        }
        MmdpLearnMoreCard mmdpLearnMoreCard = (MmdpLearnMoreCard) other;
        return Intrinsics.areEqual(this.title, mmdpLearnMoreCard.title) && Intrinsics.areEqual(this.message, mmdpLearnMoreCard.message) && Intrinsics.areEqual(this.accessibility, mmdpLearnMoreCard.accessibility) && Intrinsics.areEqual(this.icon, mmdpLearnMoreCard.icon) && Intrinsics.areEqual(this.destination, mmdpLearnMoreCard.destination) && Intrinsics.areEqual(this.ctaText, mmdpLearnMoreCard.ctaText);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final LearnMoreCardDestination getDestination() {
        return this.destination;
    }

    @Nullable
    public final MAAssetType.MAImageAsset getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.accessibility.hashCode()) * 31;
        MAAssetType.MAImageAsset mAImageAsset = this.icon;
        return ((((iHashCode + (mAImageAsset == null ? 0 : mAImageAsset.hashCode())) * 31) + this.destination.hashCode()) * 31) + this.ctaText.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpLearnMoreCard(title=" + this.title + ", message=" + this.message + ", accessibility=" + this.accessibility + ", icon=" + this.icon + ", destination=" + this.destination + ", ctaText=" + this.ctaText + ")";
    }
}
