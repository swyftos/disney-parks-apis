package com.disney.wdpro.eservices_ui.olci.ui.components.utils;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import j3.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import o3.c1;
import o3.e1;
import o3.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/components/utils/PhoneMaskTransformation;", "Lo3/e1;", "<init>", "()V", "Lj3/e;", "text", "Lo3/c1;", "filter", "(Lj3/e;)Lo3/c1;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortMessagingInputValidation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortMessagingInputValidation.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/utils/PhoneMaskTransformation\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,47:1\n1188#2,3:48\n*S KotlinDebug\n*F\n+ 1 ResortMessagingInputValidation.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/utils/PhoneMaskTransformation\n*L\n21#1:48,3\n*E\n"})
public final class PhoneMaskTransformation implements e1 {
    public static final int $stable = 0;

    @NotNull
    public static final PhoneMaskTransformation INSTANCE = new PhoneMaskTransformation();

    private PhoneMaskTransformation() {
    }

    @NotNull
    public c1 filter(@NotNull e text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int i = 0;
        String strSubstring = text.l().length() >= 10 ? StringsKt.substring(text.l(), new IntRange(0, 9)) : text.l();
        String string = "";
        int i2 = 0;
        while (i < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i);
            int i3 = i2 + 1;
            if (i2 == 0) {
                string = ((Object) string) + "(";
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) string);
            sb.append(cCharAt);
            string = sb.toString();
            if (i2 == 2) {
                string = ((Object) string) + ") ";
            }
            if (i2 == 5) {
                string = ((Object) string) + SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE;
            }
            i++;
            i2 = i3;
        }
        return new c1(new e(string, (List) null, 2, (DefaultConstructorMarker) null), new i0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.utils.PhoneMaskTransformation$filter$mapping$1
            public int originalToTransformed(int offset) {
                if (offset <= 0) {
                    return offset;
                }
                if (offset <= 3) {
                    return offset + 1;
                }
                if (offset <= 6) {
                    return offset + 3;
                }
                if (offset <= 10) {
                    return offset + 4;
                }
                return 14;
            }

            public int transformedToOriginal(int offset) {
                if (offset <= 1) {
                    return 0;
                }
                if (offset <= 4) {
                    return offset - 1;
                }
                if (offset <= 9) {
                    return offset - 3;
                }
                if (offset <= 14) {
                    return offset - 4;
                }
                return 10;
            }
        });
    }
}
