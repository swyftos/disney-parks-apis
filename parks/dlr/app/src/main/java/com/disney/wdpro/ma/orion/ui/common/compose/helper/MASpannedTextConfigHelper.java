package com.disney.wdpro.ma.orion.ui.common.compose.helper;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import j3.g3;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/compose/helper/MASpannedTextConfigHelper;", "", "defaultConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;)V", "getTextConfigs", "", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "splitOriginalString", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASpannedTextConfigHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASpannedTextConfigHelper.kt\ncom/disney/wdpro/ma/orion/ui/common/compose/helper/MASpannedTextConfigHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1563#2:72\n1634#2,3:73\n*S KotlinDebug\n*F\n+ 1 MASpannedTextConfigHelper.kt\ncom/disney/wdpro/ma/orion/ui/common/compose/helper/MASpannedTextConfigHelper\n*L\n16#1:72\n16#1:73,3\n*E\n"})
public final class MASpannedTextConfigHelper {
    public static final int $stable = MATextStyleConfig.$stable;

    @NotNull
    private final MATextStyleConfig defaultConfig;

    @Inject
    public MASpannedTextConfigHelper(@NotNull MATextStyleConfig mATextStyleConfig) {
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "defaultConfig");
        this.defaultConfig = mATextStyleConfig;
    }

    @Nullable
    public final Object getTextConfigs(@NotNull String str, @NotNull Continuation<? super List<MATextStyleConfig>> continuation) {
        List<String> listSplitOriginalString = splitOriginalString(str);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplitOriginalString, 10));
        for (String str2 : listSplitOriginalString) {
            arrayList.add((StringsKt.startsWith$default(str2, "{", false, 2, (Object) null) && StringsKt.endsWith$default(str2, "}", false, 2, (Object) null)) ? MATextStyleConfig.copy-7wYYF4U$default(this.defaultConfig, TextWithAccessibility.Companion.toAccessibilityText(str2, str2), 0, (g3) null, (MAPadding) null, 14, (Object) null) : MATextStyleConfig.copy-7wYYF4U$default(this.defaultConfig, TextWithAccessibility.Companion.toAccessibilityText(str2, str2), 0, (g3) null, (MAPadding) null, 14, (Object) null));
        }
        return arrayList;
    }

    @NotNull
    public final List<String> splitOriginalString(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList();
        int length = input.length();
        boolean z = false;
        String str = "";
        for (int i = 0; i < length; i++) {
            char cCharAt = input.charAt(i);
            if (cCharAt != '{') {
                if (cCharAt != '}') {
                    str = str + cCharAt;
                } else if (z) {
                    arrayList.add(str + "}");
                    z = false;
                    str = "";
                } else {
                    str = str + cCharAt;
                }
            } else if (z) {
                str = str + cCharAt;
            } else {
                if (str.length() > 0) {
                    arrayList.add(str);
                }
                z = true;
                str = "{";
            }
        }
        if (str.length() > 0) {
            arrayList.add(str);
        }
        return arrayList;
    }
}
