package org.chromium.base.task;

/* JADX INFO: loaded from: classes10.dex */
class l implements TaskRunnerImpl.a {
    l() {
    }

    public static TaskRunnerImpl.a d() {
        return new l();
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public void a(long j) {
        tm0.a.E(j);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public void b(long j, long j2, int i) {
        tm0.a.G(j, j2, i);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public long c(int i, int i2) {
        return tm0.a.F(i, i2);
    }
}
