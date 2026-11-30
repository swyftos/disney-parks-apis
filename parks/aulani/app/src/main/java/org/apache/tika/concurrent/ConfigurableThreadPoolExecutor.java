package org.apache.tika.concurrent;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ConfigurableThreadPoolExecutor extends ExecutorService {
    void setCorePoolSize(int i);

    void setMaximumPoolSize(int i);
}
