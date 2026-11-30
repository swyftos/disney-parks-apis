package com.google.crypto.tink.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class r {
    private static final r b = new r();
    private static final b c = new b();
    private final AtomicReference<m> a = new AtomicReference<>();

    private static class b implements m {
        private b() {
        }

        @Override // com.google.crypto.tink.internal.m
        public m.a a(h hVar, l lVar, String str, String str2) {
            return n.a;
        }
    }

    public static r b() {
        return b;
    }

    public m a() {
        m mVar = this.a.get();
        return mVar == null ? c : mVar;
    }
}
