package jp.tokyodisneyresort.portalapp.ui.main;

import H8.p0;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: PortalActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/PortalActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/main/a;", "<init>", "()V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "E", "Ljava/lang/String;", "t0", "()Ljava/lang/String;", "L0", "(Ljava/lang/String;)V", "tpsDeepLinkQuery", "", "F", "Z", "isTpsShown", "()Z", "s0", "(Z)V", "G", "isAppAlreadyRunning", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "N0", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "videoState", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortalActivity extends p0 implements a {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private String tpsDeepLinkQuery;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean isTpsShown;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean isAppAlreadyRunning;

    public void A4(Intent intent) {
        a.C0388a.b(this, intent);
    }

    public void B4(p0 p0Var, Intent intent) {
        a.C0388a.c(this, p0Var, intent);
    }

    public void C4(Intent intent) {
        a.C0388a.d(this, intent);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void D0(p0 p0Var, Intent intent) {
        a.C0388a.i(this, p0Var, intent);
    }

    public void D4(Intent intent) {
        a.C0388a.e(this, intent);
    }

    public void E4(Intent intent) {
        a.C0388a.f(this, intent);
    }

    public void F4(p0 p0Var, Intent intent) {
        a.C0388a.g(this, p0Var, intent);
    }

    public void G4(p0 p0Var, Intent intent) {
        a.C0388a.h(this, p0Var, intent);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void L0(String str) {
        this.tpsDeepLinkQuery = str;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public LoadingVideoFrameLayout.b N0() {
        return LoadingVideoFrameLayout.b.FINISH;
    }

    @Override // H8.p0
    public View U2() {
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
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
        W2().K0(getIntent());
        F4(this, getIntent());
        A4(getIntent());
        D4(getIntent());
        z4(this, getIntent());
        G4(this, getIntent());
        finish();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.isAppAlreadyRunning) {
            B4(this, getIntent());
            C4(getIntent());
            E4(getIntent());
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void s0(boolean z10) {
        this.isTpsShown = z10;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getTpsDeepLinkQuery() {
        return this.tpsDeepLinkQuery;
    }

    public void z4(p0 p0Var, Intent intent) {
        a.C0388a.a(this, p0Var, intent);
    }
}
