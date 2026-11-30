package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a;\u0010\u0000\u001a\u00020\u0001*\u00020\u00012*\u0010\u0002\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00040\u0003\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007*\u0004\u0018\u00010\u0001¨\u0006\b"}, d2 = {"replace", "", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "toListFromCSV", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeepLinkCommonUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeepLinkCommonUtils.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionDeepLinkCommonUtilsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,20:1\n13805#2,2:21\n*S KotlinDebug\n*F\n+ 1 OrionDeepLinkCommonUtils.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionDeepLinkCommonUtilsKt\n*L\n10#1:21,2\n*E\n"})
public final class OrionDeepLinkCommonUtilsKt {
    @NotNull
    public static final String replace(@NotNull String str, @NotNull Pair<String, String>... pairArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "replacements");
        String strReplace$default = str;
        for (Pair<String, String> pair : pairArr) {
            strReplace$default = StringsKt.replace$default(strReplace$default, (String) pair.component1(), (String) pair.component2(), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    @NotNull
    public static final List<String> toListFromCSV(@Nullable String str) {
        if (str != null) {
            List<String> listEmptyList = str.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return CollectionsKt.emptyList();
    }
}
