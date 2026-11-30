package ci;

import ai.h;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0002\u0007\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\u0012\n\u0004\b\t\u0010\r\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0007\u0010\u000eR\u001a\u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0018"}, d2 = {"Lci/f;", "", "Lci/f$b;", "builder", "<init>", "(Lci/f$b;)V", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "id", "", "I", "()I", "getCurrency$annotations", "()V", "currency", "", "c", "F", "()F", "value", com.baidu.mapsdkplatform.comapi.d.a, "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int currency;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float value;

    /* JADX INFO: renamed from: ci.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lci/f$a;", "", "<init>", "()V", "", "value", "", "currency", "Lci/f$b;", "a", "(FLjava/lang/String;)Lci/f$b;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(float value, String currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new b(value, currency);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0001\fB\u001b\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lci/f$b;", "", "", "value", "", "currency", "<init>", "(FLjava/lang/String;)V", "id", "e", "(Ljava/lang/String;)Lci/f$b;", "Lci/f;", "a", "()Lci/f;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "", "b", "I", "()I", "setCurrency", "(I)V", "F", com.baidu.mapsdkplatform.comapi.d.a, "()F", "setValue", "(F)V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private static final aj.c e = new aj.c("TransactionBuilder");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int currency;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private float value;

        public b(float f, String str) {
            Intrinsics.checkNotNullParameter(str, "currency");
            this.value = f;
            h hVar = h.a;
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            int iC = hVar.c(upperCase);
            this.currency = iC;
            if (iC == -1) {
                e.j("Invalid currency string: \"" + str + "\". Transaction currency is set to \"unknown(-1)\".");
            }
        }

        public final f a() {
            return new f(this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        public final b e(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            return this;
        }
    }

    public /* synthetic */ f(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    private f(b bVar) {
        this.id = bVar.getId();
        this.currency = bVar.getCurrency();
        this.value = bVar.getValue();
    }
}
