package com.disney.wdpro.eservices_ui.key.oauth;

import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.authentication.model.g;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/oauth/OAuthKeyListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "mobileKeys", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;", "newRelicUtils", "<init>", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;)V", "", "Lcom/assaabloy/mobilekeys/api/MobileKey;", "getMobileKeys", "()Ljava/util/List;", "", "handleLogIn", "()V", "handleLogOut", "mobileKeysList", "activateKeys", "(Ljava/util/List;)V", "deactivateKeysIfPossible", "onLogin", "onLogout", "onLogoutFromCurrentApp", "onNewUserData", "showSignIn", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OAuthKeyListener implements OAuthListener {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileKeys mobileKeys;

    @NotNull
    private final KeyNewRelicUtils newRelicUtils;

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @Inject
    public OAuthKeyListener(@NotNull MobileKeys mobileKeys, @NotNull PreferencesUtils preferencesUtils, @NotNull f fVar, @NotNull KeyNewRelicUtils keyNewRelicUtils) {
        Intrinsics.checkNotNullParameter(mobileKeys, "mobileKeys");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(keyNewRelicUtils, "newRelicUtils");
        this.mobileKeys = mobileKeys;
        this.preferencesUtils = preferencesUtils;
        this.authenticationManager = fVar;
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
        if (this.preferencesUtils.isUserRegistered(this.authenticationManager.m())) {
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

    public /* bridge */ void onStartup(boolean z, @NotNull g gVar) {
        super.onStartup(z, gVar);
    }

    public void showSignIn() {
    }
}
