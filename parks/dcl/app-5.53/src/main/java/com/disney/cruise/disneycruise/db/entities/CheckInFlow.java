package com.disney.cruise.disneycruise.db.entities;

import com.braze.Constants;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.ui.actions.brazeactions.steps.ContainerStep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillFlowState;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.go.disney.disneycruise.common.model.Analytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\u0005./012BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b*\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "status", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;", "flowState", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "mapScreen", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen;", "directionScreen", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "confirmPartyScreen", "drillInstructionsScreen", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "scanSignScreen", "<init>", "(Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "getStatus", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;", "getFlowState", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillFlowState;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "getMapScreen", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen;", "getDirectionScreen", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "getConfirmPartyScreen", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "getDrillInstructionsScreen", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "getScanSignScreen", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "DirectionScreen", "MapScreen", "Section", "CheckInScreen", "ScanSign", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CheckInFlow {
    private final CheckInScreen confirmPartyScreen;
    private final DirectionScreen directionScreen;
    private final CheckInScreen drillInstructionsScreen;
    private final MusterDrillFlowState flowState;
    private final MapScreen mapScreen;
    private final ScanSign scanSignScreen;
    private final MusterDrillStatus status;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInFlow)) {
            return false;
        }
        CheckInFlow checkInFlow = (CheckInFlow) other;
        return this.status == checkInFlow.status && this.flowState == checkInFlow.flowState && Intrinsics.areEqual(this.mapScreen, checkInFlow.mapScreen) && Intrinsics.areEqual(this.directionScreen, checkInFlow.directionScreen) && Intrinsics.areEqual(this.confirmPartyScreen, checkInFlow.confirmPartyScreen) && Intrinsics.areEqual(this.drillInstructionsScreen, checkInFlow.drillInstructionsScreen) && Intrinsics.areEqual(this.scanSignScreen, checkInFlow.scanSignScreen);
    }

    public int hashCode() {
        int iHashCode = ((this.status.hashCode() * 31) + this.flowState.hashCode()) * 31;
        MapScreen mapScreen = this.mapScreen;
        int iHashCode2 = (iHashCode + (mapScreen == null ? 0 : mapScreen.hashCode())) * 31;
        DirectionScreen directionScreen = this.directionScreen;
        int iHashCode3 = (iHashCode2 + (directionScreen == null ? 0 : directionScreen.hashCode())) * 31;
        CheckInScreen checkInScreen = this.confirmPartyScreen;
        int iHashCode4 = (iHashCode3 + (checkInScreen == null ? 0 : checkInScreen.hashCode())) * 31;
        CheckInScreen checkInScreen2 = this.drillInstructionsScreen;
        int iHashCode5 = (iHashCode4 + (checkInScreen2 == null ? 0 : checkInScreen2.hashCode())) * 31;
        ScanSign scanSign = this.scanSignScreen;
        return iHashCode5 + (scanSign != null ? scanSign.hashCode() : 0);
    }

    public String toString() {
        return "CheckInFlow(status=" + this.status + ", flowState=" + this.flowState + ", mapScreen=" + this.mapScreen + ", directionScreen=" + this.directionScreen + ", confirmPartyScreen=" + this.confirmPartyScreen + ", drillInstructionsScreen=" + this.drillInstructionsScreen + ", scanSignScreen=" + this.scanSignScreen + ")";
    }

    public CheckInFlow(MusterDrillStatus musterDrillStatus, MusterDrillFlowState musterDrillFlowState, MapScreen mapScreen, DirectionScreen directionScreen, CheckInScreen checkInScreen, CheckInScreen checkInScreen2, ScanSign scanSign) {
        Intrinsics.checkNotNullParameter(musterDrillStatus, "status");
        Intrinsics.checkNotNullParameter(musterDrillFlowState, "flowState");
        this.status = musterDrillStatus;
        this.flowState = musterDrillFlowState;
        this.mapScreen = mapScreen;
        this.directionScreen = directionScreen;
        this.confirmPartyScreen = checkInScreen;
        this.drillInstructionsScreen = checkInScreen2;
        this.scanSignScreen = scanSign;
    }

    public final MusterDrillStatus getStatus() {
        return this.status;
    }

    public final MapScreen getMapScreen() {
        return this.mapScreen;
    }

    public final ScanSign getScanSignScreen() {
        return this.scanSignScreen;
    }

    /* JADX INFO: compiled from: CheckInFlow.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;", "content", "contentAccessibility", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$Section;", "directions", "Lcom/go/disney/disneycruise/common/model/Analytics;", "stateAnalytics", "dismissAnalytics", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;", "getContent", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;", "getContentAccessibility", "Ljava/util/List;", "getDirections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "Content", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class DirectionScreen {
        private final Content content;
        private final Content contentAccessibility;
        private final List<Section> directions;
        private final Analytics dismissAnalytics;
        private final Analytics stateAnalytics;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectionScreen)) {
                return false;
            }
            DirectionScreen directionScreen = (DirectionScreen) other;
            return Intrinsics.areEqual(this.content, directionScreen.content) && Intrinsics.areEqual(this.contentAccessibility, directionScreen.contentAccessibility) && Intrinsics.areEqual(this.directions, directionScreen.directions) && Intrinsics.areEqual(this.stateAnalytics, directionScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, directionScreen.dismissAnalytics);
        }

        public int hashCode() {
            Content content = this.content;
            int iHashCode = (content == null ? 0 : content.hashCode()) * 31;
            Content content2 = this.contentAccessibility;
            int iHashCode2 = (iHashCode + (content2 == null ? 0 : content2.hashCode())) * 31;
            List<Section> list = this.directions;
            return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
        }

        public String toString() {
            return "DirectionScreen(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", directions=" + this.directions + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
        }

        public DirectionScreen(Content content, Content content2, List<Section> list, Analytics analytics, Analytics analytics2) {
            Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
            Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
            this.content = content;
            this.contentAccessibility = content2;
            this.directions = list;
            this.stateAnalytics = analytics;
            this.dismissAnalytics = analytics2;
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$DirectionScreen$Content;", "", "", "header", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Content {
            private final String header;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.areEqual(this.header, ((Content) other).header);
            }

            public int hashCode() {
                String str = this.header;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Content(header=" + this.header + ")";
            }

            public Content(String str) {
                this.header = str;
            }
        }
    }

    /* JADX INFO: compiled from: CheckInFlow.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u000545678B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b0\u0010/R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b1\u0010/R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b2\u0010/R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b3\u0010/¨\u00069"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$MapMedia;", "mapMedia", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;", "error", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Content;", "content", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$ContentAccessibility;", "contentAccessibility", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons;", "buttons", "Lcom/go/disney/disneycruise/common/model/Analytics;", "stateAnalytics", "dismissAnalytics", "expandMapAnalytics", "collapseMapAnalytics", "mapErrorAnalytics", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$MapMedia;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Content;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$ContentAccessibility;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$MapMedia;", "getMapMedia", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$MapMedia;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;", "getError", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Content;", "getContent", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Content;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$ContentAccessibility;", "getContentAccessibility", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$ContentAccessibility;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons;", "getButtons", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons;", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getExpandMapAnalytics", "getCollapseMapAnalytics", "getMapErrorAnalytics", "MapMedia", "Error", "Content", "ContentAccessibility", "Buttons", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class MapScreen {
        private final Buttons buttons;
        private final Analytics collapseMapAnalytics;
        private final Content content;
        private final ContentAccessibility contentAccessibility;
        private final Analytics dismissAnalytics;
        private final Error error;
        private final Analytics expandMapAnalytics;
        private final Analytics mapErrorAnalytics;
        private final MapMedia mapMedia;
        private final Analytics stateAnalytics;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapScreen)) {
                return false;
            }
            MapScreen mapScreen = (MapScreen) other;
            return Intrinsics.areEqual(this.mapMedia, mapScreen.mapMedia) && Intrinsics.areEqual(this.error, mapScreen.error) && Intrinsics.areEqual(this.content, mapScreen.content) && Intrinsics.areEqual(this.contentAccessibility, mapScreen.contentAccessibility) && Intrinsics.areEqual(this.buttons, mapScreen.buttons) && Intrinsics.areEqual(this.stateAnalytics, mapScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, mapScreen.dismissAnalytics) && Intrinsics.areEqual(this.expandMapAnalytics, mapScreen.expandMapAnalytics) && Intrinsics.areEqual(this.collapseMapAnalytics, mapScreen.collapseMapAnalytics) && Intrinsics.areEqual(this.mapErrorAnalytics, mapScreen.mapErrorAnalytics);
        }

        public int hashCode() {
            MapMedia mapMedia = this.mapMedia;
            int iHashCode = (((mapMedia == null ? 0 : mapMedia.hashCode()) * 31) + this.error.hashCode()) * 31;
            Content content = this.content;
            int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
            ContentAccessibility contentAccessibility = this.contentAccessibility;
            int iHashCode3 = (iHashCode2 + (contentAccessibility == null ? 0 : contentAccessibility.hashCode())) * 31;
            Buttons buttons = this.buttons;
            return ((((((((((iHashCode3 + (buttons != null ? buttons.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode()) * 31) + this.expandMapAnalytics.hashCode()) * 31) + this.collapseMapAnalytics.hashCode()) * 31) + this.mapErrorAnalytics.hashCode();
        }

        public String toString() {
            return "MapScreen(mapMedia=" + this.mapMedia + ", error=" + this.error + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", expandMapAnalytics=" + this.expandMapAnalytics + ", collapseMapAnalytics=" + this.collapseMapAnalytics + ", mapErrorAnalytics=" + this.mapErrorAnalytics + ")";
        }

        public MapScreen(MapMedia mapMedia, Error error, Content content, ContentAccessibility contentAccessibility, Buttons buttons, Analytics analytics, Analytics analytics2, Analytics analytics3, Analytics analytics4, Analytics analytics5) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
            Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
            Intrinsics.checkNotNullParameter(analytics3, "expandMapAnalytics");
            Intrinsics.checkNotNullParameter(analytics4, "collapseMapAnalytics");
            Intrinsics.checkNotNullParameter(analytics5, "mapErrorAnalytics");
            this.mapMedia = mapMedia;
            this.error = error;
            this.content = content;
            this.contentAccessibility = contentAccessibility;
            this.buttons = buttons;
            this.stateAnalytics = analytics;
            this.dismissAnalytics = analytics2;
            this.expandMapAnalytics = analytics3;
            this.collapseMapAnalytics = analytics4;
            this.mapErrorAnalytics = analytics5;
        }

        public final MapMedia getMapMedia() {
            return this.mapMedia;
        }

        public final Error getError() {
            return this.error;
        }

        public final Content getContent() {
            return this.content;
        }

        public final ContentAccessibility getContentAccessibility() {
            return this.contentAccessibility;
        }

        public final Buttons getButtons() {
            return this.buttons;
        }

        public final Analytics getStateAnalytics() {
            return this.stateAnalytics;
        }

        public final Analytics getDismissAnalytics() {
            return this.dismissAnalytics;
        }

        public final Analytics getExpandMapAnalytics() {
            return this.expandMapAnalytics;
        }

        public final Analytics getCollapseMapAnalytics() {
            return this.collapseMapAnalytics;
        }

        public final Analytics getMapErrorAnalytics() {
            return this.mapErrorAnalytics;
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$MapMedia;", "", "", "type", Constants.BRAZE_WEBVIEW_URL_EXTRA, "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getUrl", "getAlt", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class MapMedia {
            private final String alt;
            private final String type;
            private final String url;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MapMedia)) {
                    return false;
                }
                MapMedia mapMedia = (MapMedia) other;
                return Intrinsics.areEqual(this.type, mapMedia.type) && Intrinsics.areEqual(this.url, mapMedia.url) && Intrinsics.areEqual(this.alt, mapMedia.alt);
            }

            public int hashCode() {
                String str = this.type;
                int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.url.hashCode()) * 31;
                String str2 = this.alt;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "MapMedia(type=" + this.type + ", url=" + this.url + ", alt=" + this.alt + ")";
            }

            public MapMedia(String str, String str2, String str3) {
                Intrinsics.checkNotNullParameter(str2, Constants.BRAZE_WEBVIEW_URL_EXTRA);
                this.type = str;
                this.url = str2;
                this.alt = str3;
            }

            public final String getUrl() {
                return this.url;
            }

            public final String getAlt() {
                return this.alt;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;", "", "", InAppMessageBase.ICON, "title", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getTitle", "getAlt", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Error {
            private final String alt;
            private final String icon;
            private final String title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.icon, error.icon) && Intrinsics.areEqual(this.title, error.title) && Intrinsics.areEqual(this.alt, error.alt);
            }

            public int hashCode() {
                int iHashCode = ((this.icon.hashCode() * 31) + this.title.hashCode()) * 31;
                String str = this.alt;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Error(icon=" + this.icon + ", title=" + this.title + ", alt=" + this.alt + ")";
            }

            public Error(String str, String str2, String str3) {
                Intrinsics.checkNotNullParameter(str, InAppMessageBase.ICON);
                Intrinsics.checkNotNullParameter(str2, "title");
                this.icon = str;
                this.title = str2;
                this.alt = str3;
            }

            public final String getIcon() {
                return this.icon;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getAlt() {
                return this.alt;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Content;", "", "", "header", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "getTitle", "getSubtitle", "getText", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Content {
            private final String header;
            private final String subtitle;
            private final String text;
            private final String title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Content)) {
                    return false;
                }
                Content content = (Content) other;
                return Intrinsics.areEqual(this.header, content.header) && Intrinsics.areEqual(this.title, content.title) && Intrinsics.areEqual(this.subtitle, content.subtitle) && Intrinsics.areEqual(this.text, content.text);
            }

            public int hashCode() {
                String str = this.header;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.title;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.subtitle;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.text;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                return "Content(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
            }

            public Content(String str, String str2, String str3, String str4) {
                this.header = str;
                this.title = str2;
                this.subtitle = str3;
                this.text = str4;
            }

            public final String getHeader() {
                return this.header;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$ContentAccessibility;", "", "", "header", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "getTitle", "getSubtitle", "getText", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class ContentAccessibility {
            private final String header;
            private final String subtitle;
            private final String text;
            private final String title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContentAccessibility)) {
                    return false;
                }
                ContentAccessibility contentAccessibility = (ContentAccessibility) other;
                return Intrinsics.areEqual(this.header, contentAccessibility.header) && Intrinsics.areEqual(this.title, contentAccessibility.title) && Intrinsics.areEqual(this.subtitle, contentAccessibility.subtitle) && Intrinsics.areEqual(this.text, contentAccessibility.text);
            }

            public int hashCode() {
                String str = this.header;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.title;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.subtitle;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.text;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                return "ContentAccessibility(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
            }

            public ContentAccessibility(String str, String str2, String str3, String str4) {
                this.header = str;
                this.title = str2;
                this.subtitle = str3;
                this.text = str4;
            }

            public final String getHeader() {
                return this.header;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;", "stepByStepButton", "continueButton", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;", "getStepByStepButton", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;", "getContinueButton", "Button", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Buttons {
            private final Button continueButton;
            private final Button stepByStepButton;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Buttons)) {
                    return false;
                }
                Buttons buttons = (Buttons) other;
                return Intrinsics.areEqual(this.stepByStepButton, buttons.stepByStepButton) && Intrinsics.areEqual(this.continueButton, buttons.continueButton);
            }

            public int hashCode() {
                Button button = this.stepByStepButton;
                int iHashCode = (button == null ? 0 : button.hashCode()) * 31;
                Button button2 = this.continueButton;
                return iHashCode + (button2 != null ? button2.hashCode() : 0);
            }

            public String toString() {
                return "Buttons(stepByStepButton=" + this.stepByStepButton + ", continueButton=" + this.continueButton + ")";
            }

            public Buttons(Button button, Button button2) {
                this.stepByStepButton = button;
                this.continueButton = button2;
            }

            public final Button getStepByStepButton() {
                return this.stepByStepButton;
            }

            public final Button getContinueButton() {
                return this.continueButton;
            }

            /* JADX INFO: compiled from: CheckInFlow.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Buttons$Button;", "", "", FeatureFlag.ID, "label", "alt", "Lcom/go/disney/disneycruise/common/model/Analytics;", "mobileAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getLabel", "getAlt", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getMobileAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            public static final /* data */ class Button {
                private final String alt;
                private final String id;
                private final String label;
                private final Analytics mobileAnalytics;

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Button)) {
                        return false;
                    }
                    Button button = (Button) other;
                    return Intrinsics.areEqual(this.id, button.id) && Intrinsics.areEqual(this.label, button.label) && Intrinsics.areEqual(this.alt, button.alt) && Intrinsics.areEqual(this.mobileAnalytics, button.mobileAnalytics);
                }

                public int hashCode() {
                    int iHashCode = this.id.hashCode() * 31;
                    String str = this.label;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.alt;
                    return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mobileAnalytics.hashCode();
                }

                public String toString() {
                    return "Button(id=" + this.id + ", label=" + this.label + ", alt=" + this.alt + ", mobileAnalytics=" + this.mobileAnalytics + ")";
                }

                public Button(String str, String str2, String str3, Analytics analytics) {
                    Intrinsics.checkNotNullParameter(str, FeatureFlag.ID);
                    Intrinsics.checkNotNullParameter(analytics, "mobileAnalytics");
                    this.id = str;
                    this.label = str2;
                    this.alt = str3;
                    this.mobileAnalytics = analytics;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final String getAlt() {
                    return this.alt;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CheckInFlow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$Section;", "", "", "title", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$Section$Step;", ContainerStep.STEPS, "stepsAccessibility", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getSteps", "()Ljava/util/List;", "getStepsAccessibility", "Step", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Section {
        private final List<Step> steps;
        private final List<Step> stepsAccessibility;
        private final String title;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.title, section.title) && Intrinsics.areEqual(this.steps, section.steps) && Intrinsics.areEqual(this.stepsAccessibility, section.stepsAccessibility);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Step> list = this.steps;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Step> list2 = this.stepsAccessibility;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            return "Section(title=" + this.title + ", steps=" + this.steps + ", stepsAccessibility=" + this.stepsAccessibility + ")";
        }

        public Section(String str, List<Step> list, List<Step> list2) {
            this.title = str;
            this.steps = list;
            this.stepsAccessibility = list2;
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$Section$Step;", "", "", InAppMessageBase.ICON, "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getTitle", "getSubtitle", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Step {
            private final String icon;
            private final String subtitle;
            private final String title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Step)) {
                    return false;
                }
                Step step = (Step) other;
                return Intrinsics.areEqual(this.icon, step.icon) && Intrinsics.areEqual(this.title, step.title) && Intrinsics.areEqual(this.subtitle, step.subtitle);
            }

            public int hashCode() {
                String str = this.icon;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.title;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.subtitle;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Step(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
            }

            public Step(String str, String str2, String str3) {
                this.icon = str;
                this.title = str2;
                this.subtitle = str3;
            }
        }
    }

    /* JADX INFO: compiled from: CheckInFlow.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001:\u0006456789Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b3\u00102¨\u0006:"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$HeroImage;", "heroImage", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Content;", "content", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$ContentAccessibility;", "contentAccessibility", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Instruction;", "instructions", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons;", "buttons", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "feedback", "Lcom/go/disney/disneycruise/common/model/Analytics;", "stateAnalytics", "dismissAnalytics", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$HeroImage;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Content;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$ContentAccessibility;Ljava/util/List;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$HeroImage;", "getHeroImage", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$HeroImage;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Content;", "getContent", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Content;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$ContentAccessibility;", "getContentAccessibility", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$ContentAccessibility;", "Ljava/util/List;", "getInstructions", "()Ljava/util/List;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons;", "getButtons", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "getFeedback", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "HeroImage", "Content", "ContentAccessibility", "Instruction", "Buttons", "Feedback", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class CheckInScreen {
        private final Buttons buttons;
        private final Content content;
        private final ContentAccessibility contentAccessibility;
        private final Analytics dismissAnalytics;
        private final Feedback feedback;
        private final HeroImage heroImage;
        private final List<Instruction> instructions;
        private final Analytics stateAnalytics;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInScreen)) {
                return false;
            }
            CheckInScreen checkInScreen = (CheckInScreen) other;
            return Intrinsics.areEqual(this.heroImage, checkInScreen.heroImage) && Intrinsics.areEqual(this.content, checkInScreen.content) && Intrinsics.areEqual(this.contentAccessibility, checkInScreen.contentAccessibility) && Intrinsics.areEqual(this.instructions, checkInScreen.instructions) && Intrinsics.areEqual(this.buttons, checkInScreen.buttons) && Intrinsics.areEqual(this.feedback, checkInScreen.feedback) && Intrinsics.areEqual(this.stateAnalytics, checkInScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, checkInScreen.dismissAnalytics);
        }

        public int hashCode() {
            HeroImage heroImage = this.heroImage;
            int iHashCode = (heroImage == null ? 0 : heroImage.hashCode()) * 31;
            Content content = this.content;
            int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
            ContentAccessibility contentAccessibility = this.contentAccessibility;
            int iHashCode3 = (iHashCode2 + (contentAccessibility == null ? 0 : contentAccessibility.hashCode())) * 31;
            List<Instruction> list = this.instructions;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Buttons buttons = this.buttons;
            int iHashCode5 = (iHashCode4 + (buttons == null ? 0 : buttons.hashCode())) * 31;
            Feedback feedback = this.feedback;
            return ((((iHashCode5 + (feedback != null ? feedback.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
        }

        public String toString() {
            return "CheckInScreen(heroImage=" + this.heroImage + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", instructions=" + this.instructions + ", buttons=" + this.buttons + ", feedback=" + this.feedback + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
        }

        public CheckInScreen(HeroImage heroImage, Content content, ContentAccessibility contentAccessibility, List<Instruction> list, Buttons buttons, Feedback feedback, Analytics analytics, Analytics analytics2) {
            Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
            Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
            this.heroImage = heroImage;
            this.content = content;
            this.contentAccessibility = contentAccessibility;
            this.instructions = list;
            this.buttons = buttons;
            this.feedback = feedback;
            this.stateAnalytics = analytics;
            this.dismissAnalytics = analytics2;
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$HeroImage;", "", "", FeatureFlag.ID, Constants.BRAZE_WEBVIEW_URL_EXTRA, "alt", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getUrl", "getAlt", "getTitle", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class HeroImage {
            private final String alt;
            private final String id;
            private final String title;
            private final String url;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HeroImage)) {
                    return false;
                }
                HeroImage heroImage = (HeroImage) other;
                return Intrinsics.areEqual(this.id, heroImage.id) && Intrinsics.areEqual(this.url, heroImage.url) && Intrinsics.areEqual(this.alt, heroImage.alt) && Intrinsics.areEqual(this.title, heroImage.title);
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.url.hashCode()) * 31;
                String str2 = this.alt;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.title;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "HeroImage(id=" + this.id + ", url=" + this.url + ", alt=" + this.alt + ", title=" + this.title + ")";
            }

            public HeroImage(String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(str2, Constants.BRAZE_WEBVIEW_URL_EXTRA);
                this.id = str;
                this.url = str2;
                this.alt = str3;
                this.title = str4;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Content;", "", "", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getText", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Content {
            private final String subtitle;
            private final String text;
            private final String title;

            public Content() {
                this(null, null, null, 7, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Content)) {
                    return false;
                }
                Content content = (Content) other;
                return Intrinsics.areEqual(this.title, content.title) && Intrinsics.areEqual(this.subtitle, content.subtitle) && Intrinsics.areEqual(this.text, content.text);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.subtitle;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.text;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Content(title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
            }

            public Content(String str, String str2, String str3) {
                this.title = str;
                this.subtitle = str2;
                this.text = str3;
            }

            public /* synthetic */ Content(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$ContentAccessibility;", "", "", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getText", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class ContentAccessibility {
            private final String subtitle;
            private final String text;
            private final String title;

            public ContentAccessibility() {
                this(null, null, null, 7, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContentAccessibility)) {
                    return false;
                }
                ContentAccessibility contentAccessibility = (ContentAccessibility) other;
                return Intrinsics.areEqual(this.title, contentAccessibility.title) && Intrinsics.areEqual(this.subtitle, contentAccessibility.subtitle) && Intrinsics.areEqual(this.text, contentAccessibility.text);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.subtitle;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.text;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "ContentAccessibility(title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
            }

            public ContentAccessibility(String str, String str2, String str3) {
                this.title = str;
                this.subtitle = str2;
                this.text = str3;
            }

            public /* synthetic */ ContentAccessibility(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Instruction;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Instruction {
            private final String text;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Instruction) && Intrinsics.areEqual(this.text, ((Instruction) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "Instruction(text=" + this.text + ")";
            }

            public Instruction(String str) {
                Intrinsics.checkNotNullParameter(str, "text");
                this.text = str;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dBC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;", "confirmPartyButton", "goToSettingsButton", "scanSignButton", "signScannedButton", "tryAgainButton", "doneButton", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;", "getConfirmPartyButton", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;", "getGoToSettingsButton", "getScanSignButton", "getSignScannedButton", "getTryAgainButton", "getDoneButton", "Button", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Buttons {
            private final Button confirmPartyButton;
            private final Button doneButton;
            private final Button goToSettingsButton;
            private final Button scanSignButton;
            private final Button signScannedButton;
            private final Button tryAgainButton;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Buttons)) {
                    return false;
                }
                Buttons buttons = (Buttons) other;
                return Intrinsics.areEqual(this.confirmPartyButton, buttons.confirmPartyButton) && Intrinsics.areEqual(this.goToSettingsButton, buttons.goToSettingsButton) && Intrinsics.areEqual(this.scanSignButton, buttons.scanSignButton) && Intrinsics.areEqual(this.signScannedButton, buttons.signScannedButton) && Intrinsics.areEqual(this.tryAgainButton, buttons.tryAgainButton) && Intrinsics.areEqual(this.doneButton, buttons.doneButton);
            }

            public int hashCode() {
                Button button = this.confirmPartyButton;
                int iHashCode = (button == null ? 0 : button.hashCode()) * 31;
                Button button2 = this.goToSettingsButton;
                int iHashCode2 = (iHashCode + (button2 == null ? 0 : button2.hashCode())) * 31;
                Button button3 = this.scanSignButton;
                int iHashCode3 = (iHashCode2 + (button3 == null ? 0 : button3.hashCode())) * 31;
                Button button4 = this.signScannedButton;
                int iHashCode4 = (iHashCode3 + (button4 == null ? 0 : button4.hashCode())) * 31;
                Button button5 = this.tryAgainButton;
                int iHashCode5 = (iHashCode4 + (button5 == null ? 0 : button5.hashCode())) * 31;
                Button button6 = this.doneButton;
                return iHashCode5 + (button6 != null ? button6.hashCode() : 0);
            }

            public String toString() {
                return "Buttons(confirmPartyButton=" + this.confirmPartyButton + ", goToSettingsButton=" + this.goToSettingsButton + ", scanSignButton=" + this.scanSignButton + ", signScannedButton=" + this.signScannedButton + ", tryAgainButton=" + this.tryAgainButton + ", doneButton=" + this.doneButton + ")";
            }

            public Buttons(Button button, Button button2, Button button3, Button button4, Button button5, Button button6) {
                this.confirmPartyButton = button;
                this.goToSettingsButton = button2;
                this.scanSignButton = button3;
                this.signScannedButton = button4;
                this.tryAgainButton = button5;
                this.doneButton = button6;
            }

            /* JADX INFO: compiled from: CheckInFlow.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Buttons$Button;", "", "", FeatureFlag.ID, "alt", "label", "Lcom/go/disney/disneycruise/common/model/Analytics;", "mobileAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getAlt", "getLabel", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getMobileAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            public static final /* data */ class Button {
                private final String alt;
                private final String id;
                private final String label;
                private final Analytics mobileAnalytics;

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Button)) {
                        return false;
                    }
                    Button button = (Button) other;
                    return Intrinsics.areEqual(this.id, button.id) && Intrinsics.areEqual(this.alt, button.alt) && Intrinsics.areEqual(this.label, button.label) && Intrinsics.areEqual(this.mobileAnalytics, button.mobileAnalytics);
                }

                public int hashCode() {
                    int iHashCode = this.id.hashCode() * 31;
                    String str = this.alt;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.label;
                    return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mobileAnalytics.hashCode();
                }

                public String toString() {
                    return "Button(id=" + this.id + ", alt=" + this.alt + ", label=" + this.label + ", mobileAnalytics=" + this.mobileAnalytics + ")";
                }

                public Button(String str, String str2, String str3, Analytics analytics) {
                    Intrinsics.checkNotNullParameter(str, FeatureFlag.ID);
                    Intrinsics.checkNotNullParameter(analytics, "mobileAnalytics");
                    this.id = str;
                    this.alt = str2;
                    this.label = str3;
                    this.mobileAnalytics = analytics;
                }
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "success", "error", "processing", "errorDrillClosed", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "getSuccess", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "getError", "getProcessing", "getErrorDrillClosed", "State", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Feedback {
            private final State error;
            private final State errorDrillClosed;
            private final State processing;
            private final State success;

            public Feedback() {
                this(null, null, null, null, 15, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Feedback)) {
                    return false;
                }
                Feedback feedback = (Feedback) other;
                return Intrinsics.areEqual(this.success, feedback.success) && Intrinsics.areEqual(this.error, feedback.error) && Intrinsics.areEqual(this.processing, feedback.processing) && Intrinsics.areEqual(this.errorDrillClosed, feedback.errorDrillClosed);
            }

            public int hashCode() {
                State state = this.success;
                int iHashCode = (state == null ? 0 : state.hashCode()) * 31;
                State state2 = this.error;
                int iHashCode2 = (iHashCode + (state2 == null ? 0 : state2.hashCode())) * 31;
                State state3 = this.processing;
                int iHashCode3 = (iHashCode2 + (state3 == null ? 0 : state3.hashCode())) * 31;
                State state4 = this.errorDrillClosed;
                return iHashCode3 + (state4 != null ? state4.hashCode() : 0);
            }

            public String toString() {
                return "Feedback(success=" + this.success + ", error=" + this.error + ", processing=" + this.processing + ", errorDrillClosed=" + this.errorDrillClosed + ")";
            }

            public Feedback(State state, State state2, State state3, State state4) {
                this.success = state;
                this.error = state2;
                this.processing = state3;
                this.errorDrillClosed = state4;
            }

            public /* synthetic */ Feedback(State state, State state2, State state3, State state4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : state, (i & 2) != 0 ? null : state2, (i & 4) != 0 ? null : state3, (i & 8) != 0 ? null : state4);
            }

            public final State getSuccess() {
                return this.success;
            }

            public final State getProcessing() {
                return this.processing;
            }

            public final State getErrorDrillClosed() {
                return this.errorDrillClosed;
            }

            /* JADX INFO: compiled from: CheckInFlow.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "", "", InAppMessageBase.ICON, "title", "subtitle", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getTitle", "getSubtitle", "getAlt", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            public static final /* data */ class State {
                private final String alt;
                private final String icon;
                private final String subtitle;
                private final String title;

                public State() {
                    this(null, null, null, null, 15, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof State)) {
                        return false;
                    }
                    State state = (State) other;
                    return Intrinsics.areEqual(this.icon, state.icon) && Intrinsics.areEqual(this.title, state.title) && Intrinsics.areEqual(this.subtitle, state.subtitle) && Intrinsics.areEqual(this.alt, state.alt);
                }

                public int hashCode() {
                    String str = this.icon;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.title;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.subtitle;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.alt;
                    return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    return "State(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", alt=" + this.alt + ")";
                }

                public State(String str, String str2, String str3, String str4) {
                    this.icon = str;
                    this.title = str2;
                    this.subtitle = str3;
                    this.alt = str4;
                }

                public /* synthetic */ State(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
                }

                public final String getIcon() {
                    return this.icon;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getAlt() {
                    return this.alt;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CheckInFlow.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0002()BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b'\u0010%¨\u0006*"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$ViewFinderImage;", "viewFinderImage", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;", "content", "contentAccessibility", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "feedback", "Lcom/go/disney/disneycruise/common/model/Analytics;", "stateAnalytics", "dismissAnalytics", "successScanningAnalytics", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$ViewFinderImage;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$ViewFinderImage;", "getViewFinderImage", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$ViewFinderImage;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;", "getContent", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;", "getContentAccessibility", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "getFeedback", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback;", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getSuccessScanningAnalytics", "ViewFinderImage", "Content", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ScanSign {
        private final Content content;
        private final Content contentAccessibility;
        private final Analytics dismissAnalytics;
        private final CheckInScreen.Feedback feedback;
        private final Analytics stateAnalytics;
        private final Analytics successScanningAnalytics;
        private final ViewFinderImage viewFinderImage;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanSign)) {
                return false;
            }
            ScanSign scanSign = (ScanSign) other;
            return Intrinsics.areEqual(this.viewFinderImage, scanSign.viewFinderImage) && Intrinsics.areEqual(this.content, scanSign.content) && Intrinsics.areEqual(this.contentAccessibility, scanSign.contentAccessibility) && Intrinsics.areEqual(this.feedback, scanSign.feedback) && Intrinsics.areEqual(this.stateAnalytics, scanSign.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, scanSign.dismissAnalytics) && Intrinsics.areEqual(this.successScanningAnalytics, scanSign.successScanningAnalytics);
        }

        public int hashCode() {
            ViewFinderImage viewFinderImage = this.viewFinderImage;
            int iHashCode = (viewFinderImage == null ? 0 : viewFinderImage.hashCode()) * 31;
            Content content = this.content;
            int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
            Content content2 = this.contentAccessibility;
            int iHashCode3 = (iHashCode2 + (content2 == null ? 0 : content2.hashCode())) * 31;
            CheckInScreen.Feedback feedback = this.feedback;
            int iHashCode4 = (iHashCode3 + (feedback == null ? 0 : feedback.hashCode())) * 31;
            Analytics analytics = this.stateAnalytics;
            int iHashCode5 = (iHashCode4 + (analytics == null ? 0 : analytics.hashCode())) * 31;
            Analytics analytics2 = this.dismissAnalytics;
            int iHashCode6 = (iHashCode5 + (analytics2 == null ? 0 : analytics2.hashCode())) * 31;
            Analytics analytics3 = this.successScanningAnalytics;
            return iHashCode6 + (analytics3 != null ? analytics3.hashCode() : 0);
        }

        public String toString() {
            return "ScanSign(viewFinderImage=" + this.viewFinderImage + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", feedback=" + this.feedback + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", successScanningAnalytics=" + this.successScanningAnalytics + ")";
        }

        public ScanSign(ViewFinderImage viewFinderImage, Content content, Content content2, CheckInScreen.Feedback feedback, Analytics analytics, Analytics analytics2, Analytics analytics3) {
            this.viewFinderImage = viewFinderImage;
            this.content = content;
            this.contentAccessibility = content2;
            this.feedback = feedback;
            this.stateAnalytics = analytics;
            this.dismissAnalytics = analytics2;
            this.successScanningAnalytics = analytics3;
        }

        public final Content getContent() {
            return this.content;
        }

        public final Content getContentAccessibility() {
            return this.contentAccessibility;
        }

        public final CheckInScreen.Feedback getFeedback() {
            return this.feedback;
        }

        public final Analytics getStateAnalytics() {
            return this.stateAnalytics;
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$ViewFinderImage;", "", "", FeatureFlag.ID, Constants.BRAZE_WEBVIEW_URL_EXTRA, "alt", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getUrl", "getAlt", "getTitle", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class ViewFinderImage {
            private final String alt;
            private final String id;
            private final String title;
            private final String url;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ViewFinderImage)) {
                    return false;
                }
                ViewFinderImage viewFinderImage = (ViewFinderImage) other;
                return Intrinsics.areEqual(this.id, viewFinderImage.id) && Intrinsics.areEqual(this.url, viewFinderImage.url) && Intrinsics.areEqual(this.alt, viewFinderImage.alt) && Intrinsics.areEqual(this.title, viewFinderImage.title);
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.url;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.alt;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.title;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                return "ViewFinderImage(id=" + this.id + ", url=" + this.url + ", alt=" + this.alt + ", title=" + this.title + ")";
            }

            public ViewFinderImage(String str, String str2, String str3, String str4) {
                this.id = str;
                this.url = str2;
                this.alt = str3;
                this.title = str4;
            }
        }

        /* JADX INFO: compiled from: CheckInFlow.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign$Content;", "", "", "title", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Content {
            private final String title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.areEqual(this.title, ((Content) other).title);
            }

            public int hashCode() {
                String str = this.title;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Content(title=" + this.title + ")";
            }

            public Content(String str) {
                this.title = str;
            }
        }
    }
}
