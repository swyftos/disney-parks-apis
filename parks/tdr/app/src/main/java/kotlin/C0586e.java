package kotlin;

import android.os.Bundle;
import kotlin.jvm.internal.k;
import p123z0.e;

/* JADX INFO: renamed from: O1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LO1/e;", "", "", "destinationId", "LO1/w;", "navOptions", "Landroid/os/Bundle;", "defaultArguments", "<init>", "(ILO1/w;Landroid/os/Bundle;)V", "a", "I", "b", "()I", "LO1/w;", "c", "()LO1/w;", "e", "(LO1/w;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "d", "(Landroid/os/Bundle;)V", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class C0586e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int destinationId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private w navOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArguments;

    public C0586e(int i5, w wVar, Bundle bundle) {
        this.destinationId = i5;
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

    public /* synthetic */ C0586e(int i5, w wVar, Bundle bundle, int i6, k kVar) {
        this(i5, (i6 & 2) != 0 ? null : wVar, (i6 & 4) != 0 ? null : bundle);
    }
}
