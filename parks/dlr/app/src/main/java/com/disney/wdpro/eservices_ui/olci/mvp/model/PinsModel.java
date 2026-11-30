package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ChargeAccountDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManager;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.PinsFragment;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 D2\u00020\u0001:\u0001DB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u001b\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0016J\u0016\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0016\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0010H\u0012J\u0016\u0010\"\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0016\u0010#\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u000b2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u000bH\u0012J\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0012J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0012J\u001e\u0010-\u001a\u00020.2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010/\u001a\u00020\u0014H\u0016J\u0010\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0012H\u0016J\u0010\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000bH\u0016J\u0016\u00103\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0012J\u0012\u00104\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J4\u00105\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0016\u00106\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f07H\u0016J\u001e\u00108\u001a\u00020.2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u00109\u001a\u00020\u0014H\u0016J\"\u0010:\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010&2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bH\u0016J*\u0010;\u001a\u00020.2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010<\u001a\u0004\u0018\u00010\fH\u0016J*\u0010=\u001a\u00020.2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010<\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010>\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010?\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010@\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\"\u0010A\u001a\u00020.2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/PinsModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "avatarManager", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;)V", "blackList", "", "", "code", "establishedGuests", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "guestPositionsToBeUpdated", "", "doPinsMatch", "", "pin", "confirmPin", "isSequential", "text", "isRepeatingNumber", "password", "isValidLength", "validateFormData", "pinItems", "validateSaveButton", "pinItemsList", "pinItemFieldsHaveNoErrors", "item", "isUsingSamePinForEveryone", "getGuestsWithoutAPinCount", "getPinItems", "activity", "Landroid/app/Activity;", "getOrderedList", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", ParkReservationModuleDTO.GUESTS_KEY, "showCheckBoxForLoggedUser", "pinInnerItems", "addLastPinStatus", "updateGuestsType", "", "checked", "shouldEditPin", "position", "getGuestPositionsToBeUpdated", "containsGuestHeader", "fetchGuestsAvatars", "setGuestsAvatars", "avatarMap", "Ljava/util/HashMap;", "updateUseForEveryoneStatus", "useForEveryone", "savePins", "updatePin", "pinText", "updateConfirmPin", "trackPinsBackButton", "trackPinsDismissButton", "trackStatePinsScreen", "trackPinsSaveButton", "usePinForEveryone", "guestsWithoutAPinCount", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPinsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/PinsModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1869#2,2:302\n1869#2,2:304\n1869#2,2:306\n774#2:308\n865#2,2:309\n1869#2,2:311\n1869#2,2:313\n1869#2,2:315\n1869#2,2:317\n1869#2,2:319\n1869#2,2:321\n1869#2,2:323\n1869#2,2:325\n1869#2,2:327\n*S KotlinDebug\n*F\n+ 1 PinsModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/PinsModel\n*L\n53#1:302,2\n63#1:304,2\n83#1:306,2\n92#1:308\n92#1:309,2\n104#1:311,2\n142#1:313,2\n157#1:315,2\n173#1:317,2\n202#1:319,2\n219#1:321,2\n226#1:323,2\n245#1:325,2\n256#1:327,2\n*E\n"})
public class PinsModel extends OlciModel {

    @NotNull
    public static final String ORDERED_NUMBERS_ASC = "0123456789";

    @NotNull
    public static final String ORDERED_NUMBERS_DESC = "9876543210";
    public static final int PIN_DIGITS = 4;

    @NotNull
    private final OlciAnalyticsUtils analyticsUtils;

    @NotNull
    private final AvatarManager avatarManager;

    @NotNull
    private final List<String> blackList;

    @NotNull
    private final List<String> code;

    @NotNull
    private final List<PinInnerItem> establishedGuests;

    @NotNull
    private final List<Integer> guestPositionsToBeUpdated;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PinsModel(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull AvatarManager avatarManager, @NotNull OlciAnalyticsUtils olciAnalyticsUtils) {
        super(profileUserInfoManager, olciAnalyticsUtils);
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(avatarManager, "avatarManager");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        this.profileUserInfoManager = profileUserInfoManager;
        this.avatarManager = avatarManager;
        this.analyticsUtils = olciAnalyticsUtils;
        this.blackList = CollectionsKt.listOf(new String[]{"7890", "8901", "9012", "0987", "1098", "2109"});
        this.code = CollectionsKt.listOf(new String[]{"1111", "2222", "3333", "4444", "5555", "6666", "7777", "8888", "9999", "0000"});
        this.establishedGuests = new ArrayList();
        this.guestPositionsToBeUpdated = new ArrayList();
    }

    private List<PinInnerItem> addLastPinStatus(List<PinInnerItem> pinItems) {
        pinItems.get(pinItems.size() - 1).setLastItem(true);
        return pinItems;
    }

    private boolean containsGuestHeader(List<PinInnerItem> pinItems) {
        Iterator<T> it = pinItems.iterator();
        while (it.hasNext()) {
            if (((PinInnerItem) it.next()).getType() == 44) {
                return true;
            }
        }
        return false;
    }

