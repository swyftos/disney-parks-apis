package p071x9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import p066w8.d;
import p070x8.Q1;

/* JADX INFO: renamed from: x9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1876i {
    public static void a(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, Q1 q1) {
        mobileOrderTicketSelectActivity.actionCreator = q1;
    }

    public static void b(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        mobileOrderTicketSelectActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, d dVar) {
        mobileOrderTicketSelectActivity.dispatcher = dVar;
    }
}
