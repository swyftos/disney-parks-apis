package vq;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeCmsTextWithIcon;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lvq/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/b;", "Lwq/e;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "a", "(Lyr/b;)Lwq/e;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeCmsTextWithIconMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeCmsTextWithIconMapper.kt\ncom/disney/wdpro/hawkeye/cms/common/HawkeyeCmsTextWithIconMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class a implements ModelMapper<HawkeyeCmsTextWithIcon, HawkeyeTextWithIcon> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    @Inject
    public a(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeTextWithIcon map(@NotNull HawkeyeCmsTextWithIcon input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String assetId = input.getAssetId();
        MAAssetType mAAssetType = assetId != null ? this.assetCache.get(assetId) : null;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String text = input.getText();
        String textAccessibility = input.getTextAccessibility();
        if (textAccessibility == null || textAccessibility.length() <= 0) {
            textAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, textAccessibility);
        if (mAAssetType == null) {
            return null;
        }
        return new HawkeyeTextWithIcon(accessibilityText, mAAssetType);
    }
}
