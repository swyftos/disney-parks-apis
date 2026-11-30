package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FadeBaseRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.Section;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.profile_ui.QRCodeLinkingConfig;
import com.google.common.collect.q1;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 £\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u00062\b\u0012\u0004\u0012\u00020\b0\u00072\u00020\t:\b¤\u0001¥\u0001¦\u0001£\u0001BE\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010\u001cJ\u000f\u0010)\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010\u001cJ\u000f\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\u001a2\b\b\u0001\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020#H\u0002¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u00106\u001a\u00020\u0003H\u0016¢\u0006\u0004\b7\u00108J#\u00109\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u00106\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u00108J#\u0010:\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u00106\u001a\u00020\u0003H\u0016¢\u0006\u0004\b:\u00108J#\u0010;\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u00106\u001a\u00020\u0003H\u0016¢\u0006\u0004\b;\u00108J)\u0010>\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030<H\u0016¢\u0006\u0004\b>\u0010?J)\u0010@\u001a\u00020\u001a2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030<H\u0016¢\u0006\u0004\b@\u0010?J\u001f\u0010B\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u00052\u0006\u0010A\u001a\u000203H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u001dH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020#2\u0006\u0010H\u001a\u00020\u001dH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bP\u0010OJ\u000f\u0010Q\u001a\u00020\u001dH\u0016¢\u0006\u0004\bQ\u0010+J\u0017\u0010S\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020\u0003H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020\u0003H\u0016¢\u0006\u0004\bU\u0010TJ\r\u0010V\u001a\u00020\u001a¢\u0006\u0004\bV\u0010\u001cJ\r\u0010W\u001a\u00020\u001a¢\u0006\u0004\bW\u0010\u001cJ\u0015\u0010X\u001a\u00020\u001a2\u0006\u0010A\u001a\u000203¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u001a2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u00020\u001a2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020 0<¢\u0006\u0004\b_\u0010`J)\u0010_\u001a\u00020\u001a2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020 0<2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020 0<¢\u0006\u0004\b_\u0010cJ\r\u0010d\u001a\u00020\u001a¢\u0006\u0004\bd\u0010\u001cJ\r\u0010e\u001a\u00020\u001a¢\u0006\u0004\be\u0010\u001cJ\u001f\u0010j\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020f2\b\u0010i\u001a\u0004\u0018\u00010h¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u001a¢\u0006\u0004\bl\u0010\u001cJ\u000f\u0010n\u001a\u00020\u001aH\u0000¢\u0006\u0004\bm\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010oR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010qR\u0014\u0010r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0017\u0010x\u001a\u00020w8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0018\u0010}\u001a\u00020|8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001d\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001d\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0089\u0001R\u0016\u0010\u008b\u0001\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010sR\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0092\u0001\u001a\u00020#8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0094\u0001\u001a\u00020#8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0093\u0001R\u0017\u0010\u0095\u0001\u001a\u00020#8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0093\u0001R\u0016\u0010\u0097\u0001\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010+R\u0014\u0010\u009a\u0001\u001a\u00020Z8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0014\u0010\u009b\u0001\u001a\u00020#8F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u0093\u0001R\u0014\u0010\u009c\u0001\u001a\u00020#8F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u0093\u0001R\u0014\u0010\u009d\u0001\u001a\u00020#8F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u0093\u0001R\u001a\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020 0<8F¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001a\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020 0<8F¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u009f\u0001¨\u0006§\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "validationListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnSaveGuestsListener;", "onSaveGuestsListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnCheckOptionListener;", "onCheckOptionListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnAnnounceAddAGuest;", "onAnnounceAddAGuest", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "friendProvider", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnSaveGuestsListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnCheckOptionListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnAnnounceAddAGuest;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;)V", "", "showAddByQrCode", "()V", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "getSectionByViewType", "(I)Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "", "friendsAvailable", "updateFindThroughMyConnectedGuestButtonAccessibility", "(Z)V", "updateAddGuestOptions", "clearItemsExceptAddGuestOptionsAndLegalCopy", "insertLegalCopyView", "insertLegalCopyAndGetInitialIndexToUpdate", "()I", "section", "updateSectionCount", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;)V", "resource", "updateText", "updateSectionHeaderText", "(IZ)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "getHowToAddFriendSelectedOption", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "item", "notifyItemAndHeaderInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Lcom/disney/wdpro/commons/adapter/g;)V", "notifyItemAndHeaderRemoved", "notifyItemInserted", "notifyItemRemoved", "", "items", "notifyItemsInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Ljava/util/List;)V", "notifyItemsAndHeaderInserted", "selectedOption", "onCheckedOptionSelected", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friendItem", "onUIFriendClick", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "position", "getHeaderType", "(I)I", "isHeader", "(I)Z", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getNextHeaderOffset", "recyclerViewType", "positionInGroup", "(Lcom/disney/wdpro/commons/adapter/g;)I", "sizeGroup", "showLoadingScreen", "showEmptyScreen", "setOptionToAddGuestSelected", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "uiManagedFriend", "showCreateManagedGuestForm", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "payload", "setFriendsSuggestions", "(Ljava/util/List;)V", "connecting", "suggestedLeft", "(Ljava/util/List;Ljava/util/List;)V", "showFriendsSuggestions", "setUiManagedFriendForm", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "loaderMessage", "showAddingGuestLoader", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V", "hideAddingGuestLoader", "clearFriendsSuggestions$family_and_friends_ui_release", "clearFriendsSuggestions", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnSaveGuestsListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnCheckOptionListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnAnnounceAddAGuest;", "emptyListViewType", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "expandableCopyViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "Lcom/disney/wdpro/support/radial_spinner/g;", "model", "Lcom/disney/wdpro/support/radial_spinner/g;", "getModel", "()Lcom/disney/wdpro/support/radial_spinner/g;", "Lcom/disney/wdpro/support/radial_spinner/a;", "reportingModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "getReportingModel", "()Lcom/disney/wdpro/support/radial_spinner/a;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "loaderViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "addingGuestLoader", "Lcom/disney/wdpro/commons/adapter/d;", "addByQrCodeViewType", "Lcom/disney/wdpro/commons/adapter/d;", "friendConnectionsSection", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "connectWithSection", "optionsAddGuest", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;", "managedGuestFormAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "createManagedFriendViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "isConnectWithSectionEmpty", "()Z", "isFriendConnectionsSectionEmpty", "isLegalCopyInserted", "getInitialNonStaticIndex", "initialNonStaticIndex", "getManagedFriendToCreate", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriendToCreate", "isLoaderAdded", "isConnectWithSectionAdded", "isEmptySectionAdded", "getSuggestedFriendsToAdd", "()Ljava/util/List;", "suggestedFriendsToAdd", "getSuggestedFriendsLeftOut", "suggestedFriendsLeftOut", "Companion", "OnSaveGuestsListener", "OnCheckOptionListener", "OnAnnounceAddAGuest", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddGuestAdapter extends FadeBaseRecyclerViewAdapter implements Section.SectionUpdateListener<com.disney.wdpro.commons.adapter.g>, RadioButtonAdapter.OptionSelectedListener<RadioButtonAdapter.RadioButtonViewType>, FriendAdapter.OnUIFriendClickListener, com.disney.wdpro.support.sticky_header.l<RecyclerView.g0>, AccessibilityUtils.AccessibilityPositionAwareProvider {
    private static final int FIRST_NON_STATIC_POSITION_WHEN_ADD_GUEST_OPTIONS = 1;
    private static final int FIRST_NON_STATIC_POSITION_WHEN_LEGAL_COPY = 2;
    private static final int FRIENDS_CONNECTION_POSITION = -1;
    private static final int VIEWS_TYPES_COUNT = 8;

    @NotNull
    private final com.disney.wdpro.commons.adapter.d addByQrCodeViewType;

    @NotNull
    private final LoadingAdapter.LoadingViewType addingGuestLoader;

    @NotNull
    private final Section<UIPerson> connectWithSection;

    @Nullable
    private ManagedGuestFormAdapter.ManagedFriendToCreateViewType createManagedFriendViewType;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g emptyListViewType;

    @NotNull
    private final ExpandableNorgieAdapter.ExpandableNorgieViewType expandableCopyViewType;

    @NotNull
    private final Section<UIPerson> friendConnectionsSection;

    @NotNull
    private final LoadingAdapter.LoadingViewType loaderViewType;

    @NotNull
    private final ManagedGuestFormAdapter managedGuestFormAdapter;

    @NotNull
    private final com.disney.wdpro.support.radial_spinner.g model;

    @NotNull
    private final OnAnnounceAddAGuest onAnnounceAddAGuest;

    @NotNull
    private final OnCheckOptionListener onCheckOptionListener;

    @NotNull
    private final OnSaveGuestsListener onSaveGuestsListener;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g optionsAddGuest;

    @NotNull
    private final com.disney.wdpro.support.radial_spinner.a reportingModel;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnAnnounceAddAGuest;", "", "onSelectedGuest", "", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "onUnselectedGuest", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAnnounceAddAGuest {
        void onSelectedGuest(@NotNull UIFriend friend);

        void onUnselectedGuest(@NotNull UIFriend friend);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnCheckOptionListener;", "", "onCheckOptionSelected", "", "selectedOption", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnCheckOptionListener {
        void onCheckOptionSelected(@NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnSaveGuestsListener;", "", "onSaveStatusChanged", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnSaveGuestsListener {
        void onSaveStatusChanged();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RadioButtonAdapter.OptionSelectedListener.SelectedOption.values().length];
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AddGuestAdapter(@Nullable Context context, @Nullable ManagedGuestFormAdapter.ManagedGuestOnValidationListener managedGuestOnValidationListener, @NotNull OnSaveGuestsListener onSaveGuestsListener, @NotNull OnCheckOptionListener onCheckOptionListener, @NotNull OnAnnounceAddAGuest onAnnounceAddAGuest, @Nullable ManagedGuestFormAdapter.FriendProvider friendProvider, @NotNull QRCodeLinkingConfig qRCodeLinkingConfig) {
        Intrinsics.checkNotNullParameter(onSaveGuestsListener, "onSaveGuestsListener");
        Intrinsics.checkNotNullParameter(onCheckOptionListener, "onCheckOptionListener");
        Intrinsics.checkNotNullParameter(onAnnounceAddAGuest, "onAnnounceAddAGuest");
        Intrinsics.checkNotNullParameter(qRCodeLinkingConfig, "qrCodeLinkingConfig");
        this.onSaveGuestsListener = onSaveGuestsListener;
        this.onCheckOptionListener = onCheckOptionListener;
        this.onAnnounceAddAGuest = onAnnounceAddAGuest;
        com.disney.wdpro.commons.adapter.d dVar = new com.disney.wdpro.commons.adapter.d(RecyclerViewConstants.VIEW_GENERIC_TYPE);
        this.emptyListViewType = dVar;
        ExpandableNorgieAdapter.ExpandableNorgieViewType expandableNorgieViewType = new ExpandableNorgieAdapter.ExpandableNorgieViewType(RecyclerViewConstants.EXPANDABLE_LEGAL_COPY);
        this.expandableCopyViewType = expandableNorgieViewType;
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_loading_suggested_friends_list);
        this.model = gVarCreateModel;
        String simpleName = AddGuestAdapter.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("AddGuestLoader", simpleName);
        this.reportingModel = aVarCreateReportModel;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(RecyclerViewConstants.ADD_FRIEND_LOADER_VIEW_TYPE, "", gVarCreateModel, aVarCreateReportModel);
        this.loaderViewType = loadingViewType;
        LoadingAdapter.LoadingViewType loadingViewType2 = new LoadingAdapter.LoadingViewType(RecyclerViewConstants.ADD_FRIEND_LOADER_VIEW_TYPE, "", null, null, 12, null);
        this.addingGuestLoader = loadingViewType2;
        com.disney.wdpro.commons.adapter.d dVar2 = new com.disney.wdpro.commons.adapter.d(RecyclerViewConstants.ADD_BY_QR_CODE_VIEW_TYPE);
        this.addByQrCodeViewType = dVar2;
        int i = R.array.fnf_no_guests_selected_section_title;
        Section<UIPerson> section = new Section<>(RecyclerViewConstants.FRIENDS_CONNECTION_SECTION, i, i, false, true, this, null);
        this.friendConnectionsSection = section;
        int i2 = R.array.fnf_connecting_with_section_title;
        Section<UIPerson> section2 = new Section<>(RecyclerViewConstants.CONNECTION_WITH_SECTION, i2, i2, true, true, this, null);
        this.connectWithSection = section2;
        RadioButtonAdapter.RadioButtonViewType radioButtonViewType = new RadioButtonAdapter.RadioButtonViewType(R.array.fnf_label_box_connected_guest, -1, R.array.fnf_label_box_suggested_friends, R.array.fnf_accessibility_empty_friend_suggestions, R.array.fnf_label_box_manual_guest, qRCodeLinkingConfig.isAdultLinkingEnabled() ? R.array.fnf_label_box_qr_code : -1);
        this.optionsAddGuest = radioButtonViewType;
        ManagedGuestFormAdapter managedGuestFormAdapter = new ManagedGuestFormAdapter(managedGuestOnValidationListener, friendProvider, null, 4, null);
        this.managedGuestFormAdapter = managedGuestFormAdapter;
        m1 m1Var = new m1(8);
        m1Var.k(radioButtonViewType.getViewType(), new RadioButtonAdapter(context, this));
        m1Var.k(loadingViewType.getViewType(), new LoadingAdapter(0, 1, null));
        m1Var.k(loadingViewType2.getViewType(), new LoadingAdapter(R.layout.item_add_friend_loader));
        m1Var.k(dVar.getViewType(), new GenericLayoutAdapter(R.layout.item_empty_friend_suggestions));
        m1Var.k(expandableNorgieViewType.getViewType(), new ExpandableNorgieAdapter(R.layout.item_expandable_copy, null, 2, null));
        m1Var.k(RecyclerViewConstants.FRIEND, new GuestSelectionAdapter(this, this));
        m1Var.k(RecyclerViewConstants.MANAGE_FRIEND, new GuestSelectionAdapter(this, this));
        m1Var.k(section.getViewType(), new SectionAdapter(R.layout.item_selected_guest_section));
        m1Var.k(section2.getViewType(), new SectionAdapter(R.layout.item_selected_guest_section));
        m1Var.k(RecyclerViewConstants.ADD_MANAGED_GUEST_VIEW_TYPE, managedGuestFormAdapter);
        m1Var.k(dVar2.getViewType(), new GenericLayoutAdapter(R.layout.item_add_by_qr_code));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        addViewTypeOnceAndNotify(radioButtonViewType);
    }

    private final void clearItemsExceptAddGuestOptionsAndLegalCopy() {
        if (((com.disney.wdpro.commons.adapter.e) this).items.size() > 1) {
            int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
            ((com.disney.wdpro.commons.adapter.e) this).items.clear();
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.optionsAddGuest);
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.expandableCopyViewType);
            notifyItemRangeRemoved(1, size - 1);
        }
    }

    private final int getInitialNonStaticIndex() {
        return isLegalCopyInserted() ? 2 : 1;
    }

    private final Section<UIPerson> getSectionByViewType(int type) {
        if (type == this.friendConnectionsSection.getViewType()) {
            return this.friendConnectionsSection;
        }
        if (type == this.connectWithSection.getViewType()) {
            return this.connectWithSection;
        }
        return null;
    }

    private final int insertLegalCopyAndGetInitialIndexToUpdate() {
        int initialNonStaticIndex = getInitialNonStaticIndex();
        insertLegalCopyView();
        return initialNonStaticIndex;
    }

    private final void insertLegalCopyView() {
        if (isLegalCopyInserted()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(1, this.expandableCopyViewType);
    }

    private final boolean isConnectWithSectionEmpty() {
        return this.connectWithSection.isEmpty();
    }

    private final boolean isFriendConnectionsSectionEmpty() {
        return this.friendConnectionsSection.isEmpty();
    }

    private final boolean isLegalCopyInserted() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.expandableCopyViewType);
    }

    private final void showAddByQrCode() {
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        updateFindThroughMyConnectedGuestButtonAccessibility(false);
        addViewTypeOnceAndNotify(this.addByQrCodeViewType);
    }

    private final void updateAddGuestOptions() {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.optionsAddGuest);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf, this.optionsAddGuest);
        }
    }

    private final void updateFindThroughMyConnectedGuestButtonAccessibility(boolean friendsAvailable) {
        com.disney.wdpro.commons.adapter.g gVar = this.optionsAddGuest;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.RadioButtonViewType");
        ((RadioButtonAdapter.RadioButtonViewType) gVar).setFriendsAvailable(friendsAvailable);
        updateAddGuestOptions();
    }

    private final void updateSectionCount(Section<?> section) {
        if (this.connectWithSection.getViewType() == section.getViewType()) {
            notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section));
        }
    }

    private final void updateSectionHeaderText(int resource, boolean updateText) {
        if (updateText) {
            this.friendConnectionsSection.setTextResId(resource);
            this.friendConnectionsSection.setAccessibilityResId(resource);
        }
    }

    public final void clearFriendsSuggestions$family_and_friends_ui_release() {
        this.connectWithSection.clear();
        this.friendConnectionsSection.clear();
    }

    public int getHeaderType(int position) {
        com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        if (!(gVar instanceof UIPerson)) {
            if (gVar instanceof Section) {
                return ((Section) gVar).getViewType();
            }
            return -1;
        }
        if (this.friendConnectionsSection.contains(gVar) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.friendConnectionsSection)) {
            return this.friendConnectionsSection.getViewType();
        }
        if (this.connectWithSection.contains(gVar) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.connectWithSection)) {
            return this.connectWithSection.getViewType();
        }
        return -1;
    }

    @NotNull
    public final RadioButtonAdapter.OptionSelectedListener.SelectedOption getHowToAddFriendSelectedOption() {
        com.disney.wdpro.commons.adapter.g gVar = this.optionsAddGuest;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.RadioButtonViewType");
        return ((RadioButtonAdapter.RadioButtonViewType) gVar).getSelectedOption();
    }

    @NotNull
    public final UIManagedFriend getManagedFriendToCreate() {
        return this.managedGuestFormAdapter.getManagedGuestForm().getUIManagedFriendFromForm(null, null);
    }

    @NotNull
    public final com.disney.wdpro.support.radial_spinner.g getModel() {
        return this.model;
    }

    public int getNextHeaderOffset() {
        return 0;
    }

    @NotNull
    public final com.disney.wdpro.support.radial_spinner.a getReportingModel() {
        return this.reportingModel;
    }

    @NotNull
    public final List<UIPerson> getSuggestedFriendsLeftOut() {
        return !this.friendConnectionsSection.isEmpty() ? this.friendConnectionsSection.getItems() : CollectionsKt.emptyList();
    }

    @NotNull
    public final List<UIPerson> getSuggestedFriendsToAdd() {
        if (isConnectWithSectionEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayListJ = q1.j(this.connectWithSection.getItems());
        Intrinsics.checkNotNull(arrayListJ);
        return arrayListJ;
    }

    public final void hideAddingGuestLoader() {
        if (((com.disney.wdpro.commons.adapter.e) this).items.contains(this.addingGuestLoader)) {
            int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.addingGuestLoader);
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(this.addingGuestLoader);
            notifyItemRemoved(iIndexOf);
            changeFadeOutAllExcept(false, this.addingGuestLoader);
        }
    }

    public final boolean isConnectWithSectionAdded() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.connectWithSection);
    }

    public final boolean isEmptySectionAdded() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.emptyListViewType);
    }

    public boolean isHeader(int position) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(position) instanceof Section;
    }

    public final boolean isLoaderAdded() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.loaderViewType);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemAndHeaderInserted(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        int initialNonStaticIndex = (section.getViewType() == 5012 || ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.connectWithSection) == -1) ? getInitialNonStaticIndex() : ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.connectWithSection) + this.connectWithSection.sizeIncludingSection();
        addViewTypeOnceAndNotify(initialNonStaticIndex, section);
        addViewTypeOnceAndNotify(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section) + 1 + section.indexOf(item), item);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemAndHeaderRemoved(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        removeViewTypeAndNotify(item);
        removeViewTypeAndNotify(section);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemInserted(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        addViewTypeOnceAndNotify(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section) + 1 + section.indexOf(item), item);
        updateSectionCount(section);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemRemoved(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(item);
        ((com.disney.wdpro.commons.adapter.e) this).items.remove(item);
        notifyItemRemoved(iIndexOf);
        updateSectionCount(section);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemsAndHeaderInserted(@NotNull Section<?> section, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemsInserted(@NotNull Section<?> section, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(items, "items");
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int type) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Section<UIPerson> sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE);
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(viewHolder, sectionByViewType);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int type) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Section<UIPerson> sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?, @[FlexibleNullability] com.disney.wdpro.commons.adapter.RecyclerViewType?>");
            ((com.disney.wdpro.support.sticky_header.f) objE).onBindStickyHeaderViewHolder(viewHolder, sectionByViewType);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter.OnUIFriendClickListener
    public void onUIFriendClick(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        if (friendItem.getIsSelected()) {
            boolean zIsEmpty = this.connectWithSection.isEmpty();
            this.friendConnectionsSection.removeAndNotify(friendItem);
            this.connectWithSection.addAndNotify(friendItem);
            updateSectionHeaderText(R.array.fnf_adding_anyone_else_section_title, zIsEmpty);
            this.onAnnounceAddAGuest.onSelectedGuest(friendItem);
        } else {
            this.connectWithSection.removeAndNotify(friendItem);
            this.friendConnectionsSection.addAndNotify(friendItem);
            updateSectionHeaderText(R.array.fnf_no_guests_selected_section_title, this.connectWithSection.isEmpty());
            this.onAnnounceAddAGuest.onUnselectedGuest(friendItem);
        }
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.friendConnectionsSection);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
        this.onSaveGuestsListener.onSaveStatusChanged();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int positionInGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (recyclerViewType instanceof UIPerson) {
            if (this.friendConnectionsSection.contains(recyclerViewType)) {
                iIndexOf = this.friendConnectionsSection.indexOf(recyclerViewType);
            } else if (this.connectWithSection.contains(recyclerViewType)) {
                iIndexOf = this.connectWithSection.indexOf(recyclerViewType);
            }
            return iIndexOf + 1;
        }
        return 0;
    }

    public final void setFriendsSuggestions(@NotNull List<? extends UIPerson> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        if (payload.isEmpty()) {
            showEmptyScreen();
            return;
        }
        this.friendConnectionsSection.init(payload);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.friendConnectionsSection);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.friendConnectionsSection.getItems());
        notifyItemRangeInserted(insertLegalCopyAndGetInitialIndexToUpdate(), ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1);
        updateFindThroughMyConnectedGuestButtonAccessibility(true);
    }

    public final void setOptionToAddGuestSelected(@NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption) {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        com.disney.wdpro.commons.adapter.g gVar = this.optionsAddGuest;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.RadioButtonViewType");
        ((RadioButtonAdapter.RadioButtonViewType) gVar).setSelectedOption(selectedOption);
    }

    public final void setUiManagedFriendForm() {
        ManagedGuestFormAdapter.ManagedFriendToCreateViewType managedFriendToCreateViewType = this.createManagedFriendViewType;
        if (managedFriendToCreateViewType != null) {
            managedFriendToCreateViewType.setUiManagedFriend(getManagedFriendToCreate());
        }
    }

    public final void showAddingGuestLoader(@NotNull RecyclerView recyclerView, @Nullable String loaderMessage) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.addingGuestLoader.setLoadingText(loaderMessage);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.addingGuestLoader);
        setUiManagedFriendForm();
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.addingGuestLoader);
        notifyItemInserted(iIndexOf);
        recyclerView.smoothScrollToPosition(iIndexOf);
        changeFadeOutAllExcept(true, this.addingGuestLoader);
    }

    public final void showCreateManagedGuestForm(@Nullable UIManagedFriend uiManagedFriend) {
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        ManagedGuestFormAdapter.ManagedFriendToCreateViewType managedFriendToCreateViewType = new ManagedGuestFormAdapter.ManagedFriendToCreateViewType(uiManagedFriend);
        this.createManagedFriendViewType = managedFriendToCreateViewType;
        ((com.disney.wdpro.commons.adapter.e) this).items.add(managedFriendToCreateViewType);
        if (isLegalCopyInserted()) {
            notifyItemInserted(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.createManagedFriendViewType));
        } else {
            notifyItemRangeInserted(insertLegalCopyAndGetInitialIndexToUpdate(), ((com.disney.wdpro.commons.adapter.e) this).items.size());
        }
    }

    public final void showEmptyScreen() {
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        updateFindThroughMyConnectedGuestButtonAccessibility(false);
        addViewTypeOnceAndNotify(this.emptyListViewType);
    }

    public final void showFriendsSuggestions() {
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        if (!this.connectWithSection.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.connectWithSection);
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.connectWithSection.getItems());
        }
        if (!this.friendConnectionsSection.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.friendConnectionsSection);
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.friendConnectionsSection.getItems());
        }
        notifyItemRangeInserted(insertLegalCopyAndGetInitialIndexToUpdate(), ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1);
    }

    public final void showLoadingScreen() {
        clearItemsExceptAddGuestOptionsAndLegalCopy();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int sizeGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (recyclerViewType instanceof UIPerson) {
            if (this.friendConnectionsSection.contains(recyclerViewType)) {
                return this.friendConnectionsSection.size();
            }
            if (this.connectWithSection.contains(recyclerViewType)) {
                return this.connectWithSection.size();
            }
        }
        return 0;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.OptionSelectedListener
    public void onCheckedOptionSelected(@NotNull RadioButtonAdapter.RadioButtonViewType item, @NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        item.setSelectedOption(selectedOption);
        int i = WhenMappings.$EnumSwitchMapping$0[selectedOption.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (!isLoaderAdded()) {
                    if (isConnectWithSectionEmpty() && isFriendConnectionsSectionEmpty()) {
                        showEmptyScreen();
                    } else {
                        showFriendsSuggestions();
                        this.onCheckOptionListener.onCheckOptionSelected(RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION);
                    }
                }
            } else if (!((com.disney.wdpro.commons.adapter.e) this).items.contains(this.addByQrCodeViewType)) {
                showAddByQrCode();
                this.onCheckOptionListener.onCheckOptionSelected(RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION);
            }
        } else if (!((com.disney.wdpro.commons.adapter.e) this).items.contains(this.createManagedFriendViewType)) {
            ManagedGuestFormAdapter.ManagedFriendToCreateViewType managedFriendToCreateViewType = this.createManagedFriendViewType;
            showCreateManagedGuestForm(managedFriendToCreateViewType != null ? managedFriendToCreateViewType.getUiManagedFriend() : null);
            this.onCheckOptionListener.onCheckOptionSelected(RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION);
        }
        this.onSaveGuestsListener.onSaveStatusChanged();
    }

    public final void setFriendsSuggestions(@NotNull List<? extends UIPerson> connecting, @NotNull List<? extends UIPerson> suggestedLeft) {
        Intrinsics.checkNotNullParameter(connecting, "connecting");
        Intrinsics.checkNotNullParameter(suggestedLeft, "suggestedLeft");
        this.connectWithSection.addAll(connecting);
        this.friendConnectionsSection.addAll(suggestedLeft);
        insertLegalCopyView();
    }
}
