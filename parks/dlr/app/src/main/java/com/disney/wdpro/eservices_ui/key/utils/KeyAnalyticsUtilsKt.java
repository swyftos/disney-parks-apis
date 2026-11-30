package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.model.Affiliations;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u0001H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"AFFILIATIONS", "", "AFFILIATIONS_SEPARATOR", "addAffiliationsToContext", "", "affiliationsCache", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "context", "affiliationsMapKey", "resort-key_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeyAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyAnalyticsUtils.kt\ncom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1878#2,3:335\n*S KotlinDebug\n*F\n+ 1 KeyAnalyticsUtils.kt\ncom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtilsKt\n*L\n32#1:335,3\n*E\n"})
public final class KeyAnalyticsUtilsKt {

    @NotNull
    public static final String AFFILIATIONS = "affiliations";

    @NotNull
    public static final String AFFILIATIONS_SEPARATOR = ",";

    @JvmOverloads
    @NotNull
    public static final Map<String, String> addAffiliationsToContext(@NotNull AffiliationsCache affiliationsCache, @NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        return addAffiliationsToContext$default(affiliationsCache, profileUserInfoManager, null, null, 12, null);
    }

    public static /* synthetic */ Map addAffiliationsToContext$default(AffiliationsCache affiliationsCache, ProfileUserInfoManager profileUserInfoManager, Map map, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            map = new HashMap();
        }
        if ((i & 8) != 0) {
            str = AFFILIATIONS;
        }
        return addAffiliationsToContext(affiliationsCache, profileUserInfoManager, map, str);
    }

    @JvmOverloads
    @NotNull
    public static final Map<String, String> addAffiliationsToContext(@NotNull AffiliationsCache affiliationsCache, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(map, "context");
        return addAffiliationsToContext$default(affiliationsCache, profileUserInfoManager, map, null, 8, null);
    }

    @JvmOverloads
    @NotNull
    public static final Map<String, String> addAffiliationsToContext(@NotNull AffiliationsCache affiliationsCache, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(map, "context");
        Intrinsics.checkNotNullParameter(str, "affiliationsMapKey");
        String swid = profileUserInfoManager.getSwid();
        if (swid == null) {
            swid = "";
        }
        EnumSet fromCache = affiliationsCache.getFromCache(swid);
        StringBuilder sb = new StringBuilder();
        if (fromCache != null) {
            int i = 0;
            for (Object obj : fromCache) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Affiliations.Affiliation.AffiliationType affiliationType = (Affiliations.Affiliation.AffiliationType) obj;
                if (i == fromCache.size() - 1) {
                    sb.append(affiliationType.getValue());
                } else {
                    sb.append(affiliationType.getValue());
                    sb.append(AFFILIATIONS_SEPARATOR);
                }
                i = i2;
            }
        }
        if (sb.length() == 0) {
            return map;
        }
        map.put(str, sb.toString());
        return map;
    }
}
