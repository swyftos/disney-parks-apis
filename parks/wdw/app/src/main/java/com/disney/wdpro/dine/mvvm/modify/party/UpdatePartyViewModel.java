package com.disney.wdpro.dine.mvvm.modify.party;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyAddGuestDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ListSectionRecyclerModel;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDaModelNameComparator;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.modify.party.host.DineFriendManager;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator;
import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineItineraryCacheUtilKt;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.util.GuestOwnerComparator;
import com.disney.wdpro.dinecheckin.services.checkin.model.ListExtensionsKt;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001e\u001a\u00020\u001d2\u0014\u0010\u001c\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010%\u001a\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010-J\u001f\u00100\u001a\u00020\u001d2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0019H\u0002¢\u0006\u0004\b0\u0010\u001fJ!\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\b\b\u0002\u00101\u001a\u00020&H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001dH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u001e\u0010=\u001a\u00020\u001d2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0;H\u0082\b¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u00105J\u000f\u0010@\u001a\u00020\u001dH\u0002¢\u0006\u0004\b@\u00105J\u000f\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\bA\u00105J\u000f\u0010B\u001a\u00020\u001dH\u0002¢\u0006\u0004\bB\u00105J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00020D0CH\u0000¢\u0006\u0004\bE\u0010FJ\u001d\u0010J\u001a\u00020\u001d2\u0006\u0010H\u001a\u0002062\u0006\u0010I\u001a\u000206¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u00020\u001d2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020!H\u0016¢\u0006\u0004\bP\u0010-J\u000f\u0010Q\u001a\u00020\u001dH\u0016¢\u0006\u0004\bQ\u00105J\u000f\u0010S\u001a\u00020\u001dH\u0000¢\u0006\u0004\bR\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010XR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010YR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010ZR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010[R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R(\u0010b\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\bb\u0010c\u0012\u0004\bh\u00105\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u0002080l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u0002080l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010nR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001b0l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010nR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010tR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR&\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00190C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010xR \u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00190C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010z¨\u0006}"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;", "updatePartyNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;", "resourceWrapper", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/dine/mvvm/modify/party/host/DineFriendManager;", "dineFriendManagerOptional", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "avatarUtil", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "itineraryCacheManager", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "cbCommerceDineDetailManager", "<init>", "(Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;Lcom/google/common/base/p;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;)V", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "responseEvent", "", "onFetchedFriends", "(Lcom/disney/wdpro/commons/t;)V", "friends", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "buildFamilyAndFriendsModel", "(Ljava/util/List;)Ljava/util/List;", "buildPartyMembers", "guest", "", "isReservationOwner", "(Lcom/disney/wdpro/service/model/itinerary/Guest;)Z", "addGuidToExistingGuest", "(Ljava/util/List;Lcom/disney/wdpro/service/model/itinerary/Guest;)Lcom/disney/wdpro/service/model/itinerary/Guest;", "model", "onRemoveGuestFromParty", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;)V", "onAddGuestToParty", "response", "onUpdatePartyResponse", "addFakeXid", "getGuestsFromSection", "(Z)Ljava/util/List;", "updateDiningPartySectionTitle", "()V", "", "diningPartySectionSize", "", "getAvailablePositionsString", "(I)Ljava/lang/String;", "Lkotlin/Function0;", "block", "ifPartyFull", "(Lkotlin/jvm/functions/Function0;)V", "fadeFriends", "enableFriends", "checkToShowSaveButton", "updateUi", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyState;", "getScreenStateLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getScreenStateLiveData", "requestCode", "resultCode", "onActivityResult", "(II)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "fetchFamilyAndFriends", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "onParticipantClicked", "onAddGuestClicked", "saveParty$dine_ui_release", CBDineDetailConstants.SAVE_PARTY, "Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;", "Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "Landroidx/lifecycle/p0;", "screenStateLiveData", "Landroidx/lifecycle/p0;", "dineFriendManager", "Lcom/disney/wdpro/dine/mvvm/modify/party/host/DineFriendManager;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "partyModelWrapper", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "getPartyModelWrapper$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "setPartyModelWrapper$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;)V", "getPartyModelWrapper$dine_ui_release$annotations", "Lcom/disney/wdpro/dine/util/GuestOwnerComparator;", "guestOwnerComparator", "Lcom/disney/wdpro/dine/util/GuestOwnerComparator;", "", "originalPartyIds", "Ljava/util/List;", "currentPartyIds", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDaModelNameComparator;", "participantDaNameComparator", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDaModelNameComparator;", "guestsList", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "Landroidx/lifecycle/r0;", "Ljava/lang/Void;", "requestFetchFriendsLiveData", "Landroidx/lifecycle/r0;", "fetchFriendsLiveData", "Landroidx/lifecycle/m0;", "requestUpdatePartyLiveData", "updatePartyLiveData", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdatePartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePartyViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n319#1,4:345\n319#1,4:366\n319#1,4:370\n777#2:349\n873#2,2:350\n1586#2:352\n1661#2,3:353\n777#2:356\n873#2,2:357\n1586#2:359\n1661#2,3:360\n296#2,2:364\n1586#2:374\n1661#2,3:375\n1#3:363\n*S KotlinDebug\n*F\n+ 1 UpdatePartyViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel\n*L\n144#1:345,4\n236#1:366,4\n253#1:370,4\n153#1:349\n153#1:350,2\n155#1:352\n155#1:353,3\n170#1:356\n170#1:357,2\n172#1:359\n172#1:360,3\n192#1:364,2\n284#1:374\n284#1:375,3\n*E\n"})
public final class UpdatePartyViewModel extends r1 implements DiningPartyAddGuestDA.ActionListener, ParticipantDA.ActionListener {

