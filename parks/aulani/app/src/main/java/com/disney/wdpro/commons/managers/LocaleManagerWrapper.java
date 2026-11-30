package com.disney.wdpro.commons.managers;

import androidx.lifecycle.LiveData;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LocaleManagerWrapper implements ILocaleManager {
    @Override // com.disney.wdpro.commons.managers.ILocaleManager
    public LiveData<Locale> locale() {
        return StaticLocaleManager.locale();
    }
}
