package xi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00172\u00020\u0001:\u0002\u000b\u000eB!\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0018"}, d2 = {"Lxi/b;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/Class;", "heapClass", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "isEnabled", "<init>", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/reflect/Method;", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/reflect/Method;)Ljava/lang/Long;", "Lxi/b$b;", "b", "()Lxi/b$b;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/reflect/Method;", "getSessionIdMethod", "c", "getUserIdMethod", "d", "getEnvironmentIdMethod", "e", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function0<Boolean> isEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private Method getSessionIdMethod;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Method getUserIdMethod;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private Method getEnvironmentIdMethod;

    /* JADX INFO: renamed from: xi.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lxi/b$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "sessionId", "userId", "appId", "<init>", "(JJJ)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class C0333b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long sessionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long userId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final long appId;

        public C0333b(long j, long j2, long j3) {
            this.sessionId = j;
            this.userId = j2;
            this.appId = j3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAppId() {
            return this.appId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getUserId() {
            return this.userId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0333b)) {
                return false;
            }
            C0333b c0333b = (C0333b) other;
            return this.sessionId == c0333b.sessionId && this.userId == c0333b.userId && this.appId == c0333b.appId;
        }

        public int hashCode() {
            return Long.hashCode(this.appId) + ((Long.hashCode(this.userId) + (Long.hashCode(this.sessionId) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "HeapMetadata(sessionId=" + this.sessionId + ", userId=" + this.userId + ", appId=" + this.appId + ')';
        }
    }

    public b(Class<?> cls, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(cls, "heapClass");
        Intrinsics.checkNotNullParameter(function0, "isEnabled");
        this.isEnabled = function0;
        this.getSessionIdMethod = cls.getDeclaredMethod("getSessionId", null);
        this.getUserIdMethod = cls.getDeclaredMethod("getUserId", null);
        this.getEnvironmentIdMethod = cls.getDeclaredMethod("getEnvironmentId", null);
    }

    private final Long a(Method method) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = method.invoke(null, null);
        String str = objInvoke instanceof String ? (String) objInvoke : null;
        if (str != null) {
            return StringsKt.toLongOrNull(str);
        }
        return null;
    }

    @Nullable
    public final C0333b b() {
        if (((Boolean) this.isEnabled.invoke()).booleanValue()) {
            Method method = this.getSessionIdMethod;
            Long lA = method != null ? a(method) : null;
            Method method2 = this.getUserIdMethod;
            Long lA2 = method2 != null ? a(method2) : null;
            Method method3 = this.getEnvironmentIdMethod;
            Long lA3 = method3 != null ? a(method3) : null;
            if (lA != null && lA2 != null && lA3 != null) {
                return new C0333b(lA.longValue(), lA2.longValue(), lA3.longValue());
            }
        }
        return null;
    }
}
