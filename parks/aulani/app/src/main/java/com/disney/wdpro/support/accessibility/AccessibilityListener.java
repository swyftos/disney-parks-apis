package com.disney.wdpro.support.accessibility;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface AccessibilityListener {
    void announceScreenName(String msg);

    void setScreenTitleContentDescription(String title);

    void setScreenTitleContentDescriptionWithoutHeading(String title);
}
