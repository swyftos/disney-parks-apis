package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001HB}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010+J\u009e\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010;J\u0006\u0010<\u001a\u00020=J\u0013\u0010>\u001a\u00020\t2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020=HÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001J\u0016\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020=R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "Landroid/os/Parcelable;", "queueId", "", "displayType", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;", "groupingId", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "isAvailable", "", "waitTime", "availableTime", "Ljava/time/LocalTime;", "preExistingPlan", "unavailableReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVQUnavailableReason;", "regionId", "acceptingPartyCreation", "preexistingPlanData", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue$VQPreexistingPlanData;", "vqDeeplink", "planningPartyPreselection", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;ZLjava/lang/String;Ljava/time/LocalTime;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVQUnavailableReason;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue$VQPreexistingPlanData;Ljava/lang/String;Ljava/lang/Boolean;)V", "getQueueId", "()Ljava/lang/String;", "getDisplayType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;", "getGroupingId", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "()Z", "getWaitTime", "getAvailableTime", "()Ljava/time/LocalTime;", "getPreExistingPlan", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVQUnavailableReason;", "getRegionId", "getAcceptingPartyCreation", "getPreexistingPlanData", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue$VQPreexistingPlanData;", "getVqDeeplink", "getPlanningPartyPreselection", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueDisplayType;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;ZLjava/lang/String;Ljava/time/LocalTime;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVQUnavailableReason;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue$VQPreexistingPlanData;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VQPreexistingPlanData", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionVirtualQueue implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionVirtualQueue> CREATOR = new Creator();
    private final boolean acceptingPartyCreation;

    @Nullable
    private final LocalTime availableTime;

    @NotNull
    private final OrionVirtualQueueDisplayType displayType;

    @NotNull
    private final OrionVirtualQueueGroupingIdentifier groupingId;
    private final boolean isAvailable;

    @Nullable
    private final Boolean planningPartyPreselection;
    private final boolean preExistingPlan;

    @Nullable
    private final VQPreexistingPlanData preexistingPlanData;

    @Nullable
    private final String queueId;

    @Nullable
    private final String regionId;

    @Nullable
    private final OrionVQUnavailableReason unavailableReason;

    @NotNull
    private final String vqDeeplink;

    @Nullable
    private final String waitTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionVirtualQueue> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to calculate best type for var: r15v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: android.os.Parcelable$Creator<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue$VQPreexistingPlanData>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: android.os.Parcelable$Creator<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue$VQPreexistingPlanData>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v8 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: java.lang.Object
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 5 more
            */
        @Override // android.os.Parcelable.Creator
        public final com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue createFromParcel(android.os.Parcel r19) {
            /*
                r18 = this;
                r0 = r19
                java.lang.String r1 = "parcel"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue r2 = new com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue
                java.lang.String r3 = r0.readString()
                java.lang.String r1 = r0.readString()
                com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType r4 = com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType.valueOf(r1)
                android.os.Parcelable$Creator<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier> r1 = com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier.CREATOR
                java.lang.Object r1 = r1.createFromParcel(r0)
                r5 = r1
                com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier r5 = (com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier) r5
                int r1 = r0.readInt()
                r6 = 0
                r7 = 1
                if (r1 == 0) goto L2a
                r1 = r6
                r6 = r7
                r8 = r6
                goto L2c
            L2a:
                r1 = r6
                r8 = r7
            L2c:
                java.lang.String r7 = r0.readString()
                java.io.Serializable r9 = r0.readSerializable()
                java.time.LocalTime r9 = (java.time.LocalTime) r9
                int r10 = r0.readInt()
                if (r10 == 0) goto L40
                r10 = r8
                r8 = r9
                r9 = r10
                goto L43
            L40:
                r10 = r8
                r8 = r9
                r9 = r1
            L43:
                int r11 = r0.readInt()
                r12 = 0
                if (r11 != 0) goto L4c
                r11 = r12
                goto L54
            L4c:
                java.lang.String r11 = r0.readString()
                com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVQUnavailableReason r11 = com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVQUnavailableReason.valueOf(r11)
            L54:
                java.lang.String r13 = r0.readString()
                int r14 = r0.readInt()
                if (r14 == 0) goto L61
                r14 = r12
                r12 = r10
                goto L63
            L61:
                r14 = r12
                r12 = r1
            L63:
                int r15 = r0.readInt()
                if (r15 != 0) goto L6b
                r15 = r14
                goto L71
            L6b:
                android.os.Parcelable$Creator<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue$VQPreexistingPlanData> r15 = com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue.VQPreexistingPlanData.CREATOR
                java.lang.Object r15 = r15.createFromParcel(r0)
            L71:
                com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue$VQPreexistingPlanData r15 = (com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue.VQPreexistingPlanData) r15
                r16 = r14
                java.lang.String r14 = r0.readString()
                int r17 = r0.readInt()
                if (r17 != 0) goto L85
                r10 = r11
                r11 = r13
                r13 = r15
                r15 = r16
                goto L94
            L85:
                int r0 = r0.readInt()
                if (r0 == 0) goto L8c
                r1 = r10
            L8c:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                r10 = r11
                r11 = r13
                r13 = r15
                r15 = r0
            L94:
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue.Creator.createFromParcel(android.os.Parcel):com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionVirtualQueue[] newArray(int i) {
            return new OrionVirtualQueue[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u0003J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue$VQPreexistingPlanData;", "Landroid/os/Parcelable;", "id", "", EADetailsManagerImpl.TYPE, "", "name", "positionHash", "status", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "customName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;Ljava/lang/String;)V", "getId", "()I", "getType", "()Ljava/lang/String;", "getName", "getPositionHash", "getStatus", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MAVirtualQueueEntitlementPlan$VirtualQueueStatus;", "getCustomName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VQPreexistingPlanData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<VQPreexistingPlanData> CREATOR = new Creator();

        @Nullable
        private final String customName;
        private final int id;

        @Nullable
        private final String name;

        @NotNull
        private final String positionHash;

        @Nullable
        private final MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus status;

        @NotNull
        private final String type;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<VQPreexistingPlanData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VQPreexistingPlanData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new VQPreexistingPlanData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.valueOf(parcel.readString()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VQPreexistingPlanData[] newArray(int i) {
                return new VQPreexistingPlanData[i];
            }
        }

        public VQPreexistingPlanData(int i, @NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatus, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.TYPE);
            Intrinsics.checkNotNullParameter(str3, "positionHash");
            this.id = i;
            this.type = str;
            this.name = str2;
            this.positionHash = str3;
            this.status = virtualQueueStatus;
            this.customName = str4;
        }

        public static /* synthetic */ VQPreexistingPlanData copy$default(VQPreexistingPlanData vQPreexistingPlanData, int i, String str, String str2, String str3, MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatus, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = vQPreexistingPlanData.id;
            }
            if ((i2 & 2) != 0) {
                str = vQPreexistingPlanData.type;
            }
            if ((i2 & 4) != 0) {
                str2 = vQPreexistingPlanData.name;
            }
            if ((i2 & 8) != 0) {
                str3 = vQPreexistingPlanData.positionHash;
            }
            if ((i2 & 16) != 0) {
                virtualQueueStatus = vQPreexistingPlanData.status;
            }
            if ((i2 & 32) != 0) {
                str4 = vQPreexistingPlanData.customName;
            }
            MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatus2 = virtualQueueStatus;
            String str5 = str4;
            return vQPreexistingPlanData.copy(i, str, str2, str3, virtualQueueStatus2, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPositionHash() {
            return this.positionHash;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCustomName() {
            return this.customName;
        }

        @NotNull
        public final VQPreexistingPlanData copy(int id, @NotNull String type, @Nullable String name, @NotNull String positionHash, @Nullable MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus status, @Nullable String customName) {
            Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
            Intrinsics.checkNotNullParameter(positionHash, "positionHash");
            return new VQPreexistingPlanData(id, type, name, positionHash, status, customName);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VQPreexistingPlanData)) {
                return false;
            }
            VQPreexistingPlanData vQPreexistingPlanData = (VQPreexistingPlanData) other;
            return this.id == vQPreexistingPlanData.id && Intrinsics.areEqual(this.type, vQPreexistingPlanData.type) && Intrinsics.areEqual(this.name, vQPreexistingPlanData.name) && Intrinsics.areEqual(this.positionHash, vQPreexistingPlanData.positionHash) && this.status == vQPreexistingPlanData.status && Intrinsics.areEqual(this.customName, vQPreexistingPlanData.customName);
        }

        @Nullable
        public final String getCustomName() {
            return this.customName;
        }

        public final int getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getPositionHash() {
            return this.positionHash;
        }

        @Nullable
        public final MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus getStatus() {
            return this.status;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.positionHash.hashCode()) * 31;
            MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatus = this.status;
            int iHashCode3 = (iHashCode2 + (virtualQueueStatus == null ? 0 : virtualQueueStatus.hashCode())) * 31;
            String str2 = this.customName;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VQPreexistingPlanData(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", positionHash=" + this.positionHash + ", status=" + this.status + ", customName=" + this.customName + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.id);
            dest.writeString(this.type);
            dest.writeString(this.name);
            dest.writeString(this.positionHash);
            MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatus = this.status;
            if (virtualQueueStatus == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(virtualQueueStatus.name());
            }
            dest.writeString(this.customName);
        }
    }

    public OrionVirtualQueue(@Nullable String str, @NotNull OrionVirtualQueueDisplayType orionVirtualQueueDisplayType, @NotNull OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier, boolean z, @Nullable String str2, @Nullable LocalTime localTime, boolean z2, @Nullable OrionVQUnavailableReason orionVQUnavailableReason, @Nullable String str3, boolean z3, @Nullable VQPreexistingPlanData vQPreexistingPlanData, @NotNull String str4, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(orionVirtualQueueDisplayType, "displayType");
        Intrinsics.checkNotNullParameter(orionVirtualQueueGroupingIdentifier, "groupingId");
        Intrinsics.checkNotNullParameter(str4, "vqDeeplink");
        this.queueId = str;
        this.displayType = orionVirtualQueueDisplayType;
        this.groupingId = orionVirtualQueueGroupingIdentifier;
        this.isAvailable = z;
        this.waitTime = str2;
        this.availableTime = localTime;
        this.preExistingPlan = z2;
        this.unavailableReason = orionVQUnavailableReason;
        this.regionId = str3;
        this.acceptingPartyCreation = z3;
        this.preexistingPlanData = vQPreexistingPlanData;
        this.vqDeeplink = str4;
        this.planningPartyPreselection = bool;
    }

    public static /* synthetic */ OrionVirtualQueue copy$default(OrionVirtualQueue orionVirtualQueue, String str, OrionVirtualQueueDisplayType orionVirtualQueueDisplayType, OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier, boolean z, String str2, LocalTime localTime, boolean z2, OrionVQUnavailableReason orionVQUnavailableReason, String str3, boolean z3, VQPreexistingPlanData vQPreexistingPlanData, String str4, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionVirtualQueue.queueId;
        }
        return orionVirtualQueue.copy(str, (i & 2) != 0 ? orionVirtualQueue.displayType : orionVirtualQueueDisplayType, (i & 4) != 0 ? orionVirtualQueue.groupingId : orionVirtualQueueGroupingIdentifier, (i & 8) != 0 ? orionVirtualQueue.isAvailable : z, (i & 16) != 0 ? orionVirtualQueue.waitTime : str2, (i & 32) != 0 ? orionVirtualQueue.availableTime : localTime, (i & 64) != 0 ? orionVirtualQueue.preExistingPlan : z2, (i & 128) != 0 ? orionVirtualQueue.unavailableReason : orionVQUnavailableReason, (i & 256) != 0 ? orionVirtualQueue.regionId : str3, (i & 512) != 0 ? orionVirtualQueue.acceptingPartyCreation : z3, (i & 1024) != 0 ? orionVirtualQueue.preexistingPlanData : vQPreexistingPlanData, (i & 2048) != 0 ? orionVirtualQueue.vqDeeplink : str4, (i & 4096) != 0 ? orionVirtualQueue.planningPartyPreselection : bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final VQPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getVqDeeplink() {
        return this.vqDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionVirtualQueueDisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionVirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionVQUnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final OrionVirtualQueue copy(@Nullable String queueId, @NotNull OrionVirtualQueueDisplayType displayType, @NotNull OrionVirtualQueueGroupingIdentifier groupingId, boolean isAvailable, @Nullable String waitTime, @Nullable LocalTime availableTime, boolean preExistingPlan, @Nullable OrionVQUnavailableReason unavailableReason, @Nullable String regionId, boolean acceptingPartyCreation, @Nullable VQPreexistingPlanData preexistingPlanData, @NotNull String vqDeeplink, @Nullable Boolean planningPartyPreselection) {
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(groupingId, "groupingId");
        Intrinsics.checkNotNullParameter(vqDeeplink, "vqDeeplink");
        return new OrionVirtualQueue(queueId, displayType, groupingId, isAvailable, waitTime, availableTime, preExistingPlan, unavailableReason, regionId, acceptingPartyCreation, preexistingPlanData, vqDeeplink, planningPartyPreselection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionVirtualQueue)) {
            return false;
        }
        OrionVirtualQueue orionVirtualQueue = (OrionVirtualQueue) other;
        return Intrinsics.areEqual(this.queueId, orionVirtualQueue.queueId) && this.displayType == orionVirtualQueue.displayType && Intrinsics.areEqual(this.groupingId, orionVirtualQueue.groupingId) && this.isAvailable == orionVirtualQueue.isAvailable && Intrinsics.areEqual(this.waitTime, orionVirtualQueue.waitTime) && Intrinsics.areEqual(this.availableTime, orionVirtualQueue.availableTime) && this.preExistingPlan == orionVirtualQueue.preExistingPlan && this.unavailableReason == orionVirtualQueue.unavailableReason && Intrinsics.areEqual(this.regionId, orionVirtualQueue.regionId) && this.acceptingPartyCreation == orionVirtualQueue.acceptingPartyCreation && Intrinsics.areEqual(this.preexistingPlanData, orionVirtualQueue.preexistingPlanData) && Intrinsics.areEqual(this.vqDeeplink, orionVirtualQueue.vqDeeplink) && Intrinsics.areEqual(this.planningPartyPreselection, orionVirtualQueue.planningPartyPreselection);
    }

    public final boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    @Nullable
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @NotNull
    public final OrionVirtualQueueDisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    public final OrionVirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @Nullable
    public final Boolean getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    public final VQPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final String getRegionId() {
        return this.regionId;
    }

    @Nullable
    public final OrionVQUnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @NotNull
    public final String getVqDeeplink() {
        return this.vqDeeplink;
    }

    @Nullable
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.displayType.hashCode()) * 31) + this.groupingId.hashCode()) * 31) + Boolean.hashCode(this.isAvailable)) * 31;
        String str2 = this.waitTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalTime localTime = this.availableTime;
        int iHashCode3 = (((iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31) + Boolean.hashCode(this.preExistingPlan)) * 31;
        OrionVQUnavailableReason orionVQUnavailableReason = this.unavailableReason;
        int iHashCode4 = (iHashCode3 + (orionVQUnavailableReason == null ? 0 : orionVQUnavailableReason.hashCode())) * 31;
        String str3 = this.regionId;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.acceptingPartyCreation)) * 31;
        VQPreexistingPlanData vQPreexistingPlanData = this.preexistingPlanData;
        int iHashCode6 = (((iHashCode5 + (vQPreexistingPlanData == null ? 0 : vQPreexistingPlanData.hashCode())) * 31) + this.vqDeeplink.hashCode()) * 31;
        Boolean bool = this.planningPartyPreselection;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "OrionVirtualQueue(queueId=" + this.queueId + ", displayType=" + this.displayType + ", groupingId=" + this.groupingId + ", isAvailable=" + this.isAvailable + ", waitTime=" + this.waitTime + ", availableTime=" + this.availableTime + ", preExistingPlan=" + this.preExistingPlan + ", unavailableReason=" + this.unavailableReason + ", regionId=" + this.regionId + ", acceptingPartyCreation=" + this.acceptingPartyCreation + ", preexistingPlanData=" + this.preexistingPlanData + ", vqDeeplink=" + this.vqDeeplink + ", planningPartyPreselection=" + this.planningPartyPreselection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.queueId);
        dest.writeString(this.displayType.name());
        this.groupingId.writeToParcel(dest, flags);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeString(this.waitTime);
        dest.writeSerializable(this.availableTime);
        dest.writeInt(this.preExistingPlan ? 1 : 0);
        OrionVQUnavailableReason orionVQUnavailableReason = this.unavailableReason;
        if (orionVQUnavailableReason == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(orionVQUnavailableReason.name());
        }
        dest.writeString(this.regionId);
        dest.writeInt(this.acceptingPartyCreation ? 1 : 0);
        VQPreexistingPlanData vQPreexistingPlanData = this.preexistingPlanData;
        if (vQPreexistingPlanData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            vQPreexistingPlanData.writeToParcel(dest, flags);
        }
        dest.writeString(this.vqDeeplink);
        Boolean bool = this.planningPartyPreselection;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
