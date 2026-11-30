package com.disney.wdpro.mmdp.data.repositories.themes;

import android.graphics.Color;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAffiliation;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCard;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentMediaAsset;
import com.disney.wdpro.mmdp.data.dynamic_data.exception.MmdpThemeMappingException;
import com.disney.wdpro.mmdp.data.model.common.MmdpImageHolder;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeAsset;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n*\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u001c\u0010\u0017J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "assetUrlHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;", "visibleThemeConfiguration", "<init>", "(Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;)V", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAffiliation;", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeCategory;", "mapToCategories", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "mapToThemes", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAffiliation;)Ljava/util/List;", MmdpAnalyticsConstants.KEY_AFFILIATION, "", "refresh", "(Ljava/util/List;)V", "getCategories", "()Ljava/util/List;", "", "", "getCategoriesByAffiliations", "(Ljava/util/Set;)Ljava/util/List;", "getThemes", "themeId", "getThemeById", "(Ljava/lang/String;)Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;", "themeCategories", "Ljava/util/List;", "", "idToThemeMap", "Ljava/util/Map;", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpThemesCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpThemesCache.kt\ncom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1374#2:174\n1460#2,5:175\n1208#2,2:180\n1236#2,4:182\n774#2:186\n865#2,2:187\n1583#2,11:189\n1878#2,2:200\n774#2:202\n865#2,2:203\n1880#2:206\n1594#2:207\n1669#2,8:208\n1583#2,11:216\n1878#2,2:227\n1880#2:230\n1594#2:231\n1#3:205\n1#3:229\n*S KotlinDebug\n*F\n+ 1 MmdpThemesCache.kt\ncom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache\n*L\n52#1:174\n52#1:175,5\n53#1:180,2\n53#1:182,4\n65#1:186\n65#1:187,2\n80#1:189,11\n80#1:200,2\n87#1:202\n87#1:203,2\n80#1:206\n80#1:207\n101#1:208,8\n105#1:216,11\n105#1:227,2\n105#1:230\n105#1:231\n80#1:205\n105#1:229\n*E\n"})
public final class MmdpThemesCache {

    @NotNull
    private static final String AFFILIATION_CATEGORY_SEPARATOR = ".";

    @NotNull
    private final AssetUrlHelper assetUrlHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private volatile Map<String, MmdpPassTheme> idToThemeMap;

    @NotNull
    private volatile List<MmdpPassThemeCategory> themeCategories;

    @NotNull
    private final MmdpThemeVisibilityConfiguration visibleThemeConfiguration;

