package mn;

import in.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln.CommerceHybridCustomHeader;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmn/a;", "", "<init>", "()V", "Lin/e;", "commerceHybridSecretConfig", "", "", "a", "(Lin/e;)Ljava/util/Map;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomHeaderInjectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomHeaderInjectionHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/CustomHeaderInjectionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1869#2,2:111\n*S KotlinDebug\n*F\n+ 1 CustomHeaderInjectionHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/CustomHeaderInjectionHelper\n*L\n103#1:111,2\n*E\n"})
public final class a {
    public static final a INSTANCE = new a();

    private a() {
    }

    public final Map<String, String> a(e commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "commerceHybridSecretConfig");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (commerceHybridSecretConfig.a()) {
            for (CommerceHybridCustomHeader commerceHybridCustomHeader : commerceHybridSecretConfig.b()) {
                linkedHashMap.put(commerceHybridCustomHeader.getKey(), commerceHybridCustomHeader.getValue());
            }
        }
        return linkedHashMap;
    }
}
