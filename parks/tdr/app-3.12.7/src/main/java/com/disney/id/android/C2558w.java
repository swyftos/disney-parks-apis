package com.disney.id.android;

import U3.C1869d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConfigHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/w;", "Lcom/disney/id/android/f;", "<init>", "()V", "Lcom/disney/id/android/d;", "get", "()Lcom/disney/id/android/d;", "config", "Lza/G;", "a", "(Lcom/disney/id/android/d;)V", "", "b", "()Z", "Lcom/disney/id/android/d;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2558w implements InterfaceC2537f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private C2535d config;

    public C2558w() {
        C1869d.a().F(this);
    }

    @Override // com.disney.id.android.InterfaceC2537f
    public void a(C2535d config) {
        C4448t.f(config, "config");
        this.config = config;
    }

    @Override // com.disney.id.android.InterfaceC2537f
    public boolean b() {
        return this.config != null;
    }

    @Override // com.disney.id.android.InterfaceC2537f
    public C2535d get() throws NotInitialized {
        C2535d c2535d = this.config;
        if (c2535d != null) {
            return c2535d;
        }
        throw new NotInitialized("OneID has not been initialized yet. No Config");
    }
}
