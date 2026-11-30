package yj;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nCustomErrorEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomErrorEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/CustomErrorEvent\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,76:1\n215#2,2:77\n*S KotlinDebug\n*F\n+ 1 CustomErrorEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/CustomErrorEvent\n*L\n37#1:77,2\n*E\n"})
public final class hb extends ri.a {
    public final String n;
    public final String o;
    public final Long p;
    public final Map<String, String> q;

    public static final class a extends ri.a.AbstractC0243a<hb> {
        public String k;
        public String l;
        public Long m;
        public Map<String, String> n;

        public a() {
            super(25);
            this.n = MapsKt.emptyMap();
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new hb(this);
        }
    }

    public static final class b extends Lambda implements Function1<Map.Entry<? extends String, ? extends String>, CharSequence> {
        public static final b a = new b();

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

    @Override // ri.a
    public final void m() {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(this.q.entrySet(), 10), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.a, 30, (Object) null);
        aj.c cVarA = ri.a.INSTANCE.a();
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