    private List<AccountDetailGuest> getOrderedList(List<? extends AccountDetailGuest> guests) {
        ArrayList arrayList = new ArrayList();
        if (guests != null) {
            for (AccountDetailGuest accountDetailGuest : guests) {
                String swid = this.profileUserInfoManager.getSwid();
                if (swid == null || !Intrinsics.areEqual(swid, getGuestIdentifier(accountDetailGuest.getExternalReference()))) {
                    arrayList.add(accountDetailGuest);
                } else {
                    arrayList.add(0, accountDetailGuest);
                }
            }
        }
        return arrayList;
    }

    private boolean pinItemFieldsHaveNoErrors(PinInnerItem item) {
        String confirmPinField;
        String pinField = item.getPinField();
        return (pinField == null || pinField.length() == 0 || (confirmPinField = item.getConfirmPinField()) == null || confirmPinField.length() == 0 || !isValidLength(item.getPinField()) || !isValidLength(item.getConfirmPinField()) || isRepeatingNumber(item.getPinField()) || isRepeatingNumber(item.getConfirmPinField()) || isSequential(item.getPinField()) || isSequential(item.getConfirmPinField()) || !doPinsMatch(item.getPinField(), item.getConfirmPinField())) ? false : true;
    }

    private List<PinInnerItem> showCheckBoxForLoggedUser(List<PinInnerItem> pinInnerItems) {
        for (PinInnerItem pinInnerItem : pinInnerItems) {
            if (pinInnerItem.getIsLoggedUser()) {
                pinInnerItem.setShowCheckbox(true);
                break;
            }
        }
        return pinInnerItems;
    }

    public boolean doPinsMatch(@Nullable String pin, @Nullable String confirmPin) {
        return Intrinsics.areEqual(pin, confirmPin);
    }

    public void fetchGuestsAvatars(@Nullable Activity activity) {
        this.avatarManager.getGuestsAvatars(getRoomCheckInDetails(activity));
    }

    @NotNull
    public List<Integer> getGuestPositionsToBeUpdated() {
        return this.guestPositionsToBeUpdated;
    }

