package R8;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: DebugOpenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"LR8/c;", "", "", "state", "", "isOpen", "<init>", "(Ljava/lang/String;IILjava/lang/Boolean;)V", "a", "I", "b", "()I", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "c", "d", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum c {
    NORMAL(0, null),
    OPEN(1, Boolean.TRUE),
    CLOSE(2, Boolean.FALSE);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f10725g = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Boolean isOpen;

    c(int i10, Boolean bool) {
        this.state = i10;
        this.isOpen = bool;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsOpen() {
        return this.isOpen;
    }
}
