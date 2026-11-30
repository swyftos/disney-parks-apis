package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PAM_PURCHASE_ALL_REGISTER", "PAM_PURCHASE_PASS_REGISTER", "PAM_PURCHASE_PRICING_REGISTER", "PAM_EXPERIENCES_SELECTION_REGISTER", "PAM_MODIFY_PRODUCT_REGISTER", "PAM_MODIFY_EXPERIENCE_REGISTER", "PAM_MODIFY_PASS_REGISTER", "PAM_MODIFY_FACILITY_EXPERIENCE_REGISTER", "PAM_LL_HUB_REGISTER", "PAM_PREMIER_PASS_PURCHASE_REGISTER", "PAM_PREMIER_PASS_MODIFY_REGISTER", "PAM_PREMIER_PASS_TRACKER_REGISTER", "PAM_PREMIER_REDEEM_REGISTER", "getKey", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionPamDeepLinkKey implements MAExternalDeepLinkFactory.MADeepLinkKey {
    PAM_PURCHASE_ALL_REGISTER("purchaseAll"),
    PAM_PURCHASE_PASS_REGISTER("purchasePass"),
    PAM_PURCHASE_PRICING_REGISTER("purchasePricing"),
    PAM_EXPERIENCES_SELECTION_REGISTER("experienceSelection"),
    PAM_MODIFY_PRODUCT_REGISTER("modifyProduct"),
    PAM_MODIFY_EXPERIENCE_REGISTER("modifyExperience"),
    PAM_MODIFY_PASS_REGISTER("modifyPass"),
    PAM_MODIFY_FACILITY_EXPERIENCE_REGISTER("modifyFacilityExperience"),
    PAM_LL_HUB_REGISTER(OrionDeepLinkConstants.PAM_HUB),
    PAM_PREMIER_PASS_PURCHASE_REGISTER("premierPurchase"),
    PAM_PREMIER_PASS_MODIFY_REGISTER("premierModify"),
    PAM_PREMIER_PASS_TRACKER_REGISTER("experienceTracker"),
    PAM_PREMIER_REDEEM_REGISTER("premierRedeem");


    @NotNull
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey$Companion;", "", "<init>", "()V", "fromKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "key", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionPamDeepLinkKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamDeepLinkKey.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,29:1\n1400#2,2:30\n*S KotlinDebug\n*F\n+ 1 OrionPamDeepLinkKey.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey$Companion\n*L\n23#1:30,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final OrionPamDeepLinkKey fromKey(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            for (OrionPamDeepLinkKey orionPamDeepLinkKey : OrionPamDeepLinkKey.values()) {
                if (StringsKt.equals(key, orionPamDeepLinkKey.key, false)) {
                    return orionPamDeepLinkKey;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    OrionPamDeepLinkKey(String str) {
        this.key = str;
    }

    @NotNull
    public static EnumEntries<OrionPamDeepLinkKey> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkKey
    @NotNull
    public String getKey() {
        return this.key;
    }
}
