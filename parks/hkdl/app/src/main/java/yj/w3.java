package yj;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w3<E> {
    public a<E> a;
    public a<E> b;

    public static final class a<T> {
        public final WeakReference<T> a;
        public a<T> b;
        public a<T> c;

        public a(View view) {
            this.a = new WeakReference<>(view);
        }
    }
}
