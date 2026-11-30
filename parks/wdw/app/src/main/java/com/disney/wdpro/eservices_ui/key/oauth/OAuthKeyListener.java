package com.disney.wdpro.eservices_ui.key.oauth;

import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\rH\u0002J\u0018\u0010\u0015\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/oauth/OAuthKeyListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "newRelicUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;", "<init>", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;)V", "onLogin", "", "onLogout", "onLogoutFromCurrentApp", "getMobileKeys", "", "Lcom/assaabloy/mobilekeys/api/MobileKey;", "handleLogIn", "handleLogOut", "activateKeys", "mobileKeysList", "deactivateKeysIfPossible", "onNewUserData", "showSignIn", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OAuthKeyListener implements OAuthListener {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileKeys mobileKeys;

    @NotNull
    private final KeyNewRelicUtils newRelicUtils;

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @Inject
    public OAuthKeyListener(@NotNull MobileKeys mobileKeys, @NotNull PreferencesUtils preferencesUtils, @NotNull AuthenticationManager authenticationManager, @NotNull KeyNewRelicUtils keyNewRelicUtils) {
        Intrinsics.checkNotNullParameter(mobileKeys, "mobileKeys");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(keyNewRelicUtils, "newRelicUtils");
        this.mobileKeys = mobileKeys;
        this.preferencesUtils = preferencesUtils;
        this.authenticationManager = authenticationManager;
        this.newRelicUtils = keyNewRelicUtils;
    }

    private final void activateKeys(List<? extends MobileKey> mobileKeysList) {
        try {
            Intrinsics.checkNotNull(mobileKeysList);
            Iterator<? extends MobileKey> it = mobileKeysList.iterator();
            while (it.hasNext()) {
                this.mobileKeys.activateKey(it.next());
            }
        } catch (Exception unused) {
        }
    }

    private final void deactivateKeysIfPossible(List<? extends MobileKey> mobileKeysList) {
        if (!this.mobileKeys.isEndpointSetupComplete()) {
            KeyNewRelicUtils.logDeactivateKeysError$default(this.newRelicUtils, null, 1, null);
            return;
        }
        try {
            Intrinsics.checkNotNull(mobileKeysList);
            Iterator<? extends MobileKey> it = mobileKeysList.iterator();
            while (it.hasNext()) {
                this.mobileKeys.deactivateKey(it.next());
            }
        } catch (Exception e) {
            this.newRelicUtils.logDeactivateKeysError(ExceptionsKt.stackTraceToString(e));
        }
    }

    private final List<MobileKey> getMobileKeys() {
        try {
            return this.mobileKeys.listMobileKeys();
        } catch (MobileKeysException unused) {
            return null;
        }
    }

    private final void handleLogIn() {
        if (this.preferencesUtils.isUserRegistered(this.authenticationManager.getUserEmail())) {
            List<MobileKey> mobileKeys = getMobileKeys();
            List<MobileKey> list = mobileKeys;
            if (list == null || list.isEmpty()) {
                return;
            }
            activateKeys(mobileKeys);
        }
    }

    private final void handleLogOut() {
        List<MobileKey> mobileKeys = getMobileKeys();
        List<MobileKey> list = mobileKeys;
        if (list == null || list.isEmpty()) {
            return;
        }
        deactivateKeysIfPossible(mobileKeys);
    }

    public void onLogin() {
        handleLogIn();
    }

    public void onLogout() {
        handleLogOut();
    }

    public void onLogoutFromCurrentApp() {
        handleLogOut();
    }

    public void onNewUserData() {
    }

    public /* bridge */ void onStartup(boolean z, @NotNull TrustLevel trustLevel) {
        super.onStartup(z, trustLevel);
    }

    public void showSignIn() {
    }
}