    @NotNull
    private final AvatarUtil avatarUtil;

    @NotNull
    private final CBCommerceDineDetailManager cbCommerceDineDetailManager;

    @NotNull
    private final List<String> currentPartyIds;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @Nullable
    private final DineFriendManager dineFriendManager;
    private DiningItem diningItem;

    @NotNull
    private final m0<t<List<Guest>>> fetchFriendsLiveData;

    @NotNull
    private final GuestOwnerComparator guestOwnerComparator;

    @NotNull
    private List<Guest> guestsList;

    @NotNull
    private final DineItineraryCacheManager itineraryCacheManager;

    @NotNull
    private final List<String> originalPartyIds;

    @NotNull
    private final ParticipantDaModelNameComparator participantDaNameComparator;
    public UpdatePartyRecyclerModelWrapper partyModelWrapper;

    @NotNull
    private final r0<Void> requestFetchFriendsLiveData;

    @NotNull
    private final r0<Void> requestUpdatePartyLiveData;

    @NotNull
    private final UpdatePartyResourceWrapper resourceWrapper;

    @NotNull
    private final p0<UpdatePartyState> screenStateLiveData;

    @NotNull
    private final m0<t<Boolean>> updatePartyLiveData;

    @NotNull
    private final UpdatePartyNavigator updatePartyNavigator;

