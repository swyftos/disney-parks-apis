package kj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001e"}, d2 = {"Lkj/c;", "", "<init>", "()V", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;", "rule", "Lkj/h;", "lazyBodyHolder", "", com.baidu.mapsdkplatform.comapi.d.a, "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;Lkj/h;)Z", "c", "Lui/b;", "event", "f", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;Lui/b;)Z", "g", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", "bodyAttributePath", "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;Lkj/h;)Z", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", "config", "Lkj/a;", "a", "(Lui/b;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;Lkj/h;)Lkj/a;", "e", "(Lui/b;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;Lkj/h;)Z", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;", "defaultRule", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiErrorRuleMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiErrorRuleMatcher.kt\ncom/contentsquare/android/error/analysis/apierror/v2/ApiErrorRuleMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n766#2:170\n857#2,2:171\n1855#2:173\n1856#2:175\n288#2,2:176\n1#3:174\n*S KotlinDebug\n*F\n+ 1 ApiErrorRuleMatcher.kt\ncom/contentsquare/android/error/analysis/apierror/v2/ApiErrorRuleMatcher\n*L\n39#1:170\n39#1:171,2\n51#1:173\n51#1:175\n91#1:176,2\n*E\n"})
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final JsonConfig.ApiErrorsV2.CollectionRule defaultRule = new JsonConfig.ApiErrorsV2.CollectionRule(null, null, null, false, false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList());

    private c() {
    }

    private final boolean b(JsonConfig.ApiErrorsV2.BodyAttributePath bodyAttributePath, h lazyBodyHolder) {
        return pj.c.a.j(bodyAttributePath.getPath(), lazyBodyHolder.b(), true) != null;
    }

    private final boolean c(JsonConfig.ApiErrorsV2.CollectionRule rule, h lazyBodyHolder) {
        String bodyContent = rule.getBodyContent();
        if (bodyContent == null) {
            return true;
        }
        String strC = lazyBodyHolder.c();
        Boolean boolValueOf = strC != null ? Boolean.valueOf(StringsKt.contains$default(strC, bodyContent, false, 2, (Object) null)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    private final boolean d(JsonConfig.ApiErrorsV2.CollectionRule rule, h lazyBodyHolder) {
        Object next;
        Iterator<T> it = rule.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((JsonConfig.ApiErrorsV2.BodyAttributePath) next).getPrimary());
        JsonConfig.ApiErrorsV2.BodyAttributePath bodyAttributePath = (JsonConfig.ApiErrorsV2.BodyAttributePath) next;
        return bodyAttributePath == null || b(bodyAttributePath, lazyBodyHolder);
    }

    private final boolean f(JsonConfig.ApiErrorsV2.CollectionRule rule, ui.b event) {
        if (rule.getStatusCode() == null && event.getStatusCode() >= 400) {
            return true;
        }
        if (rule.getStatusCode() == null) {
            return false;
        }
        int statusCode = event.getStatusCode();
        Integer statusCode2 = rule.getStatusCode();
        return statusCode2 != null && statusCode == statusCode2.intValue();
    }

    private final boolean g(JsonConfig.ApiErrorsV2.CollectionRule rule, ui.b event) {
        String str = rule.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String();
        if (str != null) {
            return StringsKt.contains$default(pj.e.d(event.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String()), str, false, 2, (Object) null);
        }
        return true;
    }

    public final a a(ui.b event, JsonConfig.ApiErrorsV2 config, h lazyBodyHolder) {
        List listListOf;
        List<JsonConfig.ApiErrorsV2.CollectionRule> listC;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(lazyBodyHolder, "lazyBodyHolder");
        a.C0208a c0208a = new a.C0208a();
        if (config == null || (listC = config.c()) == null || (listListOf = CollectionsKt.plus(listC, defaultRule)) == null) {
            listListOf = CollectionsKt.listOf(defaultRule);
        }
        ArrayList<JsonConfig.ApiErrorsV2.CollectionRule> arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (a.e(event, (JsonConfig.ApiErrorsV2.CollectionRule) obj, lazyBodyHolder)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        for (JsonConfig.ApiErrorsV2.CollectionRule collectionRule : arrayList) {
            c0208a.e(collectionRule.getCollectQueryParams());
            c0208a.f(collectionRule.getCollectRequestBody());
            c0208a.g(collectionRule.getCollectResponseBody());
            c0208a.b(collectionRule.g());
            c0208a.a(collectionRule.b());
            String bodyContent = collectionRule.getBodyContent();
            if (bodyContent != null) {
                c0208a.c(bodyContent);
            }
        }
        c0208a.h(config != null ? config.getCollectStandardHeaders() : false);
        return c0208a.d();
    }

    public final boolean e(ui.b event, JsonConfig.ApiErrorsV2.CollectionRule rule, h lazyBodyHolder) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(lazyBodyHolder, "lazyBodyHolder");
        return g(rule, event) && f(rule, event) && c(rule, lazyBodyHolder) && d(rule, lazyBodyHolder);
    }
}
