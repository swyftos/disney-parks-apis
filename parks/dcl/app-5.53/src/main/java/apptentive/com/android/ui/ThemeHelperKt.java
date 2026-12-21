package apptentive.com.android.ui;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.view.ContextThemeWrapper;
import apptentive.com.android.R;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThemeHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u0004H\u0002¢\u0006\u0002\u0010\b\u001a\f\u0010\t\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a\f\u0010\t\u001a\u00020\u0003*\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"getShouldApplyAppTheme", "", "applyAppTheme", "", "Landroid/content/Context;", "applyApptentiveThemeOverride", "getAppThemeId", "", "(Landroid/content/Context;)Ljava/lang/Integer;", "overrideTheme", "Landroidx/appcompat/view/ContextThemeWrapper;", "apptentive-core-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ThemeHelperKt {
    public static final void overrideTheme(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!(context instanceof Activity)) {
            context.getTheme().applyStyle(R.style.Theme_Apptentive, true);
        }
        if (getShouldApplyAppTheme()) {
            applyAppTheme(context);
        }
        context.getTheme().applyStyle(R.style.DisableAndroidBackgroundStyle, true);
        applyApptentiveThemeOverride(context);
    }

    public static final void overrideTheme(ContextThemeWrapper contextThemeWrapper) {
        Intrinsics.checkNotNullParameter(contextThemeWrapper, "<this>");
        int themeResId = contextThemeWrapper.getThemeResId();
        contextThemeWrapper.getTheme().applyStyle(R.style.Theme_Apptentive, true);
        contextThemeWrapper.getTheme().applyStyle(themeResId, true);
        if (getShouldApplyAppTheme()) {
            applyAppTheme(contextThemeWrapper);
        }
        contextThemeWrapper.getTheme().applyStyle(R.style.DisableAndroidBackgroundStyle, true);
        applyApptentiveThemeOverride(contextThemeWrapper);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    private static final boolean getShouldApplyAppTheme() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        return ((AndroidSharedPrefDataStore) obj).getBoolean("com.apptentive.sdk.hostapptheme", "host_app_theme_key", true);
    }

    private static final void applyAppTheme(Context context) {
        Integer appThemeId = getAppThemeId(context);
        if (appThemeId != null) {
            context.getTheme().applyStyle(appThemeId.intValue(), true);
        }
    }

    private static final Integer getAppThemeId(Context context) {
        try {
            int i = context.getPackageManager().getPackageInfo(context.getPackageName(), 130).applicationInfo.theme;
            if (i != 0) {
                return Integer.valueOf(i);
            }
            return null;
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCORE(), "Unable to resolve application default theme", e);
            return null;
        }
    }

    private static final void applyApptentiveThemeOverride(Context context) {
        int identifier = context.getResources().getIdentifier("ApptentiveThemeOverride", MessagingConstants.ContentCard.UIKeys.STYLE, context.getPackageName());
        if (identifier != 0) {
            context.getTheme().applyStyle(identifier, true);
        }
    }
}
