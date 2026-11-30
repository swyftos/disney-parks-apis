package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.NfcAdapter;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00030\u00030\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/c;", "Lcom/disney/wdpro/hawkeye/headless/nfc/b;", "Landroidx/lifecycle/d0;", "Landroidx/appcompat/app/d;", "activity", "Lcom/disney/wdpro/hawkeye/headless/nfc/b$a;", "config", "<init>", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/hawkeye/headless/nfc/b$a;)V", "Landroid/nfc/NfcAdapter;", "nfcAdapter", "Lcom/disney/wdpro/hawkeye/headless/nfc/e;", "c", "(Landroidx/appcompat/app/d;Landroid/nfc/NfcAdapter;)Lcom/disney/wdpro/hawkeye/headless/nfc/e;", "b", "(Landroidx/appcompat/app/d;)Landroid/nfc/NfcAdapter;", "Lcom/disney/wdpro/hawkeye/headless/nfc/b$c;", "a", "()Lcom/disney/wdpro/hawkeye/headless/nfc/b$c;", StringUtils.EMPTY, "onDestroy", "()V", "Lcom/disney/wdpro/hawkeye/headless/nfc/b$a;", "nfcScanner", "Lcom/disney/wdpro/hawkeye/headless/nfc/e;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "weakRefActivity", "Ljava/lang/ref/WeakReference;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b, d0 {

    @NotNull
    private final b.Config config;

    @Nullable
    private e nfcScanner;

    @NotNull
    private final WeakReference<androidx.appcompat.app.d> weakRefActivity;

    public c(@NotNull androidx.appcompat.app.d dVar, @NotNull b.Config config) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.weakRefActivity = new WeakReference<>(dVar);
        if (config.getAutoLifecycle()) {
            dVar.getLifecycle().a(this);
        }
    }

    private final NfcAdapter b(androidx.appcompat.app.d activity) {
        return NfcAdapter.getDefaultAdapter(activity);
    }

    private final e c(androidx.appcompat.app.d activity, NfcAdapter nfcAdapter) {
        e eVar = this.nfcScanner;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(activity, nfcAdapter, new e.Config(this.config.getAutoLifecycle(), this.config.getNfcTagDecoder()));
        eVar2.b();
        this.nfcScanner = eVar2;
        return eVar2;
    }

    @Override // com.disney.wdpro.hawkeye.headless.nfc.b
    @NotNull
    public b.c a() {
        androidx.appcompat.app.d dVar = this.weakRefActivity.get();
        if (dVar == null) {
            return new b.c.Failure(b.AbstractC0064b.c.INSTANCE);
        }
        NfcAdapter nfcAdapterB = b(dVar);
        if (nfcAdapterB != null && nfcAdapterB.isEnabled()) {
            return new b.c.Success(c(dVar, nfcAdapterB));
        }
        if (nfcAdapterB == null) {
            return new b.c.Failure(b.AbstractC0064b.a.INSTANCE);
        }
        return !nfcAdapterB.isEnabled() ? new b.c.Failure(b.AbstractC0064b.C0065b.INSTANCE) : new b.c.Failure(b.AbstractC0064b.c.INSTANCE);
    }

    @t0(u.a.ON_DESTROY)
    public final void onDestroy() {
        e eVar = this.nfcScanner;
        if (eVar != null) {
            eVar.d();
        }
        this.nfcScanner = null;
    }

    public /* synthetic */ c(androidx.appcompat.app.d dVar, b.Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i & 2) != 0 ? new b.Config(false, null, 3, null) : config);
    }
}
