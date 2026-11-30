package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_conflicts_messages;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/di/pre_arrival_conflicts_messages/OrionPreArrivalConflictMessageDynamicDataModule;", "", "<init>", "()V", "provideDynamicPreArrivalConflictMessageDocumentId", "", "channel", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "provideDynamicPreArrivalConflictMessageDocumentIdSlug", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPreArrivalConflictMessageDynamicDataModule {
    @OrionDynamicDataScope
    @OrionPreArrivalConflictMessageDocumentId
    @NotNull
    public final String provideDynamicPreArrivalConflictMessageDocumentId(@NotNull OrionCouchbaseChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel.getCompleteName() + ".prearrival-conflicts-messages";
    }

    @OrionDynamicDataScope
    @OrionPreArrivalConflictMessageDocumentIdSlug
    @NotNull
    public final String provideDynamicPreArrivalConflictMessageDocumentIdSlug() {
        return "prearrival-conflicts-messages";
    }
}
