package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderRawTextConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;)V", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRawGpPurchaseReminderPeekMenu {

    @Nullable
    private final RecommenderRawTextConfig title;

    /* JADX WARN: Illegal instructions before constructor call */
    public RecommenderRawGpPurchaseReminderPeekMenu() {
        RecommenderRawTextConfig recommenderRawTextConfig = null;
        this(recommenderRawTextConfig, 1, recommenderRawTextConfig);
    }

    public static /* synthetic */ RecommenderRawGpPurchaseReminderPeekMenu copy$default(RecommenderRawGpPurchaseReminderPeekMenu recommenderRawGpPurchaseReminderPeekMenu, RecommenderRawTextConfig recommenderRawTextConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderRawTextConfig = recommenderRawGpPurchaseReminderPeekMenu.title;
        }
        return recommenderRawGpPurchaseReminderPeekMenu.copy(recommenderRawTextConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderRawTextConfig getTitle() {
        return this.title;
    }

    @NotNull
    public final RecommenderRawGpPurchaseReminderPeekMenu copy(@Nullable RecommenderRawTextConfig title) {
        return new RecommenderRawGpPurchaseReminderPeekMenu(title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecommenderRawGpPurchaseReminderPeekMenu) && Intrinsics.areEqual(this.title, ((RecommenderRawGpPurchaseReminderPeekMenu) other).title);
    }

    @Nullable
    public final RecommenderRawTextConfig getTitle() {
        return this.title;
    }

    public int hashCode() {
        RecommenderRawTextConfig recommenderRawTextConfig = this.title;
        if (recommenderRawTextConfig == null) {
            return 0;
        }
        return recommenderRawTextConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderRawGpPurchaseReminderPeekMenu(title=" + this.title + ")";
    }

    public RecommenderRawGpPurchaseReminderPeekMenu(@Nullable RecommenderRawTextConfig recommenderRawTextConfig) {
        this.title = recommenderRawTextConfig;
    }

    public /* synthetic */ RecommenderRawGpPurchaseReminderPeekMenu(RecommenderRawTextConfig recommenderRawTextConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : recommenderRawTextConfig);
    }
}
