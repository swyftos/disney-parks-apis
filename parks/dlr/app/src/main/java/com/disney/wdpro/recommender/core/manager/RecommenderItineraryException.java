package com.disney.wdpro.recommender.core.manager;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import in0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJh\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b+\u0010\u0014R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b8\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b2\u0010\u001bR\u0014\u00104\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0014¨\u00065"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/RecommenderItineraryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;", "source", "", "facilityId", RecommenderThemerConstants.TYPE, "", "guestIds", "", "canModify", "Lin0/j;", "startDateTime", "endDateTime", "<init>", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lin0/j;Lin0/j;)V", "component1", "()Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/Boolean;", "component6", "()Lin0/j;", "component7", "copy", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lin0/j;Lin0/j;)Lcom/disney/wdpro/recommender/core/manager/RecommenderItineraryException;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;", "getSource", "Ljava/lang/String;", "getFacilityId", "getType", "Ljava/util/List;", "getGuestIds", "Ljava/lang/Boolean;", "getCanModify", "Lin0/j;", "getStartDateTime", "getEndDateTime", "getMessage", "message", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderItineraryException extends Exception {
    public static final int $stable = 8;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final j endDateTime;

    @Nullable
    private final String facilityId;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final RecommenderItinerarySource source;

    @Nullable
    private final j startDateTime;

    @Nullable
    private final String type;

    public RecommenderItineraryException(@NotNull RecommenderItinerarySource recommenderItinerarySource, @Nullable String str, @Nullable String str2, @NotNull List<String> list, @Nullable Boolean bool, @Nullable j jVar, @Nullable j jVar2) {
        Intrinsics.checkNotNullParameter(recommenderItinerarySource, "source");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        this.source = recommenderItinerarySource;
        this.facilityId = str;
        this.type = str2;
        this.guestIds = list;
        this.canModify = bool;
        this.startDateTime = jVar;
        this.endDateTime = jVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderItineraryException copy$default(RecommenderItineraryException recommenderItineraryException, RecommenderItinerarySource recommenderItinerarySource, String str, String str2, List list, Boolean bool, j jVar, j jVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderItinerarySource = recommenderItineraryException.source;
        }
        if ((i & 2) != 0) {
            str = recommenderItineraryException.facilityId;
        }
        if ((i & 4) != 0) {
            str2 = recommenderItineraryException.type;
        }
        if ((i & 8) != 0) {
            list = recommenderItineraryException.guestIds;
        }
        if ((i & 16) != 0) {
            bool = recommenderItineraryException.canModify;
        }
        if ((i & 32) != 0) {
            jVar = recommenderItineraryException.startDateTime;
        }
        if ((i & 64) != 0) {
            jVar2 = recommenderItineraryException.endDateTime;
        }
        j jVar3 = jVar;
        j jVar4 = jVar2;
        Boolean bool2 = bool;
        String str3 = str2;
        return recommenderItineraryException.copy(recommenderItinerarySource, str, str3, list, bool2, jVar3, jVar4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderItinerarySource getSource() {
        return this.source;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<String> component4() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final j getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final j getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final RecommenderItineraryException copy(@NotNull RecommenderItinerarySource source, @Nullable String facilityId, @Nullable String type, @NotNull List<String> guestIds, @Nullable Boolean canModify, @Nullable j startDateTime, @Nullable j endDateTime) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        return new RecommenderItineraryException(source, facilityId, type, guestIds, canModify, startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderItineraryException)) {
            return false;
        }
        RecommenderItineraryException recommenderItineraryException = (RecommenderItineraryException) other;
        return this.source == recommenderItineraryException.source && Intrinsics.areEqual(this.facilityId, recommenderItineraryException.facilityId) && Intrinsics.areEqual(this.type, recommenderItineraryException.type) && Intrinsics.areEqual(this.guestIds, recommenderItineraryException.guestIds) && Intrinsics.areEqual(this.canModify, recommenderItineraryException.canModify) && Intrinsics.areEqual(this.startDateTime, recommenderItineraryException.startDateTime) && Intrinsics.areEqual(this.endDateTime, recommenderItineraryException.endDateTime);
    }

    @Nullable
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final j getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return StringsKt.trimIndent("\n            source: " + this.source + "\n            facilityId: " + this.facilityId + "\n            type: " + this.type + "\n            guestIds: " + CollectionsKt.joinToString$default(this.guestIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + "\n            canModify: " + this.canModify + "\n            startDateTime: " + this.startDateTime + "\n            endDateTime: " + this.endDateTime + "\n        ");
    }

    @NotNull
    public final RecommenderItinerarySource getSource() {
        return this.source;
    }

    @Nullable
    public final j getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.facilityId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.guestIds.hashCode()) * 31;
        Boolean bool = this.canModify;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        j jVar = this.startDateTime;
        int iHashCode5 = (iHashCode4 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        j jVar2 = this.endDateTime;
        return iHashCode5 + (jVar2 != null ? jVar2.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "RecommenderItineraryException(source=" + this.source + ", facilityId=" + this.facilityId + ", type=" + this.type + ", guestIds=" + this.guestIds + ", canModify=" + this.canModify + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
