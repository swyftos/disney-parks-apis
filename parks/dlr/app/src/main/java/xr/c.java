package xr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yr.HawkeyeRawProductMenuContent;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00170\u000e2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxr/c;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/y;", "Lxr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lyr/y$c;", "pin", "Lxr/b$d;", "d", "(Lyr/y$c;)Lxr/b$d;", StringUtils.EMPTY, StringUtils.EMPTY, "Lyr/y$b;", "mediaTypes", "Lxr/b$b;", "c", "(Ljava/util/Map;)Ljava/util/Map;", "Lyr/y$a;", "mediaStates", "Lxr/b$c;", "b", "input", "a", "(Lyr/y;)Lxr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMediaTypeMenuContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaTypeMenuContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/media_menu/HawkeyeMediaTypeMenuContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,60:1\n1#2:61\n126#3:62\n153#3,3:63\n126#3:66\n153#3,3:67\n*S KotlinDebug\n*F\n+ 1 HawkeyeMediaTypeMenuContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/media_menu/HawkeyeMediaTypeMenuContentMapper\n*L\n39#1:62\n39#1:63,3\n50#1:66\n50#1:67,3\n*E\n"})
public final class c implements ModelMapper<HawkeyeRawProductMenuContent, HawkeyeMediaTypeMenuContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    public c(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    private final Map<String, HawkeyeMediaTypeMenuContent.HawkeyeContentMenuMediaState> b(Map<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaState> mediaStates) {
        MAAssetType mAAssetTypeC;
        ArrayList arrayList = new ArrayList(mediaStates.size());
        for (Map.Entry<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaState> entry : mediaStates.entrySet()) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(entry.getValue().getDescriptionText(), entry.getValue().getDescriptionTextAccessibility());
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(entry.getValue().getCtaText(), entry.getValue().getCtaAccessibility());
            String assetId = entry.getValue().getAssetId();
            if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                mAAssetTypeC = vq.c.INSTANCE.c();
            }
            arrayList.add(TuplesKt.to(entry.getKey(), new HawkeyeMediaTypeMenuContent.HawkeyeContentMenuMediaState(accessibilityText, accessibilityText2, mAAssetTypeC)));
        }
        return MapsKt.toMap(arrayList);
    }

    private final Map<String, HawkeyeMediaTypeMenuContent.HawkeyeContentMediaType> c(Map<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaType> mediaTypes) {
        Map<String, HawkeyeMediaTypeMenuContent.HawkeyeContentMenuMediaState> mapEmptyMap;
        ArrayList arrayList = new ArrayList(mediaTypes.size());
        for (Map.Entry<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaType> entry : mediaTypes.entrySet()) {
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(entry.getValue().getTitle(), entry.getValue().getTitleAccessibility());
            String itemId = entry.getValue().getItemId();
            if (itemId == null) {
                itemId = StringUtils.EMPTY;
            }
            Map<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaState> mapB = entry.getValue().b();
            if (mapB == null || (mapEmptyMap = b(mapB)) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            arrayList.add(TuplesKt.to(entry.getKey(), new HawkeyeMediaTypeMenuContent.HawkeyeContentMediaType(itemId, mapEmptyMap, accessibilityText)));
        }
        return MapsKt.toMap(arrayList);
    }

    private final HawkeyeMediaTypeMenuContent.HawkeyePinContent d(HawkeyeRawProductMenuContent.HawkeyeRawPinMenuItemContent pin) {
        String itemId;
        MAAssetType mAAssetTypeC;
        String assetId;
        if (pin == null || (itemId = pin.getItemId()) == null) {
            itemId = StringUtils.EMPTY;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(pin != null ? pin.getTitle() : null, pin != null ? pin.getTitleAccessibility() : null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(pin != null ? pin.getCtaText() : null, pin != null ? pin.getCtaTextAccessibility() : null);
        if (pin == null || (assetId = pin.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new HawkeyeMediaTypeMenuContent.HawkeyePinContent(itemId, accessibilityText, accessibilityText2, mAAssetTypeC);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeMediaTypeMenuContent map(@NotNull HawkeyeRawProductMenuContent input) {
        Map<String, HawkeyeMediaTypeMenuContent.HawkeyeContentMediaType> mapEmptyMap;
        Intrinsics.checkNotNullParameter(input, "input");
        String guestNameAccessibility = input.getGuestNameAccessibility();
        if (guestNameAccessibility == null) {
            guestNameAccessibility = StringUtils.EMPTY;
        }
        Map<String, HawkeyeRawProductMenuContent.HawkeyeRawMenuMediaType> mapB = input.b();
        if (mapB == null || (mapEmptyMap = c(mapB)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new HawkeyeMediaTypeMenuContent(guestNameAccessibility, mapEmptyMap, d(input.getPIN()));
    }
}
