package com.disney.wdpro.profile_ui.utils;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.Navigator;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "transitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;Lcom/disney/wdpro/aligator/Navigator;)V", "weakActivity", "Ljava/lang/ref/WeakReference;", "navigateToSecondLevelActivity", "", "intent", "Landroid/content/Intent;", "navigateToSecondLevelActivityWithRequestCode", "fragment", "Landroidx/fragment/app/Fragment;", "requestCode", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNavigationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationUtils.kt\ncom/disney/wdpro/profile_ui/utils/NavigationUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class NavigationUtils {
    private final Navigator navigator;
    private final SharedTransitionHelper transitionHelper;
    private final WeakReference<AppCompatActivity> weakActivity;

    public NavigationUtils(AppCompatActivity appCompatActivity, SharedTransitionHelper sharedTransitionHelper, Navigator navigator) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
        Intrinsics.checkNotNullParameter(sharedTransitionHelper, "transitionHelper");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.weakActivity = new WeakReference<>(appCompatActivity);
        this.transitionHelper = sharedTransitionHelper;
        this.navigator = navigator;
    }

    public final void navigateToSecondLevelActivityWithRequestCode(Intent intent, Fragment fragment, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        AppCompatActivity appCompatActivity = this.weakActivity.get();
        if (appCompatActivity != null) {
            Pair<View, String>[] pairedViewsSecondLevelActivityTransition = this.transitionHelper.getPairedViewsSecondLevelActivityTransition();
            if (pairedViewsSecondLevelActivityTransition.length == 0) {
                pairedViewsSecondLevelActivityTransition = null;
            }
            Bundle bundle = pairedViewsSecondLevelActivityTransition != null ? ActivityOptionsCompat.makeSceneTransitionAnimation(appCompatActivity, (Pair[]) Arrays.copyOf(pairedViewsSecondLevelActivityTransition, pairedViewsSecondLevelActivityTransition.length)).toBundle() : null;
            if (fragment != null) {
                appCompatActivity.startActivityFromFragment(fragment, intent, requestCode, bundle);
            } else {
                appCompatActivity.startActivityForResult(intent, requestCode, bundle);
            }
        }
    }

    public final void navigateToSecondLevelActivity(Intent intent) {
        AppCompatActivity appCompatActivity = this.weakActivity.get();
        if (appCompatActivity != null) {
            Pair<View, String>[] pairedViewsSecondLevelActivityTransition = this.transitionHelper.getPairedViewsSecondLevelActivityTransition();
            if (pairedViewsSecondLevelActivityTransition.length == 0) {
                pairedViewsSecondLevelActivityTransition = null;
            }
            appCompatActivity.startActivity(intent, pairedViewsSecondLevelActivityTransition != null ? ActivityOptionsCompat.makeSceneTransitionAnimation(appCompatActivity, (Pair[]) Arrays.copyOf(pairedViewsSecondLevelActivityTransition, pairedViewsSecondLevelActivityTransition.length)).toBundle() : null);
        }
    }
}
