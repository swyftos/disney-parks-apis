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
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: BoldTimeTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/BoldTimeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "", "LPa/e;", "s", "(Ljava/lang/CharSequence;)Ljava/util/List;", "Landroid/widget/TextView$BufferType;", "type", "Lza/G;", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BoldTimeTextView extends AppCompatTextView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BoldTimeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final List<e> s(CharSequence text) {
        String string = getContext().getString(R$string.label_operation_time_modifier);
        C4448t.e(string, "getString(...)");
        String string2 = getContext().getString(R$string.label_operation_time_modifier_half);
        C4448t.e(string2, "getString(...)");
        return m.Q(m.I(p.f(new p("[\\d:：]+|" + string2 + "|" + string), text, 0, 2, null), new l() { // from class: K8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BoldTimeTextView.t((Ua.l) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e t(Ua.l it) {
        C4448t.f(it, "it");
        return it.c();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        if (text == null) {
            super.setText(text, type);
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        for (e eVar : s(text)) {
            spannableString.setSpan(new StyleSpan(1), eVar.getFirst(), eVar.getFirst() + C4423q.a0(eVar), 33);
        }
        super.setText(spannableString, type);
    }

    public /* synthetic */ BoldTimeTextView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoldTimeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
    }
}
