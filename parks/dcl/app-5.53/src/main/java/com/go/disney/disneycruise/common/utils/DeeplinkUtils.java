package com.go.disney.disneycruise.common.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DeeplinkUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\tH\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/utils/DeeplinkUtils;", "", "<init>", "()V", "buildDeepLink", "", "url", "queryParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDeeplinkUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeeplinkUtils.kt\ncom/go/disney/disneycruise/common/utils/DeeplinkUtils\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,30:1\n108#2:31\n80#2,22:32\n*S KotlinDebug\n*F\n+ 1 DeeplinkUtils.kt\ncom/go/disney/disneycruise/common/utils/DeeplinkUtils\n*L\n27#1:31\n27#1:32,22\n*E\n"})
public final class DeeplinkUtils {
    public static final DeeplinkUtils INSTANCE = new DeeplinkUtils();

    private DeeplinkUtils() {
    }

    @JvmStatic
    public static final String buildDeepLink(String url, HashMap<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        if (url == null) {
            url = "";
        }
        StringBuilder sb = new StringBuilder(url);
        if (!StringsKt.contains$default(sb, "?", false, 2, (Object) null)) {
            sb.append("?");
        }
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            sb.append("&");
            sb.append(entry.toString());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int length = string.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(string.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return string.subSequence(i, length + 1).toString();
    }
}
