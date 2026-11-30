package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.model.OrionFlexProductDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.AppVersions;
import com.disney.wdpro.ma.orion.services.ea.models.response.FeatureToggle;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductResponse;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexProductDetailsMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/model/OrionFlexProductDetails;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductResponse;", EADetailsManagerImpl.GUEST_IDS, "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexProductDetailsMapper {
    @Inject
    public OrionFlexProductDetailsMapper() {
    }

    @NotNull
    public final OrionFlexProductDetails invoke(@NotNull ProductResponse response, @NotNull Set<String> guestIds) throws IllegalArgumentException {
        AppVersions minAppVersions;
        Boolean enabled;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(guestIds, EADetailsManagerImpl.GUEST_IDS);
        ProductDetails product = response.getProduct();
        if (product == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Set setEmptySet = SetsKt.emptySet();
        String displayPricePer = product.getDisplayPricePer();
        if (displayPricePer == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String displayTotalPrice = product.getDisplayTotalPrice();
        if (displayTotalPrice == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Set setMinus = SetsKt.minus(guestIds, setEmptySet);
        FeatureToggle oneClickToggle = response.getOneClickToggle();
        boolean zBooleanValue = (oneClickToggle == null || (enabled = oneClickToggle.getEnabled()) == null) ? false : enabled.booleanValue();
        FeatureToggle oneClickToggle2 = response.getOneClickToggle();
        return new OrionFlexProductDetails(displayPricePer, displayTotalPrice, setMinus, setEmptySet, new OrionOneClickConfiguration(zBooleanValue, (oneClickToggle2 == null || (minAppVersions = oneClickToggle2.getMinAppVersions()) == null) ? null : minAppVersions.getAndroid()));
    }
}
