package r9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lr9/a;", "Lr9/f;", ResidentOffersDataFactory.EMPTY_STRING, "query", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "bindArgs", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "Lr9/e;", "statement", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lr9/e;)V", "a", "Ljava/lang/String;", "b", "[Ljava/lang/Object;", "()Ljava/lang/String;", "sql", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String query;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Object[] bindArgs;

    /* JADX INFO: renamed from: r9.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lr9/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lr9/e;", "statement", ResidentOffersDataFactory.EMPTY_STRING, "index", "arg", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lr9/e;ILjava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "bindArgs", "b", "(Lr9/e;[Ljava/lang/Object;)V", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(e statement, int index, Object arg) {
            if (arg == null) {
                statement.h(index);
                return;
            }
            if (arg instanceof byte[]) {
                statement.g(index, (byte[]) arg);
                return;
            }
            if (arg instanceof Float) {
                statement.i(index, ((Number) arg).floatValue());
                return;
            }
            if (arg instanceof Double) {
                statement.i(index, ((Number) arg).doubleValue());
                return;
            }
            if (arg instanceof Long) {
                statement.f(index, ((Number) arg).longValue());
                return;
            }
            if (arg instanceof Integer) {
                statement.f(index, ((Number) arg).intValue());
                return;
            }
            if (arg instanceof Short) {
                statement.f(index, ((Number) arg).shortValue());
                return;
            }
            if (arg instanceof Byte) {
                statement.f(index, ((Number) arg).byteValue());
                return;
            }
            if (arg instanceof String) {
                statement.P(index, (String) arg);
                return;
            }
            if (arg instanceof Boolean) {
                statement.f(index, ((Boolean) arg).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + arg + " at index " + index + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        @JvmStatic
        public final void b(@NotNull e statement, @Nullable Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (bindArgs == null) {
                return;
            }
            int length = bindArgs.length;
            int i = 0;
            while (i < length) {
                Object obj = bindArgs[i];
                i++;
                a(statement, i, obj);
            }
        }

        private Companion() {
        }
    }

    public a(@NotNull String str, @Nullable Object[] objArr) {
        Intrinsics.checkNotNullParameter(str, "query");
        this.query = str;
        this.bindArgs = objArr;
    }

    @Override // r9.f
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getQuery() {
        return this.query;
    }

    @Override // r9.f
    public void c(@NotNull e statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        INSTANCE.b(statement, this.bindArgs);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String str) {
        this(str, null);
        Intrinsics.checkNotNullParameter(str, "query");
    }
}
