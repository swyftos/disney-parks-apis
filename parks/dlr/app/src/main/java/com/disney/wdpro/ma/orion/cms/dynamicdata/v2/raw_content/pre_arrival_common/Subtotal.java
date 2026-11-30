package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Subtotal;", "", "collapsed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "expanded", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;)V", "getCollapsed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getExpanded", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Subtotal {

    @Nullable
    private final Container collapsed;

    @Nullable
    private final Container expanded;

    public Subtotal(@Nullable Container container, @Nullable Container container2) {
        this.collapsed = container;
        this.expanded = container2;
    }

    public static /* synthetic */ Subtotal copy$default(Subtotal subtotal, Container container, Container container2, int i, Object obj) {
        if ((i & 1) != 0) {
            container = subtotal.collapsed;
        }
        if ((i & 2) != 0) {
            container2 = subtotal.expanded;
        }
        return subtotal.copy(container, container2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Container getCollapsed() {
        return this.collapsed;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Container getExpanded() {
        return this.expanded;
    }

    @NotNull
    public final Subtotal copy(@Nullable Container collapsed, @Nullable Container expanded) {
        return new Subtotal(collapsed, expanded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Subtotal)) {
            return false;
        }
        Subtotal subtotal = (Subtotal) other;
        return Intrinsics.areEqual(this.collapsed, subtotal.collapsed) && Intrinsics.areEqual(this.expanded, subtotal.expanded);
    }

    @Nullable
    public final Container getCollapsed() {
        return this.collapsed;
    }

    @Nullable
    public final Container getExpanded() {
        return this.expanded;
    }

    public int hashCode() {
        Container container = this.collapsed;
        int iHashCode = (container == null ? 0 : container.hashCode()) * 31;
        Container container2 = this.expanded;
        return iHashCode + (container2 != null ? container2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Subtotal(collapsed=" + this.collapsed + ", expanded=" + this.expanded + ")";
    }
}
