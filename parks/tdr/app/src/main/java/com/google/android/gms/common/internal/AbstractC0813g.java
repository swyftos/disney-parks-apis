package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0813g<T extends IInterface> extends AbstractC0808b<T> implements com.google.android.gms.common.api.a.f {
    private final C0810d F;
    private final Set G;
    private final Account H;

    @Deprecated
    protected AbstractC0813g(Context context, Looper looper, int i, C0810d c0810d, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        this(context, looper, i, c0810d, (InterfaceC0785d) aVar, (InterfaceC0792k) bVar);
    }

    private final Set k0(Set set) {
        Set<Scope> setJ0 = j0(set);
        Iterator<Scope> it = setJ0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setJ0;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final Set<Scope> C() {
        return this.G;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set<Scope> j() {
        return h() ? this.G : Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final Account u() {
        return this.H;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected Executor w() {
        return null;
    }

    protected AbstractC0813g(Context context, Looper looper, int i, C0810d c0810d, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        this(context, looper, AbstractC0814h.b(context), GoogleApiAvailability.m(), i, c0810d, (InterfaceC0785d) C0819m.l(interfaceC0785d), (InterfaceC0792k) C0819m.l(interfaceC0792k));
    }

    protected AbstractC0813g(Context context, Looper looper, AbstractC0814h abstractC0814h, GoogleApiAvailability googleApiAvailability, int i, C0810d c0810d, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        super(context, looper, abstractC0814h, googleApiAvailability, i, interfaceC0785d == null ? null : new D(interfaceC0785d), interfaceC0792k != null ? new E(interfaceC0792k) : null, c0810d.h());
        this.F = c0810d;
        this.H = c0810d.a();
        this.G = k0(c0810d.c());
    }

    protected Set<Scope> j0(Set<Scope> set) {
        return set;
    }
}
