package com.disney.wdpro.profile_ui.listeners;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BadParcelableException;
import android.util.AndroidRuntimeException;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.profile_ui.ProfileBannerConstant;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigatorAction;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "Lcom/disney/wdpro/aligator/c$b;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "lightBoxNavigator", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "performNavigationWithLogin", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "", "source", "", "kotlin.jvm.PlatformType", "toSource", "(Ljava/lang/Object;)Ljava/lang/String;", "toDestination", "(Lcom/disney/wdpro/aligator/NavigationEntry;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", "getIntentDestination", "(Landroid/content/Intent;)Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "performLightBoxNavigation", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;)V", "Landroid/content/Context;", "context", "", "isWebViewEnabled", "(Landroid/content/Context;)Z", "Landroid/app/Activity;", "activity", "showDisabledWebViewMessage", "(Landroid/app/Activity;)V", "onNavigate", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/aligator/NavigationEntry;)Z", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "getLightBoxNavigator", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileNavigationListener implements c.b {

    @NotNull
    private static final Set<String> PENDING_NAVIGATION_KEYS = SetsKt.setOf(new String[]{ProfileStackActivity.PENDING_NAVIGATION, "SwipeToDismissActivity.PendingNavigation"});

    @NotNull
    private final LightBoxNavigator lightBoxNavigator;

    public ProfileNavigationListener(@NotNull LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        this.lightBoxNavigator = lightBoxNavigator;
    }

    private final String getIntentDestination(Intent intent) {
        FragmentNavigationEntry parcelableExtra;
        Fragment fragment;
        Iterator<T> it = PENDING_NAVIGATION_KEYS.iterator();
        do {
            if (!it.hasNext()) {
                parcelableExtra = null;
                break;
            }
            String str = (String) it.next();
            try {
                parcelableExtra = intent.hasExtra(str) ? intent.getParcelableExtra(str) : null;
            } catch (BadParcelableException | Exception unused) {
            }
        } while (parcelableExtra == null);
        if (parcelableExtra != null && (fragment = (Fragment) parcelableExtra.getTarget()) != null) {
            return fragment.getClass().getName();
        }
        ComponentName component = intent.getComponent();
        String className = component != null ? component.getClassName() : null;
        return className == null ? intent.getDataString() : className;
    }

    private final boolean isWebViewEnabled(Context context) {
        try {
            new WebView(context);
            return true;
        } catch (AndroidRuntimeException unused) {
            return false;
        }
    }

    private final void performLightBoxNavigation(c navigator, LightBoxNavigationEntry navigationEntry) {
        Activity activityH = navigator.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        if (!isWebViewEnabled(activityH)) {
            Activity activityH2 = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH2, "getActivity(...)");
            showDisabledWebViewMessage(activityH2);
            return;
        }
        d dVarH = navigator.h();
        Object destination = null;
        d dVar = dVarH instanceof d ? dVarH : null;
        if (dVar != null) {
            Set<String> stickyEventListenerIds = navigationEntry.getStickyEventListenerIds();
            String stickyListenerId = dVar.getStickyListenerId();
            Intrinsics.checkNotNullExpressionValue(stickyListenerId, "getStickyListenerId(...)");
            stickyEventListenerIds.add(stickyListenerId);
        }
        String source = toSource(navigationEntry.getSource());
        Intrinsics.checkNotNullExpressionValue(source, "toSource(...)");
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
    }

    private final void performNavigationWithLogin(final c navigator, NavigationEntry<?> navigationEntry) {
        Activity activityH = navigator.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        if (!isWebViewEnabled(activityH)) {
            Activity activityH2 = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH2, "getActivity(...)");
            showDisabledWebViewMessage(activityH2);
            return;
        }
        LightBoxNavigationEntry.Companion companion = LightBoxNavigationEntry.INSTANCE;
        Activity activityH3 = navigator.h();
        Intrinsics.checkNotNullExpressionValue(activityH3, "getActivity(...)");
        String source = toSource(activityH3);
        Intrinsics.checkNotNullExpressionValue(source, "toSource(...)");
        LightBoxNavigationEntry.Builder builderWithDestination = companion.getBuilderForSecondarySignIn(source).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener$performNavigationWithLogin$signInNavigationEntryBuilder$1
            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onCancel() {
                navigator.q("PENDING_NAVIGATION");
                return true;
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onError() {
                navigator.q("PENDING_NAVIGATION");
                return true;
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onSuccess() {
                navigator.e("PENDING_NAVIGATION");
                return true;
            }
        }).withDestination(toDestination(navigationEntry));
        navigator.c("PENDING_NAVIGATION", navigationEntry);
        navigator.o(builderWithDestination.build());
    }

    private final void showDisabledWebViewMessage(Activity activity) {
        String string = activity.getString(R.string.webview_disabled_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (activity instanceof r) {
            Banner.from(string, ProfileBannerConstant.ERROR_WEBVIEW_DISABLED_TAG, (r) activity).y();
        } else {
            Toast.makeText(activity, string, 1).show();
        }
    }

    private final String toDestination(NavigationEntry<?> navigationEntry) {
        String str;
        if (navigationEntry == null) {
            return "ProfileNavigationListener(null NavigationEntry)";
        }
        if (navigationEntry instanceof IntentNavigationEntry) {
            Object target = ((IntentNavigationEntry) navigationEntry).getTarget();
            Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
            str = "Intent(" + getIntentDestination((Intent) target) + ")";
        } else {
            if (navigationEntry instanceof DeepLinkNavigationEntry) {
                Uri uri = (Uri) ((DeepLinkNavigationEntry) navigationEntry).getTarget();
                str = "DeepLink(" + (uri != null ? uri.toString() : null) + ")";
            } else if (navigationEntry instanceof FragmentNavigationEntry) {
                Fragment fragment = (Fragment) ((FragmentNavigationEntry) navigationEntry).getTarget();
                str = "Fragment(" + (fragment != null ? fragment.getClass().getName() : null) + ")";
            } else if (navigationEntry instanceof DialogFragmentNavigationEntry) {
                l lVar = (l) ((DialogFragmentNavigationEntry) navigationEntry).getTarget();
                str = "Dialog(" + (lVar != null ? lVar.getClass().getName() : null) + ")";
            } else if (navigationEntry instanceof LightBoxNavigationEntry) {
                LightBoxNavigatorAction lightBoxNavigatorAction = (LightBoxNavigatorAction) ((LightBoxNavigationEntry) navigationEntry).getTarget();
                str = "LightBox(" + (lightBoxNavigatorAction != null ? lightBoxNavigatorAction.name() : null) + ")";
            } else {
                String name = navigationEntry.getClass().getName();
                Object target2 = navigationEntry.getTarget();
                str = name + "(" + (target2 != null ? target2.getClass().getName() : null) + ")";
            }
        }
        return str == null ? "ProfileNavigationListener(null NavigationEntry)" : str;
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
        if (!(source instanceof r)) {
            return source.getClass().getName();
        }
        List listF0 = ((r) source).getSupportFragmentManager().F0();
        Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
        Fragment fragment = (Fragment) CollectionsKt.firstOrNull(listF0);
        return fragment != null ? fragment.getClass().getName() : source.getClass().getName();
    }

    @NotNull
    public final LightBoxNavigator getLightBoxNavigator() {
        return this.lightBoxNavigator;
    }

    public boolean onNavigate(@NotNull c navigator, @Nullable NavigationEntry<?> navigationEntry) {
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
}
