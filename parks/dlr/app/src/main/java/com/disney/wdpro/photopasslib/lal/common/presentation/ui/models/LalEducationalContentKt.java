package com.disney.wdpro.photopasslib.lal.common.presentation.ui.models;

import com.disney.wdpro.photopass.services.dto.CBModalContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"map", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;", "Lcom/disney/wdpro/photopass/services/dto/CBModalContent;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LalEducationalContentKt {
    @Nullable
    public static final LalEducationalContent map(@NotNull CBModalContent cBModalContent) {
        Intrinsics.checkNotNullParameter(cBModalContent, "<this>");
        String componentType = cBModalContent.getComponentType();
        if (componentType != null) {
            return new LalEducationalContent(componentType, cBModalContent.getColor(), cBModalContent.getText(), cBModalContent.getSrc(), cBModalContent.getAccessibility());
        }
        return null;
    }
}
