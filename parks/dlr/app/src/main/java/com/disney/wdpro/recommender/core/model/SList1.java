package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\bB\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0097\b\u0018\u0000 M2\u00020\u0001:\u0003KLMBÅ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\b\u00101\u001a\u00020\u0005H\u0016J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jò\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b%\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b'\u0010\u001aR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001d¨\u0006N"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/SList1;", "", RecommenderThemerConstants.ORDER, "", RecommenderThemerConstants.TYPE, "", "subOrder", RecommenderThemerConstants.MODULE_TITLE, "segmentation", "oneSourceID", "section", "waitTime", "searchTime", "timeWindow", "reservationCreationTime", "displayPrice", "pricePer", "mustDo", "bookedEntitlementStatus", "partySizeMakeupData", "conflict", "conflictOneSourceId", "conflictTrigger", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Ljava/lang/String;", "getSubOrder", "setSubOrder", "(Ljava/lang/Integer;)V", "getModuleTitle", "getSegmentation", "getOneSourceID", "getSection", "getWaitTime", "getSearchTime", "getTimeWindow", "getReservationCreationTime", "getDisplayPrice", "getPricePer", "getMustDo", "getBookedEntitlementStatus", "getPartySizeMakeupData", "getConflict", "getConflictOneSourceId", "getConflictTrigger", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/model/SList1;", "equals", "", "other", "hashCode", "Builder", "ItinerarySListType", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSList1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SList1.kt\ncom/disney/wdpro/recommender/core/model/SList1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public /* data */ class SList1 {

    @NotNull
    public static final String MULTIPLE = "multiple";

    @NotNull
    public static final String SECTION_FUTURE_PLANS = "Future Plans";

    @NotNull
    public static final String SEGMENTATION_ALL = "All";

    @Nullable
    private final String bookedEntitlementStatus;

    @Nullable
    private final String conflict;

    @Nullable
    private final String conflictOneSourceId;

    @Nullable
    private final String conflictTrigger;

    @Nullable
    private final String displayPrice;

    @Nullable
    private final String moduleTitle;

    @Nullable
    private final String mustDo;

    @Nullable
    private final String oneSourceID;

    @Nullable
    private final Integer order;

    @Nullable
    private final String partySizeMakeupData;

    @Nullable
    private final String pricePer;

    @Nullable
    private final String reservationCreationTime;

    @Nullable
    private final String searchTime;

    @Nullable
    private final String section;

    @Nullable
    private final String segmentation;

    @Nullable
    private Integer subOrder;

    @Nullable
    private final Integer timeWindow;

    @Nullable
    private final String type;

    @Nullable
    private final Integer waitTime;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0016J\u0017\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010!J\u0012\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010!J\u0012\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\"\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010!J\u0012\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016J\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010!J\u0012\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010#J\u0012\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010\u001c\u001a\u00020\u00002\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016J\n\u0010%\u001a\u0004\u0018\u00010\bH\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "Ljava/io/Serializable;", "<init>", "()V", RecommenderThemerConstants.ORDER, "", "Ljava/lang/Integer;", RecommenderThemerConstants.TYPE, "", "subOrder", RecommenderThemerConstants.MODULE_TITLE, "segmentation", "oneSourceID", "section", "waitTime", "searchTime", "timeWindow", "reservationCreationTime", "displayPrice", "pricePer", "", "Ljava/lang/Float;", "mustDo", "bookedEntitlementStatus", "partySizeMakeupData", "conflict", "conflictOneSourceId", "conflictTrigger", "itinerarySListTypes", "", "Lcom/disney/wdpro/recommender/core/model/SList1$ItinerarySListType;", "build", "Lcom/disney/wdpro/recommender/core/model/SList1;", "(Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "oneSourceId", "(Ljava/lang/Float;)Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "itinerarySListType", "getTypes", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class Builder implements Serializable {
        public static final int $stable = 8;

        @Nullable
        private List<? extends ItinerarySListType> itinerarySListTypes;

        @Nullable
        private Integer order;

        @Nullable
        private Float pricePer;

        @Nullable
        private Integer subOrder;

        @Nullable
        private Integer timeWindow;

        @Nullable
        private Integer waitTime;

        @Nullable
        private String type = "";

        @Nullable
        private String moduleTitle = "";

        @Nullable
        private String segmentation = "";

        @Nullable
        private String oneSourceID = "";

        @Nullable
        private String section = "";

        @Nullable
        private String searchTime = "";

        @Nullable
        private String reservationCreationTime = "";

        @Nullable
        private String displayPrice = "";

        @NotNull
        private String mustDo = "";

        @Nullable
        private String bookedEntitlementStatus = "";

        @Nullable
        private String partySizeMakeupData = "";

        @Nullable
        private String conflict = "";

        @Nullable
        private String conflictOneSourceId = "";

        @Nullable
        private String conflictTrigger = "";

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence getTypes$lambda$0(ItinerarySListType itinerarySListType) {
            Intrinsics.checkNotNullParameter(itinerarySListType, "it");
            return itinerarySListType.getValue();
        }

        @NotNull
        public Builder bookedEntitlementStatus(@Nullable String bookedEntitlementStatus) {
            this.bookedEntitlementStatus = bookedEntitlementStatus;
            return this;
        }

        @NotNull
        public SList1 build() {
            String str;
            Float f = this.pricePer;
            if (f != null) {
                String str2 = String.format(RecommenderConstants.PRICE_FORMAT, Arrays.copyOf(new Object[]{Float.valueOf(f.floatValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str = str2;
            } else {
                str = null;
            }
            Integer num = this.order;
            String types = getTypes();
            Integer num2 = this.subOrder;
            String str3 = this.moduleTitle;
            String strReplace$default = str3 != null ? StringsKt.replace$default(str3, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            String str4 = this.segmentation;
            String str5 = this.oneSourceID;
            String str6 = this.section;
            String strReplace$default2 = str6 != null ? StringsKt.replace$default(str6, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            Integer num3 = this.waitTime;
            String str7 = this.searchTime;
            String strReplace$default3 = str7 != null ? StringsKt.replace$default(str7, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            Integer num4 = this.timeWindow;
            String str8 = this.reservationCreationTime;
            String strReplace$default4 = str8 != null ? StringsKt.replace$default(str8, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            String str9 = this.displayPrice;
            String str10 = this.mustDo;
            String str11 = this.bookedEntitlementStatus;
            String strReplace$default5 = str11 != null ? StringsKt.replace$default(str11, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            String str12 = this.partySizeMakeupData;
            String strReplace$default6 = str12 != null ? StringsKt.replace$default(str12, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            String str13 = this.conflict;
            String strReplace$default7 = str13 != null ? StringsKt.replace$default(str13, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
            String str14 = this.conflictOneSourceId;
            String str15 = this.conflictTrigger;
            return new SList1(num, types, num2, strReplace$default, str4, str5, strReplace$default2, num3, strReplace$default3, num4, strReplace$default4, str9, str, str10, strReplace$default5, strReplace$default6, strReplace$default7, str14, str15 != null ? StringsKt.replace$default(str15, RecommenderConstants.COLON, "", false, 4, (Object) null) : null);
        }

        @NotNull
        public Builder conflict(@Nullable String conflict) {
            this.conflict = conflict;
            return this;
        }

        @NotNull
        public Builder conflictOneSourceId(@Nullable String conflictOneSourceId) {
            if (conflictOneSourceId != null) {
                this.conflictOneSourceId = conflictOneSourceId;
            }
            return this;
        }

        @NotNull
        public Builder conflictTrigger(@Nullable String conflictTrigger) {
            this.conflictTrigger = conflictTrigger;
            return this;
        }

        @NotNull
        public Builder displayPrice(@Nullable String displayPrice) {
            if (displayPrice != null) {
                this.displayPrice = displayPrice;
            }
            return this;
        }

        @Nullable
        public String getTypes() {
            List<? extends ItinerarySListType> list = this.itinerarySListTypes;
            String strJoinToString$default = list != null ? CollectionsKt.joinToString$default(list, RecommenderConstants.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: n50.a
                public final Object invoke(Object obj) {
                    return SList1.Builder.getTypes$lambda$0((SList1.ItinerarySListType) obj);
                }
            }, 30, (Object) null) : null;
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
            String str = this.type;
            if (str != null) {
                return StringsKt.replace$default(str, RecommenderConstants.COLON, "", false, 4, (Object) null);
            }
            return null;
        }

        @NotNull
        public Builder itinerarySListType(@Nullable ItinerarySListType itinerarySListType) {
            if (itinerarySListType != null) {
                this.itinerarySListTypes = CollectionsKt.listOf(itinerarySListType);
            }
            return this;
        }

        @NotNull
        public Builder itinerarySListTypes(@Nullable List<? extends ItinerarySListType> itinerarySListTypes) {
            this.itinerarySListTypes = itinerarySListTypes;
            return this;
        }

        @NotNull
        public Builder moduleTitle(@Nullable String moduleTitle) {
            this.moduleTitle = moduleTitle;
            return this;
        }

        @NotNull
        public Builder mustDo(@Nullable String mustDo) {
            if (mustDo != null) {
                this.mustDo = mustDo;
            }
            return this;
        }

        @NotNull
        public Builder oneSourceId(@Nullable String oneSourceID) {
            if (oneSourceID != null) {
                this.oneSourceID = oneSourceID;
            }
            return this;
        }

        @NotNull
        public Builder order(@Nullable Integer order) {
            this.order = order;
            return this;
        }

        @NotNull
        public Builder partySizeMakeupData(@Nullable String partySizeMakeupData) {
            this.partySizeMakeupData = partySizeMakeupData;
            return this;
        }

        @NotNull
        public Builder pricePer(@Nullable Float pricePer) {
            this.pricePer = pricePer;
            return this;
        }

        @NotNull
        public Builder reservationCreationTime(@Nullable String reservationCreationTime) {
            this.reservationCreationTime = reservationCreationTime;
            return this;
        }

        @NotNull
        public Builder searchTime(@Nullable String searchTime) {
            this.searchTime = searchTime;
            return this;
        }

        @NotNull
        public Builder section(@Nullable String section) {
            this.section = section;
            return this;
        }

        @NotNull
        public Builder segmentation(@Nullable String segmentation) {
            this.segmentation = segmentation;
            return this;
        }

        @NotNull
        public Builder subOrder(@Nullable Integer subOrder) {
            this.subOrder = subOrder;
            return this;
        }

        @NotNull
        public Builder timeWindow(@Nullable Integer timeWindow) {
            this.timeWindow = timeWindow;
            return this;
        }

        @NotNull
        public Builder type(@Nullable String type) {
            this.type = type;
            return this;
        }

        @NotNull
        public Builder waitTime(@Nullable Integer waitTime) {
            this.waitTime = waitTime;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/SList1$ItinerarySListType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "RES", "DPP", "PR", "VQ", "SB", "MO", "LL", "EA", "TSR", "OFFER", "ENTITLEMENT", "PH", "LINK", "DPI", "HELP", "EEXP", "RA", "NOTE", "QSR", "NSFP", "CD", "AUDIO_TOUR", "LOC", "CONFLICT", "WHY", "FNF", "TIPS", "ACCSBL", "UNKNOWN", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ItinerarySListType {
        RES("RES"),
        DPP("DPP"),
        PR("PR"),
        VQ("VQ"),
        SB("SB"),
        MO("MO"),
        LL("LL"),
        EA("EA"),
        TSR("TSR"),
        OFFER("OFFER"),
        ENTITLEMENT("ENTITLEMENT"),
        PH("PH"),
        LINK("LINK"),
        DPI("DPI"),
        HELP("HELP"),
        EEXP("EEXP"),
        RA("RA"),
        NOTE("NOTE"),
        QSR("QSR"),
        NSFP("NSFP"),
        CD("CD"),
        AUDIO_TOUR("AUDIO_TOUR"),
        LOC("LOC"),
        CONFLICT("CONFLICT"),
        WHY("WHY"),
        FNF("FNF"),
        TIPS("TIPS"),
        ACCSBL("ACCSBL"),
        UNKNOWN("");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        ItinerarySListType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<ItinerarySListType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public SList1(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num3, @Nullable String str6, @Nullable Integer num4, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15) {
        this.order = num;
        this.type = str;
        this.subOrder = num2;
        this.moduleTitle = str2;
        this.segmentation = str3;
        this.oneSourceID = str4;
        this.section = str5;
        this.waitTime = num3;
        this.searchTime = str6;
        this.timeWindow = num4;
        this.reservationCreationTime = str7;
        this.displayPrice = str8;
        this.pricePer = str9;
        this.mustDo = str10;
        this.bookedEntitlementStatus = str11;
        this.partySizeMakeupData = str12;
        this.conflict = str13;
        this.conflictOneSourceId = str14;
        this.conflictTrigger = str15;
    }

    public static /* synthetic */ SList1 copy$default(SList1 sList1, Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, Integer num3, String str6, Integer num4, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i, Object obj) {
        if (obj == null) {
            return sList1.copy((i & 1) != 0 ? sList1.getOrder() : num, (i & 2) != 0 ? sList1.getType() : str, (i & 4) != 0 ? sList1.getSubOrder() : num2, (i & 8) != 0 ? sList1.getModuleTitle() : str2, (i & 16) != 0 ? sList1.getSegmentation() : str3, (i & 32) != 0 ? sList1.getOneSourceID() : str4, (i & 64) != 0 ? sList1.getSection() : str5, (i & 128) != 0 ? sList1.getWaitTime() : num3, (i & 256) != 0 ? sList1.getSearchTime() : str6, (i & 512) != 0 ? sList1.getTimeWindow() : num4, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? sList1.getReservationCreationTime() : str7, (i & 2048) != 0 ? sList1.getDisplayPrice() : str8, (i & 4096) != 0 ? sList1.getPricePer() : str9, (i & 8192) != 0 ? sList1.getMustDo() : str10, (i & 16384) != 0 ? sList1.getBookedEntitlementStatus() : str11, (i & 32768) != 0 ? sList1.getPartySizeMakeupData() : str12, (i & 65536) != 0 ? sList1.getConflict() : str13, (i & 131072) != 0 ? sList1.getConflictOneSourceId() : str14, (i & 262144) != 0 ? sList1.getConflictTrigger() : str15);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @Nullable
    public final Integer component1() {
        return getOrder();
    }

    @Nullable
    public final Integer component10() {
        return getTimeWindow();
    }

    @Nullable
    public final String component11() {
        return getReservationCreationTime();
    }

    @Nullable
    public final String component12() {
        return getDisplayPrice();
    }

    @Nullable
    public final String component13() {
        return getPricePer();
    }

    @Nullable
    public final String component14() {
        return getMustDo();
    }

    @Nullable
    public final String component15() {
        return getBookedEntitlementStatus();
    }

    @Nullable
    public final String component16() {
        return getPartySizeMakeupData();
    }

    @Nullable
    public final String component17() {
        return getConflict();
    }

    @Nullable
    public final String component18() {
        return getConflictOneSourceId();
    }

    @Nullable
    public final String component19() {
        return getConflictTrigger();
    }

    @Nullable
    public final String component2() {
        return getType();
    }

    @Nullable
    public final Integer component3() {
        return getSubOrder();
    }

    @Nullable
    public final String component4() {
        return getModuleTitle();
    }

    @Nullable
    public final String component5() {
        return getSegmentation();
    }

    @Nullable
    public final String component6() {
        return getOneSourceID();
    }

    @Nullable
    public final String component7() {
        return getSection();
    }

    @Nullable
    public final Integer component8() {
        return getWaitTime();
    }

    @Nullable
    public final String component9() {
        return getSearchTime();
    }

    @NotNull
    public final SList1 copy(@Nullable Integer order, @Nullable String type, @Nullable Integer subOrder, @Nullable String moduleTitle, @Nullable String segmentation, @Nullable String oneSourceID, @Nullable String section, @Nullable Integer waitTime, @Nullable String searchTime, @Nullable Integer timeWindow, @Nullable String reservationCreationTime, @Nullable String displayPrice, @Nullable String pricePer, @Nullable String mustDo, @Nullable String bookedEntitlementStatus, @Nullable String partySizeMakeupData, @Nullable String conflict, @Nullable String conflictOneSourceId, @Nullable String conflictTrigger) {
        return new SList1(order, type, subOrder, moduleTitle, segmentation, oneSourceID, section, waitTime, searchTime, timeWindow, reservationCreationTime, displayPrice, pricePer, mustDo, bookedEntitlementStatus, partySizeMakeupData, conflict, conflictOneSourceId, conflictTrigger);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SList1)) {
            return false;
        }
        SList1 sList1 = (SList1) other;
        return Intrinsics.areEqual(getOrder(), sList1.getOrder()) && Intrinsics.areEqual(getType(), sList1.getType()) && Intrinsics.areEqual(getSubOrder(), sList1.getSubOrder()) && Intrinsics.areEqual(getModuleTitle(), sList1.getModuleTitle()) && Intrinsics.areEqual(getSegmentation(), sList1.getSegmentation()) && Intrinsics.areEqual(getOneSourceID(), sList1.getOneSourceID()) && Intrinsics.areEqual(getSection(), sList1.getSection()) && Intrinsics.areEqual(getWaitTime(), sList1.getWaitTime()) && Intrinsics.areEqual(getSearchTime(), sList1.getSearchTime()) && Intrinsics.areEqual(getTimeWindow(), sList1.getTimeWindow()) && Intrinsics.areEqual(getReservationCreationTime(), sList1.getReservationCreationTime()) && Intrinsics.areEqual(getDisplayPrice(), sList1.getDisplayPrice()) && Intrinsics.areEqual(getPricePer(), sList1.getPricePer()) && Intrinsics.areEqual(getMustDo(), sList1.getMustDo()) && Intrinsics.areEqual(getBookedEntitlementStatus(), sList1.getBookedEntitlementStatus()) && Intrinsics.areEqual(getPartySizeMakeupData(), sList1.getPartySizeMakeupData()) && Intrinsics.areEqual(getConflict(), sList1.getConflict()) && Intrinsics.areEqual(getConflictOneSourceId(), sList1.getConflictOneSourceId()) && Intrinsics.areEqual(getConflictTrigger(), sList1.getConflictTrigger());
    }

    @Nullable
    public String getBookedEntitlementStatus() {
        return this.bookedEntitlementStatus;
    }

    @Nullable
    public String getConflict() {
        return this.conflict;
    }

    @Nullable
    public String getConflictOneSourceId() {
        return this.conflictOneSourceId;
    }

    @Nullable
    public String getConflictTrigger() {
        return this.conflictTrigger;
    }

    @Nullable
    public String getDisplayPrice() {
        return this.displayPrice;
    }

    @Nullable
    public String getModuleTitle() {
        return this.moduleTitle;
    }

    @Nullable
    public String getMustDo() {
        return this.mustDo;
    }

    @Nullable
    public String getOneSourceID() {
        return this.oneSourceID;
    }

    @Nullable
    public Integer getOrder() {
        return this.order;
    }

    @Nullable
    public String getPartySizeMakeupData() {
        return this.partySizeMakeupData;
    }

    @Nullable
    public String getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public String getReservationCreationTime() {
        return this.reservationCreationTime;
    }

    @Nullable
    public String getSearchTime() {
        return this.searchTime;
    }

    @Nullable
    public String getSection() {
        return this.section;
    }

    @Nullable
    public String getSegmentation() {
        return this.segmentation;
    }

    @Nullable
    public Integer getSubOrder() {
        return this.subOrder;
    }

    @Nullable
    public Integer getTimeWindow() {
        return this.timeWindow;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    @Nullable
    public Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((getOrder() == null ? 0 : getOrder().hashCode()) * 31) + (getType() == null ? 0 : getType().hashCode())) * 31) + (getSubOrder() == null ? 0 : getSubOrder().hashCode())) * 31) + (getModuleTitle() == null ? 0 : getModuleTitle().hashCode())) * 31) + (getSegmentation() == null ? 0 : getSegmentation().hashCode())) * 31) + (getOneSourceID() == null ? 0 : getOneSourceID().hashCode())) * 31) + (getSection() == null ? 0 : getSection().hashCode())) * 31) + (getWaitTime() == null ? 0 : getWaitTime().hashCode())) * 31) + (getSearchTime() == null ? 0 : getSearchTime().hashCode())) * 31) + (getTimeWindow() == null ? 0 : getTimeWindow().hashCode())) * 31) + (getReservationCreationTime() == null ? 0 : getReservationCreationTime().hashCode())) * 31) + (getDisplayPrice() == null ? 0 : getDisplayPrice().hashCode())) * 31) + (getPricePer() == null ? 0 : getPricePer().hashCode())) * 31) + (getMustDo() == null ? 0 : getMustDo().hashCode())) * 31) + (getBookedEntitlementStatus() == null ? 0 : getBookedEntitlementStatus().hashCode())) * 31) + (getPartySizeMakeupData() == null ? 0 : getPartySizeMakeupData().hashCode())) * 31) + (getConflict() == null ? 0 : getConflict().hashCode())) * 31) + (getConflictOneSourceId() == null ? 0 : getConflictOneSourceId().hashCode())) * 31) + (getConflictTrigger() != null ? getConflictTrigger().hashCode() : 0);
    }

    public void setSubOrder(@Nullable Integer num) {
        this.subOrder = num;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    @NotNull
    public String toString() {
        String str;
        Integer order = getOrder();
        if (order != null) {
            str = order.intValue() + RecommenderConstants.COLON;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String type = getType();
        String moduleTitle = getModuleTitle();
        if (moduleTitle == null) {
            moduleTitle = "";
        }
        String segmentation = getSegmentation();
        Object subOrder = getSubOrder();
        if (subOrder == null) {
            subOrder = "";
        }
        String oneSourceID = getOneSourceID();
        String section = getSection();
        Object waitTime = getWaitTime();
        if (waitTime == null) {
            waitTime = "";
        }
        String searchTime = getSearchTime();
        if (searchTime == null) {
            searchTime = "";
        }
        Object timeWindow = getTimeWindow();
        if (timeWindow == null) {
            timeWindow = "";
        }
        String reservationCreationTime = getReservationCreationTime();
        String displayPrice = getDisplayPrice();
        String pricePer = getPricePer();
        if (pricePer == null) {
            pricePer = "";
        }
        String mustDo = getMustDo();
        return str + type + RecommenderConstants.COLON + moduleTitle + RecommenderConstants.COLON + segmentation + RecommenderConstants.COLON + subOrder + RecommenderConstants.COLON + oneSourceID + RecommenderConstants.COLON + section + RecommenderConstants.COLON + waitTime + RecommenderConstants.COLON + searchTime + RecommenderConstants.COLON + timeWindow + RecommenderConstants.COLON + reservationCreationTime + RecommenderConstants.COLON + displayPrice + RecommenderConstants.COLON + pricePer + RecommenderConstants.COLON + (mustDo != null ? mustDo : "") + RecommenderConstants.COLON + getBookedEntitlementStatus() + RecommenderConstants.COLON + getPartySizeMakeupData() + RecommenderConstants.COLON + getConflict() + RecommenderConstants.COLON + getConflictOneSourceId() + RecommenderConstants.COLON + getConflictTrigger();
    }
}
