package p196p;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionConfigurationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f49824a;

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private interface b {
        void a(j jVar);

        Object b();

        void c(CaptureRequest captureRequest);
    }

    public q(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        this.f49824a = new a(i10, list, executor, stateCallback);
    }

    public static List<OutputConfiguration> c(List<k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().h());
        }
        return arrayList;
    }

    static List<k> d(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k.i(it.next()));
        }
        return arrayList;
    }

    public void a(j jVar) {
        this.f49824a.a(jVar);
    }

    public void b(CaptureRequest captureRequest) {
        this.f49824a.c(captureRequest);
    }

    public Object e() {
        return this.f49824a.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f49824a.equals(((q) obj).f49824a);
        }
        return false;
    }

    public int hashCode() {
        return this.f49824a.hashCode();
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f49825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<k> f49826b;

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f49825a = sessionConfiguration;
            this.f49826b = Collections.unmodifiableList(q.d(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // p.q.b
        public void a(j jVar) {
            this.f49825a.setInputConfiguration((InputConfiguration) jVar.a());
        }

        @Override // p.q.b
        public Object b() {
            return this.f49825a;
        }

        @Override // p.q.b
        public void c(CaptureRequest captureRequest) {
            this.f49825a.setSessionParameters(captureRequest);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f49825a, ((a) obj).f49825a);
            }
            return false;
        }

        public int hashCode() {
            return this.f49825a.hashCode();
        }

        a(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, q.c(list), executor, stateCallback));
        }
    }
}
