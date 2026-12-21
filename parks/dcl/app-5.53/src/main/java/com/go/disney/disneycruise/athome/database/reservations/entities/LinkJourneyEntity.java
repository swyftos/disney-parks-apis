package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkJourneyEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkJourneyEntity;", "", AnalyticsConstants.EVENT_ID, "", "resMap", "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;)V", "getId", "()Ljava/lang/String;", "getResMap", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LinkJourneyEntity {
    private final String id;
    private final ResMap resMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ LinkJourneyEntity copy$default(LinkJourneyEntity linkJourneyEntity, String str, ResMap resMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkJourneyEntity.id;
        }
        if ((i & 2) != 0) {
            resMap = linkJourneyEntity.resMap;
        }
        return linkJourneyEntity.copy(str, resMap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResMap getResMap() {
        return this.resMap;
    }

    public final LinkJourneyEntity copy(String id, ResMap resMap) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(resMap, "resMap");
        return new LinkJourneyEntity(id, resMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkJourneyEntity)) {
            return false;
        }
        LinkJourneyEntity linkJourneyEntity = (LinkJourneyEntity) other;
        return Intrinsics.areEqual(this.id, linkJourneyEntity.id) && Intrinsics.areEqual(this.resMap, linkJourneyEntity.resMap);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.resMap.hashCode();
    }

    public String toString() {
        return "LinkJourneyEntity(id=" + this.id + ", resMap=" + this.resMap + ")";
    }

    public LinkJourneyEntity(String str, ResMap resMap) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(resMap, "resMap");
        this.id = str;
        this.resMap = resMap;
    }

    public final String getId() {
        return this.id;
    }

    public final ResMap getResMap() {
        return this.resMap;
    }

    /* JADX INFO: compiled from: LinkJourneyEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkJourneyEntity$Companion;", "", "<init>", "()V", "fromLinkJourney", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkJourneyEntity;", AnalyticsConstants.LINK, "Lkotlin/Pair;", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LinkJourneyEntity fromLinkJourney(Pair<String, ? extends ResMap> link) {
            Intrinsics.checkNotNullParameter(link, AnalyticsConstants.LINK);
            Gson gson = new Gson();
            ResMap resMap = (ResMap) GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, link.getSecond()), ResMap.class);
            String str = (String) link.getFirst();
            Intrinsics.checkNotNull(resMap);
            return new LinkJourneyEntity(str, resMap);
        }
    }
}
