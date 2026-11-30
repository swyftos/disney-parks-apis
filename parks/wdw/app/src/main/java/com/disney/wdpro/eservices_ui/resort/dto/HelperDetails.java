package com.disney.wdpro.eservices_ui.resort.dto;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/HelperDetails;", "Ljava/io/Serializable;", "branding", "Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;", "links", "", "Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "nextStep", "Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;)V", "getBranding", "()Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;", "getLinks", "()Ljava/util/List;", "getNextStep", "()Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class HelperDetails implements Serializable {

    @Nullable
    private final Branding branding;

    @Nullable
    private final List<Link> links;

    @Nullable
    private final NextStep nextStep;

    public HelperDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HelperDetails copy$default(HelperDetails helperDetails, Branding branding, List list, NextStep nextStep, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            branding = helperDetails.getBranding();
        }
        if ((i & 2) != 0) {
            list = helperDetails.getLinks();
        }
        if ((i & 4) != 0) {
            nextStep = helperDetails.getNextStep();
        }
        return helperDetails.copy(branding, list, nextStep);
    }

    @Nullable
    public final Branding component1() {
        return getBranding();
    }

    @Nullable
    public final List<Link> component2() {
        return getLinks();
    }

    @Nullable
    public final NextStep component3() {
        return getNextStep();
    }

    @NotNull
    public final HelperDetails copy(@Nullable Branding branding, @Nullable List<? extends Link> links, @Nullable NextStep nextStep) {
        return new HelperDetails(branding, links, nextStep);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperDetails)) {
            return false;
        }
        HelperDetails helperDetails = (HelperDetails) other;
        return Intrinsics.areEqual(getBranding(), helperDetails.getBranding()) && Intrinsics.areEqual(getLinks(), helperDetails.getLinks()) && Intrinsics.areEqual(getNextStep(), helperDetails.getNextStep());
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

    public int hashCode() {
        return ((((getBranding() == null ? 0 : getBranding().hashCode()) * 31) + (getLinks() == null ? 0 : getLinks().hashCode())) * 31) + (getNextStep() != null ? getNextStep().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HelperDetails(branding=" + getBranding() + ", links=" + getLinks() + ", nextStep=" + getNextStep() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HelperDetails(@Nullable Branding branding, @Nullable List<? extends Link> list, @Nullable NextStep nextStep) {
        this.branding = branding;
        this.links = list;
        this.nextStep = nextStep;
    }

    public /* synthetic */ HelperDetails(Branding branding, List list, NextStep nextStep, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : branding, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : nextStep);
    }
}
