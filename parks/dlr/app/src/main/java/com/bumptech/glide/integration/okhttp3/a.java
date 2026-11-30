package com.bumptech.glide.integration.okhttp3;

import dh.g;
import dh.n;
import dh.o;
import dh.r;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import xg.h;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a implements n<g, InputStream> {
    private final Call.Factory a;

    /* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.a$a, reason: collision with other inner class name */
    public static class C0120a implements o<g, InputStream> {
        private static volatile Call.Factory b;
        private final Call.Factory a;

        public C0120a() {
            this(a());
        }

        private static Call.Factory a() {
            if (b == null) {
                synchronized (C0120a.class) {
                    try {
                        if (b == null) {
                            b = new OkHttpClient();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return b;
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<g, InputStream> c(r rVar) {
            return new a(this.a);
        }

        public C0120a(Call.Factory factory) {
            this.a = factory;
        }
    }

    public a(Call.Factory factory) {
        this.a = factory;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(g gVar, int i, int i2, h hVar) {
        return new n.a<>(gVar, new wg.a(this.a, gVar));
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(g gVar) {
        return true;
    }
}
