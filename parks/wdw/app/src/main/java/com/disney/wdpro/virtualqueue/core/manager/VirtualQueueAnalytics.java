package com.disney.wdpro.virtualqueue.core.manager;

import android.app.Application;
import android.location.Location;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.BoardingGroupType;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.service.model.QueuedByStatus;
import com.disney.wdpro.virtualqueue.service.model.QueuedByType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQAlertType;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\bD\b\u0007\u0018\u0000 æ\u00012\u00020\u0001:\u0002æ\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010!\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010!\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aH\u0002¢\u0006\u0004\b!\u0010$Je\u00101\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020&2\b\b\u0002\u0010-\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000f¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000f¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\u000f¢\u0006\u0004\b:\u00108J;\u0010?\u001a\u00020\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010<\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\f¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020&2\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\bB\u0010CJ+\u0010E\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020&¢\u0006\u0004\bE\u0010FJ\u001d\u0010I\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020.¢\u0006\u0004\bI\u0010JJ3\u0010K\u001a\u00020\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020&2\u0006\u0010>\u001a\u00020\f¢\u0006\u0004\bK\u0010LJ3\u0010M\u001a\u00020\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\f¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020.¢\u0006\u0004\bO\u0010JJ+\u0010Q\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020.2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020.2\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u000f¢\u0006\u0004\bV\u00108J\u0015\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ#\u0010[\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b[\u0010\\J3\u0010]\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020&2\u0006\u0010=\u001a\u00020\f¢\u0006\u0004\b]\u0010LJG\u0010b\u001a\u00020\u000f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\u001a2\u0006\u0010D\u001a\u00020&2\u0006\u0010`\u001a\u00020&2\u0006\u0010*\u001a\u00020\f2\u0006\u0010>\u001a\u00020\f2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bb\u0010cJ5\u0010g\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010d\u001a\u00020\f2\u0006\u0010e\u001a\u00020\f2\u0006\u0010f\u001a\u00020&2\u0006\u0010D\u001a\u00020&¢\u0006\u0004\bg\u0010hJ%\u0010i\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020&2\u0006\u0010`\u001a\u00020&2\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\bi\u0010jJ-\u0010l\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010k\u001a\u00020\f¢\u0006\u0004\bl\u0010mJ)\u0010n\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020&2\u0006\u0010>\u001a\u00020\f2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bn\u0010oJ+\u0010q\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010p\u001a\u00020&¢\u0006\u0004\bq\u0010FJ\u0015\u0010r\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020.¢\u0006\u0004\br\u0010sJ\u0015\u0010t\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020.¢\u0006\u0004\bt\u0010sJ-\u0010x\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010u\u001a\u00020&2\u0006\u0010v\u001a\u00020.2\u0006\u0010w\u001a\u00020&¢\u0006\u0004\bx\u0010yJ\u001d\u0010|\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010{\u001a\u00020z¢\u0006\u0004\b|\u0010}J \u0010\u007f\u001a\u00020\u000f2\u0006\u0010{\u001a\u00020z2\b\b\u0002\u0010~\u001a\u00020.¢\u0006\u0005\b\u007f\u0010\u0080\u0001J2\u0010\u0083\u0001\u001a\u00020\u000f2\u0007\u0010\u0081\u0001\u001a\u00020.2\u0006\u0010*\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J=\u0010\u0089\u0001\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u0085\u0001\u001a\u00020\f2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0082\u0001\u001a\u00020&2\u0007\u0010\u0088\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J6\u0010\u008b\u0001\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J6\u0010\u008d\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J*\u0010\u0091\u0001\u001a\u00020\u000f2\u0007\u0010\u008f\u0001\u001a\u00020&2\u0007\u0010\u0090\u0001\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J7\u0010\u0093\u0001\u001a\u00020\u000f2\u0007\u0010\u008f\u0001\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001f\u0010\u0095\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010{\u001a\u00020z¢\u0006\u0005\b\u0095\u0001\u0010}J\u0018\u0010\u0097\u0001\u001a\u00020\u000f2\u0007\u0010\u0096\u0001\u001a\u00020.¢\u0006\u0005\b\u0097\u0001\u0010sJ\u000f\u0010\u0098\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0098\u0001\u00108J\u000f\u0010\u0099\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0099\u0001\u00108J\u000f\u0010\u009a\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u009a\u0001\u00108J\u000f\u0010\u009b\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u009b\u0001\u00108J!\u0010\u009d\u0001\u001a\u00020\u000f2\u0007\u0010\u009c\u0001\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J4\u0010¡\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u009f\u0001\u001a\u00020\f2\t\b\u0002\u0010 \u0001\u001a\u00020.¢\u0006\u0006\b¡\u0001\u0010¢\u0001JD\u0010¥\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\f2\u0010\u0010¤\u0001\u001a\u000b\u0012\u0005\u0012\u00030£\u0001\u0018\u00010\u001a¢\u0006\u0006\b¥\u0001\u0010¦\u0001J!\u0010©\u0001\u001a\u00020\u000f2\u0007\u0010§\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\f¢\u0006\u0005\b©\u0001\u0010\u0011JC\u0010«\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\b\u0010a\u001a\u0004\u0018\u00010\f2\b\u0010ª\u0001\u001a\u00030£\u00012\u0007\u0010¨\u0001\u001a\u00020\f¢\u0006\u0006\b«\u0001\u0010¬\u0001J4\u0010®\u0001\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u00ad\u0001\u001a\u00020\f2\u0007\u0010\u0085\u0001\u001a\u00020\f2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u000f\u0010°\u0001\u001a\u00020\u000f¢\u0006\u0005\b°\u0001\u00108J#\u0010²\u0001\u001a\u00020\u000f2\b\u0010ª\u0001\u001a\u00030£\u00012\u0007\u0010±\u0001\u001a\u00020\f¢\u0006\u0006\b²\u0001\u0010³\u0001J!\u0010´\u0001\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u00ad\u0001\u001a\u00020\f¢\u0006\u0006\b´\u0001\u0010µ\u0001J!\u0010¶\u0001\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u00ad\u0001\u001a\u00020\f¢\u0006\u0006\b¶\u0001\u0010µ\u0001J\u0019\u0010·\u0001\u001a\u00020\u000f2\u0007\u0010\u009f\u0001\u001a\u00020\f¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u000f\u0010¹\u0001\u001a\u00020\u000f¢\u0006\u0005\b¹\u0001\u00108J\u000f\u0010º\u0001\u001a\u00020\u000f¢\u0006\u0005\bº\u0001\u00108J\u001f\u0010»\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010{\u001a\u00020z¢\u0006\u0005\b»\u0001\u0010}J\u0018\u0010¼\u0001\u001a\u00020\u000f2\u0006\u0010{\u001a\u00020z¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0018\u0010¾\u0001\u001a\u00020\u000f2\u0006\u0010{\u001a\u00020z¢\u0006\u0006\b¾\u0001\u0010½\u0001J\u000f\u0010¿\u0001\u001a\u00020\u000f¢\u0006\u0005\b¿\u0001\u00108J5\u0010À\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010{\u001a\u0004\u0018\u00010z2\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J \u0010Ã\u0001\u001a\u00020\f2\u000f\u0010Â\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001a¢\u0006\u0005\bÃ\u0001\u0010$J\u0018\u0010Ä\u0001\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\f¢\u0006\u0006\bÄ\u0001\u0010¸\u0001J\u0018\u0010Æ\u0001\u001a\u00020\u000f2\u0007\u0010Å\u0001\u001a\u00020.¢\u0006\u0005\bÆ\u0001\u0010sJ2\u0010É\u0001\u001a\u00020\u000f2\u0007\u0010Ç\u0001\u001a\u00020&2\u0007\u0010È\u0001\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\f¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J2\u0010Ì\u0001\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020&2\u0007\u0010Ë\u0001\u001a\u00020&2\u0007\u0010È\u0001\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J_\u0010Ó\u0001\u001a\u00020\u000f2\u0007\u0010Ë\u0001\u001a\u00020&2\u0007\u0010Î\u0001\u001a\u00020&2\u0007\u0010Ï\u0001\u001a\u00020\f2\u0007\u0010È\u0001\u001a\u00020&2\u0007\u0010Ð\u0001\u001a\u00020&2\u0007\u0010Ñ\u0001\u001a\u00020&2\u0007\u0010Ò\u0001\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\f¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J*\u0010×\u0001\u001a\u00020\u000f2\u0007\u0010Õ\u0001\u001a\u00020&2\u0007\u0010Ö\u0001\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\b×\u0001\u0010\u0092\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ø\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Ù\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Ú\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Û\u0001R/\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R(\u0010â\u0001\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bâ\u0001\u0010ä\u0001\"\u0005\bå\u0001\u0010s¨\u0006ç\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "", "action", "linkCategory", "", "trackActionWithLinkCategory", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;", VirtualQueueConstants.VQ_PAGE_TYPE, "convertPageType", "(Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;", "type", "getQueueTypeString", "(Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;)Ljava/lang/String;", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "buildProductString", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Lcom/disney/wdpro/virtualqueue/service/model/Position;)Ljava/lang/String;", "queues", "(Ljava/util/List;)Ljava/lang/String;", "productCode", "", "numUnits", "", "price", "queueName", "queueWaitTime", "queueSummonTime", AnonymousPartySizeAdapter.PARTY_SIZE, "", "isPrimaryGuest", "skipPrimaryGuest", "buildSingleProductString", "(Ljava/lang/String;IFLjava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/virtualqueue/service/model/Position;ZZ)Ljava/lang/String;", "Landroid/app/Application;", "app", "init", "(Landroid/app/Application;)V", "trackBackPress", "()V", "trackCloseOverview", "trackContinueOverview", "allGuests", "eligibleCount", VirtualQueueConstants.ALERT_MESSAGE, "fragmentName", "trackReviewDetailsLoad", "(Ljava/util/List;ILcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Ljava/lang/String;)V", "preselectedGuests", "trackReviewDetailsChangeParty", "(ILjava/lang/String;)V", "totalPartySize", "trackGetInLine", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;I)V", "currentQueue", "isTapRefresh", "trackReviewDetailsRefresh", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Z)V", "trackCreatePartyLoad", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;ILjava/lang/String;)V", "trackAnonymousCreatePartyLoad", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Ljava/lang/String;)V", "trackCreatePartyRefresh", "allSelected", "trackSelectAllToggled", "(ZLjava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "selected", "trackGuestSelectionToggled", "(ZLjava/lang/String;)V", "trackLinkTicketOrPass", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "trackLocation", "(Lcom/disney/wdpro/commons/monitor/l;)V", "trackConfirmParty", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "trackAnonymousGetInLine", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "conflicts", "notEligibleCount", "selectedParkName", "trackConflictLoad", "(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "conflictTitle", "conflictMessage", "numGuestsInBucket", "trackConflictRemoveGuest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "trackConflictRemoveAll", "(IILjava/lang/String;)V", "group", "trackConflictContinue", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "trackLeaveQueueLoad", "(ILjava/lang/String;Ljava/lang/String;)V", "remainingPartySize", "trackLeaveQueueRemove", "trackLeaveQueueSelectAllToggled", "(Z)V", "trackLeaveQueueGuestSelectionToggled", "numGuestsRemoved", "allGuestsRemoved", "groupNumber", "trackLeaveQueueConfirm", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;IZI)V", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "positionsResponse", "trackConfirmationLoad", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "isFromCloseButton", "trackConfirmationContinue", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;Z)V", "state", "boardingGroup", "trackPositionGroupShowHide", "(ZLjava/lang/String;ILcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)V", "pausedMessage", "Lcom/disney/wdpro/virtualqueue/ui/common/VQAlertType;", "alertType", "pageType", "trackPositionAlerts", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/ui/common/VQAlertType;ILcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)V", "trackPositionLeaveQueue", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Lcom/disney/wdpro/virtualqueue/service/model/Position;Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)V", "trackRedeemLoad", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Position;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;)V", "order", "totalCount", "trackRedeemDone", "(IILcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "trackRedeemSwipe", "(ILcom/disney/wdpro/virtualqueue/service/model/Position;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;)V", "trackMyQueuesLoad", "fromMainButton", "trackMyQueuesJoin", "trackMyQueuesRefresh", "trackMyQueuesRedeem", "trackMyQueuesDirections", "trackMyQueuesBack", "destination", "trackMyQueuesAlertMessageClick", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)V", "park", "hubHyperLink", "trackHyperlinkClick", "(Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "numberOfHubs", "trackSelectQueuesLoad", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "hubName", "hubLocation", "trackHubBackPress", "hub", "trackHubLoadOnLandingScreen", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Hub;Ljava/lang/String;)V", "facilityId", "trackSelectQueuesAlerts", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/ui/common/VQAlertType;)V", "trackSelectQueuesMyQueues", "locatedAt", "trackSelectHubAction", "(Lcom/disney/wdpro/virtualqueue/service/model/Hub;Ljava/lang/String;)V", "trackSelectQueuesJoin", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "trackSelectQueuesJoinFromHub", "trackSelectQueueParkTab", "(Ljava/lang/String;)V", "trackSelectQueueRefresh", "trackSelectQueueBack", "trackDetailLoad", "trackDetailDirections", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "trackDetailRedeem", "trackDetailRefresh", "trackPeekViewLoad", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;Ljava/lang/String;)V", "reasons", "buildIneligibleReasonsString", "trackTripsSelectAllEligible", "expanded", "trackTripsFamilyFriendsDrawer", "familyFriendsCount", "tripPartyTotal", "trackTripsReviewDetailsLoad", "(IILcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "familyFriendsEligibleCount", "trackTripsReviewDetailsContinue", "(IIILcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "familyFriendsIneligibleCount", "familyFriendsIneligibleReasons", "tripPartyEligibleCount", "tripPartyIneligibleCount", "tripPartyIneligibleReasons", "trackTripsConfirmPartyLoad", "(IILjava/lang/String;IIILjava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "selectedTripPartyCount", "selectedFamilyFriendsCount", "trackTripsConfirmPartyStart", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "pushNotificationProductStrings", "Ljava/util/List;", "getPushNotificationProductStrings", "()Ljava/util/List;", "setPushNotificationProductStrings", "(Ljava/util/List;)V", "isConfirmation", "Z", "()Z", "setConfirmation", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVirtualQueueAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueAnalytics.kt\ncom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1210:1\n774#2:1211\n865#2,2:1212\n774#2:1214\n865#2,2:1215\n774#2:1217\n865#2,2:1218\n774#2:1220\n865#2,2:1221\n295#2,2:1223\n774#2:1226\n865#2,2:1227\n774#2:1229\n865#2,2:1230\n774#2:1232\n865#2,2:1233\n1788#2,4:1235\n1788#2,4:1239\n1788#2,4:1243\n2746#2,3:1247\n1788#2,4:1250\n774#2:1254\n865#2,2:1255\n774#2:1257\n865#2,2:1258\n1550#2:1260\n1056#2:1261\n1#3:1225\n*S KotlinDebug\n*F\n+ 1 VirtualQueueAnalytics.kt\ncom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics\n*L\n215#1:1211\n215#1:1212,2\n381#1:1214\n381#1:1215,2\n409#1:1217\n409#1:1218,2\n554#1:1220\n554#1:1221,2\n555#1:1223,2\n649#1:1226\n649#1:1227,2\n701#1:1229\n701#1:1230,2\n822#1:1232\n822#1:1233,2\n831#1:1235,4\n832#1:1239,4\n833#1:1243,4\n834#1:1247,3\n836#1:1250,4\n910#1:1254\n910#1:1255,2\n1090#1:1257\n1090#1:1258,2\n1091#1:1260\n1094#1:1261\n*E\n"})
public final class VirtualQueueAnalytics {

