package com.go.disney.disneycruise.util;

import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.Spannable;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.richtext.BulletListItem;
import com.go.disney.disneycruise.util.richtext.ListLeadingMarginSpan;
import com.go.disney.disneycruise.util.richtext.Mark;
import com.go.disney.disneycruise.util.richtext.NumberListItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: RichTextTagHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 42\u00020\u0001:\b567089:4B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0011\"\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR&\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R2\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020+0*j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020+`,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00103\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler;", "Landroid/text/Html$TagHandler;", "Lcom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder;", "richTextTagHandlerBuilder", "<init>", "(Lcom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder;)V", "Landroid/text/Editable;", "output", "", "mark", "", "start", "(Landroid/text/Editable;Ljava/lang/Object;)V", "Ljava/lang/Class;", "kind", "", "paragraphStyle", "", "replaces", "end", "(Landroid/text/Editable;Ljava/lang/Class;Z[Ljava/lang/Object;)V", "text", "getLast", "(Landroid/text/Editable;Ljava/lang/Class;)Ljava/lang/Object;", "opening", "", "tag", "Lorg/xml/sax/XMLReader;", "xmlReader", "handleTag", "(ZLjava/lang/String;Landroid/text/Editable;Lorg/xml/sax/XMLReader;)V", "Ljava/util/Stack;", "Lcom/go/disney/disneycruise/util/RichTextTagHandler$ListTag;", "lists", "Ljava/util/Stack;", "getLists", "()Ljava/util/Stack;", "getLists$annotations", "()V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "hashMap", "Ljava/util/HashMap;", "defaultBoldStyleRes", "I", "defaultItalicStyleRes", "defaultPStyleRes", "defaultOlUlStyleRes", "Companion", "RichTextTagHandlerBuilder", "ListTag", "P", "B", "Ul", "Ol", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RichTextTagHandler implements Html.TagHandler {
    private Context context;
    private final int defaultBoldStyleRes;
    private final int defaultItalicStyleRes;
    private final int defaultOlUlStyleRes;
    private final int defaultPStyleRes;
    private HashMap<String, Integer> hashMap;
    private final Stack<ListTag> lists;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$B;", "", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private static final class B {
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$I;", "", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private static final class I {
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$ListTag;", "", "openItem", "", "text", "Landroid/text/Editable;", "closeItem", "indentation", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ListTag {
        void closeItem(Editable text, int indentation);

        void openItem(Editable text);
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$P;", "", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class P {
    }

    public RichTextTagHandler(RichTextTagHandlerBuilder richTextTagHandlerBuilder) {
        Intrinsics.checkNotNullParameter(richTextTagHandlerBuilder, "richTextTagHandlerBuilder");
        this.lists = new Stack<>();
        this.hashMap = new HashMap<>();
        this.defaultBoldStyleRes = R$style.Polaris_TextAvenir_B_1_N;
        this.defaultItalicStyleRes = R$style.Polaris_TextAvenir_B_5_N;
        int i = R$style.Polaris_TextAvenir_B_4_N;
        this.defaultPStyleRes = i;
        this.defaultOlUlStyleRes = i;
        this.context = richTextTagHandlerBuilder.getContext();
        this.hashMap = richTextTagHandlerBuilder.getHashMap();
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0005R>\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u0014j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006`\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "styleRes", "", "", "tags", "textAppearance", "(I[Ljava/lang/String;)Lcom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder;", "Lcom/go/disney/disneycruise/util/RichTextTagHandler;", "build", "()Lcom/go/disney/disneycruise/util/RichTextTagHandler;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hashMap", "Ljava/util/HashMap;", "getHashMap", "()Ljava/util/HashMap;", "setHashMap", "(Ljava/util/HashMap;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRichTextTagHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n1863#2,2:363\n*S KotlinDebug\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$RichTextTagHandlerBuilder\n*L\n49#1:363,2\n*E\n"})
    public static final class RichTextTagHandlerBuilder {
        private Context context;
        private HashMap<String, Integer> hashMap = new HashMap<>();

        public RichTextTagHandlerBuilder(Context context) {
            this.context = context;
        }

        public final Context getContext() {
            return this.context;
        }

        public final HashMap<String, Integer> getHashMap() {
            return this.hashMap;
        }

        public final RichTextTagHandlerBuilder textAppearance(int styleRes, String... tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            Iterator it = ArraysKt.asList(tags).iterator();
            while (it.hasNext()) {
                this.hashMap.put((String) it.next(), Integer.valueOf(styleRes));
            }
            return this;
        }

        public final RichTextTagHandler build() {
            return new RichTextTagHandler(this);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.text.Html.TagHandler
    public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(xmlReader, "xmlReader");
        switch (tag.hashCode()) {
            case -1207109523:
                if (tag.equals("ordered")) {
                    if (!opening) {
                        this.lists.pop();
                        return;
                    }
                    Stack<ListTag> stack = this.lists;
                    Context context = this.context;
                    Integer num = this.hashMap.get("ordered");
                    stack.push(new Ol(context, num != null ? num.intValue() : this.defaultOlUlStyleRes));
                    return;
                }
                break;
            case -949295267:
                if (tag.equals("italictext")) {
                    if (opening) {
                        start(output, new I());
                        return;
                    } else {
                        Integer num2 = this.hashMap.get("italictext");
                        end(output, I.class, false, new StyleSpan(num2 != null ? num2.intValue() : this.defaultItalicStyleRes));
                        return;
                    }
                }
                break;
            case 504691636:
                if (tag.equals("unordered")) {
                    if (!opening) {
                        this.lists.pop();
                        return;
                    }
                    Stack<ListTag> stack2 = this.lists;
                    Context context2 = this.context;
                    Integer num3 = this.hashMap.get("unordered");
                    stack2.push(new Ul(context2, num3 != null ? num3.intValue() : this.defaultOlUlStyleRes));
                    return;
                }
                break;
            case 1346284721:
                if (tag.equals("listitem")) {
                    if (opening) {
                        this.lists.peek().openItem(output);
                        return;
                    } else {
                        this.lists.peek().closeItem(output, this.lists.size() - 1);
                        return;
                    }
                }
                break;
            case 1913238834:
                if (tag.equals("boldtext")) {
                    if (opening) {
                        start(output, new B());
                        return;
                    } else {
                        Integer num4 = this.hashMap.get("boldtext");
                        end(output, B.class, false, new StyleSpan(num4 != null ? num4.intValue() : this.defaultBoldStyleRes));
                        return;
                    }
                }
                break;
            case 1949288814:
                if (tag.equals("paragraph")) {
                    boolean z = !StringsKt.endsWith$default(StringsKt.trimEnd(output.toString()).toString(), ":", false, 2, (Object) null);
                    if (opening) {
                        start(output, new P());
                        return;
                    }
                    Context context3 = this.context;
                    Integer num5 = this.hashMap.get("paragraph");
                    end(output, P.class, z, new TextAppearanceSpan(context3, num5 != null ? num5.intValue() : this.defaultPStyleRes));
                    return;
                }
                break;
        }
        if (opening) {
            start(output, new P());
            return;
        }
        Context context4 = this.context;
        Integer num6 = this.hashMap.get("paragraph");
        end(output, P.class, false, new TextAppearanceSpan(context4, num6 != null ? num6.intValue() : this.defaultPStyleRes));
    }

    private final void start(Editable output, Object mark) {
        int length = output.length();
        output.setSpan(mark, length, length, 17);
    }

    private final void end(Editable output, Class<?> kind, boolean paragraphStyle, Object... replaces) {
        Object last = getLast(output, kind);
        int spanStart = output.getSpanStart(last);
        int length = output.length();
        output.removeSpan(last);
        if (spanStart != length) {
            if (paragraphStyle) {
                output.append("\n");
                length++;
            }
            for (Object obj : replaces) {
                output.setSpan(obj, spanStart, length, 33);
            }
        }
    }

    private final Object getLast(Editable text, Class<?> kind) {
        Object[] spans = text.getSpans(0, text.length(), kind);
        Intrinsics.checkNotNull(spans);
        if (spans.length == 0) {
            return null;
        }
        for (int length = spans.length; length > 0; length--) {
            int i = length - 1;
            if (text.getSpanFlags(spans[i]) == 17) {
                return spans[i];
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$Ul;", "Lcom/go/disney/disneycruise/util/RichTextTagHandler$ListTag;", "Landroid/content/Context;", "context", "", "defaultOlUlStyleRes", "<init>", "(Landroid/content/Context;I)V", "Landroid/text/Editable;", "text", "", "openItem", "(Landroid/text/Editable;)V", "indentation", "closeItem", "(Landroid/text/Editable;I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "styleRes", "I", "getStyleRes", "()I", "setStyleRes", "(I)V", "getStyleRes$annotations", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRichTextTagHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Ul\n+ 2 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Companion\n*L\n1#1,362:1\n332#2:363\n*S KotlinDebug\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Ul\n*L\n245#1:363\n*E\n"})
    public static final class Ul implements ListTag {
        private Context context;
        private int styleRes;

        public Ul(Context context, int i) {
            this.context = context;
            this.styleRes = i;
        }

        @Override // com.go.disney.disneycruise.util.RichTextTagHandler.ListTag
        public void openItem(Editable text) {
            Intrinsics.checkNotNullParameter(text, "text");
            RichTextTagHandler.INSTANCE.start(text, new BulletListItem());
        }

        @Override // com.go.disney.disneycruise.util.RichTextTagHandler.ListTag
        public void closeItem(Editable text, int indentation) {
            Intrinsics.checkNotNullParameter(text, "text");
            Companion companion = RichTextTagHandler.INSTANCE;
            companion.appendNewLine(text);
            Object[] spans = text.getSpans(0, text.length(), BulletListItem.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            BulletListItem bulletListItem = (BulletListItem) ((Mark) ArraysKt.lastOrNull(spans));
            if (bulletListItem != null) {
                companion.setSpanFromMark(text, bulletListItem, new ListLeadingMarginSpan(60, indentation, "●"), new TextAppearanceSpan(this.context, this.styleRes));
            }
        }
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R(\u0010\u0011\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$Ol;", "Lcom/go/disney/disneycruise/util/RichTextTagHandler$ListTag;", "Landroid/content/Context;", "context", "", "defaultOlUlStyleRes", "<init>", "(Landroid/content/Context;I)V", "Landroid/text/Editable;", "text", "", "openItem", "(Landroid/text/Editable;)V", "indentation", "closeItem", "(Landroid/text/Editable;I)V", "Landroid/content/Context;", "styleRes", "I", "getStyleRes$dcl_commons_release", "()I", "setStyleRes$dcl_commons_release", "(I)V", "getStyleRes$dcl_commons_release$annotations", "()V", "index", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRichTextTagHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Ol\n+ 2 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Companion\n*L\n1#1,362:1\n332#2:363\n*S KotlinDebug\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Ol\n*L\n285#1:363\n*E\n"})
    public static final class Ol implements ListTag {
        private Context context;
        private int index = 1;
        private int styleRes;

        public Ol(Context context, int i) {
            this.context = context;
            this.styleRes = i;
        }

        @Override // com.go.disney.disneycruise.util.RichTextTagHandler.ListTag
        public void openItem(Editable text) {
            Intrinsics.checkNotNullParameter(text, "text");
            RichTextTagHandler.INSTANCE.start(text, new NumberListItem(this.index));
            this.index++;
        }

        @Override // com.go.disney.disneycruise.util.RichTextTagHandler.ListTag
        public void closeItem(Editable text, int indentation) {
            Intrinsics.checkNotNullParameter(text, "text");
            Companion companion = RichTextTagHandler.INSTANCE;
            companion.appendNewLine(text);
            Object[] spans = text.getSpans(0, text.length(), NumberListItem.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            NumberListItem numberListItem = (NumberListItem) ((Mark) ArraysKt.lastOrNull(spans));
            if (numberListItem != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(numberListItem.getNumber());
                sb.append('.');
                companion.setSpanFromMark(text, numberListItem, new ListLeadingMarginSpan(60, indentation, sb.toString()), new TextAppearanceSpan(this.context, this.styleRes));
            }
        }
    }

    /* JADX INFO: compiled from: RichTextTagHandler.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/util/RichTextTagHandler$Companion;", "", "<init>", "()V", "Landroid/text/Editable;", "text", "", "appendNewLine", "(Landroid/text/Editable;)V", "Landroid/text/Spannable;", "Lcom/go/disney/disneycruise/util/richtext/Mark;", "mark", "", "styleSpan", "setSpanFromMark", "(Landroid/text/Spannable;Lcom/go/disney/disneycruise/util/richtext/Mark;[Ljava/lang/Object;)V", "start", "(Landroid/text/Spannable;Lcom/go/disney/disneycruise/util/richtext/Mark;)V", "", "OL_TAG", "Ljava/lang/String;", "UL_TAG", "LI_TAG", "I_TAG", "B_TAG", "P_TAG", "", "GAP_WIDTH", "I", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRichTextTagHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,362:1\n13402#2,2:363\n*S KotlinDebug\n*F\n+ 1 RichTextTagHandler.kt\ncom/go/disney/disneycruise/util/RichTextTagHandler$Companion\n*L\n346#1:363,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void appendNewLine(Editable text) {
            if (text.length() <= 0 || StringsKt.last(text) == '\n') {
                return;
            }
            text.append("\n");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setSpanFromMark(Spannable text, Mark mark, Object... styleSpan) {
            int spanStart = text.getSpanStart(mark);
            text.removeSpan(mark);
            int length = text.length();
            if (spanStart != length) {
                for (Object obj : styleSpan) {
                    text.setSpan(obj, spanStart, length, 33);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void start(Spannable text, Mark mark) {
            int length = text.length();
            text.setSpan(mark, length, length, 17);
        }
    }
}
