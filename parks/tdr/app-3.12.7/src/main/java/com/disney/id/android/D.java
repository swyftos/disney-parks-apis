package com.disney.id.android;

import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: InitializationCallbackHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\n\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/D;", "Lcom/disney/id/android/m;", "<init>", "()V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "e", "(Lcom/disney/id/android/P;)V", "Lcom/disney/id/android/Q;", "a", "Lcom/disney/id/android/Q;", "g", "()Lcom/disney/id/android/Q;", "(Lcom/disney/id/android/Q;)V", "stateCallback", "b", "Lcom/disney/id/android/P;", "c", "()Lcom/disney/id/android/P;", "currentState", "Lcom/disney/id/android/tracker/TrackerEventKey;", "Lcom/disney/id/android/tracker/TrackerEventKey;", "d", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "f", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "trackerEventKey", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class D implements InterfaceC2549m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Q stateCallback;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private P currentState = P.Initializing;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TrackerEventKey trackerEventKey;

    @Override // com.disney.id.android.InterfaceC2549m
    public void a(Q q10) {
        this.stateCallback = q10;
    }

    @Override // com.disney.id.android.InterfaceC2549m
    public void b(P p10) {
        C4448t.f(p10, "<set-?>");
        this.currentState = p10;
    }

    @Override // com.disney.id.android.InterfaceC2549m
    /* JADX INFO: renamed from: c, reason: from getter */
    public P getCurrentState() {
        return this.currentState;
    }

    @Override // com.disney.id.android.InterfaceC2549m
    /* JADX INFO: renamed from: d, reason: from getter */
    public TrackerEventKey getTrackerEventKey() {
        return this.trackerEventKey;
    }

    @Override // com.disney.id.android.InterfaceC2549m
    public void e(P state) {
        C4448t.f(state, "state");
        b(state);
        Q stateCallback = getStateCallback();
        if (stateCallback != null) {
            stateCallback.a(state);
        }
        if (state == P.PermanentFailure || state == P.Ready) {
            a(null);
        }
    }

    @Override // com.disney.id.android.InterfaceC2549m
    public void f(TrackerEventKey trackerEventKey) {
        this.trackerEventKey = trackerEventKey;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public Q getStateCallback() {
        return this.stateCallback;
    }
}
