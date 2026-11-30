package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarDefaultURLToMAAssetTransformerImpl;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAAvatarDefaultURLToMAAssetTransformerImpl implements MAAvatarURLToMAAssetTransformer {
    @Override // com.disney.wdpro.ma.support.avatar.MAAvatarURLToMAAssetTransformer
    @NotNull
    public MAAssetType invoke(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(url, Integer.valueOf(R.drawable.avatar_placeholder), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
    }
}
