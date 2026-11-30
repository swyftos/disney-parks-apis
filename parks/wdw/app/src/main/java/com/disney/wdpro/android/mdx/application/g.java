package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import android.os.SystemClock;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.google.common.collect.t1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
public class g {
    private final com.disney.wdpro.analytics.o crashHelper;
    private final Context mContext;
    private final Map<k, Object> mSharedData = Collections.synchronizedMap(t1.s(k.class));
    private final Map<k, Long> mSharedDataElapsedTimes = Collections.synchronizedMap(new EnumMap(k.class));
    private final Map<k, Long> mSharedDataSystemTimes = Collections.synchronizedMap(new EnumMap(k.class));
    private final c5 mdxSecretConfig;

    @Inject
    public g(Context context, com.disney.wdpro.analytics.o oVar, c5 c5Var) {
        this.mContext = context;
        this.crashHelper = oVar;
        this.mdxSecretConfig = c5Var;
    }

    private void c(k kVar) {
        File file = new File(d(), kVar.name() + ".ser");
        if (file.exists()) {
            file.delete();
        }
    }

    private File d() {
        return this.mContext.getDir("session", 0);
    }

    private void f(k kVar) throws IOException {
        File file = new File(d(), kVar.name() + ".ser");
        rb0.g gVarB = rb0.g.b();
        try {
            ObjectOutputStream objectOutputStream = (ObjectOutputStream) gVarB.c(new ObjectOutputStream((FileOutputStream) gVarB.c(new FileOutputStream(file))));
            objectOutputStream.writeObject(this.mSharedData.get(kVar));
            objectOutputStream.writeLong(this.mSharedDataElapsedTimes.get(kVar).longValue());
            objectOutputStream.writeLong(this.mSharedDataSystemTimes.get(kVar).longValue());
            gVarB.close();
        } catch (Throwable th) {
            try {
                throw gVarB.l(th);
            } catch (Throwable th2) {
                gVarB.close();
                throw th2;
            }
        }
    }

    private void i(k kVar, Object obj) {
        if (obj == null) {
            g(kVar);
            return;
        }
        this.mSharedData.put(kVar, obj);
        this.mSharedDataElapsedTimes.put(kVar, Long.valueOf(SystemClock.elapsedRealtime()));
        this.mSharedDataSystemTimes.put(kVar, Long.valueOf(System.currentTimeMillis()));
        if (kVar.isSerializable()) {
            try {
                f(kVar);
            } catch (IOException e) {
                this.crashHelper.logHandledException(e);
                kVar.name();
            }
        }
    }

    public void a() {
        this.mSharedData.clear();
        this.mSharedDataElapsedTimes.clear();
        this.mSharedDataSystemTimes.clear();
    }

    public void b() {
        for (k kVar : k.values()) {
            if (kVar.isSessionManaged()) {
                i(kVar, null);
            }
        }
    }

    protected void e() throws IOException {
        for (k kVar : k.values()) {
            if (kVar.isSerializable()) {
                File file = new File(d(), kVar.name() + ".ser");
                if (file.exists()) {
                    rb0.g gVarB = rb0.g.b();
                    try {
                        try {
                            kVar.name();
                            file.getAbsolutePath();
                            ObjectInputStream objectInputStream = (ObjectInputStream) gVarB.c(new ObjectInputStream((FileInputStream) gVarB.c(new FileInputStream(file))));
                            Object object = objectInputStream.readObject();
                            long j = objectInputStream.readLong();
                            long j2 = objectInputStream.readLong();
                            this.mSharedData.put(kVar, object);
                            this.mSharedDataElapsedTimes.put(kVar, Long.valueOf(j));
                            this.mSharedDataSystemTimes.put(kVar, Long.valueOf(j2));
                        } catch (Exception e) {
                            kVar.name();
                            gVarB.l(e);
                        }
                        gVarB.close();
                    } catch (Throwable th) {
                        gVarB.close();
                        throw th;
                    }
                }
            }
        }
    }

    public void g(k kVar) {
        this.mSharedData.remove(kVar);
        this.mSharedDataElapsedTimes.remove(kVar);
        this.mSharedDataSystemTimes.remove(kVar);
        if (kVar.isSerializable()) {
            c(kVar);
        }
    }

    public void h(int i) {
        i(k.MAGIC_BANDS_ORDERS_NUMBER, Integer.valueOf(i));
    }
}
