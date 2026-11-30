package com.disney.wdpro.family_and_friends_ui.util;

import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/SentInvitationMatcher;", "", "<init>", "()V", "enrichFriend", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "sentInvitations", "", "Lcom/disney/wdpro/friendsservices/model/Invite;", "matchingSentInvitation", "sentInvitationMatches", "", "invite", "resolvedInvitationId", "", "fallback", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSentInvitationMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SentInvitationMatcher.kt\ncom/disney/wdpro/family_and_friends_ui/util/SentInvitationMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n295#2,2:86\n*S KotlinDebug\n*F\n+ 1 SentInvitationMatcher.kt\ncom/disney/wdpro/family_and_friends_ui/util/SentInvitationMatcher\n*L\n38#1:86,2\n*E\n"})
public final class SentInvitationMatcher {

    @NotNull
    public static final SentInvitationMatcher INSTANCE = new SentInvitationMatcher();

    private SentInvitationMatcher() {
    }

    private final String resolvedInvitationId(Invite invite, String fallback) {
        String invitationId = invite.getInvitationId();
        String string = invitationId != null ? StringsKt.trim((CharSequence) invitationId).toString() : null;
        if (string == null || string.length() == 0) {
            return fallback == null ? "" : fallback;
        }
        return string;
    }

    private final boolean sentInvitationMatches(UIFriend uiFriend, Invite invite) {
        String guestIdValue;
        FriendDTO issuedTo = invite.getIssuedTo();
        if (issuedTo != null && (guestIdValue = issuedTo.getGuestIdValue()) != null) {
            UIManagedFriend uIManagedFriend = uiFriend instanceof UIManagedFriend ? (UIManagedFriend) uiFriend : null;
            String guid = uIManagedFriend != null ? uIManagedFriend.getGuid() : null;
            if (guid != null && StringsKt.equals(guid, guestIdValue, true)) {
                return true;
            }
            String xid = uiFriend.getXid();
            if (xid != null && StringsKt.equals(xid, guestIdValue, true)) {
                return true;
            }
            UIRegisterFriend uIRegisterFriend = uiFriend instanceof UIRegisterFriend ? (UIRegisterFriend) uiFriend : null;
            String swid = uIRegisterFriend != null ? uIRegisterFriend.getSwid() : null;
            if (swid != null && StringsKt.equals(swid, guestIdValue, true)) {
                return true;
            }
            FriendDTO issuedTo2 = invite.getIssuedTo();
            if (Intrinsics.areEqual(issuedTo2 != null ? issuedTo2.getFirstName() : null, uiFriend.getFirstName())) {
                FriendDTO issuedTo3 = invite.getIssuedTo();
                if (Intrinsics.areEqual(issuedTo3 != null ? issuedTo3.getLastName() : null, uiFriend.getLastName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void enrichFriend(@NotNull UIFriend uiFriend, @NotNull List<? extends Invite> sentInvitations) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        Intrinsics.checkNotNullParameter(sentInvitations, "sentInvitations");
        Invite inviteMatchingSentInvitation = matchingSentInvitation(uiFriend, sentInvitations);
        if (inviteMatchingSentInvitation == null) {
            return;
        }
        uiFriend.setInvitationType(inviteMatchingSentInvitation.getInvitationType());
        uiFriend.setInvitationId(resolvedInvitationId(inviteMatchingSentInvitation, uiFriend.getInvitationId()));
    }

    @Nullable
    public final Invite matchingSentInvitation(@NotNull UIFriend uiFriend, @NotNull List<? extends Invite> sentInvitations) {
        Object next;
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        Intrinsics.checkNotNullParameter(sentInvitations, "sentInvitations");
        Iterator<T> it = sentInvitations.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (INSTANCE.sentInvitationMatches(uiFriend, (Invite) next)) {
                return (Invite) next;
            }
        }
        next = null;
        return (Invite) next;
    }
}
