package com.disney.wdpro.sag.authentication;

import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/authentication/ScanAndGoAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "session", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;)V", "onNewUserData", "", "onLogoutFromCurrentApp", "onLogout", "onLogin", "showSignIn", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoAuthListener implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoSession session;

    @Inject
    public ScanAndGoAuthListener(@NotNull ScanAndGoSession scanAndGoSession) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        this.session = scanAndGoSession;
    }

    public void onLogin() {
    }

    public void onLogout() {
        this.session.finish();
    }

    public void onLogoutFromCurrentApp() {
    }

    public void onNewUserData() {
    }

    public void showSignIn() {
    }
}
