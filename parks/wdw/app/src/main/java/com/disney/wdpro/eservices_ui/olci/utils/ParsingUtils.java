package com.disney.wdpro.eservices_ui.olci.utils;

import android.graphics.Typeface;
import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import com.disney.wdpro.eservices_ui.commons.utils.ListTagHandler;
import com.disney.wdpro.eservices_ui.commons.utils.URLSpanNoUnderline;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import v4.b;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "", "<init>", "()V", "getParsedString", "", "string", "", "textColor", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ParsingUtils {
    public static final int $stable = 0;

    @Inject
    public ParsingUtils() {
    }

    public static /* synthetic */ CharSequence getParsedString$default(ParsingUtils parsingUtils, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getParsedString");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return parsingUtils.getParsedString(str, i);
    }

    @Nullable
    public CharSequence getParsedString(@Nullable String string, int textColor) {
        URLSpanNoUnderline.Companion companion = URLSpanNoUnderline.Companion;
        if (string == null) {
            string = "";
        }
        Spanned spannedB = b.b(string, 0, (Html.ImageGetter) null, new ListTagHandler());
        return URLSpanNoUnderline.Companion.replaceURLSpans$default(companion, spannedB instanceof Spannable ? (Spannable) spannedB : null, textColor, 0.0f, (Typeface) null, (URLSpanNoUnderline.OnClickUrlListener) null, (URLSpanNoUnderline.OnClickListener) null, 60, (Object) null);
    }
}
