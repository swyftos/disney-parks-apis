package com.disney.wdpro.virtualqueue.ui.create_party;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.support.sticky_header.l;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.TripGuest;
import com.disney.wdpro.virtualqueue.service.model.TripGuestIneligibleReason;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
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
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0002º\u0001BK\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J!\u0010.\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b.\u0010/J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020#2\u0006\u0010\u001f\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020&H\u0002¢\u0006\u0004\b7\u0010(J\u0017\u0010:\u001a\u00020&2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020&2\u0006\u0010<\u001a\u00020-¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020&¢\u0006\u0004\b?\u0010(JE\u0010F\u001a\u00020&2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020A0@2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020A0@2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020A0@¢\u0006\u0004\bF\u0010GJ\u001d\u0010I\u001a\u00020&2\u0006\u0010,\u001a\u00020+2\u0006\u0010H\u001a\u00020-¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020\u00022\u0006\u0010L\u001a\u00020K2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020&2\u0006\u0010O\u001a\u00020\u00022\u0006\u0010P\u001a\u000200H\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020&2\u0006\u0010S\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020&2\u0006\u0010S\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u000200H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u000200H\u0016¢\u0006\u0004\bY\u0010XJ\u0017\u0010Z\u001a\u0002002\u0006\u0010P\u001a\u000200H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u0002002\u0006\u0010P\u001a\u000200H\u0016¢\u0006\u0004\b\\\u0010[J\u0017\u0010]\u001a\u00020#2\u0006\u0010P\u001a\u000200H\u0016¢\u0006\u0004\b]\u0010^J+\u0010b\u001a\u00020&2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0@2\u0006\u0010,\u001a\u00020+2\u0006\u0010a\u001a\u00020-¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020&2\u0006\u0010d\u001a\u00020#H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020#H\u0016¢\u0006\u0004\bi\u0010%J\u000f\u0010j\u001a\u00020#H\u0016¢\u0006\u0004\bj\u0010%J\u000f\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u000200H\u0016¢\u0006\u0004\bn\u0010XJ\u000f\u0010o\u001a\u00020&H\u0016¢\u0006\u0004\bo\u0010(J\u000f\u0010p\u001a\u000200H\u0016¢\u0006\u0004\bp\u0010XJ\u000f\u0010q\u001a\u00020#H\u0016¢\u0006\u0004\bq\u0010%J\u000f\u0010r\u001a\u00020&H\u0016¢\u0006\u0004\br\u0010(J\u000f\u0010s\u001a\u00020#H\u0016¢\u0006\u0004\bs\u0010%J\u000f\u0010t\u001a\u00020#H\u0016¢\u0006\u0004\bt\u0010%J\r\u0010u\u001a\u000200¢\u0006\u0004\bu\u0010XJ\r\u0010v\u001a\u000200¢\u0006\u0004\bv\u0010XR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010w\u001a\u0004\bx\u0010yR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010zR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010{R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010|R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010}R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010~R\u0015\u0010\u007f\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R/\u0010\u0081\u0001\u001a\u0002008\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\b\u0081\u0001\u0010\u0080\u0001\u0012\u0005\b\u0085\u0001\u0010(\u001a\u0005\b\u0082\u0001\u0010X\"\u0006\b\u0083\u0001\u0010\u0084\u0001R.\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u0012\u0005\b\u008c\u0001\u0010(\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001f\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0089\u0001R$\u0010\u0090\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020 0\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0092\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0093\u0001R)\u0010\u0097\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u001e0\u0095\u0001j\t\u0012\u0004\u0012\u00020\u001e`\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R+\u0010\u0099\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008d\u00010\u0095\u0001j\n\u0012\u0005\u0012\u00030\u008d\u0001`\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0098\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0089\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0089\u0001R\u001f\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0089\u0001R\u001c\u0010D\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010\u0089\u0001R\u001f\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0089\u0001R\u001f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010©\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010«\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010ª\u0001R\u0018\u0010¬\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010ª\u0001R\u0018\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010±\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010´\u0001\u001a\u00030³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0080\u0001R\u001b\u0010¹\u0001\u001a\t\u0012\u0005\u0012\u00030·\u00010@8F¢\u0006\b\u001a\u0006\b¸\u0001\u0010\u008b\u0001¨\u0006»\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$YourTripPartyActions;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter$MaxPartyAlertActions;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter$TripsFnfActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "selectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$Factory;", "tripsIneligibleGuestAdapterFactory", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "item", "Lcom/disney/wdpro/virtualqueue/ui/create_party/GuestOrigin;", "getOrigin", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)Lcom/disney/wdpro/virtualqueue/ui/create_party/GuestOrigin;", "", "tripPartySectionHasTpOriginGuests", "()Z", "", "sortAllGuestLists", "()V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "", "setupHeightRestrictions", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)Ljava/lang/String;", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "isStickyHeader", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "updateList", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "loadingString", "showLoading", "(Ljava/lang/String;)V", "dataSetChanged", "", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuest;", "tripPartyEligible", "tripPartyIneligible", "familyFriendsEligible", "familyFriendsIneligible", "setGuests", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "dScribeHeight", "setQueueNameHeader", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getItemCount", "()I", "getNextHeaderOffset", "getItemViewType", "(I)I", "getHeaderType", "isHeader", "(I)Z", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "conflicts", "parkName", "updateGuestConflicts", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "selected", "onSelectAllStateChange", "(Z)V", "guestSelectionUpdated", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)V", "hasReachedMaxParty", "shouldEnableSelectAll", "Lcom/disney/wdpro/virtualqueue/ui/common/QueueAction;", "actionType", "()Lcom/disney/wdpro/virtualqueue/ui/common/QueueAction;", "getYourPartySize", "onLinkTicketClicked", "getMaxPartySize", "isGuestSelected", "onFnfToggleExpanded", "isFnfExpanded", "hasTripPartySection", "getSelectedTripPartyCount", "getSelectedFamilyFriendsCount", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "nextHeaderOffset", "I", "eligibleGuestCount", "getEligibleGuestCount$virtual_queue_lib_release", "setEligibleGuestCount$virtual_queue_lib_release", "(I)V", "getEligibleGuestCount$virtual_queue_lib_release$annotations", "", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "guestItemsInConflict", "", "guestOrigins", "Ljava/util/Map;", "fnfExpanded", "Z", "hasPreExistingTripParty", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "byFirstNameWithPrimaryFirst", "Ljava/util/Comparator;", "ineligibleByFirstNameWithPrimaryFirst", "tripPartySelected", "tripPartyUnselected", "tripPartyIneligibleList", "familyFriendsIneligibleList", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "queueNameViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "selectAllViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "yourTripPartyViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "familyFriendsViewItem", "maxPartyAlertViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "linkTicketViewItem", "Lcom/disney/wdpro/virtualqueue/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "loadingViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "emptyListViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "maxPartySize", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "getSelectedGuests", "selectedGuests", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTripsCreatePartyMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TripsCreatePartyMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,761:1\n1563#2:762\n1634#2,3:763\n1761#2,3:766\n1788#2,4:769\n1878#2,3:773\n1878#2,3:776\n1878#2,3:779\n1878#2,3:782\n1878#2,3:785\n1869#2:788\n1870#2:790\n1869#2,2:791\n1869#2,2:793\n774#2:795\n865#2,2:796\n1869#2,2:798\n774#2:800\n865#2,2:801\n1869#2,2:803\n1788#2,4:805\n1788#2,4:809\n1788#2,4:813\n1788#2,4:817\n1#3:789\n*S KotlinDebug\n*F\n+ 1 TripsCreatePartyMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter\n*L\n117#1:762\n117#1:763,3\n165#1:766,3\n443#1:769,4\n458#1:773,3\n465#1:776,3\n472#1:779,3\n487#1:782,3\n494#1:785,3\n509#1:788\n509#1:790\n532#1:791,2\n536#1:793,2\n541#1:795\n541#1:796,2\n542#1:798,2\n545#1:800\n545#1:801,2\n546#1:803,2\n556#1:805,4\n625#1:809,4\n729#1:813,4\n733#1:817,4\n*E\n"})
public final class TripsCreatePartyMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0>, SelectAllAdapter.SelectAllActions, TripsPartySectionHeaderAdapter.YourTripPartyActions, SelectLinkedGuestAdapter.SelectLinkedGuestActions, SectionHeaderAdapter.SectionHeaderActions, LinkTicketAdapter.LinkTicketActions, MaxPartyAlertAdapter.MaxPartyAlertActions, TripsFnfSectionHeaderAdapter.TripsFnfActions {
    public static final int $stable = 8;

