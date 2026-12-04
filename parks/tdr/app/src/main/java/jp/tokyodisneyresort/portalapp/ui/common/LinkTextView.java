package jp.tokyodisneyresort.portalapp.ui.common;

import Pa.e;
import Pa.f;
import U7.P0;
import U7.k1;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: LinkTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001(B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJW\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\"\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/LinkTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "linkTexts", "linkColors", "", "isUnderlineTexts", "Lkotlin/Function0;", "Lza/G;", "onClickLinks", "Ljp/tokyodisneyresort/portalapp/ui/common/LinkTextView$a;", "w", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "linkTextRes", "linkColorRes", "isUnderlineText", "onClickLink", "s", "(IIZLKa/a;)V", "v", "()Lza/G;", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "", "h", "Ljava/util/List;", "spans", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LinkTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List<a> spans;

    /* JADX INFO: compiled from: LinkTextView.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\n\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/LinkTextView$a;", "Landroid/text/style/ClickableSpan;", "", "linkText", "", "colorInt", "", "isUnderlineText", "Lkotlin/Function0;", "Lza/G;", "onClick", "<init>", "(Ljava/lang/String;IZLKa/a;)V", "Landroid/view/View;", "widget", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", "c", "Z", "d", "LKa/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String linkText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int colorInt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isUnderlineText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Ka.a<G> onClick;

        public a(String linkText, int i, boolean z, Ka.a<G> aVar) {
            C1346t.f(linkText, "linkText");
            this.linkText = linkText;
            this.colorInt = i;
            this.isUnderlineText = z;
            this.onClick = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            C1346t.f(widget, "widget");
            Ka.a<G> aVar = this.onClick;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            C1346t.f(ds, "ds");
            super.updateDrawState(ds);
            ds.setColor(this.colorInt);
            ds.setUnderlineText(this.isUnderlineText);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void t(LinkTextView linkTextView, int i, int i2, boolean z, Ka.a aVar, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            aVar = new Ka.a() { // from class: L8.H
                @Override // Ka.a
                public final Object invoke() {
                    return LinkTextView.u();
                }
            };
        }
        linkTextView.s(i, i2, z, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u() {
        return G.a;
    }

    private final List<a> w(List<String> linkTexts, List<Integer> linkColors, List<Boolean> isUnderlineTexts, List<? extends Ka.a<G>> onClickLinks) {
        if (linkTexts.size() != linkColors.size() || linkTexts.size() != isUnderlineTexts.size() || (onClickLinks != null && linkTexts.size() != onClickLinks.size())) {
            throw new IllegalStateException("require same resources length.");
        }
        e eVarK = f.k(0, linkTexts.size());
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            arrayList.add(new a(linkTexts.get(iA), linkColors.get(iA).intValue(), isUnderlineTexts.get(iA).booleanValue(), onClickLinks != null ? (Ka.a) C1321q.o0(onClickLinks, iA) : null));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(int linkTextRes, int linkColorRes, boolean isUnderlineText, Ka.a<G> onClickLink) {
        C1346t.f(onClickLink, "onClickLink");
        String string = getContext().getString(linkTextRes);
        C1346t.e(string, "getString(...)");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        a aVar = new a(string, P0.a(linkColorRes, context), isUnderlineText, onClickLink);
        List<a> list = this.spans;
        if (list != null) {
            list.add(aVar);
        }
        CharSequence text = getText();
        setText(text != null ? text.toString() : null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence text, TextView.BufferType type) {
        if (text == null) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        List<a> list = this.spans;
        if (list != null) {
            for (a aVar : list) {
                Matcher matcher = Pattern.compile(aVar.getLinkText()).matcher(text.toString());
                int iStart = 0;
                int iEnd = 0;
                while (matcher.find()) {
                    iStart = matcher.start();
                    iEnd = matcher.end();
                }
                spannableString.setSpan(aVar, iStart, iEnd, 18);
            }
        }
        super/*android.widget.TextView*/.setText(spannableString, type);
    }

    public final G v() {
        List<a> list = this.spans;
        if (list == null) {
            return null;
        }
        list.clear();
        return G.a;
    }

    public /* synthetic */ LinkTextView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LinkTextView);
        C1346t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        List<String> listI = k1.i(typedArrayObtainStyledAttributes, R.styleable.LinkTextView_links);
        List<Integer> listG = k1.g(typedArrayObtainStyledAttributes, R.styleable.LinkTextView_linkColors);
        List<Boolean> listE = k1.e(typedArrayObtainStyledAttributes, R.styleable.LinkTextView_isUnderlineTexts);
        typedArrayObtainStyledAttributes.recycle();
        this.spans = C1321q.e1(w(listI, listG, listE, null));
        CharSequence text = getText();
        setText(text != null ? text.toString() : null);
        setMovementMethod(LinkMovementMethod.getInstance());
    }
}
