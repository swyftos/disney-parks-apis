package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVirtualQueueContentException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "contentId", "", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;)V", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionVirtualQueueContentException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionVirtualQueueContentException(@NotNull String str, @NotNull OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType) {
        super(StringsKt.trimIndent("\n        VQ Deeplink not found in DScribe:\n        contentId: " + str + "\n        type: " + orionVirtualQueueGroupingIdentifierType.name() + "\n    "));
        Intrinsics.checkNotNullParameter(str, "contentId");
        Intrinsics.checkNotNullParameter(orionVirtualQueueGroupingIdentifierType, EADetailsManagerImpl.TYPE);
    }
}
