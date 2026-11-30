package k9;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0015"}, d2 = {"Lk9/a;", "Lk9/f;", "", "query", "", "", "bindArgs", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "Lk9/e;", "statement", "", "b", "(Lk9/e;)V", "a", "Ljava/lang/String;", "[Ljava/lang/Object;", "()Ljava/lang/String;", "sql", "c", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String query;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object[] bindArgs;

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lk9/a$a;", "", "<init>", "()V", "Lk9/e;", "statement", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "arg", "", "a", "(Lk9/e;ILjava/lang/Object;)V", "", "bindArgs", "b", "(Lk9/e;[Ljava/lang/Object;)V", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(e statement, int index, Object arg) {
            if (arg == null) {
                statement.p(index);
                return;
            }
            if (arg instanceof byte[]) {
                statement.e(index, (byte[]) arg);
                return;
            }
            if (arg instanceof Float) {
                statement.I0(index, ((Number) arg).floatValue());
                return;
            }
            if (arg instanceof Double) {
                statement.I0(index, ((Number) arg).doubleValue());
                return;
            }
            if (arg instanceof Long) {
                statement.d(index, ((Number) arg).longValue());
                return;
            }
            if (arg instanceof Integer) {
                statement.d(index, ((Number) arg).intValue());
                return;
            }
            if (arg instanceof Short) {
                statement.d(index, ((Number) arg).shortValue());
                return;
            }
            if (arg instanceof Byte) {
                statement.d(index, ((Number) arg).byteValue());
                return;
            }
            if (arg instanceof String) {
                statement.L(index, (String) arg);
                return;
            }
            if (arg instanceof Boolean) {
                statement.d(index, ((Boolean) arg).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + arg + " at index " + index + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        @JvmStatic
        public final void b(e statement, Object[] bindArgs) {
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

    public a(String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(str, "query");
        this.query = str;
        this.bindArgs = objArr;
    }

    @Override // k9.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getQuery() {
        return this.query;
    }

    @Override // k9.f
    public void b(e statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        INSTANCE.b(statement, this.bindArgs);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        this(str, null);
        Intrinsics.checkNotNullParameter(str, "query");
    }
}
