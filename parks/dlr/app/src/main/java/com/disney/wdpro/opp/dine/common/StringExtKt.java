package com.disney.wdpro.opp.dine.common;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"removeSpecialCharacters", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExt.kt\ncom/disney/wdpro/opp/dine/util/StringExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,9:1\n1#2:10\n*E\n"})
public final class StringExtKt {
    @NotNull
    public static final String removeSpecialCharacters(@Nullable String str) {
        String strReplace = str != null ? new Regex("[^A-Za-z0-9 ]").replace(str, OppStringUtils.EMPTY_STRING) : null;
        return strReplace == null ? OppStringUtils.EMPTY_STRING : strReplace;
    }
}
