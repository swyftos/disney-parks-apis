package kotlin;

import android.os.Bundle;
import p144kotlin.jvm.internal.C4440k;
import p314y0.e;

/* JADX INFO: renamed from: N1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LN1/e;", "", "", "destinationId", "LN1/w;", "navOptions", "Landroid/os/Bundle;", "defaultArguments", "<init>", "(ILN1/w;Landroid/os/Bundle;)V", "a", "I", "b", "()I", "LN1/w;", "c", "()LN1/w;", "e", "(LN1/w;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "d", "(Landroid/os/Bundle;)V", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class C1657e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int destinationId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private w navOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArguments;

    public C1657e(int i10, w wVar, Bundle bundle) {
        this.destinationId = i10;
        this.navOptions = wVar;
        this.defaultArguments = bundle;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getDefaultArguments() {
        return this.defaultArguments;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestinationId() {
        return this.destinationId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final w getNavOptions() {
        return this.navOptions;
    }

    public final void d(Bundle bundle) {
        this.defaultArguments = bundle;
    }

    public final void e(w wVar) {
        this.navOptions = wVar;
    }

    public /* synthetic */ C1657e(int i10, w wVar, Bundle bundle, int i11, C4440k c4440k) {
        this(i10, (i11 & 2) != 0 ? null : wVar, (i11 & 4) != 0 ? null : bundle);
    }
}
