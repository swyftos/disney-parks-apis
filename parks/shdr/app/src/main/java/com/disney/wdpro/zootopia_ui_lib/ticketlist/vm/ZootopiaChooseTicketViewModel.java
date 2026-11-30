package com.disney.wdpro.zootopia_ui_lib.ticketlist.vm;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.sorter.SimplifiedChineseSorter;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi;
import com.disney.wdpro.zootopia_ui_lib.model.ZidInfo;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.TicketListResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaActivateTicketResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaAllPartyMembers;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaGuestPhotoModel;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaMemberConflict;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaPartyMember;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaPartyMemberConflict;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketTypes;
import com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.io.IOException;
import java.text.Collator;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001808J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c08J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001308J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\"08J\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\"08J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020+08J\u0006\u0010>\u001a\u00020\"J\u000e\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\u0015J\u0006\u0010A\u001a\u00020\"J\u0010\u0010B\u001a\u00020\"2\b\b\u0002\u0010@\u001a\u00020\u0015J\b\u0010C\u001a\u0004\u0018\u00010DJ\b\u0010E\u001a\u00020\"H\u0002J\b\u0010F\u001a\u00020\"H\u0002J\u0012\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020MH\u0002J\u0018\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020HH\u0002J\u0018\u0010S\u001a\u00020\"2\u0006\u0010T\u001a\u00020H2\u0006\u0010U\u001a\u00020HH\u0002J\u001a\u0010V\u001a\u00020\"2\b\u0010W\u001a\u0004\u0018\u00010H2\u0006\u0010U\u001a\u00020HH\u0002J\u0010\u0010X\u001a\u00020\"2\u0006\u0010T\u001a\u00020HH\u0002J\u0016\u0010Y\u001a\u00020\"2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010^\u001a\u00020\"J\u0006\u0010_\u001a\u00020\"J\u0006\u0010`\u001a\u00020\"J\u0010\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010d\u001a\u00020H2\u0006\u0010b\u001a\u00020cH\u0002J\b\u0010e\u001a\u00020\"H\u0002J\u0010\u0010f\u001a\u00020\"2\u0006\u0010g\u001a\u00020hH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b#\u0010\u001eR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b&\u0010\u001eR\u001c\u0010(\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00130\u00130\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b,\u0010-R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010G\u001a\u00020H*\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0018\u0010Q\u001a\u00020\u0015*\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR&\u0010[\u001a\b\u0012\u0004\u0012\u00020D0\u0018*\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006i"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/vm/ZootopiaBaseViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApi;", "context", "Landroid/app/Application;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "zootopiaApiClient", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "guestPhotoApiClient", "Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;", "guestPhotoEnvironment", "Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApi;Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;)V", "_maxSelectSize", "", "_isScanFirstEntry", "", "_ticketListData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "_showGuestPhoto", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaGuestPhotoModel;", "get_showGuestPhoto", "()Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "_showGuestPhoto$delegate", "Lkotlin/Lazy;", "_bindTicket", "", "get_bindTicket", "_bindTicket$delegate", "_bindHintDialog", "get_bindHintDialog", "_bindHintDialog$delegate", "_selectedSize", "kotlin.jvm.PlatformType", "_activateTicketResult", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaActivateTicketResponse;", "get_activateTicketResult", "()Landroidx/lifecycle/MutableLiveData;", "_activateTicketResult$delegate", "ticketListAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "commonErrorAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$Common;", "linkTicketItem", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$BindTicket;", "noDataItem", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$NoData;", "getTicketListLiveData", "Landroidx/lifecycle/LiveData;", "getShowGuestPhotoLiveData", "getSelectedSizeLiveData", "getBindHintDialogLiveData", "getBindTicketLiveData", "getActivateTicketResultLiveData", "init", "requestTicketList", "isShowLoading", "sendActivateTicketRequest", "onBackToCreateParty", "getActivateTicketTrackData", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$Normal;", "loadDefaultData", "clearUI", "displayName", "", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaPartyMember;", "getDisplayName", "(Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaPartyMember;)Ljava/lang/String;", "toSHDRCreatePartyCardItem", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaAllPartyMembers;", "compareCreatePartyGuestName", "left", "right", "isIDEndingIn", "(Ljava/lang/String;)Z", "onClickShowPhoto", "id", "name", "showEntrancePhoto", "imgUrl", "onClickItem", "updateItemsWithSizeCheck", FacilityTypeSelectorFragment.ITEMS_ARGS, "selectedItems", "getSelectedItems", "(Ljava/util/List;)Ljava/util/List;", "onClickLinkTicketWithHintDialog", "onClickBindHintDialog", "onClickLinkTicket", "getTag", "type", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaMemberConflict;", "getHint", "showTicketListErrorTips", "printThrowable", "throwable", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketViewModel extends ZootopiaBaseViewModel<ZootopiaApi> {

    /* JADX INFO: renamed from: _activateTicketResult$delegate, reason: from kotlin metadata */
    private final Lazy _activateTicketResult;

    /* JADX INFO: renamed from: _bindHintDialog$delegate, reason: from kotlin metadata */
    private final Lazy _bindHintDialog;

    /* JADX INFO: renamed from: _bindTicket$delegate, reason: from kotlin metadata */
    private final Lazy _bindTicket;
    private boolean _isScanFirstEntry;
    private final int _maxSelectSize;
    private final MutableLiveData _selectedSize;

    /* JADX INFO: renamed from: _showGuestPhoto$delegate, reason: from kotlin metadata */
    private final Lazy _showGuestPhoto;
    private final MutableLiveData _ticketListData;
    private final ACPUtils acpUtils;
    private final AuthenticationManager authenticationManager;
    private final ZootopiaExpansionAcpUtils.Common commonErrorAcp;
    private final Application context;
    private final GuestPhotoApiClient guestPhotoApiClient;
    private final GuestPhotoEnvironment guestPhotoEnvironment;
    private final ZootopiaTicketListItemModel.BindTicket linkTicketItem;
    private final ZootopiaTicketListItemModel.NoData noDataItem;
    private final ZootopiaExpansionAcpUtils.TicketListAcp ticketListAcp;
    private final ZootopiaZidInfoManager zidInfoManager;
    private final ZootopiaApi zootopiaApiClient;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ZootopiaChooseTicketViewModel(Application context, ACPUtils acpUtils, AuthenticationManager authenticationManager, ZootopiaApi zootopiaApiClient, ZootopiaZidInfoManager zidInfoManager, GuestPhotoApiClient guestPhotoApiClient, GuestPhotoEnvironment guestPhotoEnvironment) {
        super(zootopiaApiClient);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(zootopiaApiClient, "zootopiaApiClient");
        Intrinsics.checkNotNullParameter(zidInfoManager, "zidInfoManager");
        Intrinsics.checkNotNullParameter(guestPhotoApiClient, "guestPhotoApiClient");
        Intrinsics.checkNotNullParameter(guestPhotoEnvironment, "guestPhotoEnvironment");
        this.context = context;
        this.acpUtils = acpUtils;
        this.authenticationManager = authenticationManager;
        this.zootopiaApiClient = zootopiaApiClient;
        this.zidInfoManager = zidInfoManager;
        this.guestPhotoApiClient = guestPhotoApiClient;
        this.guestPhotoEnvironment = guestPhotoEnvironment;
        this._maxSelectSize = 1;
        this._isScanFirstEntry = true;
        this._ticketListData = new MutableLiveData();
        this._showGuestPhoto = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaChooseTicketViewModel._showGuestPhoto_delegate$lambda$0();
            }
        });
        this._bindTicket = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaChooseTicketViewModel._bindTicket_delegate$lambda$1();
            }
        });
        this._bindHintDialog = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaChooseTicketViewModel._bindHintDialog_delegate$lambda$2();
            }
        });
        this._selectedSize = new MutableLiveData(0);
        this._activateTicketResult = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaChooseTicketViewModel._activateTicketResult_delegate$lambda$3();
            }
        });
        ZootopiaExpansionAcpUtils.TicketListAcp ticketListAcp = new ZootopiaExpansionAcpUtils.TicketListAcp(acpUtils);
        this.ticketListAcp = ticketListAcp;
        this.commonErrorAcp = new ZootopiaExpansionAcpUtils.Common(acpUtils);
        String strValueOf = String.valueOf(UUID.randomUUID().getMostSignificantBits());
        ZootopiaChooseTicketViewModel$linkTicketItem$1 zootopiaChooseTicketViewModel$linkTicketItem$1 = new ZootopiaChooseTicketViewModel$linkTicketItem$1(this);
        String linkTicket = ticketListAcp.getLinkTicket();
        if (linkTicket.length() == 0) {
            linkTicket = context.getResources().getString(R.string.zootopia_ticketlist_bindTicketBtn);
            Intrinsics.checkNotNullExpressionValue(linkTicket, "getString(...)");
        }
        this.linkTicketItem = new ZootopiaTicketListItemModel.BindTicket(strValueOf, zootopiaChooseTicketViewModel$linkTicketItem$1, linkTicket);
        this.noDataItem = new ZootopiaTicketListItemModel.NoData(String.valueOf(UUID.randomUUID().getMostSignificantBits()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _activateTicketResult_delegate$lambda$3() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SingleLiveEvent _bindHintDialog_delegate$lambda$2() {
        return new SingleLiveEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SingleLiveEvent _bindTicket_delegate$lambda$1() {
        return new SingleLiveEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SingleLiveEvent _showGuestPhoto_delegate$lambda$0() {
        return new SingleLiveEvent();
    }

    private final void clearUI() {
        this._ticketListData.setValue(CollectionsKt.listOf((Object[]) new ZootopiaTicketListItemModel[]{this.linkTicketItem, this.noDataItem}));
    }

    private final int compareCreatePartyGuestName(String left, String right) {
        String str = SimplifiedChineseSorter.format(left, true);
        String str2 = SimplifiedChineseSorter.format(right, true);
        if (isIDEndingIn(left) || isIDEndingIn(right)) {
            return ComparisonChain.start().compareFalseFirst(isIDEndingIn(left), isIDEndingIn(right)).compare(str, str2, Ordering.natural().nullsFirst()).result();
        }
        return (SimplifiedChineseSorter.isChineseCharStart(str) && SimplifiedChineseSorter.isChineseCharStart(str2)) ? Collator.getInstance(Locale.SIMPLIFIED_CHINESE).compare(str, str2) : ComparisonChain.start().compareTrueFirst(SimplifiedChineseSorter.isChineseCharStart(str), SimplifiedChineseSorter.isChineseCharStart(str2)).compare(str, str2, Ordering.natural().nullsFirst()).result();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0059  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x0059, please report this as an issue */
    private final String getDisplayName(ZootopiaPartyMember zootopiaPartyMember) {
        String name;
        String vid = zootopiaPartyMember.getVid();
        Intrinsics.checkNotNullExpressionValue(vid, "getVid(...)");
        String strSubstring = vid.substring(zootopiaPartyMember.getVid().length() - 4, zootopiaPartyMember.getVid().length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (zootopiaPartyMember.getName() != null) {
            String name2 = zootopiaPartyMember.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            String string = this.context.getResources().getString(R.string.zootopia_valid_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (new Regex(string).matches(name2)) {
                name = zootopiaPartyMember.getName();
            } else {
                name = this.context.getResources().getString(R.string.zootopia_ticket_default_name) + " " + strSubstring;
            }
        } else {
            name = this.context.getResources().getString(R.string.zootopia_ticket_default_name) + " " + strSubstring;
        }
        Intrinsics.checkNotNull(name);
        return name;
    }

    private final String getHint(ZootopiaMemberConflict type) {
        if (type == ZootopiaMemberConflict.USED_TICKET_TODAY) {
            String usedHint = this.ticketListAcp.getUsedHint();
            if (usedHint.length() != 0) {
                return usedHint;
            }
            String string = this.context.getResources().getString(R.string.zootopia_ticketlist_used_hint);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (type != ZootopiaMemberConflict.IN_BLACKLIST && type != ZootopiaMemberConflict.INVALID_TICKET) {
            return "";
        }
        String invalidHint = this.ticketListAcp.getInvalidHint();
        if (invalidHint.length() != 0) {
            return invalidHint;
        }
        String string2 = this.context.getResources().getString(R.string.zootopia_ticketlist_blacklist_hint);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final List<ZootopiaTicketListItemModel.Normal> getSelectedItems(List<? extends ZootopiaTicketListItemModel> list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ZootopiaTicketListItemModel.Normal) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((ZootopiaTicketListItemModel.Normal) obj2).isSelected()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    private final String getTag(ZootopiaMemberConflict type) {
        if (type == ZootopiaMemberConflict.NOT_ENTERED_PARK) {
            String notInPark = this.ticketListAcp.getNotInPark();
            if (notInPark.length() != 0) {
                return notInPark;
            }
            String string = this.context.getResources().getString(R.string.zootopia_ticketlist_notinpark_tag);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (type == ZootopiaMemberConflict.USED_TICKET_TODAY) {
            String usedTag = this.ticketListAcp.getUsedTag();
            if (usedTag.length() != 0) {
                return usedTag;
            }
            String string2 = this.context.getResources().getString(R.string.zootopia_ticketlist_used_tag);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (type != ZootopiaMemberConflict.IN_BLACKLIST && type != ZootopiaMemberConflict.INVALID_TICKET) {
            return "";
        }
        String invalidTag = this.ticketListAcp.getInvalidTag();
        if (invalidTag.length() != 0) {
            return invalidTag;
        }
        String string3 = this.context.getResources().getString(R.string.zootopia_ticketlist_blacklist_tag);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final MutableLiveData get_activateTicketResult() {
        return (MutableLiveData) this._activateTicketResult.getValue();
    }

    private final SingleLiveEvent<Unit> get_bindHintDialog() {
        return (SingleLiveEvent) this._bindHintDialog.getValue();
    }

    private final SingleLiveEvent<Unit> get_bindTicket() {
        return (SingleLiveEvent) this._bindTicket.getValue();
    }

    private final SingleLiveEvent<ZootopiaGuestPhotoModel> get_showGuestPhoto() {
        return (SingleLiveEvent) this._showGuestPhoto.getValue();
    }

    private final boolean isIDEndingIn(String str) {
        String string = this.context.getString(R.string.zootopia_ticket_default_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.startsWith$default(str, string, false, 2, (Object) null);
    }

    private final void loadDefaultData() {
        this._ticketListData.setValue(CollectionsKt.listOf(this.linkTicketItem));
    }

    public static /* synthetic */ void onBackToCreateParty$default(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        zootopiaChooseTicketViewModel.onBackToCreateParty(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TicketListResponse onBackToCreateParty$lambda$11(String str, ZootopiaApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return api.requestTicketList(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBackToCreateParty$lambda$15(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, TicketListResponse response) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(response, "response");
        ZootopiaAllPartyMembers data = response.getData();
        List<ZootopiaTicketListItemModel> sHDRCreatePartyCardItem = data != null ? zootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem(data) : null;
        List<ZootopiaTicketListItemModel> list = sHDRCreatePartyCardItem;
        if (list == null || list.isEmpty()) {
            zootopiaChooseTicketViewModel._ticketListData.setValue(CollectionsKt.listOf((Object[]) new ZootopiaTicketListItemModel[]{zootopiaChooseTicketViewModel.linkTicketItem, zootopiaChooseTicketViewModel.noDataItem}));
        } else {
            List list2 = (List) zootopiaChooseTicketViewModel._ticketListData.getValue();
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (obj instanceof ZootopiaTicketListItemModel.Normal) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((ZootopiaTicketListItemModel.Normal) obj2).isSelected()) {
                        arrayList2.add(obj2);
                    }
                }
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(((ZootopiaTicketListItemModel.Normal) it.next()).getId());
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<ZootopiaTicketListItemModel> list3 = sHDRCreatePartyCardItem;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Object objCopy$default : list3) {
                if (objCopy$default instanceof ZootopiaTicketListItemModel.Normal) {
                    ZootopiaTicketListItemModel.Normal normal = (ZootopiaTicketListItemModel.Normal) objCopy$default;
                    if (listEmptyList.contains(normal.getId())) {
                        objCopy$default = ZootopiaTicketListItemModel.Normal.copy$default(normal, null, null, null, false, false, null, true, null, null, null, 959, null);
                    }
                }
                arrayList3.add(objCopy$default);
            }
            zootopiaChooseTicketViewModel.updateItemsWithSizeCheck(CollectionsKt.plus((Collection) CollectionsKt.listOf(zootopiaChooseTicketViewModel.linkTicketItem), (Iterable) arrayList3));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBackToCreateParty$lambda$16(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaChooseTicketViewModel.printThrowable(it);
        zootopiaChooseTicketViewModel.showTicketListErrorTips();
        return Unit.INSTANCE;
    }

    private final void onClickItem(String id) {
        List<? extends ZootopiaTicketListItemModel> mutableList;
        List list = (List) this._ticketListData.getValue();
        if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
            return;
        }
        Iterator<? extends ZootopiaTicketListItemModel> it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), id)) {
                break;
            } else {
                i++;
            }
        }
        ZootopiaTicketListItemModel zootopiaTicketListItemModel = mutableList.get(i);
        if (!(zootopiaTicketListItemModel instanceof ZootopiaTicketListItemModel.Normal)) {
            throw new IllegalArgumentException("updateItem must be SHDRCreatePartyCardItem.Normal");
        }
        ZootopiaTicketListItemModel.Normal normal = (ZootopiaTicketListItemModel.Normal) zootopiaTicketListItemModel;
        mutableList.set(i, ZootopiaTicketListItemModel.Normal.copy$default(normal, null, null, null, false, false, null, !normal.isSelected(), null, null, null, 959, null));
        updateItemsWithSizeCheck(mutableList);
    }

    private final void onClickShowPhoto(final String id, final String name) {
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.onClickShowPhoto$lambda$34(this.f$0, id, (ZootopiaApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.onClickShowPhoto$lambda$35(this.f$0, name, (String) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.onClickShowPhoto$lambda$36(this.f$0, name, (Throwable) obj);
            }
        }, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onClickShowPhoto$lambda$34(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, ZootopiaApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = zootopiaChooseTicketViewModel.guestPhotoApiClient.getGuestImage(str).imageUrl;
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickShowPhoto$lambda$35(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaChooseTicketViewModel.showEntrancePhoto(it, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickShowPhoto$lambda$36(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaChooseTicketViewModel.showEntrancePhoto("", str);
        return Unit.INSTANCE;
    }

    private final void printThrowable(Throwable throwable) {
        if (throwable instanceof ParseException) {
            ExceptionHandler.parse((ParseException) throwable).handleException();
            return;
        }
        if (throwable instanceof IOException) {
            ExceptionHandler.io((IOException) throwable).handleException();
        } else if (throwable instanceof NullPointerException) {
            ExceptionHandler.nullPointer((NullPointerException) throwable).handleException();
        } else if (throwable instanceof Exception) {
            ExceptionHandler.normal((Exception) throwable).handleException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TicketListResponse requestTicketList$lambda$5(String str, ZootopiaApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return api.requestTicketList(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestTicketList$lambda$6(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, TicketListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ZootopiaAllPartyMembers data = response.getData();
        List<ZootopiaTicketListItemModel> sHDRCreatePartyCardItem = data != null ? zootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem(data) : null;
        List<ZootopiaTicketListItemModel> list = sHDRCreatePartyCardItem;
        if (list == null || list.isEmpty()) {
            zootopiaChooseTicketViewModel.get_bindHintDialog().setValue(Unit.INSTANCE);
            zootopiaChooseTicketViewModel._ticketListData.setValue(CollectionsKt.listOf((Object[]) new ZootopiaTicketListItemModel[]{zootopiaChooseTicketViewModel.linkTicketItem, zootopiaChooseTicketViewModel.noDataItem}));
        } else {
            zootopiaChooseTicketViewModel._ticketListData.setValue(CollectionsKt.plus((Collection) CollectionsKt.listOf(zootopiaChooseTicketViewModel.linkTicketItem), (Iterable) sHDRCreatePartyCardItem));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestTicketList$lambda$7(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaChooseTicketViewModel.printThrowable(it);
        zootopiaChooseTicketViewModel.showTicketListErrorTips();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendActivateTicketRequest$lambda$10(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaActivateTicketResponse sendActivateTicketRequest$lambda$8(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2, String str3, ZootopiaApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return zootopiaChooseTicketViewModel.getClientApi().sendActivateTicketRequest(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendActivateTicketRequest$lambda$9(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaActivateTicketResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaChooseTicketViewModel.get_activateTicketResult().setValue(it);
        return Unit.INSTANCE;
    }

    private final void showEntrancePhoto(String imgUrl, String name) {
        String mediaServiceUrl = this.guestPhotoEnvironment.getMediaServiceUrl();
        if (imgUrl != null && imgUrl.length() != 0) {
            mediaServiceUrl = mediaServiceUrl + imgUrl;
        }
        SingleLiveEvent<ZootopiaGuestPhotoModel> singleLiveEvent = get_showGuestPhoto();
        Intrinsics.checkNotNull(mediaServiceUrl);
        singleLiveEvent.setValue(new ZootopiaGuestPhotoModel(mediaServiceUrl, name));
    }

    private final void showTicketListErrorTips() {
        this._ticketListData.setValue(CollectionsKt.listOf((Object[]) new ZootopiaTicketListItemModel[]{this.linkTicketItem, this.noDataItem}));
        showBottomErrorBanner(this.commonErrorAcp.getErrorBannerMessage(), this.commonErrorAcp.getErrorBannerTitle(), false);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x017e  */
    /* JADX WARN: Code duplicated, block: B:58:0x019c  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01de  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0201  */
    /* JADX WARN: Code duplicated, block: B:68:0x0207  */
    /* JADX WARN: Code duplicated, block: B:69:0x0224  */
    private final List<ZootopiaTicketListItemModel> toSHDRCreatePartyCardItem(ZootopiaAllPartyMembers zootopiaAllPartyMembers) {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        List listEmptyList4;
        ZootopiaPartyMember zootopiaPartyMember;
        String string;
        String str;
        String passImageUrl;
        String vid;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        List<ZootopiaPartyMemberConflict> conflicts = zootopiaAllPartyMembers.getConflicts();
        Intrinsics.checkNotNullExpressionValue(conflicts, "getConflicts(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : conflicts) {
            String message = ((ZootopiaPartyMemberConflict) obj).getMessage();
            Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
            ZootopiaMemberConflict zootopiaMemberConflictValueOf = ZootopiaMemberConflict.valueOf(message);
            Object arrayList6 = linkedHashMap.get(zootopiaMemberConflictValueOf);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap.put(zootopiaMemberConflictValueOf, arrayList6);
            }
            ((List) arrayList6).add(obj);
        }
        List list = (List) linkedHashMap.get(ZootopiaMemberConflict.NOT_ENTERED_PARK);
        if (list != null) {
            List list2 = list;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((ZootopiaPartyMemberConflict) it.next()).getVid());
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list3 = (List) linkedHashMap.get(ZootopiaMemberConflict.USED_TICKET_TODAY);
        if (list3 != null) {
            List list4 = list3;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(((ZootopiaPartyMemberConflict) it2.next()).getVid());
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list5 = (List) linkedHashMap.get(ZootopiaMemberConflict.IN_BLACKLIST);
        if (list5 != null) {
            List list6 = list5;
            listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                listEmptyList3.add(((ZootopiaPartyMemberConflict) it3.next()).getVid());
            }
        } else {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        List list7 = (List) linkedHashMap.get(ZootopiaMemberConflict.INVALID_TICKET);
        if (list7 != null) {
            List list8 = list7;
            listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            Iterator it4 = list8.iterator();
            while (it4.hasNext()) {
                listEmptyList4.add(((ZootopiaPartyMemberConflict) it4.next()).getVid());
            }
        } else {
            listEmptyList4 = CollectionsKt.emptyList();
        }
        Iterator<ZootopiaPartyMember> it5 = zootopiaAllPartyMembers.getPartyMembers().iterator();
        while (it5.hasNext()) {
            ZootopiaPartyMember next = it5.next();
            final String vid2 = next.getVid();
            Intrinsics.checkNotNull(next);
            final String displayName = getDisplayName(next);
            boolean z = next.getTicketType() == ZootopiaTicketTypes.TICKET;
            String ticketAgeGroupName = next.getTicketAgeGroupName();
            Iterator<ZootopiaPartyMember> it6 = it5;
            if (ticketAgeGroupName != null) {
                StringBuilder sb = new StringBuilder();
                zootopiaPartyMember = next;
                sb.append(" - ");
                sb.append(ticketAgeGroupName);
                string = sb.toString();
                if (string == null) {
                }
                String ticketTypeName = zootopiaPartyMember.getTicketTypeName();
                str = (ticketTypeName != null ? ticketTypeName : "") + string;
                passImageUrl = zootopiaPartyMember.getPassImageUrl();
                vid = zootopiaPartyMember.getVid();
                if (listEmptyList.contains(vid)) {
                    Intrinsics.checkNotNull(vid2);
                    arrayList2.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$23(this.f$0, vid2, displayName);
                        }
                    }, getTag(ZootopiaMemberConflict.NOT_ENTERED_PARK), ""));
                } else if (listEmptyList2.contains(vid)) {
                    Intrinsics.checkNotNull(vid2);
                    Function0 function0 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$24(this.f$0, vid2, displayName);
                        }
                    };
                    ZootopiaMemberConflict zootopiaMemberConflict = ZootopiaMemberConflict.USED_TICKET_TODAY;
                    arrayList3.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function0, getTag(zootopiaMemberConflict), getHint(zootopiaMemberConflict)));
                } else if (listEmptyList3.contains(vid)) {
                    Intrinsics.checkNotNull(vid2);
                    Function0 function1 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$25(this.f$0, vid2, displayName);
                        }
                    };
                    ZootopiaMemberConflict zootopiaMemberConflict2 = ZootopiaMemberConflict.IN_BLACKLIST;
                    arrayList4.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function1, getTag(zootopiaMemberConflict2), getHint(zootopiaMemberConflict2)));
                } else if (listEmptyList4.contains(vid)) {
                    Intrinsics.checkNotNull(vid2);
                    Function0 function2 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$26(this.f$0, vid2, displayName);
                        }
                    };
                    ZootopiaMemberConflict zootopiaMemberConflict3 = ZootopiaMemberConflict.INVALID_TICKET;
                    arrayList5.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function2, getTag(zootopiaMemberConflict3), getHint(zootopiaMemberConflict3)));
                } else {
                    Intrinsics.checkNotNull(vid2);
                    arrayList.add(new ZootopiaTicketListItemModel.Normal(vid2, passImageUrl, displayName, z, true, str, false, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$27(this.f$0, vid2);
                        }
                    }, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$28(this.f$0, vid2, displayName);
                        }
                    }, zootopiaPartyMember));
                }
                it5 = it6;
            } else {
                zootopiaPartyMember = next;
            }
            string = "";
            String ticketTypeName2 = zootopiaPartyMember.getTicketTypeName();
            if (ticketTypeName2 != null) {
            }
            str = (ticketTypeName2 != null ? ticketTypeName2 : "") + string;
            passImageUrl = zootopiaPartyMember.getPassImageUrl();
            vid = zootopiaPartyMember.getVid();
            if (listEmptyList.contains(vid)) {
                Intrinsics.checkNotNull(vid2);
                arrayList2.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$23(this.f$0, vid2, displayName);
                    }
                }, getTag(ZootopiaMemberConflict.NOT_ENTERED_PARK), ""));
            } else if (listEmptyList2.contains(vid)) {
                Intrinsics.checkNotNull(vid2);
                Function0 function3 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$24(this.f$0, vid2, displayName);
                    }
                };
                ZootopiaMemberConflict zootopiaMemberConflict4 = ZootopiaMemberConflict.USED_TICKET_TODAY;
                arrayList3.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function3, getTag(zootopiaMemberConflict4), getHint(zootopiaMemberConflict4)));
            } else if (listEmptyList3.contains(vid)) {
                Intrinsics.checkNotNull(vid2);
                Function0 function4 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$25(this.f$0, vid2, displayName);
                    }
                };
                ZootopiaMemberConflict zootopiaMemberConflict5 = ZootopiaMemberConflict.IN_BLACKLIST;
                arrayList4.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function4, getTag(zootopiaMemberConflict5), getHint(zootopiaMemberConflict5)));
            } else if (listEmptyList4.contains(vid)) {
                Intrinsics.checkNotNull(vid2);
                Function0 function5 = new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$26(this.f$0, vid2, displayName);
                    }
                };
                ZootopiaMemberConflict zootopiaMemberConflict6 = ZootopiaMemberConflict.INVALID_TICKET;
                arrayList5.add(new ZootopiaTicketListItemModel.NotInPark(vid2, passImageUrl, displayName, z, str, function5, getTag(zootopiaMemberConflict6), getHint(zootopiaMemberConflict6)));
            } else {
                Intrinsics.checkNotNull(vid2);
                arrayList.add(new ZootopiaTicketListItemModel.Normal(vid2, passImageUrl, displayName, z, true, str, false, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$27(this.f$0, vid2);
                    }
                }, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$28(this.f$0, vid2, displayName);
                    }
                }, zootopiaPartyMember));
            }
            it5 = it6;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda20
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$29(this.f$0, (ZootopiaTicketListItemModel.Normal) obj2, (ZootopiaTicketListItemModel.Normal) obj3);
            }
        }), (Iterable) CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda21
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$30(this.f$0, (ZootopiaTicketListItemModel.NotInPark) obj2, (ZootopiaTicketListItemModel.NotInPark) obj3);
            }
        })), (Iterable) CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda22
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$31(this.f$0, (ZootopiaTicketListItemModel.NotInPark) obj2, (ZootopiaTicketListItemModel.NotInPark) obj3);
            }
        })), (Iterable) CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda23
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$32(this.f$0, (ZootopiaTicketListItemModel.NotInPark) obj2, (ZootopiaTicketListItemModel.NotInPark) obj3);
            }
        })), (Iterable) CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda14
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ZootopiaChooseTicketViewModel.toSHDRCreatePartyCardItem$lambda$33(this.f$0, (ZootopiaTicketListItemModel.NotInPark) obj2, (ZootopiaTicketListItemModel.NotInPark) obj3);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$23(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$24(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$25(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$26(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$27(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickItem(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$28(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        zootopiaChooseTicketViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$29(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaTicketListItemModel.Normal normal, ZootopiaTicketListItemModel.Normal normal2) {
        return zootopiaChooseTicketViewModel.compareCreatePartyGuestName(normal.getName(), normal2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$30(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaTicketListItemModel.NotInPark notInPark, ZootopiaTicketListItemModel.NotInPark notInPark2) {
        return zootopiaChooseTicketViewModel.compareCreatePartyGuestName(notInPark.getName(), notInPark2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$31(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaTicketListItemModel.NotInPark notInPark, ZootopiaTicketListItemModel.NotInPark notInPark2) {
        return zootopiaChooseTicketViewModel.compareCreatePartyGuestName(notInPark.getName(), notInPark2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$32(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaTicketListItemModel.NotInPark notInPark, ZootopiaTicketListItemModel.NotInPark notInPark2) {
        return zootopiaChooseTicketViewModel.compareCreatePartyGuestName(notInPark.getName(), notInPark2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$33(ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel, ZootopiaTicketListItemModel.NotInPark notInPark, ZootopiaTicketListItemModel.NotInPark notInPark2) {
        return zootopiaChooseTicketViewModel.compareCreatePartyGuestName(notInPark.getName(), notInPark2.getName());
    }

    private final void updateItemsWithSizeCheck(List<? extends ZootopiaTicketListItemModel> items) {
        ArrayList arrayList;
        List<ZootopiaTicketListItemModel.Normal> selectedItems = getSelectedItems(items);
        boolean z = selectedItems.size() != this._maxSelectSize;
        List<? extends ZootopiaTicketListItemModel> list = items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object objCopy$default : list) {
            if (!(objCopy$default instanceof ZootopiaTicketListItemModel.Normal) || selectedItems.contains(objCopy$default)) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                objCopy$default = ZootopiaTicketListItemModel.Normal.copy$default((ZootopiaTicketListItemModel.Normal) objCopy$default, null, null, null, false, z, null, false, null, null, null, 1007, null);
            }
            arrayList.add(objCopy$default);
            arrayList2 = arrayList;
            selectedItems = selectedItems;
        }
        this._selectedSize.setValue(Integer.valueOf(selectedItems.size()));
        this._ticketListData.setValue(arrayList2);
    }

    public final LiveData getActivateTicketResultLiveData() {
        return get_activateTicketResult();
    }

    public final ZootopiaTicketListItemModel.Normal getActivateTicketTrackData() {
        List<ZootopiaTicketListItemModel.Normal> selectedItems = getSelectedItems((List) this._ticketListData.getValue());
        if (selectedItems.isEmpty() || selectedItems.size() > 1) {
            return null;
        }
        return selectedItems.get(0);
    }

    public final LiveData getBindHintDialogLiveData() {
        return get_bindHintDialog();
    }

    public final LiveData getBindTicketLiveData() {
        return get_bindTicket();
    }

    public final LiveData getSelectedSizeLiveData() {
        return this._selectedSize;
    }

    public final LiveData getShowGuestPhotoLiveData() {
        return get_showGuestPhoto();
    }

    public final LiveData getTicketListLiveData() {
        return this._ticketListData;
    }

    public final void init() {
        loadDefaultData();
    }

    public final void onBackToCreateParty(boolean isShowLoading) {
        final String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0) {
            this._ticketListData.setValue(CollectionsKt.listOf((Object[]) new ZootopiaTicketListItemModel[]{this.linkTicketItem, this.noDataItem}));
        } else {
            executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.onBackToCreateParty$lambda$11(userSwid, (ZootopiaApi) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.onBackToCreateParty$lambda$15(this.f$0, (TicketListResponse) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.onBackToCreateParty$lambda$16(this.f$0, (Throwable) obj);
                }
            }, Boolean.valueOf(isShowLoading));
        }
    }

    public final void onClickBindHintDialog() {
        get_bindHintDialog().setValue(Unit.INSTANCE);
    }

    public final void onClickLinkTicket() {
        get_bindTicket().setValue(Unit.INSTANCE);
    }

    public final void onClickLinkTicketWithHintDialog() {
        if (!this._isScanFirstEntry) {
            onClickLinkTicket();
        } else {
            this._isScanFirstEntry = false;
            onClickBindHintDialog();
        }
    }

    public final void requestTicketList(boolean isShowLoading) {
        final String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.requestTicketList$lambda$5(userSwid, (ZootopiaApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.requestTicketList$lambda$6(this.f$0, (TicketListResponse) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketViewModel.requestTicketList$lambda$7(this.f$0, (Throwable) obj);
            }
        }, Boolean.valueOf(isShowLoading));
    }

    public final void sendActivateTicketRequest() {
        final String zid;
        List<ZootopiaTicketListItemModel.Normal> selectedItems = getSelectedItems((List) this._ticketListData.getValue());
        if (!selectedItems.isEmpty() && selectedItems.size() <= 1) {
            ZidInfo zidInfo = this.zidInfoManager.getZidInfo();
            if (zidInfo == null || (zid = zidInfo.getZid()) == null) {
                zid = "";
            }
            final String id = selectedItems.get(0).getId();
            if (id == null) {
                id = "";
            }
            String userSwid = this.authenticationManager.getUserSwid();
            final String str = userSwid != null ? userSwid : "";
            executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.sendActivateTicketRequest$lambda$8(this.f$0, str, zid, id, (ZootopiaApi) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.sendActivateTicketRequest$lambda$9(this.f$0, (ZootopiaActivateTicketResponse) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaChooseTicketViewModel.sendActivateTicketRequest$lambda$10((Throwable) obj);
                }
            }, Boolean.FALSE);
        }
    }
}
