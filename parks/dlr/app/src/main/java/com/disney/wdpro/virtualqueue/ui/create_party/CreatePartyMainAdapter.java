package com.disney.wdpro.virtualqueue.ui.create_party;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.support.sticky_header.l;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.DetailAdapter;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.LoadingAdapter;
import com.disney.wdpro.virtualqueue.ui.common.QueueAction;
import com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0004Å\u0001Æ\u0001BS\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010%\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020)H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020)2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020)2\u0006\u0010:\u001a\u00020$¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020)¢\u0006\u0004\b=\u00105J\r\u0010>\u001a\u00020)¢\u0006\u0004\b>\u00105J=\u0010D\u001a\u00020)2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020)2\u0006\u0010F\u001a\u00020,¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020)2\u0006\u0010I\u001a\u00020,¢\u0006\u0004\bJ\u0010HJ-\u0010N\u001a\u00020)2\u0006\u0010#\u001a\u00020\"2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020\u00122\u0006\u0010M\u001a\u00020$¢\u0006\u0004\bN\u0010OJ)\u0010S\u001a\u00020\u00122\f\u0010P\u001a\b\u0012\u0004\u0012\u00020@0?2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0?¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020\u00022\u0006\u0010V\u001a\u00020U2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\bW\u0010XJ\u001f\u0010[\u001a\u00020)2\u0006\u0010Y\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020,H\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010^\u001a\u00020)2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u00020)2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b`\u0010_J\u000f\u0010a\u001a\u00020,H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020,H\u0016¢\u0006\u0004\bc\u0010bJ\u0017\u0010d\u001a\u00020,2\u0006\u0010Z\u001a\u00020,H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020,2\u0006\u0010Z\u001a\u00020,H\u0016¢\u0006\u0004\bf\u0010eJ\u0017\u0010g\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020,H\u0016¢\u0006\u0004\bg\u0010hJ9\u0010k\u001a\u00020)2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020@0?2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0?2\u0006\u0010#\u001a\u00020\"2\u0006\u0010j\u001a\u00020$¢\u0006\u0004\bk\u0010lJ+\u0010m\u001a\u00020)2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0?2\u0006\u0010#\u001a\u00020\"2\u0006\u0010j\u001a\u00020$¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020)2\u0006\u0010o\u001a\u00020\u0012H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020)2\u0006\u00101\u001a\u00020rH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0012H\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u0012H\u0016¢\u0006\u0004\bw\u0010vJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020)2\u0006\u0010{\u001a\u00020,H\u0016¢\u0006\u0004\b|\u0010HJ,\u0010\u0082\u0001\u001a\u00020)2\u0006\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020}2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b\u0084\u0001\u0010bJ\u0011\u0010\u0085\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0085\u0001\u00105J\u0011\u0010\u0086\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b\u0086\u0001\u0010bJ\u0011\u0010\u0087\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0087\u0001\u0010vR\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u008b\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u008c\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u008d\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u008e\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u008f\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0090\u0001R\u0017\u0010\u0091\u0001\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R.\u0010\u0093\u0001\u001a\u00020,8\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0006\b\u0093\u0001\u0010\u0092\u0001\u0012\u0005\b\u0096\u0001\u00105\u001a\u0005\b\u0094\u0001\u0010b\"\u0005\b\u0095\u0001\u0010HR.\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u0012\u0005\b\u009d\u0001\u00105\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001f\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009a\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020r0\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u009a\u0001R\u001e\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020r0\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u009a\u0001R\u001f\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u009a\u0001R\u001f\u0010¥\u0001\u001a\n\u0012\u0005\u0012\u00030¤\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R1\u0010«\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b«\u0001\u0010¬\u0001\u0012\u0005\b±\u0001\u00105\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¶\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010·\u0001R\u0018\u0010¹\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u0018\u0010º\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010·\u0001R\u0018\u0010¼\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010¿\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Â\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0017\u0010I\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010\u0092\u0001R\u0019\u0010P\u001a\b\u0012\u0004\u0012\u00020@0?8F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010\u009c\u0001¨\u0006Ç\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter$MaxPartyAlertActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "", "selectGuestsInParty", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "selectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "ineligibleGuestAdapterFactory", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;ZLcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "", "setupHeightRestrictions", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)Ljava/lang/String;", "setupQueueParkName", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)Ljava/lang/String;", "", "setupQueueSubpark", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "item", "isStickyHeader", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "updateList", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "loadingString", "showLoading", "(Ljava/lang/String;)V", "dataSetChanged", "checkSelectedGuestForFirstTime", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "partyLinkedGuests", "otherLinkedGuests", "notEligibleGuests", "setGuests", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "maxAnonymousPartySize", "setTotalGuests", "(I)V", "maxPartySize", "updateMaxPartySize", "dScribeHeight", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, "formattedDisplay", "setQueueNameHeader", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;ZLjava/lang/String;)V", "selectedGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "conflicts", "hasGuestConflict", "(Ljava/util/List;Ljava/util/List;)Z", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getItemCount", "()I", "getNextHeaderOffset", "getItemViewType", "(I)I", "getHeaderType", "isHeader", "(I)Z", "ineligiblePartyGuests", "parkName", "displayIneligibleGuestsItemOnly", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "updateGuestConflicts", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "selected", "onSelectAllStateChange", "(Z)V", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "guestSelectionUpdated", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)V", "hasReachedMaxParty", "()Z", "shouldEnableSelectAll", "Lcom/disney/wdpro/virtualqueue/ui/common/QueueAction;", "actionType", "()Lcom/disney/wdpro/virtualqueue/ui/common/QueueAction;", AnonymousPartySizeAdapter.PARTY_SIZE, "updatePartySize", "Landroid/widget/TextView;", "minus", "plus", "Landroid/widget/LinearLayout;", "warningLayout", "updateClosedQueueMessage", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "getYourPartySize", "onLinkTicketClicked", "getMaxPartySize", "isGuestSelected", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Z", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "nextHeaderOffset", "I", "eligibleGuestCount", "getEligibleGuestCount$virtual_queue_lib_release", "setEligibleGuestCount$virtual_queue_lib_release", "getEligibleGuestCount$virtual_queue_lib_release$annotations", "", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "guestItemsInConflict", "guestsInParty", "otherGuests", "ineligibleGuests", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "queueNameViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;", "anonymousPartySizeViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;", "getAnonymousPartySizeViewItem$virtual_queue_lib_release", "()Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;", "setAnonymousPartySizeViewItem$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;)V", "getAnonymousPartySizeViewItem$virtual_queue_lib_release$annotations", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "selectAllViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "yourPartyViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "anyoneElseViewItem", "maxPartyAlertViewItem", "notEligibleViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "linkTicketViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "loadingViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "emptyListViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "getSelectedGuests", "CreatePartyViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreatePartyMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePartyMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n1374#2:717\n1460#2,5:718\n1563#2:723\n1634#2,3:724\n1878#2,3:727\n1878#2,3:730\n1878#2,3:733\n1878#2,3:736\n1869#2:739\n1870#2:741\n1869#2,2:742\n1#3:740\n*S KotlinDebug\n*F\n+ 1 CreatePartyMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter\n*L\n280#1:717\n280#1:718,5\n281#1:723\n281#1:724,3\n439#1:727,3\n458#1:730,3\n477#1:733,3\n506#1:736,3\n512#1:739\n512#1:741\n526#1:742,2\n*E\n"})
public final class CreatePartyMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0>, SelectAllAdapter.SelectAllActions, YourPartySectionHeaderAdapter.YourPartyActions, SelectLinkedGuestAdapter.SelectLinkedGuestActions, SectionHeaderAdapter.SectionHeaderActions, LinkTicketAdapter.LinkTicketActions, AnonymousPartySizeAdapter.AnonymousPartySizeActions, MaxPartyAlertAdapter.MaxPartyAlertActions {
    public static final int $stable = 8;

