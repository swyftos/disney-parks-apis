package com.disney.wdpro.commons.utils;

import com.disney.wdpro.facility.localization.GlueTextDataMap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\r\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;", "default", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "model", "b", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;)Ljava/lang/String;", "", "", "formatArgs", "d", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;[Ljava/lang/Object;)Ljava/lang/String;", "e", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlueTextUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextUtil.kt\ncom/disney/wdpro/commons/utils/GlueTextUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class m {
    @NotNull
    public static final String a(@Nullable String str) {
        String strC = str != null ? l.INSTANCE.c(str) : null;
        return strC == null ? "" : strC;
    }

    @NotNull
    public static final String b(@Nullable String str, @Nullable GlueTextDataMap glueTextDataMap) {
        String strD = str != null ? l.INSTANCE.d(str, glueTextDataMap) : null;
        return strD == null ? "" : strD;
    }

    @NotNull
    public static final String c(@Nullable String str, @Nullable String str2) {
        String strE = str != null ? l.INSTANCE.e(str, str2) : null;
        return strE == null ? "" : strE;
    }

    @NotNull
    public static final String d(@Nullable String str, @Nullable GlueTextDataMap glueTextDataMap, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String strA = str != null ? l.INSTANCE.a(str, glueTextDataMap, Arrays.copyOf(objArr, objArr.length)) : null;
        return strA == null ? "" : strA;
    }

    @NotNull
    public static final String e(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String strB = str != null ? l.INSTANCE.b(str, Arrays.copyOf(objArr, objArr.length)) : null;
        return strB == null ? "" : strB;
    }
}
