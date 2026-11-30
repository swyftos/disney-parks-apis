package xl0;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lxl0/b;", "Ljava/io/Closeable;", "a", "b", "c", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface b extends Closeable {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lxl0/b$a;", "", "a", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: xl0.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lxl0/b$a$a;", "", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public interface InterfaceC0063a {

            /* JADX INFO: renamed from: xl0.b$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxl0/b$a$a$a;", "Lxl0/b$a$a;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0064a implements InterfaceC0063a {
                public static final C0064a a = new C0064a();

                private C0064a() {
                }
            }
        }

        /* JADX INFO: renamed from: xl0.b$a$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lxl0/b$a$b;", "T", "", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public interface InterfaceC0065b<T> {
        }
    }

    /* JADX INFO: renamed from: xl0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lxl0/b$b;", "Lxl0/b;", "<init>", "()V", "", "close", "Lxl0/b$c;", "b", "Lxl0/b$c;", "getProcessor", "()Lxl0/b$c;", "processor", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0066b implements b {
        public static final C0066b a = new C0066b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final c processor = c.C0067b.a;

        private C0066b() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\r\fJ7\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H&¢\u0006\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lxl0/b$c;", "Lcom/snap/camerakit/ImageProcessor;", "Lxl0/b$a;", "T", "adjustment", "Lcom/snap/camerakit/common/Consumer;", "Lxl0/b$c$c;", "callback", "", "l", "(Lxl0/b$a;Lcom/snap/camerakit/common/Consumer;)V", "", "c", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface c extends ImageProcessor {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            public static /* synthetic */ void c(c cVar, a aVar, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: xl0.d
                        @Override // com.snap.camerakit.common.Consumer
                        public final void accept(Object obj2) {
                            b.c.a.d((b.c.AbstractC0068c) obj2);
                        }
                    };
                }
                cVar.l(aVar, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void d(AbstractC0068c abstractC0068c) {
            }

            public static Closeable e(c cVar, ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
                return ImageProcessor.a.a(cVar, input, set);
            }

            public static Closeable f(c cVar, ImageProcessor.c cVar2, Set<? extends ImageProcessor.c.e> set) {
                return ImageProcessor.a.b(cVar, cVar2, set);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void g(c cVar, a aVar, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: remove");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: xl0.c
                        @Override // com.snap.camerakit.common.Consumer
                        public final void accept(Object obj2) {
                            b.c.a.h((Boolean) obj2);
                        }
                    };
                }
                cVar.c(aVar, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void h(Boolean bool) {
            }
        }

        /* JADX INFO: renamed from: xl0.b$c$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxl0/b$c$b;", "Lxl0/b$c;", "<init>", "()V", "Lxl0/b$a;", "T", "adjustment", "Lcom/snap/camerakit/common/Consumer;", "Lxl0/b$c$c;", "callback", "", "l", "(Lxl0/b$a;Lcom/snap/camerakit/common/Consumer;)V", "", "c", "Lcom/snap/camerakit/ImageProcessor$Input;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/ImageProcessor$Input;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$c;", "output", "connectOutput", "(Lcom/snap/camerakit/ImageProcessor$c;)Ljava/io/Closeable;", "", "Lcom/snap/camerakit/ImageProcessor$Input$b;", "onCapabilitiesRequested", "observeRequiredCapabilities", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0067b implements c {
            public static final C0067b a = new C0067b();

            private C0067b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void e() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void f() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g() {
            }

            @Override // xl0.b.c
            public void c(a adjustment, Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }

            @Override // com.snap.camerakit.ImageProcessor
            public Closeable connectInput(ImageProcessor.Input input) {
                return new Closeable() { // from class: xl0.g
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        b.c.C0067b.e();
                    }
                };
            }

            @Override // com.snap.camerakit.ImageProcessor
            public Closeable connectOutput(ImageProcessor.c output) {
                return new Closeable() { // from class: xl0.f
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        b.c.C0067b.f();
                    }
                };
            }

            @Override // xl0.b.c
            public <T extends a> void l(T adjustment, Consumer<AbstractC0068c<T>> callback) {
                callback.accept(new AbstractC0068c.Unavailable(adjustment));
            }

            @Override // com.snap.camerakit.ImageProcessor
            public Closeable observeRequiredCapabilities(Consumer<Set<ImageProcessor.Input.b>> onCapabilitiesRequested) {
                return new Closeable() { // from class: xl0.e
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        b.c.C0067b.g();
                    }
                };
            }

            @Override // com.snap.camerakit.ImageProcessor
            public Closeable connectInput(ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
                return a.e(this, input, set);
            }

            @Override // com.snap.camerakit.ImageProcessor
            public Closeable connectOutput(ImageProcessor.c cVar, Set<? extends ImageProcessor.c.e> set) {
                return a.f(this, cVar, set);
            }
        }

        /* JADX INFO: renamed from: xl0.b$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lxl0/b$c$c;", "Lxl0/b$a;", "T", "", "<init>", "()V", "a", "b", "Lxl0/b$c$c$a;", "Lxl0/b$c$c$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class AbstractC0068c<T extends a> {

            /* JADX INFO: renamed from: xl0.b$c$c$a, reason: from toString */
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lxl0/b$c$c$a;", "Lxl0/b$a;", "T", "Lxl0/b$c$c;", "adjustment", "Lxl0/b$a$a;", "controller", "<init>", "(Lxl0/b$a;Lxl0/b$a$a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lxl0/b$a;", "()Lxl0/b$a;", "b", "Lxl0/b$a$a;", "()Lxl0/b$a$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Applied<T extends a> extends AbstractC0068c<T> {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final T adjustment;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                private final a.InterfaceC0063a controller;

                public Applied(T t, a.InterfaceC0063a interfaceC0063a) {
                    super(null);
                    this.adjustment = t;
                    this.controller = interfaceC0063a;
                }

                public final T a() {
                    return this.adjustment;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final a.InterfaceC0063a getController() {
                    return this.controller;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!Applied.class.equals(other != null ? other.getClass() : null)) {
                        return false;
                    }
                    Applied applied = (Applied) other;
                    return Objects.equals(this.adjustment, applied.adjustment) && Objects.equals(this.controller, applied.controller);
                }

                public int hashCode() {
                    return (this.adjustment.hashCode() * 31) + this.controller.hashCode();
                }

                public String toString() {
                    return "Applied(adjustment=" + this.adjustment + ", controller=" + this.controller + ')';
                }
            }

            /* JADX INFO: renamed from: xl0.b$c$c$b, reason: collision with other inner class name and from toString */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lxl0/b$c$c$b;", "Lxl0/b$a;", "T", "Lxl0/b$c$c;", "adjustment", "<init>", "(Lxl0/b$a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lxl0/b$a;", "getAdjustment", "()Lxl0/b$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Unavailable<T extends a> extends AbstractC0068c<T> {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final T adjustment;

                public Unavailable(T t) {
                    super(null);
                    this.adjustment = t;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return Unavailable.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.adjustment, ((Unavailable) other).adjustment);
                }

                public int hashCode() {
                    return this.adjustment.hashCode();
                }

                public String toString() {
                    return "Unavailable(adjustment=" + this.adjustment + ')';
                }
            }

            public /* synthetic */ AbstractC0068c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0068c() {
            }
        }

        void c(a adjustment, Consumer<Boolean> callback);

        <T extends a> void l(T adjustment, Consumer<AbstractC0068c<T>> callback);
    }
}
