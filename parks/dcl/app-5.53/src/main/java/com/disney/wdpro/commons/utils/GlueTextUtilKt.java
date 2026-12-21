package com.disney.wdpro.commons.utils;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GlueTextUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0006\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "asGlueText", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "formatArgs", "asGlueTextFormatted", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "android-ref-commons_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGlueTextUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextUtil.kt\ncom/disney/wdpro/commons/utils/GlueTextUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class GlueTextUtilKt {
    public static final String asGlueText(String str) {
        String stringStatic = str != null ? GlueTextUtil.INSTANCE.getStringStatic(str) : null;
        return stringStatic == null ? "" : stringStatic;
    }

    public static final String asGlueTextFormatted(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String stringFormattedStatic = str != null ? GlueTextUtil.INSTANCE.getStringFormattedStatic(str, Arrays.copyOf(objArr, objArr.length)) : null;
        return stringFormattedStatic == null ? "" : stringFormattedStatic;
    }
}
