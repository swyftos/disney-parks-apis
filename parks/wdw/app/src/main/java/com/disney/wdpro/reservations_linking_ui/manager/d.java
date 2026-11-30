package com.disney.wdpro.reservations_linking_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.reservations_linking_ui.model.l;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public interface d extends CacheContextModifier<d> {

    public static final class a extends b {
    }

    public static abstract class b extends t<l> {
        public String assignedTo;
        public Profile profile;
        public EnumC0013d type;
    }

    public static final class c extends b {
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.manager.d$d, reason: collision with other inner class name */
    public enum EnumC0013d {
        CLAIM_ERROR_NO_LONGER_CLAIMABLE,
        CLAIM_ERROR_INVALID_RESPONSE,
        CLAIM_ERROR_NOT_FOUND,
        CLAIM_ERROR_NETWORK_ERROR,
        CLAIM_ERROR_DINE_NOT_FOUND,
        CLAIM_ALREADY_LINKED
    }

    public static class e extends t<Void> {
    }

    public static class f extends t<Void> {
    }

    public static class g extends t<Facility> {
    }

    @UIEvent
    c a(String str, String str2);

    @UIEvent
    g b(String str);

    @UIEvent
    f c(String str, String str2, String str3, String str4, Map<String, String> map);

    Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> d(List<com.disney.wdpro.reservations_linking_ui.model.e> list, List<Friend> list2, Friend friend);

    @UIEvent
    e h(String str, String str2, String str3, String str4, List<Friend> list);

    @UIEvent
    a n(String str, String str2, boolean z);
}
