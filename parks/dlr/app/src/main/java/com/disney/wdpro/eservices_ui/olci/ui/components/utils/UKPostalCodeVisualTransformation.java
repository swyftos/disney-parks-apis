package com.disney.wdpro.eservices_ui.olci.ui.components.utils;

import j3.e;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o3.c1;
import o3.e1;
import o3.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/components/utils/UKPostalCodeVisualTransformation;", "Lo3/e1;", "<init>", "()V", "Lj3/e;", "text", "Lo3/c1;", "filter", "(Lj3/e;)Lo3/c1;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UKPostalCodeVisualTransformation implements e1 {
    public static final int $stable = 0;

    @NotNull
    public static final UKPostalCodeVisualTransformation INSTANCE = new UKPostalCodeVisualTransformation();

    private UKPostalCodeVisualTransformation() {
    }

    @NotNull
    public c1 filter(@NotNull final e text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strL = text.l();
        if (strL.length() > 3) {
            int length = strL.length() - 3;
            String strSubstring = strL.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale locale = Locale.ROOT;
            String upperCase = strSubstring.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strSubstring2 = strL.substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String upperCase2 = strSubstring2.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            strL = upperCase + " " + upperCase2;
        }
        return new c1(new e(strL, (List) null, 2, (DefaultConstructorMarker) null), new i0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.utils.UKPostalCodeVisualTransformation$filter$offsetMapping$1
            public int originalToTransformed(int offset) {
                return (text.length() <= 3 || offset <= text.length() - 3) ? offset : offset + 1;
            }

            public int transformedToOriginal(int offset) {
                return (text.length() <= 3 || offset <= text.length() - 3) ? offset : offset - 1;
            }
        });
    }
}
