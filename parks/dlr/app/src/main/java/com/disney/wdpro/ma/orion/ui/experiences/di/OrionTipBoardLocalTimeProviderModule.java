package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardLocalTimeProvider;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionTipBoardLocalTimeProviderModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardLocalTimeProvider;", "provideTipBoardLocalTimeProvider$orion_ui_release", "(Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardLocalTimeProvider;", "provideTipBoardLocalTimeProvider", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardLocalTimeProviderModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionTipBoardLocalTimeProvider provideTipBoardLocalTimeProvider$orion_ui_release(@NotNull final x time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return new OrionTipBoardLocalTimeProvider() { // from class: com.disney.wdpro.ma.orion.ui.experiences.di.OrionTipBoardLocalTimeProviderModule$provideTipBoardLocalTimeProvider$1
            @Override // com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardLocalTimeProvider
            public LocalTime getCurrentTime() {
                LocalTime localTime = TimeExtensionsKt.toLocalDateTime(time).toLocalTime();
                Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
                return localTime;
            }
        };
    }
}
