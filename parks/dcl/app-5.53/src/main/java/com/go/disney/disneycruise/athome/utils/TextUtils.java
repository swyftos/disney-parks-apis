package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/TextUtils;", "", "<init>", "()V", "formatColonTextBold", "", "title", "color", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TextUtils {
    public static final int $stable = 0;
    public static final TextUtils INSTANCE = new TextUtils();

    private TextUtils() {
    }

    public static /* synthetic */ String formatColonTextBold$default(TextUtils textUtils, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "#253B56";
        }
        return textUtils.formatColonTextBold(str, str2);
    }

    public final String formatColonTextBold(String title, String color) {
        String str;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(color, "color");
        String str2 = title;
        List listSplit$default = StringsKt.split$default(str2, new String[]{": "}, false, 2, 2, (Object) null);
        if (listSplit$default.size() == 2) {
            str2 = (String) listSplit$default.get(0);
            str = (String) listSplit$default.get(1);
        } else {
            str = "";
        }
        String str3 = str2;
        String str4 = str;
        StringBuilder sb = new StringBuilder();
        sb.append("<a>");
        sb.append("<font color=\"" + color + "\">");
        sb.append(str3);
        sb.append("</font>");
        sb.append("<font color=\"" + color + "\"><b>");
        if (str4.length() > 0) {
            sb.append(": " + str4);
        }
        sb.append("</b></font>");
        sb.append("</a>");
        return sb.toString();
    }
}