    @Nullable
    private final CreatePartyActions actions;

    @NotNull
    private final Comparator<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> byFirstNameWithPrimaryFirst;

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
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> familyFriendsEligible;

    @NotNull
    private final List<IneligibleGuestAdapter.IneligibleGuestViewItem> familyFriendsIneligibleList;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem familyFriendsViewItem;
    private boolean fnfExpanded;

    @NotNull
    private final List<IneligibleGuestAdapter.IneligibleGuestViewItem> guestItemsInConflict;

    @NotNull
    private final Map<String, GuestOrigin> guestOrigins;
    private boolean hasPreExistingTripParty;

    @NotNull
    private final Comparator<IneligibleGuestAdapter.IneligibleGuestViewItem> ineligibleByFirstNameWithPrimaryFirst;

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
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final QueueNameAdapter.QueueNameViewItem queueNameViewItem;

    @NotNull
    private final SelectAllAdapter.SelectAllViewType selectAllViewItem;

    @NotNull
    private final List<IneligibleGuestAdapter.IneligibleGuestViewItem> tripPartyIneligibleList;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> tripPartySelected;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> tripPartyUnselected;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem yourTripPartyViewItem;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter$Factory;", "", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "selectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "tripsIneligibleGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$Factory;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$Factory;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter;", "context", "Landroid/content/Context;", "actions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final FacilityUtils facilityUtils;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final MAParkAppConfiguration parkAppConfiguration;

