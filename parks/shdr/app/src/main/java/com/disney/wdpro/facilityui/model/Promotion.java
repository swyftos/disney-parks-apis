package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.business.AssembleUpsellDecoder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010:\u001a\u00020\u0017H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u00104\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/facilityui/model/Promotion;", "Ljava/io/Serializable;", "<init>", "()V", AssembleUpsellDecoder.ASSEMBLE_UPSELL_KEY_DPA, "Lcom/disney/wdpro/facilityui/model/PremierAccessInfo;", "getDisneyPremierAccess", "()Lcom/disney/wdpro/facilityui/model/PremierAccessInfo;", "setDisneyPremierAccess", "(Lcom/disney/wdpro/facilityui/model/PremierAccessInfo;)V", AssembleUpsellDecoder.ASSEMBLE_UPSELL_KEY_COMPLIMENT, "Lcom/disney/wdpro/facilityui/model/StandbyPassInfo;", "getComplimentaryPass", "()Lcom/disney/wdpro/facilityui/model/StandbyPassInfo;", "setComplimentaryPass", "(Lcom/disney/wdpro/facilityui/model/StandbyPassInfo;)V", AssembleUpsellDecoder.ASSEMBLE_UPSELL_KEY_ECOUPON, "Lcom/disney/wdpro/facilityui/model/EcouponInfo;", "getEcoupon", "()Lcom/disney/wdpro/facilityui/model/EcouponInfo;", "setEcoupon", "(Lcom/disney/wdpro/facilityui/model/EcouponInfo;)V", "fullLink", "", "getFullLink", "()Ljava/lang/String;", "setFullLink", "(Ljava/lang/String;)V", "nearby", "Lcom/disney/wdpro/facilityui/model/NearbyInfo;", "getNearby", "()Lcom/disney/wdpro/facilityui/model/NearbyInfo;", "setNearby", "(Lcom/disney/wdpro/facilityui/model/NearbyInfo;)V", "dish", "Lcom/disney/wdpro/facilityui/model/DishInfo;", "getDish", "()Lcom/disney/wdpro/facilityui/model/DishInfo;", "setDish", "(Lcom/disney/wdpro/facilityui/model/DishInfo;)V", "merchandise", "Lcom/disney/wdpro/facilityui/model/MerchandiseInfo;", "getMerchandise", "()Lcom/disney/wdpro/facilityui/model/MerchandiseInfo;", "setMerchandise", "(Lcom/disney/wdpro/facilityui/model/MerchandiseInfo;)V", "findInHereEntity", "Lcom/disney/wdpro/facilityui/model/FindInHereEntity;", "getFindInHereEntity", "()Lcom/disney/wdpro/facilityui/model/FindInHereEntity;", "setFindInHereEntity", "(Lcom/disney/wdpro/facilityui/model/FindInHereEntity;)V", "multiLocationEntity", "Lcom/disney/wdpro/facilityui/model/MultiLocationEntity;", "getMultiLocationEntity", "()Lcom/disney/wdpro/facilityui/model/MultiLocationEntity;", "setMultiLocationEntity", "(Lcom/disney/wdpro/facilityui/model/MultiLocationEntity;)V", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Promotion implements Serializable {
    private StandbyPassInfo complimentaryPass;
    private DishInfo dish;
    private PremierAccessInfo disneyPremierAccess;
    private EcouponInfo ecoupon;

    @SerializedName("findInHere")
    private FindInHereEntity findInHereEntity;

    @SerializedName("fulllink")
    private String fullLink;
    private MerchandiseInfo merchandise;

    @SerializedName("allLocation")
    private MultiLocationEntity multiLocationEntity;

    @SerializedName("Nearby")
    private NearbyInfo nearby;

    public final StandbyPassInfo getComplimentaryPass() {
        return this.complimentaryPass;
    }

    public final DishInfo getDish() {
        return this.dish;
    }

    public final PremierAccessInfo getDisneyPremierAccess() {
        return this.disneyPremierAccess;
    }

    public final EcouponInfo getEcoupon() {
        return this.ecoupon;
    }

    public final FindInHereEntity getFindInHereEntity() {
        return this.findInHereEntity;
    }

    public final String getFullLink() {
        return this.fullLink;
    }

    public final MerchandiseInfo getMerchandise() {
        return this.merchandise;
    }

    public final MultiLocationEntity getMultiLocationEntity() {
        return this.multiLocationEntity;
    }

    public final NearbyInfo getNearby() {
        return this.nearby;
    }

    public final void setComplimentaryPass(StandbyPassInfo standbyPassInfo) {
        this.complimentaryPass = standbyPassInfo;
    }

    public final void setDish(DishInfo dishInfo) {
        this.dish = dishInfo;
    }

    public final void setDisneyPremierAccess(PremierAccessInfo premierAccessInfo) {
        this.disneyPremierAccess = premierAccessInfo;
    }

    public final void setEcoupon(EcouponInfo ecouponInfo) {
        this.ecoupon = ecouponInfo;
    }

    public final void setFindInHereEntity(FindInHereEntity findInHereEntity) {
        this.findInHereEntity = findInHereEntity;
    }

    public final void setFullLink(String str) {
        this.fullLink = str;
    }

    public final void setMerchandise(MerchandiseInfo merchandiseInfo) {
        this.merchandise = merchandiseInfo;
    }

    public final void setMultiLocationEntity(MultiLocationEntity multiLocationEntity) {
        this.multiLocationEntity = multiLocationEntity;
    }

    public final void setNearby(NearbyInfo nearbyInfo) {
        this.nearby = nearbyInfo;
    }

    public String toString() {
        PremierAccessInfo premierAccessInfo = this.disneyPremierAccess;
        StandbyPassInfo standbyPassInfo = this.complimentaryPass;
        EcouponInfo ecouponInfo = this.ecoupon;
        FindInHereEntity findInHereEntity = this.findInHereEntity;
        StringBuilder sb = new StringBuilder();
        sb.append(premierAccessInfo);
        sb.append(standbyPassInfo);
        sb.append(ecouponInfo);
        sb.append(findInHereEntity);
        return sb.toString();
    }
}