    @NotNull
    public static final String DAY_PHASE = "dayphase=";

    @NotNull
    public static final String HUB = "hub";

    @NotNull
    public static final String IS_ACCEPTING_JOIN = ";isAcceptingJoins=";

    @NotNull
    public static final String IS_ACCEPTING_PARTY_CREATION = ";isAcceptingPartyCreation=";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final FacilityUtils facilityUtils;
    private boolean isConfirmation;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private List<String> pushNotificationProductStrings;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[VQPageType.values().length];
            try {
                iArr[VQPageType.CONFIRMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VQPageType.DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VQPageType.MYQUEUES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VQPageType.SELECTQUEUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QueuedByType.values().length];
            try {
                iArr2[QueuedByType.GUEST_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[QueuedByType.FASTPASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[QueuedByType.REDEMPTION_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[QueuedByType.MERGED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[VQAlertType.values().length];
            try {
                iArr3[VQAlertType.PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[VQAlertType.NOTINLOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public VirtualQueueAnalytics(@NotNull k kVar, @NotNull n nVar, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        this.analyticsHelper = kVar;
        this.parkAppConfiguration = nVar;
        this.vqThemer = virtualQueueThemer;
        this.facilityUtils = facilityUtils;
        this.pushNotificationProductStrings = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildIneligibleReasonsString$lambda$3(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        return entry.getKey() + ":" + entry.getValue();
    }

    private final String buildProductString(List<LinkedGuest> guests, Queue queue, Position position) {
        String string$default;
        ArrayList arrayListI = q1.i();
        int waitTimeMin = position != null ? position.getWaitTimeMin() : queue.getWaitTimeMin();
        int waitTimeMax = position != null ? position.getWaitTimeMax() : queue.getWaitTimeMax();
        if (waitTimeMin == 0 && waitTimeMax == 0) {
            string$default = "";
        } else if (waitTimeMin == waitTimeMax) {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionEstimatedWaitSingle, MapsKt.mapOf(TuplesKt.to("time", String.valueOf(waitTimeMin))), null, false, 12, null);
        } else {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionEstimatedWaitRange, MapsKt.mapOf(new Pair[]{TuplesKt.to("minTime", String.valueOf(waitTimeMin)), TuplesKt.to("maxTime", String.valueOf(waitTimeMax))}), null, false, 12, null);
        }
        String str = string$default;
        Iterator<LinkedGuest> it = guests.iterator();
        while (it.hasNext()) {
            arrayListI.add(buildSingleProductString$default(this, StringsKt.substringBefore$default(queue.getExternalDefinitionId(), ";", (String) null, 2, (Object) null), 1, BitmapDescriptorFactory.HUE_RED, queue.getName(), str, queue.getPostedSummonReturnWindowMinutes(), guests.size(), position, it.next().getIsPrimaryGuest(), false, 512, null));
        }
        Intrinsics.checkNotNull(arrayListI);
        return CollectionsKt.joinToString$default(arrayListI, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String buildSingleProductString(String productCode, int numUnits, float price, String queueName, String queueWaitTime, int queueSummonTime, int partySize, Position position, boolean isPrimaryGuest, boolean skipPrimaryGuest) {
        String str;
        int i = 1;
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(price)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = isPrimaryGuest ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0";
        if (!Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.WDW) || skipPrimaryGuest) {
            str = ";";
        } else {
            str = "Event140=" + str3 + ";";
        }
        String str4 = "VQ;" + productCode + ";" + numUnits + ";" + str2 + ";" + str + "eVar103=" + queueName + "|eVar101=" + queueWaitTime + ":" + queueSummonTime;
        if (partySize > -1) {
            str4 = str4 + "|eVar104=" + partySize;
        }
        if (this.isConfirmation) {
            str4 = str4 + "|evar16=" + partySize + ":" + partySize + "A:0C:0I:0S|evar17=0|evar18=" + new SimpleDateFormat("YYYY-MM-dd").format(Calendar.getInstance(this.facilityUtils.getTimezone()).getTime());
        }
        if (position == null) {
            return str4;
        }
        if (position.getProgress() >= 25) {
            int progress = position.getProgress();
            if (25 > progress || progress >= 50) {
                int progress2 = position.getProgress();
                if (50 > progress2 || progress2 >= 75) {
                    int progress3 = position.getProgress();
                    i = (75 > progress3 || progress3 >= 100) ? 5 : 4;
                } else {
                    i = 3;
                }
            } else {
                i = 2;
            }
        }
        return str4 + "|eVar102=" + position.getBoardingGroup() + ":" + i + ":" + position.getProgress() + "%";
    }

    static /* synthetic */ String buildSingleProductString$default(VirtualQueueAnalytics virtualQueueAnalytics, String str, int i, float f, String str2, String str3, int i2, int i3, Position position, boolean z, boolean z2, int i4, Object obj) {
        return virtualQueueAnalytics.buildSingleProductString(str, i, f, str2, str3, i2, (i4 & 64) != 0 ? -1 : i3, position, z, (i4 & 512) != 0 ? false : z2);
    }

    private final String convertPageType(VQPageType vqPageType) {
        int i = WhenMappings.$EnumSwitchMapping$0[vqPageType.ordinal()];
        if (i == 1) {
            return "Confirmation";
        }
        if (i != 2) {
            return i != 3 ? "" : "MyQueues";
        }
        return "Detail";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getQueueTypeString(QueuedByType type) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            return "digital";
        }
        if (i == 2) {
            return "standard";
        }
        if (i == 3) {
            return "cast";
        }
        if (i == 4) {
            return "mixed";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void trackActionWithLinkCategory(String action, String linkCategory) {
        this.analyticsHelper.b(action, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory)}));
    }

    static /* synthetic */ void trackActionWithLinkCategory$default(VirtualQueueAnalytics virtualQueueAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "VQ";
        }
        virtualQueueAnalytics.trackActionWithLinkCategory(str, str2);
    }

    public static /* synthetic */ void trackConfirmationContinue$default(VirtualQueueAnalytics virtualQueueAnalytics, GetPositionsResponse getPositionsResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        virtualQueueAnalytics.trackConfirmationContinue(getPositionsResponse, z);
    }

    public static /* synthetic */ void trackConflictContinue$default(VirtualQueueAnalytics virtualQueueAnalytics, List list, Queue queue, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "-1";
        }
        virtualQueueAnalytics.trackConflictContinue(list, queue, str);
    }

    public static /* synthetic */ void trackConflictLoad$default(VirtualQueueAnalytics virtualQueueAnalytics, List list, int i, int i2, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            str3 = "";
        }
        virtualQueueAnalytics.trackConflictLoad(list, i, i2, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackConflictLoad$lambda$0(Conflict conflict) {
        Intrinsics.checkNotNullParameter(conflict, "it");
        return conflict.getConflictType() + ":" + conflict.getGuestIds().size();
    }

    public static /* synthetic */ void trackGuestSelectionToggled$default(VirtualQueueAnalytics virtualQueueAnalytics, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "VQ";
        }
        virtualQueueAnalytics.trackGuestSelectionToggled(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackHubLoadOnLandingScreen$lambda$0(Queue queue) {
        Intrinsics.checkNotNullParameter(queue, "it");
        return queue.getName() + ":dayphase=" + queue.getDayPhase() + IS_ACCEPTING_JOIN + queue.getIsAcceptingJoins() + IS_ACCEPTING_PARTY_CREATION + queue.getIsAcceptingPartyCreation();
    }

    public static /* synthetic */ void trackHyperlinkClick$default(VirtualQueueAnalytics virtualQueueAnalytics, VQPageType vQPageType, Queue queue, String str, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        virtualQueueAnalytics.trackHyperlinkClick(vQPageType, queue, str, z);
    }

    public static /* synthetic */ void trackLeaveQueueLoad$default(VirtualQueueAnalytics virtualQueueAnalytics, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        virtualQueueAnalytics.trackLeaveQueueLoad(i, str, str2);
    }

    public static /* synthetic */ void trackSelectQueuesLoad$default(VirtualQueueAnalytics virtualQueueAnalytics, String str, List list, String str2, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        virtualQueueAnalytics.trackSelectQueuesLoad(str, list, str2, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackSelectQueuesLoad$lambda$1(Queue queue) {
        Intrinsics.checkNotNullParameter(queue, "it");
        return queue.getName() + ":dayphase=" + queue.getDayPhase() + IS_ACCEPTING_JOIN + queue.getIsAcceptingJoins() + IS_ACCEPTING_PARTY_CREATION + queue.getIsAcceptingPartyCreation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackSelectQueuesLoad$lambda$2(Hub hub) {
        Intrinsics.checkNotNullParameter(hub, "it");
        return CommonExtensionsKt.removeSpecialChars(hub.getName()) + ":dayphase=hub;isAcceptingJoins=hub;isAcceptingPartyCreation=hub";
    }

    @NotNull
    public final String buildIneligibleReasonsString(@NotNull List<String> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        List listFilterNotNull = CollectionsKt.filterNotNull(reasons);
        final ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics$buildIneligibleReasonsString$$inlined$groupingBy$1
            public String keyOf(String element) {
                return element;
            }

            public Iterator<String> sourceIterator() {
                return arrayList.iterator();
            }
        }).entrySet(), new Comparator() { // from class: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics$buildIneligibleReasonsString$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
            }
        }), VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.core.manager.e
            public final Object invoke(Object obj2) {
                return VirtualQueueAnalytics.buildIneligibleReasonsString$lambda$3((Map.Entry) obj2);
            }
        }, 30, (Object) null);
    }

    @NotNull
    public final List<String> getPushNotificationProductStrings() {
        return this.pushNotificationProductStrings;
    }

    public final void init(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.analyticsHelper.a(app);
    }

    /* JADX INFO: renamed from: isConfirmation, reason: from getter */
    public final boolean getIsConfirmation() {
        return this.isConfirmation;
    }

    public final void setConfirmation(boolean z) {
        this.isConfirmation = z;
    }

    public final void setPushNotificationProductStrings(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pushNotificationProductStrings = list;
    }

    public final void trackAnonymousCreatePartyLoad(@NotNull List<LinkedGuest> allGuests, @NotNull Queue queue, @NotNull String alertMessage, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(alertMessage, VirtualQueueConstants.ALERT_MESSAGE);
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/createparty", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("status", "VQ:Empty"), TuplesKt.to("view.type", "Anonymous"), TuplesKt.to("vq.eligibility", "1:0"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("&&products", buildProductString(allGuests, queue, null))}));
    }

    public final void trackAnonymousGetInLine(@NotNull List<LinkedGuest> guests, @NotNull Queue queue, int totalPartySize, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(alertMessage, VirtualQueueConstants.ALERT_MESSAGE);
        this.analyticsHelper.b("SelectQueue_JoinAnonQueue", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("status", "VQ:Empty"), TuplesKt.to("view.type", "Anonymous"), TuplesKt.to("vq.eligibility", "1:0"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("search.partysize", String.valueOf(totalPartySize)), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("&&products", buildProductString(guests, queue, null))}));
    }

    public final void trackBackPress() {
        trackActionWithLinkCategory("Back", "VQ");
    }

    public final void trackCloseOverview() {
        this.analyticsHelper.b("Close", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ")}));
    }

    public final void trackConfirmParty(@NotNull List<LinkedGuest> guests, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            if (((LinkedGuest) obj).getIsPreselected()) {
                arrayList.add(obj);
            }
        }
        this.analyticsHelper.b("ConfirmParty_ConfirmParty", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("search.partysize", String.valueOf(arrayList.size())), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("&&products", buildProductString(guests, queue, null))}));
    }

    public final void trackConfirmationContinue(@NotNull GetPositionsResponse positionsResponse, boolean isFromCloseButton) {
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        List<LinkedGuest> guests = positionsResponse.getGuests();
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        Queue queueById = positionsResponse.getQueueById(position.getQueueId());
        if (queueById == null) {
            queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queueById.getName()), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("queue.type", "digital"), TuplesKt.to("&&products", buildProductString(arrayList, queueById, position))});
        String str = isFromCloseButton ? "Close" : "Done";
        this.analyticsHelper.b("Confirmation_" + str, mapHashMapOf);
    }

    public final void trackConfirmationLoad(@NotNull String fragmentName, @NotNull GetPositionsResponse positionsResponse) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        this.isConfirmation = true;
        Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        List<LinkedGuest> guests = positionsResponse.getGuests();
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        Queue queueById = positionsResponse.getQueueById(position.getQueueId());
        if (queueById == null) {
            queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        }
        String strBuildProductString = buildProductString(arrayList, queueById, position);
        this.pushNotificationProductStrings = CollectionsKt.listOf(strBuildProductString);
        this.analyticsHelper.d("tools/virtualqueue/confirmation", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("&&products", strBuildProductString), TuplesKt.to("page.detailname", queueById.getName()), TuplesKt.to("booking.partysize", String.valueOf(arrayList.size())), TuplesKt.to("currentBoardingGroup_start", String.valueOf(queueById.getCurrentArrivingGroupStart())), TuplesKt.to("currentBoardingGroup_end", String.valueOf(queueById.getCurrentArrivingGroupEnd())), TuplesKt.to("queue.type", "digital"), TuplesKt.to("store", "VQ"), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("&&events", "event140=1"), TuplesKt.to("summontime", String.valueOf(queueById.getPostedSummonReturnWindowMinutes()))}));
        this.isConfirmation = false;
    }

    public final void trackConflictContinue(@NotNull List<LinkedGuest> guests, @NotNull Queue queue, @NotNull String group) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(group, "group");
        this.analyticsHelper.b("Continue", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("search.partysize", String.valueOf(guests.size())), TuplesKt.to("&&products", buildProductString(guests, queue, null))}));
    }

    public final void trackConflictLoad(@NotNull List<Conflict> conflicts, int totalPartySize, int notEligibleCount, @NotNull String queueName, @NotNull String fragmentName, @Nullable String selectedParkName) {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/book/notsofast", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("fastpass.errors", CollectionsKt.joinToString$default(conflicts, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.core.manager.b
            public final Object invoke(Object obj) {
                return VirtualQueueAnalytics.trackConflictLoad$lambda$0((Conflict) obj);
            }
        }, 30, (Object) null)), TuplesKt.to("total.partysize", String.valueOf(totalPartySize)), TuplesKt.to("noteligible", String.valueOf(notEligibleCount)), TuplesKt.to("page.detailname", queueName), TuplesKt.to("booking.window", "0"), TuplesKt.to("fastpass.park", String.valueOf(selectedParkName)), TuplesKt.to("vq.eligibility", "Eligible:" + (totalPartySize - notEligibleCount) + ",Ineligible:" + notEligibleCount)}));
    }

    public final void trackConflictRemoveAll(int totalPartySize, int notEligibleCount, @NotNull String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.analyticsHelper.b("NSF_RemoveAll", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("total.partysize", String.valueOf(totalPartySize)), TuplesKt.to("noteligible", String.valueOf(notEligibleCount)), TuplesKt.to("page.detailname", queueName), TuplesKt.to("vq.eligibility", (totalPartySize - notEligibleCount) + ":" + notEligibleCount), TuplesKt.to("guests.removed", String.valueOf(notEligibleCount))}));
    }

    public final void trackConflictRemoveGuest(@NotNull String queueName, @NotNull String conflictTitle, @NotNull String conflictMessage, int numGuestsInBucket, int totalPartySize) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(conflictTitle, "conflictTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        this.analyticsHelper.b("NSF_RemoveGuest", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("user.alert", conflictTitle), TuplesKt.to("page.detailname", queueName), TuplesKt.to("alert.message", conflictTitle + ":" + numGuestsInBucket), TuplesKt.to("booking.partysize", String.valueOf(totalPartySize)), TuplesKt.to("conflict.message", conflictMessage)}));
    }

    public final void trackContinueOverview() {
        this.analyticsHelper.b("Continue", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ")}));
    }

    public final void trackCreatePartyLoad(@NotNull List<LinkedGuest> allGuests, @NotNull Queue queue, int eligibleCount, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/confirmparty", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("total.partysize", String.valueOf(allGuests.size())), TuplesKt.to("vq.eligibility", eligibleCount + ":" + (allGuests.size() - eligibleCount)), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("&&products", buildProductString(allGuests, queue, null))}));
    }

    public final void trackCreatePartyRefresh(@NotNull Queue currentQueue, boolean isTapRefresh) {
        Intrinsics.checkNotNullParameter(currentQueue, "currentQueue");
        this.analyticsHelper.b(isTapRefresh ? "RefreshCTA" : "PullDownRefresh", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", currentQueue.getName())}));
    }

    public final void trackDetailDirections(@NotNull GetPositionsResponse positionsResponse) {
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        Queue queueById = positionsResponse.getQueueById(position.getQueueId());
        if (queueById == null) {
            queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        }
        this.analyticsHelper.b("Detail_GetDirections", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("page.detailname", queueById.getName())}));
    }

    public final void trackDetailLoad(@NotNull String fragmentName, @NotNull GetPositionsResponse positionsResponse) {
        int i;
        int i2;
        int i3;
        QueuedByStatus queuedByStatus;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        int i4 = 0;
        Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        List<LinkedGuest> guests = positionsResponse.getGuests();
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        Queue queueById = positionsResponse.getQueueById(position.getQueueId());
        if (queueById == null) {
            queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        }
        String strBuildProductString = buildProductString(arrayList, queueById, position);
        if (positionsResponse.getPositions().isEmpty()) {
            queuedByStatus = QueuedByStatus.Empty;
        } else {
            int size = positionsResponse.getPositions().size();
            List<Position> positions = positionsResponse.getPositions();
            if ((positions instanceof Collection) && positions.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = positions.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((Position) it.next()).getIsSummoned() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i == size) {
                queuedByStatus = QueuedByStatus.Summoned;
            } else {
                List<Position> positions2 = positionsResponse.getPositions();
                if ((positions2 instanceof Collection) && positions2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it2 = positions2.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((Position) it2.next()).getIsReleased() && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i2 == size) {
                    queuedByStatus = QueuedByStatus.Released;
                } else {
                    List<Position> positions3 = positionsResponse.getPositions();
                    if ((positions3 instanceof Collection) && positions3.isEmpty()) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        for (Position position2 : positions3) {
                            if (!position2.getIsSummoned() && !position2.getIsExpired() && !position2.getIsReleased() && (i3 = i3 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (i3 == size) {
                        List<Position> positions4 = positionsResponse.getPositions();
                        if ((positions4 instanceof Collection) && positions4.isEmpty()) {
                            queuedByStatus = QueuedByStatus.InQueue;
                        } else {
                            Iterator<T> it3 = positions4.iterator();
                            while (it3.hasNext()) {
                                if (((Position) it3.next()).getBoardingGroupType() == BoardingGroupType.BACKUP) {
                                    List<Position> positions5 = positionsResponse.getPositions();
                                    if (!(positions5 instanceof Collection) || !positions5.isEmpty()) {
                                        Iterator<T> it4 = positions5.iterator();
                                        while (it4.hasNext()) {
                                            if (((Position) it4.next()).getBoardingGroupType() == BoardingGroupType.BACKUP && (i4 = i4 + 1) < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                    queuedByStatus = i4 == size ? QueuedByStatus.Backup : QueuedByStatus.Multiple;
                                }
                            }
                            queuedByStatus = QueuedByStatus.InQueue;
                        }
                    } else {
                        queuedByStatus = QueuedByStatus.Multiple;
                    }
                }
            }
        }
        this.pushNotificationProductStrings = CollectionsKt.listOf(strBuildProductString);
        this.analyticsHelper.d("tools/virtualqueue/detail", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("&&products", strBuildProductString), TuplesKt.to("page.detailname", queueById.getName()), TuplesKt.to("booking.partysize", String.valueOf(arrayList.size())), TuplesKt.to("currentBoardingGroup_start", String.valueOf(queueById.getCurrentArrivingGroupStart())), TuplesKt.to("currentBoardingGroup_end", String.valueOf(queueById.getCurrentArrivingGroupEnd())), TuplesKt.to("queue.type", "digital"), TuplesKt.to("store", "VQ"), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("&&events", "event140"), TuplesKt.to("status", "VQ:" + queuedByStatus.name()), TuplesKt.to("summontime", String.valueOf(queueById.getPostedSummonReturnWindowMinutes()))}));
    }

    public final void trackDetailRedeem(@NotNull GetPositionsResponse positionsResponse) {
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        Queue queueById = positionsResponse.getQueueById(position.getQueueId());
        if (queueById == null) {
            queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        }
        this.analyticsHelper.b("Detail_ViewEntryCode", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("page.detailname", queueById.getName())}));
    }

    public final void trackDetailRefresh() {
        trackActionWithLinkCategory("PullDownRefresh", "VQ");
    }

    public final void trackGetInLine(@NotNull List<LinkedGuest> guests, @NotNull Queue queue, int totalPartySize) {
        String ancestorLand;
        String ancestorThemePark;
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Facility facility = this.facilityUtils.getFacility(queue.getExternalDefinitionId());
        String str = "";
        if (facility == null || (ancestorLand = facility.getAncestorLand()) == null) {
            ancestorLand = "";
        }
        if (facility != null && (ancestorThemePark = facility.getAncestorThemePark()) != null) {
            str = ancestorThemePark;
        }
        this.analyticsHelper.b("ReviewDetails_Continue", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("search.partysize", String.valueOf(totalPartySize)), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("entitysubtype", ancestorLand), TuplesKt.to("onesourceid", (String) StringsKt.split$default(queue.getExternalDefinitionId(), new String[]{";"}, false, 0, 6, (Object) null).get(0)), TuplesKt.to("location", str), TuplesKt.to("filter.experience", queue.getGuestIdMode() == QueueGuestIdMode.ANONYMOUS ? "anonymous_party" : "standard"), TuplesKt.to("&&products", buildProductString(guests, queue, null))}));
    }

    public final void trackGuestSelectionToggled(boolean selected, @NotNull String linkCategory) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        String str = selected ? "Select" : "DeSelect";
        trackActionWithLinkCategory((Intrinsics.areEqual(linkCategory, "VQLeaveQueue") ? "LeaveQueue_" : "CreateParty_") + str, linkCategory);
    }

    public final void trackHubBackPress(@NotNull String hubName, @NotNull String hubLocation) {
        Intrinsics.checkNotNullParameter(hubName, "hubName");
        Intrinsics.checkNotNullParameter(hubLocation, "hubLocation");
        this.analyticsHelper.b("Back", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQHub"), TuplesKt.to("page.detailname", hubName), TuplesKt.to("location", hubLocation)}));
    }

    public final void trackHubLoadOnLandingScreen(@NotNull String fragmentName, @NotNull List<Queue> queues, @Nullable String selectedParkName, @NotNull Hub hub, @NotNull String hubLocation) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(queues, "queues");
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(hubLocation, "hubLocation");
        List<Queue> list = queues;
        String strJoinToString$default = CollectionsKt.joinToString$default(list, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.core.manager.a
            public final Object invoke(Object obj) {
                return VirtualQueueAnalytics.trackHubLoadOnLandingScreen$lambda$0((Queue) obj);
            }
        }, 30, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Queue queue = (Queue) obj;
            if (queue.getIsAcceptingJoins() && hub.getQueues().contains(queue.getQueueId())) {
                arrayList.add(obj);
            }
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("queue.list", strJoinToString$default), TuplesKt.to("numberOfQueues", String.valueOf(hub.getQueues().size())), TuplesKt.to("search.results", String.valueOf(arrayList.size())), TuplesKt.to("fastpass.park", String.valueOf(selectedParkName)), TuplesKt.to("page.detailname", CommonExtensionsKt.removeSpecialChars(hub.getName())), TuplesKt.to("&&products", buildProductString(queues)), TuplesKt.to("booking.window", "0"), TuplesKt.to("&&events", "event140=1"), TuplesKt.to("location", hubLocation)});
        this.analyticsHelper.d("tools/virtualqueue/selectexperience/hub/" + CommonExtensionsKt.removeSpecialCharactersAndSpaces(CommonExtensionsKt.removeArticles(hub.getName())) + hub.getId(), fragmentName, mapHashMapOf);
    }

    public final void trackHyperlinkClick(@NotNull VQPageType fragmentName, @NotNull Queue queue, @NotNull String park, boolean hubHyperLink) {
        String str;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(park, "park");
        Facility facility = this.facilityUtils.getFacility(queue.getExternalDefinitionId());
        if (facility != null) {
            facility.getAncestorThemePark();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[fragmentName.ordinal()];
        if (i == 1) {
            str = "Confirmation_ViewDetails";
        } else if (i != 2) {
            str = i != 4 ? "MyQueues_ViewDetails" : "SelectQueue_ViewDetails";
        } else {
            str = "Detail_ViewDetails";
        }
        this.analyticsHelper.b(str, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", (hubHyperLink ? this : null) != null ? "VQHub" : "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("location", park)}));
    }

    public final void trackLeaveQueueConfirm(@NotNull Queue queue, int numGuestsRemoved, boolean allGuestsRemoved, int groupNumber) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        this.analyticsHelper.b("RemoveConfirmation", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("guests.removed", String.valueOf(numGuestsRemoved)), TuplesKt.to("allGuestsSelected", allGuestsRemoved ? "Yes" : "No"), TuplesKt.to("group", String.valueOf(groupNumber)), TuplesKt.to("currentBoardingGroup_start", String.valueOf(queue.getCurrentArrivingGroupStart())), TuplesKt.to("currentBoardingGroup_end", String.valueOf(queue.getCurrentArrivingGroupEnd()))}));
    }

    public final void trackLeaveQueueGuestSelectionToggled(boolean selected) {
        trackGuestSelectionToggled(selected, "VQLeaveQueue");
    }

    public final void trackLeaveQueueLoad(int totalPartySize, @NotNull String fragmentName, @Nullable String selectedParkName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/modifyparty", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("fastpass.errors", "0"), TuplesKt.to("total.partysize", String.valueOf(totalPartySize)), TuplesKt.to("booking.window", "0"), TuplesKt.to("fastpass.park", String.valueOf(selectedParkName)), TuplesKt.to("vq.eligibility", "Eligible:" + totalPartySize + ",Ineligible:0")}));
    }

    public final void trackLeaveQueueRemove(@NotNull List<LinkedGuest> guests, @NotNull Queue queue, int remainingPartySize) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("booking.partysize", String.valueOf(remainingPartySize)), TuplesKt.to("&&products", buildProductString(guests, queue, null))});
        if (queue.getGuestIdMode() == QueueGuestIdMode.ANONYMOUS) {
            mapHashMapOf.put("screen.variant", "anonymous_party");
        }
        String str = queue.getGuestIdMode() == QueueGuestIdMode.IDENTIFIED ? "RemoveGuest" : "Save";
        this.analyticsHelper.b("ModifyParty_" + str, mapHashMapOf);
    }

    public final void trackLeaveQueueSelectAllToggled(boolean allSelected) {
        trackActionWithLinkCategory("LeaveQueue_" + (allSelected ? "SelectAll" : "DeSelectAll"), "VQ");
    }

    public final void trackLinkTicketOrPass() {
        trackActionWithLinkCategory("CreateParty_LinkTicketOrPass", "VQ");
    }

    public final void trackLocation(@NotNull l locationMonitor) {
        Intrinsics.checkNotNullParameter(locationMonitor, "locationMonitor");
        Location locationC = locationMonitor.c(true);
        if (locationC == null) {
            locationMonitor.b(true);
            locationC = locationMonitor.c(true);
        }
        this.analyticsHelper.p(locationC, new HashMap());
    }

    public final void trackMyQueuesAlertMessageClick(@NotNull String destination, @NotNull VQPageType vqPageType) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(vqPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
        this.analyticsHelper.b("UserMessage_Click", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ" + (WhenMappings.$EnumSwitchMapping$0[vqPageType.ordinal()] != 2 ? "MyQueues" : "Detail")), TuplesKt.to("page.detailname", destination)}));
    }

    public final void trackMyQueuesBack() {
        trackActionWithLinkCategory("Back", "VQMyQueues");
    }

    public final void trackMyQueuesDirections() {
        trackActionWithLinkCategory("GetDirections", "VQMyQueues");
    }

    public final void trackMyQueuesJoin(boolean fromMainButton) {
        trackActionWithLinkCategory(fromMainButton ? "GetInLine" : "AddQueue", "VQMyQueues");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackMyQueuesLoad(@NotNull String fragmentName, @NotNull GetPositionsResponse positionsResponse) throws NoWhenBranchMatchedException {
        Object next;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(positionsResponse, "positionsResponse");
        ArrayList arrayListI = q1.i();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (Position position : positionsResponse.getPositions()) {
            List<LinkedGuest> guests = positionsResponse.getGuests();
            ArrayList arrayList = new ArrayList();
            for (Object obj : guests) {
                if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                    arrayList.add(obj);
                }
            }
            Iterator<T> it = positionsResponse.getQueues().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Queue) next).getQueueId(), position.getQueueId()));
            Queue queue = (Queue) next;
            if (queue == null) {
                queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
            }
            arrayListI.add(buildProductString(arrayList, queue, position));
            int i5 = WhenMappings.$EnumSwitchMapping$1[position.getQueuedBy().ordinal()];
            if (i5 == 1) {
                i++;
            } else if (i5 == 2) {
                i2++;
            } else if (i5 == 3) {
                i3++;
            } else {
                if (i5 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i4++;
            }
        }
        Intrinsics.checkNotNull(arrayListI);
        this.pushNotificationProductStrings = arrayListI;
        this.analyticsHelper.d("tools/virtualqueue/myqueues", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("numberOfQueues", String.valueOf(positionsResponse.getPositions().size())), TuplesKt.to("&&products", CollectionsKt.joinToString$default(arrayListI, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("queueTypeAmount", i + ":" + i2 + ":" + i3 + ":" + i4)}));
    }

    public final void trackMyQueuesRedeem() {
        trackActionWithLinkCategory("ViewEntryCode", "VQMyQueues");
    }

    public final void trackMyQueuesRefresh() {
        trackActionWithLinkCategory("PullDownRefresh", "VQMyQueues");
    }

    public final void trackPeekViewLoad(@NotNull String fragmentName, @NotNull VQPageType vqPageType, @Nullable GetPositionsResponse positionsResponse, @Nullable String park) {
        String name;
        String ancestorThemePark;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(vqPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
        String str = "";
        if (positionsResponse != null) {
            Position position = (Position) CollectionsKt.getOrNull(positionsResponse.getPositions(), 0);
            if (position == null) {
                position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
            }
            List<LinkedGuest> guests = positionsResponse.getGuests();
            ArrayList arrayList = new ArrayList();
            for (Object obj : guests) {
                if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                    arrayList.add(obj);
                }
            }
            Queue queueById = positionsResponse.getQueueById(position.getQueueId());
            if (queueById == null) {
                queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
            }
            name = queueById.getName();
            if (name == null) {
                name = "";
            }
            Facility facility = this.facilityUtils.getFacility(queueById.getExternalDefinitionId());
            if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
                ancestorThemePark = "";
            }
            String strBuildProductString = buildProductString(arrayList, queueById, position);
            if (strBuildProductString != null) {
                str = strBuildProductString;
            }
        } else {
            name = "";
            ancestorThemePark = name;
        }
        if (park != null) {
            ancestorThemePark = park;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[vqPageType.ordinal()];
        this.analyticsHelper.d("tools/virtualqueue/secretcode", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("&&products", str), TuplesKt.to("page.detailname", name), TuplesKt.to("location", ancestorThemePark), TuplesKt.to("screen.variant", i != 2 ? i != 3 ? "SelectQueue" : "MyQueues" : "VQDetails")}));
    }

    public final void trackPositionAlerts(@NotNull Queue queue, @NotNull String pausedMessage, @NotNull VQAlertType alertType, int boardingGroup, @NotNull VQPageType pageType) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(pausedMessage, "pausedMessage");
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        String str = alertType == VQAlertType.BACKUP ? "Backup" : "Released";
        this.analyticsHelper.b("Detail_Alert", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ" + (WhenMappings.$EnumSwitchMapping$0[pageType.ordinal()] != 2 ? "MyQueues" : "Detail")), TuplesKt.to("alert.title", str), TuplesKt.to("alert.message", pausedMessage), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("group", String.valueOf(boardingGroup))}));
    }

    public final void trackPositionGroupShowHide(boolean state, @NotNull String queueName, int boardingGroup, @NotNull VQPageType vqPageType) {
        String str;
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(vqPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
        int i = WhenMappings.$EnumSwitchMapping$0[vqPageType.ordinal()];
        if (i != 1) {
            str = i != 2 ? "MyQueues_" : "Detail_";
        } else {
            str = "Confirmation_";
        }
        String str2 = state ? "ViewPartyOpen" : "ViewPartyClose";
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queueName), TuplesKt.to("group", String.valueOf(boardingGroup))});
        this.analyticsHelper.b(str + str2, mapHashMapOf);
    }

    public final void trackPositionLeaveQueue(@NotNull List<LinkedGuest> guests, @NotNull Queue queue, @NotNull Position position, @NotNull VQPageType vqPageType) {
        String str;
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(vqPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
        int i = WhenMappings.$EnumSwitchMapping$0[vqPageType.ordinal()];
        if (i != 1) {
            str = i != 2 ? "MyQueues_" : "Detail_";
        } else {
            str = "Confirmation_";
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("&&products", buildProductString(guests, queue, position)), TuplesKt.to("group", String.valueOf(position.getBoardingGroup())), TuplesKt.to("queue.type", getQueueTypeString(position.getQueuedBy()))});
        this.analyticsHelper.b(str + "RemoveGuests", mapHashMapOf);
    }

    public final void trackRedeemDone(int order, int totalCount, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        this.analyticsHelper.b("Done", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQRedemption"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("productOrder", order + ":" + totalCount)}));
    }

    public final void trackRedeemLoad(@NotNull String fragmentName, @NotNull Position position, @NotNull Queue queue, @NotNull List<LinkedGuest> guests) {
        String sku;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(guests, "guests");
        ArrayList arrayList = new ArrayList();
        if (!guests.isEmpty()) {
            arrayList.add(guests.get(0));
        }
        Pair pair = TuplesKt.to("page.detailname", queue.getName());
        Pair pair2 = TuplesKt.to("group", String.valueOf(position.getBoardingGroup()));
        Pair pair3 = TuplesKt.to("&&products", buildProductString(arrayList, queue, position));
        LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.getOrNull(guests, 0);
        if (linkedGuest == null || (sku = linkedGuest.getSku()) == null) {
            sku = "";
        }
        this.analyticsHelper.d("tools/virtualqueue/digitalredemption", fragmentName, MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("currentEntitlement", sku), TuplesKt.to("productOrder", "1:" + guests.size())}));
    }

    public final void trackRedeemSwipe(int order, @NotNull Position position, @NotNull Queue queue, @NotNull List<LinkedGuest> guests) {
        String sku;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(guests, "guests");
        int i = order - 1;
        ArrayList arrayList = new ArrayList();
        if (guests.size() > i) {
            arrayList.add(guests.get(i));
        }
        Pair pair = TuplesKt.to("link.category", "VQRedemption");
        Pair pair2 = TuplesKt.to("page.detailname", queue.getName());
        Pair pair3 = TuplesKt.to("group", String.valueOf(position.getBoardingGroup()));
        Pair pair4 = TuplesKt.to("&&products", buildProductString(arrayList, queue, position));
        LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.getOrNull(guests, i);
        if (linkedGuest == null || (sku = linkedGuest.getSku()) == null) {
            sku = "";
        }
        this.analyticsHelper.b("Swipe", MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("currentEntitlement", sku), TuplesKt.to("productOrder", order + ":" + guests.size())}));
    }

    public final void trackReviewDetailsChangeParty(int preselectedGuests, @NotNull String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.analyticsHelper.b("ReviewDetails_ChangeParty", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("search.partysize", String.valueOf(preselectedGuests)), TuplesKt.to("page.detailname", queueName)}));
    }

    public final void trackReviewDetailsLoad(@NotNull List<LinkedGuest> allGuests, int eligibleCount, @NotNull Queue queue, @NotNull String alertMessage, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(alertMessage, VirtualQueueConstants.ALERT_MESSAGE);
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/reviewdetails", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("status", "VQ:Empty"), TuplesKt.to("total.partysize", String.valueOf(allGuests.size())), TuplesKt.to("vq.eligibility", eligibleCount + ":" + (allGuests.size() - eligibleCount)), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("&&products", buildProductString(allGuests, queue, null))}));
    }

    public final void trackReviewDetailsRefresh(@NotNull Queue currentQueue, boolean isTapRefresh) {
        Intrinsics.checkNotNullParameter(currentQueue, "currentQueue");
        this.analyticsHelper.b(isTapRefresh ? "RefreshCTA" : "PullDownRefresh", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQReviewDetails"), TuplesKt.to("page.detailname", currentQueue.getName())}));
    }

    public final void trackSelectAllToggled(boolean allSelected, @NotNull List<LinkedGuest> allGuests, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        String str = (String) StringsKt.split$default(queue.getExternalDefinitionId(), new String[]{";"}, false, 0, 6, (Object) null).get(0);
        String strBuildProductString = buildProductString(allGuests, queue, null);
        String str2 = allSelected ? "SelectAll" : "DeSelectAll";
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("total.partysize", String.valueOf(allGuests.size())), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("onesourceid", str), TuplesKt.to("&&products", strBuildProductString)});
        this.analyticsHelper.b("ConfirmParty_" + str2, mapHashMapOf);
    }

    public final void trackSelectHubAction(@NotNull Hub hub, @NotNull String locatedAt) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(locatedAt, "locatedAt");
        this.analyticsHelper.b("SelectHub_ViewQueues", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", CommonExtensionsKt.removeSpecialChars(hub.getName())), TuplesKt.to("onesourceid", (Object) null), TuplesKt.to("location", locatedAt)}));
    }

    public final void trackSelectQueueBack() {
        trackActionWithLinkCategory("Back", "VQ");
    }

    public final void trackSelectQueueParkTab(@NotNull String park) {
        Intrinsics.checkNotNullParameter(park, "park");
        trackActionWithLinkCategory("SelectQueue_" + park, "VQ");
    }

    public final void trackSelectQueueRefresh() {
        trackActionWithLinkCategory("PullDownRefresh", "VQ");
    }

    public final void trackSelectQueuesAlerts(@NotNull Queue queue, @NotNull String facilityId, @NotNull String pausedMessage, @NotNull VQAlertType alertType) {
        String ancestorThemePark;
        String str;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(pausedMessage, "pausedMessage");
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Facility facility = this.facilityUtils.getFacility(facilityId);
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        int i = WhenMappings.$EnumSwitchMapping$2[alertType.ordinal()];
        if (i != 1) {
            str = i != 2 ? "ShareLocation" : "NotInRegion";
        } else {
            str = "PausedQueue";
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("alert.message", pausedMessage), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("location", ancestorThemePark)});
        this.analyticsHelper.b("SelectQueue_" + str, mapHashMapOf);
    }

    public final void trackSelectQueuesJoin(@NotNull Queue queue, @NotNull String facilityId) {
        String ancestorLand;
        String ancestorThemePark;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Facility facility = this.facilityUtils.getFacility(facilityId);
        String str = "";
        if (facility == null || (ancestorLand = facility.getAncestorLand()) == null) {
            ancestorLand = "";
        }
        if (facility != null && (ancestorThemePark = facility.getAncestorThemePark()) != null) {
            str = ancestorThemePark;
        }
        String str2 = (String) StringsKt.split$default(facilityId, new String[]{";"}, false, 0, 6, (Object) null).get(0);
        this.analyticsHelper.b(queue.getIsAcceptingJoins() ? "SelectQueue_Start" : "SelectQueue_SetupParty", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("onesourceid", str2), TuplesKt.to("entitysubtype", ancestorLand), TuplesKt.to("location", str), TuplesKt.to("&&products", "VQ;" + str2 + ";1;0.00")}));
    }

    public final void trackSelectQueuesJoinFromHub(@NotNull Queue queue, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Facility facility = this.facilityUtils.getFacility(facilityId);
        String ancestorLand = facility != null ? facility.getAncestorLand() : null;
        if (ancestorLand == null) {
            ancestorLand = "";
        }
        String ancestorThemePark = facility != null ? facility.getAncestorThemePark() : null;
        String str = ancestorThemePark != null ? ancestorThemePark : "";
        String str2 = (String) StringsKt.split$default(facilityId, new String[]{";"}, false, 0, 6, (Object) null).get(0);
        this.analyticsHelper.b(queue.getIsAcceptingJoins() ? "SelectQueue_Start" : "SelectQueue_SetupParty", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQHub"), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("onesourceid", str2), TuplesKt.to("entitysubtype", ancestorLand), TuplesKt.to("location", str), TuplesKt.to("&&products", "VQ;" + str2 + ";1;0.00"), TuplesKt.to("&&events", "event140")}));
    }

    public final void trackSelectQueuesLoad(@NotNull String fragmentName, @NotNull List<Queue> queues, @Nullable String selectedParkName, @Nullable List<Hub> numberOfHubs) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(queues, "queues");
        Integer numValueOf = numberOfHubs != null ? Integer.valueOf(numberOfHubs.size()) : null;
        List<Queue> list = queues;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Queue) obj).getIsAcceptingJoins()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        this.analyticsHelper.d("tools/virtualqueue/selectexperience", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("queue.list", CollectionsKt.joinToString$default(list, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.core.manager.c
            public final Object invoke(Object obj2) {
                return VirtualQueueAnalytics.trackSelectQueuesLoad$lambda$1((Queue) obj2);
            }
        }, 30, (Object) null) + VirtualQueueConstants.COMMA + (numberOfHubs != null ? CollectionsKt.joinToString$default(numberOfHubs, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.core.manager.d
            public final Object invoke(Object obj2) {
                return VirtualQueueAnalytics.trackSelectQueuesLoad$lambda$2((Hub) obj2);
            }
        }, 30, (Object) null) : null)), TuplesKt.to("numberOfQueues", String.valueOf(queues.size())), TuplesKt.to("search.results", String.valueOf(size)), TuplesKt.to("fastpass.park", String.valueOf(selectedParkName)), TuplesKt.to("&&products", buildProductString(queues)), TuplesKt.to("booking.window", "0"), TuplesKt.to("&&events", "event140=1"), TuplesKt.to("location", String.valueOf(selectedParkName)), TuplesKt.to("numberOfHubs", String.valueOf(numValueOf))}));
    }

    public final void trackSelectQueuesMyQueues() {
        trackActionWithLinkCategory("SelectQueue_MyQueues", "VQ");
    }

    public final void trackTripsConfirmPartyLoad(int familyFriendsEligibleCount, int familyFriendsIneligibleCount, @NotNull String familyFriendsIneligibleReasons, int tripPartyTotal, int tripPartyEligibleCount, int tripPartyIneligibleCount, @NotNull String tripPartyIneligibleReasons, @NotNull Queue queue, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(familyFriendsIneligibleReasons, "familyFriendsIneligibleReasons");
        Intrinsics.checkNotNullParameter(tripPartyIneligibleReasons, "tripPartyIneligibleReasons");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/confirmparty", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("total.eligible", String.valueOf(familyFriendsEligibleCount)), TuplesKt.to("total.ineligible", String.valueOf(familyFriendsIneligibleCount)), TuplesKt.to("party.ineligiblereasons", familyFriendsIneligibleReasons), TuplesKt.to("tripparty.total", String.valueOf(tripPartyTotal)), TuplesKt.to("tripparty.eligible", String.valueOf(tripPartyEligibleCount)), TuplesKt.to("tripparty.ineligible", String.valueOf(tripPartyIneligibleCount)), TuplesKt.to("tripparty.ineligiblereasons", tripPartyIneligibleReasons), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("link.category", "VQ")}));
    }

    public final void trackTripsConfirmPartyStart(int selectedTripPartyCount, int selectedFamilyFriendsCount, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        this.analyticsHelper.b("SelectQueue_Start", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("search.tripparty", String.valueOf(selectedTripPartyCount)), TuplesKt.to("search.familyfriends", String.valueOf(selectedFamilyFriendsCount)), TuplesKt.to("page.detailname", queue.getName())}));
    }

    public final void trackTripsFamilyFriendsDrawer(boolean expanded) {
        this.analyticsHelper.b(expanded ? "familyfriends_expand" : "familyfriends_collapse", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ")}));
    }

    public final void trackTripsReviewDetailsContinue(int totalPartySize, int familyFriendsEligibleCount, int tripPartyTotal, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        this.analyticsHelper.b("ReviewDetails_Continue", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("total.partysize", String.valueOf(totalPartySize)), TuplesKt.to("total.eligible", String.valueOf(familyFriendsEligibleCount)), TuplesKt.to("tripparty.total", String.valueOf(tripPartyTotal)), TuplesKt.to("page.detailname", queue.getName())}));
    }

    public final void trackTripsReviewDetailsLoad(int familyFriendsCount, int tripPartyTotal, @NotNull Queue queue, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/virtualqueue/reviewdetails", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("total.eligible", String.valueOf(familyFriendsCount)), TuplesKt.to("tripparty.total", String.valueOf(tripPartyTotal)), TuplesKt.to("page.detailname", queue.getName()), TuplesKt.to("link.category", "VQ")}));
    }

    public final void trackTripsSelectAllEligible(@NotNull String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.analyticsHelper.b("SelectAllEligible", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "VQ"), TuplesKt.to("page.detailname", queueName)}));
    }

    private final String buildProductString(List<Queue> queues) {
        String string$default;
        ArrayList arrayListI = q1.i();
        for (Queue queue : queues) {
            int waitTimeMin = queue.getWaitTimeMin();
            int waitTimeMax = queue.getWaitTimeMax();
            if (waitTimeMin == 0 && waitTimeMax == 0) {
                string$default = "";
            } else if (waitTimeMin == waitTimeMax) {
                string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionEstimatedWaitSingle, MapsKt.mapOf(TuplesKt.to("time", String.valueOf(waitTimeMin))), null, false, 12, null);
            } else {
                string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionEstimatedWaitRange, MapsKt.mapOf(new Pair[]{TuplesKt.to("minTime", String.valueOf(waitTimeMin)), TuplesKt.to("maxTime", String.valueOf(waitTimeMax))}), null, false, 12, null);
            }
            VirtualQueueAnalytics virtualQueueAnalytics = this;
            arrayListI.add(virtualQueueAnalytics.buildSingleProductString(StringsKt.substringBefore$default(queue.getExternalDefinitionId(), ";", (String) null, 2, (Object) null), 1, BitmapDescriptorFactory.HUE_RED, queue.getName(), string$default, queue.getPostedSummonReturnWindowMinutes(), -1, null, false, true));
            this = virtualQueueAnalytics;
        }
        Intrinsics.checkNotNull(arrayListI);
        return CollectionsKt.joinToString$default(arrayListI, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
