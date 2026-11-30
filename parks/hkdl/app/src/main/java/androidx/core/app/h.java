package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public abstract class h extends Service {
    static final boolean DEBUG = false;
    static final String TAG = "JobIntentService";
    g mCompatWorkEnqueuer;
    a mCurProcessor;
    b mJobImpl;
    static final Object sLock = new Object();
    static final HashMap<ComponentName, g> sClassWorkEnqueuer = new HashMap<>();
    boolean mInterruptIfStopped = DEBUG;
    boolean mStopped = DEBUG;
    boolean mDestroyed = DEBUG;
    final ArrayList<c> mCompatQueue = null;

    final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                d dVarDequeueWork = h.this.dequeueWork();
                if (dVarDequeueWork == null) {
                    return null;
                }
                h.this.onHandleWork(dVarDequeueWork.getIntent());
                dVarDequeueWork.complete();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r6) {
            h.this.processorFinished();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r6) {
            h.this.processorFinished();
        }
    }

    interface b {
        IBinder a();

        d b();
    }

    final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f7235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7236b;

        c(Intent intent, int i6) {
            this.f7235a = intent;
            this.f7236b = i6;
        }

        @Override // androidx.core.app.h.d
        public void complete() {
            h.this.stopSelf(this.f7236b);
        }

        @Override // androidx.core.app.h.d
        public Intent getIntent() {
            return this.f7235a;
        }
    }

    interface d {
        void complete();

        Intent getIntent();
    }

    static final class e extends JobServiceEngine implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f7238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f7239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        JobParameters f7240c;

        final class a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final JobWorkItem f7241a;

            a(JobWorkItem jobWorkItem) {
                this.f7241a = jobWorkItem;
            }

            @Override // androidx.core.app.h.d
            public void complete() {
                synchronized (e.this.f7239b) {
                    try {
                        JobParameters jobParameters = e.this.f7240c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f7241a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.h.d
            public Intent getIntent() {
                return this.f7241a.getIntent();
            }
        }

        e(h hVar) {
            super(hVar);
            this.f7239b = new Object();
            this.f7238a = hVar;
        }

        @Override // androidx.core.app.h.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.h.b
        public d b() {
            synchronized (this.f7239b) {
                try {
                    JobParameters jobParameters = this.f7240c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f7238a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f7240c = jobParameters;
            this.f7238a.ensureProcessorRunningLocked(h.DEBUG);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zDoStopCurrentWork = this.f7238a.doStopCurrentWork();
            synchronized (this.f7239b) {
                this.f7240c = null;
            }
            return zDoStopCurrentWork;
        }
    }

    static final class f extends g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final JobInfo f7243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final JobScheduler f7244e;

        f(Context context, ComponentName componentName, int i6) {
            super(componentName);
            b(i6);
            this.f7243d = new JobInfo.Builder(i6, this.f7245a).setOverrideDeadline(0L).build();
            this.f7244e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.h.g
        void a(Intent intent) {
            this.f7244e.enqueue(this.f7243d, new JobWorkItem(intent));
        }
    }

    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f7245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7247c;

        g(ComponentName componentName) {
            this.f7245a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i6) {
            if (!this.f7246b) {
                this.f7246b = true;
                this.f7247c = i6;
            } else {
                if (this.f7247c == i6) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i6 + " is different than previous " + this.f7247c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public static void enqueueWork(Context context, Class<?> cls, int i6, Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i6, intent);
    }

    static g getWorkEnqueuer(Context context, ComponentName componentName, boolean z6, int i6) {
        HashMap<ComponentName, g> map = sClassWorkEnqueuer;
        g gVar = map.get(componentName);
        if (gVar != null) {
            return gVar;
        }
        if (!z6) {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        f fVar = new f(context, componentName, i6);
        map.put(componentName, fVar);
        return fVar;
    }

    d dequeueWork() {
        b bVar = this.mJobImpl;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.mCompatQueue) {
            try {
                if (this.mCompatQueue.size() <= 0) {
                    return null;
                }
                return this.mCompatQueue.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean doStopCurrentWork() {
        a aVar = this.mCurProcessor;
        if (aVar != null) {
            aVar.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    void ensureProcessorRunningLocked(boolean z6) {
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new a();
            g gVar = this.mCompatWorkEnqueuer;
            if (gVar != null && z6) {
                gVar.d();
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.mJobImpl;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mJobImpl = new e(this);
        this.mCompatWorkEnqueuer = null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<c> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mDestroyed = true;
                this.mCompatWorkEnqueuer.c();
            }
        }
    }

    protected abstract void onHandleWork(Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        if (this.mCompatQueue == null) {
            return 2;
        }
        this.mCompatWorkEnqueuer.e();
        synchronized (this.mCompatQueue) {
            ArrayList<c> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new c(intent, i7));
            ensureProcessorRunningLocked(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    void processorFinished() {
        ArrayList<c> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.mCurProcessor = null;
                    ArrayList<c> arrayList2 = this.mCompatQueue;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        ensureProcessorRunningLocked(DEBUG);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setInterruptIfStopped(boolean z6) {
        this.mInterruptIfStopped = z6;
    }

    public static void enqueueWork(Context context, ComponentName componentName, int i6, Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (sLock) {
            g workEnqueuer = getWorkEnqueuer(context, componentName, true, i6);
            workEnqueuer.b(i6);
            workEnqueuer.a(intent);
        }
    }
}
