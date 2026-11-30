package nj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mj.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aM\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lwi/b;", ResidentOffersDataFactory.EMPTY_STRING, "enabled", "Lmj/a;", "aggregatedRules", "Ljj/b;", "symmetricCryptor", "Lmj/h;", "lazyBodyHolder", "Lmj/d;", "telemetrySender", "b", "(Lwi/b;ZLmj/a;Ljj/b;Lmj/h;Lmj/d;)Lwi/b;", "encrypted", "Lmj/e;", "type", "Lkotlin/Function0;", "Lrj/b;", "json", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lmj/a;Lmj/d;ZLmj/e;Lkotlin/jvm/functions/Function0;)Ljava/util/Map;", "bodyAttrVal", "d", "(Ljava/lang/String;Lmj/d;Lmj/e;)Ljava/lang/String;", "data", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljj/b;Ljava/util/Map;)[B", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nBodyAttributeCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BodyAttributeCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/BodyAttributeCollectorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1855#2,2:128\n1#3:130\n*S KotlinDebug\n*F\n+ 1 BodyAttributeCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/BodyAttributeCollectorKt\n*L\n83#1:128,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: nj.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class C0272a extends Lambda implements Function0<rj.b> {
        final /* synthetic */ h l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0272a(h hVar) {
            super(0);
            this.l = hVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            return this.l.a();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<rj.b> {
        final /* synthetic */ h l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h hVar) {
            super(0);
            this.l = hVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            return this.l.b();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function0<rj.b> {
        final /* synthetic */ h l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar) {
            super(0);
            this.l = hVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            return this.l.a();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class d extends Lambda implements Function0<rj.b> {
        final /* synthetic */ h l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(h hVar) {
            super(0);
            this.l = hVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            return this.l.b();
        }
    }

    private static final Map<String, String> a(mj.a aVar, mj.d dVar, boolean z, mj.e eVar, Function0<rj.b> function0) {
        List<JsonConfig.ApiErrorsV2.BodyAttributePath> listB = aVar.b(z, eVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (JsonConfig.ApiErrorsV2.BodyAttributePath bodyAttributePath : listB) {
            String strD = d(rj.c.k(rj.c.a, bodyAttributePath.getPath(), (rj.b) function0.invoke(), false, 4, null), dVar, eVar);
            if (strD != null) {
                linkedHashMap.put(bodyAttributePath.getPath(), strD);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    @NotNull
    public static final wi.b b(wi.b bVar, boolean z, mj.a aVar, jj.b bVar2, h hVar, mj.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(hVar, "lazyBodyHolder");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        if (!z) {
            ij.a aVar2 = ij.a.a;
            return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, aVar2.e(), c(bVar2, aVar2.e()), aVar2.e(), c(bVar2, aVar2.e()), null, null, 205520895, null);
        }
        mj.e eVar = mj.e.REQUEST;
        Map<String, String> mapA = a(aVar, dVar, false, eVar, new C0272a(hVar));
        mj.e eVar2 = mj.e.RESPONSE;
        Map<String, String> mapA2 = a(aVar, dVar, false, eVar2, new b(hVar));
        Map<String, String> mapA3 = a(aVar, dVar, true, eVar, new c(hVar));
        Map<String, String> mapA4 = a(aVar, dVar, true, eVar2, new d(hVar));
        return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, mapA != null ? rj.e.a(mapA) : null, c(bVar2, mapA3), mapA2 != null ? rj.e.a(mapA2) : null, c(bVar2, mapA4), null, null, 205520895, null);
    }

    private static final byte[] c(jj.b bVar, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        String string = JSONObjectInstrumentation.toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(data).toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bVar.a(bytes);
    }

    private static final String d(String str, mj.d dVar, mj.e eVar) {
        if (str == null || str.length() <= 100) {
            return str;
        }
        dVar.c(eVar == mj.e.REQUEST ? "request_body_attribute_value_max_size_exceeded" : "response_body_attribute_value_max_size_exceeded", str.length(), 100L);
        return StringsKt.take(str, 99) + (char) 8230;
    }
}
