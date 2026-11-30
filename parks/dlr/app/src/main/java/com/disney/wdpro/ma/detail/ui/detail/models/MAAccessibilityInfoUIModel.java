package com.disney.wdpro.ma.detail.ui.detail.models;

import com.disney.wdpro.ma.support.images.MAImageAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/models/MAAccessibilityInfoUIModel;", "", "peptasiaIcon", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "description", "", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Ljava/lang/String;)V", "getPeptasiaIcon", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "getDescription", "()Ljava/lang/String;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAAccessibilityInfoUIModel {

    @NotNull
    private final String description;

    @NotNull
    private final MAImageAssetType.MAPeptasiaIcon peptasiaIcon;

    public MAAccessibilityInfoUIModel(@NotNull MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mAPeptasiaIcon, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(str, "description");
        this.peptasiaIcon = mAPeptasiaIcon;
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final MAImageAssetType.MAPeptasiaIcon getPeptasiaIcon() {
        return this.peptasiaIcon;
    }
}
