package org.chromium.base.task;

import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class m extends TaskRunnerImpl implements j {
    public m(int i) {
        super(i, "UiThreadTaskRunner", 2);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    protected boolean j(Runnable runnable, long j) {
        if (!PostTask.c(this.a)) {
            return false;
        }
        ThreadUtils.d().postDelayed(runnable, j);
        return true;
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    protected void k() {
        if (PostTask.c(this.a)) {
            ThreadUtils.d().post(this.e);
        }
    }
}
