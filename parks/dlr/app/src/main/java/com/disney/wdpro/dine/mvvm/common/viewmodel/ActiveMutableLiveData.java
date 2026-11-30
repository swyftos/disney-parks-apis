package com.disney.wdpro.dine.mvvm.common.viewmodel;

import androidx.lifecycle.r0;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/viewmodel/ActiveMutableLiveData;", "T", "Landroidx/lifecycle/r0;", "<init>", "()V", "", "onActive", "onInactive", "value", "setValue", "(Ljava/lang/Object;)V", "Ljava/util/Queue;", "queue", "Ljava/util/Queue;", "", "isActive", "Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActiveMutableLiveData<T> extends r0<T> {
    private boolean isActive;

    @NotNull
    private final Queue<T> queue = new LinkedList();

    protected void onActive() {
        this.isActive = true;
        while (!this.queue.isEmpty()) {
            setValue(this.queue.poll());
        }
    }

    protected void onInactive() {
        this.isActive = false;
    }

    public void setValue(T value) {
        if (this.isActive) {
            super.setValue(value);
        } else {
            this.queue.add(value);
        }
    }
}
