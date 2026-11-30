package com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.flutter.PartyFlowResultPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002¨\u0006\u0004"}, d2 = {"withGuestNameFallback", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "fallbackName", "", "family-and-friends-flutter_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnfEmbedHostHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnfEmbedHostHandler.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FnfEmbedHostHandlerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class FnfEmbedHostHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyFlowResultPayload withGuestNameFallback(PartyFlowResultPayload partyFlowResultPayload, String str) {
        String string;
        String guestName = partyFlowResultPayload.getGuestName();
        if ((guestName == null || StringsKt.isBlank(guestName)) && str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            String str2 = string;
            if (str2 != null) {
                return new PartyFlowResultPayload(partyFlowResultPayload.getTripId(), partyFlowResultPayload.getLinkId(), partyFlowResultPayload.getOpenFnfListFirst(), partyFlowResultPayload.getBannerKind(), str2, partyFlowResultPayload.getShareUrl(), partyFlowResultPayload.getShareTitle());
            }
        }
        return partyFlowResultPayload;
    }
}
