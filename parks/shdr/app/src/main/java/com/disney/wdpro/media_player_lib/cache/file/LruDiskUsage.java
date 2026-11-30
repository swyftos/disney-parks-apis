package com.disney.wdpro.media_player_lib.cache.file;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class LruDiskUsage implements DiskUsage {
    private final ExecutorService workerThread = Executors.newSingleThreadExecutor();

    private class TouchCallable implements Callable {
        private final File file;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public TouchCallable(File file) {
            this.file = file;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidCall;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            LruDiskUsage.this.touchInBackground(this.file);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    private long countTotalSize(List list) {
        Iterator it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        return length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void touchInBackground(File file) throws IOException {
        Files.setLastModifiedNow(file);
        trim(Files.getLruListFiles(file.getParentFile()));
    }

    private void trim(List list) {
        long jCountTotalSize = countTotalSize(list);
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (!accept(file, jCountTotalSize, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jCountTotalSize -= length;
                    file.toString();
                } else {
                    file.toString();
                }
            }
        }
    }

    protected abstract boolean accept(File file, long j, int i);

    @Override // com.disney.wdpro.media_player_lib.cache.file.DiskUsage
    public void touch(File file) {
        this.workerThread.submit(new TouchCallable(file));
    }
}
