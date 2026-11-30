package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.Context;
import android.util.Patterns;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/content/Context;", C4Constants.LogDomain.DEFAULT, "imageRes", C4Constants.LogDomain.DEFAULT, "placeHolder", "Lrb/f;", "createImageRequestByMutiSource", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Integer;)Lrb/f;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AsyncImageExtKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public static final rb.f createImageRequestByMutiSource(Context context, Object obj, Integer num) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(obj, "imageRes");
        if (!(obj instanceof String)) {
            return obj instanceof Integer ? null : null;
        }
        CharSequence charSequence = (CharSequence) obj;
        if (charSequence.length() <= 0 || !Patterns.WEB_URL.matcher(charSequence).matches()) {
            if ((obj instanceof Integer) || !OptionPickerItemKt.isValidResourceId(context, obj)) {
            }
        }
        return rb.k.g(rb.k.e(rb.k.u(rb.g.a(new rb.f.a(context).c(obj), true), num != null ? num.intValue() : R.color.white), num != null ? num.intValue() : R.color.white), num != null ? num.intValue() : R.color.white).a();
    }

    public static /* synthetic */ rb.f createImageRequestByMutiSource$default(Context context, Object obj, Integer num, int i, Object obj2) {
        if ((i & 2) != 0) {
            num = null;
        }
        return createImageRequestByMutiSource(context, obj, num);
    }
}
