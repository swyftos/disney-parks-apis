package p297w9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import p283v8.d;
import p296w8.C5488b2;

/* JADX INFO: renamed from: w9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5636i {
    public static void a(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, C5488b2 c5488b2) {
        mobileOrderTicketSelectActivity.actionCreator = c5488b2;
    }

    public static void b(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        mobileOrderTicketSelectActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, d dVar) {
        mobileOrderTicketSelectActivity.dispatcher = dVar;
    }
}
