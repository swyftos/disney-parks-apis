package com.disney.wdpro.recommender.cms.database.dto.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0003\u0012$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0003HÆ\u0003J%\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003Ja\u0010\u0014\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u00032$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;", "", "headerType", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderHeaderStatus;", "cardTypes", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderCardStatus;", "peekMenu", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;)V", "getHeaderType", "()Ljava/util/Map;", "getCardTypes", "getPeekMenu", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGeniePlusReminderContentData {

    @Nullable
    private final Map<String, Map<String, RecommenderCardStatus>> cardTypes;

    @Nullable
    private final Map<String, Map<String, RecommenderHeaderStatus>> headerType;

    @Nullable
    private final RecommenderRawGpPurchaseReminderPeekMenu peekMenu;

    public RecommenderGeniePlusReminderContentData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderGeniePlusReminderContentData copy$default(RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData, Map map, Map map2, RecommenderRawGpPurchaseReminderPeekMenu recommenderRawGpPurchaseReminderPeekMenu, int i, Object obj) {
        if ((i & 1) != 0) {
            map = recommenderGeniePlusReminderContentData.headerType;
        }
        if ((i & 2) != 0) {
            map2 = recommenderGeniePlusReminderContentData.cardTypes;
        }
        if ((i & 4) != 0) {
            recommenderRawGpPurchaseReminderPeekMenu = recommenderGeniePlusReminderContentData.peekMenu;
        }
        return recommenderGeniePlusReminderContentData.copy(map, map2, recommenderRawGpPurchaseReminderPeekMenu);
    }

    @Nullable
    public final Map<String, Map<String, RecommenderHeaderStatus>> component1() {
        return this.headerType;
    }

    @Nullable
    public final Map<String, Map<String, RecommenderCardStatus>> component2() {
        return this.cardTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommenderRawGpPurchaseReminderPeekMenu getPeekMenu() {
        return this.peekMenu;
    }

    @NotNull
    public final RecommenderGeniePlusReminderContentData copy(@Nullable Map<String, ? extends Map<String, RecommenderHeaderStatus>> headerType, @Nullable Map<String, ? extends Map<String, RecommenderCardStatus>> cardTypes, @Nullable RecommenderRawGpPurchaseReminderPeekMenu peekMenu) {
        return new RecommenderGeniePlusReminderContentData(headerType, cardTypes, peekMenu);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGeniePlusReminderContentData)) {
            return false;
        }
        RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData = (RecommenderGeniePlusReminderContentData) other;
        return Intrinsics.areEqual(this.headerType, recommenderGeniePlusReminderContentData.headerType) && Intrinsics.areEqual(this.cardTypes, recommenderGeniePlusReminderContentData.cardTypes) && Intrinsics.areEqual(this.peekMenu, recommenderGeniePlusReminderContentData.peekMenu);
    }

    @Nullable
    public final Map<String, Map<String, RecommenderCardStatus>> getCardTypes() {
        return this.cardTypes;
    }

    @Nullable
    public final Map<String, Map<String, RecommenderHeaderStatus>> getHeaderType() {
        return this.headerType;
    }

    @Nullable
    public final RecommenderRawGpPurchaseReminderPeekMenu getPeekMenu() {
        return this.peekMenu;
    }

    public int hashCode() {
        Map<String, Map<String, RecommenderHeaderStatus>> map = this.headerType;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Map<String, RecommenderCardStatus>> map2 = this.cardTypes;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        RecommenderRawGpPurchaseReminderPeekMenu recommenderRawGpPurchaseReminderPeekMenu = this.peekMenu;
        return iHashCode2 + (recommenderRawGpPurchaseReminderPeekMenu != null ? recommenderRawGpPurchaseReminderPeekMenu.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderGeniePlusReminderContentData(headerType=" + this.headerType + ", cardTypes=" + this.cardTypes + ", peekMenu=" + this.peekMenu + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommenderGeniePlusReminderContentData(@Nullable Map<String, ? extends Map<String, RecommenderHeaderStatus>> map, @Nullable Map<String, ? extends Map<String, RecommenderCardStatus>> map2, @Nullable RecommenderRawGpPurchaseReminderPeekMenu recommenderRawGpPurchaseReminderPeekMenu) {
        this.headerType = map;
        this.cardTypes = map2;
        this.peekMenu = recommenderRawGpPurchaseReminderPeekMenu;
    }

    public /* synthetic */ RecommenderGeniePlusReminderContentData(Map map, Map map2, RecommenderRawGpPurchaseReminderPeekMenu recommenderRawGpPurchaseReminderPeekMenu, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, (i & 4) != 0 ? null : recommenderRawGpPurchaseReminderPeekMenu);
    }
}