        @NotNull
        private final SelectLinkedGuestAdapter.Factory selectLinkedGuestAdapterFactory;

        @NotNull
        private final TripsIneligibleGuestAdapter.Factory tripsIneligibleGuestAdapterFactory;

        @Inject
        public Factory(@NotNull LinkedGuestUtils linkedGuestUtils, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull FacilityUtils facilityUtils, @NotNull SelectLinkedGuestAdapter.Factory factory, @NotNull TripsIneligibleGuestAdapter.Factory factory2) {
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
            Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
            Intrinsics.checkNotNullParameter(factory, "selectLinkedGuestAdapterFactory");
            Intrinsics.checkNotNullParameter(factory2, "tripsIneligibleGuestAdapterFactory");
            this.linkedGuestUtils = linkedGuestUtils;
            this.parkAppConfiguration = mAParkAppConfiguration;
            this.facilityUtils = facilityUtils;
            this.selectLinkedGuestAdapterFactory = factory;
            this.tripsIneligibleGuestAdapterFactory = factory2;
        }

        public static /* synthetic */ TripsCreatePartyMainAdapter create$default(Factory factory, Context context, CreatePartyActions createPartyActions, VirtualQueueThemer virtualQueueThemer, int i, Object obj) {
            if ((i & 2) != 0) {
                createPartyActions = null;
            }
            return factory.create(context, createPartyActions, virtualQueueThemer);
        }

