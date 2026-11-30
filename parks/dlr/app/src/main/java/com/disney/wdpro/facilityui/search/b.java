package com.disney.wdpro.facilityui.search;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R#\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/search/b;", "Landroid/text/Html$TagHandler;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "opening", "", "tag", "Landroid/text/Editable;", "output", "Lorg/xml/sax/XMLReader;", "xmlReader", "", "handleTag", "(ZLjava/lang/String;Landroid/text/Editable;Lorg/xml/sax/XMLReader;)V", "", "highlightStartPosition", "I", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "typeface$delegate", "Lkotlin/Lazy;", "b", "()Landroid/graphics/Typeface;", "typeface", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements Html.TagHandler {

    @NotNull
    private static final String HIGHLIGHT_TAG = "highlight";
    private int highlightStartPosition;

    /* JADX INFO: renamed from: typeface$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy typeface;

    public b(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightStartPosition = -1;
        this.typeface = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.search.a
            public final Object invoke() {
                return b.c(context);
            }
        });
    }

    private final Typeface b() {
        return (Typeface) this.typeface.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface c(Context context) {
        return com.disney.wdpro.support.font.a.e(context);
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean opening, @NotNull String tag, @NotNull Editable output, @Nullable XMLReader xmlReader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(output, "output");
        if (Intrinsics.areEqual(HIGHLIGHT_TAG, tag)) {
            if (opening) {
                this.highlightStartPosition = output.length();
            } else if (this.highlightStartPosition != -1) {
                output.setSpan(new DisneyTypefaceSpan("", b()), this.highlightStartPosition, output.length(), 33);
            }
        }
    }
}
