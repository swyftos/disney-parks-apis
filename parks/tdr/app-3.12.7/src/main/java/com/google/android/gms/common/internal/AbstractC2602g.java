package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2602g<T extends IInterface> extends AbstractC2597b<T> implements com.google.android.gms.common.api.a.f {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C2599d f26718F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Set f26719G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Account f26720H;

    @Deprecated
    protected AbstractC2602g(Context context, Looper looper, int i10, C2599d c2599d, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        this(context, looper, i10, c2599d, (InterfaceC2574d) aVar, (InterfaceC2581k) bVar);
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

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final Set<Scope> C() {
        return this.f26719G;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set<Scope> j() {
        return h() ? this.f26719G : Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final Account u() {
        return this.f26720H;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected Executor w() {
        return null;
    }

    protected AbstractC2602g(Context context, Looper looper, int i10, C2599d c2599d, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        this(context, looper, AbstractC2603h.b(context), GoogleApiAvailability.m(), i10, c2599d, (InterfaceC2574d) C2608m.l(interfaceC2574d), (InterfaceC2581k) C2608m.l(interfaceC2581k));
    }

    protected AbstractC2602g(Context context, Looper looper, AbstractC2603h abstractC2603h, GoogleApiAvailability googleApiAvailability, int i10, C2599d c2599d, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        super(context, looper, abstractC2603h, googleApiAvailability, i10, interfaceC2574d == null ? null : new D(interfaceC2574d), interfaceC2581k != null ? new E(interfaceC2581k) : null, c2599d.h());
        this.f26718F = c2599d;
        this.f26720H = c2599d.a();
        this.f26719G = k0(c2599d.c());
    }

    protected Set<Scope> j0(Set<Scope> set) {
        return set;
    }
}
