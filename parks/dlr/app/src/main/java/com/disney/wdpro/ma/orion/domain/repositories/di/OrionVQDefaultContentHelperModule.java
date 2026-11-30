package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionVQDefaultContentHelperModule;", "", "<init>", "()V", "provideVQContentDefaults", "Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionVQDefaultContentHelperModule$OrionVQContentDefaults;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "OrionVQContentDefaults", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQDefaultContentHelperModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQDefaultContentHelperModule.kt\ncom/disney/wdpro/ma/orion/domain/repositories/di/OrionVQDefaultContentHelperModule\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n463#2:84\n413#2:85\n1252#3,4:86\n*S KotlinDebug\n*F\n+ 1 OrionVQDefaultContentHelperModule.kt\ncom/disney/wdpro/ma/orion/domain/repositories/di/OrionVQDefaultContentHelperModule\n*L\n28#1:84\n28#1:85\n28#1:86,4\n*E\n"})
public final class OrionVQDefaultContentHelperModule {

    @NotNull
    private static final String VQ_CDL_KEY = "completionDeepLink";

    @NotNull
    private static final String VQ_CDL_VAL = "{completionDeepLink}";

    @NotNull
    private static final Map<OrionVirtualQueueGroupingIdentifierType, String> VQ_DEFAULT_DEEPLINK_MAP;

    @NotNull
    private static final String VQ_DEFAULT_GROUP_NAME = "Group {groupName}";

    @NotNull
    public static final String VQ_GROUPING_LINK_PREFIX = "vqGroupingLink_";

    @NotNull
    private static final String VQ_HUB = "hub";

    @NotNull
    private static final String VQ_HUB_ID = "hubId";

    @NotNull
    private static final String VQ_IS_ANON = "isAnonymous";

    @NotNull
    private static final String VQ_IS_PPP_ENABLED_KEY = "isPlanningPartyPreselectionEnabled";

    @NotNull
    private static final String VQ_IS_PPP_ENABLED_VAL = "{isPlanningPartyPreselectionEnabled}";

    @NotNull
    private static final String VQ_JOIN_QUEUE = "joinqueue";

    @NotNull
    private static final String VQ_NO = "NO";

    @NotNull
    private static final String VQ_PARK_ID = "parkId";

    @NotNull
    private static final String VQ_PARK_PREFIX = "{parkPrefix}";

    @NotNull
    private static final String VQ_PARK_PREFIX_DLR = "dlr";

    @NotNull
    private static final String VQ_PARK_PREFIX_WDW = "wdw";

    @NotNull
    private static final String VQ_PMI = "{primaryGroupingIdentifier}";

    @NotNull
    private static final String VQ_QUEUE_ID = "queueId";

    @NotNull
    private static final String VQ_VQ = "virtualqueue";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionVQDefaultContentHelperModule$OrionVQContentDefaults;", "", "groupName", "", "deepLinkMap", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getGroupName", "()Ljava/lang/String;", "getDeepLinkMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionVQContentDefaults {

        @NotNull
        private final Map<OrionVirtualQueueGroupingIdentifierType, String> deepLinkMap;

        @NotNull
        private final String groupName;

