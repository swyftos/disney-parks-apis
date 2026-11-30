package com.disney.wdpro.eservices_ui.resort.mvp.model;

import com.disney.wdpro.eservices_ui.resort.dto.FacilityDetails;
import com.disney.wdpro.eservices_ui.resort.dto.SponsorDetails;
import com.disney.wdpro.eservices_ui.resort.utils.ValidationUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bk\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010*\u001a\u00020+H\u0016J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u001d\u00102\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000fHÆ\u0003Jm\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000fHÆ\u0001J\u0013\u00104\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\nHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;", "", "facilities", "", "Lcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;", "sponsor", "Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;", "countdownEnabled", "", "arrivalDayMessage", "", "preArrivalDayMessage", "daysMessage", "disabledResorts", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "getSponsor", "()Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;", "setSponsor", "(Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;)V", "getCountdownEnabled", "()Z", "setCountdownEnabled", "(Z)V", "getArrivalDayMessage", "()Ljava/lang/String;", "setArrivalDayMessage", "(Ljava/lang/String;)V", "getPreArrivalDayMessage", "setPreArrivalDayMessage", "getDaysMessage", "setDaysMessage", "getDisabledResorts", "()Ljava/util/ArrayList;", "setDisabledResorts", "(Ljava/util/ArrayList;)V", "checkIsValid", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CountdownModel {

    @NotNull
    private String arrivalDayMessage;
    private boolean countdownEnabled;

    @Nullable
    private String daysMessage;

    @Nullable
    private ArrayList<String> disabledResorts;

    @NotNull
    private List<FacilityDetails> facilities;

    @NotNull
    private String preArrivalDayMessage;

    @Nullable
    private SponsorDetails sponsor;

    public CountdownModel() {
        this(null, null, false, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CountdownModel copy$default(CountdownModel countdownModel, List list, SponsorDetails sponsorDetails, boolean z, String str, String str2, String str3, ArrayList arrayList, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = countdownModel.getFacilities();
        }
        if ((i & 2) != 0) {
            sponsorDetails = countdownModel.getSponsor();
        }
        if ((i & 4) != 0) {
            z = countdownModel.getCountdownEnabled();
        }
        if ((i & 8) != 0) {
            str = countdownModel.getArrivalDayMessage();
        }
        if ((i & 16) != 0) {
            str2 = countdownModel.getPreArrivalDayMessage();
        }
        if ((i & 32) != 0) {
            str3 = countdownModel.getDaysMessage();
        }
        if ((i & 64) != 0) {
            arrayList = countdownModel.getDisabledResorts();
        }
        String str4 = str3;
        ArrayList arrayList2 = arrayList;
        String str5 = str2;
        boolean z2 = z;
        return countdownModel.copy(list, sponsorDetails, z2, str, str5, str4, arrayList2);
    }

    public void checkIsValid() {
        SponsorDetails sponsor = getSponsor();
        if (sponsor != null) {
            ValidationUtilsKt.validateNotNullValues(sponsor);
        }
        ValidationUtilsKt.checkNotNullValue(getArrivalDayMessage());
        getArrivalDayMessage().length();
        ValidationUtilsKt.checkNotNullValue(getPreArrivalDayMessage());
        getPreArrivalDayMessage().length();
    }

    @NotNull
    public final List<FacilityDetails> component1() {
        return getFacilities();
    }

    @Nullable
    public final SponsorDetails component2() {
        return getSponsor();
    }

    public final boolean component3() {
        return getCountdownEnabled();
    }

    @NotNull
    public final String component4() {
        return getArrivalDayMessage();
    }

    @NotNull
    public final String component5() {
        return getPreArrivalDayMessage();
    }

    @Nullable
    public final String component6() {
        return getDaysMessage();
    }

    @Nullable
    public final ArrayList<String> component7() {
        return getDisabledResorts();
    }

    @NotNull
    public final CountdownModel copy(@NotNull List<FacilityDetails> facilities, @Nullable SponsorDetails sponsor, boolean countdownEnabled, @NotNull String arrivalDayMessage, @NotNull String preArrivalDayMessage, @Nullable String daysMessage, @Nullable ArrayList<String> disabledResorts) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        Intrinsics.checkNotNullParameter(arrivalDayMessage, "arrivalDayMessage");
        Intrinsics.checkNotNullParameter(preArrivalDayMessage, "preArrivalDayMessage");
        return new CountdownModel(facilities, sponsor, countdownEnabled, arrivalDayMessage, preArrivalDayMessage, daysMessage, disabledResorts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownModel)) {
            return false;
        }
        CountdownModel countdownModel = (CountdownModel) other;
        return Intrinsics.areEqual(getFacilities(), countdownModel.getFacilities()) && Intrinsics.areEqual(getSponsor(), countdownModel.getSponsor()) && getCountdownEnabled() == countdownModel.getCountdownEnabled() && Intrinsics.areEqual(getArrivalDayMessage(), countdownModel.getArrivalDayMessage()) && Intrinsics.areEqual(getPreArrivalDayMessage(), countdownModel.getPreArrivalDayMessage()) && Intrinsics.areEqual(getDaysMessage(), countdownModel.getDaysMessage()) && Intrinsics.areEqual(getDisabledResorts(), countdownModel.getDisabledResorts());
    }

    @NotNull
    public String getArrivalDayMessage() {
        return this.arrivalDayMessage;
    }

    public boolean getCountdownEnabled() {
        return this.countdownEnabled;
    }

    @Nullable
    public String getDaysMessage() {
        return this.daysMessage;
    }

    @Nullable
    public ArrayList<String> getDisabledResorts() {
        return this.disabledResorts;
    }

    @NotNull
    public List<FacilityDetails> getFacilities() {
        return this.facilities;
    }

    @NotNull
    public String getPreArrivalDayMessage() {
        return this.preArrivalDayMessage;
    }

    @Nullable
    public SponsorDetails getSponsor() {
        return this.sponsor;
    }

    public int hashCode() {
        return (((((((((((getFacilities().hashCode() * 31) + (getSponsor() == null ? 0 : getSponsor().hashCode())) * 31) + Boolean.hashCode(getCountdownEnabled())) * 31) + getArrivalDayMessage().hashCode()) * 31) + getPreArrivalDayMessage().hashCode()) * 31) + (getDaysMessage() == null ? 0 : getDaysMessage().hashCode())) * 31) + (getDisabledResorts() != null ? getDisabledResorts().hashCode() : 0);
    }

    public void setArrivalDayMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.arrivalDayMessage = str;
    }

    public void setCountdownEnabled(boolean z) {
        this.countdownEnabled = z;
    }

    public void setDaysMessage(@Nullable String str) {
        this.daysMessage = str;
    }

    public void setDisabledResorts(@Nullable ArrayList<String> arrayList) {
        this.disabledResorts = arrayList;
    }

    public void setFacilities(@NotNull List<FacilityDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.facilities = list;
    }

    public void setPreArrivalDayMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preArrivalDayMessage = str;
    }

    public void setSponsor(@Nullable SponsorDetails sponsorDetails) {
        this.sponsor = sponsorDetails;
    }

    @NotNull
    public String toString() {
        return "CountdownModel(facilities=" + getFacilities() + ", sponsor=" + getSponsor() + ", countdownEnabled=" + getCountdownEnabled() + ", arrivalDayMessage=" + getArrivalDayMessage() + ", preArrivalDayMessage=" + getPreArrivalDayMessage() + ", daysMessage=" + getDaysMessage() + ", disabledResorts=" + getDisabledResorts() + ")";
    }

    public CountdownModel(@NotNull List<FacilityDetails> list, @Nullable SponsorDetails sponsorDetails, boolean z, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(list, "facilities");
        Intrinsics.checkNotNullParameter(str, "arrivalDayMessage");
        Intrinsics.checkNotNullParameter(str2, "preArrivalDayMessage");
        this.facilities = list;
        this.sponsor = sponsorDetails;
        this.countdownEnabled = z;
        this.arrivalDayMessage = str;
        this.preArrivalDayMessage = str2;
        this.daysMessage = str3;
        this.disabledResorts = arrayList;
    }

    public /* synthetic */ CountdownModel(List list, SponsorDetails sponsorDetails, boolean z, String str, String str2, String str3, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? null : sponsorDetails, (i & 4) != 0 ? false : z, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? new ArrayList() : arrayList);
    }
}
