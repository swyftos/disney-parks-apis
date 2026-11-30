package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006'"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;", "", "title", "", "primaryButtonText", "headerText", "footerText", "errors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeError;", "dvcArrivalTimeRange", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "nonDvcArrivalTimeRange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeError;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonText", "getHeaderText", "getFooterText", "getErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeError;", "getDvcArrivalTimeRange", "()Ljava/util/List;", "getNonDvcArrivalTimeRange", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalTimeDetailCopies {
    public static final int $stable = 8;

    @Nullable
    private final List<ArrivalTimeRange> dvcArrivalTimeRange;

    @Nullable
    private final ArrivalTimeError errors;

    @Nullable
    private final String footerText;

    @Nullable
    private final String headerText;

    @Nullable
    private final List<ArrivalTimeRange> nonDvcArrivalTimeRange;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String title;

    public ArrivalTimeDetailCopies(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable ArrivalTimeError arrivalTimeError, @Nullable List<ArrivalTimeRange> list, @Nullable List<ArrivalTimeRange> list2) {
        this.title = str;
        this.primaryButtonText = str2;
        this.headerText = str3;
        this.footerText = str4;
        this.errors = arrivalTimeError;
        this.dvcArrivalTimeRange = list;
        this.nonDvcArrivalTimeRange = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrivalTimeDetailCopies copy$default(ArrivalTimeDetailCopies arrivalTimeDetailCopies, String str, String str2, String str3, String str4, ArrivalTimeError arrivalTimeError, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arrivalTimeDetailCopies.title;
        }
        if ((i & 2) != 0) {
            str2 = arrivalTimeDetailCopies.primaryButtonText;
        }
        if ((i & 4) != 0) {
            str3 = arrivalTimeDetailCopies.headerText;
        }
        if ((i & 8) != 0) {
            str4 = arrivalTimeDetailCopies.footerText;
        }
        if ((i & 16) != 0) {
            arrivalTimeError = arrivalTimeDetailCopies.errors;
        }
        if ((i & 32) != 0) {
            list = arrivalTimeDetailCopies.dvcArrivalTimeRange;
        }
        if ((i & 64) != 0) {
            list2 = arrivalTimeDetailCopies.nonDvcArrivalTimeRange;
        }
        List list3 = list;
        List list4 = list2;
        ArrivalTimeError arrivalTimeError2 = arrivalTimeError;
        String str5 = str3;
        return arrivalTimeDetailCopies.copy(str, str2, str5, str4, arrivalTimeError2, list3, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ArrivalTimeError getErrors() {
        return this.errors;
    }

    @Nullable
    public final List<ArrivalTimeRange> component6() {
        return this.dvcArrivalTimeRange;
    }

    @Nullable
    public final List<ArrivalTimeRange> component7() {
        return this.nonDvcArrivalTimeRange;
    }

    @NotNull
    public final ArrivalTimeDetailCopies copy(@Nullable String title, @Nullable String primaryButtonText, @Nullable String headerText, @Nullable String footerText, @Nullable ArrivalTimeError errors, @Nullable List<ArrivalTimeRange> dvcArrivalTimeRange, @Nullable List<ArrivalTimeRange> nonDvcArrivalTimeRange) {
        return new ArrivalTimeDetailCopies(title, primaryButtonText, headerText, footerText, errors, dvcArrivalTimeRange, nonDvcArrivalTimeRange);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalTimeDetailCopies)) {
            return false;
        }
        ArrivalTimeDetailCopies arrivalTimeDetailCopies = (ArrivalTimeDetailCopies) other;
        return Intrinsics.areEqual(this.title, arrivalTimeDetailCopies.title) && Intrinsics.areEqual(this.primaryButtonText, arrivalTimeDetailCopies.primaryButtonText) && Intrinsics.areEqual(this.headerText, arrivalTimeDetailCopies.headerText) && Intrinsics.areEqual(this.footerText, arrivalTimeDetailCopies.footerText) && Intrinsics.areEqual(this.errors, arrivalTimeDetailCopies.errors) && Intrinsics.areEqual(this.dvcArrivalTimeRange, arrivalTimeDetailCopies.dvcArrivalTimeRange) && Intrinsics.areEqual(this.nonDvcArrivalTimeRange, arrivalTimeDetailCopies.nonDvcArrivalTimeRange);
    }

    @Nullable
    public final List<ArrivalTimeRange> getDvcArrivalTimeRange() {
        return this.dvcArrivalTimeRange;
    }

    @Nullable
    public final ArrivalTimeError getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getFooterText() {
        return this.footerText;
    }

    @Nullable
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    public final List<ArrivalTimeRange> getNonDvcArrivalTimeRange() {
        return this.nonDvcArrivalTimeRange;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primaryButtonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.footerText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ArrivalTimeError arrivalTimeError = this.errors;
        int iHashCode5 = (iHashCode4 + (arrivalTimeError == null ? 0 : arrivalTimeError.hashCode())) * 31;
        List<ArrivalTimeRange> list = this.dvcArrivalTimeRange;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<ArrivalTimeRange> list2 = this.nonDvcArrivalTimeRange;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArrivalTimeDetailCopies(title=" + this.title + ", primaryButtonText=" + this.primaryButtonText + ", headerText=" + this.headerText + ", footerText=" + this.footerText + ", errors=" + this.errors + ", dvcArrivalTimeRange=" + this.dvcArrivalTimeRange + ", nonDvcArrivalTimeRange=" + this.nonDvcArrivalTimeRange + ")";
    }
}
