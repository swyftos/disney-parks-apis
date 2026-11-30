package com.disney.wdpro.profile_ui.utils;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "", "Landroidx/appcompat/app/d;", "activity", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "transitionHelper", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;Lcom/disney/wdpro/aligator/c;)V", "Landroid/content/Intent;", "intent", "Landroidx/fragment/app/Fragment;", "fragment", "", "requestCode", "", "navigateToSecondLevelActivityWithRequestCode", "(Landroid/content/Intent;Landroidx/fragment/app/Fragment;I)V", "navigateToSecondLevelActivity", "(Landroid/content/Intent;)V", "Ljava/lang/ref/WeakReference;", "weakActivity", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "Lcom/disney/wdpro/aligator/c;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationUtils.kt\ncom/disney/wdpro/profile_ui/utils/NavigationUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class NavigationUtils {
    private final com.disney.wdpro.aligator.c navigator;
    private final SharedTransitionHelper transitionHelper;
    private final WeakReference<androidx.appcompat.app.d> weakActivity;

    public NavigationUtils(androidx.appcompat.app.d dVar, SharedTransitionHelper sharedTransitionHelper, com.disney.wdpro.aligator.c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(sharedTransitionHelper, "transitionHelper");
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.weakActivity = new WeakReference<>(dVar);
        this.transitionHelper = sharedTransitionHelper;
        this.navigator = cVar;
    }

    public final void navigateToSecondLevelActivity(Intent intent) {
        androidx.appcompat.app.d dVar = this.weakActivity.get();
        if (dVar != null) {
            t4.e<View, String>[] pairedViewsSecondLevelActivityTransition = this.transitionHelper.getPairedViewsSecondLevelActivityTransition();
            if (pairedViewsSecondLevelActivityTransition.length == 0) {
                pairedViewsSecondLevelActivityTransition = null;
            }
            dVar.startActivity(intent, pairedViewsSecondLevelActivityTransition != null ? androidx.core.app.c.d(dVar, (t4.e[]) Arrays.copyOf(pairedViewsSecondLevelActivityTransition, pairedViewsSecondLevelActivityTransition.length)).e() : null);
        }
    }

    public final void navigateToSecondLevelActivityWithRequestCode(Intent intent, Fragment fragment, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        androidx.appcompat.app.d dVar = this.weakActivity.get();
        if (dVar != null) {
            t4.e<View, String>[] pairedViewsSecondLevelActivityTransition = this.transitionHelper.getPairedViewsSecondLevelActivityTransition();
            if (pairedViewsSecondLevelActivityTransition.length == 0) {
                pairedViewsSecondLevelActivityTransition = null;
            }
            Bundle bundleE = pairedViewsSecondLevelActivityTransition != null ? androidx.core.app.c.d(dVar, (t4.e[]) Arrays.copyOf(pairedViewsSecondLevelActivityTransition, pairedViewsSecondLevelActivityTransition.length)).e() : null;
            if (fragment != null) {
                dVar.startActivityFromFragment(fragment, intent, requestCode, bundleE);
            } else {
                dVar.startActivityForResult(intent, requestCode, bundleE);
            }
        }
    }
}
