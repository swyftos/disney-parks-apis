package com.bumptech.glide.integration.okhttp3;

import ah.h;
import ah.o;
import ah.p;
import ah.s;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import ug.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements o<h, InputStream> {
    private final Call.Factory a;

    /* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.a$a, reason: collision with other inner class name */
    public static class C0142a implements p<h, InputStream> {
        private static volatile Call.Factory b;
        private final Call.Factory a;

        public C0142a() {
            this(a());
        }

        private static Call.Factory a() {
            if (b == null) {
                synchronized (C0142a.class) {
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

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<h, InputStream> e(s sVar) {
            return new a(this.a);
        }

        public C0142a(Call.Factory factory) {
            this.a = factory;
        }
    }

    public a(Call.Factory factory) {
        this.a = factory;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(h hVar, int i, int i2, i iVar) {
        return new o.a<>(hVar, new tg.a(this.a, hVar));
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(h hVar) {
        return true;
    }
}
