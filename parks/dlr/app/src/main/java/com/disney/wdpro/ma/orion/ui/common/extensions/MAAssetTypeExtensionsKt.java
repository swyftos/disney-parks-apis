package com.disney.wdpro.ma.orion.ui.common.extensions;

import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getAvatarConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "usesAdmissionTypeIcons", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAAssetTypeExtensionsKt {
    @NotNull
    public static final MAImageConfig getAvatarConfig(@NotNull MAAssetType mAAssetType, boolean z) {
        Intrinsics.checkNotNullParameter(mAAssetType, "<this>");
        return z ? new MAImageConfig(mAAssetType, R.dimen.orion_guest_admission_icon_size, 0, 4, (DefaultConstructorMarker) null) : new MAImageConfig(mAAssetType, R.dimen.orion_guest_avatar_icon_size, 0, 4, (DefaultConstructorMarker) null);
    }
}
