package p011e9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;
import p066w8.d;
import p070x8.C1847v3;

/* JADX INFO: renamed from: e9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0708w {
    public static void a(RefactoredFastPassActivity refactoredFastPassActivity, C1847v3 c1847v3) {
        refactoredFastPassActivity.actionCreator = c1847v3;
    }

    public static void b(RefactoredFastPassActivity refactoredFastPassActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        refactoredFastPassActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(RefactoredFastPassActivity refactoredFastPassActivity, d dVar) {
        refactoredFastPassActivity.dispatcher = dVar;
    }

    public static void d(RefactoredFastPassActivity refactoredFastPassActivity, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        refactoredFastPassActivity.sharedStore = refactoredFastPassScreenStore;
    }
}
