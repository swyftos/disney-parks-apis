package p074p;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f19273a;

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private interface b {
        void a(j jVar);

        Object b();

        void c(CaptureRequest captureRequest);
    }

    public q(int i5, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        this.f19273a = new a(i5, list, executor, stateCallback);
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
        this.f19273a.a(jVar);
    }

    public void b(CaptureRequest captureRequest) {
        this.f19273a.c(captureRequest);
    }

    public Object e() {
        return this.f19273a.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f19273a.equals(((q) obj).f19273a);
        }
        return false;
    }

    public int hashCode() {
        return this.f19273a.hashCode();
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f19274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<k> f19275b;

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f19274a = sessionConfiguration;
            this.f19275b = Collections.unmodifiableList(q.d(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // p.q.b
        public void a(j jVar) {
            this.f19274a.setInputConfiguration((InputConfiguration) jVar.a());
        }

        @Override // p.q.b
        public Object b() {
            return this.f19274a;
        }

        @Override // p.q.b
        public void c(CaptureRequest captureRequest) {
            this.f19274a.setSessionParameters(captureRequest);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f19274a, ((a) obj).f19274a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19274a.hashCode();
        }

        a(int i5, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i5, q.c(list), executor, stateCallback));
        }
    }
}
