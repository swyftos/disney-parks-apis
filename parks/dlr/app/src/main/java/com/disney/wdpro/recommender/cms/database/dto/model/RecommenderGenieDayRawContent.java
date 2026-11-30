package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayRawContent;", "", "geniePlusReminder", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;)V", "getGeniePlusReminder", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusReminderContentData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final /* data */ class RecommenderGenieDayRawContent {

    @Nullable
    private final RecommenderGeniePlusReminderContentData geniePlusReminder;

    /* JADX WARN: Illegal instructions before constructor call */
    public RecommenderGenieDayRawContent() {
        RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData = null;
        this(recommenderGeniePlusReminderContentData, 1, recommenderGeniePlusReminderContentData);
    }

    public static /* synthetic */ RecommenderGenieDayRawContent copy$default(RecommenderGenieDayRawContent recommenderGenieDayRawContent, RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderGeniePlusReminderContentData = recommenderGenieDayRawContent.geniePlusReminder;
        }
        return recommenderGenieDayRawContent.copy(recommenderGeniePlusReminderContentData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderGeniePlusReminderContentData getGeniePlusReminder() {
        return this.geniePlusReminder;
    }

    @NotNull
    public final RecommenderGenieDayRawContent copy(@Nullable RecommenderGeniePlusReminderContentData geniePlusReminder) {
        return new RecommenderGenieDayRawContent(geniePlusReminder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecommenderGenieDayRawContent) && Intrinsics.areEqual(this.geniePlusReminder, ((RecommenderGenieDayRawContent) other).geniePlusReminder);
    }

    @Nullable
    public final RecommenderGeniePlusReminderContentData getGeniePlusReminder() {
        return this.geniePlusReminder;
    }

    public int hashCode() {
        RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData = this.geniePlusReminder;
        if (recommenderGeniePlusReminderContentData == null) {
            return 0;
        }
        return recommenderGeniePlusReminderContentData.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderGenieDayRawContent(geniePlusReminder=" + this.geniePlusReminder + ")";
    }

    public RecommenderGenieDayRawContent(@Nullable RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData) {
        this.geniePlusReminder = recommenderGeniePlusReminderContentData;
    }

    public /* synthetic */ RecommenderGenieDayRawContent(RecommenderGeniePlusReminderContentData recommenderGeniePlusReminderContentData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : recommenderGeniePlusReminderContentData);
    }
}
