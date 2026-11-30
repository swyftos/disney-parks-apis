package com.disney.wdpro.ma.support.analytics.slist;

import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.google.ar.core.ImageMetadata;
import java.time.LocalDateTime;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b/\u0018\u0000 12\u00020\u0001:\u000201B¡\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010/\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "", "order", "", "type", "moduleTitle", "segmentation", "suborder", "oneSourceId", "section", "waitTime", "searchTime", "timeWindow", "resCreationTime", "displayPrice", "pricePer", "mustDo", "booked", "partyMakeup", "conflict", "conflictOneSourceId", "conflictTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrder", "()Ljava/lang/String;", "getType", "getModuleTitle", "setModuleTitle", "(Ljava/lang/String;)V", "getSegmentation", "setSegmentation", "getSuborder", "getOneSourceId", "getSection", "getWaitTime", "getSearchTime", "getTimeWindow", "getResCreationTime", "getDisplayPrice", "getPricePer", "getMustDo", "getBooked", "getPartyMakeup", "getConflict", "getConflictOneSourceId", "getConflictTrigger", "toString", "Builder", "Companion", "ma-analytics_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MAAnalyticsSList {
    public static final String EMPTY = "";
    private final String booked;
    private final String conflict;
    private final String conflictOneSourceId;
    private final String conflictTrigger;
    private final String displayPrice;
    private String moduleTitle;
    private final String mustDo;
    private final String oneSourceId;
    private final String order;
    private final String partyMakeup;
    private final String pricePer;
    private final String resCreationTime;
    private final String searchTime;
    private final String section;
    private String segmentation;
    private final String suborder;
    private final String timeWindow;
    private final String type;
    private final String waitTime;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020@J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020AJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020@J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020BJ\u000e\u0010C\u001a\u00020\u00002\u0006\u0010C\u001a\u00020DJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020EJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020FJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010G\u001a\u00020\u0000J\u0006\u0010H\u001a\u00020\u0000J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020@J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010I\u001a\u00020JJ\f\u0010K\u001a\u00020\u0003*\u00020\u0003H\u0002J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003JÇ\u0001\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u0010`\u001a\u00020F2\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020@HÖ\u0001J\t\u0010c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder;", "", "order", "", "type", "moduleTitle", "segmentation", "suborder", "oneSourceId", "section", "waitTime", "searchTime", "timeWindow", "resCreationTime", "displayPrice", "pricePer", "mustDo", "booked", "partyMakeup", "conflict", "conflictOneSourceId", "conflictTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrder", "()Ljava/lang/String;", "setOrder", "(Ljava/lang/String;)V", "getType", "setType", "getModuleTitle", "setModuleTitle", "getSegmentation", "setSegmentation", "getSuborder", "setSuborder", "getOneSourceId", "setOneSourceId", "getSection", "setSection", "getWaitTime", "setWaitTime", "getSearchTime", "setSearchTime", "getTimeWindow", "setTimeWindow", "getResCreationTime", "setResCreationTime", "getDisplayPrice", "setDisplayPrice", "getPricePer", "setPricePer", "getMustDo", "setMustDo", "getBooked", "setBooked", "getPartyMakeup", "setPartyMakeup", "getConflict", "setConflict", "getConflictOneSourceId", "setConflictOneSourceId", "getConflictTrigger", "setConflictTrigger", "", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "Ljava/time/LocalTime;", "searchTimeStatus", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$SearchTimeStatus;", "Ljava/time/LocalDateTime;", "", "withBookedYes", "withBookedNo", "build", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "removeColons", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "hashCode", "toString", "ma-analytics_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMAAnalyticsSList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAnalyticsSList.kt\ncom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
    public static final /* data */ class Builder {
        private String booked;
        private String conflict;
        private String conflictOneSourceId;
        private String conflictTrigger;
        private String displayPrice;
        private String moduleTitle;
        private String mustDo;
        private String oneSourceId;
        private String order;
        private String partyMakeup;
        private String pricePer;
        private String resCreationTime;
        private String searchTime;
        private String section;
        private String segmentation;
        private String suborder;
        private String timeWindow;
        private String type;
        private String waitTime;

        public Builder() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i, Object obj) {
            String str20;
            String str21;
            String str22 = (i & 1) != 0 ? builder.order : str;
            String str23 = (i & 2) != 0 ? builder.type : str2;
            String str24 = (i & 4) != 0 ? builder.moduleTitle : str3;
            String str25 = (i & 8) != 0 ? builder.segmentation : str4;
            String str26 = (i & 16) != 0 ? builder.suborder : str5;
            String str27 = (i & 32) != 0 ? builder.oneSourceId : str6;
            String str28 = (i & 64) != 0 ? builder.section : str7;
            String str29 = (i & 128) != 0 ? builder.waitTime : str8;
            String str30 = (i & 256) != 0 ? builder.searchTime : str9;
            String str31 = (i & 512) != 0 ? builder.timeWindow : str10;
            String str32 = (i & 1024) != 0 ? builder.resCreationTime : str11;
            String str33 = (i & 2048) != 0 ? builder.displayPrice : str12;
            String str34 = (i & 4096) != 0 ? builder.pricePer : str13;
            String str35 = (i & 8192) != 0 ? builder.mustDo : str14;
            String str36 = str22;
            String str37 = (i & 16384) != 0 ? builder.booked : str15;
            String str38 = (i & 32768) != 0 ? builder.partyMakeup : str16;
            String str39 = (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? builder.conflict : str17;
            String str40 = (i & 131072) != 0 ? builder.conflictOneSourceId : str18;
            if ((i & 262144) != 0) {
                str21 = str40;
                str20 = builder.conflictTrigger;
            } else {
                str20 = str19;
                str21 = str40;
            }
            return builder.copy(str36, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str37, str38, str39, str21, str20);
        }

        private final String removeColons(String str) {
            return StringsKt.replace$default(str, ":", "", false, 4, (Object) null);
        }

        public final Builder booked(String booked) {
            Intrinsics.checkNotNullParameter(booked, "booked");
            this.booked = removeColons(booked);
            return this;
        }

        public final MAAnalyticsSList build() {
            return new MAAnalyticsSList(this.order, this.type, this.moduleTitle, this.segmentation, this.suborder, this.oneSourceId, this.section, this.waitTime, this.searchTime, this.timeWindow, this.resCreationTime, this.displayPrice, this.pricePer, this.mustDo, this.booked, this.partyMakeup, this.conflict, this.conflictOneSourceId, this.conflictTrigger, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTimeWindow() {
            return this.timeWindow;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getResCreationTime() {
            return this.resCreationTime;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDisplayPrice() {
            return this.displayPrice;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getPricePer() {
            return this.pricePer;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getMustDo() {
            return this.mustDo;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getBooked() {
            return this.booked;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getPartyMakeup() {
            return this.partyMakeup;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getConflict() {
            return this.conflict;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getConflictOneSourceId() {
            return this.conflictOneSourceId;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getConflictTrigger() {
            return this.conflictTrigger;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSegmentation() {
            return this.segmentation;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSuborder() {
            return this.suborder;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSection() {
            return this.section;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getWaitTime() {
            return this.waitTime;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSearchTime() {
            return this.searchTime;
        }

        public final Builder conflict(String conflict) {
            Intrinsics.checkNotNullParameter(conflict, "conflict");
            this.conflict = removeColons(conflict);
            return this;
        }

        public final Builder conflictOneSourceId(int conflictOneSourceId) {
            this.conflictOneSourceId = String.valueOf(conflictOneSourceId);
            return this;
        }

        public final Builder conflictTrigger(String conflictTrigger) {
            Intrinsics.checkNotNullParameter(conflictTrigger, "conflictTrigger");
            this.conflictTrigger = removeColons(conflictTrigger);
            return this;
        }

        public final Builder copy(String order, String type, String moduleTitle, String segmentation, String suborder, String oneSourceId, String section, String waitTime, String searchTime, String timeWindow, String resCreationTime, String displayPrice, String pricePer, String mustDo, String booked, String partyMakeup, String conflict, String conflictOneSourceId, String conflictTrigger) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
            Intrinsics.checkNotNullParameter(segmentation, "segmentation");
            Intrinsics.checkNotNullParameter(suborder, "suborder");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            Intrinsics.checkNotNullParameter(section, "section");
            Intrinsics.checkNotNullParameter(waitTime, "waitTime");
            Intrinsics.checkNotNullParameter(searchTime, "searchTime");
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            Intrinsics.checkNotNullParameter(resCreationTime, "resCreationTime");
            Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
            Intrinsics.checkNotNullParameter(pricePer, "pricePer");
            Intrinsics.checkNotNullParameter(mustDo, "mustDo");
            Intrinsics.checkNotNullParameter(booked, "booked");
            Intrinsics.checkNotNullParameter(partyMakeup, "partyMakeup");
            Intrinsics.checkNotNullParameter(conflict, "conflict");
            Intrinsics.checkNotNullParameter(conflictOneSourceId, "conflictOneSourceId");
            Intrinsics.checkNotNullParameter(conflictTrigger, "conflictTrigger");
            return new Builder(order, type, moduleTitle, segmentation, suborder, oneSourceId, section, waitTime, searchTime, timeWindow, resCreationTime, displayPrice, pricePer, mustDo, booked, partyMakeup, conflict, conflictOneSourceId, conflictTrigger);
        }

        public final Builder displayPrice(String displayPrice) {
            Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
            this.displayPrice = displayPrice;
            return this;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.order, builder.order) && Intrinsics.areEqual(this.type, builder.type) && Intrinsics.areEqual(this.moduleTitle, builder.moduleTitle) && Intrinsics.areEqual(this.segmentation, builder.segmentation) && Intrinsics.areEqual(this.suborder, builder.suborder) && Intrinsics.areEqual(this.oneSourceId, builder.oneSourceId) && Intrinsics.areEqual(this.section, builder.section) && Intrinsics.areEqual(this.waitTime, builder.waitTime) && Intrinsics.areEqual(this.searchTime, builder.searchTime) && Intrinsics.areEqual(this.timeWindow, builder.timeWindow) && Intrinsics.areEqual(this.resCreationTime, builder.resCreationTime) && Intrinsics.areEqual(this.displayPrice, builder.displayPrice) && Intrinsics.areEqual(this.pricePer, builder.pricePer) && Intrinsics.areEqual(this.mustDo, builder.mustDo) && Intrinsics.areEqual(this.booked, builder.booked) && Intrinsics.areEqual(this.partyMakeup, builder.partyMakeup) && Intrinsics.areEqual(this.conflict, builder.conflict) && Intrinsics.areEqual(this.conflictOneSourceId, builder.conflictOneSourceId) && Intrinsics.areEqual(this.conflictTrigger, builder.conflictTrigger);
        }

        public final String getBooked() {
            return this.booked;
        }

        public final String getConflict() {
            return this.conflict;
        }

        public final String getConflictOneSourceId() {
            return this.conflictOneSourceId;
        }

        public final String getConflictTrigger() {
            return this.conflictTrigger;
        }

        public final String getDisplayPrice() {
            return this.displayPrice;
        }

        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        public final String getMustDo() {
            return this.mustDo;
        }

        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        public final String getOrder() {
            return this.order;
        }

        public final String getPartyMakeup() {
            return this.partyMakeup;
        }

        public final String getPricePer() {
            return this.pricePer;
        }

        public final String getResCreationTime() {
            return this.resCreationTime;
        }

        public final String getSearchTime() {
            return this.searchTime;
        }

        public final String getSection() {
            return this.section;
        }

        public final String getSegmentation() {
            return this.segmentation;
        }

        public final String getSuborder() {
            return this.suborder;
        }

        public final String getTimeWindow() {
            return this.timeWindow;
        }

        public final String getType() {
            return this.type;
        }

        public final String getWaitTime() {
            return this.waitTime;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((this.order.hashCode() * 31) + this.type.hashCode()) * 31) + this.moduleTitle.hashCode()) * 31) + this.segmentation.hashCode()) * 31) + this.suborder.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.section.hashCode()) * 31) + this.waitTime.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.timeWindow.hashCode()) * 31) + this.resCreationTime.hashCode()) * 31) + this.displayPrice.hashCode()) * 31) + this.pricePer.hashCode()) * 31) + this.mustDo.hashCode()) * 31) + this.booked.hashCode()) * 31) + this.partyMakeup.hashCode()) * 31) + this.conflict.hashCode()) * 31) + this.conflictOneSourceId.hashCode()) * 31) + this.conflictTrigger.hashCode();
        }

        public final Builder moduleTitle(String moduleTitle) {
            Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
            this.moduleTitle = moduleTitle;
            return this;
        }

        public final Builder mustDo(boolean mustDo) {
            this.mustDo = Companion.MustDo.INSTANCE.fromBoolean(mustDo).name();
            return this;
        }

        public final Builder oneSourceId(String oneSourceId) {
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            this.oneSourceId = oneSourceId;
            return this;
        }

        public final Builder order(int order) {
            this.order = String.valueOf(order);
            return this;
        }

        public final Builder partyMakeup(String partyMakeup) {
            Intrinsics.checkNotNullParameter(partyMakeup, "partyMakeup");
            this.partyMakeup = removeColons(partyMakeup);
            return this;
        }

        public final Builder pricePer(String pricePer) {
            Intrinsics.checkNotNullParameter(pricePer, "pricePer");
            this.pricePer = pricePer;
            return this;
        }

        public final Builder resCreationTime(LocalDateTime resCreationTime) {
            Intrinsics.checkNotNullParameter(resCreationTime, "resCreationTime");
            String str = resCreationTime.format(DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.resCreationTime = str;
            return this;
        }

        public final Builder searchTime(LocalTime searchTime) {
            Intrinsics.checkNotNullParameter(searchTime, "searchTime");
            String str = searchTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsMilitaryTimePattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.searchTime = removeColons(str);
            return this;
        }

        public final Builder searchTimeStatus(Companion.SearchTimeStatus searchTimeStatus) {
            Intrinsics.checkNotNullParameter(searchTimeStatus, "searchTimeStatus");
            this.searchTime = searchTimeStatus.name();
            return this;
        }

        public final Builder section(String section) {
            Intrinsics.checkNotNullParameter(section, "section");
            this.section = removeColons(section);
            return this;
        }

        public final Builder segmentation(String segmentation) {
            Intrinsics.checkNotNullParameter(segmentation, "segmentation");
            this.segmentation = segmentation;
            return this;
        }

        public final void setBooked(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.booked = str;
        }

        public final void setConflict(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflict = str;
        }

        public final void setConflictOneSourceId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictOneSourceId = str;
        }

        public final void setConflictTrigger(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictTrigger = str;
        }

        public final void setDisplayPrice(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.displayPrice = str;
        }

        public final void setModuleTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.moduleTitle = str;
        }

        public final void setMustDo(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mustDo = str;
        }

        public final void setOneSourceId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.oneSourceId = str;
        }

        public final void setOrder(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.order = str;
        }

        public final void setPartyMakeup(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.partyMakeup = str;
        }

        public final void setPricePer(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.pricePer = str;
        }

        public final void setResCreationTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.resCreationTime = str;
        }

        public final void setSearchTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.searchTime = str;
        }

        public final void setSection(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.section = str;
        }

        public final void setSegmentation(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.segmentation = str;
        }

        public final void setSuborder(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.suborder = str;
        }

        public final void setTimeWindow(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.timeWindow = str;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public final void setWaitTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.waitTime = str;
        }

        public final Builder suborder(int suborder) {
            this.suborder = String.valueOf(suborder);
            return this;
        }

        public final Builder timeWindow(String timeWindow) {
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            this.timeWindow = timeWindow;
            return this;
        }

        public String toString() {
            return "Builder(order=" + this.order + ", type=" + this.type + ", moduleTitle=" + this.moduleTitle + ", segmentation=" + this.segmentation + ", suborder=" + this.suborder + ", oneSourceId=" + this.oneSourceId + ", section=" + this.section + ", waitTime=" + this.waitTime + ", searchTime=" + this.searchTime + ", timeWindow=" + this.timeWindow + ", resCreationTime=" + this.resCreationTime + ", displayPrice=" + this.displayPrice + ", pricePer=" + this.pricePer + ", mustDo=" + this.mustDo + ", booked=" + this.booked + ", partyMakeup=" + this.partyMakeup + ", conflict=" + this.conflict + ", conflictOneSourceId=" + this.conflictOneSourceId + ", conflictTrigger=" + this.conflictTrigger + ")";
        }

        public final Builder type(Companion.Type type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type.name();
            return this;
        }

        public final Builder waitTime(String waitTime) {
            Intrinsics.checkNotNullParameter(waitTime, "waitTime");
            this.waitTime = waitTime;
            return this;
        }

        public final Builder withBookedNo() {
            this.booked = "N";
            return this;
        }

        public final Builder withBookedYes() {
            this.booked = "Y";
            return this;
        }

        public Builder(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
            Intrinsics.checkNotNullParameter(str, "order");
            Intrinsics.checkNotNullParameter(str2, "type");
            Intrinsics.checkNotNullParameter(str3, "moduleTitle");
            Intrinsics.checkNotNullParameter(str4, "segmentation");
            Intrinsics.checkNotNullParameter(str5, "suborder");
            Intrinsics.checkNotNullParameter(str6, "oneSourceId");
            Intrinsics.checkNotNullParameter(str7, "section");
            Intrinsics.checkNotNullParameter(str8, "waitTime");
            Intrinsics.checkNotNullParameter(str9, "searchTime");
            Intrinsics.checkNotNullParameter(str10, "timeWindow");
            Intrinsics.checkNotNullParameter(str11, "resCreationTime");
            Intrinsics.checkNotNullParameter(str12, "displayPrice");
            Intrinsics.checkNotNullParameter(str13, "pricePer");
            Intrinsics.checkNotNullParameter(str14, "mustDo");
            Intrinsics.checkNotNullParameter(str15, "booked");
            Intrinsics.checkNotNullParameter(str16, "partyMakeup");
            Intrinsics.checkNotNullParameter(str17, "conflict");
            Intrinsics.checkNotNullParameter(str18, "conflictOneSourceId");
            Intrinsics.checkNotNullParameter(str19, "conflictTrigger");
            this.order = str;
            this.type = str2;
            this.moduleTitle = str3;
            this.segmentation = str4;
            this.suborder = str5;
            this.oneSourceId = str6;
            this.section = str7;
            this.waitTime = str8;
            this.searchTime = str9;
            this.timeWindow = str10;
            this.resCreationTime = str11;
            this.displayPrice = str12;
            this.pricePer = str13;
            this.mustDo = str14;
            this.booked = str15;
            this.partyMakeup = str16;
            this.conflict = str17;
            this.conflictOneSourceId = str18;
            this.conflictTrigger = str19;
        }

        public /* synthetic */ Builder(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16, (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? "" : str17, (i & 131072) != 0 ? "" : str18, (i & 262144) != 0 ? "" : str19);
        }
    }

    public /* synthetic */ MAAnalyticsSList(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19);
    }

    public final String getBooked() {
        return this.booked;
    }

    public final String getConflict() {
        return this.conflict;
    }

    public final String getConflictOneSourceId() {
        return this.conflictOneSourceId;
    }

    public final String getConflictTrigger() {
        return this.conflictTrigger;
    }

    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    public final String getMustDo() {
        return this.mustDo;
    }

    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getPartyMakeup() {
        return this.partyMakeup;
    }

    public final String getPricePer() {
        return this.pricePer;
    }

    public final String getResCreationTime() {
        return this.resCreationTime;
    }

    public final String getSearchTime() {
        return this.searchTime;
    }

    public final String getSection() {
        return this.section;
    }

    public final String getSegmentation() {
        return this.segmentation;
    }

    public final String getSuborder() {
        return this.suborder;
    }

    public final String getTimeWindow() {
        return this.timeWindow;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWaitTime() {
        return this.waitTime;
    }

    public final void setModuleTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleTitle = str;
    }

    public final void setSegmentation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.segmentation = str;
    }

    public String toString() {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{this.order, this.type, this.moduleTitle, this.segmentation, this.suborder, this.oneSourceId, this.section, this.waitTime, this.searchTime, this.timeWindow, this.resCreationTime, this.displayPrice, this.pricePer, this.mustDo, this.booked, this.partyMakeup, this.conflict, this.conflictOneSourceId, this.conflictTrigger}), ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private MAAnalyticsSList(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        this.order = str;
        this.type = str2;
        this.moduleTitle = str3;
        this.segmentation = str4;
        this.suborder = str5;
        this.oneSourceId = str6;
        this.section = str7;
        this.waitTime = str8;
        this.searchTime = str9;
        this.timeWindow = str10;
        this.resCreationTime = str11;
        this.displayPrice = str12;
        this.pricePer = str13;
        this.mustDo = str14;
        this.booked = str15;
        this.partyMakeup = str16;
        this.conflict = str17;
        this.conflictOneSourceId = str18;
        this.conflictTrigger = str19;
    }
}
