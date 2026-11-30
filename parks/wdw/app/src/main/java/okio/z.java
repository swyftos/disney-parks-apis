package okio;

import apptentive.com.android.feedback.Apptentive;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR)\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Ldc/z;", "", "<init>", "()V", "", "Ldc/i;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "f", "()Ljava/util/List;", "fetchers", "Ldc/f;", "c", "e", "decoders", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class z {

    @NotNull
    public static final z a = new z();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Lazy fetchers = LazyKt.lazy(new Function0() { // from class: dc.x
        public final Object invoke() {
            return z.d();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Lazy decoders = LazyKt.lazy(new Function0() { // from class: dc.y
        public final Object invoke() {
            return z.c();
        }
    });

    private z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        return c.c(SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(f.class, f.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d() {
        return c.c(SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(i.class, i.class.getClassLoader()).iterator())));
    }

    @NotNull
    public final List<f> e() {
        return (List) decoders.getValue();
    }

    @NotNull
    public final List<i<?>> f() {
        return (List) fetchers.getValue();
    }
}