        public OrionVQContentDefaults(@NotNull String str, @NotNull Map<OrionVirtualQueueGroupingIdentifierType, String> map) {
            Intrinsics.checkNotNullParameter(str, "groupName");
            Intrinsics.checkNotNullParameter(map, "deepLinkMap");
            this.groupName = str;
            this.deepLinkMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionVQContentDefaults copy$default(OrionVQContentDefaults orionVQContentDefaults, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionVQContentDefaults.groupName;
            }
            if ((i & 2) != 0) {
                map = orionVQContentDefaults.deepLinkMap;
            }
            return orionVQContentDefaults.copy(str, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupName() {
            return this.groupName;
        }

        @NotNull
        public final Map<OrionVirtualQueueGroupingIdentifierType, String> component2() {
            return this.deepLinkMap;
        }

        @NotNull
        public final OrionVQContentDefaults copy(@NotNull String groupName, @NotNull Map<OrionVirtualQueueGroupingIdentifierType, String> deepLinkMap) {
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(deepLinkMap, "deepLinkMap");
            return new OrionVQContentDefaults(groupName, deepLinkMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionVQContentDefaults)) {
                return false;
            }
            OrionVQContentDefaults orionVQContentDefaults = (OrionVQContentDefaults) other;
            return Intrinsics.areEqual(this.groupName, orionVQContentDefaults.groupName) && Intrinsics.areEqual(this.deepLinkMap, orionVQContentDefaults.deepLinkMap);
        }

        @NotNull
        public final Map<OrionVirtualQueueGroupingIdentifierType, String> getDeepLinkMap() {
            return this.deepLinkMap;
        }

        @NotNull
        public final String getGroupName() {
            return this.groupName;
        }

        public int hashCode() {
            return (this.groupName.hashCode() * 31) + this.deepLinkMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionVQContentDefaults(groupName=" + this.groupName + ", deepLinkMap=" + this.deepLinkMap + ")";
        }
    }

    static {
        OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType = OrionVirtualQueueGroupingIdentifierType.HUB;
        k0.c cVarC = new k0.c().n(VQ_PARK_PREFIX).f(VQ_VQ).b(VQ_HUB).c(VQ_HUB_ID, VQ_PMI).c(VQ_CDL_KEY, VQ_CDL_VAL);
        Intrinsics.checkNotNullExpressionValue(cVarC, "appendQueryParameter(...)");
        Pair pair = TuplesKt.to(orionVirtualQueueGroupingIdentifierType, OrionVQDefaultContentHelperModuleKt.buildDecodedString(cVarC));
        OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType2 = OrionVirtualQueueGroupingIdentifierType.MULTIPLE;
        k0.c cVarC2 = new k0.c().n(VQ_PARK_PREFIX).f(VQ_VQ).b(VQ_JOIN_QUEUE).c(VQ_PARK_ID, VQ_PMI).c(VQ_CDL_KEY, VQ_CDL_VAL);
        Intrinsics.checkNotNullExpressionValue(cVarC2, "appendQueryParameter(...)");
        Pair pair2 = TuplesKt.to(orionVirtualQueueGroupingIdentifierType2, OrionVQDefaultContentHelperModuleKt.buildDecodedString(cVarC2));
        OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType3 = OrionVirtualQueueGroupingIdentifierType.SINGLE;
        k0.c cVarC3 = new k0.c().n(VQ_PARK_PREFIX).f(VQ_VQ).b(VQ_JOIN_QUEUE).c(VQ_QUEUE_ID, VQ_PMI).c(VQ_IS_ANON, VQ_NO).c(VQ_IS_PPP_ENABLED_KEY, VQ_IS_PPP_ENABLED_VAL).c(VQ_CDL_KEY, VQ_CDL_VAL);
        Intrinsics.checkNotNullExpressionValue(cVarC3, "appendQueryParameter(...)");
        VQ_DEFAULT_DEEPLINK_MAP = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(orionVirtualQueueGroupingIdentifierType3, OrionVQDefaultContentHelperModuleKt.buildDecodedString(cVarC3))});
    }

    @NotNull
    public final OrionVQContentDefaults provideVQContentDefaults(@NotNull MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String str = parkAppConfiguration.isWDW() ? VQ_PARK_PREFIX_WDW : VQ_PARK_PREFIX_DLR;
        Map<OrionVirtualQueueGroupingIdentifierType, String> map = VQ_DEFAULT_DEEPLINK_MAP;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            linkedHashMap.put(key, StringsKt.replace$default((String) value, VQ_PARK_PREFIX, str, false, 4, (Object) null));
        }
        return new OrionVQContentDefaults(VQ_DEFAULT_GROUP_NAME, linkedHashMap);
    }
}
