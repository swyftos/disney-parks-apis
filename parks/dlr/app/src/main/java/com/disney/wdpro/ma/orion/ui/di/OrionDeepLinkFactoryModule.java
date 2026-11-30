package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkFactoryModule;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "provideOrionDeepLinkFactory$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "provideOrionDeepLinkFactory", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkFactoryModule$PamDeepLinkScheme;", "providesDeepLinkScheme$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkFactoryModule$PamDeepLinkScheme;", "providesDeepLinkScheme", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "deepLinkScheme", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "providePamDeepLinkFactory$orion_ui_release", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkFactoryModule$PamDeepLinkScheme;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "providePamDeepLinkFactory", "PamDeepLinkScheme", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeepLinkFactoryModule {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkFactoryModule$PamDeepLinkScheme;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MDX", "DLR", "SAMPLE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PamDeepLinkScheme {
        MDX("mdx"),
        DLR("dlr"),
        SAMPLE("sample");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PamDeepLinkScheme(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PamDeepLinkScheme> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @NotNull
    public final OrionExternalDeepLinkFactory provideOrionDeepLinkFactory$orion_ui_release(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData) {
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(cmsDynamicData, "cmsDynamicData");
        OrionExternalDeepLinkFactory orionExternalDeepLinkFactory = new OrionExternalDeepLinkFactory(crashHelper);
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (mapEmptyMap = orionCMSDocument.getExternalLinks()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        orionExternalDeepLinkFactory.init(mapEmptyMap);
        return orionExternalDeepLinkFactory;
    }

    @NotNull
    public final OrionPamDeepLinkFactory providePamDeepLinkFactory$orion_ui_release(@NotNull Context context, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull PamDeepLinkScheme deepLinkScheme, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(deepLinkScheme, "deepLinkScheme");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        OrionPamDeepLinkFactory orionPamDeepLinkFactory = new OrionPamDeepLinkFactory(context, crashHelper, orionInternalDeepLinks, deepLinkScheme.getValue(), pamFlowTypeRepository);
        orionPamDeepLinkFactory.init(MapsKt.mapOf(new Pair[]{TuplesKt.to("purchaseAll", "{scheme}://magicaccess/planning/purchase/all?onboardedGuestIds={onboardedGuestIds}&dateToSelect={dateToSelect}&parkId={parkId}&experienceId={experienceId}"), TuplesKt.to("purchasePass", "{scheme}://magicaccess/planning/purchase/pass?facilityId={facilityId}&dateToSelect={dateToSelect}&productId={productId}&onboardedGuestIds={onboardedGuestIds}"), TuplesKt.to("experienceSelection", "{scheme}://magicaccess/planning/experiences/selection?parkId={parkId}&facilityId={facilityId}&selectedDate={selectedDate}&onboardedGuestIds={onboardedGuestIds}"), TuplesKt.to("modifyProduct", "{scheme}://magicaccess/planning/modify/bundle/product?orderId={orderId}&orderItemId={orderItemId}"), TuplesKt.to("modifyExperience", "{scheme}://magicaccess/planning/modify/bundle/experience?planId={planId}"), TuplesKt.to("modifyPass", "{scheme}://magicaccess/planning/modify/singlepass?orderId={orderId}&orderItemId={orderItemId}&facilityId={facilityId}&selectedDate={selectedDate}"), TuplesKt.to("modifyExperience", "{scheme}://magicaccess/planning/modify/experience?planId={planId}?orderId={orderId}&orderItemId={orderItemId}&facilityId={facilityId}&selectedDate={selectedDate}&modifyType={modifyType}"), TuplesKt.to(OrionDeepLinkConstants.PAM_HUB, "{scheme}://magicaccess/planning/hub"), TuplesKt.to("premierPurchase", "{scheme}://magicaccess/planning/purchase/default?onboardedGuestIds={onboardedGuestIds}&dateToSelect={dateToSelect}"), TuplesKt.to("premierModify", "{scheme}://magicaccess/planning/modify/default?orderId={orderId}&orderItemId={orderItemId}"), TuplesKt.to("experienceTracker", "{scheme}://magicaccess/planning/tracker/default?selectedDate={selectedDate}&planId={planId}"), TuplesKt.to("premierRedeem", "{scheme}://magicaccess/redeem?id={id}")}));
        return orionPamDeepLinkFactory;
    }

    @NotNull
    public final PamDeepLinkScheme providesDeepLinkScheme$orion_ui_release(@NotNull MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return parkAppConfiguration.isWDW() ? PamDeepLinkScheme.MDX : PamDeepLinkScheme.DLR;
    }
}
