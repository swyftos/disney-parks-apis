package com.baidu.mshield.x0.h;

import android.content.Context;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static volatile long a;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.h.a$a, reason: collision with other inner class name */
    public class C0113a extends com.baidu.mshield.x0.d.h.b {
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ int e;

        public C0113a(a aVar, int i, long j, Context context, int i2) {
            this.b = i;
            this.c = j;
            this.d = context;
            this.e = i2;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            try {
                if (this.b != 1) {
                    EngineImpl.getInstance(this.d).uccs(this.e, this.b);
                    return;
                }
                synchronized (a.class) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (a.a == 0 || jCurrentTimeMillis - a.a >= this.c) {
                            long unused = a.a = jCurrentTimeMillis;
                            EngineImpl.getInstance(this.d).uccs(this.e, this.b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                d.a(th3);
            }
        }
    }

    public void a(Context context, int i, int i2, long j) {
        com.baidu.mshield.x0.d.h.d.b().a(new C0113a(this, i2, j, context, i));
    }
}
