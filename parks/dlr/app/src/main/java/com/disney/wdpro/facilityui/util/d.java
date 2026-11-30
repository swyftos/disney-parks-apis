package com.disney.wdpro.facilityui.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a'\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "iconHex", "Lcom/disney/wdpro/facilityui/util/x;", "glyphValidator", "", "fallback", "a", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/util/x;C)Ljava/lang/String;", "", "CATEGORY_ICON_HEX_RADIX", "I", "FALLBACK_CATEGORY_ICON", "C", "facility-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoryIconResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryIconResolver.kt\ncom/disney/wdpro/facilityui/util/CategoryIconResolverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class d {
    public static final int CATEGORY_ICON_HEX_RADIX = 16;
    public static final char FALLBACK_CATEGORY_ICON = 57857;

    @NotNull
    public static final String a(@NotNull String str, @NotNull x xVar, char c) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(str, "iconHex");
        Intrinsics.checkNotNullParameter(xVar, "glyphValidator");
        Integer intOrNull = StringsKt.toIntOrNull(str, 16);
        if (intOrNull != null && (strValueOf = String.valueOf((char) intOrNull.intValue())) != null) {
            if (!xVar.a(strValueOf)) {
                strValueOf = null;
            }
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        return String.valueOf(c);
    }

    public static /* synthetic */ String b(String str, x xVar, char c, int i, Object obj) {
        if ((i & 4) != 0) {
            c = FALLBACK_CATEGORY_ICON;
        }
        return a(str, xVar, c);
    }
}
