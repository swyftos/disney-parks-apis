package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.RichTextParagraphDA;
import com.go.disney.disneycruise.common.adapter.RichTextParagraphRM;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.RichTextStyles;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: RichTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/view/RichTextView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "hyperlinkClickListener", "", "setHyperLinkClickListener", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "Lcom/go/disney/disneycruise/widget/RichTextStyles;", "richTextStyles", "setRichTextStyles", "(Lcom/go/disney/disneycruise/widget/RichTextStyles;)V", "", "richText", "setRichText", "(Ljava/lang/String;)V", "url", "onHyperlinkClicked", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "richTextParagraphAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRichTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextView.kt\ncom/go/disney/disneycruise/common/view/RichTextView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n774#2:89\n865#2,2:90\n1557#2:92\n1628#2,3:93\n*S KotlinDebug\n*F\n+ 1 RichTextView.kt\ncom/go/disney/disneycruise/common/view/RichTextView\n*L\n74#1:89\n74#1:90,2\n74#1:92\n74#1:93,3\n*E\n"})
public final class RichTextView extends RecyclerView implements OnHyperlinkClickListener {
    private OnHyperlinkClickListener hyperlinkClickListener;
    private DclBaseAdapter richTextParagraphAdapter;
    public static final int $stable = 8;
    private static final Regex DELIMITER_REGEX = new Regex("(?<=</p>)|(?<=</ul>)|(?<=</ol>)");

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RichTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(158, new RichTextParagraphDA(this, null, 2, null)));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.richTextParagraphAdapter = new DclBaseAdapter(mapMapOf, context2);
        setLayoutManager(new LinearLayoutManager(getContext()));
        setAdapter(this.richTextParagraphAdapter);
    }

    public final void setHyperLinkClickListener(OnHyperlinkClickListener hyperlinkClickListener) {
        this.hyperlinkClickListener = hyperlinkClickListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRichTextStyles(RichTextStyles richTextStyles) {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(158, new RichTextParagraphDA(this, richTextStyles)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DclBaseAdapter dclBaseAdapter = new DclBaseAdapter(mapMapOf, context);
        this.richTextParagraphAdapter = dclBaseAdapter;
        setAdapter(dclBaseAdapter);
    }

    public final void setRichText(String richText) {
        ArrayList arrayList = null;
        List listSplit = richText != null ? DELIMITER_REGEX.split(richText, 0) : null;
        DclBaseAdapter dclBaseAdapter = this.richTextParagraphAdapter;
        if (listSplit != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new RichTextParagraphRM((String) it.next()));
            }
            arrayList = arrayList3;
        }
        dclBaseAdapter.setItems(arrayList);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        OnHyperlinkClickListener onHyperlinkClickListener = this.hyperlinkClickListener;
        if (onHyperlinkClickListener != null) {
            onHyperlinkClickListener.onHyperlinkClicked(url);
        }
    }
}
