package com.disney.wdpro.recommender.ui.create_party;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.CreatePartyActions;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.ui.common.ChatWithCastFooterAdapter;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.create_party.CreatePartyMainAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u0094\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004\u0095\u0001\u0094\u0001B)\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010 J\u001d\u0010)\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001eH\u0007¢\u0006\u0004\b/\u0010 J\u0015\u00100\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b2\u00101J\u0015\u00103\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b3\u00101J\u001d\u00106\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0013¢\u0006\u0004\b6\u00107J=\u0010>\u001a\u00020\u001e2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001082\u000e\u0010;\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001082\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u000108¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020\u0013H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0013H\u0016¢\u0006\u0004\bM\u0010LJ\u0017\u0010N\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010\u001dJ\u0017\u0010O\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\bO\u0010\u001dJ\u0017\u0010P\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\bP\u0010\u001bJ\u0017\u0010R\u001a\u00020\u001e2\u0006\u0010Q\u001a\u00020\u0019H\u0016¢\u0006\u0004\bR\u0010#J\u000f\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010LJ\u000f\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u0010LJ\u000f\u0010U\u001a\u00020\u001eH\u0016¢\u0006\u0004\bU\u0010 J\u0017\u0010W\u001a\u00020\u001e2\u0006\u0010V\u001a\u00020'H\u0016¢\u0006\u0004\bW\u0010XR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010YR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR&\u0010s\u001a\b\u0012\u0004\u0012\u00020r0&8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010t\u0012\u0004\bw\u0010 \u001a\u0004\bu\u0010vR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010tR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010tR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020|0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0080\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0085\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0081\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0081\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0081\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u000209088F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010vR\u0019\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u000209088F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010v¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllActions;", "Lcom/disney/wdpro/recommender/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "entryPoint", "Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;", "actions", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$CastChatActions;", "chatWithCastActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$CastChatActions;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "position", "", "isStickyHeader", "(I)Z", "getStickyHeaderType", "(I)I", "", "updateList", "()V", "select", "updateItemsOnSelectAllChange", "(Z)V", "disableAllCards", "enableAllCards", "", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "listToRemoveFrom", "calculateLastGroupItemPosition", "(Ljava/util/List;)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "dataSetChanged", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "partyLinkedGuests", "otherLinkedGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "ineligibleLinkedGuests", "setGuests", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getItemCount", "()I", "getNextHeaderOffset", "getItemViewType", "getHeaderType", "isHeader", "selected", "onSelectAllStateChange", "getYourPartySize", "getPartySizeLimit", "onLinkTicketClicked", ScanAndGoApiPathConstants.PATH_ITEM, "guestSelectionUpdated", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "nextHeaderOffset", "I", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "guestsInParty", "otherGuests", "ineligibleGuests", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "createPartyHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewType;", "selectAllViewItem", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewType;", "yourPartyViewItem", "anyoneElseViewItem", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "linkTicketViewItem", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$ChatWithCastViewType;", "chatWithCastViewItem", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$ChatWithCastViewType;", "notEligibleViewItem", "recyclerParent", "Landroidx/recyclerview/widget/RecyclerView;", "getSelectedGuests", "selectedGuests", "getUnselectedGuests", "unselectedGuests", "Companion", "CreatePartyViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreatePartyMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePartyMainAdapter.kt\ncom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,634:1\n1563#2:635\n1634#2,3:636\n1563#2:639\n1634#2,3:640\n360#2,7:643\n360#2,7:650\n360#2,7:657\n1869#2,2:664\n1878#2,3:666\n1869#2,2:669\n1878#2,3:671\n1869#2,2:674\n1878#2,3:676\n1869#2,2:679\n1878#2,3:681\n1869#2,2:684\n1869#2,2:686\n1878#2,3:688\n1#3:691\n*S KotlinDebug\n*F\n+ 1 CreatePartyMainAdapter.kt\ncom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter\n*L\n93#1:635\n93#1:636,3\n96#1:639\n96#1:640,3\n261#1:643,7\n262#1:650,7\n263#1:657,7\n307#1:664,2\n310#1:666,3\n320#1:669,2\n323#1:671,3\n341#1:674,2\n346#1:676,3\n420#1:679,2\n425#1:681,3\n457#1:684,2\n465#1:686,2\n503#1:688,3\n*E\n"})
public final class CreatePartyMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0>, SelectAllAdapter.SelectAllActions, YourPartySectionHeaderAdapter.YourPartyActions, SelectLinkedGuestAdapter.SelectLinkedGuestActions, LinkTicketAdapter.LinkTicketActions {
    public static final long enableDebounced = 1000;

