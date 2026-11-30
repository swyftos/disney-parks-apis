package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.content.Intent;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001cB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\tH\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\"\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0001¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%¨\u0006'"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/z;", "", "Lcom/adobe/marketing/mobile/assurance/internal/v0;", "authorizingPresentationType", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/v0;)V", "Llc/a;", "assuranceFloatingButton", "(Lcom/adobe/marketing/mobile/assurance/internal/v0;Llc/a;)V", "Landroid/app/Activity;", "currentActivity", "", "h", "(Landroid/app/Activity;)V", "d", "()V", "", "closeCode", "e", "(I)V", "f", "Lcom/adobe/marketing/mobile/assurance/internal/f0$c;", "newState", "g", "(Lcom/adobe/marketing/mobile/assurance/internal/f0$c;)V", "activity", "c", "", "a", "()Z", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "visibility", "", "message", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/j;Ljava/lang/String;)V", "Lcom/adobe/marketing/mobile/assurance/internal/v0;", "Llc/a;", "button", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final v0 authorizingPresentationType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final lc.a button;

    /* JADX WARN: Illegal instructions before constructor call */
    public z(@NotNull v0 v0Var) {
        Intrinsics.checkNotNullParameter(v0Var, "authorizingPresentationType");
        ld.b bVarA = ld.k0.f().a();
        Intrinsics.checkNotNullExpressionValue(bVarA, "getInstance().appContextService");
        this(v0Var, new lc.a(bVarA));
    }

    private final void h(Activity currentActivity) {
        if (currentActivity == null || (currentActivity instanceof AssuranceActivity)) {
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) AssuranceActivity.class);
        intent.addFlags(65536);
        intent.addFlags(131072);
        currentActivity.startActivity(intent);
    }

    @JvmName(name = "isAuthorizingPresentationActive")
    public final boolean a() {
        a.b bVar = (a.b) d.appState.b().getValue();
        if (bVar instanceof a.b.Authorizing) {
            return (this.authorizingPresentationType == v0.PIN && (((a.b.Authorizing) bVar).getAssuranceAuthorization() instanceof a.AbstractC0019a.PinConnect)) || (this.authorizingPresentationType == v0.QUICK_CONNECT && (((a.b.Authorizing) bVar).getAssuranceAuthorization() instanceof a.AbstractC0019a.QuickConnect));
        }
        return false;
    }

    @JvmName(name = "logLocalUI")
    public final void b(@Nullable j visibility, @Nullable String message) {
        if (visibility == null || message == null) {
            return;
        }
        d.appState.d(visibility, message);
    }

    @JvmName(name = "onActivityResumed")
    public final void c(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (e0.f(activity)) {
            if (this.button.c()) {
                this.button.b();
            }
        } else if (this.button.c()) {
            this.button.e();
        }
        if (a()) {
            h(activity);
        }
    }

    @JvmName(name = "onSessionConnected")
    public final void d() {
        d.appState.e(a.b.C0022b.a);
        lc.a aVar = this.button;
        aVar.e();
        aVar.f(true);
        b(j.LOW, "Assurance connection established.");
    }

    @JvmName(name = "onSessionDisconnected")
    public final void e(int closeCode) {
        this.button.d();
        f fVarA = i.a(closeCode);
        if (fVarA == null) {
            d.appState.e(new a.b.Disconnected(null, false, 3, null));
            b(j.LOW, "Assurance disconnected.");
        } else {
            if (a()) {
                return;
            }
            d.appState.e(new a.b.Disconnected(fVarA, false));
            h(ld.k0.f().a().c());
        }
    }

    @JvmName(name = "onSessionReconnecting")
    public final void f() {
        lc.a aVar = this.button;
        aVar.e();
        aVar.f(false);
        b(j.HIGH, "Assurance disconnected, attempting to reconnect ...");
        d.appState.e(new a.b.Disconnected(null, true, 1, null));
    }

    @JvmName(name = "onSessionStateChange")
    public final void g(@NotNull f0.c newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.button.f(newState == f0.c.OPEN);
    }

    public z(@NotNull v0 v0Var, @NotNull lc.a aVar) {
        Intrinsics.checkNotNullParameter(v0Var, "authorizingPresentationType");
        Intrinsics.checkNotNullParameter(aVar, "assuranceFloatingButton");
        this.authorizingPresentationType = v0Var;
        this.button = aVar;
    }
}
