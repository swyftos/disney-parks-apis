package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.accessibility;

import jm0.e;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsPartyAccessibilityEligibleGuestHelper_Factory implements e<OrionFlexModsPartyAccessibilityEligibleGuestHelper> {

    private static final class InstanceHolder {
        static final OrionFlexModsPartyAccessibilityEligibleGuestHelper_Factory INSTANCE = new OrionFlexModsPartyAccessibilityEligibleGuestHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsPartyAccessibilityEligibleGuestHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsPartyAccessibilityEligibleGuestHelper newInstance() {
        return new OrionFlexModsPartyAccessibilityEligibleGuestHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsPartyAccessibilityEligibleGuestHelper m333get() {
        return newInstance();
    }
}
