package ak;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nCustomErrorEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomErrorEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/CustomErrorEvent\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,76:1\n215#2,2:77\n*S KotlinDebug\n*F\n+ 1 CustomErrorEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/CustomErrorEvent\n*L\n37#1:77,2\n*E\n"})
public final class hb extends ti.a {

    @Nullable
    public final String n;

    @Nullable
    public final String o;

    @Nullable
    public final Long p;

    @NotNull
    public final Map<String, String> q;

    public static final class a extends ti.a.AbstractC0313a<hb> {

        @Nullable
        public String k;

        @Nullable
        public String l;

        @Nullable
        public Long m;

        @NotNull
        public Map<String, String> n;

        public a() {
            super(25);
            this.n = MapsKt.emptyMap();
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new hb(this);
        }
    }

    public static final class b extends Lambda implements Function1<Map.Entry<? extends String, ? extends String>, CharSequence> {
        public static final b l = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return ((String) entry.getKey()) + ':' + ((String) entry.getValue());
        }
    }

    public hb(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
    }

    @Override // ti.a
    public final void m() {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(this.q.entrySet(), 10), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.l, 30, (Object) null);
        cj.c cVarA = ti.a.INSTANCE.a();
        StringBuilder sb = new StringBuilder("Custom Error (from ");
        sb.append(this.o);
        sb.append(") : ");
        String str = this.n;
        sb.append(str != null ? StringsKt.take(str, 100) : null);
        sb.append(" - Attributes: [");
        sb.append(strJoinToString$default);
        sb.append(']');
        cVarA.j(sb.toString());
    }
}
