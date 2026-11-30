package mj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0016BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0017R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b)\u0010(R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b$\u0010(¨\u0006*"}, d2 = {"Lmj/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "shouldCollectQueryParams", "shouldCollectResponseBody", "shouldCollectRequestBody", "shouldCollectStandardHeaders", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", "bodyAttributes", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", "customHeaders", ResidentOffersDataFactory.EMPTY_STRING, "matchingBodyContents", "<init>", "(ZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "encrypted", "Lmj/e;", "type", "b", "(ZLmj/e;)Ljava/util/List;", "c", "a", "()Z", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "g", "f", "d", "h", "Ljava/util/List;", "getBodyAttributes", "()Ljava/util/List;", "getCustomHeaders", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAggregatedRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AggregatedRules.kt\ncom/contentsquare/android/error/analysis/apierror/v2/AggregatedRules\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n766#2:98\n857#2,2:99\n766#2:101\n857#2,2:102\n1747#2,3:104\n1747#2,3:107\n*S KotlinDebug\n*F\n+ 1 AggregatedRules.kt\ncom/contentsquare/android/error/analysis/apierror/v2/AggregatedRules\n*L\n75#1:98\n75#1:99,2\n84#1:101\n84#1:102,2\n90#1:104,3\n91#1:107,3\n*E\n"})
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean shouldCollectQueryParams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean shouldCollectResponseBody;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean shouldCollectRequestBody;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean shouldCollectStandardHeaders;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final List<JsonConfig.ApiErrorsV2.BodyAttributePath> bodyAttributes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final List<JsonConfig.ApiErrorsV2.CustomHeader> customHeaders;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final List<String> matchingBodyContents;

    /* JADX INFO: renamed from: mj.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u001b\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006%"}, d2 = {"Lmj/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "collect", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Z)V", "g", "f", "h", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", "attributes", "a", "(Ljava/util/List;)V", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", "headers", "b", ResidentOffersDataFactory.EMPTY_STRING, "matchingBodyContent", "c", "(Ljava/lang/String;)V", "Lmj/a;", "d", "()Lmj/a;", "Z", "shouldCollectQueryParams", "shouldCollectResponseBody", "shouldCollectRequestBody", "shouldCollectStandardHeaders", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/Set;", "bodyAttributes", "customHeaders", "matchingBodyContents", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0265a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean shouldCollectQueryParams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean shouldCollectResponseBody;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean shouldCollectRequestBody;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean shouldCollectStandardHeaders;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final Set<JsonConfig.ApiErrorsV2.BodyAttributePath> bodyAttributes = new LinkedHashSet();

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private final Set<JsonConfig.ApiErrorsV2.CustomHeader> customHeaders = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private final Set<String> matchingBodyContents = new LinkedHashSet();

        public final void a(List<JsonConfig.ApiErrorsV2.BodyAttributePath> attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.bodyAttributes.addAll(attributes);
        }

        public final void b(List<JsonConfig.ApiErrorsV2.CustomHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.customHeaders.addAll(headers);
        }

        public final void c(String matchingBodyContent) {
            Intrinsics.checkNotNullParameter(matchingBodyContent, "matchingBodyContent");
            this.matchingBodyContents.add(matchingBodyContent);
        }

        @NotNull
        public final a d() {
            return new a(this.shouldCollectQueryParams, this.shouldCollectResponseBody, this.shouldCollectRequestBody, this.shouldCollectStandardHeaders, CollectionsKt.toList(this.bodyAttributes), CollectionsKt.toList(this.customHeaders), CollectionsKt.toList(this.matchingBodyContents));
        }

        public final void e(boolean collect) {
            if (collect) {
                this.shouldCollectQueryParams = true;
            }
        }

        public final void f(boolean collect) {
            if (collect) {
                this.shouldCollectRequestBody = true;
            }
        }

        public final void g(boolean collect) {
            if (collect) {
                this.shouldCollectResponseBody = true;
            }
        }

        public final void h(boolean collect) {
            if (collect) {
                this.shouldCollectStandardHeaders = true;
            }
        }
    }

    public a(boolean z, boolean z2, boolean z3, boolean z4, List<JsonConfig.ApiErrorsV2.BodyAttributePath> list, List<JsonConfig.ApiErrorsV2.CustomHeader> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(list, "bodyAttributes");
        Intrinsics.checkNotNullParameter(list2, "customHeaders");
        Intrinsics.checkNotNullParameter(list3, "matchingBodyContents");
        this.shouldCollectQueryParams = z;
        this.shouldCollectResponseBody = z2;
        this.shouldCollectRequestBody = z3;
        this.shouldCollectStandardHeaders = z4;
        this.bodyAttributes = list;
        this.customHeaders = list2;
        this.matchingBodyContents = list3;
    }

    public final boolean a() {
        List<JsonConfig.ApiErrorsV2.CustomHeader> list = this.customHeaders;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((JsonConfig.ApiErrorsV2.CustomHeader) it.next()).getEncrypted()) {
                    return true;
                }
            }
        }
        List<JsonConfig.ApiErrorsV2.BodyAttributePath> list2 = this.bodyAttributes;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((JsonConfig.ApiErrorsV2.BodyAttributePath) it2.next()).getEncrypted()) {
                    return true;
                }
            }
        }
        return this.shouldCollectResponseBody || this.shouldCollectRequestBody || this.shouldCollectQueryParams;
    }

    @NotNull
    public final List<JsonConfig.ApiErrorsV2.BodyAttributePath> b(boolean encrypted, e type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<JsonConfig.ApiErrorsV2.BodyAttributePath> list = this.bodyAttributes;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            JsonConfig.ApiErrorsV2.BodyAttributePath bodyAttributePath = (JsonConfig.ApiErrorsV2.BodyAttributePath) obj;
            if (bodyAttributePath.getEncrypted() == encrypted && (Intrinsics.areEqual(bodyAttributePath.getType(), e.REQUEST_RESPONSE.getValue()) || Intrinsics.areEqual(bodyAttributePath.getType(), type.getValue()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<JsonConfig.ApiErrorsV2.CustomHeader> c(boolean encrypted, e type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<JsonConfig.ApiErrorsV2.CustomHeader> list = this.customHeaders;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            JsonConfig.ApiErrorsV2.CustomHeader customHeader = (JsonConfig.ApiErrorsV2.CustomHeader) obj;
            if (customHeader.getEncrypted() == encrypted && (Intrinsics.areEqual(customHeader.getType(), e.REQUEST_RESPONSE.getValue()) || Intrinsics.areEqual(customHeader.getType(), type.getValue()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<String> d() {
        return this.matchingBodyContents;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getShouldCollectQueryParams() {
        return this.shouldCollectQueryParams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.shouldCollectQueryParams == aVar.shouldCollectQueryParams && this.shouldCollectResponseBody == aVar.shouldCollectResponseBody && this.shouldCollectRequestBody == aVar.shouldCollectRequestBody && this.shouldCollectStandardHeaders == aVar.shouldCollectStandardHeaders && Intrinsics.areEqual(this.bodyAttributes, aVar.bodyAttributes) && Intrinsics.areEqual(this.customHeaders, aVar.customHeaders) && Intrinsics.areEqual(this.matchingBodyContents, aVar.matchingBodyContents);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldCollectRequestBody() {
        return this.shouldCollectRequestBody;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getShouldCollectResponseBody() {
        return this.shouldCollectResponseBody;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getShouldCollectStandardHeaders() {
        return this.shouldCollectStandardHeaders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean z = this.shouldCollectQueryParams;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.shouldCollectResponseBody;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.shouldCollectRequestBody;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.shouldCollectStandardHeaders;
        return this.matchingBodyContents.hashCode() + ((this.customHeaders.hashCode() + ((this.bodyAttributes.hashCode() + ((i3 + (z4 ? 1 : z4)) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "AggregatedRules(shouldCollectQueryParams=" + this.shouldCollectQueryParams + ", shouldCollectResponseBody=" + this.shouldCollectResponseBody + ", shouldCollectRequestBody=" + this.shouldCollectRequestBody + ", shouldCollectStandardHeaders=" + this.shouldCollectStandardHeaders + ", bodyAttributes=" + this.bodyAttributes + ", customHeaders=" + this.customHeaders + ", matchingBodyContents=" + this.matchingBodyContents + ')';
    }
}
