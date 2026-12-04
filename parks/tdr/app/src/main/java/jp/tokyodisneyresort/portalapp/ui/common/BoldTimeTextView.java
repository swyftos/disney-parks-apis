package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import Pa.e;
import Ta.m;
import Ua.p;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: BoldTimeTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/BoldTimeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "", "LPa/e;", "s", "(Ljava/lang/CharSequence;)Ljava/util/List;", "Landroid/widget/TextView$BufferType;", "type", "Lza/G;", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class BoldTimeTextView extends AppCompatTextView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BoldTimeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<e> s(CharSequence text) {
        String string = getContext().getString(R.string.label_operation_time_modifier);
        C1346t.e(string, "getString(...)");
        String string2 = getContext().getString(R.string.label_operation_time_modifier_half);
        C1346t.e(string2, "getString(...)");
        return m.Q(m.I(p.f(new p("[\\d:：]+|" + string2 + "|" + string), text, 0, 2, null), new l() { // from class: L8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BoldTimeTextView.t((Ua.l) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e t(Ua.l it) {
        C1346t.f(it, "it");
        return it.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence text, TextView.BufferType type) {
        if (text == null) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        for (e eVar : s(text)) {
            spannableString.setSpan(new StyleSpan(1), eVar.getFirst(), eVar.getFirst() + C1321q.a0(eVar), 33);
        }
        super/*android.widget.TextView*/.setText(spannableString, type);
    }

    public /* synthetic */ BoldTimeTextView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoldTimeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
    }
}
