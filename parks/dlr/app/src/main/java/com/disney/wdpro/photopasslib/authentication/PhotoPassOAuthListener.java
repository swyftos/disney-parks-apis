package com.disney.wdpro.photopasslib.authentication;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.wdpro.httpclient.authentication.model.g;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopasslib/authentication/PhotoPassOAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "showSignIn", "", "onNewUserData", "onLogoutFromCurrentApp", "onLogout", "onLogin", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassOAuthListener implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public PhotoPassOAuthListener(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public void onLogin() {
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public void onLogout() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.context).edit();
        editorEdit.remove(PhotoPassExtensionsUtils.USER_PHOTO_PASS_ID);
        editorEdit.remove(PhotoPassExtensionsUtils.GUEST_FILTER_OPTIONS);
        editorEdit.remove(PhotoPassExtensionsUtils.ARPLUS_TUTORIAL_SEEN);
        editorEdit.remove(PhotoPassExtensionsUtils.SHOWN_TOOLTIP_BUBBLE);
        editorEdit.remove(PhotoPassExtensionsUtils.GUEST_LEFT_LEGACY);
        editorEdit.remove(PhotoPassExtensionsUtils.FIRST_TIME_ON_EXPLORE_FLOW);
        editorEdit.remove(PhotoPassExtensionsUtils.AR_PLUS_UNLOCKED_LENSES);
        editorEdit.apply();
        GalleryViewModel.INSTANCE.resetFriendsFamilyIncluded();
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public void onLogoutFromCurrentApp() {
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public void onNewUserData() {
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public /* bridge */ void onStartup(boolean z, @NotNull g gVar) {
        super.onStartup(z, gVar);
    }

    @Override // com.disney.wdpro.profile_ui.authentication.OAuthListener
    public void showSignIn() {
    }
}
