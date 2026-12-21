package com.disney.wdpro.profile_ui.listeners;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AndroidRuntimeException;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigatorAction;
import com.disney.wdpro.support.dialog.Banner;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ProfileNavigationListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "lightBoxNavigator", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;)V", "Lcom/disney/wdpro/aligator/Navigator;", "navigator", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "performNavigationWithLogin", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "", "source", "", "kotlin.jvm.PlatformType", "toSource", "(Ljava/lang/Object;)Ljava/lang/String;", "toDestination", "(Lcom/disney/wdpro/aligator/NavigationEntry;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", "getIntentDestination", "(Landroid/content/Intent;)Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "performLightBoxNavigation", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;)V", "Landroid/content/Context;", "context", "", "isWebViewEnabled", "(Landroid/content/Context;)Z", "Landroid/app/Activity;", "activity", "showDisabledWebViewMessage", "(Landroid/app/Activity;)V", "onNavigate", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/aligator/NavigationEntry;)Z", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "getLightBoxNavigator", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileNavigationListener implements Navigator.NavigationListener {
    private static final Set<String> PENDING_NAVIGATION_KEYS = SetsKt.setOf(new String[]{"pending_navigation", "SwipeToDismissActivity.PendingNavigation"});
    private final LightBoxNavigator lightBoxNavigator;

    public ProfileNavigationListener(LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        this.lightBoxNavigator = lightBoxNavigator;
    }

    @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
    public boolean onNavigate(Navigator navigator, NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (this.lightBoxNavigator.requiresAuthentication(navigationEntry, Boolean.FALSE)) {
            performNavigationWithLogin(navigator, navigationEntry);
            return true;
        }
        if (!(navigationEntry instanceof LightBoxNavigationEntry)) {
            return false;
        }
        performLightBoxNavigation(navigator, (LightBoxNavigationEntry) navigationEntry);
        return true;
    }

    private final void performNavigationWithLogin(final Navigator navigator, NavigationEntry<?> navigationEntry) {
        Activity activity = navigator.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "navigator.activity");
        if (isWebViewEnabled(activity)) {
            LightBoxNavigationEntry.Companion companion = LightBoxNavigationEntry.INSTANCE;
            Activity activity2 = navigator.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity2, "navigator.activity");
            String source = toSource(activity2);
            Intrinsics.checkNotNullExpressionValue(source, "toSource(navigator.activity)");
            LightBoxNavigationEntry.Builder builderWithDestination = companion.getBuilderForSecondarySignIn(source).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener$performNavigationWithLogin$signInNavigationEntryBuilder$1
                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onSuccess() {
                    navigator.executePendingNavigation("PENDING_NAVIGATION");
                    return true;
                }

                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onError() {
                    navigator.removePendingNavigation("PENDING_NAVIGATION");
                    return true;
                }

                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onCancel() {
                    navigator.removePendingNavigation("PENDING_NAVIGATION");
                    return true;
                }
            }).withDestination(toDestination(navigationEntry));
            navigator.addPendingNavigation("PENDING_NAVIGATION", navigationEntry);
            navigator.navigateTo(builderWithDestination.build2());
            return;
        }
        Activity activity3 = navigator.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity3, "navigator.activity");
        showDisabledWebViewMessage(activity3);
    }

    private final String toSource(Object source) {
        if (source instanceof String) {
            return (String) source;
        }
        if (source instanceof Class) {
            return ((Class) source).getName();
        }
        if (source instanceof KClass) {
            return JvmClassMappingKt.getJavaClass((KClass) source).getName();
        }
        if (!(source instanceof FragmentActivity)) {
            return source.getClass().getName();
        }
        List fragments = ((FragmentActivity) source).getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "source.supportFragmentManager.fragments");
        Fragment fragment = (Fragment) CollectionsKt.firstOrNull(fragments);
        if (fragment != null) {
            return fragment.getClass().getName();
        }
        return source.getClass().getName();
    }

    private final String toDestination(NavigationEntry<?> navigationEntry) {
        String str;
        if (navigationEntry != null) {
            if (navigationEntry instanceof IntentNavigationEntry) {
                Intent target = ((IntentNavigationEntry) navigationEntry).getTarget();
                Intrinsics.checkNotNullExpressionValue(target, "it.target");
                str = "Intent(" + getIntentDestination(target) + ")";
            } else {
                String name = null;
                if (navigationEntry instanceof DeepLinkNavigationEntry) {
                    Uri target2 = ((DeepLinkNavigationEntry) navigationEntry).getTarget();
                    str = "DeepLink(" + (target2 != null ? target2.toString() : null) + ")";
                } else if (navigationEntry instanceof FragmentNavigationEntry) {
                    Fragment target3 = ((FragmentNavigationEntry) navigationEntry).getTarget();
                    if (target3 != null) {
                        Intrinsics.checkNotNullExpressionValue(target3, "target");
                        name = target3.getClass().getName();
                    }
                    str = "Fragment(" + name + ")";
                } else if (navigationEntry instanceof DialogFragmentNavigationEntry) {
                    DialogFragment target4 = ((DialogFragmentNavigationEntry) navigationEntry).getTarget();
                    if (target4 != null) {
                        Intrinsics.checkNotNullExpressionValue(target4, "target");
                        name = target4.getClass().getName();
                    }
                    str = "Dialog(" + name + ")";
                } else if (navigationEntry instanceof LightBoxNavigationEntry) {
                    LightBoxNavigatorAction target5 = ((LightBoxNavigationEntry) navigationEntry).getTarget();
                    str = "LightBox(" + (target5 != null ? target5.name() : null) + ")";
                } else {
                    String name2 = navigationEntry.getClass().getName();
                    Object target6 = navigationEntry.getTarget();
                    if (target6 != null) {
                        Intrinsics.checkNotNullExpressionValue(target6, "target");
                        name = target6.getClass().getName();
                    }
                    str = name2 + "(" + name + ")";
                }
            }
            return str == null ? "ProfileNavigationListener(null NavigationEntry)" : str;
        }
        return "ProfileNavigationListener(null NavigationEntry)";
    }

    private final String getIntentDestination(Intent intent) {
        FragmentNavigationEntry fragmentNavigationEntry;
        Fragment target;
        Iterator<T> it = PENDING_NAVIGATION_KEYS.iterator();
        do {
            if (!it.hasNext()) {
                fragmentNavigationEntry = null;
                break;
            }
            fragmentNavigationEntry = (FragmentNavigationEntry) intent.getParcelableExtra((String) it.next());
        } while (fragmentNavigationEntry == null);
        if (fragmentNavigationEntry != null && (target = fragmentNavigationEntry.getTarget()) != null) {
            return target.getClass().getName();
        }
        ComponentName component = intent.getComponent();
        String className = component != null ? component.getClassName() : null;
        return className == null ? intent.getDataString() : className;
    }

    private final void performLightBoxNavigation(Navigator navigator, LightBoxNavigationEntry navigationEntry) {
        Activity activity = navigator.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "navigator.activity");
        if (isWebViewEnabled(activity)) {
            Object activity2 = navigator.getActivity();
            Object destination = null;
            BaseActivity baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
            if (baseActivity != null) {
                Set<String> stickyEventListenerIds = navigationEntry.getStickyEventListenerIds();
                String stickyListenerId = baseActivity.getStickyListenerId();
                Intrinsics.checkNotNullExpressionValue(stickyListenerId, "it.stickyListenerId");
                stickyEventListenerIds.add(stickyListenerId);
            }
            String source = toSource(navigationEntry.getSource());
            Intrinsics.checkNotNullExpressionValue(source, "toSource(source)");
            navigationEntry.setSource(source);
            Object destination2 = navigationEntry.getDestination();
            if (destination2 == null) {
                NavigationEntry<?> successNavigationEntry = navigationEntry.getSuccessNavigationEntry();
                if (successNavigationEntry != null) {
                    destination = toDestination(successNavigationEntry);
                }
            } else {
                destination = destination2;
            }
            navigationEntry.setDestination(destination);
            this.lightBoxNavigator.navigate(navigationEntry, navigator);
            return;
        }
        Activity activity3 = navigator.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity3, "navigator.activity");
        showDisabledWebViewMessage(activity3);
    }

    private final boolean isWebViewEnabled(Context context) {
        try {
            new WebView(context);
            return true;
        } catch (AndroidRuntimeException unused) {
            return false;
        }
    }

    private final void showDisabledWebViewMessage(Activity activity) {
        DLog.w("LightBox: WebView is disabled!!!", new Object[0]);
        String string = activity.getString(R$string.webview_disabled_message);
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(R.str…webview_disabled_message)");
        if (activity instanceof FragmentActivity) {
            Banner.from(string, "ERROR_WEBVIEW_DISABLED_TAG", (FragmentActivity) activity).show();
        } else {
            Toast.makeText(activity, string, 1).show();
        }
    }
}
