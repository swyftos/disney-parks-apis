package com.snap.camerakit.extension;

import android.content.Context;
import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.y7;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0007\b\t\nJ\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/extension/Extension;", "T", "", "extend", "Lcom/snap/camerakit/extension/Extension$Point;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "(Ljava/lang/Object;)Lcom/snap/camerakit/extension/Extension$Point;", "Point", "Registry", "ScopedRegistry", "Transformer", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Extension<T> {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u0006*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u0006R\u0012\u0010\u0003\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Point;", "T", "Ljava/io/Closeable;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "getValue", "()Ljava/lang/Object;", "Companion", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Point<T> extends Closeable {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0002\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0005H\u0007¢\u0006\u0002\u0010\bJ-\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0002\u0010\u0005*\u00020\u00012\u0006\u0010\u0007\u001a\u0002H\u00052\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\nJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0002\u0010\u0005*\u00020\u00012\u0006\u0010\u0007\u001a\u0002H\u0005H\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Point$Companion;", "", "()V", "from", "Lcom/snap/camerakit/extension/Extension$Point;", "T", "Ljava/io/Closeable;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "(Ljava/io/Closeable;)Lcom/snap/camerakit/extension/Extension$Point;", "closeable", "(Ljava/lang/Object;Ljava/io/Closeable;)Lcom/snap/camerakit/extension/Extension$Point;", "just", "(Ljava/lang/Object;)Lcom/snap/camerakit/extension/Extension$Point;", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final <T> Point<T> from(T value, Closeable closeable) {
                vc0.j(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                vc0.j(closeable, "closeable");
                return new a(value, closeable);
            }

            public final <T> Point<T> just(T value) {
                vc0.j(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                return new b(value);
            }

            /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;)Lcom/snap/camerakit/extension/Extension$Point<TT;>; */
            public final Point from(Closeable value) {
                vc0.j(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                return from(value, value);
            }
        }

        /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;)Lcom/snap/camerakit/extension/Extension$Point<TT;>; */
        static Point from(Closeable closeable) {
            return INSTANCE.from(closeable);
        }

        static <T> Point<T> just(T t) {
            return INSTANCE.just(t);
        }

        T getValue();

        static <T> Point<T> from(T t, Closeable closeable) {
            return INSTANCE.from(t, closeable);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010J?\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u0002H\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\tH'¢\u0006\u0002\u0010\nJ(\u0010\u000b\u001a\u00020\f\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00040\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Registry;", "", "extend", "Lcom/snap/camerakit/extension/Extension$Point;", "T", "extendable", "identifier", "", "onExtend", "Lcom/snap/camerakit/extension/Extension$Transformer;", "(Ljava/lang/Object;Ljava/lang/String;Lcom/snap/camerakit/extension/Extension$Transformer;)Lcom/snap/camerakit/extension/Extension$Point;", "register", "Ljava/io/Closeable;", "extension", "Lcom/snap/camerakit/extension/Extension;", "Companion", "Initializer", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Registry {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J-\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0001\u0010\t*\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u0002H\tH\u0007¢\u0006\u0002\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048B@BX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Registry$Companion;", "", "()V", "<set-?>", "Lcom/snap/camerakit/extension/Extension$Registry;", "INSTANCE", "getOrNull", "with", "Lcom/snap/camerakit/extension/Extension$ScopedRegistry;", "S", "identifier", "", "scope", "(Lcom/snap/camerakit/extension/Extension$Registry;Ljava/lang/String;Ljava/lang/Object;)Lcom/snap/camerakit/extension/Extension$ScopedRegistry;", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static Registry INSTANCE;

            private Companion() {
            }

            public final Registry getOrNull() {
                return INSTANCE;
            }

            public final <S> ScopedRegistry<S> with(Registry registry, String str, S s) {
                vc0.j(registry, "<this>");
                vc0.j(str, "identifier");
                return new c(registry, str, s);
            }
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Point extend$default(Registry registry, Object obj, String str, Transformer transformer, int i, Object obj2) {
                if (obj2 != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extend");
                }
                if ((i & 4) != 0) {
                    transformer = null;
                }
                return registry.extend(obj, str, transformer);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Registry$Initializer;", "Lv9/a;", "Lcom/snap/camerakit/extension/Extension$Registry;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)Lcom/snap/camerakit/extension/Extension$Registry;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Initializer implements v9.a<Registry> {
            public List<Class<? extends v9.a<?>>> dependencies() {
                return y7.a;
            }

            /* JADX INFO: renamed from: create, reason: merged with bridge method [inline-methods] */
            public Registry m347create(Context context) {
                vc0.j(context, "context");
                h hVar = new h();
                Companion companion = Registry.INSTANCE;
                Companion.INSTANCE = hVar;
                return hVar;
            }
        }

        static Registry getOrNull() {
            return INSTANCE.getOrNull();
        }

        static <S> ScopedRegistry<S> with(Registry registry, String str, S s) {
            return INSTANCE.with(registry, str, s);
        }

        <T> Point<T> extend(T extendable, String identifier, Transformer<T> onExtend);

        <T> Closeable register(Extension<T> extension, String identifier);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u00022\u00020\u0003R\u0012\u0010\u0004\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/extension/Extension$ScopedRegistry;", "S", "Lcom/snap/camerakit/extension/Extension$Registry;", "Ljava/io/Closeable;", "scope", "getScope", "()Ljava/lang/Object;", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ScopedRegistry<S> extends Registry, Closeable {
        S getScope();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J$\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H¦\u0002¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/extension/Extension$Transformer;", "T", "", "invoke", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "extension", "Lcom/snap/camerakit/extension/Extension;", "(Ljava/lang/Object;Lcom/snap/camerakit/extension/Extension;)Ljava/lang/Object;", "camera-kit-extension-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Transformer<T> {
        T invoke(T value, Extension<T> extension);
    }

    Point<T> extend(T value);
}
