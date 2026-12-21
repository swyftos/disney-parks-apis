package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.manager.UMListSearchFilter;
import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.webService.WebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.list.ListWebService;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ListService {
    private SettingsProvider settingsProvider;
    private WebServiceFactory webServiceFactory;

    public ListService(WebServiceFactory webServiceFactory, SettingsProvider settingsProvider) {
        this.webServiceFactory = webServiceFactory;
        this.settingsProvider = settingsProvider;
    }

    public BuListPage getFilteredList(UMListSearchFilter uMListSearchFilter) {
        try {
            return (BuListPage) ResponseUtils.handleHttpError(((ListWebService) this.webServiceFactory.getWebService(ListWebService.class)).getFilteredList(uMListSearchFilter.offset, uMListSearchFilter.tag, uMListSearchFilter.limit, uMListSearchFilter.includeBuProps).execute()).body();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            return null;
        }
    }

    public BuList getListById(String str) {
        try {
            return (BuList) ResponseUtils.handleHttpError(((ListWebService) this.webServiceFactory.getWebService(ListWebService.class)).getListById(str).execute()).body();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            return null;
        }
    }
}
