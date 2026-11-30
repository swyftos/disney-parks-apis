package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonScreenContent;", "", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionGeneralLoaderContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionGeneralLoaderContent;)V", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionGeneralLoaderContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCommonScreenContent {

    @NotNull
    private final OrionGeneralLoaderContent loader;

    public OrionCommonScreenContent(@NotNull OrionGeneralLoaderContent orionGeneralLoaderContent) {
        Intrinsics.checkNotNullParameter(orionGeneralLoaderContent, "loader");
        this.loader = orionGeneralLoaderContent;
    }

    public static /* synthetic */ OrionCommonScreenContent copy$default(OrionCommonScreenContent orionCommonScreenContent, OrionGeneralLoaderContent orionGeneralLoaderContent, int i, Object obj) {
        if ((i & 1) != 0) {
            orionGeneralLoaderContent = orionCommonScreenContent.loader;
        }
        return orionCommonScreenContent.copy(orionGeneralLoaderContent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionGeneralLoaderContent getLoader() {
        return this.loader;
    }

    @NotNull
    public final OrionCommonScreenContent copy(@NotNull OrionGeneralLoaderContent loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        return new OrionCommonScreenContent(loader);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionCommonScreenContent) && Intrinsics.areEqual(this.loader, ((OrionCommonScreenContent) other).loader);
    }

    @NotNull
    public final OrionGeneralLoaderContent getLoader() {
        return this.loader;
    }

    public int hashCode() {
        return this.loader.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCommonScreenContent(loader=" + this.loader + ")";
    }
}
