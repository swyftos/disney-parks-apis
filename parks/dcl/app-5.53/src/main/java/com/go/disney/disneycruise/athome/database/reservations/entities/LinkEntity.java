package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkEntity;", "", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "atolCertificate", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;)V", "getMap", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResMap;", "getAtolCertificate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LinkEntity {
    public static final int $stable = 8;
    private final ResMap atolCertificate;
    private final ResMap map;

    public static /* synthetic */ LinkEntity copy$default(LinkEntity linkEntity, ResMap resMap, ResMap resMap2, int i, Object obj) {
        if ((i & 1) != 0) {
            resMap = linkEntity.map;
        }
        if ((i & 2) != 0) {
            resMap2 = linkEntity.atolCertificate;
        }
        return linkEntity.copy(resMap, resMap2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResMap getMap() {
        return this.map;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResMap getAtolCertificate() {
        return this.atolCertificate;
    }

    public final LinkEntity copy(ResMap map, ResMap atolCertificate) {
        return new LinkEntity(map, atolCertificate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkEntity)) {
            return false;
        }
        LinkEntity linkEntity = (LinkEntity) other;
        return Intrinsics.areEqual(this.map, linkEntity.map) && Intrinsics.areEqual(this.atolCertificate, linkEntity.atolCertificate);
    }

    public int hashCode() {
        ResMap resMap = this.map;
        int iHashCode = (resMap == null ? 0 : resMap.hashCode()) * 31;
        ResMap resMap2 = this.atolCertificate;
        return iHashCode + (resMap2 != null ? resMap2.hashCode() : 0);
    }

    public String toString() {
        return "LinkEntity(map=" + this.map + ", atolCertificate=" + this.atolCertificate + ")";
    }

    public LinkEntity(ResMap resMap, ResMap resMap2) {
        this.map = resMap;
        this.atolCertificate = resMap2;
    }

    public final ResMap getMap() {
        return this.map;
    }

    public final ResMap getAtolCertificate() {
        return this.atolCertificate;
    }
}
