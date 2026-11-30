package com.disney.wdpro.ma.orion.ui.common.models;

import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toElapsedTimeMessage", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionFullScreenLoaderConfigKt {
    @Nullable
    public static final MALoaderLayout.ElapsedTimeMessage toElapsedTimeMessage(@NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
        Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "<this>");
        if (orionFullScreenLoaderConfig.getElapsedLoadingMessage() == null || orionFullScreenLoaderConfig.getElapsedLoadingMessageThresholdInSeconds() == null) {
            return null;
        }
        return new MALoaderLayout.ElapsedTimeMessage(orionFullScreenLoaderConfig.getElapsedLoadingMessageThresholdInSeconds().longValue(), orionFullScreenLoaderConfig.getElapsedLoadingMessage());
    }
}
