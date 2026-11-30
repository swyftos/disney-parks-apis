package com.disney.wdpro.eservices_ui.resort.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003JU\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u000eHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "Ljava/io/Serializable;", "showDTRHub", "", "welcomeMoment", "Lcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;", "branding", "Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;", "links", "", "Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "nextStep", "Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;", "olciEligibilityStatus", "", "<init>", "(ZLcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;Ljava/lang/String;)V", "getShowDTRHub", "()Z", "getWelcomeMoment", "()Lcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;", "getBranding", "()Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;", "getLinks", "()Ljava/util/List;", "getNextStep", "()Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;", "getOlciEligibilityStatus", "()Ljava/lang/String;", "isEmpty", "isValidRequiredData", "isWelcomeMomentActive", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDTRDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTRDetails.kt\ncom/disney/wdpro/eservices_ui/resort/dto/DTRDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1869#2,2:102\n1#3:104\n*S KotlinDebug\n*F\n+ 1 DTRDetails.kt\ncom/disney/wdpro/eservices_ui/resort/dto/DTRDetails\n*L\n26#1:102,2\n*E\n"})
public /* data */ class DTRDetails implements Serializable {

    @SerializedName("dtrBranding")
    @Nullable
    private final Branding branding;

    @SerializedName("ancillaryLinks")
    @Nullable
    private final List<Link> links;

    @SerializedName("dtrNextStep")
    @Nullable
    private final NextStep nextStep;

    @SerializedName("olciEligibility")
    @Nullable
    private final String olciEligibilityStatus;
    private final boolean showDTRHub;

    @Nullable
    private final WelcomeMoment welcomeMoment;

    @JvmOverloads
    public DTRDetails() {
        this(false, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DTRDetails copy$default(DTRDetails dTRDetails, boolean z, WelcomeMoment welcomeMoment, Branding branding, List list, NextStep nextStep, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            z = dTRDetails.getShowDTRHub();
        }
        if ((i & 2) != 0) {
            welcomeMoment = dTRDetails.getWelcomeMoment();
        }
        if ((i & 4) != 0) {
            branding = dTRDetails.getBranding();
        }
        if ((i & 8) != 0) {
            list = dTRDetails.getLinks();
        }
        if ((i & 16) != 0) {
            nextStep = dTRDetails.getNextStep();
        }
        if ((i & 32) != 0) {
            str = dTRDetails.getOlciEligibilityStatus();
        }
        NextStep nextStep2 = nextStep;
        String str2 = str;
        return dTRDetails.copy(z, welcomeMoment, branding, list, nextStep2, str2);
    }

    public final boolean component1() {
        return getShowDTRHub();
    }

    @Nullable
    public final WelcomeMoment component2() {
        return getWelcomeMoment();
    }

    @Nullable
    public final Branding component3() {
        return getBranding();
    }

    @Nullable
    public final List<Link> component4() {
        return getLinks();
    }

    @Nullable
    public final NextStep component5() {
        return getNextStep();
    }

    @Nullable
    public final String component6() {
        return getOlciEligibilityStatus();
    }

    @NotNull
    public final DTRDetails copy(boolean showDTRHub, @Nullable WelcomeMoment welcomeMoment, @Nullable Branding branding, @Nullable List<? extends Link> links, @Nullable NextStep nextStep, @Nullable String olciEligibilityStatus) {
        return new DTRDetails(showDTRHub, welcomeMoment, branding, links, nextStep, olciEligibilityStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DTRDetails)) {
            return false;
        }
        DTRDetails dTRDetails = (DTRDetails) other;
        return getShowDTRHub() == dTRDetails.getShowDTRHub() && Intrinsics.areEqual(getWelcomeMoment(), dTRDetails.getWelcomeMoment()) && Intrinsics.areEqual(getBranding(), dTRDetails.getBranding()) && Intrinsics.areEqual(getLinks(), dTRDetails.getLinks()) && Intrinsics.areEqual(getNextStep(), dTRDetails.getNextStep()) && Intrinsics.areEqual(getOlciEligibilityStatus(), dTRDetails.getOlciEligibilityStatus());
    }

    @Nullable
    public Branding getBranding() {
        return this.branding;
    }

    @Nullable
    public List<Link> getLinks() {
        return this.links;
    }

    @Nullable
    public NextStep getNextStep() {
        return this.nextStep;
    }

    @Nullable
    public String getOlciEligibilityStatus() {
        return this.olciEligibilityStatus;
    }

    public boolean getShowDTRHub() {
        return this.showDTRHub;
    }

    @Nullable
    public WelcomeMoment getWelcomeMoment() {
        return this.welcomeMoment;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(getShowDTRHub()) * 31) + (getWelcomeMoment() == null ? 0 : getWelcomeMoment().hashCode())) * 31) + (getBranding() == null ? 0 : getBranding().hashCode())) * 31) + (getLinks() == null ? 0 : getLinks().hashCode())) * 31) + (getNextStep() == null ? 0 : getNextStep().hashCode())) * 31) + (getOlciEligibilityStatus() != null ? getOlciEligibilityStatus().hashCode() : 0);
    }

    public boolean isEmpty() {
        return getWelcomeMoment() == null && getBranding() == null && getLinks() == null && getNextStep() == null;
    }

    public boolean isValidRequiredData() {
        boolean z;
        WelcomeMoment welcomeMoment = getWelcomeMoment();
        Boolean boolValueOf = welcomeMoment != null ? Boolean.valueOf(welcomeMoment.isValidRequiredData()) : null;
        Branding branding = getBranding();
        Boolean boolValueOf2 = branding != null ? Boolean.valueOf(branding.isValidRequiredData()) : null;
        NextStep nextStep = getNextStep();
        Boolean boolValueOf3 = nextStep != null ? Boolean.valueOf(nextStep.isValidRequiredData()) : null;
        List<Link> links = getLinks();
        if (links != null) {
            Iterator<T> it = links.iterator();
            loop0: while (true) {
                z = true;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    Link link = (Link) it.next();
                    if (!z || !link.isValidRequiredData()) {
                        z = false;
                    }
                }
            }
        } else {
            z = false;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        Boolean bool = Boolean.TRUE;
        return Intrinsics.areEqual(boolValueOf2, bool) && Intrinsics.areEqual(boolValueOf3, bool) && z;
    }

    public boolean isWelcomeMomentActive() {
        if (getWelcomeMoment() == null) {
            return false;
        }
        WelcomeMoment welcomeMoment = getWelcomeMoment();
        Intrinsics.checkNotNull(welcomeMoment);
        return welcomeMoment.isValidRequiredData();
    }

    @NotNull
    public String toString() {
        return "DTRDetails(showDTRHub=" + getShowDTRHub() + ", welcomeMoment=" + getWelcomeMoment() + ", branding=" + getBranding() + ", links=" + getLinks() + ", nextStep=" + getNextStep() + ", olciEligibilityStatus=" + getOlciEligibilityStatus() + ")";
    }

    @JvmOverloads
    public DTRDetails(boolean z) {
        this(z, null, null, null, null, null, 62, null);
    }

    @JvmOverloads
    public DTRDetails(boolean z, @Nullable WelcomeMoment welcomeMoment) {
        this(z, welcomeMoment, null, null, null, null, 60, null);
    }

    @JvmOverloads
    public DTRDetails(boolean z, @Nullable WelcomeMoment welcomeMoment, @Nullable Branding branding) {
        this(z, welcomeMoment, branding, null, null, null, 56, null);
    }

    @JvmOverloads
    public DTRDetails(boolean z, @Nullable WelcomeMoment welcomeMoment, @Nullable Branding branding, @Nullable List<? extends Link> list) {
        this(z, welcomeMoment, branding, list, null, null, 48, null);
    }

    @JvmOverloads
    public DTRDetails(boolean z, @Nullable WelcomeMoment welcomeMoment, @Nullable Branding branding, @Nullable List<? extends Link> list, @Nullable NextStep nextStep) {
        this(z, welcomeMoment, branding, list, nextStep, null, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DTRDetails(boolean z, @Nullable WelcomeMoment welcomeMoment, @Nullable Branding branding, @Nullable List<? extends Link> list, @Nullable NextStep nextStep, @Nullable String str) {
        this.showDTRHub = z;
        this.welcomeMoment = welcomeMoment;
        this.branding = branding;
        this.links = list;
        this.nextStep = nextStep;
        this.olciEligibilityStatus = str;
    }

    public /* synthetic */ DTRDetails(boolean z, WelcomeMoment welcomeMoment, Branding branding, List list, NextStep nextStep, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : welcomeMoment, (i & 4) != 0 ? null : branding, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : nextStep, (i & 32) != 0 ? null : str);
    }
}
