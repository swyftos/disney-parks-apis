package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen$MmdpCopy;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen$MmdpCopy;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen$MmdpCopy;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentModalCardSelectionScreen implements MmdpDocumentValidation {

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "ctaButton", "ctaButtonAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getCtaButton", "getCtaButtonAccessibility", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String ctaButton;

        @Nullable
        private final String ctaButtonAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.titleAccessibility = str2;
            this.ctaButton = str3;
            this.ctaButtonAccessibility = str4;
        }

        public static /* synthetic */ MmdpCopy copy$default(MmdpCopy mmdpCopy, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mmdpCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = mmdpCopy.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = mmdpCopy.ctaButton;
            }
            if ((i & 8) != 0) {
                str4 = mmdpCopy.ctaButtonAccessibility;
            }
            return mmdpCopy.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCtaButtonAccessibility() {
            return this.ctaButtonAccessibility;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String ctaButton, @Nullable String ctaButtonAccessibility) {
            return new MmdpCopy(title, titleAccessibility, ctaButton, ctaButtonAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.ctaButton, mmdpCopy.ctaButton) && Intrinsics.areEqual(this.ctaButtonAccessibility, mmdpCopy.ctaButtonAccessibility);
        }

        @Nullable
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        public final String getCtaButtonAccessibility() {
            return this.ctaButtonAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaButton;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaButtonAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            String str = this.ctaButton;
            return (str == null || str.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("ctaButton") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", ctaButton=" + this.ctaButton + ", ctaButtonAccessibility=" + this.ctaButtonAccessibility + ")";
        }
    }

    public MmdpDocumentModalCardSelectionScreen(@Nullable MmdpCopy mmdpCopy) {
        this.mmdpCopy = mmdpCopy;
    }

    public static /* synthetic */ MmdpDocumentModalCardSelectionScreen copy$default(MmdpDocumentModalCardSelectionScreen mmdpDocumentModalCardSelectionScreen, MmdpCopy mmdpCopy, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentModalCardSelectionScreen.mmdpCopy;
        }
        return mmdpDocumentModalCardSelectionScreen.copy(mmdpCopy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @NotNull
    public final MmdpDocumentModalCardSelectionScreen copy(@Nullable MmdpCopy mmdpCopy) {
        return new MmdpDocumentModalCardSelectionScreen(mmdpCopy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MmdpDocumentModalCardSelectionScreen) && Intrinsics.areEqual(this.mmdpCopy, ((MmdpDocumentModalCardSelectionScreen) other).mmdpCopy);
    }

    @Nullable
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    public int hashCode() {
        MmdpCopy mmdpCopy = this.mmdpCopy;
        if (mmdpCopy == null) {
            return 0;
        }
        return mmdpCopy.hashCode();
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        MmdpCopy mmdpCopy = this.mmdpCopy;
        return (mmdpCopy == null || (validationResultIsValid = mmdpCopy.isValid()) == null) ? new MmdpDocumentValidation.ValidationResult.Failed("mmdpCopy") : validationResultIsValid;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentModalCardSelectionScreen(mmdpCopy=" + this.mmdpCopy + ")";
    }
}
