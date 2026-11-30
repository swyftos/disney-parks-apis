package com.disney.wdpro.eservices_ui.commons.utils;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAccessibilityUtils;", "", "<init>", "()V", "WHITE_SPACE", "", "SINGLE_ROOM_QUANTITY", "getReadableNumber", "numberToConvert", "getReadableNumberMultiRoom", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonAccessibilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/CommonAccessibilityUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n37#2,2:45\n37#2,2:47\n37#2,2:51\n13216#3,2:49\n13218#3:53\n*S KotlinDebug\n*F\n+ 1 CommonAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/CommonAccessibilityUtils\n*L\n22#1:45,2\n31#1:47,2\n34#1:51,2\n32#1:49,2\n32#1:53\n*E\n"})
public final class CommonAccessibilityUtils {

    @NotNull
    public static final CommonAccessibilityUtils INSTANCE = new CommonAccessibilityUtils();

    @NotNull
    private static final String SINGLE_ROOM_QUANTITY = "1";

    @NotNull
    private static final String WHITE_SPACE = " ";

    private CommonAccessibilityUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String getReadableNumber(@Nullable String numberToConvert) {
        if (numberToConvert == null || !TextUtils.isDigitsOnly(numberToConvert)) {
            return SINGLE_ROOM_QUANTITY;
        }
        String strJoin = TextUtils.join(" ", new Regex("").split(numberToConvert, 0).toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
        return StringsKt.trim(strJoin).toString();
    }

    @JvmStatic
    @NotNull
    public static final String getReadableNumberMultiRoom(@Nullable String numberToConvert) {
        String string;
        if (numberToConvert == null) {
            return SINGLE_ROOM_QUANTITY;
        }
        String str = "";
        for (String str2 : (String[]) new Regex(" ").split(numberToConvert, 0).toArray(new String[0])) {
            if (TextUtils.isDigitsOnly(str2)) {
                String strJoin = TextUtils.join(" ", new Regex("").split(str2, 0).toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
                string = StringsKt.trim(strJoin).toString();
            } else {
                string = " " + str2 + " ";
            }
            str = str + string;
        }
        return str;
    }
}
