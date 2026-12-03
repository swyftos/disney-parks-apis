package p027ja;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassConflictFragment;
import p066w8.d;
import p070x8.C1823q3;

/* JADX INFO: compiled from: PriorityPassConflictFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class D {
    public static void a(PriorityPassConflictFragment priorityPassConflictFragment, C1823q3 c1823q3) {
        priorityPassConflictFragment.actionCreator = c1823q3;
    }

    public static void b(PriorityPassConflictFragment priorityPassConflictFragment, d dVar) {
        priorityPassConflictFragment.dispatcher = dVar;
    }

    public static void c(PriorityPassConflictFragment priorityPassConflictFragment, PriorityPassScreenStore priorityPassScreenStore) {
        priorityPassConflictFragment.sharedStore = priorityPassScreenStore;
    }
}
