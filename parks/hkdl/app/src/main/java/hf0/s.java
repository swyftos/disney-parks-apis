package hf0;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0005\u0006\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lhf0/s;", MMEConstants.EMPTY, "<init>", "()V", "a", "c", "b", "Lhf0/s$b;", "Lhf0/s$c;", "launchdarkly-android-client-sdk_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: hf0.s$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhf0/s$a;", MMEConstants.EMPTY, "<init>", "()V", "Lhf0/s$c;", "b", "()Lhf0/s$c;", MMEConstants.EMPTY, "failures", "Lhf0/s$b;", "a", "(Ljava/util/List;)Lhf0/s$b;", "launchdarkly-android-client-sdk_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Failure a(List<Object> failures) {
            Intrinsics.checkNotNullParameter(failures, "failures");
            return new Failure(failures);
        }

        @JvmStatic
        public final c b() {
            return c.b;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: hf0.s$b, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lhf0/s$b;", "Lhf0/s;", MMEConstants.EMPTY, MMEConstants.EMPTY, "failures", "<init>", "(Ljava/util/List;)V", MMEConstants.EMPTY, "toString", "()Ljava/lang/String;", MMEConstants.EMPTY, "hashCode", "()I", "other", MMEConstants.EMPTY, "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/util/List;", "getFailures", "()Ljava/util/List;", "launchdarkly-android-client-sdk_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class Failure extends s {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<Object> failures;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(List<Object> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "failures");
            this.failures = list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.failures, ((Failure) other).failures);
        }

        public int hashCode() {
            return this.failures.hashCode();
        }

        public String toString() {
            return "Failure(failures=" + this.failures + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhf0/s$c;", "Lhf0/s;", "<init>", "()V", "launchdarkly-android-client-sdk_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class c extends s {
        public static final c b = new c();

        private c() {
            super(null);
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final Failure a(List<Object> list) {
        return INSTANCE.a(list);
    }

    @JvmStatic
    public static final c b() {
        return INSTANCE.b();
    }

    private s() {
    }
}