    public MmdpThemesCache(@NotNull AssetUrlHelper assetUrlHelper, @NotNull o oVar, @NotNull MmdpThemeVisibilityConfiguration mmdpThemeVisibilityConfiguration) {
        Intrinsics.checkNotNullParameter(assetUrlHelper, "assetUrlHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mmdpThemeVisibilityConfiguration, "visibleThemeConfiguration");
        this.assetUrlHelper = assetUrlHelper;
        this.crashHelper = oVar;
        this.visibleThemeConfiguration = mmdpThemeVisibilityConfiguration;
        this.themeCategories = CollectionsKt.emptyList();
        this.idToThemeMap = MapsKt.emptyMap();
    }

    private final List<MmdpPassThemeCategory> mapToCategories(List<MmdpDocumentAffiliation> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MmdpDocumentAffiliation mmdpDocumentAffiliation = (MmdpDocumentAffiliation) obj;
            String affiliation = mmdpDocumentAffiliation.getAffiliation();
            MmdpPassThemeCategory mmdpPassThemeCategory = null;
            if (affiliation != null) {
                MmdpAccessibilityText accessibilityText = MmdpAccessibilityText.INSTANCE.toAccessibilityText(mmdpDocumentAffiliation.getTitle(), mmdpDocumentAffiliation.getTitleAccessibility());
                List<MmdpPassTheme> listMapToThemes = mapToThemes(mmdpDocumentAffiliation);
                if (listMapToThemes != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listMapToThemes) {
                        if (((MmdpPassTheme) obj2).isVisible()) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        mmdpPassThemeCategory = null;
                    } else {
                        Boolean boolIsActive = mmdpDocumentAffiliation.isActive();
                        mmdpPassThemeCategory = new MmdpPassThemeCategory(affiliation, accessibilityText, i, arrayList2, boolIsActive != null ? boolIsActive.booleanValue() : false);
                    }
                }
            }
            if (mmdpPassThemeCategory != null) {
                arrayList.add(mmdpPassThemeCategory);
            }
            i = i2;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (hashSet.add(((MmdpPassThemeCategory) obj3).getAffiliationCategoryId())) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146 A[SYNTHETIC] */
    private final List<MmdpPassTheme> mapToThemes(MmdpDocumentAffiliation mmdpDocumentAffiliation) {
        Object obj;
        MmdpImageHolder mmdpImageHolder;
        MmdpPassThemeAsset mmdpPassThemeAsset;
        boolean zBooleanValue;
        List<MmdpDocumentCard> cards = mmdpDocumentAffiliation.getCards();
        if (cards == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj2 : cards) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MmdpDocumentCard mmdpDocumentCard = (MmdpDocumentCard) obj2;
            if (mmdpDocumentCard.getThemeId() != null) {
                String string = StringsKt.trim(mmdpDocumentCard.getThemeId()).toString();
                if (mmdpDocumentCard.getAnalyticsId() != null) {
                    String string2 = StringsKt.trim(mmdpDocumentCard.getAnalyticsId()).toString();
                    MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
                    String name = mmdpDocumentCard.getName();
                    MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(name != null ? StringsKt.trim(name).toString() : null, mmdpDocumentCard.getNameAccessibility());
                    try {
                        String barHexColor = mmdpDocumentCard.getBarHexColor();
                        int color = Color.parseColor(barHexColor != null ? StringsKt.trim(barHexColor).toString() : null);
                        List<MmdpDocumentMediaAsset> media = mmdpDocumentCard.getMedia();
                        if (media == null || media.isEmpty()) {
                            this.crashHelper.recordHandledException(new MmdpThemeMappingException(null, 1, null));
                        } else {
                            MmdpDocumentMediaAsset mmdpDocumentMediaAsset = (MmdpDocumentMediaAsset) CollectionsKt.first(mmdpDocumentCard.getMedia());
                            String type = mmdpDocumentMediaAsset.getType();
                            if (type != null) {
                                AssetUrlHelper assetUrlHelper = this.assetUrlHelper;
                                String urlTemplate = mmdpDocumentMediaAsset.getUrlTemplate();
                                mmdpImageHolder = new MmdpImageHolder(assetUrlHelper.modifyUrlBasedOnDPIAndType(urlTemplate != null ? StringsKt.trim(urlTemplate).toString() : null, type), null, null, 6, null);
                            } else {
                                AssetUrlHelper assetUrlHelper2 = this.assetUrlHelper;
                                String urlTemplate2 = mmdpDocumentMediaAsset.getUrlTemplate();
                                mmdpImageHolder = new MmdpImageHolder(AssetUrlHelper.modifyUrlBasedOnDPIAndType$default(assetUrlHelper2, urlTemplate2 != null ? StringsKt.trim(urlTemplate2).toString() : null, null, 2, null), null, null, 6, null);
                            }
                            MmdpPassThemeAsset mmdpPassThemeAsset2 = new MmdpPassThemeAsset(mmdpImageHolder, color);
                            boolean zIsVisible = this.visibleThemeConfiguration.isVisible(string);
                            Boolean boolIsActive = mmdpDocumentCard.isActive();
                            if (boolIsActive != null) {
                                mmdpPassThemeAsset = mmdpPassThemeAsset2;
                                zBooleanValue = boolIsActive.booleanValue();
                            } else {
                                mmdpPassThemeAsset = mmdpPassThemeAsset2;
                                zBooleanValue = false;
                            }
                            new MmdpPassTheme(string, string2, accessibilityText, i, mmdpPassThemeAsset, zIsVisible, zBooleanValue);
                            obj = r11;
                        }
                    } catch (Exception e) {
                        this.crashHelper.recordHandledException(new MmdpThemeMappingException(e.getMessage()));
                    }
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                    i = i2;
                } else {
                    this.crashHelper.recordHandledException(new MmdpThemeMappingException(null, 1, null));
                }
            } else {
                this.crashHelper.recordHandledException(new MmdpThemeMappingException(null, 1, null));
            }
            obj = null;
            if (obj != null) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public final List<MmdpPassThemeCategory> getCategories() {
        return this.themeCategories;
    }

    @NotNull
    public final List<MmdpPassThemeCategory> getCategoriesByAffiliations(@NotNull Set<String> affiliations) {
        Intrinsics.checkNotNullParameter(affiliations, MmdpAnalyticsConstants.KEY_AFFILIATION);
        List<MmdpPassThemeCategory> list = this.themeCategories;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (CollectionsKt.contains(affiliations, CollectionsKt.firstOrNull(StringsKt.split$default(((MmdpPassThemeCategory) obj).getAffiliationCategoryId(), new String[]{AFFILIATION_CATEGORY_SEPARATOR}, false, 0, 6, (Object) null)))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final MmdpPassTheme getThemeById(@NotNull String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        return this.idToThemeMap.get(themeId);
    }

    @NotNull
    public final List<MmdpPassTheme> getThemes() {
        return CollectionsKt.toList(this.idToThemeMap.values());
    }

    public final synchronized void refresh(@NotNull List<MmdpDocumentAffiliation> affiliations) {
        try {
            Intrinsics.checkNotNullParameter(affiliations, MmdpAnalyticsConstants.KEY_AFFILIATION);
            this.visibleThemeConfiguration.refresh();
            this.themeCategories = mapToCategories(affiliations);
            List<MmdpPassThemeCategory> list = this.themeCategories;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((MmdpPassThemeCategory) it.next()).getThemes());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj : arrayList) {
                linkedHashMap.put(((MmdpPassTheme) obj).getThemeId(), obj);
            }
            this.idToThemeMap = linkedHashMap;
        } catch (Throwable th) {
            throw th;
        }
    }
}
