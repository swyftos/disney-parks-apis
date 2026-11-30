package p000lb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Llb/o;", "", "", "mimeType", "Lokio/BufferedSource;", "source", "", "e", "(Ljava/lang/String;Lokio/BufferedSource;)Z", "a", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public interface o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @JvmField
    @NotNull
    public static final o b = new o() { // from class: lb.l
        @Override // p000lb.o
        public final boolean e(String str, BufferedSource bufferedSource) {
            return o.g(str, bufferedSource);
        }
    };

    @JvmField
    @NotNull
    public static final o c = new o() { // from class: lb.m
        @Override // p000lb.o
        public final boolean e(String str, BufferedSource bufferedSource) {
            return o.c(str, bufferedSource);
        }
    };

    @JvmField
    @NotNull
    public static final o d = new o() { // from class: lb.n
        @Override // p000lb.o
        public final boolean e(String str, BufferedSource bufferedSource) {
            return o.f(str, bufferedSource);
        }
    };

    /* JADX INFO: renamed from: lb.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Llb/o$a;", "", "<init>", "()V", "Llb/o;", "IGNORE", "Llb/o;", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean c(String str, BufferedSource bufferedSource) {
        if (str != null) {
            return Intrinsics.areEqual(str, "image/jpeg") || Intrinsics.areEqual(str, "image/webp") || Intrinsics.areEqual(str, "image/heic") || Intrinsics.areEqual(str, "image/heif");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean f(String str, BufferedSource bufferedSource) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean g(String str, BufferedSource bufferedSource) {
        return false;
    }

    boolean e(@Nullable String mimeType, @NotNull BufferedSource source);
}
