package com.go.disney.flutter.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclFlutterExploreData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001c\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b \u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "", "", "reservationId", "atHomeConfig", "correlationId", "conversationId", "shipName", "proxyServer", "proxyPort", "staterooms", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReservationId", "setReservationId", "(Ljava/lang/String;)V", "getAtHomeConfig", "getCorrelationId", "getConversationId", "getShipName", "setShipName", "getProxyServer", "getProxyPort", "getStaterooms", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DclFlutterExploreData {
    private final String atHomeConfig;
    private final String conversationId;
    private final String correlationId;
    private final String proxyPort;
    private final String proxyServer;
    private String reservationId;
    private String shipName;
    private final String staterooms;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DclFlutterExploreData)) {
            return false;
        }
        DclFlutterExploreData dclFlutterExploreData = (DclFlutterExploreData) other;
        return Intrinsics.areEqual(this.reservationId, dclFlutterExploreData.reservationId) && Intrinsics.areEqual(this.atHomeConfig, dclFlutterExploreData.atHomeConfig) && Intrinsics.areEqual(this.correlationId, dclFlutterExploreData.correlationId) && Intrinsics.areEqual(this.conversationId, dclFlutterExploreData.conversationId) && Intrinsics.areEqual(this.shipName, dclFlutterExploreData.shipName) && Intrinsics.areEqual(this.proxyServer, dclFlutterExploreData.proxyServer) && Intrinsics.areEqual(this.proxyPort, dclFlutterExploreData.proxyPort) && Intrinsics.areEqual(this.staterooms, dclFlutterExploreData.staterooms);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.reservationId.hashCode() * 31) + this.atHomeConfig.hashCode()) * 31) + this.correlationId.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.shipName.hashCode()) * 31;
        String str = this.proxyServer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.proxyPort;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.staterooms.hashCode();
    }

    public String toString() {
        return "DclFlutterExploreData(reservationId=" + this.reservationId + ", atHomeConfig=" + this.atHomeConfig + ", correlationId=" + this.correlationId + ", conversationId=" + this.conversationId + ", shipName=" + this.shipName + ", proxyServer=" + this.proxyServer + ", proxyPort=" + this.proxyPort + ", staterooms=" + this.staterooms + ")";
    }

    public DclFlutterExploreData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "reservationId");
        Intrinsics.checkNotNullParameter(str2, "atHomeConfig");
        Intrinsics.checkNotNullParameter(str3, "correlationId");
        Intrinsics.checkNotNullParameter(str4, "conversationId");
        Intrinsics.checkNotNullParameter(str5, "shipName");
        Intrinsics.checkNotNullParameter(str8, "staterooms");
        this.reservationId = str;
        this.atHomeConfig = str2;
        this.correlationId = str3;
        this.conversationId = str4;
        this.shipName = str5;
        this.proxyServer = str6;
        this.proxyPort = str7;
        this.staterooms = str8;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final String getAtHomeConfig() {
        return this.atHomeConfig;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getShipName() {
        return this.shipName;
    }

    public final String getProxyServer() {
        return this.proxyServer;
    }

    public final String getProxyPort() {
        return this.proxyPort;
    }

    public final String getStaterooms() {
        return this.staterooms;
    }
}