    @Nullable
    private final CreatePartyActions actions;

    @NotNull
    private AnonymousPartySizeAdapter.AnonymousPartySizeViewItem anonymousPartySizeViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem anyoneElseViewItem;

    @NotNull
    private final Context context;

    @NotNull
    private final m1<Object> delegateAdapters;
    private int eligibleGuestCount;

    @NotNull
    private final DetailAdapter.DetailViewItem emptyListViewItem;

    @NotNull
    private final FacilityUtils facilityUtils;

    @NotNull
    private final List<IneligibleGuestAdapter.IneligibleGuestViewItem> guestItemsInConflict;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> guestsInParty;

    @NotNull
    private final List<IneligibleGuestAdapter.IneligibleGuestViewItem> ineligibleGuests;

    @NotNull
    private final List<AccessibleRecyclerViewItem> items;

    @NotNull
    private final LinkTicketAdapter.LinkTicketViewType linkTicketViewItem;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final LoadingAdapter.LoadingViewType loadingViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem maxPartyAlertViewItem;
    private int maxPartySize;
    private final int nextHeaderOffset;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem notEligibleViewItem;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> otherGuests;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final QueueNameAdapter.QueueNameViewItem queueNameViewItem;

    @NotNull
    private final SelectAllAdapter.SelectAllViewType selectAllViewItem;
    private final boolean selectGuestsInParty;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem yourPartyViewItem;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CreatePartyViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePartyViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "selectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "ineligibleGuestAdapterFactory", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "", "selectGuestsInParty", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "create", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Z)Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final FacilityUtils facilityUtils;