    @Inject
    public UpdatePartyViewModel(@NotNull UpdatePartyNavigator updatePartyNavigator, @NotNull UpdatePartyResourceWrapper updatePartyResourceWrapper, @NotNull p<DineFriendManager> pVar, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull AvatarUtil avatarUtil, @NotNull DineBookingManager dineBookingManager, @NotNull DineItineraryCacheManager dineItineraryCacheManager, @NotNull DineCrashHelper dineCrashHelper, @NotNull CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        Intrinsics.checkNotNullParameter(updatePartyNavigator, "updatePartyNavigator");
        Intrinsics.checkNotNullParameter(updatePartyResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(pVar, "dineFriendManagerOptional");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(avatarUtil, "avatarUtil");
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(dineItineraryCacheManager, "itineraryCacheManager");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(cBCommerceDineDetailManager, "cbCommerceDineDetailManager");
        this.updatePartyNavigator = updatePartyNavigator;
        this.resourceWrapper = updatePartyResourceWrapper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.avatarUtil = avatarUtil;
        this.dineBookingManager = dineBookingManager;
        this.itineraryCacheManager = dineItineraryCacheManager;
        this.dineCrashHelper = dineCrashHelper;
        this.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
        p0<UpdatePartyState> p0Var = new p0<>();
        this.screenStateLiveData = p0Var;
        this.dineFriendManager = pVar.d() ? (DineFriendManager) pVar.c() : null;
        this.guestOwnerComparator = new GuestOwnerComparator();
        this.originalPartyIds = new ArrayList();
        this.currentPartyIds = new ArrayList();
        this.participantDaNameComparator = new ParticipantDaModelNameComparator();
        this.guestsList = new ArrayList();
        r0<Void> r0Var = new r0<>();
        this.requestFetchFriendsLiveData = r0Var;
        m0<t<List<Guest>>> m0VarC = k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.party.e
            public final Object invoke(Object obj) {
                return UpdatePartyViewModel.fetchFriendsLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.fetchFriendsLiveData = m0VarC;
        r0<Void> r0Var2 = new r0<>();
        this.requestUpdatePartyLiveData = r0Var2;
        m0<t<Boolean>> m0VarC2 = k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.party.f
            public final Object invoke(Object obj) {
                return UpdatePartyViewModel.updatePartyLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.updatePartyLiveData = m0VarC2;
        p0Var.addSource(m0VarC, new UpdatePartyViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.party.g
            public final Object invoke(Object obj) {
                return UpdatePartyViewModel._init_$lambda$0(this.a, (t) obj);
            }
        }));
        p0Var.addSource(m0VarC2, new UpdatePartyViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.party.h
            public final Object invoke(Object obj) {
                return UpdatePartyViewModel._init_$lambda$1(this.a, (t) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(UpdatePartyViewModel updatePartyViewModel, t tVar) {
        updatePartyViewModel.onFetchedFriends(tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(UpdatePartyViewModel updatePartyViewModel, t tVar) {
        updatePartyViewModel.onUpdatePartyResponse(tVar);
        return Unit.INSTANCE;
    }

    private final Guest addGuidToExistingGuest(List<? extends Guest> friends, Guest guest) {
        Object next;
        String guid = null;
        if (friends != null) {
            Iterator<T> it = friends.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(guest.getXid(), ((Guest) next).getXid()));
            Guest guest2 = (Guest) next;
            if (guest2 != null) {
                guid = guest2.getGuid();
            }
        }
        Guest.Builder builderSwid = new Guest.Builder().roles(guest.getRoles()).ageGroup(guest.getAgeGroup()).redemptionsAllowed(guest.getRedemptionsAllowed()).redemptionsRemaining(guest.getRedemptionsRemaining()).profileHref(guest.getProfileHref()).xid(guest.getXid()).swid(guest.getSwid());
        if (guid == null) {
            guid = guest.getGuid();
        }
        Guest guestBuild = builderSwid.guid(guid).firstName(guest.getFirstName()).lastName(guest.getLastName()).avatarId(guest.getAvatarId()).relationships(guest.getRelationships()).guestId(guest.getGuestId()).orderId(guest.getOrderId()).groupId(guest.getGroupId()).accessClassification(guest.getAccessClassification()).groupClassification(guest.getGroupClassification()).groupClassificationDescription(guest.getGroupClassificationDescription()).age(guest.getAge()).guestIdentifiers(guest.getGuestIdentifiers()).guestEmails(guest.getEmails()).guestPhones(guest.getPhones()).guestType(guest.getGuestType()).avatar(guest.getAvatar()).build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }

    private final List<ParticipantDA.Model> buildFamilyAndFriendsModel(List<? extends Guest> friends) {
        if (friends == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : friends) {
            if (!this.originalPartyIds.contains(((Guest) obj).getXid())) {
                arrayList.add(obj);
            }
        }
        List<Guest> listSortedWith = CollectionsKt.sortedWith(arrayList, this.guestOwnerComparator);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Guest guest : listSortedWith) {
            String str = guest.getFirstName() + APCommerceConstants.BLANK_SPACE + guest.getLastName();
            Avatar avatar = guest.getAvatar();
            arrayList2.add(new ParticipantDA.Model(str, avatar != null ? avatar.getMediaUrlForKey(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey()) : null, false, false, guest, 8, null));
        }
        return CollectionsKt.toMutableList(arrayList2);
    }

    private final List<ParticipantDA.Model> buildPartyMembers(List<? extends Guest> friends) {
        String xid;
        ItineraryItem itineraryItem = this.diningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        List guests = itineraryItem.getGuests();
        if (guests == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            Guest guest = (Guest) obj;
            if (guest != null && (xid = guest.getXid()) != null && xid.length() != 0 && !Intrinsics.areEqual(guest.getGuestType(), DineGuestType.TRANSACTIONAL.getTypeName())) {
                arrayList.add(obj);
            }
        }
        List<Guest> listSortedWith = CollectionsKt.sortedWith(arrayList, this.guestOwnerComparator);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Guest guest2 : listSortedWith) {
            List<String> list = this.originalPartyIds;
            String xid2 = guest2.getXid();
            Intrinsics.checkNotNullExpressionValue(xid2, "getXid(...)");
            list.add(xid2);
            List<String> list2 = this.currentPartyIds;
            String xid3 = guest2.getXid();
            Intrinsics.checkNotNullExpressionValue(xid3, "getXid(...)");
            list2.add(xid3);
            String str = guest2.getFirstName() + APCommerceConstants.BLANK_SPACE + guest2.getLastName();
            com.disney.wdpro.facility.model.Avatar avatarRetrieveAvatar = this.avatarUtil.retrieveAvatar(guest2.getAvatarId());
            String imageAvatar = avatarRetrieveAvatar != null ? avatarRetrieveAvatar.getImageAvatar() : null;
            Intrinsics.checkNotNull(guest2);
            arrayList2.add(new ParticipantDA.Model(str, imageAvatar, true, !isReservationOwner(guest2), addGuidToExistingGuest(friends, guest2)));
        }
        return CollectionsKt.toMutableList(arrayList2);
    }

    private final void checkToShowSaveButton() {
        if (ListExtensionsKt.containsOnly(this.currentPartyIds, this.originalPartyIds)) {
            this.screenStateLiveData.setValue(UpdatePartyState.HideSaveButton.INSTANCE);
        } else {
            this.screenStateLiveData.setValue(UpdatePartyState.ShowSaveButton.INSTANCE);
        }
    }

    private final void enableFriends() {
        this.screenStateLiveData.setValue(UpdatePartyState.EnableFriends.INSTANCE);
    }

    private final void fadeFriends() {
        this.screenStateLiveData.setValue(new UpdatePartyState.FadeFriends(getPartyModelWrapper$dine_ui_release().listOfItemsToExcludeFromFade()));
    }

    public static /* synthetic */ void fetchFamilyAndFriends$default(UpdatePartyViewModel updatePartyViewModel, DiningItem diningItem, int i, Object obj) {
        if ((i & 1) != 0) {
            diningItem = null;
        }
        updatePartyViewModel.fetchFamilyAndFriends(diningItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchFriendsLiveData$lambda$0(UpdatePartyViewModel updatePartyViewModel, Void r1) {
        DineFriendManager dineFriendManager = updatePartyViewModel.dineFriendManager;
        return new com.disney.wdpro.commons.livedata.a(dineFriendManager != null ? dineFriendManager.getFamilyAndFriendsAsGuests() : null);
    }

    private final String getAvailablePositionsString(int diningPartySectionSize) {
        ItineraryItem itineraryItem = this.diningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        int numberOfGuests = itineraryItem.getPartyMix().getNumberOfGuests() - diningPartySectionSize;
        if (numberOfGuests == 0) {
            return this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.PARTY_FULL);
        }
        return numberOfGuests == 1 ? this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.SELECT_UP_TO_ONE_GUEST) : StringsKt.replace$default(this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.SELECT_UP_TO_MULTIPLE_GUESTS), "[count]", String.valueOf(numberOfGuests), false, 4, (Object) null);
    }

    private final List<Guest> getGuestsFromSection(boolean addFakeXid) {
        Guest guest;
        List items = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        List list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            guest = null;
            if (!it.hasNext()) {
                break;
            }
            com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) it.next();
            ParticipantDA.Model model = gVar instanceof ParticipantDA.Model ? (ParticipantDA.Model) gVar : null;
            if (model != null) {
                guest = model.getGuest();
            }
            arrayList.add(guest);
        }
        List<Guest> mutableList = CollectionsKt.toMutableList(arrayList);
        Guest guest2 = this.diningItem;
        if (guest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
        } else {
            guest = guest2;
        }
        int numberOfGuests = guest.getPartyMix().getNumberOfGuests();
        int size = numberOfGuests - mutableList.size();
        if (size > 0) {
            List listCreateFakeGuestListForUpdateParty = DineUtils.createFakeGuestListForUpdateParty(size, numberOfGuests, addFakeXid);
            Intrinsics.checkNotNullExpressionValue(listCreateFakeGuestListForUpdateParty, "createFakeGuestListForUpdateParty(...)");
            mutableList.addAll(listCreateFakeGuestListForUpdateParty);
        }
        return mutableList;
    }

    static /* synthetic */ List getGuestsFromSection$default(UpdatePartyViewModel updatePartyViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return updatePartyViewModel.getGuestsFromSection(z);
    }

    public static /* synthetic */ void getPartyModelWrapper$dine_ui_release$annotations() {
    }

    private final void ifPartyFull(Function0<Unit> block) {
        int size = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size();
        ItineraryItem itineraryItem = this.diningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        if (size == itineraryItem.getPartyMix().getNumberOfGuests()) {
            block.invoke();
        }
    }

    private final boolean isReservationOwner(Guest guest) {
        ItineraryItem itineraryItem = this.diningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        return Intrinsics.areEqual(itineraryItem.getOwnerId(), guest.getXid()) || guest.isOwner();
    }

    private final void onAddGuestToParty(ParticipantDA.Model model) {
        int size = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size();
        ItineraryItem itineraryItem = this.diningItem;
        ItineraryItem itineraryItem2 = null;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        PartyMix partyMix = itineraryItem.getPartyMix();
        if (size <= (partyMix != null ? partyMix.getNumberOfGuests() - 1 : 1)) {
            model.setChecked(true);
            int iMoveModelToParty = getPartyModelWrapper$dine_ui_release().moveModelToParty(model);
            List<String> list = this.currentPartyIds;
            String xid = model.getGuest().getXid();
            Intrinsics.checkNotNullExpressionValue(xid, "getXid(...)");
            list.add(xid);
            updateUi();
            this.screenStateLiveData.setValue(new UpdatePartyState.UpdateParty(model, iMoveModelToParty));
            int size2 = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size();
            ItineraryItem itineraryItem3 = this.diningItem;
            if (itineraryItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            } else {
                itineraryItem2 = itineraryItem3;
            }
            if (size2 == itineraryItem2.getPartyMix().getNumberOfGuests()) {
                fadeFriends();
            }
        }
    }

    private final void onFetchedFriends(t<List<Guest>> responseEvent) {
        this.screenStateLiveData.setValue(UpdatePartyState.HideLoader.INSTANCE);
        if (responseEvent != null) {
            if (responseEvent.isSuccess()) {
                Object payload = responseEvent.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                this.guestsList = CollectionsKt.toMutableList((Collection) payload);
                Object payload2 = responseEvent.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
                List<ParticipantDA.Model> listBuildPartyMembers = buildPartyMembers((List) payload2);
                String updatePartyString = this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.DINING_PARTY);
                ItineraryItem itineraryItem = this.diningItem;
                ItineraryItem itineraryItem2 = null;
                if (itineraryItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diningItem");
                    itineraryItem = null;
                }
                PartyMix partyMix = itineraryItem.getPartyMix();
                setPartyModelWrapper$dine_ui_release(new UpdatePartyRecyclerModelWrapper(new ListSectionRecyclerModel(DineAdapterConstants.UPDATE_PARTY_DINING_PARTY_SECTION, StringsKt.replace$default(updatePartyString, "[total]", String.valueOf(partyMix != null ? partyMix.getNumberOfGuests() : 1), false, 4, (Object) null), getAvailablePositionsString(listBuildPartyMembers.size()), this.participantDaNameComparator, listBuildPartyMembers), new HorizontalGrayLineDA.Model(0, 0, Integer.valueOf((int) this.resourceWrapper.getMarginNormal()), Integer.valueOf((int) this.resourceWrapper.getMarginNormal())), new ListSectionRecyclerModel(DineAdapterConstants.UPDATE_PARTY_FAMILY_AND_FRIENDS_SECTION, this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.FNF_TITLE), null, this.participantDaNameComparator, buildFamilyAndFriendsModel((List) responseEvent.getPayload()), 4, null), new DiningPartyAddGuestDA.Model(this.cbCommerceDineDetailManager.getUpdatePartyString(CBDineDetailConstants.ADD_A_GUEST))));
                this.screenStateLiveData.setValue(new UpdatePartyState.DisplayParty(getPartyModelWrapper$dine_ui_release()));
                int size = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size();
                ItineraryItem itineraryItem3 = this.diningItem;
                if (itineraryItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diningItem");
                } else {
                    itineraryItem2 = itineraryItem3;
                }
                if (size == itineraryItem2.getPartyMix().getNumberOfGuests()) {
                    fadeFriends();
                    return;
                }
                return;
            }
        }
        this.screenStateLiveData.setValue(UpdatePartyState.DisplayLoadFriendsErrorBanner.INSTANCE);
    }

    private final void onRemoveGuestFromParty(ParticipantDA.Model model) {
        int size = getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size();
        ItineraryItem itineraryItem = this.diningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            itineraryItem = null;
        }
        if (size == itineraryItem.getPartyMix().getNumberOfGuests()) {
            enableFriends();
        }
        model.setChecked(false);
        int iMoveModelToFamilyAndFriends = getPartyModelWrapper$dine_ui_release().moveModelToFamilyAndFriends(model);
        this.currentPartyIds.remove(model.getGuest().getXid());
        updateUi();
        this.screenStateLiveData.setValue(new UpdatePartyState.UpdateParty(model, iMoveModelToFamilyAndFriends));
    }

    private final void onUpdatePartyResponse(t<Boolean> response) {
        this.screenStateLiveData.setValue(UpdatePartyState.HideUpdatePartyLoader.INSTANCE);
        ItineraryItem itineraryItem = null;
        if (response == null || !response.isSuccess()) {
            this.dineCrashHelper.recordSubmitOrderAddParticipantsErrorEvent(response != null ? response.getThrowable() : null, true, "onUpdatePartyResponse", "UpdatePartyViewModel");
            this.screenStateLiveData.setValue(UpdatePartyState.DisplayUpdatePartyErrorBanner.INSTANCE);
            return;
        }
        DiningItem diningItem = this.diningItem;
        if (diningItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            diningItem = null;
        }
        DiningItem diningItemUpdatePartyInDiningItem = DineItineraryCacheUtilKt.updatePartyInDiningItem(diningItem, getGuestsFromSection(true));
        DineItineraryCacheManager dineItineraryCacheManager = this.itineraryCacheManager;
        ItineraryItem itineraryItem2 = this.diningItem;
        if (itineraryItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
        } else {
            itineraryItem = itineraryItem2;
        }
        dineItineraryCacheManager.updateItineraryItem(itineraryItem, diningItemUpdatePartyInDiningItem);
        this.updatePartyNavigator.dismiss(diningItemUpdatePartyInDiningItem);
    }

    private final void updateDiningPartySectionTitle() {
        com.disney.wdpro.support.section.e<com.disney.wdpro.commons.adapter.g> diningPartySection = getPartyModelWrapper$dine_ui_release().getDiningPartySection();
        Intrinsics.checkNotNull(diningPartySection, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.modify.party.adapter.ListSectionRecyclerModel");
        ((ListSectionRecyclerModel) diningPartySection).setSubTitle(getAvailablePositionsString(getPartyModelWrapper$dine_ui_release().getDiningPartySection().getItems().size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 updatePartyLiveData$lambda$0(UpdatePartyViewModel updatePartyViewModel, Void r6) {
        DineBookingManager dineBookingManager = updatePartyViewModel.dineBookingManager;
        DiningItem diningItem = updatePartyViewModel.diningItem;
        if (diningItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            diningItem = null;
        }
        return new com.disney.wdpro.commons.livedata.a(dineBookingManager.updatePartyGuestsAsync(diningItem.getConfirmationNumber(), getGuestsFromSection$default(updatePartyViewModel, false, 1, null)));
    }

    private final void updateUi() {
        updateDiningPartySectionTitle();
        checkToShowSaveButton();
    }

    public final void fetchFamilyAndFriends(@Nullable DiningItem diningItem) {
        if (diningItem != null) {
            this.diningItem = diningItem;
        }
        this.dineAnalyticsHelper.trackStateUpdateParty();
        this.screenStateLiveData.setValue(UpdatePartyState.DisplayLoader.INSTANCE);
        if (this.dineFriendManager != null) {
            this.requestFetchFriendsLiveData.setValue((Object) null);
        }
    }

    @NotNull
    public final UpdatePartyRecyclerModelWrapper getPartyModelWrapper$dine_ui_release() {
        UpdatePartyRecyclerModelWrapper updatePartyRecyclerModelWrapper = this.partyModelWrapper;
        if (updatePartyRecyclerModelWrapper != null) {
            return updatePartyRecyclerModelWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partyModelWrapper");
        return null;
    }

    @NotNull
    public final m0<UpdatePartyState> getScreenStateLiveData$dine_ui_release() {
        return this.screenStateLiveData;
    }

    public final void onActivityResult(int requestCode, int resultCode) {
        if (requestCode == 600 && resultCode == -1) {
            fetchFamilyAndFriends$default(this, null, 1, null);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyAddGuestDA.ActionListener
    public void onAddGuestClicked() {
        UpdatePartyNavigator updatePartyNavigator = this.updatePartyNavigator;
        DineFriendManager dineFriendManager = this.dineFriendManager;
        updatePartyNavigator.toAddNewGuest(dineFriendManager != null ? dineFriendManager.transformGuestsIntoUIPerson(this.guestsList) : null);
        this.dineAnalyticsHelper.trackStateUpdateParty();
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA.ActionListener
    public void onParticipantClicked(@NotNull ParticipantDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isEnabled()) {
            if (model.isChecked()) {
                onRemoveGuestFromParty(model);
            } else {
                onAddGuestToParty(model);
            }
        }
    }

    public final void saveParty$dine_ui_release() {
        this.screenStateLiveData.setValue(UpdatePartyState.DisplayUpdatePartyLoader.INSTANCE);
        this.requestUpdatePartyLiveData.setValue((Object) null);
        this.dineAnalyticsHelper.trackActionSaveParty();
    }

    public final void setPartyModelWrapper$dine_ui_release(@NotNull UpdatePartyRecyclerModelWrapper updatePartyRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(updatePartyRecyclerModelWrapper, "<set-?>");
        this.partyModelWrapper = updatePartyRecyclerModelWrapper;
    }
}