        @NotNull
        public final TripsCreatePartyMainAdapter create(@NotNull Context context, @Nullable CreatePartyActions actions, @NotNull VirtualQueueThemer vqThemer) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new TripsCreatePartyMainAdapter(context, actions, vqThemer, this.linkedGuestUtils, this.parkAppConfiguration, this.facilityUtils, this.selectLinkedGuestAdapterFactory, this.tripsIneligibleGuestAdapterFactory);
        }
    }

    public TripsCreatePartyMainAdapter(@NotNull Context context, @Nullable CreatePartyActions createPartyActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull FacilityUtils facilityUtils, @NotNull SelectLinkedGuestAdapter.Factory factory, @NotNull TripsIneligibleGuestAdapter.Factory factory2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(factory, "selectLinkedGuestAdapterFactory");
        Intrinsics.checkNotNullParameter(factory2, "tripsIneligibleGuestAdapterFactory");
        this.context = context;
        this.actions = createPartyActions;
        this.vqThemer = virtualQueueThemer;
        this.linkedGuestUtils = linkedGuestUtils;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.facilityUtils = facilityUtils;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.vq_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.vq_hr_height);
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
        this.guestItemsInConflict = new ArrayList();
        this.guestOrigins = new LinkedHashMap();
        this.fnfExpanded = true;
        this.byFirstNameWithPrimaryFirst = ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.b
            public final Object invoke(Object obj) {
                return TripsCreatePartyMainAdapter.byFirstNameWithPrimaryFirst$lambda$0((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.c
            public final Object invoke(Object obj) {
                return TripsCreatePartyMainAdapter.byFirstNameWithPrimaryFirst$lambda$1((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj);
            }
        }});
        this.ineligibleByFirstNameWithPrimaryFirst = ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.d
            public final Object invoke(Object obj) {
                return TripsCreatePartyMainAdapter.ineligibleByFirstNameWithPrimaryFirst$lambda$0((IneligibleGuestAdapter.IneligibleGuestViewItem) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.e
            public final Object invoke(Object obj) {
                return TripsCreatePartyMainAdapter.ineligibleByFirstNameWithPrimaryFirst$lambda$1((IneligibleGuestAdapter.IneligibleGuestViewItem) obj);
            }
        }});
        ArrayList arrayListI2 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        this.tripPartySelected = arrayListI2;
        ArrayList arrayListI3 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI3, "newArrayList(...)");
        this.tripPartyUnselected = arrayListI3;
        ArrayList arrayListI4 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI4, "newArrayList(...)");
        this.tripPartyIneligibleList = arrayListI4;
        ArrayList arrayListI5 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI5, "newArrayList(...)");
        this.familyFriendsEligible = arrayListI5;
        ArrayList arrayListI6 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI6, "newArrayList(...)");
        this.familyFriendsIneligibleList = arrayListI6;
        String str = null;
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        QueueNameAdapter.QueueNameViewItem queueNameViewItem = new QueueNameAdapter.QueueNameViewItem(10034);
        this.queueNameViewItem = queueNameViewItem;
        SelectAllAdapter.SelectAllViewType selectAllViewType = new SelectAllAdapter.SelectAllViewType();
        this.selectAllViewItem = selectAllViewType;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.YOUR_PARTY_VIEW_TYPE, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyTripPartyTitle, null, false, 6, null));
        this.yourTripPartyViewItem = sectionHeaderViewItem;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem2 = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.FAMILY_FRIENDS_VIEW_TYPE, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyTripFnfTitle, null, false, 6, null));
        this.familyFriendsViewItem = sectionHeaderViewItem2;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem3 = new SectionHeaderAdapter.SectionHeaderViewItem(VirtualQueueConstants.MAX_PARTY_ALERT_VIEW_TYPE, "");
        this.maxPartyAlertViewItem = sectionHeaderViewItem3;
        LinkTicketAdapter.LinkTicketViewType linkTicketViewType = new LinkTicketAdapter.LinkTicketViewType();
        this.linkTicketViewItem = linkTicketViewType;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(str, 1, str);
        this.loadingViewItem = loadingViewType;
        DetailAdapter.DetailViewItem detailViewItem = new DetailAdapter.DetailViewItem(10031, null, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.CreatePartyEmptyListDetail, null, false, 6, null), null, 10, null);
        this.emptyListViewItem = detailViewItem;
        m1Var.k(loadingViewType.getViewType(), new LoadingAdapter(LoadingAdapter.LoadingStyleUI.COMMON_LOADING, context, virtualQueueThemer, "VqTripsCreatePartyLoader", "TripsCreatePartyFragment"));
        m1Var.k(queueNameViewItem.getViewType(), new QueueNameAdapter(virtualQueueThemer));
        m1Var.k(selectAllViewType.getViewType(), new SelectAllAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem.getViewType(), new TripsPartySectionHeaderAdapter(this, virtualQueueThemer));
        m1Var.k(detailViewItem.getViewType(), new DetailAdapter());
        m1Var.k(linkTicketViewType.getViewType(), new LinkTicketAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem2.getViewType(), new TripsFnfSectionHeaderAdapter(this, virtualQueueThemer));
        m1Var.k(sectionHeaderViewItem3.getViewType(), new MaxPartyAlertAdapter(this, virtualQueueThemer));
        m1Var.k(10001, factory.create(context, this, virtualQueueThemer));
        m1Var.k(10036, factory2.create(context, virtualQueueThemer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable byFirstNameWithPrimaryFirst$lambda$0(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem) {
        Intrinsics.checkNotNullParameter(selectLinkedGuestViewItem, "it");
        return Integer.valueOf(selectLinkedGuestViewItem.getGuest().getIsPrimaryGuest() ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable byFirstNameWithPrimaryFirst$lambda$1(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem) {
        Intrinsics.checkNotNullParameter(selectLinkedGuestViewItem, "it");
        String lowerCase = selectLinkedGuestViewItem.getGuest().getFirstName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static /* synthetic */ void getEligibleGuestCount$virtual_queue_lib_release$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final GuestOrigin getOrigin(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem item) {
        GuestOrigin guestOrigin = this.guestOrigins.get(item.getGuest().getGuestId());
        return guestOrigin == null ? GuestOrigin.TRIP_PARTY : guestOrigin;
    }

    private final g getStickyHeaderItem(int viewType) {
        if (viewType == this.yourTripPartyViewItem.getViewType()) {
            return this.yourTripPartyViewItem;
        }
        if (viewType == this.familyFriendsViewItem.getViewType()) {
            return this.familyFriendsViewItem;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ineligibleByFirstNameWithPrimaryFirst$lambda$0(IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem) {
        Intrinsics.checkNotNullParameter(ineligibleGuestViewItem, "it");
        return Integer.valueOf(ineligibleGuestViewItem.getGuest().getIsPrimaryGuest() ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ineligibleByFirstNameWithPrimaryFirst$lambda$1(IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem) {
        Intrinsics.checkNotNullParameter(ineligibleGuestViewItem, "it");
        String lowerCase = ineligibleGuestViewItem.getGuest().getFirstName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final boolean isStickyHeader(g item) {
        return Intrinsics.areEqual(item, this.yourTripPartyViewItem) || Intrinsics.areEqual(item, this.familyFriendsViewItem);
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

    private final void sortAllGuestLists() {
        CollectionsKt.sortWith(this.tripPartySelected, this.byFirstNameWithPrimaryFirst);
        CollectionsKt.sortWith(this.tripPartyUnselected, this.byFirstNameWithPrimaryFirst);
        CollectionsKt.sortWith(this.familyFriendsEligible, this.byFirstNameWithPrimaryFirst);
        CollectionsKt.sortWith(this.tripPartyIneligibleList, this.ineligibleByFirstNameWithPrimaryFirst);
        CollectionsKt.sortWith(this.familyFriendsIneligibleList, this.ineligibleByFirstNameWithPrimaryFirst);
    }

    private final boolean tripPartySectionHasTpOriginGuests() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()) == GuestOrigin.TRIP_PARTY) {
                    return true;
                }
            }
        }
        return (this.tripPartyUnselected.isEmpty() && this.tripPartyIneligibleList.isEmpty()) ? false : true;
    }

    private final void updateList() {
        int i;
        this.items.clear();
        this.eligibleGuestCount = this.tripPartySelected.size() + this.tripPartyUnselected.size() + this.familyFriendsEligible.size();
        int size = this.tripPartyIneligibleList.size() + this.familyFriendsIneligibleList.size();
        boolean z = true;
        if (this.eligibleGuestCount == 0 && size == 0) {
            this.items.add(this.queueNameViewItem);
            this.items.add(this.emptyListViewItem);
            this.items.add(this.linkTicketViewItem);
            if (!this.parkAppConfiguration.isDLR() || this.items.contains(this.yourTripPartyViewItem) || this.items.contains(this.familyFriendsViewItem)) {
                return;
            }
            this.linkTicketViewItem.setShowDivider(true);
            return;
        }
        this.items.add(this.queueNameViewItem);
        int i2 = 0;
        if (this.eligibleGuestCount > 0) {
            this.items.add(this.selectAllViewItem);
            this.queueNameViewItem.setShowDivider(true);
        } else {
            this.queueNameViewItem.setShowDivider(false);
        }
        if (this.tripPartySelected.size() > 0 || this.tripPartyUnselected.size() > 0 || this.tripPartyIneligibleList.size() > 0) {
            List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()) == GuestOrigin.FAMILY_FRIENDS && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            this.yourTripPartyViewItem.setHeaderString$virtual_queue_lib_release((!tripPartySectionHasTpOriginGuests() || i <= 0) ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyTitle, null, false, 6, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyAndOthersTitle, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.tripPartySelected.size()))), null, false, 12, null));
            this.items.add(this.yourTripPartyViewItem);
            if (this.tripPartyUnselected.size() <= 0 && this.familyFriendsEligible.size() <= 0) {
                z = false;
            }
            if (this.tripPartySelected.size() >= this.maxPartySize && z) {
                this.items.add(this.maxPartyAlertViewItem);
            }
            int i3 = 0;
            for (Object obj : this.tripPartySelected) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj;
                selectLinkedGuestViewItem.setIndex(i4);
                selectLinkedGuestViewItem.setSectionTotal(this.tripPartySelected.size());
                i3 = i4;
            }
            this.items.addAll(this.tripPartySelected);
            int i5 = 0;
            for (Object obj2 : this.tripPartyUnselected) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem2 = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2;
                selectLinkedGuestViewItem2.setIndex(i6);
                selectLinkedGuestViewItem2.setSectionTotal(this.tripPartyUnselected.size());
                i5 = i6;
            }
            this.items.addAll(this.tripPartyUnselected);
            int i7 = 0;
            for (Object obj3 : this.tripPartyIneligibleList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem = (IneligibleGuestAdapter.IneligibleGuestViewItem) obj3;
                ineligibleGuestViewItem.setIndex(i8);
                ineligibleGuestViewItem.setSectionTotal(this.tripPartyIneligibleList.size());
                i7 = i8;
            }
            this.items.addAll(this.tripPartyIneligibleList);
        }
        if (this.familyFriendsEligible.size() > 0 || this.familyFriendsIneligibleList.size() > 0) {
            this.items.add(this.familyFriendsViewItem);
            if (this.fnfExpanded) {
                int i9 = 0;
                for (Object obj4 : this.familyFriendsEligible) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem3 = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj4;
                    selectLinkedGuestViewItem3.setIndex(i10);
                    selectLinkedGuestViewItem3.setSectionTotal(this.familyFriendsEligible.size());
                    i9 = i10;
                }
                this.items.addAll(this.familyFriendsEligible);
                for (Object obj5 : this.familyFriendsIneligibleList) {
                    int i11 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem2 = (IneligibleGuestAdapter.IneligibleGuestViewItem) obj5;
                    ineligibleGuestViewItem2.setIndex(i11);
                    ineligibleGuestViewItem2.setSectionTotal(this.familyFriendsIneligibleList.size());
                    i2 = i11;
                }
                this.items.addAll(this.familyFriendsIneligibleList);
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

    public final void dataSetChanged() {
        notifyDataSetChanged();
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

    public final int getSelectedFamilyFriendsCount() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()) == GuestOrigin.FAMILY_FRIENDS && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @NotNull
    public final List<LinkedGuest> getSelectedGuests() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).getGuest());
        }
        return arrayList;
    }

    public final int getSelectedTripPartyCount() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()) == GuestOrigin.TRIP_PARTY && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.TripsPartySectionHeaderAdapter.YourTripPartyActions
    public int getYourPartySize() {
        return this.tripPartySelected.size();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter.SelectLinkedGuestActions
    public void guestSelectionUpdated(@NotNull SelectLinkedGuestAdapter.SelectLinkedGuestViewItem item) {
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean selected = item.getSelected();
        GuestOrigin origin = getOrigin(item);
        if (selected) {
            if (origin == GuestOrigin.FAMILY_FRIENDS) {
                this.familyFriendsEligible.remove(item);
            } else {
                this.tripPartyUnselected.remove(item);
            }
            this.tripPartySelected.add(item);
        } else {
            this.tripPartySelected.remove(item);
            if (origin == GuestOrigin.FAMILY_FRIENDS) {
                this.familyFriendsEligible.add(item);
            } else {
                this.tripPartyUnselected.add(item);
            }
        }
        boolean z = this.tripPartyUnselected.isEmpty() && this.familyFriendsEligible.isEmpty();
        if (this.selectAllViewItem.getSelected() != z) {
            this.selectAllViewItem.setSelected(z);
        }
        int iIndexOf = this.items.indexOf(item);
        int i2 = iIndexOf + 1;
        if (this.items.size() <= i2) {
            i2 = iIndexOf - 1;
        }
        if (selected && this.familyFriendsEligible.isEmpty() && origin == GuestOrigin.FAMILY_FRIENDS) {
            i2--;
        }
        sortAllGuestLists();
        updateList();
        dataSetChanged();
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()) == GuestOrigin.FAMILY_FRIENDS && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String string$default = (!tripPartySectionHasTpOriginGuests() || i <= 0) ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyTitleAccessibility, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.tripPartySelected.size()))), null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyAndOthersTitleAccessibility, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.tripPartySelected.size()))), null, false, 12, null);
        String string$default2 = selected ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestAddedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("group", string$default)}), null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestRemovedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("group", string$default)}), null, false, 12, null);
        boolean z2 = this.items.indexOf(this.maxPartyAlertViewItem) == -1;
        boolean z3 = this.items.indexOf(this.familyFriendsViewItem) == -1;
        int iIndexOf2 = this.items.indexOf(this.familyFriendsViewItem);
        if (!z2) {
            AccessibleRecyclerViewItem.makeAccessibilityFocusRequest$default(this.items.get(this.items.indexOf(this.maxPartyAlertViewItem)), null, 1, null);
        } else if (z3) {
            int iIndexOf3 = this.items.indexOf(this.yourTripPartyViewItem);
            if (iIndexOf3 >= 0) {
                this.items.get(iIndexOf3).makeAccessibilityFocusRequest(string$default2);
            }
        } else if (iIndexOf2 != -1) {
            this.items.get(iIndexOf2).makeAccessibilityFocusRequest(string$default2);
        } else if (i2 >= 0 && i2 < this.items.size()) {
            this.items.get(i2).makeAccessibilityFocusRequest(string$default2);
        }
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.toggledGuestSelection(selected);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SelectAllAdapter.SelectAllActions, com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter.SelectLinkedGuestActions
    public boolean hasReachedMaxParty() {
        return this.tripPartySelected.size() >= this.maxPartySize;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.TripsFnfSectionHeaderAdapter.TripsFnfActions
    /* JADX INFO: renamed from: hasTripPartySection, reason: from getter */
    public boolean getHasPreExistingTripParty() {
        return this.hasPreExistingTripParty;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.TripsFnfSectionHeaderAdapter.TripsFnfActions
    /* JADX INFO: renamed from: isFnfExpanded, reason: from getter */
    public boolean getFnfExpanded() {
        return this.fnfExpanded;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter.SectionHeaderActions
    public boolean isGuestSelected() {
        return this.tripPartySelected.size() > 0;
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

    @Override // com.disney.wdpro.virtualqueue.ui.create_party.TripsFnfSectionHeaderAdapter.TripsFnfActions
    public void onFnfToggleExpanded() {
        boolean z = !this.fnfExpanded;
        this.fnfExpanded = z;
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.onTripsFnfDrawerToggled(z);
        }
        updateList();
        dataSetChanged();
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
        int i = 0;
        if (selected) {
            Iterator<T> it = this.tripPartyUnselected.iterator();
            while (it.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).setSelected(true);
            }
            this.tripPartySelected.addAll(this.tripPartyUnselected);
            this.tripPartyUnselected.clear();
            Iterator<T> it2 = this.familyFriendsEligible.iterator();
            while (it2.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it2.next()).setSelected(true);
            }
            this.tripPartySelected.addAll(this.familyFriendsEligible);
            this.familyFriendsEligible.clear();
        } else {
            List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.tripPartySelected;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj) == GuestOrigin.TRIP_PARTY) {
                    arrayList.add(obj);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it3.next()).setSelected(false);
            }
            this.tripPartyUnselected.addAll(arrayList);
            List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list2 = this.tripPartySelected;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2) == GuestOrigin.FAMILY_FRIENDS) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it4.next()).setSelected(false);
            }
            this.familyFriendsEligible.addAll(arrayList2);
            this.tripPartySelected.clear();
        }
        sortAllGuestLists();
        updateList();
        dataSetChanged();
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list3 = this.tripPartySelected;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                if (getOrigin((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it5.next()) == GuestOrigin.FAMILY_FRIENDS && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("group", (!tripPartySectionHasTpOriginGuests() || i <= 0) ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyTitleAccessibility, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.tripPartySelected.size()))), null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyAndOthersTitleAccessibility, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.tripPartySelected.size()))), null, false, 12, null)));
        this.selectAllViewItem.makeAccessibilityFocusRequest(selected ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonAllGuestsAddedAccessibility, mapMapOf, null, false, 12, null) : VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonAllGuestsRemovedAccessibility, mapMapOf, null, false, 12, null));
        CreatePartyActions createPartyActions = this.actions;
        if (createPartyActions != null) {
            createPartyActions.toggledSelectAll(selected);
        }
    }

    public final void setEligibleGuestCount$virtual_queue_lib_release(int i) {
        this.eligibleGuestCount = i;
    }

    public final void setGuests(@NotNull List<TripGuest> tripPartyEligible, @NotNull List<TripGuest> tripPartyIneligible, @NotNull List<TripGuest> familyFriendsEligible, @NotNull List<TripGuest> familyFriendsIneligible) {
        Intrinsics.checkNotNullParameter(tripPartyEligible, "tripPartyEligible");
        Intrinsics.checkNotNullParameter(tripPartyIneligible, "tripPartyIneligible");
        Intrinsics.checkNotNullParameter(familyFriendsEligible, "familyFriendsEligible");
        Intrinsics.checkNotNullParameter(familyFriendsIneligible, "familyFriendsIneligible");
        this.tripPartySelected.clear();
        this.tripPartyUnselected.clear();
        this.tripPartyIneligibleList.clear();
        this.familyFriendsEligible.clear();
        this.familyFriendsIneligibleList.clear();
        this.guestOrigins.clear();
        boolean z = (tripPartyEligible.isEmpty() && tripPartyIneligible.isEmpty()) || (familyFriendsEligible.isEmpty() && familyFriendsIneligible.isEmpty());
        for (TripGuest tripGuest : tripPartyEligible) {
            LinkedGuest linkedGuest = CommonExtensionsKt.toLinkedGuest(tripGuest);
            SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem = new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(linkedGuest, 0, 0);
            if (tripGuest.getIsSelected()) {
                this.guestOrigins.put(linkedGuest.getGuestId(), GuestOrigin.TRIP_PARTY);
                this.tripPartySelected.add(selectLinkedGuestViewItem);
            } else if (z) {
                this.guestOrigins.put(linkedGuest.getGuestId(), GuestOrigin.FAMILY_FRIENDS);
                selectLinkedGuestViewItem.setSelected(false);
                this.familyFriendsEligible.add(selectLinkedGuestViewItem);
            } else {
                this.guestOrigins.put(linkedGuest.getGuestId(), GuestOrigin.TRIP_PARTY);
                selectLinkedGuestViewItem.setSelected(false);
                this.tripPartyUnselected.add(selectLinkedGuestViewItem);
            }
        }
        Iterator<TripGuest> it = tripPartyIneligible.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TripGuest next = it.next();
            LinkedGuest linkedGuest2 = CommonExtensionsKt.toLinkedGuest(next);
            IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem = new IneligibleGuestAdapter.IneligibleGuestViewItem(linkedGuest2, 0, 0, 6, null);
            TripGuestIneligibleReason ineligibleReason = next.getIneligibleReason();
            ineligibleGuestViewItem.setDetailString(ineligibleReason != null ? ineligibleReason.getIneligibleReason() : null);
            if (z) {
                this.familyFriendsIneligibleList.add(ineligibleGuestViewItem);
                this.guestOrigins.put(linkedGuest2.getGuestId(), GuestOrigin.FAMILY_FRIENDS);
            } else {
                this.tripPartyIneligibleList.add(ineligibleGuestViewItem);
                this.guestOrigins.put(linkedGuest2.getGuestId(), GuestOrigin.TRIP_PARTY);
            }
        }
        for (TripGuest tripGuest2 : familyFriendsEligible) {
            LinkedGuest linkedGuest3 = CommonExtensionsKt.toLinkedGuest(tripGuest2);
            SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem2 = new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(linkedGuest3, 0, 0);
            this.guestOrigins.put(linkedGuest3.getGuestId(), GuestOrigin.FAMILY_FRIENDS);
            if (tripGuest2.getIsSelected()) {
                this.tripPartySelected.add(selectLinkedGuestViewItem2);
            } else {
                selectLinkedGuestViewItem2.setSelected(false);
                this.familyFriendsEligible.add(selectLinkedGuestViewItem2);
            }
        }
        for (TripGuest tripGuest3 : familyFriendsIneligible) {
            LinkedGuest linkedGuest4 = CommonExtensionsKt.toLinkedGuest(tripGuest3);
            IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem2 = new IneligibleGuestAdapter.IneligibleGuestViewItem(linkedGuest4, 0, 0, 6, null);
            TripGuestIneligibleReason ineligibleReason2 = tripGuest3.getIneligibleReason();
            ineligibleGuestViewItem2.setDetailString(ineligibleReason2 != null ? ineligibleReason2.getIneligibleReason() : null);
            this.familyFriendsIneligibleList.add(ineligibleGuestViewItem2);
            this.guestOrigins.put(linkedGuest4.getGuestId(), GuestOrigin.FAMILY_FRIENDS);
        }
        this.selectAllViewItem.setSelected(this.tripPartyUnselected.isEmpty() && this.familyFriendsEligible.isEmpty());
        sortAllGuestLists();
        this.fnfExpanded = z || !(!this.tripPartySelected.isEmpty() || !this.tripPartyUnselected.isEmpty() || !this.tripPartyIneligibleList.isEmpty());
        this.hasPreExistingTripParty = !z;
        updateList();
        dataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x002d  */
    public final void setQueueNameHeader(@NotNull Queue queue, @NotNull String dScribeHeight) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(dScribeHeight, "dScribeHeight");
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
        this.maxPartySize = queue.getMaxPartySize();
        this.queueNameViewItem.setHideVirtualQueueHeader(true);
        this.queueNameViewItem.setVqParkName("");
        this.queueNameViewItem.setVqSubParkName("");
        this.queueNameViewItem.setVqParkLocatedAt("");
        this.queueNameViewItem.setValidOnDate("");
        this.queueNameViewItem.setHowToEnterDescription("");
        this.queueNameViewItem.setHowToEnterHeader("");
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

    public final void updateGuestConflicts(@NotNull List<Conflict> conflicts, @NotNull Queue queue, @NotNull String parkName) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.guestItemsInConflict.clear();
        for (Conflict conflict : conflicts) {
            for (String str : conflict.getGuestIds()) {
                Iterator<T> it = this.tripPartyIneligibleList.iterator();
                do {
                    obj = null;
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
                for (Object obj2 : this.familyFriendsIneligibleList) {
                    if (Intrinsics.areEqual(((IneligibleGuestAdapter.IneligibleGuestViewItem) obj2).getGuest().getGuestId(), str)) {
                        obj = obj2;
                        break;
                    }
                }
                IneligibleGuestAdapter.IneligibleGuestViewItem ineligibleGuestViewItem2 = (IneligibleGuestAdapter.IneligibleGuestViewItem) obj;
                if (ineligibleGuestViewItem2 != null) {
                    ineligibleGuestViewItem2.setDetailString(this.vqThemer.getDetailForConflict(conflict.getConflictType(), queue, parkName, true));
                    this.guestItemsInConflict.add(ineligibleGuestViewItem2);
                }
            }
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

    public /* synthetic */ TripsCreatePartyMainAdapter(Context context, CreatePartyActions createPartyActions, VirtualQueueThemer virtualQueueThemer, LinkedGuestUtils linkedGuestUtils, MAParkAppConfiguration mAParkAppConfiguration, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, TripsIneligibleGuestAdapter.Factory factory2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : createPartyActions, virtualQueueThemer, linkedGuestUtils, mAParkAppConfiguration, facilityUtils, factory, factory2);
    }
}
