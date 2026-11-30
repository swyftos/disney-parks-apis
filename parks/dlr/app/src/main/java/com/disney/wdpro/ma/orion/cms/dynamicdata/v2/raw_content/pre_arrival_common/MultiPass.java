package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JQ\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/MultiPass;", "", "ViewExperienceCta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "experienceMessage", "productTitle", "", "", "selectTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Ljava/util/Map;Ljava/util/Map;)V", "getViewExperienceCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getExperienceMessage", "getProductTitle", "()Ljava/util/Map;", "getSelectTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPass {

    @Nullable
    private final Container ViewExperienceCta;

    @Nullable
    private final Container experienceMessage;

    @Nullable
    private final Map<String, Container> productTitle;

    @Nullable
    private final Map<String, Container> selectTitle;

    public MultiPass(@Nullable Container container, @Nullable Container container2, @Nullable Map<String, Container> map, @Nullable Map<String, Container> map2) {
        this.ViewExperienceCta = container;
        this.experienceMessage = container2;
        this.productTitle = map;
        this.selectTitle = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPass copy$default(MultiPass multiPass, Container container, Container container2, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            container = multiPass.ViewExperienceCta;
        }
        if ((i & 2) != 0) {
            container2 = multiPass.experienceMessage;
        }
        if ((i & 4) != 0) {
            map = multiPass.productTitle;
        }
        if ((i & 8) != 0) {
            map2 = multiPass.selectTitle;
        }
        return multiPass.copy(container, container2, map, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Container getViewExperienceCta() {
        return this.ViewExperienceCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Container getExperienceMessage() {
        return this.experienceMessage;
    }

    @Nullable
    public final Map<String, Container> component3() {
        return this.productTitle;
    }

    @Nullable
    public final Map<String, Container> component4() {
        return this.selectTitle;
    }

    @NotNull
    public final MultiPass copy(@Nullable Container ViewExperienceCta, @Nullable Container experienceMessage, @Nullable Map<String, Container> productTitle, @Nullable Map<String, Container> selectTitle) {
        return new MultiPass(ViewExperienceCta, experienceMessage, productTitle, selectTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPass)) {
            return false;
        }
        MultiPass multiPass = (MultiPass) other;
        return Intrinsics.areEqual(this.ViewExperienceCta, multiPass.ViewExperienceCta) && Intrinsics.areEqual(this.experienceMessage, multiPass.experienceMessage) && Intrinsics.areEqual(this.productTitle, multiPass.productTitle) && Intrinsics.areEqual(this.selectTitle, multiPass.selectTitle);
    }

    @Nullable
    public final Container getExperienceMessage() {
        return this.experienceMessage;
    }

    @Nullable
    public final Map<String, Container> getProductTitle() {
        return this.productTitle;
    }

    @Nullable
    public final Map<String, Container> getSelectTitle() {
        return this.selectTitle;
    }

    @Nullable
    public final Container getViewExperienceCta() {
        return this.ViewExperienceCta;
    }

    public int hashCode() {
        Container container = this.ViewExperienceCta;
        int iHashCode = (container == null ? 0 : container.hashCode()) * 31;
        Container container2 = this.experienceMessage;
        int iHashCode2 = (iHashCode + (container2 == null ? 0 : container2.hashCode())) * 31;
        Map<String, Container> map = this.productTitle;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Container> map2 = this.selectTitle;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiPass(ViewExperienceCta=" + this.ViewExperienceCta + ", experienceMessage=" + this.experienceMessage + ", productTitle=" + this.productTitle + ", selectTitle=" + this.selectTitle + ")";
    }
}
