package rj;

import android.util.LruCache;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0016\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0011*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0013\u001a\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\t*\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u000fJ+\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020#2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%R,\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u0003\u001a\u0004\b(\u0010)R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100¨\u00066"}, d2 = {"Lrj/c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "jsonPath", "Lrj/c$a;", "m", "(Ljava/lang/String;)Lrj/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Ljava/lang/String;)Ljava/util/List;", "s", ResidentOffersDataFactory.EMPTY_STRING, "q", "(Ljava/lang/String;)Z", "K", "V", "Landroid/util/LruCache;", "key", "Lkotlin/Function0;", "block", "l", "(Landroid/util/LruCache;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "p", "(Ljava/util/List;)Ljava/util/List;", "o", "Lrj/b;", "json", "allowObjectNodes", "j", "(Ljava/lang/String;Lrj/b;Z)Ljava/lang/String;", "paths", "Lkotlin/coroutines/CoroutineContext;", "context", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Ljava/util/List;Lkotlin/coroutines/CoroutineContext;)V", "b", "Landroid/util/LruCache;", "getCache", "()Landroid/util/LruCache;", "getCache$annotations", "cache", "Lkotlin/text/Regex;", "c", "Lkotlin/Lazy;", "h", "()Lkotlin/text/Regex;", "bracketsRegex", "d", "n", "validTokenRegex", "a", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJSONPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1#2:183\n1360#3:184\n1446#3,2:185\n766#3:187\n857#3,2:188\n1448#3,3:190\n1549#3:193\n1620#3,3:194\n*S KotlinDebug\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath\n*L\n126#1:184\n126#1:185,2\n132#1:187\n132#1:188,2\n126#1:190,3\n165#1:193\n165#1:194,3\n*E\n"})
public final class c {

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final LruCache<String, a> cache = new LruCache<>(225);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Lazy bracketsRegex = LazyKt.lazy(b.l);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Lazy validTokenRegex = LazyKt.lazy(f.l);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lrj/c$a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "isPathValid", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tokens", "<init>", "(ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean isPathValid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<String> tokens;

        public a(boolean z, List<String> list) {
            Intrinsics.checkNotNullParameter(list, "tokens");
            this.isPathValid = z;
            this.tokens = list;
        }

        @NotNull
        public final List<String> a() {
            return this.tokens;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsPathValid() {
            return this.isPathValid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.isPathValid == aVar.isPathValid && Intrinsics.areEqual(this.tokens, aVar.tokens);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public int hashCode() {
            boolean z = this.isPathValid;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return this.tokens.hashCode() + (r0 * 31);
        }

        @NotNull
        public String toString() {
            return "CachedPath(isPathValid=" + this.isPathValid + ", tokens=" + this.tokens + ')';
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/text/Regex;", "f", "()Lkotlin/text/Regex;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<Regex> {
        public static final b l = new b();

        public b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Regex invoke() {
            return new Regex("[\\[\\]]");
        }
    }

    /* JADX INFO: renamed from: rj.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.error.analysis.util.JSONPath$buildCache$1", f = "JSONPath.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nJSONPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath$buildCache$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1855#2,2:183\n*S KotlinDebug\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath$buildCache$1\n*L\n178#1:183,2\n*E\n"})
    public static final class C0300c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ List<String> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0300c(List<String> list, Continuation<? super C0300c> continuation) {
            super(2, continuation);
            this.p = list;
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0300c(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> list = this.p;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c.a.m((String) it.next());
                }
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/c$a;", "f", "()Lrj/c$a;"}, k = 3, mv = {1, 8, 0})
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.l = str;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            c cVar = c.a;
            return new a(true, cVar.p(cVar.i(this.l)));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/c$a;", "f", "()Lrj/c$a;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nJSONPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath$getOrPutCachedPath$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1726#2,3:183\n*S KotlinDebug\n*F\n+ 1 JSONPath.kt\ncom/contentsquare/android/error/analysis/util/JSONPath$getOrPutCachedPath$1\n*L\n66#1:183,3\n*E\n"})
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.l = str;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            c cVar = c.a;
            List listI = cVar.i(this.l);
            boolean z = false;
            if (cVar.q(this.l) && !StringsKt.endsWith$default(this.l, ".", false, 2, (Object) null)) {
                if (!(listI instanceof Collection) || !listI.isEmpty()) {
                    Iterator it = listI.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                    } while (c.a.n().matches((String) it.next()));
                } else {
                    z = true;
                    break;
                }
            }
            return new a(z, z ? c.a.p(listI) : CollectionsKt.emptyList());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/text/Regex;", "f", "()Lkotlin/text/Regex;"}, k = 3, mv = {1, 8, 0})
    public static final class f extends Lambda implements Function0<Regex> {
        public static final f l = new f();

        public f() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Regex invoke() {
            return new Regex("^([0-9]\\d*|[\\w-]+|('([^']*)'|\"([^\"]*)\"))$");
        }
    }

    private c() {
    }

    public static /* synthetic */ void g(c cVar, List list, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineContext = g1.b();
        }
        cVar.f(list, coroutineContext);
    }

    private final Regex h() {
        return (Regex) bracketsRegex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> i(String jsonPath) {
        Collection collectionListOf;
        List<String> listSplit = h().split(StringsKt.removePrefix(jsonPath, "$"), 0);
        ArrayList arrayList = new ArrayList();
        for (String str : listSplit) {
            if (StringsKt.startsWith$default(str, "'", false, 2, (Object) null) || StringsKt.startsWith$default(str, '\"', false, 2, (Object) null)) {
                collectionListOf = CollectionsKt.listOf(str);
            } else {
                List listSplit$default = StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
                collectionListOf = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (((String) obj).length() > 0) {
                        collectionListOf.add(obj);
                    }
                }
            }
            CollectionsKt.addAll(arrayList, collectionListOf);
        }
        return arrayList;
    }

    public static /* synthetic */ String k(c cVar, String str, rj.b bVar, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return cVar.j(str, bVar, z);
    }

    private final <K, V> V l(LruCache<K, V> lruCache, K k, Function0<? extends V> function0) {
        V v;
        synchronized (cache) {
            v = lruCache.get(k);
            if (v == null) {
                v = (V) function0.invoke();
                lruCache.put(k, v);
            }
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a m(String jsonPath) {
        return (a) l(cache, jsonPath, new e(jsonPath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Regex n() {
        return (Regex) validTokenRegex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> p(List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.removeSurrounding(StringsKt.removeSurrounding((String) it.next(), "'"), "\""));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(String s) {
        Character ch2;
        Stack stack = new Stack();
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            if (cCharAt == '[') {
                stack.push(Character.valueOf(cCharAt));
            } else if (cCharAt == ']' && (stack.isEmpty() || (ch2 = (Character) stack.pop()) == null || ch2.charValue() != '[')) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public final void f(List<String> paths, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        i.d(q0.a(context), (CoroutineContext) null, (r0) null, new C0300c(paths, null), 3, (Object) null);
    }

    @Nullable
    public final String j(String jsonPath, rj.b json, boolean allowObjectNodes) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        if (!StringsKt.isBlank(jsonPath) && json != null && o(jsonPath)) {
            List<String> listA = ((a) l(cache, jsonPath, new d(jsonPath))).a();
            Object jsonObject = json.getJsonObject();
            if (jsonObject == null) {
                jsonObject = json.getJsonArray();
            }
            for (String str : listA) {
                if (jsonObject instanceof JSONObject) {
                    jsonObject = ((JSONObject) jsonObject).opt(str);
                } else if (!(jsonObject instanceof JSONArray) || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    jsonObject = null;
                } else {
                    int iIntValue = intOrNull.intValue();
                    Intrinsics.checkNotNull(jsonObject, "null cannot be cast to non-null type org.json.JSONArray");
                    jsonObject = ((JSONArray) jsonObject).opt(iIntValue);
                }
            }
            if (((!(jsonObject instanceof JSONObject) && !(jsonObject instanceof JSONArray)) || allowObjectNodes) && jsonObject != null) {
                return jsonObject.toString();
            }
        }
        return null;
    }

    public final boolean o(String jsonPath) {
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        return m(jsonPath).getIsPathValid();
    }
}
