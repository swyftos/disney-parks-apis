package ak;

import android.view.View;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class w3<E> {

    @Nullable
    public a<E> a;

    @Nullable
    public a<E> b;

    public static final class a<T> {

        @NotNull
        public final WeakReference<T> a;

        @Nullable
        public a<T> b;

        @Nullable
        public a<T> c;

        public a(@Nullable View view) {
            this.a = new WeakReference<>(view);
        }
    }
}
