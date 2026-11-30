package rr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ir.HawkeyeManageScreenContent;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yq.c;
import yr.l;
import yr.s;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0017"}, d2 = {"Lrr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/s;", "Lir/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", StringUtils.EMPTY, StringUtils.EMPTY, "Lyr/s$b;", "medias", "Lir/a$b;", "b", "(Ljava/util/Map;)Ljava/util/Map;", "input", "a", "(Lyr/s;)Lir/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/mapper/HawkeyeManageScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,48:1\n1#2:49\n126#3:50\n153#3,3:51\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/mapper/HawkeyeManageScreenContentMapper\n*L\n38#1:50\n38#1:51,3\n*E\n"})
public final class a implements ModelMapper<s, HawkeyeManageScreenContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final c externalDeeplinkCache;

    @Inject
    public a(@NotNull MAAssetCache<l> mAAssetCache, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.assetCache = mAAssetCache;
        this.externalDeeplinkCache = cVar;
    }

    private final Map<String, HawkeyeManageScreenContent.HawkeyeMediaTypeCtaContent> b(Map<String, s.HawkeyeRawTabBarTypeContent> medias) {
        ArrayList arrayList = new ArrayList(medias.size());
        for (Map.Entry<String, s.HawkeyeRawTabBarTypeContent> entry : medias.entrySet()) {
            String lottieAssetUrl = entry.getValue().getLottieAssetUrl();
            String title = entry.getValue().getTitle();
            String str = StringUtils.EMPTY;
            if (title == null) {
                title = StringUtils.EMPTY;
            }
            String titleAccessibility = entry.getValue().getTitleAccessibility();
            if (titleAccessibility != null) {
                str = titleAccessibility;
            }
            arrayList.add(TuplesKt.to(entry.getKey(), new HawkeyeManageScreenContent.HawkeyeMediaTypeCtaContent(lottieAssetUrl, title, str)));
        }
        return MapsKt.toMap(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeManageScreenContent map(@NotNull s input) {
        String linkButtonAccessibility;
        MAAssetType mAAssetTypeC;
        Map<String, HawkeyeManageScreenContent.HawkeyeMediaTypeCtaContent> mapEmptyMap;
        String ctaDeeplinkId;
        String assetID;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        s.HawkeyeRawHeaderLinkCtaType linkCtaType = input.getLinkCtaType();
        if (linkCtaType == null || (linkButtonAccessibility = linkCtaType.getLinkButtonAccessibility()) == null) {
            linkButtonAccessibility = StringUtils.EMPTY;
        }
        s.HawkeyeRawHeaderLinkCtaType linkCtaType2 = input.getLinkCtaType();
        if (linkCtaType2 == null || (assetID = linkCtaType2.getAssetID()) == null || (mAAssetTypeC = this.assetCache.get(assetID)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        s.HawkeyeRawHeaderLinkCtaType linkCtaType3 = input.getLinkCtaType();
        HawkeyeManageScreenContent.NavBarLinkCta navBarLinkCta = new HawkeyeManageScreenContent.NavBarLinkCta(linkButtonAccessibility, mAAssetTypeC, (linkCtaType3 == null || (ctaDeeplinkId = linkCtaType3.getCtaDeeplinkId()) == null) ? null : this.externalDeeplinkCache.a(ctaDeeplinkId));
        String selectedGuestAccessibility = input.getSelectedGuestAccessibility();
        String str = selectedGuestAccessibility == null ? StringUtils.EMPTY : selectedGuestAccessibility;
        String unselectedGuestAccessibility = input.getUnselectedGuestAccessibility();
        String str2 = unselectedGuestAccessibility == null ? StringUtils.EMPTY : unselectedGuestAccessibility;
        String selectedTabAccessibility = input.getSelectedTabAccessibility();
        String str3 = selectedTabAccessibility == null ? StringUtils.EMPTY : selectedTabAccessibility;
        String unselectedTabAccessibility = input.getUnselectedTabAccessibility();
        String str4 = unselectedTabAccessibility == null ? StringUtils.EMPTY : unselectedTabAccessibility;
        Map<String, s.HawkeyeRawTabBarTypeContent> mapF = input.f();
        if (mapF == null || (mapEmptyMap = b(mapF)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new HawkeyeManageScreenContent(accessibilityText, navBarLinkCta, str, str2, str3, str4, mapEmptyMap);
    }
}
