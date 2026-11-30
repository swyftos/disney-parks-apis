package dk0;

import dk0.k;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0006J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ldk0/t;", "Ldk0/k;", "P", "", "processor", "Ljava/io/Closeable;", "a", "(Ldk0/k;)Ljava/io/Closeable;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface t<P extends k> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\b\b\u0001\u0010\t*\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ldk0/t$a;", "Ldk0/t;", "Ldk0/k;", "<init>", "()V", "processor", "Ljava/io/Closeable;", "a", "(Ldk0/k;)Ljava/io/Closeable;", "P", "d", "()Ldk0/t;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements t<k> {
        public static final a a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c() {
        }

        @Override // dk0.t
        public Closeable a(k processor) {
            return new Closeable() { // from class: dk0.s
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    t.a.c();
                }
            };
        }

        public final <P extends k> t<P> d() {
            return a;
        }
    }

    Closeable a(P processor);
}
