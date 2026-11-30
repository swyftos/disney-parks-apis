package com.disney.wdpro.ma.detail.ui.common;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.disney.wdpro.ma.detail.domain.repositories.content.LinkInfo;
import com.disney.wdpro.ma.detail.domain.repositories.content.TextDescriptionWithLink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/SpannableUtils;", "", "<init>", "()V", "createClickableSpan", "Landroid/text/SpannableString;", "descriptionWithLink", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "onLinkClick", "Lkotlin/Function0;", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class SpannableUtils {

    @NotNull
    public static final SpannableUtils INSTANCE = new SpannableUtils();

    private SpannableUtils() {
    }

    @NotNull
    public final SpannableString createClickableSpan(@NotNull TextDescriptionWithLink descriptionWithLink, @NotNull final Function0<Unit> onLinkClick) {
        String text;
        Intrinsics.checkNotNullParameter(descriptionWithLink, "descriptionWithLink");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        String text2 = descriptionWithLink.getDescription().getText();
        LinkInfo link = descriptionWithLink.getLink();
        if (link == null || (text = link.getText()) == null) {
            text = "";
        }
        String str = text;
        SpannableString spannableString = new SpannableString(text2);
        int iIndexOf$default = StringsKt.indexOf$default(text2, str, 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.ma.detail.ui.common.SpannableUtils$createClickableSpan$clickableSpan$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    onLinkClick.invoke();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                }
            }, iIndexOf$default, str.length() + iIndexOf$default, 33);
        }
        return spannableString;
    }
}
