package com.disney.id.android;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: GuestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/A;", "Lcom/disney/id/android/k;", "<init>", "()V", "Lcom/disney/id/android/Guest;", "get", "()Lcom/disney/id/android/Guest;", "guest", "Lza/G;", "b", "(Lcom/disney/id/android/Guest;)V", "", "c", "()Ljava/lang/String;", "refreshToken", "f", "(Ljava/lang/String;)V", "Lm6/k;", "e", "()Lm6/k;", "token", "a", "(Lm6/k;)V", "d", "Lcom/disney/id/android/Guest;", "Ljava/lang/String;", "externalRefreshToken", "Lm6/k;", "transientToken", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class A implements InterfaceC2542k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Guest guest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String externalRefreshToken;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p165m6.k transientToken;

    @Override // com.disney.id.android.InterfaceC2542k
    public void a(p165m6.k token) {
        this.transientToken = token;
    }

    @Override // com.disney.id.android.InterfaceC2542k
    public void b(Guest guest) {
        this.guest = guest;
    }

    @Override // com.disney.id.android.InterfaceC2542k
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getExternalRefreshToken() {
        return this.externalRefreshToken;
    }

    @Override // com.disney.id.android.InterfaceC2542k
    public void d() {
        f(null);
        a(null);
    }

    @Override // com.disney.id.android.InterfaceC2542k
    /* JADX INFO: renamed from: e, reason: from getter */
    public p165m6.k getTransientToken() {
        return this.transientToken;
    }

    @Override // com.disney.id.android.InterfaceC2542k
    public void f(String refreshToken) {
        this.externalRefreshToken = refreshToken;
    }

    @Override // com.disney.id.android.InterfaceC2542k
    public Guest get() {
        Guest guest = this.guest;
        if (guest != null) {
            return guest.copy$OneID_release();
        }
        return null;
    }
}
