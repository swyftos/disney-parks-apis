package com.go.disney.disneycruise.vo;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextWithHyperlink.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/vo/TextWithHyperlink;", "", "", "text", "Lcom/go/disney/disneycruise/vo/Hyperlink;", "hyperlink", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/vo/Hyperlink;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/go/disney/disneycruise/vo/Hyperlink;", "getHyperlink", "()Lcom/go/disney/disneycruise/vo/Hyperlink;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "getListener", "()Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TextWithHyperlink {
    private final Hyperlink hyperlink;
    private final OnHyperlinkClickListener listener;
    private final String text;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextWithHyperlink)) {
            return false;
        }
        TextWithHyperlink textWithHyperlink = (TextWithHyperlink) other;
        return Intrinsics.areEqual(this.text, textWithHyperlink.text) && Intrinsics.areEqual(this.hyperlink, textWithHyperlink.hyperlink) && Intrinsics.areEqual(this.listener, textWithHyperlink.listener);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Hyperlink hyperlink = this.hyperlink;
        int iHashCode2 = (iHashCode + (hyperlink == null ? 0 : hyperlink.hashCode())) * 31;
        OnHyperlinkClickListener onHyperlinkClickListener = this.listener;
        return iHashCode2 + (onHyperlinkClickListener != null ? onHyperlinkClickListener.hashCode() : 0);
    }

    public String toString() {
        return "TextWithHyperlink(text=" + this.text + ", hyperlink=" + this.hyperlink + ", listener=" + this.listener + ')';
    }

    public TextWithHyperlink(String str, Hyperlink hyperlink, OnHyperlinkClickListener onHyperlinkClickListener) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.hyperlink = hyperlink;
        this.listener = onHyperlinkClickListener;
    }

    public final String getText() {
        return this.text;
    }

    public final Hyperlink getHyperlink() {
        return this.hyperlink;
    }

    public final OnHyperlinkClickListener getListener() {
        return this.listener;
    }
}
