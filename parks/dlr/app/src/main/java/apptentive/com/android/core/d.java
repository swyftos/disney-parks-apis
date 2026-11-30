package apptentive.com.android.core;

import android.os.Looper;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/core/d;", "Lapptentive/com/android/core/o;", "", "tag", "<init>", "(Ljava/lang/String;)V", "", "throwable", "d", "(Ljava/lang/Throwable;)Ljava/lang/String;", "Lfb/e;", "logLevel", "message", "", "a", "(Lfb/e;Ljava/lang/String;)V", "c", "(Lfb/e;Ljava/lang/Throwable;)V", "", "b", "()Z", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class d implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final a f7982b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String tag;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/core/d$a;", "", "<init>", "()V", "Lfb/e;", "logLevel", "", "a", "(Lfb/e;)I", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: apptentive.com.android.core.d$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0105a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7984a;

            static {
                int[] iArr = new int[fb.e.values().length];
                try {
                    iArr[fb.e.Verbose.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[fb.e.Debug.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[fb.e.Info.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[fb.e.Warning.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[fb.e.Error.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f7984a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final int a(@NotNull fb.e logLevel) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            int i6 = C0105a.f7984a[logLevel.ordinal()];
            if (i6 == 1) {
                return 2;
            }
            if (i6 == 2) {
                return 3;
            }
            if (i6 == 3) {
                return 4;
            }
            if (i6 == 4) {
                return 5;
            }
            if (i6 == 5) {
                return 6;
            }
            throw new NoWhenBranchMatchedException();
        }

        private a() {
        }
    }

    public d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "tag");
        this.tag = str;
    }

    private final String d(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "writer.toString()");
        return string;
    }

    @Override // apptentive.com.android.core.o
    public void a(@NotNull fb.e logLevel, @NotNull String message) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.println(f7982b.a(logLevel), this.tag, message);
    }

    @Override // apptentive.com.android.core.o
    public boolean b() {
        return Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
    }

    @Override // apptentive.com.android.core.o
    public void c(@NotNull fb.e logLevel, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        a(logLevel, d(throwable));
    }
}
