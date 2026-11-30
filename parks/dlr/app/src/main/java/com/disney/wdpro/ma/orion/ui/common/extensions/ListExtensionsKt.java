package com.disney.wdpro.ma.orion.ui.common.extensions;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"joinToStringWithLastItemSeparator", "", "T", "", "separator", "lastSeparator", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListExtensions.kt\ncom/disney/wdpro/ma/orion/ui/common/extensions/ListExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,16:1\n1878#2,3:17\n*S KotlinDebug\n*F\n+ 1 ListExtensions.kt\ncom/disney/wdpro/ma/orion/ui/common/extensions/ListExtensionsKt\n*L\n6#1:17,3\n*E\n"})
public final class ListExtensionsKt {
    @NotNull
    public static final <T> String joinToStringWithLastItemSeparator(@NotNull List<? extends T> list, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "separator");
        Intrinsics.checkNotNullParameter(str2, "lastSeparator");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (T t : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append(String.valueOf(t));
            if (i < CollectionsKt.getLastIndex(list) - 1) {
                sb.append(str);
            } else if (i == CollectionsKt.getLastIndex(list) - 1) {
                sb.append(str2);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String joinToStringWithLastItemSeparator$default(List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        if ((i & 2) != 0) {
            str2 = " and ";
        }
        return joinToStringWithLastItemSeparator(list, str, str2);
    }
}
