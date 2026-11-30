package com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters;

import java.util.Observer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface AvatarUiProvider {
    void addAvatarObserver(Observer observer);

    String getAvatarUrlById(String str);

    void removeAvatarObserver(Observer observer);
}
