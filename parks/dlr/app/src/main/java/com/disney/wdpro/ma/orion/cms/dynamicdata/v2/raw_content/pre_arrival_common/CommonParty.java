package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonParty;", "", "additionalTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "fnfTitle", "notEligibleTitle", "selectAll", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;)V", "getAdditionalTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getFnfTitle", "getNotEligibleTitle", "getSelectAll", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CommonParty {

    @Nullable
    private final Container additionalTitle;

    @Nullable
    private final Container fnfTitle;

    @Nullable
    private final Container notEligibleTitle;

    @Nullable
    private final Container selectAll;

    public CommonParty(@Nullable Container container, @Nullable Container container2, @Nullable Container container3, @Nullable Container container4) {
        this.additionalTitle = container;
        this.fnfTitle = container2;
        this.notEligibleTitle = container3;
        this.selectAll = container4;
    }

    public static /* synthetic */ CommonParty copy$default(CommonParty commonParty, Container container, Container container2, Container container3, Container container4, int i, Object obj) {
        if ((i & 1) != 0) {
            container = commonParty.additionalTitle;
        }
        if ((i & 2) != 0) {
            container2 = commonParty.fnfTitle;
        }
        if ((i & 4) != 0) {
            container3 = commonParty.notEligibleTitle;
        }
        if ((i & 8) != 0) {
            container4 = commonParty.selectAll;
        }
        return commonParty.copy(container, container2, container3, container4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Container getAdditionalTitle() {
        return this.additionalTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Container getFnfTitle() {
        return this.fnfTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Container getNotEligibleTitle() {
        return this.notEligibleTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Container getSelectAll() {
        return this.selectAll;
    }

    @NotNull
    public final CommonParty copy(@Nullable Container additionalTitle, @Nullable Container fnfTitle, @Nullable Container notEligibleTitle, @Nullable Container selectAll) {
        return new CommonParty(additionalTitle, fnfTitle, notEligibleTitle, selectAll);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonParty)) {
            return false;
        }
        CommonParty commonParty = (CommonParty) other;
        return Intrinsics.areEqual(this.additionalTitle, commonParty.additionalTitle) && Intrinsics.areEqual(this.fnfTitle, commonParty.fnfTitle) && Intrinsics.areEqual(this.notEligibleTitle, commonParty.notEligibleTitle) && Intrinsics.areEqual(this.selectAll, commonParty.selectAll);
    }

    @Nullable
    public final Container getAdditionalTitle() {
        return this.additionalTitle;
    }

    @Nullable
    public final Container getFnfTitle() {
        return this.fnfTitle;
    }

    @Nullable
    public final Container getNotEligibleTitle() {
        return this.notEligibleTitle;
    }

    @Nullable
    public final Container getSelectAll() {
        return this.selectAll;
    }

    public int hashCode() {
        Container container = this.additionalTitle;
        int iHashCode = (container == null ? 0 : container.hashCode()) * 31;
        Container container2 = this.fnfTitle;
        int iHashCode2 = (iHashCode + (container2 == null ? 0 : container2.hashCode())) * 31;
        Container container3 = this.notEligibleTitle;
        int iHashCode3 = (iHashCode2 + (container3 == null ? 0 : container3.hashCode())) * 31;
        Container container4 = this.selectAll;
        return iHashCode3 + (container4 != null ? container4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommonParty(additionalTitle=" + this.additionalTitle + ", fnfTitle=" + this.fnfTitle + ", notEligibleTitle=" + this.notEligibleTitle + ", selectAll=" + this.selectAll + ")";
    }
}
