package p027ja;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConfirmFragment;
import p066w8.d;
import p070x8.C1823q3;
import w7.U;

/* JADX INFO: renamed from: ja.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PriorityPassConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0801x {
    public static void a(PriorityPassConfirmFragment priorityPassConfirmFragment, C1823q3 c1823q3) {
        priorityPassConfirmFragment.actionCreator = c1823q3;
    }

    public static void b(PriorityPassConfirmFragment priorityPassConfirmFragment, d dVar) {
        priorityPassConfirmFragment.dispatcher = dVar;
    }

    public static void c(PriorityPassConfirmFragment priorityPassConfirmFragment, U u) {
        priorityPassConfirmFragment.gaTracker = u;
    }

    public static void d(PriorityPassConfirmFragment priorityPassConfirmFragment, PriorityPassScreenStore priorityPassScreenStore) {
        priorityPassConfirmFragment.sharedStore = priorityPassScreenStore;
    }
}
