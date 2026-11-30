package com.disney.wdpro.my_plans_ui.util.authentication;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/authentication/MyPlansLightboxUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "", "navigateHighTrust", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansLightboxUtils {

    @NotNull
    public static final MyPlansLightboxUtils INSTANCE = new MyPlansLightboxUtils();

    private MyPlansLightboxUtils() {
    }

    @JvmStatic
    public static final void navigateHighTrust(@Nullable NavigationEntry<?> navigationEntry, @NotNull c navigator, @NotNull TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        if (trustLevel.isHigh()) {
            navigator.o(navigationEntry);
        } else {
            navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(INSTANCE).withSuccessNavigationEntry(navigationEntry).build());
        }
    }
}
