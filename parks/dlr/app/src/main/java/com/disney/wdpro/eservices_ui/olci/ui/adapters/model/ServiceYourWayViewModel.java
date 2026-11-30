package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "", "haveReducedDailyHousekeeping", "", "giftCardValue", "", "additionalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "continueButtonText", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;Ljava/lang/String;)V", "getHaveReducedDailyHousekeeping", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGiftCardValue", "()Ljava/lang/String;", "getAdditionalInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "getContinueButtonText", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ServiceYourWayViewModel {
    public static final int $stable = 8;

    @Nullable
    private final AdditionalInfo additionalInfo;

    @Nullable
    private final String continueButtonText;

    @NotNull
    private final String giftCardValue;

    @Nullable
    private final Boolean haveReducedDailyHousekeeping;

    public ServiceYourWayViewModel(@Nullable Boolean bool, @NotNull String str, @Nullable AdditionalInfo additionalInfo, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "giftCardValue");
        this.haveReducedDailyHousekeeping = bool;
        this.giftCardValue = str;
        this.additionalInfo = additionalInfo;
        this.continueButtonText = str2;
    }

    public static /* synthetic */ ServiceYourWayViewModel copy$default(ServiceYourWayViewModel serviceYourWayViewModel, Boolean bool, String str, AdditionalInfo additionalInfo, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            bool = serviceYourWayViewModel.getHaveReducedDailyHousekeeping();
        }
        if ((i & 2) != 0) {
            str = serviceYourWayViewModel.getGiftCardValue();
        }
        if ((i & 4) != 0) {
            additionalInfo = serviceYourWayViewModel.getAdditionalInfo();
        }
        if ((i & 8) != 0) {
            str2 = serviceYourWayViewModel.getContinueButtonText();
        }
        return serviceYourWayViewModel.copy(bool, str, additionalInfo, str2);
    }

    @Nullable
    public final Boolean component1() {
        return getHaveReducedDailyHousekeeping();
    }

    @NotNull
    public final String component2() {
        return getGiftCardValue();
    }

    @Nullable
    public final AdditionalInfo component3() {
        return getAdditionalInfo();
    }

    @Nullable
    public final String component4() {
        return getContinueButtonText();
    }

    @NotNull
    public final ServiceYourWayViewModel copy(@Nullable Boolean haveReducedDailyHousekeeping, @NotNull String giftCardValue, @Nullable AdditionalInfo additionalInfo, @Nullable String continueButtonText) {
        Intrinsics.checkNotNullParameter(giftCardValue, "giftCardValue");
        return new ServiceYourWayViewModel(haveReducedDailyHousekeeping, giftCardValue, additionalInfo, continueButtonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceYourWayViewModel)) {
            return false;
        }
        ServiceYourWayViewModel serviceYourWayViewModel = (ServiceYourWayViewModel) other;
        return Intrinsics.areEqual(getHaveReducedDailyHousekeeping(), serviceYourWayViewModel.getHaveReducedDailyHousekeeping()) && Intrinsics.areEqual(getGiftCardValue(), serviceYourWayViewModel.getGiftCardValue()) && Intrinsics.areEqual(getAdditionalInfo(), serviceYourWayViewModel.getAdditionalInfo()) && Intrinsics.areEqual(getContinueButtonText(), serviceYourWayViewModel.getContinueButtonText());
    }

    @Nullable
    public AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    @Nullable
    public String getContinueButtonText() {
        return this.continueButtonText;
    }

    @NotNull
    public String getGiftCardValue() {
        return this.giftCardValue;
    }

    @Nullable
    public Boolean getHaveReducedDailyHousekeeping() {
        return this.haveReducedDailyHousekeeping;
    }

    public int hashCode() {
        return ((((((getHaveReducedDailyHousekeeping() == null ? 0 : getHaveReducedDailyHousekeeping().hashCode()) * 31) + getGiftCardValue().hashCode()) * 31) + (getAdditionalInfo() == null ? 0 : getAdditionalInfo().hashCode())) * 31) + (getContinueButtonText() != null ? getContinueButtonText().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServiceYourWayViewModel(haveReducedDailyHousekeeping=" + getHaveReducedDailyHousekeeping() + ", giftCardValue=" + getGiftCardValue() + ", additionalInfo=" + getAdditionalInfo() + ", continueButtonText=" + getContinueButtonText() + ")";
    }
}
