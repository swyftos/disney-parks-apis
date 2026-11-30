package com.disney.wdpro.apcommerce.ui.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.GlobalResourceConstants;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/managers/GlobalResourceManagerImpl;", "Lcom/disney/wdpro/apcommerce/ui/managers/GlobalResourceManager;", "Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobalRepository;", "commerceGlobalRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobalRepository;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobal$DfmSection;", "defaultDfmSection", "()Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobal$DfmSection;", "Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobal$ReservationTransferScreen;", "defaultReservationScreen", "()Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobal$ReservationTransferScreen;", "", "isApRenewalsConnectedGuestsEnabled", "()Z", "", "key", "getMinAppVersion", "(Ljava/lang/String;)Ljava/lang/String;", "getCalendarPath", "getDfmSection", "(Ljava/lang/String;)Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobal$DfmSection;", "getReservationScreen", "Lcom/disney/wdpro/apcommerce/couchbase/CommerceGlobalRepository;", "Lcom/disney/wdpro/commons/utils/a;", "Companion", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GlobalResourceManagerImpl implements GlobalResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    public GlobalResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.commerceGlobalRepository = commerceGlobalRepository;
        this.appVersionUtils = aVar;
    }

    private final CommerceGlobal.DfmSection defaultDfmSection() {
        CommerceGlobal.DfmSection dfmSection = new CommerceGlobal.DfmSection();
        dfmSection.setMessage("");
        dfmSection.setTitle("");
        dfmSection.setButtonText("");
        dfmSection.setIcon("");
        dfmSection.setUrl("");
        return dfmSection;
    }

    private final CommerceGlobal.ReservationTransferScreen defaultReservationScreen() {
        CommerceGlobal.ReservationTransferScreen reservationTransferScreen = new CommerceGlobal.ReservationTransferScreen();
        reservationTransferScreen.setButton("");
        reservationTransferScreen.setDescription("");
        reservationTransferScreen.setHelpDeskNumber("");
        reservationTransferScreen.setHelpPhoneNumberLink("");
        reservationTransferScreen.setNavigationTitle("");
        return reservationTransferScreen;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager
    @NotNull
    public String getCalendarPath(@NotNull String key) {
        CommerceGlobal.Strings strings;
        Map<String, String> admissionCalendarPaths;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (admissionCalendarPaths = strings.getAdmissionCalendarPaths()) == null || (orDefault = admissionCalendarPaths.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager
    @Nullable
    public CommerceGlobal.DfmSection getDfmSection(@NotNull String key) {
        CommerceGlobal.Strings strings;
        Map<String, CommerceGlobal.DfmSection> dfm;
        CommerceGlobal.DfmSection dfmSection;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (dfm = strings.getDfm()) == null || (dfmSection = dfm.get(key)) == null) ? defaultDfmSection() : dfmSection;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager
    @NotNull
    public String getMinAppVersion(@NotNull String key) {
        CommerceGlobal.Config config;
        Map<String, String> minAppVersions;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (config = commerceGlobal2.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null || (orDefault = minAppVersions.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager
    @NotNull
    public CommerceGlobal.ReservationTransferScreen getReservationScreen() {
        CommerceGlobal.Strings strings;
        CommerceGlobal.ReservationTransferScreen reservationTransferScreen;
        com.disney.wdpro.dash.g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (reservationTransferScreen = strings.getReservationTransferScreen()) == null) ? defaultReservationScreen() : reservationTransferScreen;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager
    public boolean isApRenewalsConnectedGuestsEnabled() {
        return this.appVersionUtils.b(getMinAppVersion(GlobalResourceConstants.AP_RENEWALS_CONNECTED_GUESTS), false);
    }
}
