package com.disney.wdpro.ma.support.choose_party.accessibility.manager;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u001c\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MADefaultPartySelectionAccessibilityManager;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "focusHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;", "messageCreator", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "<init>", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;)V", "focusedGuest", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "setNextGuestToFocus", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "getAccessibilityFocusId", "getAccessibilityMessage", "tappedGuest", "template", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultPartySelectionAccessibilityManager implements MAPartySelectionAccessibilityManager {

    @NotNull
    private final MAAccessibilityManager accessibilityManager;

    @NotNull
    private final MAGuestAccessibilityFocusHelper focusHelper;

    @Nullable
    private MAAccessibilityGuest focusedGuest;

    @NotNull
    private final MAAccessibilityPartyMessageHelper messageCreator;

    public MADefaultPartySelectionAccessibilityManager(@NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull MAGuestAccessibilityFocusHelper mAGuestAccessibilityFocusHelper, @NotNull MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(mAGuestAccessibilityFocusHelper, "focusHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityPartyMessageHelper, "messageCreator");
        this.accessibilityManager = mAAccessibilityManager;
        this.focusHelper = mAGuestAccessibilityFocusHelper;
        this.messageCreator = mAAccessibilityPartyMessageHelper;
    }

    @Override // com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager
    @NotNull
    public String getAccessibilityFocusId() {
        String id;
        MAAccessibilityGuest mAAccessibilityGuest = this.focusedGuest;
        return (mAAccessibilityGuest == null || (id = mAAccessibilityGuest.getId()) == null) ? OppStringUtils.EMPTY_STRING : id;
    }

    @Override // com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager
    @NotNull
    public String getAccessibilityMessage(@Nullable MAAccessibilityGuest tappedGuest, @Nullable String template) {
        String strCreateSelectionMessage;
        String strCreateCheckboxStateMessage;
        boolean zIsScreenReaderOn = this.accessibilityManager.isScreenReaderOn();
        String str = OppStringUtils.EMPTY_STRING;
        if (!zIsScreenReaderOn) {
            return OppStringUtils.EMPTY_STRING;
        }
        if (tappedGuest == null || (strCreateSelectionMessage = this.messageCreator.createSelectionMessage(template, tappedGuest.isSelected(), tappedGuest.getText())) == null) {
            strCreateSelectionMessage = OppStringUtils.EMPTY_STRING;
        }
        MAAccessibilityGuest mAAccessibilityGuest = this.focusedGuest;
        if (mAAccessibilityGuest != null && (strCreateCheckboxStateMessage = this.messageCreator.createCheckboxStateMessage(mAAccessibilityGuest)) != null) {
            str = strCreateCheckboxStateMessage;
        }
        return strCreateSelectionMessage + "\n\n" + str;
    }

    @Override // com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager
    public void setNextGuestToFocus(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        if (this.accessibilityManager.isScreenReaderOn()) {
            this.focusedGuest = this.focusHelper.getNextGuestIdToFocus(guestId);
        }
    }
}
