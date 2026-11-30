package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeListener;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAffiliation;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import java.util.List;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\b\tJ,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0017\u0010\f\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u000e0\rH\u0001¢\u0006\u0002\b\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0001¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/di/MmdpDynamicDataNotifiersModule;", "", "<init>", "()V", "provideDynamicDataThemeCacheNotifier", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeListener;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "themeCache", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "provideDynamicDataThemeCacheNotifier$mmdp_data_release", "provideCMSDynamicDataChangeNotifier", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "changeListeners", "", "Lkotlin/jvm/JvmSuppressWildcards;", "provideCMSDynamicDataChangeNotifier$mmdp_data_release", "provideConfigDynamicDataChangeNotifier", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "provideConfigDynamicDataChangeNotifier$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDynamicDataNotifiersModule {
    @Singleton
    @NotNull
    public final MmdpDynamicDataChangeNotifier<MmdpCMSDocument> provideCMSDynamicDataChangeNotifier$mmdp_data_release(@NotNull Set<MmdpDynamicDataChangeListener<MmdpCMSDocument>> changeListeners) {
        Intrinsics.checkNotNullParameter(changeListeners, "changeListeners");
        return new MmdpCMSDynamicDataChangeNotifier(changeListeners);
    }

    @Singleton
    @NotNull
    public final MmdpDynamicDataChangeNotifier<MmdpConfigDocument> provideConfigDynamicDataChangeNotifier$mmdp_data_release() {
        final Set setEmptySet = SetsKt.emptySet();
        return new MmdpDynamicDataChangeNotifier<MmdpConfigDocument>(setEmptySet) { // from class: com.disney.wdpro.mmdp.data.dynamic_data.di.MmdpDynamicDataNotifiersModule$provideConfigDynamicDataChangeNotifier$1
        };
    }

    @Singleton
    @NotNull
    public final MmdpDynamicDataChangeListener<MmdpCMSDocument> provideDynamicDataThemeCacheNotifier$mmdp_data_release(@NotNull final MmdpThemesCache themeCache) {
        Intrinsics.checkNotNullParameter(themeCache, "themeCache");
        return new MmdpDynamicDataChangeListener<MmdpCMSDocument>() { // from class: com.disney.wdpro.mmdp.data.dynamic_data.di.MmdpDynamicDataNotifiersModule$provideDynamicDataThemeCacheNotifier$1
            @Override // com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeListener
            public void onRefresh(MmdpCMSDocument document) {
                Intrinsics.checkNotNullParameter(document, "document");
                List<MmdpDocumentAffiliation> affiliations = document.getAffiliations();
                if (affiliations == null) {
                    return;
                }
                themeCache.refresh(affiliations);
            }
        };
    }
}
