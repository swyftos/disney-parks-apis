package com.baidu.mapauto.auth;

import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.mapauto.auth.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ILicenseAuthListener b;
    public final /* synthetic */ AuthCore.AuthParam c;
    public final /* synthetic */ AuthCore d;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.a$a, reason: collision with other inner class name */
    public class RunnableC0090a implements Runnable {
        public final /* synthetic */ Map a;
        public final /* synthetic */ BaseLicenseAuthDataStandardProcess b;
        public final /* synthetic */ AtomicReference c;
        public final /* synthetic */ CountDownLatch d;

        public RunnableC0090a(HashMap map, BaseLicenseAuthDataStandardProcess baseLicenseAuthDataStandardProcess, AtomicReference atomicReference, CountDownLatch countDownLatch) {
            this.a = map;
            this.b = baseLicenseAuthDataStandardProcess;
            this.c = atomicReference;
            this.d = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.util.concurrent.CountDownLatch] */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    this.a.putAll(this.b.a(a.this.c.a()));
                } catch (BaseLicenseAuthDataStandardProcess.ProcessException e) {
                    this.c.set(e);
                }
            } finally {
                this.d.countDown();
            }
        }
    }

    public a(AuthCore authCore, int i, AuthCore.b bVar, AuthCore.AuthParam authParam) {
        this.d = authCore;
        this.a = i;
        this.b = bVar;
        this.c = authParam;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (AuthCore.class) {
            try {
                ArrayList arrayList = new ArrayList(2);
                if ((this.a & 1) == 1) {
                    arrayList.add(this.d.e);
                    LogUtil.getInstance().i(AuthCore.TAG, "添加 license file 授权流程");
                }
                if ((this.a & 2) == 2) {
                    arrayList.add(this.d.f);
                    LogUtil.getInstance().i(AuthCore.TAG, "添加 license function 授权流程");
                }
                if (arrayList.isEmpty()) {
                    this.b.onSuccess(new HashMap(0));
                    return;
                }
                HashMap map = new HashMap();
                CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
                AtomicReference atomicReference = new AtomicReference();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a aVar = this;
                    this.d.d.submit(aVar.new RunnableC0090a(map, (BaseLicenseAuthDataStandardProcess) it.next(), atomicReference, countDownLatch));
                    this = aVar;
                }
                a aVar2 = this;
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    atomicReference.set(new BaseLicenseAuthDataStandardProcess.ProcessException(ErrorCode.CODE_INNER_ERROR, "获取数据取消异常"));
                }
                BaseLicenseAuthDataStandardProcess.ProcessException processException = (BaseLicenseAuthDataStandardProcess.ProcessException) atomicReference.get();
                if (processException != null) {
                    aVar2.b.onError(processException.getCode(), processException.getMessage(), processException);
                } else {
                    aVar2.b.onSuccess(map);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
