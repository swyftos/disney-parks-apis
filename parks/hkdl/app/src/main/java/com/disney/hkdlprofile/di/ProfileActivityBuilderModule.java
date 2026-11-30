package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.WebViewLifecyclePluginActivity;
import com.disney.hkdlprofile.common.HKDLBaseActivity;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.profile.views.ProfileQrCodeActivity;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlprofile/di/ProfileActivityBuilderModule;", "", "<init>", "()V", "contributesSignInActivity", "Lcom/disney/hkdlprofile/login/views/SignInActivity;", "contributesWebLoginActivity", "Lcom/disney/hkdlprofile/weblogin/WebLoginActivity;", "contributesWebViewLifecyclePluginActivity", "Lcom/disney/hkdlprofile/WebViewLifecyclePluginActivity;", "contributesProfileQrCodeActivity", "Lcom/disney/hkdlprofile/profile/views/ProfileQrCodeActivity;", "contributesHKDLBaseActivity", "Lcom/disney/hkdlprofile/common/HKDLBaseActivity;", "contributesHKDLProfileWebServices", "Lcom/disney/hkdlprofile/webview/HKDLProfileWebServices;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileActivityBuilderModule {
    public abstract HKDLBaseActivity contributesHKDLBaseActivity();

    public abstract HKDLProfileWebServices contributesHKDLProfileWebServices();

    public abstract ProfileQrCodeActivity contributesProfileQrCodeActivity();

    public abstract SignInActivity contributesSignInActivity();

    public abstract WebLoginActivity contributesWebLoginActivity();

    public abstract WebViewLifecyclePluginActivity contributesWebViewLifecyclePluginActivity();
}
