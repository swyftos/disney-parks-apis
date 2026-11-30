package com.disney.wdpro.ma.orion.cms.dynamicdata.plans;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionCmsPlanTypeKey;", "", "<init>", "()V", OrionCmsPlanTypeKey.DINING, "", OrionCmsPlanTypeKey.SHOW, OrionCmsPlanTypeKey.ATTRACTION, OrionCmsPlanTypeKey.ACTIVITY, OrionCmsPlanTypeKey.OTHER, OrionCmsPlanTypeKey.UNKNOWN, "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCmsPlanTypeKey {

    @NotNull
    public static final String ACTIVITY = "ACTIVITY";

    @NotNull
    public static final String ATTRACTION = "ATTRACTION";

    @NotNull
    public static final String DINING = "DINING";

    @NotNull
    public static final OrionCmsPlanTypeKey INSTANCE = new OrionCmsPlanTypeKey();

    @NotNull
    public static final String OTHER = "OTHER";

    @NotNull
    public static final String SHOW = "SHOW";

    @NotNull
    public static final String UNKNOWN = "UNKNOWN";

    private OrionCmsPlanTypeKey() {
    }
}
