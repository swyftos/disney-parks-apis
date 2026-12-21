package com.go.disney.disneycruise.common.ext;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HashMapExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a7\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002j\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003`\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"containsKeys", "", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "keys", "", "", "(Ljava/util/HashMap;[Ljava/lang/String;)Z", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHashMapExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashMapExtensions.kt\ncom/go/disney/disneycruise/common/ext/HashMapExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,26:1\n13402#2,2:27\n*S KotlinDebug\n*F\n+ 1 HashMapExtensions.kt\ncom/go/disney/disneycruise/common/ext/HashMapExtensionsKt\n*L\n18#1:27,2\n*E\n"})
public final class HashMapExtensionsKt {
    public static final boolean containsKeys(HashMap<?, ?> map, String... strArr) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "keys");
        Stack stack = new Stack();
        for (String str : strArr) {
            stack.push(str);
            if (map.containsKey(str)) {
                stack.pop();
            }
        }
        return stack.isEmpty();
    }
}