        @NotNull
        private final IneligibleGuestAdapter.Factory ineligibleGuestAdapterFactory;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final n parkAppConfiguration;

        @NotNull
        private final SelectLinkedGuestAdapter.Factory selectLinkedGuestAdapterFactory;

        @Inject
        public Factory(@NotNull LinkedGuestUtils linkedGuestUtils, @NotNull n nVar, @NotNull FacilityUtils facilityUtils, @NotNull SelectLinkedGuestAdapter.Factory factory, @NotNull IneligibleGuestAdapter.Factory factory2) {
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
            Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
            Intrinsics.checkNotNullParameter(factory, "selectLinkedGuestAdapterFactory");
            Intrinsics.checkNotNullParameter(factory2, "ineligibleGuestAdapterFactory");
            this.linkedGuestUtils = linkedGuestUtils;
            this.parkAppConfiguration = nVar;
            this.facilityUtils = facilityUtils;
            this.selectLinkedGuestAdapterFactory = factory;
            this.ineligibleGuestAdapterFactory = factory2;
        }

        public static /* synthetic */ CreatePartyMainAdapter create$default(Factory factory, Context context, CreatePartyActions createPartyActions, VirtualQueueThemer virtualQueueThemer, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                createPartyActions = null;
            }
            return factory.create(context, createPartyActions, virtualQueueThemer, z);
        }

        @NotNull
        public final CreatePartyMainAdapter create(@NotNull Context context, @Nullable CreatePartyActions actions, @NotNull VirtualQueueThemer vqThemer, boolean selectGuestsInParty) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new CreatePartyMainAdapter(context, actions, vqThemer, selectGuestsInParty, this.linkedGuestUtils, this.parkAppConfiguration, this.facilityUtils, this.selectLinkedGuestAdapterFactory, this.ineligibleGuestAdapterFactory);
        }
    }

    public CreatePartyMainAdapter(@NotNull Context context, @Nullable CreatePartyActions createPartyActions, @NotNull VirtualQueueThemer virtualQueueThemer, boolean z, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull n nVar, @NotNull FacilityUtils facilityUtils, @NotNull SelectLinkedGuestAdapter.Factory factory, @NotNull IneligibleGuestAdapter.Factory factory2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(factory, "selectLinkedGuestAdapterFactory");
        Intrinsics.checkNotNullParameter(factory2, "ineligibleGuestAdapterFactory");
        this.context = context;
        this.actions = createPartyActions;
        this.vqThemer = virtualQueueThemer;
        this.selectGuestsInParty = z;
        this.linkedGuestUtils = linkedGuestUtils;
        this.parkAppConfiguration = nVar;
        this.facilityUtils = facilityUtils;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.vq_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.vq_hr_height);
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
        this.guestItemsInConflict = new ArrayList();
        ArrayList arrayListI2 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        this.guestsInParty = arrayListI2;
        ArrayList arrayListI3 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI3, "newArrayList(...)");
        this.otherGuests = arrayListI3;
        ArrayList arrayListI4 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI4, "newArrayList(...)");
        this.ineligibleGuests = arrayListI4;
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        QueueNameAdapter.QueueNameViewItem queueNameViewItem = new QueueNameAdapter.QueueNameViewItem(10034);
        this.queueNameViewItem = queueNameViewItem;
        this.anonymousPartySizeViewItem = new AnonymousPartySizeAdapter.AnonymousPartySizeViewItem(10006, 1, 1, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyInstructionalDetail, null, false, 6, null), VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyTotalGuestsHeader, null, false, 6, null));
        SelectAllAdapter.SelectAllViewType selectAllViewType = new SelectAllAdapter.SelectAllViewType();
        this.selectAllViewItem = selectAllViewType;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.YOUR_PARTY_VIEW_TYPE, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyYourPartyHeader, null, false, 6, null));
        this.yourPartyViewItem = sectionHeaderViewItem;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem2 = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.ANYONE_ELSE_VIEW_TYPE, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyNotInPartyHeader, null, false, 6, null));
        this.anyoneElseViewItem = sectionHeaderViewItem2;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem3 = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.MAX_PARTY_ALERT_VIEW_TYPE, "");
        this.maxPartyAlertViewItem = sectionHeaderViewItem3;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem4 = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.NOT_ELIGIBLE_VIEW_TYPE, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyNotEligibleHeader, null, false, 6, null));
        this.notEligibleViewItem = sectionHeaderViewItem4;
        LinkTicketAdapter.LinkTicketViewType linkTicketViewType = new LinkTicketAdapter.LinkTicketViewType();
        this.linkTicketViewItem = linkTicketViewType;
        String str = null;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(str, 1, str);
        this.loadingViewItem = loadingViewType;
        DetailAdapter.DetailViewItem detailViewItem = new DetailAdapter.DetailViewItem(10031, null, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyEmptyListDetail, null, false, 6, null), null, 10, null);
        this.emptyListViewItem = detailViewItem;
        m1Var.k(loadingViewType.getViewType(), new LoadingAdapter(LoadingAdapter.LoadingStyleUI.COMMON_LOADING, context, virtualQueueThemer, "VqCreatePartyLoader", "CreatePartyFragment"));
        m1Var.k(queueNameViewItem.getViewType(), new QueueNameAdapter(virtualQueueThemer));
        m1Var.k(this.anonymousPartySizeViewItem.getViewType(), new AnonymousPartySizeAdapter(this, virtualQueueThemer));
        m1Var.k(selectAllViewType.getViewType(), new SelectAllAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem.getViewType(), new YourPartySectionHeaderAdapter(this, virtualQueueThemer));
        m1Var.k(detailViewItem.getViewType(), new DetailAdapter());
        m1Var.k(linkTicketViewType.getViewType(), new LinkTicketAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem2.getViewType(), new SectionHeaderAdapter(virtualQueueThemer, this));
        m1Var.k(sectionHeaderViewItem3.getViewType(), new MaxPartyAlertAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem4.getViewType(), new SectionHeaderAdapter(virtualQueueThemer, this));
        m1Var.k(10001, factory.create(context, this, virtualQueueThemer));
        m1Var.k(10036, factory2.create(context, virtualQueueThemer));
    }

    public static /* synthetic */ void getAnonymousPartySizeViewItem$virtual_queue_lib_release$annotations() {
    }

    public static /* synthetic */ void getEligibleGuestCount$virtual_queue_lib_release$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final g getStickyHeaderItem(int viewType) {
        if (viewType == this.yourPartyViewItem.getViewType()) {
            return this.yourPartyViewItem;
        }
        if (viewType == this.anyoneElseViewItem.getViewType()) {
            return this.anyoneElseViewItem;
        }
        return null;
    }

    private final boolean isStickyHeader(g item) {
        return Intrinsics.areEqual(item, this.yourPartyViewItem) || Intrinsics.areEqual(item, this.anyoneElseViewItem);
    }

    @SuppressLint({"VisibleForTests"})
    private final String setupHeightRestrictions(Facility facility, Queue queue) {
        List<FacilityFacet> facets;
        String value = "";
        if (facility != null && (facets = facility.getFacets()) != null) {
            for (FacilityFacet facilityFacet : facets) {
                if (Intrinsics.areEqual(facilityFacet.getCategory(), "height")) {
                    value = facilityFacet.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                }
            }
        }
        return value.length() == 0 ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueHeightRestrictions, queue.getContentId(), false, 4, null) : value;
    }

    @SuppressLint({"VisibleForTests"})
    private final String setupQueueParkName(Queue queue) {
        String ancestorEntertainmentVenue;
        String ancestorThemePark;
        Facility facility = this.facilityUtils.getFacility(queue.getExternalDefinitionId());
        String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionPark, queue.getContentId(), false, 4, null);
        if (!StringsKt.isBlank(string$default)) {
            return string$default;
        }
        if (facility != null && (ancestorThemePark = facility.getAncestorThemePark()) != null && (!StringsKt.isBlank(ancestorThemePark))) {
            return facility.getAncestorThemePark();
        }
        if (facility == null || (ancestorEntertainmentVenue = facility.getAncestorEntertainmentVenue()) == null || !(!StringsKt.isBlank(ancestorEntertainmentVenue))) {
            return null;
        }
        return facility.getAncestorEntertainmentVenue();
    }

    private final void setupQueueSubpark(Queue queue) {
        String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionLocatedAt, queue.getContentId(), false, 4, null);
        String string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionSubpark, queue.getContentId(), false, 4, null);
        this.queueNameViewItem.setVqParkLocatedAt(string$default);
        this.queueNameViewItem.setVqSubParkName(string$default2);
    }

    private final void updateList() {
        this.items.clear();
        int size = this.guestsInParty.size() + this.otherGuests.size();
        this.eligibleGuestCount = size;
        if (size == 0 && this.ineligibleGuests.size() == 0) {
            this.items.add(this.queueNameViewItem);
            this.items.add(this.emptyListViewItem);
            this.items.add(this.linkTicketViewItem);
            if (!Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR) || this.items.contains(this.yourPartyViewItem) || this.items.contains(this.anyoneElseViewItem)) {
                return;
            }
            this.linkTicketViewItem.setShowDivider(true);
            return;
        }
        this.items.add(this.queueNameViewItem);
        int i = 0;
        if (this.eligibleGuestCount > 0) {
            this.items.add(this.selectAllViewItem);
            this.queueNameViewItem.setShowDivider(true);
        } else {
            this.queueNameViewItem.setShowDivider(false);
        }
        if (this.guestsInParty.size() > 0) {
            this.items.add(this.yourPartyViewItem);
            v0 v0VarX = e0.p(this.guestsInParty).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator());
            Intrinsics.checkNotNull(v0VarX);
            int i2 = 0;
            for (Object obj : v0VarX) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj;
                selectLinkedGuestViewItem.setSelected(true);
                selectLinkedGuestViewItem.setIndex(i3);
                selectLinkedGuestViewItem.setSectionTotal(v0VarX.size());
                i2 = i3;
            }
            this.items.addAll(v0VarX);
        }
        if (this.otherGuests.size() > 0) {
            this.items.add(this.anyoneElseViewItem);
            if (this.guestsInParty.size() >= this.maxPartySize && this.otherGuests.size() >= 1) {
                this.items.add(this.maxPartyAlertViewItem);
            }
            v0 v0VarX2 = e0.p(this.otherGuests).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator());
            Intrinsics.checkNotNull(v0VarX2);
            int i4 = 0;
            for (Object obj2 : v0VarX2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem2 = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2;
                selectLinkedGuestViewItem2.setSelected(false);
                selectLinkedGuestViewItem2.setIndex(i5);
                selectLinkedGuestViewItem2.setSectionTotal(v0VarX2.size());
                i4 = i5;
            }
            this.items.addAll(v0VarX2);
        }
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR)) {
            this.items.add(this.linkTicketViewItem);
        }
        if (this.ineligibleGuests.size() > 0) {
            this.items.add(this.notEligibleViewItem);
            v0 v0VarX3 = e0.p(this.ineligibleGuests).x(IneligibleGuestAdapter.IneligibleGuestViewItem.INSTANCE.getSortComparator());
            Intrinsics.checkNotNull(v0VarX3);
            for (Object obj3 : v0VarX3) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem = (IneligibleGuestAdapter.IneligibleGuestViewItem) obj3;
                ineligibleGuestViewItem.setIndex(i6);
                ineligibleGuestViewItem.setSectionTotal(v0VarX3.size());
                i = i6;
            }
            this.items.addAll(v0VarX3);
            if (Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR) && !this.items.contains(this.yourPartyViewItem) && !this.items.contains(this.anyoneElseViewItem)) {
                this.linkTicketViewItem.setShowDivider(true);
            }
        }
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.updatedPartySize(getYourPartySize());
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter.SelectAllActions
    @NotNull
    public QueueAction actionType() {
        return QueueAction.JOIN_QUEUE;
    }

    public final void checkSelectedGuestForFirstTime() {
        if (!this.selectGuestsInParty) {
            onSelectAllStateChange(false);
        } else {
            updateList();
            dataSetChanged();
        }
    }

    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    public final void displayIneligibleGuestsItemOnly(@NotNull List<LinkedGuest> ineligiblePartyGuests, @NotNull List<Conflict> conflicts, @NotNull Queue queue, @NotNull String parkName) {
        Object next;
        Intrinsics.checkNotNullParameter(ineligiblePartyGuests, "ineligiblePartyGuests");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        Iterator<LinkedGuest> it = ineligiblePartyGuests.iterator();
        while (it.hasNext()) {
            arrayListI.add(new IneligibleGuestAdapter.IneligibleGuestViewItem(it.next(), 0, 0, 6, null));
        }
        v0 v0VarX = e0.p(arrayListI).x(IneligibleGuestAdapter.IneligibleGuestViewItem.INSTANCE.getSortComparator());
        Intrinsics.checkNotNull(v0VarX);
        int i = 0;
        for (Object obj : v0VarX) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem = (IneligibleGuestAdapter.IneligibleGuestViewItem) obj;
            ineligibleGuestViewItem.setIndex(i2);
            ineligibleGuestViewItem.setSectionTotal(v0VarX.size());
            i = i2;
        }
        for (Conflict conflict : conflicts) {
            for (String str : conflict.getGuestIds()) {
                Iterator it2 = arrayListI.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((IneligibleGuestAdapter.IneligibleGuestViewItem) next).getGuest().getGuestId(), str));
                IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem2 = (IneligibleGuestAdapter.IneligibleGuestViewItem) next;
                if (ineligibleGuestViewItem2 != null) {
                    ineligibleGuestViewItem2.setDetailString(this.vqThemer.getDetailForConflict(conflict.getConflictType(), queue, parkName, true));
                }
            }
        }
        this.items.clear();
        this.items.addAll(v0VarX);
        dataSetChanged();
    }

    @NotNull
    /* JADX INFO: renamed from: getAnonymousPartySizeViewItem$virtual_queue_lib_release, reason: from getter */
    public final AnonymousPartySizeAdapter.AnonymousPartySizeViewItem getAnonymousPartySizeViewItem() {
        return this.anonymousPartySizeViewItem;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: getEligibleGuestCount$virtual_queue_lib_release, reason: from getter */
    public final int getEligibleGuestCount() {
        return this.eligibleGuestCount;
    }

    public int getHeaderType(int position) {
        AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(position);
        if (isStickyHeader(accessibleRecyclerViewItem)) {
            return accessibleRecyclerViewItem.getViewType();
        }
        return -1;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<AccessibleRecyclerViewItem> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.MaxPartyAlertAdapter.MaxPartyAlertActions
    public int getMaxPartySize() {
        return this.maxPartySize;
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    @NotNull
    public final List<LinkedGuest> getSelectedGuests() {
        ArrayList arrayListI = n1.i();
        Iterator<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> it = this.guestsInParty.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getGuest());
        }
        Intrinsics.checkNotNull(arrayListI);
        return arrayListI;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.YourPartySectionHeaderAdapter.YourPartyActions
    public int getYourPartySize() {
        return this.guestsInParty.size();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter.SelectLinkedGuestActions
    public void guestSelectionUpdated(@NotNull SelectLinkedGuestAdapter.SelectLinkedGuestViewItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        boolean selected = item.getSelected();
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = selected ? this.otherGuests : this.guestsInParty;
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list2 = selected ? this.guestsInParty : this.otherGuests;
        list.remove(item);
        list2.add(item);
        boolean z = this.otherGuests.size() == 0;
        if (this.selectAllViewItem.getSelected() != z) {
            this.selectAllViewItem.setSelected(z);
        }
        int iIndexOf = this.items.indexOf(item);
        int i = iIndexOf + 1;
        if (this.items.size() <= i) {
            i = iIndexOf - 1;
        }
        if (list.size() == 0) {
            i--;
        }
        updateList();
        dataSetChanged();
        String string$default = selected ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestAddedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("group", VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartyHeader, null, false, 6, null))}), null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestRemovedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("group", VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartyHeader, null, false, 6, null))}), null, false, 12, null);
        boolean z2 = this.items.indexOf(this.maxPartyAlertViewItem) == -1;
        boolean z3 = this.items.indexOf(this.anyoneElseViewItem) == -1;
        int iIndexOf2 = this.items.indexOf(this.anyoneElseViewItem);
        if (!z2) {
            AccessibleRecyclerViewItem.makeAccessibilityFocusRequest$default(this.items.get(iIndexOf2 + 1), null, 1, null);
        } else if (z3) {
            this.items.get(this.items.indexOf(this.yourPartyViewItem)).makeAccessibilityFocusRequest(string$default);
        } else if (iIndexOf2 != -1) {
            this.items.get(iIndexOf2).makeAccessibilityFocusRequest(string$default);
        } else {
            this.items.get(i).makeAccessibilityFocusRequest(string$default);
        }
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.toggledGuestSelection(selected);
        }
    }

    public final boolean hasGuestConflict(@NotNull List<LinkedGuest> selectedGuests, @NotNull List<Conflict> conflicts) {
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = conflicts.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Conflict) it.next()).getGuestIds());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        List<LinkedGuest> list = selectedGuests;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LinkedGuest) it2.next()).getGuestId());
        }
        return !CollectionsKt.intersect(arrayList2, listDistinct).isEmpty();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter.SelectAllActions, com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter.SelectLinkedGuestActions
    public boolean hasReachedMaxParty() {
        return this.guestsInParty.size() >= this.maxPartySize;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter.SectionHeaderActions
    public boolean isGuestSelected() {
        return this.guestsInParty.size() > 0;
    }

    public boolean isHeader(int position) {
        return isStickyHeader(this.items.get(position));
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        showLoading(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyLoading, null, false, 6, null));
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.LinkTicketAdapter.LinkTicketActions
    public void onLinkTicketClicked() {
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.showLinkTicket();
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter.SelectAllActions
    public void onSelectAllStateChange(boolean selected) {
        if (selected) {
            this.guestsInParty.addAll(this.otherGuests);
            this.otherGuests.clear();
        } else {
            this.otherGuests.addAll(this.guestsInParty);
            this.guestsInParty.clear();
        }
        updateList();
        dataSetChanged();
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("group", VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartyHeader, null, false, 6, null)));
        this.selectAllViewItem.makeAccessibilityFocusRequest(selected ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonAllGuestsAddedAccessibility, mapMapOf, null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonAllGuestsRemovedAccessibility, mapMapOf, null, false, 12, null));
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.toggledSelectAll(selected);
        }
    }

    public final void setAnonymousPartySizeViewItem$virtual_queue_lib_release(@NotNull AnonymousPartySizeAdapter.AnonymousPartySizeViewItem anonymousPartySizeViewItem) {
        Intrinsics.checkNotNullParameter(anonymousPartySizeViewItem, "<set-?>");
        this.anonymousPartySizeViewItem = anonymousPartySizeViewItem;
    }

    public final void setEligibleGuestCount$virtual_queue_lib_release(int i) {
        this.eligibleGuestCount = i;
    }

    public final void setGuests(@Nullable List<LinkedGuest> partyLinkedGuests, @Nullable List<LinkedGuest> otherLinkedGuests, @Nullable List<LinkedGuest> notEligibleGuests) {
        this.guestsInParty.clear();
        this.otherGuests.clear();
        this.ineligibleGuests.clear();
        if (partyLinkedGuests != null) {
            Iterator<LinkedGuest> it = partyLinkedGuests.iterator();
            while (it.hasNext()) {
                this.guestsInParty.add(new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(it.next(), 0, 0));
            }
        }
        if (otherLinkedGuests != null) {
            Iterator<LinkedGuest> it2 = otherLinkedGuests.iterator();
            while (it2.hasNext()) {
                this.otherGuests.add(new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(it2.next(), 0, 0));
            }
        }
        if (notEligibleGuests != null) {
            Iterator<LinkedGuest> it3 = notEligibleGuests.iterator();
            while (it3.hasNext()) {
                this.ineligibleGuests.add(new IneligibleGuestAdapter.IneligibleGuestViewItem(it3.next(), 0, 0, 6, null));
            }
        }
        this.selectAllViewItem.setSelected(this.otherGuests.isEmpty());
        updateList();
        dataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0032  */
    public final void setQueueNameHeader(@NotNull Queue queue, @NotNull String dScribeHeight, boolean suppressHowToEnter, @NotNull String formattedDisplay) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(dScribeHeight, "dScribeHeight");
        Intrinsics.checkNotNullParameter(formattedDisplay, "formattedDisplay");
        this.queueNameViewItem.setQueueName(queue.getName());
        String str = setupHeightRestrictions(this.facilityUtils.getFacility(queue.getExternalDefinitionId()), queue);
        QueueNameAdapter.QueueNameViewItem queueNameViewItem = this.queueNameViewItem;
        if (Intrinsics.areEqual(dScribeHeight, VirtualQueueConstants.NO_HEIGHT)) {
            dScribeHeight = "";
        } else if (dScribeHeight.length() <= 0) {
            if (StringsKt.isBlank(str)) {
                dScribeHeight = "";
            } else {
                dScribeHeight = str;
            }
        }
        queueNameViewItem.setHeightRestrictions(dScribeHeight);
        if (suppressHowToEnter) {
            this.queueNameViewItem.setHowToEnterDescription("");
            this.queueNameViewItem.setHowToEnterHeader("");
        } else {
            this.queueNameViewItem.setHowToEnterDescription(queue.getHowToEnterMessage());
            this.queueNameViewItem.setHowToEnterHeader(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueHowToEnterTitle, queue.getContentId(), false, 4, null));
        }
        this.maxPartySize = queue.getMaxPartySize();
        QueueNameAdapter.QueueNameViewItem queueNameViewItem2 = this.queueNameViewItem;
        String str2 = setupQueueParkName(queue);
        queueNameViewItem2.setVqParkName(str2 != null ? str2 : "");
        setupQueueSubpark(queue);
        this.queueNameViewItem.setValidOnDate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.ReviewDetailsValidOn, MapsKt.mapOf(TuplesKt.to("date", formattedDisplay)), null, false, 12, null));
    }

    public final void setTotalGuests(int maxAnonymousPartySize) {
        this.anonymousPartySizeViewItem.setMaxPartySize(maxAnonymousPartySize);
        this.anonymousPartySizeViewItem.setWarningText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyWarningDetail, MapsKt.mapOf(TuplesKt.to("maxGuests", String.valueOf(maxAnonymousPartySize))), null, false, 12, null));
        this.items.clear();
        this.items.add(this.queueNameViewItem);
        this.items.add(this.anonymousPartySizeViewItem);
        dataSetChanged();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter.SelectAllActions
    public boolean shouldEnableSelectAll() {
        return this.maxPartySize >= this.eligibleGuestCount;
    }

    public final void showLoading(@NotNull String loadingString) {
        Intrinsics.checkNotNullParameter(loadingString, "loadingString");
        this.items.clear();
        this.loadingViewItem.setLoadingString(loadingString);
        this.items.add(this.loadingViewItem);
        dataSetChanged();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter.AnonymousPartySizeActions
    public void updateClosedQueueMessage(@NotNull TextView minus, @NotNull TextView plus, @NotNull LinearLayout warningLayout) {
        Intrinsics.checkNotNullParameter(minus, "minus");
        Intrinsics.checkNotNullParameter(plus, "plus");
        Intrinsics.checkNotNullParameter(warningLayout, "warningLayout");
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.closedQuMessage(minus, plus, warningLayout);
        }
    }

    public final void updateGuestConflicts(@NotNull List<Conflict> conflicts, @NotNull Queue queue, @NotNull String parkName) {
        Object next;
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.guestItemsInConflict.clear();
        for (Conflict conflict : conflicts) {
            for (String str : conflict.getGuestIds()) {
                Iterator<T> it = this.ineligibleGuests.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((IneligibleGuestAdapter.IneligibleGuestViewItem) next).getGuest().getGuestId(), str));
                IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem = (IneligibleGuestAdapter.IneligibleGuestViewItem) next;
                if (ineligibleGuestViewItem != null) {
                    ineligibleGuestViewItem.setDetailString(this.vqThemer.getDetailForConflict(conflict.getConflictType(), queue, parkName, true));
                    this.guestItemsInConflict.add(ineligibleGuestViewItem);
                }
            }
        }
    }

    public final void updateMaxPartySize(int maxPartySize) {
        if (this.anonymousPartySizeViewItem.getPartySize() > maxPartySize) {
            this.anonymousPartySizeViewItem.setPartySize(maxPartySize);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter.AnonymousPartySizeActions
    public void updatePartySize(int partySize) {
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.updateAnonymousPartySize(partySize);
        }
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(accessibleRecyclerViewItem.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, accessibleRecyclerViewItem);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }

    public /* synthetic */ CreatePartyMainAdapter(Context context, CreatePartyActions createPartyActions, VirtualQueueThemer virtualQueueThemer, boolean z, LinkedGuestUtils linkedGuestUtils, n nVar, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, IneligibleGuestAdapter.Factory factory2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : createPartyActions, virtualQueueThemer, z, linkedGuestUtils, nVar, facilityUtils, factory, factory2);
    }
}
