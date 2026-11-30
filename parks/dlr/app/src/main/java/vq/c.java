package vq;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import tq.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b¨\u0006\u0010"}, d2 = {"Lvq/c;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "unavailable", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "defaultLottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "defaultMoreMediaOptionsAssetType", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    @NotNull
    private static final MAAssetType.MAImageAsset unavailable = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, new MAColorType.MAHexColor("#306CCF"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MALottieAsset.MALocalLottieAsset defaultLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(d.band_animation, MAAssetType.MAVideoLoopMode.ONCE);

    @NotNull
    private static final MAAssetType.MAImageAsset defaultMoreMediaOptionsAssetType = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue313", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    private c() {
    }

    @NotNull
    public final MAAssetType.MALottieAsset.MALocalLottieAsset a() {
        return defaultLottieAsset;
    }

    @NotNull
    public final MAAssetType.MAImageAsset b() {
        return defaultMoreMediaOptionsAssetType;
    }

    @NotNull
    public final MAAssetType.MAImageAsset c() {
        return unavailable;
    }
}
