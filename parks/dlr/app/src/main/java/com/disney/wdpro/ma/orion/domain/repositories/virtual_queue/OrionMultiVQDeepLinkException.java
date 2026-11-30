package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "displayType", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;", "groupingId", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;)V", "getDisplayType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;", "getGroupingId", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionMultiVQDeepLinkException extends Exception {

    @Nullable
    private final OrionVirtualQueueDisplayType displayType;

    @Nullable
    private final OrionVirtualQueueGroupingIdentifier groupingId;

    public OrionMultiVQDeepLinkException(@Nullable OrionVirtualQueueDisplayType orionVirtualQueueDisplayType, @Nullable OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier) {
        String value;
        OrionVirtualQueueGroupingIdentifierType type;
        String strName;
        String strName2;
        super(StringsKt.trimIndent(" Error building Multi VQ Deeplink:\n        displayType: " + ((orionVirtualQueueDisplayType == null || (strName2 = orionVirtualQueueDisplayType.name()) == null) ? "null display type" : strName2) + "\n        groupingId type: " + ((orionVirtualQueueGroupingIdentifier == null || (type = orionVirtualQueueGroupingIdentifier.getType()) == null || (strName = type.name()) == null) ? "null grouping id type" : strName) + "\n        groupingId value: " + ((orionVirtualQueueGroupingIdentifier == null || (value = orionVirtualQueueGroupingIdentifier.getValue()) == null) ? "null grouping id value" : value) + "\n    "));
        this.displayType = orionVirtualQueueDisplayType;
        this.groupingId = orionVirtualQueueGroupingIdentifier;
    }

    @Nullable
    public final OrionVirtualQueueDisplayType getDisplayType() {
        return this.displayType;
    }

    @Nullable
    public final OrionVirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }
}
