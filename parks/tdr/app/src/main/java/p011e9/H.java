package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConfirmFragment;
import p066w8.d;
import p070x8.C1847v3;

/* JADX INFO: compiled from: RefactoredFastPassConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class H {
    public static void a(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, C1847v3 c1847v3) {
        refactoredFastPassConfirmFragment.actionCreator = c1847v3;
    }

    public static void b(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, d dVar) {
        refactoredFastPassConfirmFragment.dispatcher = dVar;
    }

    public static void c(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        refactoredFastPassConfirmFragment.sharedStore = refactoredFastPassScreenStore;
    }
}
