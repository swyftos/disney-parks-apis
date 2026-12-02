package jp.tokyodisneyresort.portalapp.ui.main;

import I8.q0;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: PortalActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/PortalActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/main/a;", "<init>", "()V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "F", "Ljava/lang/String;", "r0", "()Ljava/lang/String;", "M0", "(Ljava/lang/String;)V", "tpsDeepLinkQuery", "", "G", "Z", "isTpsShown", "()Z", "q0", "(Z)V", "H", "isAppAlreadyRunning", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "O0", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "videoState", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PortalActivity extends q0 implements a {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private String tpsDeepLinkQuery;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean isTpsShown;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isAppAlreadyRunning;

    public void B4(q0 q0Var, Intent intent) {
        a.C0119a.a(this, q0Var, intent);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void C0(q0 q0Var, Intent intent) {
        a.C0119a.i(this, q0Var, intent);
    }

    public void C4(Intent intent) {
        a.C0119a.b(this, intent);
    }

    public void D4(q0 q0Var, Intent intent) {
        a.C0119a.c(this, q0Var, intent);
    }

    public void E4(Intent intent) {
        a.C0119a.d(this, intent);
    }

    public void F4(Intent intent) {
        a.C0119a.e(this, intent);
    }

    public void G4(Intent intent) {
        a.C0119a.f(this, intent);
    }

    public void H4(q0 q0Var, Intent intent) {
        a.C0119a.g(this, q0Var, intent);
    }

    public void I4(q0 q0Var, Intent intent) {
        a.C0119a.h(this, q0Var, intent);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void M0(String str) {
        this.tpsDeepLinkQuery = str;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public LoadingVideoFrameLayout.b O0() {
        return LoadingVideoFrameLayout.b.FINISH;
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isAppAlreadyRunning = !isTaskRoot();
        if (isTaskRoot()) {
            Intent intent = new Intent(getIntent());
            intent.setClass(getApplicationContext(), MainActivity.class);
            startActivity(intent);
            finish();
            return;
        }
        X2().K0(getIntent());
        H4(this, getIntent());
        C4(getIntent());
        F4(getIntent());
        B4(this, getIntent());
        I4(this, getIntent());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super.onDestroy();
        if (this.isAppAlreadyRunning) {
            D4(this, getIntent());
            E4(getIntent());
            G4(getIntent());
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void q0(boolean z) {
        this.isTpsShown = z;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    /* JADX INFO: renamed from: r0, reason: from getter */
    public String getTpsDeepLinkQuery() {
        return this.tpsDeepLinkQuery;
    }
}