    public int getGuestsWithoutAPinCount(@NotNull List<PinInnerItem> pinItemsList) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : pinItemsList) {
            PinInnerItem pinInnerItem = (PinInnerItem) obj;
            if (pinInnerItem.isPinSection() && pinInnerItem.getRequiresPin()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @NotNull
    public List<PinInnerItem> getPinItems(@Nullable Activity activity) {
        ChargeAccountDetails chargeAccountDetails;
        ArrayList arrayList = new ArrayList();
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (!hasGuests(roomCheckInDetails)) {
            return arrayList;
        }
        boolean z = false;
        int i = 1;
        for (AccountDetailGuest accountDetailGuest : getOrderedList((roomCheckInDetails == null || (chargeAccountDetails = roomCheckInDetails.getChargeAccountDetails()) == null) ? null : chargeAccountDetails.getGuests())) {
            if (isTwoOrOlder(roomCheckInDetails, accountDetailGuest.getExternalReference())) {
                String swid = this.profileUserInfoManager.getSwid();
                boolean z2 = swid != null && Intrinsics.areEqual(swid, getGuestIdentifier(accountDetailGuest.getExternalReference()));
                if (z2) {
                    arrayList.add(new PinInnerItem(33));
                } else if (!containsGuestHeader(arrayList)) {
                    arrayList.add(new PinInnerItem(44));
                }
                Boolean isPinAvailable = accountDetailGuest.getIsPinAvailable();
                Intrinsics.checkNotNull(isPinAvailable);
                boolean zBooleanValue = isPinAvailable.booleanValue();
                z = z;
                z = z;
                z = z;
                if (!zBooleanValue && !z2 && !z) {
                    z = true;
                }
                PinInnerItem loggedUser = new PinInnerItem(zBooleanValue ? 1 : 0).setGuestId(getGuestIdentifier(accountDetailGuest.getExternalReference())).setLoggedUser(z2);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s %s", Arrays.copyOf(new Object[]{accountDetailGuest.getFirstName(), accountDetailGuest.getLastName()}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(loggedUser.setName(str).setTravelPartyCount(i).setRequiresPin(!zBooleanValue));
                i++;
            }
        }
        return !arrayList.isEmpty() ? addLastPinStatus(arrayList) : z ? showCheckBoxForLoggedUser(arrayList) : arrayList;
    }

    public boolean isRepeatingNumber(@Nullable String password) {
        return CollectionsKt.contains(this.code, password);
    }

    public boolean isSequential(@Nullable String text) {
        return text != null && isValidLength(text) && (StringsKt.contains$default("0123456789", text, false, 2, (Object) null) || StringsKt.contains$default("9876543210", text, false, 2, (Object) null) || this.blackList.contains(text));
    }

    public boolean isUsingSamePinForEveryone(@NotNull List<PinInnerItem> pinItemsList) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        Iterator<T> it = pinItemsList.iterator();
        while (it.hasNext()) {
            if (((PinInnerItem) it.next()).getIsUsePinForEveryone()) {
                return true;
            }
        }
        return false;
    }

    public boolean isValidLength(@Nullable String text) {
        return text != null && text.length() == 4;
    }

    public void savePins(@Nullable Activity activity, @Nullable List<PinInnerItem> pinItemsList) {
        getCheckInData(activity).setPins(pinItemsList != null ? new Pin.PinBuilder().build(pinItemsList) : null);
    }

    @NotNull
    public List<PinInnerItem> setGuestsAvatars(@NotNull List<PinInnerItem> pinItemsList, @NotNull HashMap<String, String> avatarMap) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        Intrinsics.checkNotNullParameter(avatarMap, "avatarMap");
        for (PinInnerItem pinInnerItem : pinItemsList) {
            pinInnerItem.setProfilePictureUrl(avatarMap.get(pinInnerItem.getGuestId()));
        }
        return pinItemsList;
    }

    public boolean shouldEditPin(int position) {
        return this.guestPositionsToBeUpdated.contains(Integer.valueOf(position));
    }

    public void trackPinsBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackPinsBackButton(getAnalyticsData(activity));
    }

    public void trackPinsDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackPinsDismissButton(getAnalyticsData(activity));
    }

    public void trackPinsSaveButton(boolean usePinForEveryone, int guestsWithoutAPinCount, @Nullable Activity activity) {
        this.analyticsUtils.trackPinsSaveButton(usePinForEveryone, guestsWithoutAPinCount, getAnalyticsData(activity));
    }

    public void trackStatePinsScreen(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = PinsFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStatePinsScreen(simpleName, getAnalyticsData(activity));
    }

    public void updateConfirmPin(@NotNull List<PinInnerItem> pinItemsList, @Nullable PinInnerItem item, @Nullable String pinText) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        for (PinInnerItem pinInnerItem : pinItemsList) {
            String guestId = item != null ? item.getGuestId() : null;
            if (guestId != null && guestId.length() != 0) {
                if (Intrinsics.areEqual(pinInnerItem.getGuestId(), item != null ? item.getGuestId() : null) && pinText != null) {
                    pinInnerItem.setConfirmPinField(pinText);
                    return;
                }
            }
        }
    }

    public void updateGuestsType(@NotNull List<PinInnerItem> pinItems, boolean checked) {
        Intrinsics.checkNotNullParameter(pinItems, "pinItems");
        this.guestPositionsToBeUpdated.clear();
        for (PinInnerItem pinInnerItem : pinItems) {
            if (pinInnerItem.getType() == 0 && !pinInnerItem.getIsLoggedUser()) {
                pinInnerItem.setGuestEnabled(false);
                pinInnerItem.setType(1);
                this.guestPositionsToBeUpdated.add(Integer.valueOf(pinItems.indexOf(pinInnerItem)));
            } else if (pinInnerItem.getType() == 1 && !this.establishedGuests.contains(pinInnerItem)) {
                if (checked) {
                    this.establishedGuests.add(pinInnerItem);
                } else {
                    pinInnerItem.setGuestEnabled(true);
                    pinInnerItem.setType(0);
                    this.guestPositionsToBeUpdated.add(Integer.valueOf(pinItems.indexOf(pinInnerItem)));
                }
            }
        }
    }

    public void updatePin(@NotNull List<PinInnerItem> pinItemsList, @Nullable PinInnerItem item, @Nullable String pinText) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        for (PinInnerItem pinInnerItem : pinItemsList) {
            String guestId = item != null ? item.getGuestId() : null;
            if (guestId != null && guestId.length() != 0) {
                if (Intrinsics.areEqual(pinInnerItem.getGuestId(), item != null ? item.getGuestId() : null)) {
                    pinInnerItem.setPinField(pinText);
                    return;
                }
            }
        }
    }

    public void updateUseForEveryoneStatus(@NotNull List<PinInnerItem> pinItemsList, boolean useForEveryone) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        for (PinInnerItem pinInnerItem : pinItemsList) {
            if (pinInnerItem.getType() == 0 && pinInnerItem.getIsLoggedUser()) {
                pinInnerItem.setUsePinForEveryone(useForEveryone);
                return;
            }
        }
    }

    public boolean validateFormData(@NotNull List<PinInnerItem> pinItems) {
        String pin;
        Intrinsics.checkNotNullParameter(pinItems, "pinItems");
        for (PinInnerItem pinInnerItem : pinItems) {
            if (pinInnerItem.getType() == 0 && ((pin = pinInnerItem.getPin()) == null || pin.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    public boolean validateSaveButton(@NotNull List<PinInnerItem> pinItemsList) {
        Intrinsics.checkNotNullParameter(pinItemsList, "pinItemsList");
        for (PinInnerItem pinInnerItem : pinItemsList) {
            if (pinInnerItem.getType() == 0 && !pinItemFieldsHaveNoErrors(pinInnerItem)) {
                return false;
            }
        }
        return true;
    }
}
