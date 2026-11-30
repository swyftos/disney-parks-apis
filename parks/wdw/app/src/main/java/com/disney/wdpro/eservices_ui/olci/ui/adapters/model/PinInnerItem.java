package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0003J\u0010\u00106\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007J\u0010\u00107\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u00108\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007J\u000e\u00109\u001a\u00020:2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010;\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007J\u000e\u0010<\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010=\u001a\u00020\u000bJ\u000e\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u000bJ\u000e\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u000bJ\u0006\u00102\u001a\u00020\u000bJ\u000e\u0010B\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u000bR\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\"R\u001e\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\u0005R\u001e\u0010)\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0005R\u001c\u0010,\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\n\"\u0004\b.\u0010\"R\u001c\u0010/\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\n\"\u0004\b1\u0010\"R\u000e\u00102\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b3\u0010\r¨\u0006C"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "", "type", "", "<init>", "(I)V", "value", "", c.GUEST_ID, "getGuestId", "()Ljava/lang/String;", "", "isLoggedUser", "()Z", "showCheckbox", "isUsePinForEveryone", "name", "getName", "profilePictureUrl", "getProfilePictureUrl", "pin", "getPin", "getType", "()I", "travelPartyCount", "getTravelPartyCount", "isLastItem", "setLastItem", "(Z)V", "isGuestEnabled", "setGuestEnabled", "pinField", "getPinField", "setPinField", "(Ljava/lang/String;)V", "confirmPinField", "getConfirmPinField", "setConfirmPinField", "pinError", "getPinError", "setPinError", "confirmPinError", "getConfirmPinError", "setConfirmPinError", "pinErrorText", "getPinErrorText", "setPinErrorText", "confirmPinErrorText", "getConfirmPinErrorText", "setConfirmPinErrorText", "requiresPin", "isPinSection", "setType", "itemType", "setPin", "setGuestId", "setName", "setShowCheckbox", "", "setProfilePictureUrl", "setTravelPartyCount", "shouldShowCheckbox", "setUsePinForEveryone", "usePinForEveryone", "setLoggedUser", "loggedUser", "setRequiresPin", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PinInnerItem {
    public static final int $stable = 8;

    @Nullable
    private String confirmPinErrorText;

    @Nullable
    private String confirmPinField;

    @Nullable
    private String guestId;
    private boolean isLastItem;
    private boolean isLoggedUser;
    private boolean isUsePinForEveryone;

    @Nullable
    private String name;

    @Nullable
    private String pin;

    @Nullable
    private String pinErrorText;

    @Nullable
    private String pinField;

    @Nullable
    private String profilePictureUrl;
    private boolean requiresPin;
    private boolean showCheckbox;
    private int travelPartyCount;
    private int type;
    private boolean isGuestEnabled = true;
    private int pinError = -1;
    private int confirmPinError = -1;

    public PinInnerItem(int i) {
        this.type = i;
    }

    public final int getConfirmPinError() {
        return this.confirmPinError;
    }

    @Nullable
    public final String getConfirmPinErrorText() {
        return this.confirmPinErrorText;
    }

    @Nullable
    public final String getConfirmPinField() {
        return this.confirmPinField;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPin() {
        return this.pin;
    }

    public final int getPinError() {
        return this.pinError;
    }

    @Nullable
    public final String getPinErrorText() {
        return this.pinErrorText;
    }

    @Nullable
    public final String getPinField() {
        return this.pinField;
    }

    @Nullable
    public final String getProfilePictureUrl() {
        return this.profilePictureUrl;
    }

    public final int getTravelPartyCount() {
        return this.travelPartyCount;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isGuestEnabled, reason: from getter */
    public final boolean getIsGuestEnabled() {
        return this.isGuestEnabled;
    }

    /* JADX INFO: renamed from: isLastItem, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    /* JADX INFO: renamed from: isLoggedUser, reason: from getter */
    public final boolean getIsLoggedUser() {
        return this.isLoggedUser;
    }

    public final boolean isPinSection() {
        int i = this.type;
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: isUsePinForEveryone, reason: from getter */
    public final boolean getIsUsePinForEveryone() {
        return this.isUsePinForEveryone;
    }

    /* JADX INFO: renamed from: requiresPin, reason: from getter */
    public final boolean getRequiresPin() {
        return this.requiresPin;
    }

    public final void setConfirmPinError(int i) {
        this.confirmPinError = i;
    }

    public final void setConfirmPinErrorText(@Nullable String str) {
        this.confirmPinErrorText = str;
    }

    public final void setConfirmPinField(@Nullable String str) {
        this.confirmPinField = str;
    }

    public final void setGuestEnabled(boolean z) {
        this.isGuestEnabled = z;
    }

    @NotNull
    public final PinInnerItem setGuestId(@Nullable String guestId) {
        this.guestId = guestId;
        return this;
    }

    public final void setLastItem(boolean z) {
        this.isLastItem = z;
    }

    @NotNull
    public final PinInnerItem setLoggedUser(boolean loggedUser) {
        this.isLoggedUser = loggedUser;
        return this;
    }

    @NotNull
    public final PinInnerItem setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    @NotNull
    public final PinInnerItem setPin(@Nullable String pin) {
        this.pin = pin;
        return this;
    }

    public final void setPinError(int i) {
        this.pinError = i;
    }

    public final void setPinErrorText(@Nullable String str) {
        this.pinErrorText = str;
    }

    public final void setPinField(@Nullable String str) {
        this.pinField = str;
    }

    @NotNull
    public final PinInnerItem setProfilePictureUrl(@Nullable String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
        return this;
    }

    @NotNull
    public final PinInnerItem setRequiresPin(boolean requiresPin) {
        this.requiresPin = requiresPin;
        return this;
    }

    public final void setShowCheckbox(boolean showCheckbox) {
        this.showCheckbox = showCheckbox;
    }

    @NotNull
    public final PinInnerItem setTravelPartyCount(int travelPartyCount) {
        this.travelPartyCount = travelPartyCount;
        return this;
    }

    @NotNull
    public final PinInnerItem setType(int itemType) {
        this.type = itemType;
        return this;
    }

    @NotNull
    public final PinInnerItem setUsePinForEveryone(boolean usePinForEveryone) {
        this.isUsePinForEveryone = usePinForEveryone;
        return this;
    }

    /* JADX INFO: renamed from: shouldShowCheckbox, reason: from getter */
    public final boolean getShowCheckbox() {
        return this.showCheckbox;
    }
}
