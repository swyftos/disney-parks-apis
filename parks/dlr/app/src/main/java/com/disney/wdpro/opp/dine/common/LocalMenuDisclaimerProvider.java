package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuDisclaimerDA;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\r\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\fJ\r\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000eJ\r\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0010J\r\u0010\u0011\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0018J\r\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b J\r\u0010!\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/LocalMenuDisclaimerProvider;", OppStringUtils.EMPTY_STRING, "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getMickeyCheck", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "getMickeyCheck$opp_dine_ui_release", "getAllergies", OppStringUtils.EMPTY_STRING, "getSpecialDietaryRestaurant", "getSpecialDietaryRestaurant$opp_dine_ui_release", "getAllergyProcessRestaurant", "getAllergyProcessRestaurant$opp_dine_ui_release", "getCookToOrder", "getCookToOrder$opp_dine_ui_release", "getMerchAllergies", "getMerchAllergies$opp_dine_ui_release", "getPlantBased", "getPlantBased$opp_dine_ui_release", "getAlcohol", "getAlcohol$opp_dine_ui_release", "getSalesTax", "getSalesTax$opp_dine_ui_release", "getSalesTaxIncluded", "getSalesTaxIncluded$opp_dine_ui_release", "getDinePlan", "getDinePlan$opp_dine_ui_release", "getMerchDinePlan", "getMerchDinePlan$opp_dine_ui_release", "getProp65Alcohol", "getProp65Alcohol$opp_dine_ui_release", "getProp65Restaurant", "getProp65Restaurant$opp_dine_ui_release", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalMenuDisclaimerProvider {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @Inject
    public LocalMenuDisclaimerProvider(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
    }

    @NotNull
    public final MenuDisclaimerDA.Model getAlcohol$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerAlcoholTitle(), this.copyProvider.getMenuDisclaimerAlcoholMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final List<MenuDisclaimerDA.Model> getAllergies() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerAllergySpecialDietaryTitle(), this.copyProvider.getMenuDisclaimerAllergySpecialDietaryMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null));
        arrayList.add(new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerAllergyFoodProcessTitle(), this.copyProvider.getMenuDisclaimerAllergyFoodProcessMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null));
        arrayList.add(new MenuDisclaimerDA.Model((String) null, this.copyProvider.getMenuDisclaimerAllergyCookedRawMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null));
        return arrayList;
    }

    @NotNull
    public final MenuDisclaimerDA.Model getAllergyProcessRestaurant$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerAllergyProcessRestaurantTitle(), this.copyProvider.getMenuDisclaimerAllergyProcessRestaurantMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getCookToOrder$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model((String) null, this.copyProvider.getMenuDisclaimerCookToOrderMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getDinePlan$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerDinePlanTitle(), this.copyProvider.getMenuDisclaimerDinePlanMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getMerchAllergies$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerMerchAllergiesTitle(), this.copyProvider.getMenuDisclaimerMerchAllergiesMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getMerchDinePlan$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerMerchDinePlanTitle(), this.copyProvider.getMenuDisclaimerMerchDinePlanMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getMickeyCheck$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerMickeyCheckTitle(), this.copyProvider.getMenuDisclaimerMickeyCheckMessage(), (String) null, R.style.OppPeptasia_MickeyCheck);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getPlantBased$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerPlantBasedTitle(), this.copyProvider.getMenuDisclaimerPlantBasedMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getProp65Alcohol$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerProp65AlcoholTitle(), this.copyProvider.getMenuDisclaimerProp65AlcoholMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getProp65Restaurant$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerProp65RestaurantTitle(), this.copyProvider.getMenuDisclaimerProp65RestaurantMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getSalesTax$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model((String) null, this.copyProvider.getMenuDisclaimerSalesTaxMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getSalesTaxIncluded$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model((String) null, this.copyProvider.getMenuDisclaimerSalesTaxIncludedMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MenuDisclaimerDA.Model getSpecialDietaryRestaurant$opp_dine_ui_release() {
        return new MenuDisclaimerDA.Model(this.copyProvider.getMenuDisclaimerSpecialDietaryTitle(), this.copyProvider.getMenuDisclaimerSpecialDietaryMessage(), (String) null, 0, 8, (DefaultConstructorMarker) null);
    }
}
