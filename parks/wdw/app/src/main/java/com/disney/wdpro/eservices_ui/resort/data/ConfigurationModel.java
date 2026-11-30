package com.disney.wdpro.eservices_ui.resort.data;

import com.disney.wdpro.eservices_ui.resort.dto.FacilityDetails;
import com.disney.wdpro.eservices_ui.resort.dto.SponsorDetails;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u001c\b\u0001\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u001d\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000fHÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\b\u001a\u00020\t2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u001c\b\u0003\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/data/ConfigurationModel;", "", "countdownEnabled", "", "arrivalDayMessage", "", "preArrivalDayMessage", "daysMessage", "sponsor", "Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;", "facilities", "", "Lcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;", "disabledResort", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;Ljava/util/List;Ljava/util/ArrayList;)V", "getCountdownEnabled", "()Z", "getArrivalDayMessage", "()Ljava/lang/String;", "getPreArrivalDayMessage", "getDaysMessage", "getSponsor", "()Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;", "getFacilities", "()Ljava/util/List;", "getDisabledResort", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ConfigurationModel {

    @NotNull
    private final String arrivalDayMessage;
    private final boolean countdownEnabled;

    @Nullable
    private final String daysMessage;

    @Nullable
    private final ArrayList<String> disabledResort;

    @NotNull
    private final List<FacilityDetails> facilities;

    @NotNull
    private final String preArrivalDayMessage;

    @NotNull
    private final SponsorDetails sponsor;

    @JsonCreator
    public ConfigurationModel(@JsonProperty("countdownEnabled") boolean z, @JsonProperty("arrivalDayMessage") @NotNull String str, @JsonProperty("preArrivalDayMessage") @NotNull String str2, @JsonProperty("daysMessage") @Nullable String str3, @JsonProperty("sponsor") @NotNull SponsorDetails sponsorDetails, @JsonProperty("facilities") @NotNull List<FacilityDetails> list, @JsonProperty("disabledResort") @Nullable ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(str, "arrivalDayMessage");
        Intrinsics.checkNotNullParameter(str2, "preArrivalDayMessage");
        Intrinsics.checkNotNullParameter(sponsorDetails, "sponsor");
        Intrinsics.checkNotNullParameter(list, "facilities");
        this.countdownEnabled = z;
        this.arrivalDayMessage = str;
        this.preArrivalDayMessage = str2;
        this.daysMessage = str3;
        this.sponsor = sponsorDetails;
        this.facilities = list;
        this.disabledResort = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigurationModel copy$default(ConfigurationModel configurationModel, boolean z, String str, String str2, String str3, SponsorDetails sponsorDetails, List list, ArrayList arrayList, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            z = configurationModel.getCountdownEnabled();
        }
        if ((i & 2) != 0) {
            str = configurationModel.getArrivalDayMessage();
        }
        if ((i & 4) != 0) {
            str2 = configurationModel.getPreArrivalDayMessage();
        }
        if ((i & 8) != 0) {
            str3 = configurationModel.getDaysMessage();
        }
        if ((i & 16) != 0) {
            sponsorDetails = configurationModel.getSponsor();
        }
        if ((i & 32) != 0) {
            list = configurationModel.getFacilities();
        }
        if ((i & 64) != 0) {
            arrayList = configurationModel.getDisabledResort();
        }
        List list2 = list;
        ArrayList arrayList2 = arrayList;
        SponsorDetails sponsorDetails2 = sponsorDetails;
        String str4 = str2;
        return configurationModel.copy(z, str, str4, str3, sponsorDetails2, list2, arrayList2);
    }

    public final boolean component1() {
        return getCountdownEnabled();
    }

    @NotNull
    public final String component2() {
        return getArrivalDayMessage();
    }

    @NotNull
    public final String component3() {
        return getPreArrivalDayMessage();
    }

    @Nullable
    public final String component4() {
        return getDaysMessage();
    }

    @NotNull
    public final SponsorDetails component5() {
        return getSponsor();
    }

    @NotNull
    public final List<FacilityDetails> component6() {
        return getFacilities();
    }

    @Nullable
    public final ArrayList<String> component7() {
        return getDisabledResort();
    }

    @NotNull
    public final ConfigurationModel copy(@JsonProperty("countdownEnabled") boolean countdownEnabled, @JsonProperty("arrivalDayMessage") @NotNull String arrivalDayMessage, @JsonProperty("preArrivalDayMessage") @NotNull String preArrivalDayMessage, @JsonProperty("daysMessage") @Nullable String daysMessage, @JsonProperty("sponsor") @NotNull SponsorDetails sponsor, @JsonProperty("facilities") @NotNull List<FacilityDetails> facilities, @JsonProperty("disabledResort") @Nullable ArrayList<String> disabledResort) {
        Intrinsics.checkNotNullParameter(arrivalDayMessage, "arrivalDayMessage");
        Intrinsics.checkNotNullParameter(preArrivalDayMessage, "preArrivalDayMessage");
        Intrinsics.checkNotNullParameter(sponsor, "sponsor");
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        return new ConfigurationModel(countdownEnabled, arrivalDayMessage, preArrivalDayMessage, daysMessage, sponsor, facilities, disabledResort);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigurationModel)) {
            return false;
        }
        ConfigurationModel configurationModel = (ConfigurationModel) other;
        return getCountdownEnabled() == configurationModel.getCountdownEnabled() && Intrinsics.areEqual(getArrivalDayMessage(), configurationModel.getArrivalDayMessage()) && Intrinsics.areEqual(getPreArrivalDayMessage(), configurationModel.getPreArrivalDayMessage()) && Intrinsics.areEqual(getDaysMessage(), configurationModel.getDaysMessage()) && Intrinsics.areEqual(getSponsor(), configurationModel.getSponsor()) && Intrinsics.areEqual(getFacilities(), configurationModel.getFacilities()) && Intrinsics.areEqual(getDisabledResort(), configurationModel.getDisabledResort());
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
    public ArrayList<String> getDisabledResort() {
        return this.disabledResort;
    }

    @NotNull
    public List<FacilityDetails> getFacilities() {
        return this.facilities;
    }

    @NotNull
    public String getPreArrivalDayMessage() {
        return this.preArrivalDayMessage;
    }

    @NotNull
    public SponsorDetails getSponsor() {
        return this.sponsor;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(getCountdownEnabled()) * 31) + getArrivalDayMessage().hashCode()) * 31) + getPreArrivalDayMessage().hashCode()) * 31) + (getDaysMessage() == null ? 0 : getDaysMessage().hashCode())) * 31) + getSponsor().hashCode()) * 31) + getFacilities().hashCode()) * 31) + (getDisabledResort() != null ? getDisabledResort().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigurationModel(countdownEnabled=" + getCountdownEnabled() + ", arrivalDayMessage=" + getArrivalDayMessage() + ", preArrivalDayMessage=" + getPreArrivalDayMessage() + ", daysMessage=" + getDaysMessage() + ", sponsor=" + getSponsor() + ", facilities=" + getFacilities() + ", disabledResort=" + getDisabledResort() + ")";
    }

    public /* synthetic */ ConfigurationModel(boolean z, String str, String str2, String str3, SponsorDetails sponsorDetails, List list, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, (i & 8) != 0 ? null : str3, sponsorDetails, (i & 32) != 0 ? CollectionsKt.emptyList() : list, arrayList);
    }
}
