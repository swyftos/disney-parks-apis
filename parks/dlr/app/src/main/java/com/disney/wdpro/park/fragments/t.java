package com.disney.wdpro.park.fragments;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t implements sk0.b<ActionSheetFragment> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(ActionSheetFragment actionSheetFragment, com.disney.wdpro.dash.couchbase.o oVar) {
        actionSheetFragment.parkLibLocalizationUtils = oVar;
    }

    public static void b(ActionSheetFragment actionSheetFragment, androidx.lifecycle.u1.c cVar) {
        actionSheetFragment.viewModelFactory = cVar;
    }
}
