package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanners;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "weakOrNoInternetConnection", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;", "failToLoadAnything", "noOneSelected", "cantChangeTheme", "failToAddToWallet", "notAllGuestsWereAbleToBeLoaded", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;)V", "getWeakOrNoInternetConnection", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanner;", "getFailToLoadAnything", "getNoOneSelected", "getCantChangeTheme", "getFailToAddToWallet", "getNotAllGuestsWereAbleToBeLoaded", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentErrorBanners implements MmdpDocumentValidation {

    @Nullable
    private final MmdpDocumentErrorBanner cantChangeTheme;

    @Nullable
    private final MmdpDocumentErrorBanner failToAddToWallet;

    @Nullable
    private final MmdpDocumentErrorBanner failToLoadAnything;

    @Nullable
    private final MmdpDocumentErrorBanner noOneSelected;

    @Nullable
    private final MmdpDocumentErrorBanner notAllGuestsWereAbleToBeLoaded;

    @Nullable
    private final MmdpDocumentErrorBanner weakOrNoInternetConnection;

    public MmdpDocumentErrorBanners(@Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner, @Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner2, @Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner3, @Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner4, @Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner5, @Nullable MmdpDocumentErrorBanner mmdpDocumentErrorBanner6) {
        this.weakOrNoInternetConnection = mmdpDocumentErrorBanner;
        this.failToLoadAnything = mmdpDocumentErrorBanner2;
        this.noOneSelected = mmdpDocumentErrorBanner3;
        this.cantChangeTheme = mmdpDocumentErrorBanner4;
        this.failToAddToWallet = mmdpDocumentErrorBanner5;
        this.notAllGuestsWereAbleToBeLoaded = mmdpDocumentErrorBanner6;
    }

    public static /* synthetic */ MmdpDocumentErrorBanners copy$default(MmdpDocumentErrorBanners mmdpDocumentErrorBanners, MmdpDocumentErrorBanner mmdpDocumentErrorBanner, MmdpDocumentErrorBanner mmdpDocumentErrorBanner2, MmdpDocumentErrorBanner mmdpDocumentErrorBanner3, MmdpDocumentErrorBanner mmdpDocumentErrorBanner4, MmdpDocumentErrorBanner mmdpDocumentErrorBanner5, MmdpDocumentErrorBanner mmdpDocumentErrorBanner6, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpDocumentErrorBanner = mmdpDocumentErrorBanners.weakOrNoInternetConnection;
        }
        if ((i & 2) != 0) {
            mmdpDocumentErrorBanner2 = mmdpDocumentErrorBanners.failToLoadAnything;
        }
        if ((i & 4) != 0) {
            mmdpDocumentErrorBanner3 = mmdpDocumentErrorBanners.noOneSelected;
        }
        if ((i & 8) != 0) {
            mmdpDocumentErrorBanner4 = mmdpDocumentErrorBanners.cantChangeTheme;
        }
        if ((i & 16) != 0) {
            mmdpDocumentErrorBanner5 = mmdpDocumentErrorBanners.failToAddToWallet;
        }
        if ((i & 32) != 0) {
            mmdpDocumentErrorBanner6 = mmdpDocumentErrorBanners.notAllGuestsWereAbleToBeLoaded;
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner7 = mmdpDocumentErrorBanner5;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner8 = mmdpDocumentErrorBanner6;
        return mmdpDocumentErrorBanners.copy(mmdpDocumentErrorBanner, mmdpDocumentErrorBanner2, mmdpDocumentErrorBanner3, mmdpDocumentErrorBanner4, mmdpDocumentErrorBanner7, mmdpDocumentErrorBanner8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpDocumentErrorBanner getWeakOrNoInternetConnection() {
        return this.weakOrNoInternetConnection;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpDocumentErrorBanner getFailToLoadAnything() {
        return this.failToLoadAnything;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpDocumentErrorBanner getNoOneSelected() {
        return this.noOneSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MmdpDocumentErrorBanner getCantChangeTheme() {
        return this.cantChangeTheme;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpDocumentErrorBanner getFailToAddToWallet() {
        return this.failToAddToWallet;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MmdpDocumentErrorBanner getNotAllGuestsWereAbleToBeLoaded() {
        return this.notAllGuestsWereAbleToBeLoaded;
    }

    @NotNull
    public final MmdpDocumentErrorBanners copy(@Nullable MmdpDocumentErrorBanner weakOrNoInternetConnection, @Nullable MmdpDocumentErrorBanner failToLoadAnything, @Nullable MmdpDocumentErrorBanner noOneSelected, @Nullable MmdpDocumentErrorBanner cantChangeTheme, @Nullable MmdpDocumentErrorBanner failToAddToWallet, @Nullable MmdpDocumentErrorBanner notAllGuestsWereAbleToBeLoaded) {
        return new MmdpDocumentErrorBanners(weakOrNoInternetConnection, failToLoadAnything, noOneSelected, cantChangeTheme, failToAddToWallet, notAllGuestsWereAbleToBeLoaded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentErrorBanners)) {
            return false;
        }
        MmdpDocumentErrorBanners mmdpDocumentErrorBanners = (MmdpDocumentErrorBanners) other;
        return Intrinsics.areEqual(this.weakOrNoInternetConnection, mmdpDocumentErrorBanners.weakOrNoInternetConnection) && Intrinsics.areEqual(this.failToLoadAnything, mmdpDocumentErrorBanners.failToLoadAnything) && Intrinsics.areEqual(this.noOneSelected, mmdpDocumentErrorBanners.noOneSelected) && Intrinsics.areEqual(this.cantChangeTheme, mmdpDocumentErrorBanners.cantChangeTheme) && Intrinsics.areEqual(this.failToAddToWallet, mmdpDocumentErrorBanners.failToAddToWallet) && Intrinsics.areEqual(this.notAllGuestsWereAbleToBeLoaded, mmdpDocumentErrorBanners.notAllGuestsWereAbleToBeLoaded);
    }

    @Nullable
    public final MmdpDocumentErrorBanner getCantChangeTheme() {
        return this.cantChangeTheme;
    }

    @Nullable
    public final MmdpDocumentErrorBanner getFailToAddToWallet() {
        return this.failToAddToWallet;
    }

    @Nullable
    public final MmdpDocumentErrorBanner getFailToLoadAnything() {
        return this.failToLoadAnything;
    }

    @Nullable
    public final MmdpDocumentErrorBanner getNoOneSelected() {
        return this.noOneSelected;
    }

    @Nullable
    public final MmdpDocumentErrorBanner getNotAllGuestsWereAbleToBeLoaded() {
        return this.notAllGuestsWereAbleToBeLoaded;
    }

    @Nullable
    public final MmdpDocumentErrorBanner getWeakOrNoInternetConnection() {
        return this.weakOrNoInternetConnection;
    }

    public int hashCode() {
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner = this.weakOrNoInternetConnection;
        int iHashCode = (mmdpDocumentErrorBanner == null ? 0 : mmdpDocumentErrorBanner.hashCode()) * 31;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner2 = this.failToLoadAnything;
        int iHashCode2 = (iHashCode + (mmdpDocumentErrorBanner2 == null ? 0 : mmdpDocumentErrorBanner2.hashCode())) * 31;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner3 = this.noOneSelected;
        int iHashCode3 = (iHashCode2 + (mmdpDocumentErrorBanner3 == null ? 0 : mmdpDocumentErrorBanner3.hashCode())) * 31;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner4 = this.cantChangeTheme;
        int iHashCode4 = (iHashCode3 + (mmdpDocumentErrorBanner4 == null ? 0 : mmdpDocumentErrorBanner4.hashCode())) * 31;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner5 = this.failToAddToWallet;
        int iHashCode5 = (iHashCode4 + (mmdpDocumentErrorBanner5 == null ? 0 : mmdpDocumentErrorBanner5.hashCode())) * 31;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner6 = this.notAllGuestsWereAbleToBeLoaded;
        return iHashCode5 + (mmdpDocumentErrorBanner6 != null ? mmdpDocumentErrorBanner6.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult failed;
        MmdpDocumentValidation.ValidationResult failed2;
        MmdpDocumentValidation.ValidationResult failed3;
        MmdpDocumentValidation.ValidationResult failed4;
        MmdpDocumentValidation.ValidationResult failed5;
        MmdpDocumentValidation.ValidationResult failed6;
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner = this.weakOrNoInternetConnection;
        if (mmdpDocumentErrorBanner == null || (failed = mmdpDocumentErrorBanner.isValid()) == null) {
            failed = new MmdpDocumentValidation.ValidationResult.Failed("weakOrNoInternetConnection");
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner2 = this.failToLoadAnything;
        if (mmdpDocumentErrorBanner2 == null || (failed2 = mmdpDocumentErrorBanner2.isValid()) == null) {
            failed2 = new MmdpDocumentValidation.ValidationResult.Failed("failToLoadAnything");
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner3 = this.noOneSelected;
        if (mmdpDocumentErrorBanner3 == null || (failed3 = mmdpDocumentErrorBanner3.isValid()) == null) {
            failed3 = new MmdpDocumentValidation.ValidationResult.Failed("noOneSelected");
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner4 = this.cantChangeTheme;
        if (mmdpDocumentErrorBanner4 == null || (failed4 = mmdpDocumentErrorBanner4.isValid()) == null) {
            failed4 = new MmdpDocumentValidation.ValidationResult.Failed("cantChangeTheme");
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner5 = this.failToAddToWallet;
        if (mmdpDocumentErrorBanner5 == null || (failed5 = mmdpDocumentErrorBanner5.isValid()) == null) {
            failed5 = new MmdpDocumentValidation.ValidationResult.Failed("failToAddToWallet");
        }
        MmdpDocumentErrorBanner mmdpDocumentErrorBanner6 = this.notAllGuestsWereAbleToBeLoaded;
        if (mmdpDocumentErrorBanner6 == null || (failed6 = mmdpDocumentErrorBanner6.isValid()) == null) {
            failed6 = new MmdpDocumentValidation.ValidationResult.Failed("notAllGuestsWereAbleToBeLoaded");
        }
        return failed.plus(failed2).plus(failed3).plus(failed4).plus(failed5).plus(failed6);
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentErrorBanners(weakOrNoInternetConnection=" + this.weakOrNoInternetConnection + ", failToLoadAnything=" + this.failToLoadAnything + ", noOneSelected=" + this.noOneSelected + ", cantChangeTheme=" + this.cantChangeTheme + ", failToAddToWallet=" + this.failToAddToWallet + ", notAllGuestsWereAbleToBeLoaded=" + this.notAllGuestsWereAbleToBeLoaded + ")";
    }
}
