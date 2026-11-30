package com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters;

import java.util.Observer;

/* JADX INFO: loaded from: classes35.dex */
public interface AvatarUiProvider {
    void addAvatarObserver(Observer observer);

    String getAvatarUrlById(String str);

    void removeAvatarObserver(Observer observer);
}
