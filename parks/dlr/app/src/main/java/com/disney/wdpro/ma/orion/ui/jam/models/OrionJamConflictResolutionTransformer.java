package com.disney.wdpro.ma.orion.ui.jam.models;

import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamResolutionType;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/models/OrionJamConflictResolutionTransformer;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionContent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionJamConflictResolutionTransformer {
    public static final int $stable = 0;

    @NotNull
    public final MAJamConflictResolution invoke(@NotNull OrionJamContent.OrionJamConflictResolutionContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        MAJamResolutionType mAJamResolutionType = new MAJamResolutionType(content) { // from class: com.disney.wdpro.ma.orion.ui.jam.models.OrionJamConflictResolutionTransformer.invoke.1
            private final String name;

            {
                this.name = content.getType().name();
            }

            public String getName() {
                return this.name;
            }
        };
        TextWithAccessibility ctaCopy = content.getCtaCopy();
        String ctaStyle = content.getCtaStyle();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = ctaStyle.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new MAJamConflictResolution(mAJamResolutionType, ctaCopy, MAHyperionButton.Style.valueOf(upperCase));
    }
}
