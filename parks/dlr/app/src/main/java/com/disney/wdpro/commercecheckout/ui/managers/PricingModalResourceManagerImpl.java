package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.commercecheckout.ui.couchbase.PricingModal;
import com.disney.wdpro.commercecheckout.ui.couchbase.PricingModalRepository;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PriceModalType;
import com.disney.wdpro.dash.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManagerImpl;", "Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManager;", "pricingModalRepository", "Lcom/disney/wdpro/commercecheckout/ui/couchbase/PricingModalRepository;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/couchbase/PricingModalRepository;)V", "getNativeDefaultItemBody", "", "flowTypeKey", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PriceModalType;", "key", "getNativeModalBody", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PricingModalResourceManagerImpl implements PricingModalResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private static final String SRC = "src";

    @NotNull
    private final PricingModalRepository pricingModalRepository;

    public PricingModalResourceManagerImpl(@NotNull PricingModalRepository pricingModalRepository) {
        Intrinsics.checkNotNullParameter(pricingModalRepository, "pricingModalRepository");
        this.pricingModalRepository = pricingModalRepository;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager
    @NotNull
    public String getNativeDefaultItemBody(@Nullable PriceModalType flowTypeKey, @Nullable String key) {
        PricingModal.Strings strings;
        Map<String, String> apNativeDefaultItemBody;
        String orDefault;
        PricingModal.Strings strings2;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault2;
        if (flowTypeKey == PriceModalType.MODS) {
            g<PricingModal> pricingModal = this.pricingModalRepository.getPricingModal();
            Intrinsics.checkNotNullExpressionValue(pricingModal, "getPricingModal(...)");
            PricingModal pricingModal2 = (PricingModal) CollectionsKt.firstOrNull(pricingModal);
            return (pricingModal2 == null || (strings2 = pricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings2.getModsNativeDefaultItemBody()) == null || (orDefault2 = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<PricingModal> pricingModal3 = this.pricingModalRepository.getPricingModal();
        Intrinsics.checkNotNullExpressionValue(pricingModal3, "getPricingModal(...)");
        PricingModal pricingModal4 = (PricingModal) CollectionsKt.firstOrNull(pricingModal3);
        return (pricingModal4 == null || (strings = pricingModal4.getStrings()) == null || (apNativeDefaultItemBody = strings.getApNativeDefaultItemBody()) == null || (orDefault = apNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager
    @NotNull
    public String getNativeModalBody(@Nullable PriceModalType flowTypeKey, @Nullable String key) {
        PricingModal.Strings strings;
        Map<String, String> apNativeModalBody;
        String orDefault;
        PricingModal.Strings strings2;
        Map<String, String> modsNativeModalBody;
        String orDefault2;
        if (flowTypeKey == PriceModalType.MODS) {
            g<PricingModal> pricingModal = this.pricingModalRepository.getPricingModal();
            Intrinsics.checkNotNullExpressionValue(pricingModal, "getPricingModal(...)");
            PricingModal pricingModal2 = (PricingModal) CollectionsKt.firstOrNull(pricingModal);
            return (pricingModal2 == null || (strings2 = pricingModal2.getStrings()) == null || (modsNativeModalBody = strings2.getModsNativeModalBody()) == null || (orDefault2 = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<PricingModal> pricingModal3 = this.pricingModalRepository.getPricingModal();
        Intrinsics.checkNotNullExpressionValue(pricingModal3, "getPricingModal(...)");
        PricingModal pricingModal4 = (PricingModal) CollectionsKt.firstOrNull(pricingModal3);
        return (pricingModal4 == null || (strings = pricingModal4.getStrings()) == null || (apNativeModalBody = strings.getApNativeModalBody()) == null || (orDefault = apNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
