package com.go.disney.disneycruise.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: IconUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/util/IconUtils;", "", "<init>", "()V", "hexToLong", "", "hexCharacter", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IconUtils {
    public static final IconUtils INSTANCE = new IconUtils();

    private IconUtils() {
    }

    public final String hexToLong(String hexCharacter) {
        if (hexCharacter != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("&#");
                String strSubstring = hexCharacter.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(Long.parseLong(strSubstring, CharsKt.checkRadix(16)));
                return sb.toString();
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }
}
