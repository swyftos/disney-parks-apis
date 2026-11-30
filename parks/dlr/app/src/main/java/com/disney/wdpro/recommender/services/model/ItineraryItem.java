package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b}\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0006Ã\u0001Ä\u0001Å\u0001B\u009d\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u0012\u0016\b\u0002\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001d\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@\u0012\u0012\b\u0002\u0010A\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010B¢\u0006\u0004\bC\u0010DJ\n\u0010\u0091\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0005HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0017\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010\\J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010gJ\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\u0011\u0010§\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010¨\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010©\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010®\u0001\u001a\u0004\u0018\u000100HÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\u0018\u0010±\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001d\u0018\u000105HÆ\u0003J\u0011\u0010²\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010³\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010µ\u0001\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0003\u0010\u0083\u0001J\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010·\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010º\u0001\u001a\u0004\u0018\u00010@HÆ\u0003J\u0014\u0010»\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010BHÆ\u0003Jª\u0004\u0010¼\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\u0016\b\u0002\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001d\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\u0012\b\u0002\u0010A\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010BHÆ\u0001¢\u0006\u0003\u0010½\u0001J\u0016\u0010¾\u0001\u001a\u00020\u00052\n\u0010¿\u0001\u001a\u0005\u0018\u00010À\u0001HÖ\u0003J\n\u0010Á\u0001\u001a\u00020\u001dHÖ\u0001J\n\u0010Â\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010GR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010FR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010FR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010LR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\b\t\u0010MR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\bS\u0010MR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\bT\u0010MR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bW\u0010VR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010V\"\u0004\bY\u0010ZR\u001b\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010]\u001a\u0004\b[\u0010\\R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010gR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010FR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0015\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\bp\u0010MR\u0015\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\bq\u0010MR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0015\u0010-\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\b-\u0010MR\u0015\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\bx\u0010MR\u0013\u0010/\u001a\u0004\u0018\u000100¢\u0006\b\n\u0000\u001a\u0004\by\u0010zR\u0013\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010FR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\b|\u0010}R\u001f\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001d\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u007fR\u0015\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\b6\u0010MR\u0016\u00107\u001a\u0004\u0018\u00010\u0005¢\u0006\u000b\n\u0002\u0010N\u001a\u0005\b\u0080\u0001\u0010MR\u0014\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010FR\u0018\u00109\u001a\u0004\u0018\u00010:¢\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0015\u0010;\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010N\u001a\u0004\b;\u0010MR\u0016\u0010<\u001a\u0004\u0018\u00010\u0005¢\u0006\u000b\n\u0002\u0010N\u001a\u0005\b\u0085\u0001\u0010MR\u0016\u0010=\u001a\u0004\u0018\u00010\u0005¢\u0006\u000b\n\u0002\u0010N\u001a\u0005\b\u0086\u0001\u0010MR\u001e\u0010>\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010F\"\u0005\b\u0088\u0001\u0010LR \u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R(\u0010A\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010BX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Ljava/io/Serializable;", "id", "", "isExistingPlanItem", "", "sourceId", "experienceId", "experienceName", "isFamilyAndFriendsPlan", "itemType", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;", "itemSubType", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemSubType;", "multipleParks", "multipleExperiences", "arrivalTimeRange", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "experienceTimeRange", "validDateRange", RecommenderServiceConstants.GUEST_IDS, "", "resort", "Lcom/disney/wdpro/recommender/services/model/Resort;", "conflict", "Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflict;", "vqPosition", "Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "waitTime", "", "forecastedWaitTime", "upsell", "Lcom/disney/wdpro/recommender/services/model/EAExperience;", "nextAvailEA", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "queue", "Lcom/disney/wdpro/recommender/services/model/Queue;", "multipleQueuesOpen", "multipleQueuesUpcoming", "noteDetails", "Lcom/disney/wdpro/recommender/services/model/Note;", "dineWalkUp", "Lcom/disney/wdpro/recommender/services/model/DineWalkUp;", "mobileOrder", "Lcom/disney/wdpro/recommender/services/model/MobileOrder;", "isCheckInEnabled", "hasCheckedIn", "whyThis", "Lcom/disney/wdpro/recommender/services/model/V3WhyThis;", "startingAtPrice", "parkPassTicketCount", "Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;", "partyMix", "", "isBookable", "hasAvailability", "urlFriendlyId", "score", "", "isSwappable", "canRedeem", "canModify", "link", "slot", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "parks", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemSubType;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/Resort;Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflict;Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/EAExperience;Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/Note;Lcom/disney/wdpro/recommender/services/model/DineWalkUp;Lcom/disney/wdpro/recommender/services/model/MobileOrder;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/V3WhyThis;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "()Z", "getSourceId", "getExperienceId", "getExperienceName", "setExperienceName", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItemType", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;", "getItemSubType", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemSubType;", "getMultipleParks", "getMultipleExperiences", "getArrivalTimeRange", "()Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "getExperienceTimeRange", "getValidDateRange", "setValidDateRange", "(Lcom/disney/wdpro/recommender/services/model/DateTimeRange;)V", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getResort", "()Lcom/disney/wdpro/recommender/services/model/Resort;", "setResort", "(Lcom/disney/wdpro/recommender/services/model/Resort;)V", "getConflict", "()Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflict;", "getVqPosition", "()Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getForecastedWaitTime", "getUpsell", "()Lcom/disney/wdpro/recommender/services/model/EAExperience;", "getNextAvailEA", "()Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "getQueue", "()Lcom/disney/wdpro/recommender/services/model/Queue;", "getMultipleQueuesOpen", "getMultipleQueuesUpcoming", "getNoteDetails", "()Lcom/disney/wdpro/recommender/services/model/Note;", "getDineWalkUp", "()Lcom/disney/wdpro/recommender/services/model/DineWalkUp;", "getMobileOrder", "()Lcom/disney/wdpro/recommender/services/model/MobileOrder;", "getHasCheckedIn", "getWhyThis", "()Lcom/disney/wdpro/recommender/services/model/V3WhyThis;", "getStartingAtPrice", "getParkPassTicketCount", "()Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;", "getPartyMix", "()Ljava/util/Map;", "getHasAvailability", "getUrlFriendlyId", "getScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCanRedeem", "getCanModify", "getLink", "setLink", "getSlot", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "setSlot", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;)V", "getParks", "()Ljava/util/List;", "setParks", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemSubType;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/recommender/services/model/DateTimeRange;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/Resort;Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflict;Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/EAExperience;Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/Note;Lcom/disney/wdpro/recommender/services/model/DineWalkUp;Lcom/disney/wdpro/recommender/services/model/MobileOrder;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/V3WhyThis;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;Ljava/util/List;)Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "equals", "other", "", "hashCode", "toString", "ItemType", "ItemSubType", "ParkPassSlot", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ItineraryItem implements Serializable {

    @Nullable
    private final DateTimeRange arrivalTimeRange;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final Boolean canRedeem;

    @Nullable
    private final V3ItineraryItemConflict conflict;

    @Nullable
    private final DineWalkUp dineWalkUp;

    @Nullable
    private final String experienceId;

    @Nullable
    private String experienceName;

    @Nullable
    private final DateTimeRange experienceTimeRange;

    @Nullable
    private final String forecastedWaitTime;

    @Nullable
    private final String[] guestIds;

    @Nullable
    private final Boolean hasAvailability;

    @Nullable
    private final Boolean hasCheckedIn;

    @NotNull
    private final String id;

    @Nullable
    private final Boolean isBookable;

    @Nullable
    private final Boolean isCheckInEnabled;
    private final boolean isExistingPlanItem;

    @Nullable
    private final Boolean isFamilyAndFriendsPlan;

    @Nullable
    private final Boolean isSwappable;

    @Nullable
    private final ItemSubType itemSubType;

    @Nullable
    private final ItemType itemType;

    @Nullable
    private String link;

    @Nullable
    private final MobileOrder mobileOrder;

    @Nullable
    private final Boolean multipleExperiences;

    @Nullable
    private final Boolean multipleParks;

    @Nullable
    private final Boolean multipleQueuesOpen;

    @Nullable
    private final Boolean multipleQueuesUpcoming;

    @Nullable
    private final NextAvailEAExperience nextAvailEA;

    @Nullable
    private final Note noteDetails;

    @Nullable
    private final ParkPassTicketCount parkPassTicketCount;

    @Nullable
    private List<String> parks;

    @Nullable
    private final Map<String, Integer> partyMix;

    @Nullable
    private final Queue queue;

    @Nullable
    private Resort resort;

    @Nullable
    private final Double score;

    @Nullable
    private ParkPassSlot slot;

    @Nullable
    private final String sourceId;

    @Nullable
    private final String startingAtPrice;

    @Nullable
    private final EAExperience upsell;

    @Nullable
    private final String urlFriendlyId;

    @Nullable
    private DateTimeRange validDateRange;

    @Nullable
    private final ItineraryQueuePosition vqPosition;

    @Nullable
    private final Integer waitTime;

    @Nullable
    private final V3WhyThis whyThis;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemSubType;", "Ljava/io/Serializable;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DAS", "AGSR", "AGR", "ADR", "NOI", "RDS", "LRT", "GNI", "FDS", "RHB", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ItemSubType implements Serializable {
        DAS("DAS"),
        AGSR("AGSR"),
        AGR("AGR"),
        ADR("ADR"),
        NOI("NOI"),
        RDS("RDS"),
        LRT("LRT"),
        GNI("GNI"),
        FDS("FDS"),
        RHB("RHB");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        ItemSubType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<ItemSubType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;", "Ljava/io/Serializable;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NON_STANDARD", "TSR", "TSR_R", "EEC", "EEC_R", "NBI", "QSR", "NDRE", "MO", "MOR", "WUDP", "VQ", "VQR", "EA", "EA_R", "FLEX_EA", "STANDBY", "PP", "RESORT", "AUDIO_TOUR", "PERSONAL_SCHEDULE", "DINE_PACKAGE", "RA", "RECOMMENDED_ACTIVITIES", "GENIE_REMINDER", "BUNDLE_BANNER", "BUNDLE_BANNER_PRE_ARRIVAL", "PREMIER_PASS_BANNER", "RHB", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ItemType implements Serializable {
        NON_STANDARD("NON_STANDARD"),
        TSR("TSR"),
        TSR_R("TSR_R"),
        EEC("EEC"),
        EEC_R("EEC_R"),
        NBI("NBI"),
        QSR("QSR"),
        NDRE("NDRE"),
        MO("MO"),
        MOR("MOR"),
        WUDP("WUDP"),
        VQ("VQ"),
        VQR("VQR"),
        EA("EA"),
        EA_R("EA_R"),
        FLEX_EA("FLEX_EA"),
        STANDBY("STANDBY"),
        PP("PP"),
        RESORT("RESORT"),
        AUDIO_TOUR("AUDIO_TOUR"),
        PERSONAL_SCHEDULE("PERSONAL_SCHEDULE"),
        DINE_PACKAGE("DINE_PACKAGE"),
        RA("RA"),
        RECOMMENDED_ACTIVITIES("RECOMMENDED_ACTIVITIES"),
        GENIE_REMINDER("GENIE_REMINDER"),
        BUNDLE_BANNER("BUNDLE_BANNER"),
        BUNDLE_BANNER_PRE_ARRIVAL("BUNDLE_BANNER_PRE_ARRIVAL"),
        PREMIER_PASS_BANNER("PREMIER_PASS_BANNER"),
        RHB("RHB");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        ItemType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "DAILY", "FROM_OPEN", "TO_CLOSE", "OTHER", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ParkPassSlot implements Serializable {
        DAILY,
        FROM_OPEN,
        TO_CLOSE,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ParkPassSlot> getEntries() {
            return $ENTRIES;
        }
    }

    public ItineraryItem(@NotNull String str, boolean z, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable ItemType itemType, @Nullable ItemSubType itemSubType, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable DateTimeRange dateTimeRange, @Nullable DateTimeRange dateTimeRange2, @Nullable DateTimeRange dateTimeRange3, @Nullable String[] strArr, @Nullable Resort resort, @Nullable V3ItineraryItemConflict v3ItineraryItemConflict, @Nullable ItineraryQueuePosition itineraryQueuePosition, @Nullable Integer num, @Nullable String str5, @Nullable EAExperience eAExperience, @Nullable NextAvailEAExperience nextAvailEAExperience, @Nullable Queue queue, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Note note, @Nullable DineWalkUp dineWalkUp, @Nullable MobileOrder mobileOrder, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable V3WhyThis v3WhyThis, @Nullable String str6, @Nullable ParkPassTicketCount parkPassTicketCount, @Nullable Map<String, Integer> map, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable String str7, @Nullable Double d, @Nullable Boolean bool10, @Nullable Boolean bool11, @Nullable Boolean bool12, @Nullable String str8, @Nullable ParkPassSlot parkPassSlot, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.isExistingPlanItem = z;
        this.sourceId = str2;
        this.experienceId = str3;
        this.experienceName = str4;
        this.isFamilyAndFriendsPlan = bool;
        this.itemType = itemType;
        this.itemSubType = itemSubType;
        this.multipleParks = bool2;
        this.multipleExperiences = bool3;
        this.arrivalTimeRange = dateTimeRange;
        this.experienceTimeRange = dateTimeRange2;
        this.validDateRange = dateTimeRange3;
        this.guestIds = strArr;
        this.resort = resort;
        this.conflict = v3ItineraryItemConflict;
        this.vqPosition = itineraryQueuePosition;
        this.waitTime = num;
        this.forecastedWaitTime = str5;
        this.upsell = eAExperience;
        this.nextAvailEA = nextAvailEAExperience;
        this.queue = queue;
        this.multipleQueuesOpen = bool4;
        this.multipleQueuesUpcoming = bool5;
        this.noteDetails = note;
        this.dineWalkUp = dineWalkUp;
        this.mobileOrder = mobileOrder;
        this.isCheckInEnabled = bool6;
        this.hasCheckedIn = bool7;
        this.whyThis = v3WhyThis;
        this.startingAtPrice = str6;
        this.parkPassTicketCount = parkPassTicketCount;
        this.partyMix = map;
        this.isBookable = bool8;
        this.hasAvailability = bool9;
        this.urlFriendlyId = str7;
        this.score = d;
        this.isSwappable = bool10;
        this.canRedeem = bool11;
        this.canModify = bool12;
        this.link = str8;
        this.slot = parkPassSlot;
        this.parks = list;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getMultipleExperiences() {
        return this.multipleExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DateTimeRange getArrivalTimeRange() {
        return this.arrivalTimeRange;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DateTimeRange getExperienceTimeRange() {
        return this.experienceTimeRange;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DateTimeRange getValidDateRange() {
        return this.validDateRange;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Resort getResort() {
        return this.resort;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final V3ItineraryItemConflict getConflict() {
        return this.conflict;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ItineraryQueuePosition getVqPosition() {
        return this.vqPosition;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getForecastedWaitTime() {
        return this.forecastedWaitTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsExistingPlanItem() {
        return this.isExistingPlanItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final EAExperience getUpsell() {
        return this.upsell;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final NextAvailEAExperience getNextAvailEA() {
        return this.nextAvailEA;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Queue getQueue() {
        return this.queue;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getMultipleQueuesUpcoming() {
        return this.multipleQueuesUpcoming;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Note getNoteDetails() {
        return this.noteDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final DineWalkUp getDineWalkUp() {
        return this.dineWalkUp;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final MobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getIsCheckInEnabled() {
        return this.isCheckInEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getHasCheckedIn() {
        return this.hasCheckedIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final V3WhyThis getWhyThis() {
        return this.whyThis;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getStartingAtPrice() {
        return this.startingAtPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final ParkPassTicketCount getParkPassTicketCount() {
        return this.parkPassTicketCount;
    }

    @Nullable
    public final Map<String, Integer> component33() {
        return this.partyMix;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Boolean getIsBookable() {
        return this.isBookable;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Boolean getHasAvailability() {
        return this.hasAvailability;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Double getScore() {
        return this.score;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final Boolean getIsSwappable() {
        return this.isSwappable;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Boolean getCanRedeem() {
        return this.canRedeem;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final ParkPassSlot getSlot() {
        return this.slot;
    }

    @Nullable
    public final List<String> component43() {
        return this.parks;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExperienceName() {
        return this.experienceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsFamilyAndFriendsPlan() {
        return this.isFamilyAndFriendsPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ItemType getItemType() {
        return this.itemType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ItemSubType getItemSubType() {
        return this.itemSubType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getMultipleParks() {
        return this.multipleParks;
    }

    @NotNull
    public final ItineraryItem copy(@NotNull String id, boolean isExistingPlanItem, @Nullable String sourceId, @Nullable String experienceId, @Nullable String experienceName, @Nullable Boolean isFamilyAndFriendsPlan, @Nullable ItemType itemType, @Nullable ItemSubType itemSubType, @Nullable Boolean multipleParks, @Nullable Boolean multipleExperiences, @Nullable DateTimeRange arrivalTimeRange, @Nullable DateTimeRange experienceTimeRange, @Nullable DateTimeRange validDateRange, @Nullable String[] guestIds, @Nullable Resort resort, @Nullable V3ItineraryItemConflict conflict, @Nullable ItineraryQueuePosition vqPosition, @Nullable Integer waitTime, @Nullable String forecastedWaitTime, @Nullable EAExperience upsell, @Nullable NextAvailEAExperience nextAvailEA, @Nullable Queue queue, @Nullable Boolean multipleQueuesOpen, @Nullable Boolean multipleQueuesUpcoming, @Nullable Note noteDetails, @Nullable DineWalkUp dineWalkUp, @Nullable MobileOrder mobileOrder, @Nullable Boolean isCheckInEnabled, @Nullable Boolean hasCheckedIn, @Nullable V3WhyThis whyThis, @Nullable String startingAtPrice, @Nullable ParkPassTicketCount parkPassTicketCount, @Nullable Map<String, Integer> partyMix, @Nullable Boolean isBookable, @Nullable Boolean hasAvailability, @Nullable String urlFriendlyId, @Nullable Double score, @Nullable Boolean isSwappable, @Nullable Boolean canRedeem, @Nullable Boolean canModify, @Nullable String link, @Nullable ParkPassSlot slot, @Nullable List<String> parks) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ItineraryItem(id, isExistingPlanItem, sourceId, experienceId, experienceName, isFamilyAndFriendsPlan, itemType, itemSubType, multipleParks, multipleExperiences, arrivalTimeRange, experienceTimeRange, validDateRange, guestIds, resort, conflict, vqPosition, waitTime, forecastedWaitTime, upsell, nextAvailEA, queue, multipleQueuesOpen, multipleQueuesUpcoming, noteDetails, dineWalkUp, mobileOrder, isCheckInEnabled, hasCheckedIn, whyThis, startingAtPrice, parkPassTicketCount, partyMix, isBookable, hasAvailability, urlFriendlyId, score, isSwappable, canRedeem, canModify, link, slot, parks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryItem)) {
            return false;
        }
        ItineraryItem itineraryItem = (ItineraryItem) other;
        return Intrinsics.areEqual(this.id, itineraryItem.id) && this.isExistingPlanItem == itineraryItem.isExistingPlanItem && Intrinsics.areEqual(this.sourceId, itineraryItem.sourceId) && Intrinsics.areEqual(this.experienceId, itineraryItem.experienceId) && Intrinsics.areEqual(this.experienceName, itineraryItem.experienceName) && Intrinsics.areEqual(this.isFamilyAndFriendsPlan, itineraryItem.isFamilyAndFriendsPlan) && this.itemType == itineraryItem.itemType && this.itemSubType == itineraryItem.itemSubType && Intrinsics.areEqual(this.multipleParks, itineraryItem.multipleParks) && Intrinsics.areEqual(this.multipleExperiences, itineraryItem.multipleExperiences) && Intrinsics.areEqual(this.arrivalTimeRange, itineraryItem.arrivalTimeRange) && Intrinsics.areEqual(this.experienceTimeRange, itineraryItem.experienceTimeRange) && Intrinsics.areEqual(this.validDateRange, itineraryItem.validDateRange) && Intrinsics.areEqual(this.guestIds, itineraryItem.guestIds) && Intrinsics.areEqual(this.resort, itineraryItem.resort) && Intrinsics.areEqual(this.conflict, itineraryItem.conflict) && Intrinsics.areEqual(this.vqPosition, itineraryItem.vqPosition) && Intrinsics.areEqual(this.waitTime, itineraryItem.waitTime) && Intrinsics.areEqual(this.forecastedWaitTime, itineraryItem.forecastedWaitTime) && Intrinsics.areEqual(this.upsell, itineraryItem.upsell) && Intrinsics.areEqual(this.nextAvailEA, itineraryItem.nextAvailEA) && Intrinsics.areEqual(this.queue, itineraryItem.queue) && Intrinsics.areEqual(this.multipleQueuesOpen, itineraryItem.multipleQueuesOpen) && Intrinsics.areEqual(this.multipleQueuesUpcoming, itineraryItem.multipleQueuesUpcoming) && Intrinsics.areEqual(this.noteDetails, itineraryItem.noteDetails) && Intrinsics.areEqual(this.dineWalkUp, itineraryItem.dineWalkUp) && Intrinsics.areEqual(this.mobileOrder, itineraryItem.mobileOrder) && Intrinsics.areEqual(this.isCheckInEnabled, itineraryItem.isCheckInEnabled) && Intrinsics.areEqual(this.hasCheckedIn, itineraryItem.hasCheckedIn) && this.whyThis == itineraryItem.whyThis && Intrinsics.areEqual(this.startingAtPrice, itineraryItem.startingAtPrice) && Intrinsics.areEqual(this.parkPassTicketCount, itineraryItem.parkPassTicketCount) && Intrinsics.areEqual(this.partyMix, itineraryItem.partyMix) && Intrinsics.areEqual(this.isBookable, itineraryItem.isBookable) && Intrinsics.areEqual(this.hasAvailability, itineraryItem.hasAvailability) && Intrinsics.areEqual(this.urlFriendlyId, itineraryItem.urlFriendlyId) && Intrinsics.areEqual(this.score, itineraryItem.score) && Intrinsics.areEqual(this.isSwappable, itineraryItem.isSwappable) && Intrinsics.areEqual(this.canRedeem, itineraryItem.canRedeem) && Intrinsics.areEqual(this.canModify, itineraryItem.canModify) && Intrinsics.areEqual(this.link, itineraryItem.link) && this.slot == itineraryItem.slot && Intrinsics.areEqual(this.parks, itineraryItem.parks);
    }

    @Nullable
    public final DateTimeRange getArrivalTimeRange() {
        return this.arrivalTimeRange;
    }

    @Nullable
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final Boolean getCanRedeem() {
        return this.canRedeem;
    }

    @Nullable
    public final V3ItineraryItemConflict getConflict() {
        return this.conflict;
    }

    @Nullable
    public final DineWalkUp getDineWalkUp() {
        return this.dineWalkUp;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final String getExperienceName() {
        return this.experienceName;
    }

    @Nullable
    public final DateTimeRange getExperienceTimeRange() {
        return this.experienceTimeRange;
    }

    @Nullable
    public final String getForecastedWaitTime() {
        return this.forecastedWaitTime;
    }

    @Nullable
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final Boolean getHasAvailability() {
        return this.hasAvailability;
    }

    @Nullable
    public final Boolean getHasCheckedIn() {
        return this.hasCheckedIn;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final ItemSubType getItemSubType() {
        return this.itemSubType;
    }

    @Nullable
    public final ItemType getItemType() {
        return this.itemType;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final MobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @Nullable
    public final Boolean getMultipleExperiences() {
        return this.multipleExperiences;
    }

    @Nullable
    public final Boolean getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    public final Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Nullable
    public final Boolean getMultipleQueuesUpcoming() {
        return this.multipleQueuesUpcoming;
    }

    @Nullable
    public final NextAvailEAExperience getNextAvailEA() {
        return this.nextAvailEA;
    }

    @Nullable
    public final Note getNoteDetails() {
        return this.noteDetails;
    }

    @Nullable
    public final ParkPassTicketCount getParkPassTicketCount() {
        return this.parkPassTicketCount;
    }

    @Nullable
    public final List<String> getParks() {
        return this.parks;
    }

    @Nullable
    public final Map<String, Integer> getPartyMix() {
        return this.partyMix;
    }

    @Nullable
    public final Queue getQueue() {
        return this.queue;
    }

    @Nullable
    public final Resort getResort() {
        return this.resort;
    }

    @Nullable
    public final Double getScore() {
        return this.score;
    }

    @Nullable
    public final ParkPassSlot getSlot() {
        return this.slot;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final String getStartingAtPrice() {
        return this.startingAtPrice;
    }

    @Nullable
    public final EAExperience getUpsell() {
        return this.upsell;
    }

    @Nullable
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    @Nullable
    public final DateTimeRange getValidDateRange() {
        return this.validDateRange;
    }

    @Nullable
    public final ItineraryQueuePosition getVqPosition() {
        return this.vqPosition;
    }

    @Nullable
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    public final V3WhyThis getWhyThis() {
        return this.whyThis;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.isExistingPlanItem)) * 31;
        String str = this.sourceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.experienceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.experienceName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFamilyAndFriendsPlan;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        ItemType itemType = this.itemType;
        int iHashCode6 = (iHashCode5 + (itemType == null ? 0 : itemType.hashCode())) * 31;
        ItemSubType itemSubType = this.itemSubType;
        int iHashCode7 = (iHashCode6 + (itemSubType == null ? 0 : itemSubType.hashCode())) * 31;
        Boolean bool2 = this.multipleParks;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.multipleExperiences;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        DateTimeRange dateTimeRange = this.arrivalTimeRange;
        int iHashCode10 = (iHashCode9 + (dateTimeRange == null ? 0 : dateTimeRange.hashCode())) * 31;
        DateTimeRange dateTimeRange2 = this.experienceTimeRange;
        int iHashCode11 = (iHashCode10 + (dateTimeRange2 == null ? 0 : dateTimeRange2.hashCode())) * 31;
        DateTimeRange dateTimeRange3 = this.validDateRange;
        int iHashCode12 = (iHashCode11 + (dateTimeRange3 == null ? 0 : dateTimeRange3.hashCode())) * 31;
        String[] strArr = this.guestIds;
        int iHashCode13 = (iHashCode12 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        Resort resort = this.resort;
        int iHashCode14 = (iHashCode13 + (resort == null ? 0 : resort.hashCode())) * 31;
        V3ItineraryItemConflict v3ItineraryItemConflict = this.conflict;
        int iHashCode15 = (iHashCode14 + (v3ItineraryItemConflict == null ? 0 : v3ItineraryItemConflict.hashCode())) * 31;
        ItineraryQueuePosition itineraryQueuePosition = this.vqPosition;
        int iHashCode16 = (iHashCode15 + (itineraryQueuePosition == null ? 0 : itineraryQueuePosition.hashCode())) * 31;
        Integer num = this.waitTime;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.forecastedWaitTime;
        int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
        EAExperience eAExperience = this.upsell;
        int iHashCode19 = (iHashCode18 + (eAExperience == null ? 0 : eAExperience.hashCode())) * 31;
        NextAvailEAExperience nextAvailEAExperience = this.nextAvailEA;
        int iHashCode20 = (iHashCode19 + (nextAvailEAExperience == null ? 0 : nextAvailEAExperience.hashCode())) * 31;
        Queue queue = this.queue;
        int iHashCode21 = (iHashCode20 + (queue == null ? 0 : queue.hashCode())) * 31;
        Boolean bool4 = this.multipleQueuesOpen;
        int iHashCode22 = (iHashCode21 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.multipleQueuesUpcoming;
        int iHashCode23 = (iHashCode22 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Note note = this.noteDetails;
        int iHashCode24 = (iHashCode23 + (note == null ? 0 : note.hashCode())) * 31;
        DineWalkUp dineWalkUp = this.dineWalkUp;
        int iHashCode25 = (iHashCode24 + (dineWalkUp == null ? 0 : dineWalkUp.hashCode())) * 31;
        MobileOrder mobileOrder = this.mobileOrder;
        int iHashCode26 = (iHashCode25 + (mobileOrder == null ? 0 : mobileOrder.hashCode())) * 31;
        Boolean bool6 = this.isCheckInEnabled;
        int iHashCode27 = (iHashCode26 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.hasCheckedIn;
        int iHashCode28 = (iHashCode27 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        V3WhyThis v3WhyThis = this.whyThis;
        int iHashCode29 = (iHashCode28 + (v3WhyThis == null ? 0 : v3WhyThis.hashCode())) * 31;
        String str5 = this.startingAtPrice;
        int iHashCode30 = (iHashCode29 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ParkPassTicketCount parkPassTicketCount = this.parkPassTicketCount;
        int iHashCode31 = (iHashCode30 + (parkPassTicketCount == null ? 0 : parkPassTicketCount.hashCode())) * 31;
        Map<String, Integer> map = this.partyMix;
        int iHashCode32 = (iHashCode31 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool8 = this.isBookable;
        int iHashCode33 = (iHashCode32 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.hasAvailability;
        int iHashCode34 = (iHashCode33 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str6 = this.urlFriendlyId;
        int iHashCode35 = (iHashCode34 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.score;
        int iHashCode36 = (iHashCode35 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool10 = this.isSwappable;
        int iHashCode37 = (iHashCode36 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.canRedeem;
        int iHashCode38 = (iHashCode37 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.canModify;
        int iHashCode39 = (iHashCode38 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        String str7 = this.link;
        int iHashCode40 = (iHashCode39 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ParkPassSlot parkPassSlot = this.slot;
        int iHashCode41 = (iHashCode40 + (parkPassSlot == null ? 0 : parkPassSlot.hashCode())) * 31;
        List<String> list = this.parks;
        return iHashCode41 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final Boolean isBookable() {
        return this.isBookable;
    }

    @Nullable
    public final Boolean isCheckInEnabled() {
        return this.isCheckInEnabled;
    }

    public final boolean isExistingPlanItem() {
        return this.isExistingPlanItem;
    }

    @Nullable
    public final Boolean isFamilyAndFriendsPlan() {
        return this.isFamilyAndFriendsPlan;
    }

    @Nullable
    public final Boolean isSwappable() {
        return this.isSwappable;
    }

    public final void setExperienceName(@Nullable String str) {
        this.experienceName = str;
    }

    public final void setLink(@Nullable String str) {
        this.link = str;
    }

    public final void setParks(@Nullable List<String> list) {
        this.parks = list;
    }

    public final void setResort(@Nullable Resort resort) {
        this.resort = resort;
    }

    public final void setSlot(@Nullable ParkPassSlot parkPassSlot) {
        this.slot = parkPassSlot;
    }

    public final void setValidDateRange(@Nullable DateTimeRange dateTimeRange) {
        this.validDateRange = dateTimeRange;
    }

    @NotNull
    public String toString() {
        return "ItineraryItem(id=" + this.id + ", isExistingPlanItem=" + this.isExistingPlanItem + ", sourceId=" + this.sourceId + ", experienceId=" + this.experienceId + ", experienceName=" + this.experienceName + ", isFamilyAndFriendsPlan=" + this.isFamilyAndFriendsPlan + ", itemType=" + this.itemType + ", itemSubType=" + this.itemSubType + ", multipleParks=" + this.multipleParks + ", multipleExperiences=" + this.multipleExperiences + ", arrivalTimeRange=" + this.arrivalTimeRange + ", experienceTimeRange=" + this.experienceTimeRange + ", validDateRange=" + this.validDateRange + ", guestIds=" + Arrays.toString(this.guestIds) + ", resort=" + this.resort + ", conflict=" + this.conflict + ", vqPosition=" + this.vqPosition + ", waitTime=" + this.waitTime + ", forecastedWaitTime=" + this.forecastedWaitTime + ", upsell=" + this.upsell + ", nextAvailEA=" + this.nextAvailEA + ", queue=" + this.queue + ", multipleQueuesOpen=" + this.multipleQueuesOpen + ", multipleQueuesUpcoming=" + this.multipleQueuesUpcoming + ", noteDetails=" + this.noteDetails + ", dineWalkUp=" + this.dineWalkUp + ", mobileOrder=" + this.mobileOrder + ", isCheckInEnabled=" + this.isCheckInEnabled + ", hasCheckedIn=" + this.hasCheckedIn + ", whyThis=" + this.whyThis + ", startingAtPrice=" + this.startingAtPrice + ", parkPassTicketCount=" + this.parkPassTicketCount + ", partyMix=" + this.partyMix + ", isBookable=" + this.isBookable + ", hasAvailability=" + this.hasAvailability + ", urlFriendlyId=" + this.urlFriendlyId + ", score=" + this.score + ", isSwappable=" + this.isSwappable + ", canRedeem=" + this.canRedeem + ", canModify=" + this.canModify + ", link=" + this.link + ", slot=" + this.slot + ", parks=" + this.parks + ")";
    }

    public /* synthetic */ ItineraryItem(String str, boolean z, String str2, String str3, String str4, Boolean bool, ItemType itemType, ItemSubType itemSubType, Boolean bool2, Boolean bool3, DateTimeRange dateTimeRange, DateTimeRange dateTimeRange2, DateTimeRange dateTimeRange3, String[] strArr, Resort resort, V3ItineraryItemConflict v3ItineraryItemConflict, ItineraryQueuePosition itineraryQueuePosition, Integer num, String str5, EAExperience eAExperience, NextAvailEAExperience nextAvailEAExperience, Queue queue, Boolean bool4, Boolean bool5, Note note, DineWalkUp dineWalkUp, MobileOrder mobileOrder, Boolean bool6, Boolean bool7, V3WhyThis v3WhyThis, String str6, ParkPassTicketCount parkPassTicketCount, Map map, Boolean bool8, Boolean bool9, String str7, Double d, Boolean bool10, Boolean bool11, Boolean bool12, String str8, ParkPassSlot parkPassSlot, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : itemType, (i & 128) != 0 ? null : itemSubType, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : bool3, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : dateTimeRange, (i & 2048) != 0 ? null : dateTimeRange2, (i & 4096) != 0 ? null : dateTimeRange3, (i & 8192) != 0 ? null : strArr, (i & 16384) != 0 ? null : resort, (i & 32768) != 0 ? null : v3ItineraryItemConflict, (i & 65536) != 0 ? null : itineraryQueuePosition, (i & 131072) != 0 ? null : num, (i & 262144) != 0 ? null : str5, (i & 524288) != 0 ? null : eAExperience, (i & 1048576) != 0 ? null : nextAvailEAExperience, (i & 2097152) != 0 ? null : queue, (i & 4194304) != 0 ? null : bool4, (i & 8388608) != 0 ? null : bool5, (i & 16777216) != 0 ? null : note, (i & 33554432) != 0 ? null : dineWalkUp, (i & 67108864) != 0 ? null : mobileOrder, (i & 134217728) != 0 ? null : bool6, (i & 268435456) != 0 ? null : bool7, (i & 536870912) != 0 ? null : v3WhyThis, (i & 1073741824) != 0 ? null : str6, (i & Integer.MIN_VALUE) != 0 ? null : parkPassTicketCount, (i2 & 1) != 0 ? null : map, (i2 & 2) != 0 ? null : bool8, (i2 & 4) != 0 ? null : bool9, (i2 & 8) != 0 ? null : str7, (i2 & 16) != 0 ? null : d, (i2 & 32) != 0 ? null : bool10, (i2 & 64) != 0 ? null : bool11, (i2 & 128) != 0 ? null : bool12, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : parkPassSlot, (i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : list);
    }
}
