package ej;

import com.baidu.platform.comapi.map.MapController;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lej/q;", "T", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "(Ljava/lang/Object;)V", MapController.ITEM_LAYER_TAG, "b", "Lej/q;", "()Lej/q;", com.baidu.mapsdkplatform.comapi.d.a, "(Lej/q;)V", "next", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class q<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private T item;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private q<T> next;

    public final T a() {
        return this.item;
    }

    public final q<T> b() {
        return this.next;
    }

    public final void c(T t) {
        this.item = t;
    }

    public final void d(q<T> qVar) {
        this.next = qVar;
    }

    public String toString() {
        return "RecyclerWrapper{item=" + this.item + ", next=" + this.next + '}';
    }
}