    @NotNull
    private final CreatePartyActions actions;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem anyoneElseViewItem;

    @NotNull
    private final ChatWithCastFooterAdapter.ChatWithCastViewType chatWithCastViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem createPartyHeaderViewItem;

    @NotNull
    private final m1<Object> delegateAdapters;

    @Inject
    public DestinationCode destinationCode;

    @Nullable
    private final RecommenderEntryPoint entryPoint;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> guestsInParty;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> ineligibleGuests;

    @NotNull
    private final List<AccessibleRecyclerViewItem> items;

    @NotNull
    private final LinkTicketAdapter.LinkTicketViewType linkTicketViewItem;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;
    private final int nextHeaderOffset;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem notEligibleViewItem;

    @NotNull
    private final List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> otherGuests;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Nullable
    private RecyclerView recyclerParent;

    @NotNull
    private final SelectAllAdapter.SelectAllViewType selectAllViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem yourPartyViewItem;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static class CreatePartyViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePartyViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }
    }

    public CreatePartyMainAdapter(@NotNull Context context, @Nullable RecommenderEntryPoint recommenderEntryPoint, @NotNull CreatePartyActions createPartyActions, @NotNull ChatWithCastFooterAdapter.CastChatActions castChatActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(createPartyActions, "actions");
        Intrinsics.checkNotNullParameter(castChatActions, "chatWithCastActions");
        this.entryPoint = recommenderEntryPoint;
        this.actions = createPartyActions;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.recommender_hr_height);
        this.items = new ArrayList();
        this.guestsInParty = new ArrayList();
        this.otherGuests = new ArrayList();
        this.ineligibleGuests = new ArrayList();
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10030, MerlinStringType.CreatePartyHeader, null, MerlinStringType.CreatePartyDescription, null, null, 52, null);
        this.createPartyHeaderViewItem = sectionHeaderViewItem;
        SelectAllAdapter.SelectAllViewType selectAllViewType = new SelectAllAdapter.SelectAllViewType();
        this.selectAllViewItem = selectAllViewType;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem2 = new SectionHeaderAdapter.SectionHeaderViewItem(10031, MerlinStringType.CreatePartyYourPartySizeHeader, null, null, null, null, 60, null);
        this.yourPartyViewItem = sectionHeaderViewItem2;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem3 = new SectionHeaderAdapter.SectionHeaderViewItem(10033, MerlinStringType.CreatePartyAnyoneElseHeader, null, null, null, null, 60, null);
        this.anyoneElseViewItem = sectionHeaderViewItem3;
        LinkTicketAdapter.LinkTicketViewType linkTicketViewType = new LinkTicketAdapter.LinkTicketViewType();
        this.linkTicketViewItem = linkTicketViewType;
        ChatWithCastFooterAdapter.ChatWithCastViewType chatWithCastViewType = new ChatWithCastFooterAdapter.ChatWithCastViewType(0, 1, null);
        this.chatWithCastViewItem = chatWithCastViewType;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem4 = new SectionHeaderAdapter.SectionHeaderViewItem(10037, MerlinStringType.CreatePartyNotEligibleHeader, null, MerlinStringType.CreatePartyNotEligibleDescription, null, null, 52, null);
        this.notEligibleViewItem = sectionHeaderViewItem4;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        m1Var.k(sectionHeaderViewItem.getViewType(), new SectionHeaderAdapter(getRecommenderThemer()));
        m1Var.k(selectAllViewType.getViewType(), new SelectAllAdapter(this, getRecommenderThemer()));
        m1Var.k(sectionHeaderViewItem2.getViewType(), new YourPartySectionHeaderAdapter(this, getRecommenderThemer()));
        m1Var.k(sectionHeaderViewItem3.getViewType(), new SectionHeaderAdapter(getRecommenderThemer()));
        m1Var.k(SelectLinkedGuestAdapter.VIEW_TYPE, new SelectLinkedGuestAdapter(context, this, getRecommenderThemer()));
        m1Var.k(linkTicketViewType.getViewType(), new LinkTicketAdapter(this, getRecommenderThemer()));
        m1Var.k(chatWithCastViewType.getViewType(), new ChatWithCastFooterAdapter(context, castChatActions));
        m1Var.k(sectionHeaderViewItem4.getViewType(), new SectionHeaderAdapter(getRecommenderThemer()));
    }

    private final int calculateLastGroupItemPosition(List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> listToRemoveFrom) {
        int iIndexOf;
        int lastIndex = CollectionsKt.getLastIndex(this.items) - 1;
        if (listToRemoveFrom.size() != 1) {
            if (listToRemoveFrom.size() > 1 && (iIndexOf = this.items.indexOf(CollectionsKt.first(listToRemoveFrom))) <= lastIndex) {
                while (true) {
                    if (!(this.items.get(iIndexOf) instanceof SectionHeaderAdapter.SectionHeaderViewItem)) {
                        if (iIndexOf == lastIndex) {
                            break;
                        }
                        iIndexOf++;
                    } else {
                        lastIndex = iIndexOf - 1;
                        break;
                    }
                }
            }
        } else {
            lastIndex = this.items.indexOf(CollectionsKt.first(listToRemoveFrom));
        }
        Integer numValueOf = Integer.valueOf(lastIndex);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final void disableAllCards() {
        for (AccessibleRecyclerViewItem accessibleRecyclerViewItem : this.items) {
            if (accessibleRecyclerViewItem instanceof SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) accessibleRecyclerViewItem).setDisabled(true);
            }
        }
    }

    private final void enableAllCards() {
        for (AccessibleRecyclerViewItem accessibleRecyclerViewItem : this.items) {
            if (accessibleRecyclerViewItem instanceof SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) accessibleRecyclerViewItem).setDisabled(false);
            }
        }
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
        if (viewType == this.notEligibleViewItem.getViewType()) {
            return this.notEligibleViewItem;
        }
        return null;
    }

    private final int getStickyHeaderType(int position) {
        if (position <= 1) {
            return -1;
        }
        Iterator<AccessibleRecyclerViewItem> it = this.items.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getViewType() == this.yourPartyViewItem.getViewType()) {
                break;
            }
            i2++;
        }
        Iterator<AccessibleRecyclerViewItem> it2 = this.items.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            if (it2.next().getViewType() == this.anyoneElseViewItem.getViewType()) {
                break;
            }
            i3++;
        }
        Iterator<AccessibleRecyclerViewItem> it3 = this.items.iterator();
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            }
            if (it3.next().getViewType() == this.notEligibleViewItem.getViewType()) {
                break;
            }
            i++;
        }
        if (i != -1 && position >= i) {
            return this.notEligibleViewItem.getViewType();
        }
        if (i3 != -1 && position >= i3) {
            return this.anyoneElseViewItem.getViewType();
        }
        if (i2 != -1) {
            return this.yourPartyViewItem.getViewType();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void guestSelectionUpdated$lambda$3$0(RecyclerView recyclerView, Ref.IntRef intRef, String str, CreatePartyMainAdapter createPartyMainAdapter) {
        recyclerView.smoothScrollToPosition(intRef.element);
        recyclerView.announceForAccessibility(str);
        createPartyMainAdapter.enableAllCards();
    }

    private final boolean isStickyHeader(int position) {
        return position > 1;
    }

    private final void updateItemsOnSelectAllChange(boolean select) {
        int iIndexOf = this.items.indexOf(this.selectAllViewItem);
        int iIndexOf2 = this.items.indexOf(this.yourPartyViewItem);
        int iIndexOf3 = this.items.indexOf(this.anyoneElseViewItem);
        int i = 0;
        int size = iIndexOf2 >= 0 ? this.guestsInParty.size() + 1 : 0;
        if (iIndexOf3 >= 0) {
            size += this.otherGuests.size() + 1;
        }
        int i2 = iIndexOf + 1;
        List<AccessibleRecyclerViewItem> listSubList = this.items.subList(i2, i2 + size);
        listSubList.clear();
        notifyItemRangeRemoved(i2, size);
        List listPlus = CollectionsKt.plus(this.guestsInParty, this.otherGuests);
        this.guestsInParty.clear();
        this.otherGuests.clear();
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = select ? this.guestsInParty : this.otherGuests;
        list.addAll(listPlus);
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).setSelected(select);
        }
        ArrayList arrayListJ = n1.j(e0.p(list2).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator()));
        Intrinsics.checkNotNull(arrayListJ);
        for (Object obj : arrayListJ) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj;
            selectLinkedGuestViewItem.setItemIndex(i);
            selectLinkedGuestViewItem.setItemCount(arrayListJ.size());
            i = i3;
        }
        if (select) {
            listSubList.add(this.yourPartyViewItem);
        } else {
            listSubList.add(this.anyoneElseViewItem);
        }
        listSubList.addAll(arrayListJ);
        notifyItemRangeInserted(i2, listSubList.size());
    }

    private final void updateList() {
        boolean z;
        this.items.clear();
        boolean z2 = true;
        int i = 0;
        if (this.guestsInParty.size() == 0 && this.otherGuests.size() == 0 && getDestinationCode() == DestinationCode.DLR) {
            this.createPartyHeaderViewItem.setHeaderStringType$recommender_lib_release(MerlinStringType.CreatePartyNoTicketsHeader);
            this.createPartyHeaderViewItem.setSubHeaderStringType$recommender_lib_release(MerlinStringType.CreatePartyNoTicketsDescription);
            z = false;
        } else {
            this.createPartyHeaderViewItem.setHeaderStringType$recommender_lib_release(MerlinStringType.CreatePartyHeader);
            this.createPartyHeaderViewItem.setSubHeaderStringType$recommender_lib_release(MerlinStringType.CreatePartyDescription);
            z = true;
        }
        this.items.add(this.createPartyHeaderViewItem);
        if (z) {
            this.items.add(this.selectAllViewItem);
        }
        if (this.guestsInParty.size() > 0) {
            this.items.add(this.yourPartyViewItem);
            Iterator<T> it = this.guestsInParty.iterator();
            while (it.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).setSelected(true);
            }
            ArrayList arrayListJ = n1.j(e0.p(this.guestsInParty).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator()));
            Intrinsics.checkNotNull(arrayListJ);
            int i2 = 0;
            for (Object obj : arrayListJ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj;
                selectLinkedGuestViewItem.setItemIndex(i2);
                selectLinkedGuestViewItem.setItemCount(arrayListJ.size());
                i2 = i3;
            }
            this.items.addAll(arrayListJ);
        }
        if (this.otherGuests.size() > 0) {
            this.items.add(this.anyoneElseViewItem);
            Iterator<T> it2 = this.otherGuests.iterator();
            while (it2.hasNext()) {
                ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it2.next()).setSelected(false);
            }
            ArrayList arrayListJ2 = n1.j(e0.p(this.otherGuests).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator()));
            Intrinsics.checkNotNull(arrayListJ2);
            int i4 = 0;
            for (Object obj2 : arrayListJ2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem2 = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2;
                selectLinkedGuestViewItem2.setItemIndex(i4);
                selectLinkedGuestViewItem2.setItemCount(arrayListJ2.size());
                i4 = i5;
            }
            this.items.addAll(arrayListJ2);
        }
        if (getDestinationCode() == DestinationCode.DLR) {
            LinkTicketAdapter.LinkTicketViewType linkTicketViewType = this.linkTicketViewItem;
            if (this.guestsInParty.size() <= 0 && this.otherGuests.size() <= 0) {
                z2 = false;
            }
            linkTicketViewType.setShowSeparator(z2);
            this.items.add(this.linkTicketViewItem);
        }
        RecommenderEntryPoint recommenderEntryPoint = this.entryPoint;
        if (recommenderEntryPoint != RecommenderEntryPoint.Preferences && recommenderEntryPoint != RecommenderEntryPoint.GeniePlusStandalone) {
            if (!this.ineligibleGuests.isEmpty()) {
                this.items.add(this.notEligibleViewItem);
                Iterator<T> it3 = this.ineligibleGuests.iterator();
                while (it3.hasNext()) {
                    ((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it3.next()).setSelected(false);
                }
                ArrayList arrayListJ3 = n1.j(e0.p(this.ineligibleGuests).x(SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.INSTANCE.getSortComparator()));
                Intrinsics.checkNotNull(arrayListJ3);
                for (Object obj3 : arrayListJ3) {
                    int i6 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SelectLinkedGuestAdapter.SelectLinkedGuestViewItem selectLinkedGuestViewItem3 = (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj3;
                    selectLinkedGuestViewItem3.setItemIndex(i);
                    selectLinkedGuestViewItem3.setItemCount(arrayListJ3.size());
                    i = i6;
                }
                this.items.addAll(arrayListJ3);
            }
            this.items.add(this.chatWithCastViewItem);
        }
        this.actions.updatedPartySize(getYourPartySize());
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    public int getHeaderType(int position) {
        if (isStickyHeader(position)) {
            return getStickyHeaderType(position);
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

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    @Override // com.disney.wdpro.recommender.ui.create_party.YourPartySectionHeaderAdapter.YourPartyActions
    public int getPartySizeLimit() {
        return this.actions.getPartySizeLimit();
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final List<ILinkedGuest> getSelectedGuests() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.guestsInParty;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).getGuest());
        }
        return arrayList;
    }

    @NotNull
    public final List<ILinkedGuest> getUnselectedGuests() {
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = this.otherGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) it.next()).getGuest());
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.recommender.ui.create_party.YourPartySectionHeaderAdapter.YourPartyActions
    public int getYourPartySize() {
        return this.guestsInParty.size();
    }

    @Override // com.disney.wdpro.recommender.ui.create_party.SelectLinkedGuestAdapter.SelectLinkedGuestActions
    public void guestSelectionUpdated(@NotNull SelectLinkedGuestAdapter.SelectLinkedGuestViewItem item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        disableAllCards();
        boolean selected = item.getSelected();
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list = selected ? this.otherGuests : this.guestsInParty;
        List<SelectLinkedGuestAdapter.SelectLinkedGuestViewItem> list2 = selected ? this.guestsInParty : this.otherGuests;
        list.remove(item);
        list2.add(item);
        if (!selected) {
            c.e();
        }
        int i = 0;
        boolean z = this.otherGuests.size() == 0;
        if (this.selectAllViewItem.getSelected() != z) {
            this.selectAllViewItem.setSelected(z);
            for (Object obj : this.items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((AccessibleRecyclerViewItem) obj) instanceof SelectAllAdapter.SelectAllViewType) {
                    itemChanged(i);
                }
                i = i2;
            }
        }
        int iIndexOf = this.items.indexOf(item);
        int i3 = iIndexOf + 1;
        if (this.items.size() <= i3) {
            i3 = iIndexOf - 1;
        }
        if (list.size() == 0) {
            itemRemoved(this.items.indexOf(selected ? this.anyoneElseViewItem : this.yourPartyViewItem));
            iIndexOf--;
            i3--;
        }
        AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(i3);
        updateList();
        if (list2.size() == 1) {
            int iIndexOf2 = this.items.indexOf(selected ? this.yourPartyViewItem : this.anyoneElseViewItem);
            itemMoved(iIndexOf, iIndexOf2);
            itemInserted(iIndexOf2);
        } else {
            itemMoved(iIndexOf, this.items.indexOf(item));
        }
        int iIndexOf3 = this.items.indexOf(this.yourPartyViewItem);
        if (iIndexOf3 != -1) {
            itemChanged(iIndexOf3);
        }
        itemChanged(this.items.indexOf(item));
        itemChanged(this.items.indexOf(accessibleRecyclerViewItem));
        this.actions.toggledGuestSelection(selected);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = calculateLastGroupItemPosition(list);
        String strAccessibilityName = getLinkedGuestUtils().accessibilityName(item.getGuest());
        final String string = selected ? getRecommenderThemer().getString(MerlinStringType.CreatePartyAccessibilityAddGuest, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, strAccessibilityName))) : getRecommenderThemer().getString(MerlinStringType.CreatePartyAccessibilityRemoveGuest, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, strAccessibilityName)));
        final RecyclerView recyclerView = this.recyclerParent;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: q50.a
                @Override // java.lang.Runnable
                public final void run() {
                    CreatePartyMainAdapter.guestSelectionUpdated$lambda$3$0(recyclerView, intRef, string, this);
                }
            }, 1000L);
        }
    }

    public boolean isHeader(int position) {
        return isStickyHeader(position);
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerParent = recyclerView;
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.create_party.LinkTicketAdapter.LinkTicketActions
    public void onLinkTicketClicked() {
        this.actions.showLinkTicket();
    }

    @Override // com.disney.wdpro.recommender.ui.create_party.SelectAllAdapter.SelectAllActions
    public void onSelectAllStateChange(boolean selected) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        updateItemsOnSelectAllChange(selected);
        String string = getRecommenderThemer().getString(MerlinStringType.CreatePartyYourPartyHeaderNoCountAccessibility);
        String string2 = selected ? getRecommenderThemer().getString(MerlinStringType.CreatePartyAccessibilityAllGuestsAdded, MapsKt.mapOf(TuplesKt.to("specifics", string))) : getRecommenderThemer().getString(MerlinStringType.CreatePartyAccessibilityAllGuestsRemoved, MapsKt.mapOf(TuplesKt.to("specifics", string)));
        this.selectAllViewItem.makeAccessibilityFocusRequest(string2);
        RecyclerView recyclerView = this.recyclerParent;
        if (recyclerView != null && (g0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(this.items.indexOf(this.selectAllViewItem))) != null) {
            SelectAllAdapter.SelectAllViewHolder selectAllViewHolder = g0VarFindViewHolderForAdapterPosition instanceof SelectAllAdapter.SelectAllViewHolder ? (SelectAllAdapter.SelectAllViewHolder) g0VarFindViewHolderForAdapterPosition : null;
            if (selectAllViewHolder != null) {
                selectAllViewHolder.requestFocusAndAnnounceChange(string2);
            }
        }
        this.actions.toggledSelectAll(selected);
        this.actions.updatedPartySize(getYourPartySize());
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setGuests(@Nullable List<? extends ILinkedGuest> partyLinkedGuests, @Nullable List<? extends ILinkedGuest> otherLinkedGuests, @Nullable List<V3LinkedGuest> ineligibleLinkedGuests) {
        this.guestsInParty.clear();
        this.otherGuests.clear();
        this.ineligibleGuests.clear();
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i = 2;
        boolean z = false;
        if (partyLinkedGuests != null) {
            Iterator<? extends ILinkedGuest> it = partyLinkedGuests.iterator();
            while (it.hasNext()) {
                this.guestsInParty.add(new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(it.next(), z, i, defaultConstructorMarker));
            }
        }
        if (otherLinkedGuests != null) {
            Iterator<? extends ILinkedGuest> it2 = otherLinkedGuests.iterator();
            while (it2.hasNext()) {
                this.otherGuests.add(new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(it2.next(), z, i, defaultConstructorMarker));
            }
        }
        if (ineligibleLinkedGuests != null) {
            Iterator<V3LinkedGuest> it3 = ineligibleLinkedGuests.iterator();
            while (it3.hasNext()) {
                this.ineligibleGuests.add(new SelectLinkedGuestAdapter.SelectLinkedGuestViewItem(it3.next(), z, i, defaultConstructorMarker));
            }
        }
        this.selectAllViewItem.setSelected(this.otherGuests.isEmpty());
        this.selectAllViewItem.setDisabled(this.guestsInParty.size() + this.otherGuests.size() == 0);
        updateList();
        dataSetChanged();
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(accessibleRecyclerViewItem.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, accessibleRecyclerViewItem);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }
}
