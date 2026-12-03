package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConflictFragment;
import p066w8.d;
import p070x8.C1847v3;

/* JADX INFO: compiled from: RefactoredFastPassConflictFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class N {
    public static void a(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, C1847v3 c1847v3) {
        refactoredFastPassConflictFragment.actionCreator = c1847v3;
    }

    public static void b(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, d dVar) {
        refactoredFastPassConflictFragment.dispatcher = dVar;
    }

    public static void c(RefactoredFastPassConflictFragment refactoredFastPassConflictFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        refactoredFastPassConflictFragment.sharedStore = refactoredFastPassScreenStore;
    }
}
